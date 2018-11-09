package gob.osinergmin.siguoweb.dto;

import java.util.Date;

public class FiltroUnidadSupervisada {
	
	private String codigoOsinerg;
	private String nroPlaca;
	private String registroHidrocarburos;
	private String razonSocial;
	private String direccionOperativa;
	private String idDepartamento;
	private String idProvincia;
	private String idDistrito;
	private String expediente;
	private String nroITF;
	private String nombreUnidad;
	private Long estadoHidrocarburo;
	private Long actividad;
	private String tipoDoc;
	private String nroDoc;
	private String cadIdUnidadSupervisada;	
	/* OSINE_SFS-480 - RSIS 04 - Inicio */
	private Integer startIndex; 
    private Integer resultsNumber; 
    private String codigosActividad;
    private String ruc; 
    /* OSINE_SFS-480 - RSIS 04 - Fin */
    // REQF-007 - BITMINDS - Inicio
	private Long idSector;
	private Long idSubSector;
    private Long idActividad;
    private Long idAgenteInstalacion;
    private Long idComponenteAlmacenamiento;
    private String numeroSerie;
	private String producto;
    private Long idProducto;
	private String tipoRevisionSolicitud;
    private String estado;
    private String estado2;
    private String fecD;
    private String departamento;
	private String provincia;
	private String distrito;
	private String descripcionComponenteAlm;
	private Date fecha;

    // REQF-007 - BITMINDS - Fin
	
	public String getExpediente() {
		return expediente;
	}
	public void setExpediente(String expediente) {
		this.expediente = expediente;
	}
	public String getNroITF() {
		return nroITF;
	}
	public void setNroITF(String nroITF) {
		this.nroITF = nroITF;
	}
	public String getNombreUnidad() {
		return nombreUnidad;
	}
	public void setNombreUnidad(String nombreUnidad) {
		this.nombreUnidad = nombreUnidad;
	}
	public Long getEstadoHidrocarburo() {
		return estadoHidrocarburo;
	}
	public void setEstadoHidrocarburo(Long estadoHidrocarburo) {
		this.estadoHidrocarburo = estadoHidrocarburo;
	}
	public Long getActividad() {
		return actividad;
	}
	public void setActividad(Long actividad) {
		this.actividad = actividad;
	}
	public String getTipoDoc() {
		return tipoDoc;
	}
	public void setTipoDoc(String tipoDoc) {
		this.tipoDoc = tipoDoc;
	}
	
	public String getProducto() {
		return producto;
	}
	
	public void setProducto(String producto) {
		this.producto = producto;
	}
	
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public String getDescripcionComponenteAlm() {
		return descripcionComponenteAlm;
	}
	public void setDescripcionComponenteAlm(String descripcionComponenteAlm) {
		this.descripcionComponenteAlm = descripcionComponenteAlm;
	}
	public String getNroDoc() {
		return nroDoc;
	}
	public void setNroDoc(String nroDoc) {
		this.nroDoc = nroDoc;
	}
	
	public String getCodigoOsinerg() {
		return codigoOsinerg;
	}
	public void setCodigoOsinerg(String codigoOsinerg) {
		this.codigoOsinerg = codigoOsinerg;
	}
	public String getNroPlaca() {
		return nroPlaca;
	}
	public void setNroPlaca(String nroPlaca) {
		this.nroPlaca = nroPlaca;
	}
	public String getRegistroHidrocarburos() {
		return registroHidrocarburos;
	}
	public void setRegistroHidrocarburos(String registroHidrocarburos) {
		this.registroHidrocarburos = registroHidrocarburos;
	}
	public String getRazonSocial() {
		return razonSocial;
	}
	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}
	public String getDireccionOperativa() {
		return direccionOperativa;
	}
	public void setDireccionOperativa(String direccionOperativa) {
		this.direccionOperativa = direccionOperativa;
	}
	public String getIdDepartamento() {
		return idDepartamento;
	}
	public void setIdDepartamento(String idDepartamento) {
		this.idDepartamento = idDepartamento;
	}
	public String getIdProvincia() {
		return idProvincia;
	}
	public void setIdProvincia(String idProvincia) {
		this.idProvincia = idProvincia;
	}
	public String getIdDistrito() {
		return idDistrito;
	}
	public void setIdDistrito(String idDistrito) {
		this.idDistrito = idDistrito;
	}
	
	public String getCadIdUnidadSupervisada() {
		return cadIdUnidadSupervisada;
	}
	public void setCadIdUnidadSupervisada(String cadIdUnidadSupervisada) {
		this.cadIdUnidadSupervisada = cadIdUnidadSupervisada;
	}
	/* OSINE_SFS-480 - RSIS 04 - Inicio */
	public Integer getStartIndex() {
		return startIndex;
	}
	public void setStartIndex(Integer startIndex) {
		this.startIndex = startIndex;
	}
	public Integer getResultsNumber() {
		return resultsNumber;
	}
	public void setResultsNumber(Integer resultsNumber) {
		this.resultsNumber = resultsNumber;
	}
	public String getCodigosActividad() {
		return codigosActividad;
	}
	public void setCodigosActividad(String codigosActividad) {
		this.codigosActividad = codigosActividad;
	}
	/* OSINE_SFS-480 - RSIS 04 - Fin */
	public String getRuc() {
		return ruc;
	}
	public void setRuc(String ruc) {
		this.ruc = ruc;
	}
	// REQF-007 - BITMINDS - Inicio
	public Long getIdSector() {
		return idSector;
	}

	public void setIdSector(Long idSector) {
		this.idSector = idSector;
	}

	public Long getIdSubSector() {
		return idSubSector;
	}

	public void setIdSubSector(Long idSubSector) {
		this.idSubSector = idSubSector;
	}

	public Long getIdActividad() {
		return idActividad;
	}

	public void setIdActividad(Long idActividad) {
		this.idActividad = idActividad;
	}

	public Long getIdAgenteInstalacion() {
		return idAgenteInstalacion;
	}

	public void setIdAgenteInstalacion(Long idAgenteInstalacion) {
		this.idAgenteInstalacion = idAgenteInstalacion;
	}

    public Long getIdComponenteAlmacenamiento() {
        return idComponenteAlmacenamiento;
    }

    public void setIdComponenteAlmacenamiento(Long idComponenteAlmacenamiento) {
        this.idComponenteAlmacenamiento = idComponenteAlmacenamiento;
    }

    public String getNumeroSerie() {
		return numeroSerie;
	}

	public void setNumeroSerie(String numeroSerie) {
		this.numeroSerie = numeroSerie;
	}

	public Long getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(Long idProducto) {
		this.idProducto = idProducto;
	}
	
	public String getTipoRevisionSolicitud() {
		return tipoRevisionSolicitud;
	}
	public void setTipoRevisionSolicitud(String tipoRevisionSolicitud) {
		this.tipoRevisionSolicitud = tipoRevisionSolicitud;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public String getEstado2() {
		return estado2;
	}
	public void setEstado2(String estado2) {
		this.estado2 = estado2;
	}
	public String getFecD() {
		return fecD;
	}
	public void setFecD(String fecD) {
		this.fecD = fecD;
	}
	public String getDepartamento() {
		return departamento;
	}
	public void setDepartamento(String departamento) {
		this.departamento = departamento;
	}
	public String getProvincia() {
		return provincia;
	}
	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}
	public String getDistrito() {
		return distrito;
	}
	public void setDistrito(String distrito) {
		this.distrito = distrito;
	}
	
	// REQF-007 - BITMINDS - Final
}
