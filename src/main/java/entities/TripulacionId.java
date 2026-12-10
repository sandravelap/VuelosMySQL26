package entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class TripulacionId implements Serializable {
    @Serial
    private static final long serialVersionUID = -8709460624406305624L;
    @Column(name = "VUELO_IDENTIFICADOR", nullable = false, length = 10)
    private String vueloIdentificador;

    @Column(name = "PERSONAL_CODIGO", nullable = false)
    private Short personalCodigo;

    public String getVueloIdentificador() {
        return vueloIdentificador;
    }

    public void setVueloIdentificador(String vueloIdentificador) {
        this.vueloIdentificador = vueloIdentificador;
    }

    public Short getPersonalCodigo() {
        return personalCodigo;
    }

    public void setPersonalCodigo(Short personalCodigo) {
        this.personalCodigo = personalCodigo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TripulacionId entity = (TripulacionId) o;
        return Objects.equals(this.vueloIdentificador, entity.vueloIdentificador) &&
                Objects.equals(this.personalCodigo, entity.personalCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vueloIdentificador, personalCodigo);
    }
}