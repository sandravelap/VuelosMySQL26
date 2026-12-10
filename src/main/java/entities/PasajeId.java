package entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class PasajeId implements Serializable {
    @Serial
    private static final long serialVersionUID = 4619480109095431533L;
    @Column(name = "PASAJERO_COD", nullable = false)
    private Short pasajeroCod;

    @Column(name = "IDENTIFICADOR", nullable = false, length = 10)
    private String identificador;

    public Short getPasajeroCod() {
        return pasajeroCod;
    }

    public void setPasajeroCod(Short pasajeroCod) {
        this.pasajeroCod = pasajeroCod;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PasajeId entity = (PasajeId) o;
        return Objects.equals(this.pasajeroCod, entity.pasajeroCod) &&
                Objects.equals(this.identificador, entity.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pasajeroCod, identificador);
    }
}