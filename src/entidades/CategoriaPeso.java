package entidades;

public enum CategoriaPeso {
    PESO_MOSCA(51.00f, 57.70f, "Peso-Mosca"),
    PESO_GALO(57.70f, 62.20f, "Peso-Galo"),
    PESO_PENA(62.20f, 65.80f, "Peso-Pena"),
    PESO_LEVE(65.80f, 70.30f, "Peso-Leve"),
    PESO_MEIO_MEDIO(70.30f, 77.10f, "Peso Meio-Médio"),
    PESO_MEDIO(77.10f, 83.90f, "Peso-Médio"),
    PESO_MEIO_PESADO(83.90f, 93.00f, "Peso Meio-Pesado"),
    PESO_PESADO(93.00f, 120.20f, "Peso-Pesado"),
    DESCLASSIFICADO(0f, 0f, "Desclassificado");

    private final float pesoMinimo;
    private final float pesoMaximo;
    private final String descricao;

    CategoriaPeso(float pesoMinimo, float pesoMaximo, String descricao) {
        this.pesoMinimo = pesoMinimo;
        this.pesoMaximo = pesoMaximo;
        this.descricao = descricao;
    }

    public static CategoriaPeso fromPeso(float peso) {
        if (peso < 51.00f || peso > 120.20f) {
            return DESCLASSIFICADO;
        }
        // Para o primeiro (Mosca), o limite inferior é 51 mas o teto da categoria é 57.70
        if (peso <= 57.70f) return PESO_MOSCA;
        if (peso <= 62.20f) return PESO_GALO;
        if (peso <= 65.80f) return PESO_PENA;
        if (peso <= 70.30f) return PESO_LEVE;
        if (peso <= 77.10f) return PESO_MEIO_MEDIO;
        if (peso <= 83.90f) return PESO_MEDIO;
        if (peso <= 93.00f) return PESO_MEIO_PESADO;
        return PESO_PESADO;
    }

    public String getDescricao() {
        return descricao;
    }
}