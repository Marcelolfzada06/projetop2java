package service;

import enums.Classificacao;

public class RecommendationService {

    public String recomendacaoMedia(double media) {
        if (media >= 8) return "Excelente desempenho! Continue assim.";
        if (media >= 6) return "Bom desempenho. Estude 1 hora por dia para melhorar.";
        return "Desempenho baixo! Estude 2 horas por dia e revise a matéria.";
    }

    // NOVO — RECOMENDAÇÃO PELA CLASSIFICAÇÃO
    public String recomendacaoClassificacao(Classificacao c) {
        return switch (c) {
            case APROVADO -> "Parabéns! Você está aprovado.";
            case REPROVADO -> "Você está reprovado. Recomenda-se buscar reforço.";
        };
    }
}
