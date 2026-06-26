package com.reinosdoveu.service;

import com.reinosdoveu.dto.AcaoCombateRequest;
import com.reinosdoveu.dto.CombateResponse;
import com.reinosdoveu.dto.IniciarCombateRequest;
import com.reinosdoveu.dto.ProgressoResultadoResponse;
import com.reinosdoveu.entity.Combate;
import com.reinosdoveu.entity.Criatura;
import com.reinosdoveu.entity.Heroi;
import com.reinosdoveu.enums.AcaoCombate;
import com.reinosdoveu.enums.StatusCombate;
import com.reinosdoveu.repository.CombateRepository;
import com.reinosdoveu.repository.CriaturaRepository;
import com.reinosdoveu.repository.HeroiRepository;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class CombateService {

    private final CombateRepository combateRepository;
    private final HeroiRepository heroiRepository;
    private final CriaturaRepository criaturaRepository;
    private final ProgressoService progressoService;

    private final Random random = new Random();

    public CombateService(
            CombateRepository combateRepository,
            HeroiRepository heroiRepository,
            CriaturaRepository criaturaRepository,
            ProgressoService progressoService
    ) {
        this.combateRepository = combateRepository;
        this.heroiRepository = heroiRepository;
        this.criaturaRepository = criaturaRepository;
        this.progressoService = progressoService;
    }

    public CombateResponse iniciar(IniciarCombateRequest request) {
        Heroi heroi = buscarHeroi(request.getHeroiId());
        Criatura criatura = buscarCriatura(request.getCriaturaId());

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

        return new CombateResponse(salvo, mensagem, 0, 0, heroi.getNivel());
    }

    public CombateResponse executarAcao(Long combateId, AcaoCombateRequest request) {
        Combate combate = combateRepository.findById(combateId)
                .orElseThrow(() -> new RuntimeException("Combate não encontrado com ID: " + combateId));

        if (combate.getStatus() != StatusCombate.EM_ANDAMENTO) {
            return new CombateResponse(
                    combate,
                    "Esse combate já foi finalizado.",
                    0,
                    0,
                    buscarHeroi(combate.getHeroiId()).getNivel()
            );
        }

        Heroi heroi = buscarHeroi(combate.getHeroiId());
        Criatura criatura = buscarCriatura(combate.getCriaturaId());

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
            return finalizarVitoria(combate, heroi, criatura, mensagem);
        }

        executarContraAtaqueCriatura(combate, criatura, heroi, defendendo, mensagem);

        if (combate.getVidaHeroi() <= 0) {
            mensagem.append("Você caiu em combate.");
            return finalizarDerrota(combate, heroi, mensagem);
        }

        if (combate.getTurnoAtual() >= combate.getTurnosMaximos()) {
            mensagem.append("Os movimentos acabaram e ")
                    .append(criatura.getNome())
                    .append(" ainda está de pé. A missão falhou.");

            return finalizarDerrota(combate, heroi, mensagem);
        }

        combate.setTurnoAtual(combate.getTurnoAtual() + 1);

        heroi.setVidaAtual(combate.getVidaHeroi());
        heroiRepository.save(heroi);

        Combate salvo = combateRepository.save(combate);

        return new CombateResponse(
                salvo,
                mensagem.toString(),
                0,
                0,
                heroi.getNivel()
        );
    }

    private void executarAtaqueNormal(Combate combate, Heroi heroi, Criatura criatura, StringBuilder mensagem) {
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

    private void executarAtaqueForte(Combate combate, Heroi heroi, Criatura criatura, StringBuilder mensagem) {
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
            StringBuilder mensagem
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

        return new CombateResponse(
                salvo,
                mensagem.toString(),
                xpGanho,
                ouroGanho,
                heroi.getNivel(),
                progresso
        );
    }

    private CombateResponse finalizarDerrota(
            Combate combate,
            Heroi heroi,
            StringBuilder mensagem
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

        return new CombateResponse(
                salvo,
                mensagem.toString(),
                0,
                0,
                heroi.getNivel(),
                progresso
        );
    }

    private Heroi buscarHeroi(Long id) {
        return heroiRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Herói não encontrado com ID: " + id));
    }

    private Criatura buscarCriatura(Long id) {
        return criaturaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Criatura não encontrada com ID: " + id));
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
}