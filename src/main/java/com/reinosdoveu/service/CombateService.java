package com.reinosdoveu.service;

import com.reinosdoveu.dto.request.AcaoCombateRequest;
import com.reinosdoveu.dto.request.IniciarCombateRequest;
import com.reinosdoveu.dto.request.UsarHabilidadeRequest;
import com.reinosdoveu.dto.response.CombateEstadoResponse;
import com.reinosdoveu.dto.response.CombateResponse;
import com.reinosdoveu.dto.response.HabilidadeResponse;
import com.reinosdoveu.dto.response.ProgressoResultadoResponse;
import com.reinosdoveu.entity.Combate;
import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.entity.Habilidade;
import com.reinosdoveu.entity.Heroi;
import com.reinosdoveu.enums.AcaoCombate;
import com.reinosdoveu.enums.Elemento;
import com.reinosdoveu.enums.StatusCombate;
import com.reinosdoveu.enums.TipoHabilidade;
import com.reinosdoveu.repository.CombateRepository;
import com.reinosdoveu.repository.CriaturaRepository;
import com.reinosdoveu.repository.HabilidadeRepository;
import com.reinosdoveu.repository.HeroiRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class CombateService {

    private final CombateRepository combateRepository;
    private final HeroiRepository heroiRepository;
    private final CriaturaRepository criaturaRepository;
    private final HabilidadeRepository habilidadeRepository;
    private final ProgressoService progressoService;

    private final Random random = new Random();

    public CombateService(
            CombateRepository combateRepository,
            HeroiRepository heroiRepository,
            CriaturaRepository criaturaRepository,
            HabilidadeRepository habilidadeRepository,
            ProgressoService progressoService
    ) {
        this.combateRepository = combateRepository;
        this.heroiRepository = heroiRepository;
        this.criaturaRepository = criaturaRepository;
        this.habilidadeRepository = habilidadeRepository;
        this.progressoService = progressoService;
    }

    @Transactional
    public CombateResponse iniciar(IniciarCombateRequest request) {
        Heroi heroi = buscarHeroi(request.getHeroiId());
        Criatura criatura = buscarCriatura(request.getCriaturaId());

        garantirManaHeroi(heroi);
        validarHeroiNaoTemCombateEmAndamento(heroi.getId());

        if (heroi.getNivel() < criatura.getNivelRecomendado()) {
            throw new RuntimeException("Nível insuficiente. Seu herói está no nível "
                    + heroi.getNivel()
                    + ", mas essa criatura recomenda nível "
                    + criatura.getNivelRecomendado());
        }

        if (heroi.getVidaAtual() <= 1) {
            throw new RuntimeException("Seu herói está muito ferido para iniciar um combate. Use o endpoint de descansar primeiro.");
        }

        Combate combate = new Combate();
        combate.setHeroiId(heroi.getId());
        combate.setCriaturaId(criatura.getId());
        combate.setCidadeId(request.getCidadeId());
        combate.setMissaoId(request.getMissaoId());
        combate.setNomeHeroi(heroi.getNome());
        combate.setNomeCriatura(criatura.getNome());
        combate.setVidaHeroi(heroi.getVidaAtual());
        combate.setVidaCriatura(criatura.getVidaMaxima());
        combate.setTurnoAtual(1);
        combate.setTurnosMaximos(calcularTurnosMaximos(criatura));
        combate.setStatus(StatusCombate.EM_ANDAMENTO);

        Combate salvo = combateRepository.save(combate);

        String mensagem = "Combate iniciado contra " + criatura.getNome()
                + ". Você tem "
                + combate.getTurnosMaximos()
                + " movimentos para vencer.";

        return montarResposta(salvo, mensagem, 0, 0, heroi, null, null);
    }

    public CombateEstadoResponse buscarEstado(Long combateId) {
        Combate combate = buscarCombate(combateId);
        Heroi heroi = buscarHeroi(combate.getHeroiId());
        Criatura criatura = buscarCriatura(combate.getCriaturaId());

        garantirManaHeroi(heroi);

        var habilidades = habilidadeRepository.findByClassePermitida(heroi.getClasse())
                .stream()
                .map(HabilidadeResponse::new)
                .toList();

        String mensagem = montarMensagemEstadoCombate(combate);

        return new CombateEstadoResponse(
                combate.getId(),
                heroi.getId(),
                heroi.getNome(),
                heroi.getClasse(),
                heroi.getNivel(),
                heroi.getVidaMaxima(),
                combate.getVidaHeroi(),
                heroi.getManaMaxima(),
                heroi.getManaAtual(),
                criatura.getId(),
                criatura.getNome(),
                criatura.getVidaMaxima(),
                combate.getVidaCriatura(),
                combate.getCidadeId(),
                combate.getMissaoId(),
                combate.getTurnoAtual(),
                combate.getTurnosMaximos(),
                combate.getStatus(),
                habilidades,
                mensagem
        );
    }

    @Transactional
    public CombateResponse executarAcao(Long combateId, AcaoCombateRequest request) {
        Combate combate = buscarCombate(combateId);

        if (combate.getStatus() != StatusCombate.EM_ANDAMENTO) {
            Heroi heroiFinalizado = buscarHeroi(combate.getHeroiId());

            return montarResposta(
                    combate,
                    "Esse combate já foi finalizado.",
                    0,
                    0,
                    heroiFinalizado,
                    null,
                    null
            );
        }

        Heroi heroi = buscarHeroi(combate.getHeroiId());
        Criatura criatura = buscarCriatura(combate.getCriaturaId());

        garantirManaHeroi(heroi);

        StringBuilder mensagem = new StringBuilder();

        boolean defendendo = false;

        if (request.getAcao() == AcaoCombate.ATACAR) {
            executarAtaqueNormal(combate, heroi, criatura, mensagem);
        }

        if (request.getAcao() == AcaoCombate.ATAQUE_FORTE) {
            executarAtaqueForte(combate, heroi, criatura, mensagem);
        }

        if (request.getAcao() == AcaoCombate.DEFENDER) {
            defendendo = true;
            mensagem.append("Você ergueu sua defesa e se preparou para o ataque inimigo. ");
        }

        if (request.getAcao() == AcaoCombate.CURAR) {
            int cura = numeroAleatorio(15, 25);
            int novaVida = Math.min(combate.getVidaHeroi() + cura, heroi.getVidaMaxima());
            combate.setVidaHeroi(novaVida);

            mensagem.append("Você usou uma poção e recuperou ")
                    .append(cura)
                    .append(" de vida. ");
        }

        if (combate.getVidaCriatura() <= 0) {
            return finalizarVitoria(combate, heroi, criatura, mensagem, null);
        }

        executarContraAtaqueCriatura(combate, criatura, heroi, defendendo, mensagem);

        if (combate.getVidaHeroi() <= 0) {
            mensagem.append("Você caiu em combate.");
            return finalizarDerrota(combate, heroi, mensagem, null);
        }

        if (combate.getTurnoAtual() >= combate.getTurnosMaximos()) {
            mensagem.append("Os movimentos acabaram e ")
                    .append(criatura.getNome())
                    .append(" ainda está de pé. A missão falhou.");

            return finalizarDerrota(combate, heroi, mensagem, null);
        }

        combate.setTurnoAtual(combate.getTurnoAtual() + 1);

        heroi.setVidaAtual(combate.getVidaHeroi());
        heroiRepository.save(heroi);

        Combate salvo = combateRepository.save(combate);

        return montarResposta(
                salvo,
                mensagem.toString(),
                0,
                0,
                heroi,
                null,
                null
        );
    }

    @Transactional
    public CombateResponse usarHabilidade(Long combateId, UsarHabilidadeRequest request) {
        Combate combate = buscarCombate(combateId);

        if (combate.getStatus() != StatusCombate.EM_ANDAMENTO) {
            Heroi heroiFinalizado = buscarHeroi(combate.getHeroiId());

            return montarResposta(
                    combate,
                    "Esse combate já foi finalizado.",
                    0,
                    0,
                    heroiFinalizado,
                    null,
                    null
            );
        }

        Heroi heroi = buscarHeroi(combate.getHeroiId());
        Criatura criatura = buscarCriatura(combate.getCriaturaId());
        Habilidade habilidade = buscarHabilidade(request.getHabilidadeId());

        garantirManaHeroi(heroi);
        validarHabilidadeDoHeroi(heroi, habilidade);
        validarManaSuficiente(heroi, habilidade);

        StringBuilder mensagem = new StringBuilder();

        boolean defendendo = false;

        heroi.setManaAtual(heroi.getManaAtual() - habilidade.getCustoMana());

        if (habilidade.getTipo() == TipoHabilidade.ATAQUE) {
            executarHabilidadeDeAtaque(combate, heroi, criatura, habilidade, mensagem);
        }

        if (habilidade.getTipo() == TipoHabilidade.CURA) {
            executarHabilidadeDeCura(combate, heroi, habilidade, mensagem);
        }

        if (habilidade.getTipo() == TipoHabilidade.DEFESA) {
            defendendo = true;

            mensagem.append("Você usou ")
                    .append(habilidade.getNome())
                    .append(" e reduziu o dano do próximo ataque inimigo. ");
        }

        if (combate.getVidaCriatura() <= 0) {
            heroi.setVidaAtual(combate.getVidaHeroi());
            heroiRepository.save(heroi);

            return finalizarVitoria(combate, heroi, criatura, mensagem, habilidade);
        }

        executarContraAtaqueCriatura(combate, criatura, heroi, defendendo, mensagem);

        if (combate.getVidaHeroi() <= 0) {
            heroi.setVidaAtual(0);
            heroiRepository.save(heroi);

            mensagem.append("Você caiu em combate.");
            return finalizarDerrota(combate, heroi, mensagem, habilidade);
        }

        if (combate.getTurnoAtual() >= combate.getTurnosMaximos()) {
            mensagem.append("Os movimentos acabaram e ")
                    .append(criatura.getNome())
                    .append(" ainda está de pé. A missão falhou.");

            heroi.setVidaAtual(combate.getVidaHeroi());
            heroiRepository.save(heroi);

            return finalizarDerrota(combate, heroi, mensagem, habilidade);
        }

        combate.setTurnoAtual(combate.getTurnoAtual() + 1);

        heroi.setVidaAtual(combate.getVidaHeroi());
        heroiRepository.save(heroi);

        Combate salvo = combateRepository.save(combate);

        return montarResposta(
                salvo,
                mensagem.toString(),
                0,
                0,
                heroi,
                habilidade,
                null
        );
    }

    private void executarAtaqueNormal(
            Combate combate,
            Heroi heroi,
            Criatura criatura,
            StringBuilder mensagem
    ) {
        int chance = 75;

        if (acertou(chance)) {
            int dano = Math.max(1, heroi.getForca() + numeroAleatorio(2, 9) - criatura.getDefesa());
            combate.setVidaCriatura(Math.max(0, combate.getVidaCriatura() - dano));

            mensagem.append("Você acertou um ataque e causou ")
                    .append(dano)
                    .append(" de dano. ");
        } else {
            mensagem.append("Você tentou atacar, mas errou o golpe. ");
        }
    }

    private void executarAtaqueForte(
            Combate combate,
            Heroi heroi,
            Criatura criatura,
            StringBuilder mensagem
    ) {
        int chance = 55;

        if (acertou(chance)) {
            int dano = Math.max(1, heroi.getForca() + numeroAleatorio(8, 18) - criatura.getDefesa());
            combate.setVidaCriatura(Math.max(0, combate.getVidaCriatura() - dano));

            mensagem.append("Você acertou um ATAQUE FORTE e causou ")
                    .append(dano)
                    .append(" de dano. ");
        } else {
            mensagem.append("Você tentou um ATAQUE FORTE, mas errou feio. ");
        }
    }

    private void executarHabilidadeDeAtaque(
            Combate combate,
            Heroi heroi,
            Criatura criatura,
            Habilidade habilidade,
            StringBuilder mensagem
    ) {
        if (!acertou(habilidade.getChanceAcerto())) {
            mensagem.append("Você tentou usar ")
                    .append(habilidade.getNome())
                    .append(", mas errou. ");

            return;
        }

        int atributoBase;

        if (habilidade.getElemento() == Elemento.FISICO) {
            atributoBase = heroi.getForca();
        } else {
            atributoBase = heroi.getPoderMagico();
        }

        int defesaAlvo;

        if (habilidade.getElemento() == Elemento.FISICO) {
            defesaAlvo = criatura.getDefesa();
        } else {
            defesaAlvo = Math.max(1, criatura.getDefesa() / 2);
        }

        int danoBase = habilidade.getPoder() + atributoBase + numeroAleatorio(1, 8) - defesaAlvo;
        danoBase = Math.max(1, danoBase);

        int danoFinal = aplicarModificadorElemental(danoBase, habilidade.getElemento(), criatura, mensagem);

        combate.setVidaCriatura(Math.max(0, combate.getVidaCriatura() - danoFinal));

        mensagem.append("Você usou ")
                .append(habilidade.getNome())
                .append(" e causou ")
                .append(danoFinal)
                .append(" de dano. ");
    }

    private void executarHabilidadeDeCura(
            Combate combate,
            Heroi heroi,
            Habilidade habilidade,
            StringBuilder mensagem
    ) {
        int cura = habilidade.getPoder()
                + Math.max(1, heroi.getPoderMagico() / 2)
                + numeroAleatorio(4, 12);

        int novaVida = Math.min(combate.getVidaHeroi() + cura, heroi.getVidaMaxima());

        combate.setVidaHeroi(novaVida);

        mensagem.append("Você usou ")
                .append(habilidade.getNome())
                .append(" e recuperou ")
                .append(cura)
                .append(" de vida. ");
    }

    private int aplicarModificadorElemental(
            int danoBase,
            Elemento elemento,
            Criatura criatura,
            StringBuilder mensagem
    ) {
        if (criatura.getFraqueza() != null && criatura.getFraqueza() == elemento) {
            mensagem.append("Foi super efetivo! ");
            return (int) Math.round(danoBase * 1.5);
        }

        if (criatura.getResistencia() != null && criatura.getResistencia() == elemento) {
            mensagem.append("O inimigo resistiu ao elemento. ");
            return Math.max(1, (int) Math.round(danoBase * 0.5));
        }

        return danoBase;
    }

    private void executarContraAtaqueCriatura(
            Combate combate,
            Criatura criatura,
            Heroi heroi,
            boolean defendendo,
            StringBuilder mensagem
    ) {
        if (acertou(criatura.getChanceAcerto())) {
            int dano = Math.max(1, criatura.getAtaque() + numeroAleatorio(1, 6) - heroi.getDefesa());

            if (defendendo) {
                dano = Math.max(1, dano / 2);
            }

            combate.setVidaHeroi(Math.max(0, combate.getVidaHeroi() - dano));

            mensagem.append(criatura.getNome())
                    .append(" contra-atacou e causou ")
                    .append(dano)
                    .append(" de dano. ");
        } else {
            mensagem.append(criatura.getNome())
                    .append(" tentou contra-atacar, mas errou. ");
        }
    }

    private CombateResponse finalizarVitoria(
            Combate combate,
            Heroi heroi,
            Criatura criatura,
            StringBuilder mensagem,
            Habilidade habilidade
    ) {
        combate.setStatus(StatusCombate.VITORIA);
        combate.setVidaCriatura(0);

        int xpGanho = criatura.getXpRecompensa();
        int ouroGanho = criatura.getOuroRecompensa();

        heroi.setXp(heroi.getXp() + xpGanho);
        heroi.setOuro(heroi.getOuro() + ouroGanho);
        heroi.setVidaAtual(combate.getVidaHeroi());

        int nivelAnterior = heroi.getNivel();
        int novoNivel = calcularNivelPorXp(heroi.getXp());
        heroi.setNivel(novoNivel);

        heroiRepository.save(heroi);

        ProgressoResultadoResponse progresso = null;

        if (combate.getCidadeId() != null && combate.getMissaoId() != null) {
            progresso = progressoService.registrarVitoriaMissao(
                    heroi.getId(),
                    combate.getCidadeId(),
                    combate.getMissaoId()
            );
        }

        Combate salvo = combateRepository.save(combate);

        mensagem.append("Você derrotou ")
                .append(criatura.getNome())
                .append("! Ganhou ")
                .append(xpGanho)
                .append(" XP e ")
                .append(ouroGanho)
                .append(" ouro. ");

        if (novoNivel > nivelAnterior) {
            mensagem.append("Você subiu para o nível ")
                    .append(novoNivel)
                    .append("! ");
        }

        return montarResposta(
                salvo,
                mensagem.toString(),
                xpGanho,
                ouroGanho,
                heroi,
                habilidade,
                progresso
        );
    }

    private CombateResponse finalizarDerrota(
            Combate combate,
            Heroi heroi,
            StringBuilder mensagem,
            Habilidade habilidade
    ) {
        combate.setStatus(StatusCombate.DERROTA);

        heroi.setVidaAtual(Math.max(1, combate.getVidaHeroi()));
        heroiRepository.save(heroi);

        ProgressoResultadoResponse progresso = null;

        if (combate.getCidadeId() != null && combate.getMissaoId() != null) {
            progresso = progressoService.registrarDerrotaMissao(
                    heroi.getId(),
                    combate.getCidadeId(),
                    combate.getMissaoId()
            );
        }

        Combate salvo = combateRepository.save(combate);

        return montarResposta(
                salvo,
                mensagem.toString(),
                0,
                0,
                heroi,
                habilidade,
                progresso
        );
    }

    private CombateResponse montarResposta(
            Combate combate,
            String mensagem,
            int xpGanho,
            int ouroGanho,
            Heroi heroi,
            Habilidade habilidade,
            ProgressoResultadoResponse progresso
    ) {
        CombateResponse response = new CombateResponse(
                combate,
                mensagem,
                xpGanho,
                ouroGanho,
                heroi.getNivel(),
                progresso
        );

        response.setManaHeroi(heroi.getManaAtual());

        if (habilidade != null) {
            response.setHabilidadeUsada(habilidade.getNome());
            response.setElemento(habilidade.getElemento());
            response.setAnimacao(habilidade.getAnimacao());
            response.setSom(habilidade.getSom());
        }

        return response;
    }

    private String montarMensagemEstadoCombate(Combate combate) {
        if (combate.getStatus() == StatusCombate.EM_ANDAMENTO) {
            return "Combate em andamento. Escolha uma ação ou habilidade.";
        }

        if (combate.getStatus() == StatusCombate.VITORIA) {
            return "Combate finalizado com vitória.";
        }

        if (combate.getStatus() == StatusCombate.DERROTA) {
            return "Combate finalizado com derrota.";
        }

        return "Estado do combate carregado.";
    }

    private void validarHeroiNaoTemCombateEmAndamento(Long heroiId) {
        combateRepository
                .findFirstByHeroiIdAndStatusOrderByIdDesc(heroiId, StatusCombate.EM_ANDAMENTO)
                .ifPresent(combate -> {
                    throw new RuntimeException("Este herói já possui um combate em andamento. Continue ou finalize o combate ID "
                            + combate.getId()
                            + " antes de iniciar outro.");
                });
    }

    private void validarHabilidadeDoHeroi(Heroi heroi, Habilidade habilidade) {
        if (habilidade.getClassePermitida() != heroi.getClasse()) {
            throw new RuntimeException("Essa habilidade pertence à classe "
                    + habilidade.getClassePermitida()
                    + ", mas seu herói é "
                    + heroi.getClasse()
                    + ".");
        }
    }

    private void validarManaSuficiente(Heroi heroi, Habilidade habilidade) {
        if (heroi.getManaAtual() < habilidade.getCustoMana()) {
            throw new RuntimeException("Mana insuficiente para usar "
                    + habilidade.getNome()
                    + ". Mana atual: "
                    + heroi.getManaAtual()
                    + ". Custo: "
                    + habilidade.getCustoMana()
                    + ".");
        }
    }

    private Combate buscarCombate(Long id) {
        return combateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Combate não encontrado com ID: " + id));
    }

    private Heroi buscarHeroi(Long id) {
        return heroiRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Herói não encontrado com ID: " + id));
    }

    private Criatura buscarCriatura(Long id) {
        return criaturaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Criatura não encontrada com ID: " + id));
    }

    private Habilidade buscarHabilidade(Long id) {
        return habilidadeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Habilidade não encontrada com ID: " + id));
    }

    private boolean acertou(int chance) {
        int numero = random.nextInt(100) + 1;
        return numero <= chance;
    }

    private int numeroAleatorio(int minimo, int maximo) {
        return random.nextInt(maximo - minimo + 1) + minimo;
    }

    private int calcularTurnosMaximos(Criatura criatura) {
        if (criatura.getNivelRecomendado() <= 2) return 5;
        if (criatura.getNivelRecomendado() <= 4) return 6;
        if (criatura.getNivelRecomendado() <= 6) return 7;
        return 8;
    }

    private int calcularNivelPorXp(int xp) {
        if (xp >= 1800) return 8;
        if (xp >= 1300) return 7;
        if (xp >= 950) return 6;
        if (xp >= 650) return 5;
        if (xp >= 400) return 4;
        if (xp >= 220) return 3;
        if (xp >= 100) return 2;
        return 1;
    }

    private void garantirManaHeroi(Heroi heroi) {
        if (heroi.getManaMaxima() <= 0) {
            heroi.setManaMaxima(50);
            heroi.setManaAtual(50);
        }

        if (heroi.getManaAtual() < 0) {
            heroi.setManaAtual(0);
        }

        heroiRepository.save(heroi);
    }
}