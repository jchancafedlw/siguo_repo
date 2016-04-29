package gob.osinergmin.siguoweb.dto.filter;

public class FiltroDocUnidadSupervisadaViewDTO {
    
    private Long idUnidadSupervisada;
    private String estado;
    private Long idDocumentoAdjunto;
    
    public Long getIdUnidadSupervisada() {
        return idUnidadSupervisada;
    }
    public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
        this.idUnidadSupervisada = idUnidadSupervisada;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public Long getIdDocumentoAdjunto() {
        return idDocumentoAdjunto;
    }
    public void setIdDocumentoAdjunto(Long idDocumentoAdjunto) {
        this.idDocumentoAdjunto = idDocumentoAdjunto;
    }
    
    
    
}
