package app.unsimpledev.appNotificaciones.adaptadores.dtoSpinner;

public class TipoUsuarioDto {
    private Integer tipoUsuarioId;
    private String descripcionUsuario;

    public TipoUsuarioDto() {
    }

    public TipoUsuarioDto(Integer tipoUsuarioId, String descripcionUsuario) {
        this.tipoUsuarioId = tipoUsuarioId;
        this.descripcionUsuario = descripcionUsuario;
    }

    public Integer getTipoUsuarioId() {
        return tipoUsuarioId;
    }

    public void setTipoUsuarioId(Integer tipoUsuarioId) {
        this.tipoUsuarioId = tipoUsuarioId;
    }

    public String getDescripcionUsuario() {
        return descripcionUsuario;
    }

    public void setDescripcionUsuario(String descripcionUsuario) {
        this.descripcionUsuario = descripcionUsuario;
    }

    @Override
    public String toString() {
        return "TipoUsuarioDto{" +
                "tipoUsuarioId=" + tipoUsuarioId +
                ", descripcionUsuario='" + descripcionUsuario + '\'' +
                '}';
    }
}