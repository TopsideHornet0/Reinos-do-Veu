package com.reinosdoveu.service;

import com.reinosdoveu.dto.response.MissaoCenaResponse;
import com.reinosdoveu.entity.Cidade;
import com.reinosdoveu.entity.Missao;
import com.reinosdoveu.repository.CidadeRepository;
import com.reinosdoveu.repository.MissaoRepository;
import org.springframework.stereotype.Service;

@Service
public class MissaoCenaService {

    private final MissaoRepository missaoRepository;
    private final CidadeRepository cidadeRepository;

    public MissaoCenaService(
            MissaoRepository missaoRepository,
            CidadeRepository cidadeRepository
    ) {
        this.missaoRepository = missaoRepository;
        this.cidadeRepository = cidadeRepository;
    }

    public MissaoCenaResponse buscarCena(Long missaoId, String tipo) {
        Missao missao = missaoRepository.findById(missaoId)
                .orElseThrow(() -> new RuntimeException("Missão não encontrada com ID: " + missaoId));

        Cidade cidade = cidadeRepository.findById(missao.getCidadeId())
                .orElse(null);

        String tipoNormalizado = normalizarTipo(tipo);

        String texto = escolherTextoDaCena(missao, tipoNormalizado);

        String regiao = cidade != null ? cidade.getNome() : "Região desconhecida";

        String imagemSugerida = valorOuPadrao(
                missao.getImagemSugerida(),
                gerarImagemSugerida(regiao, missao)
        );

        String somAmbiente = valorOuPadrao(
                missao.getSomAmbiente(),
                gerarSomAmbiente(regiao, missao)
        );

        String proximaAcao = definirProximaAcao(tipoNormalizado, missao);

        return new MissaoCenaResponse(
                missao.getId(),
                missao.getTitulo(),
                regiao,
                missao.getOrdemNaRegiao(),
                missao.isChefeRegional(),
                missao.isMissaoFinal(),
                tipoNormalizado,
                texto,
                valorOuPadrao(missao.getInimigosTexto(), "Inimigos definidos pela missão."),
                valorOuPadrao(missao.getRevelacaoHistoria(), "Nenhuma revelação registrada para esta cena."),
                imagemSugerida,
                somAmbiente,
                proximaAcao
        );
    }

    private String normalizarTipo(String tipo) {
        if (tipo == null || tipo.isBlank()) {
            return "INTRODUCAO";
        }

        String tipoNormalizado = tipo.trim().toUpperCase();

        if (tipoNormalizado.equals("INTRODUCAO")
                || tipoNormalizado.equals("VITORIA")
                || tipoNormalizado.equals("DERROTA")) {
            return tipoNormalizado;
        }

        throw new RuntimeException("Tipo de cena inválido. Use: INTRODUCAO, VITORIA ou DERROTA.");
    }

    private String escolherTextoDaCena(Missao missao, String tipo) {
        if (tipo.equals("INTRODUCAO")) {
            return valorOuPadrao(
                    missao.getTextoIntroducao(),
                    missao.getDescricao()
            );
        }

        if (tipo.equals("VITORIA")) {
            return valorOuPadrao(
                    missao.getTextoVitoria(),
                    montarTextoVitoriaPadrao(missao)
            );
        }

        if (tipo.equals("DERROTA")) {
            return valorOuPadrao(
                    missao.getTextoDerrota(),
                    montarTextoDerrotaPadrao(missao)
            );
        }

        return valorOuPadrao(missao.getDescricao(), "Cena da missão.");
    }

    private String montarTextoVitoriaPadrao(Missao missao) {
        if (missao.isMissaoFinal()) {
            return "Malakar foi derrotado, mas o céu de Véu racha acima da Fortaleza Entre Véus.";
        }

        if (missao.isChefeRegional()) {
            return "O chefe regional caiu. A corrupção recua por alguns instantes, e a região respira novamente.";
        }

        return "A missão foi concluída. O herói avança mais um passo contra a corrupção de Nhar’Zul.";
    }

    private String montarTextoDerrotaPadrao(Missao missao) {
        if (missao.isMissaoFinal()) {
            return "A Primeira Fenda pulsa com força. Malakar permanece de pé, e Véu se aproxima do abismo.";
        }

        if (missao.isChefeRegional()) {
            return "O chefe regional resiste. A região continua presa à corrupção dimensional.";
        }

        return "O herói recua ferido. A missão falhou, mas a jornada ainda não terminou.";
    }

    private String gerarImagemSugerida(String regiao, Missao missao) {
        String nomeRegiao = limparTextoParaChave(regiao);
        String nomeMissao = limparTextoParaChave(missao.getTitulo());

        return nomeRegiao + "_" + nomeMissao;
    }

    private String gerarSomAmbiente(String regiao, Missao missao) {
        String nomeRegiao = limparTextoParaChave(regiao);

        if (missao.isMissaoFinal()) {
            return "nucleo_dimensional_fenda";
        }

        if (missao.isChefeRegional()) {
            return nomeRegiao + "_chefe_regional";
        }

        return nomeRegiao + "_ambiente";
    }

    private String definirProximaAcao(String tipo, Missao missao) {
        if (tipo.equals("INTRODUCAO")) {
            return "INICIAR_COMBATE";
        }

        if (tipo.equals("VITORIA")) {
            if (missao.isMissaoFinal()) {
                return "FINALIZAR_SEASON";
            }

            if (missao.isChefeRegional()) {
                return "LIBERAR_PROXIMA_REGIAO";
            }

            return "CONTINUAR_CAMPANHA";
        }

        if (tipo.equals("DERROTA")) {
            return "DESCANSAR_OU_TENTAR_NOVAMENTE";
        }

        return "CONTINUAR";
    }

    private String valorOuPadrao(String valor, String padrao) {
        if (valor == null || valor.isBlank()) {
            return padrao;
        }

        return valor;
    }

    private String limparTextoParaChave(String texto) {
        if (texto == null || texto.isBlank()) {
            return "cena";
        }

        return texto
                .toLowerCase()
                .replace("á", "a")
                .replace("à", "a")
                .replace("ã", "a")
                .replace("â", "a")
                .replace("é", "e")
                .replace("ê", "e")
                .replace("í", "i")
                .replace("ó", "o")
                .replace("ô", "o")
                .replace("õ", "o")
                .replace("ú", "u")
                .replace("ç", "c")
                .replace("’", "")
                .replace("'", "")
                .replaceAll("[^a-z0-9]+", "_")
                .replaceAll("_+", "_")
                .replaceAll("^_|_$", "");
    }
}