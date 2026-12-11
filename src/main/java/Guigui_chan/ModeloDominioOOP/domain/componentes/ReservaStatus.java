package Guigui_chan.ModeloDominioOOP.domain.componentes;

public enum ReservaStatus {

    ATIVA((byte) 1),

    CANCELADA((byte) 2);

    private final byte CODIGO;

    ReservaStatus (byte codigo) { CODIGO = codigo; }

    public static ReservaStatus parseReservaStatus (byte status) {

        for (ReservaStatus s: values()) if (s.CODIGO == status) return s;

        throw new IllegalArgumentException("Status inválido: " + status);
    }
}