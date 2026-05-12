package py.edu.facitec.gastronomia.modelo.entidades;

public enum Estado {
    ACTIVO(1, "Activo"),
    INACTIVO(0, "Inactivo");

    private final int codigo;
    private final String label;

    private Estado(int codigo, String label) {
        this.codigo = codigo;
        this.label = label;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getLabel() {
        return label;
    }

    public static Estado fromCodigo(int codigo) {
        for (Estado e : values()) {
            if (e.codigo == codigo) return e;
        }
        return ACTIVO;
    }

    public static Estado fromLabel(String label) {
        for (Estado e : values()) {
            if (e.label.equalsIgnoreCase(label)) return e;
        }
        return ACTIVO;
    }
}