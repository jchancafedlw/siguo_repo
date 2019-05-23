package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class RegistroDiarioInventarioCombustiblesDTO implements Serializable {
	
	private static final long serialVersionUID = 20190222003L;

    private Long idRegistroDiarioInventarioCombustibles;
    private Long idUnidadSupervisada;
    private String codigoOsinergminUnidadSupervisada;
    private String nombreUnidadSupervisada;
    private String rucUnidadSupervisada;
    private Long idProducto;
    private String codigoProducto;
    private String nombreProducto;
    private Long idAlmacenamiento;
    private Long idCompartimiento;
    private String nombreComponenteAlmacenamiento;
    private Long idTipoCanalMaestro;
    private String codigoTipoCanalMaestro;
    private String nombreTipoCanalMaestro;
    private String periodoRegistroDiarioInventarioCombustibles;
    private Date fechaCorteRegistroDiarioInventarioCombustibles;
    private String soloFechaCorteRegistroDiarioInventarioCombustibles;
    private String soloHoraCorteRegistroDiarioInventarioCombustibles;
    private Date fechaRegistroDiarioInventarioCombustibles;
    private String usuarioRegistroDiarioInventarioCombustibles;
    private BigDecimal existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles;
    private BigDecimal comprasRegistroDiarioInventarioCombustibles;
    private BigDecimal ventasRegistroDiarioInventarioCombustibles;
    private BigDecimal existenciaTeoricaActualRegistroDiarioInventarioCombustibles;
    private BigDecimal existenciaFisicaActualRegistroDiarioInventarioCombustibles;
    private BigDecimal diferenciaExistenciasRegistroDiarioInventarioCombustibles;
    private BigDecimal devolucionesRegistroDiarioInventarioCombustibles;
    private String observacionesRegistroDiarioInventarioCombustibles;
    private Integer numeroCorreccionesRegistroDiarioInventarioCombustibles;
    private String fueraPlazoRegistroDiarioInventarioCombustibles;
    private String fueraRangoHoraCorteRegistroDiarioInventarioCombustibles;
    private String estadoRegistroDiarioInventarioCombustibles;
    private String nombreEstadoRegistroDiarioInventarioCombustibles;
    private String usuario;
    private String terminal;
    private Boolean anular;
    private Boolean enviarCorreoExcedeDiferenciaMaximaExistencias;
    private String numeroRho;
    private Long idEstadoRho;
    private String nombreEstadoRho;
    
	public Long getIdRegistroDiarioInventarioCombustibles() {
		return idRegistroDiarioInventarioCombustibles;
	}

	public void setIdRegistroDiarioInventarioCombustibles(
			Long idRegistroDiarioInventarioCombustibles) {
		this.idRegistroDiarioInventarioCombustibles = idRegistroDiarioInventarioCombustibles;
	}
	public Long getIdUnidadSupervisada() {
		return idUnidadSupervisada;
	}

	public void setIdUnidadSupervisada(Long idUnidadSupervisada) {
		this.idUnidadSupervisada = idUnidadSupervisada;
	}

	public String getCodigoOsinergminUnidadSupervisada() {
		return codigoOsinergminUnidadSupervisada;
	}

	public void setCodigoOsinergminUnidadSupervisada(
			String codigoOsinergminUnidadSupervisada) {
		this.codigoOsinergminUnidadSupervisada = codigoOsinergminUnidadSupervisada;
	}

	public String getNombreUnidadSupervisada() {
		return nombreUnidadSupervisada;
	}

	public void setNombreUnidadSupervisada(String nombreUnidadSupervisada) {
		this.nombreUnidadSupervisada = nombreUnidadSupervisada;
	}

	public String getRucUnidadSupervisada() {
		return rucUnidadSupervisada;
	}

	public void setRucUnidadSupervisada(String rucUnidadSupervisada) {
		this.rucUnidadSupervisada = rucUnidadSupervisada;
	}

	public Long getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(Long idProducto) {
		this.idProducto = idProducto;
	}

	public String getCodigoProducto() {
		return codigoProducto;
	}

	public void setCodigoProducto(String codigoProducto) {
		this.codigoProducto = codigoProducto;
	}

	public String getNombreProducto() {
		return nombreProducto;
	}

	public void setNombreProducto(String nombreProducto) {
		this.nombreProducto = nombreProducto;
	}

	public Long getIdAlmacenamiento() {
		return idAlmacenamiento;
	}

	public void setIdAlmacenamiento(Long idAlmacenamiento) {
		this.idAlmacenamiento = idAlmacenamiento;
	}

	public Long getIdCompartimiento() {
		return idCompartimiento;
	}

	public void setIdCompartimiento(Long idCompartimiento) {
		this.idCompartimiento = idCompartimiento;
	}

	public String getNombreComponenteAlmacenamiento() {
		return nombreComponenteAlmacenamiento;
	}

	public void setNombreComponenteAlmacenamiento(
			String nombreComponenteAlmacenamiento) {
		this.nombreComponenteAlmacenamiento = nombreComponenteAlmacenamiento;
	}

	public Long getIdTipoCanalMaestro() {
		return idTipoCanalMaestro;
	}

	public void setIdTipoCanalMaestro(Long idTipoCanalMaestro) {
		this.idTipoCanalMaestro = idTipoCanalMaestro;
	}

	public String getCodigoTipoCanalMaestro() {
		return codigoTipoCanalMaestro;
	}

	public void setCodigoTipoCanalMaestro(String codigoTipoCanalMaestro) {
		this.codigoTipoCanalMaestro = codigoTipoCanalMaestro;
	}

	public String getNombreTipoCanalMaestro() {
		return nombreTipoCanalMaestro;
	}

	public void setNombreTipoCanalMaestro(String nombreTipoCanalMaestro) {
		this.nombreTipoCanalMaestro = nombreTipoCanalMaestro;
	}

	public String getPeriodoRegistroDiarioInventarioCombustibles() {
		return periodoRegistroDiarioInventarioCombustibles;
	}

	public void setPeriodoRegistroDiarioInventarioCombustibles(
			String periodoRegistroDiarioInventarioCombustibles) {
		this.periodoRegistroDiarioInventarioCombustibles = periodoRegistroDiarioInventarioCombustibles;
	}

	public Date getFechaCorteRegistroDiarioInventarioCombustibles() {
		return fechaCorteRegistroDiarioInventarioCombustibles;
	}

	public void setFechaCorteRegistroDiarioInventarioCombustibles(
			Date fechaCorteRegistroDiarioInventarioCombustibles) {
		this.fechaCorteRegistroDiarioInventarioCombustibles = fechaCorteRegistroDiarioInventarioCombustibles;
	}

	public String getSoloFechaCorteRegistroDiarioInventarioCombustibles() {
		return soloFechaCorteRegistroDiarioInventarioCombustibles;
	}

	public void setSoloFechaCorteRegistroDiarioInventarioCombustibles(
			String soloFechaCorteRegistroDiarioInventarioCombustibles) {
		this.soloFechaCorteRegistroDiarioInventarioCombustibles = soloFechaCorteRegistroDiarioInventarioCombustibles;
	}

	public String getSoloHoraCorteRegistroDiarioInventarioCombustibles() {
		return soloHoraCorteRegistroDiarioInventarioCombustibles;
	}

	public void setSoloHoraCorteRegistroDiarioInventarioCombustibles(
			String soloHoraCorteRegistroDiarioInventarioCombustibles) {
		this.soloHoraCorteRegistroDiarioInventarioCombustibles = soloHoraCorteRegistroDiarioInventarioCombustibles;
	}

	public Date getFechaRegistroDiarioInventarioCombustibles() {
		return fechaRegistroDiarioInventarioCombustibles;
	}

	public void setFechaRegistroDiarioInventarioCombustibles(
			Date fechaRegistroDiarioInventarioCombustibles) {
		this.fechaRegistroDiarioInventarioCombustibles = fechaRegistroDiarioInventarioCombustibles;
	}

	public String getUsuarioRegistroDiarioInventarioCombustibles() {
		return usuarioRegistroDiarioInventarioCombustibles;
	}

	public void setUsuarioRegistroDiarioInventarioCombustibles(
			String usuarioRegistroDiarioInventarioCombustibles) {
		this.usuarioRegistroDiarioInventarioCombustibles = usuarioRegistroDiarioInventarioCombustibles;
	}

	public BigDecimal getExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles() {
		return existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles;
	}

	public void setExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles(
			BigDecimal existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles) {
		this.existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles = existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles;
	}

	public BigDecimal getComprasRegistroDiarioInventarioCombustibles() {
		return comprasRegistroDiarioInventarioCombustibles;
	}

	public void setComprasRegistroDiarioInventarioCombustibles(
			BigDecimal comprasRegistroDiarioInventarioCombustibles) {
		this.comprasRegistroDiarioInventarioCombustibles = comprasRegistroDiarioInventarioCombustibles;
	}

	public BigDecimal getVentasRegistroDiarioInventarioCombustibles() {
		return ventasRegistroDiarioInventarioCombustibles;
	}

	public void setVentasRegistroDiarioInventarioCombustibles(
			BigDecimal ventasRegistroDiarioInventarioCombustibles) {
		this.ventasRegistroDiarioInventarioCombustibles = ventasRegistroDiarioInventarioCombustibles;
	}

	public BigDecimal getExistenciaTeoricaActualRegistroDiarioInventarioCombustibles() {
		return existenciaTeoricaActualRegistroDiarioInventarioCombustibles;
	}

	public void setExistenciaTeoricaActualRegistroDiarioInventarioCombustibles(
			BigDecimal existenciaTeoricaActualRegistroDiarioInventarioCombustibles) {
		this.existenciaTeoricaActualRegistroDiarioInventarioCombustibles = existenciaTeoricaActualRegistroDiarioInventarioCombustibles;
	}

	public BigDecimal getExistenciaFisicaActualRegistroDiarioInventarioCombustibles() {
		return existenciaFisicaActualRegistroDiarioInventarioCombustibles;
	}

	public void setExistenciaFisicaActualRegistroDiarioInventarioCombustibles(
			BigDecimal existenciaFisicaActualRegistroDiarioInventarioCombustibles) {
		this.existenciaFisicaActualRegistroDiarioInventarioCombustibles = existenciaFisicaActualRegistroDiarioInventarioCombustibles;
	}

	public BigDecimal getDiferenciaExistenciasRegistroDiarioInventarioCombustibles() {
		return diferenciaExistenciasRegistroDiarioInventarioCombustibles;
	}

	public void setDiferenciaExistenciasRegistroDiarioInventarioCombustibles(
			BigDecimal diferenciaExistenciasRegistroDiarioInventarioCombustibles) {
		this.diferenciaExistenciasRegistroDiarioInventarioCombustibles = diferenciaExistenciasRegistroDiarioInventarioCombustibles;
	}

	public BigDecimal getDevolucionesRegistroDiarioInventarioCombustibles() {
		return devolucionesRegistroDiarioInventarioCombustibles;
	}

	public void setDevolucionesRegistroDiarioInventarioCombustibles(
			BigDecimal devolucionesRegistroDiarioInventarioCombustibles) {
		this.devolucionesRegistroDiarioInventarioCombustibles = devolucionesRegistroDiarioInventarioCombustibles;
	}

	public String getObservacionesRegistroDiarioInventarioCombustibles() {
		return observacionesRegistroDiarioInventarioCombustibles;
	}

	public void setObservacionesRegistroDiarioInventarioCombustibles(
			String observacionesRegistroDiarioInventarioCombustibles) {
		this.observacionesRegistroDiarioInventarioCombustibles = observacionesRegistroDiarioInventarioCombustibles;
	}

	public Integer getNumeroCorreccionesRegistroDiarioInventarioCombustibles() {
		return numeroCorreccionesRegistroDiarioInventarioCombustibles;
	}

	public void setNumeroCorreccionesRegistroDiarioInventarioCombustibles(
			Integer numeroCorreccionesRegistroDiarioInventarioCombustibles) {
		this.numeroCorreccionesRegistroDiarioInventarioCombustibles = numeroCorreccionesRegistroDiarioInventarioCombustibles;
	}

	public String getFueraPlazoRegistroDiarioInventarioCombustibles() {
		return fueraPlazoRegistroDiarioInventarioCombustibles;
	}

	public void setFueraPlazoRegistroDiarioInventarioCombustibles(
			String fueraPlazoRegistroDiarioInventarioCombustibles) {
		this.fueraPlazoRegistroDiarioInventarioCombustibles = fueraPlazoRegistroDiarioInventarioCombustibles;
	}

	public String getFueraRangoHoraCorteRegistroDiarioInventarioCombustibles() {
		return fueraRangoHoraCorteRegistroDiarioInventarioCombustibles;
	}

	public void setFueraRangoHoraCorteRegistroDiarioInventarioCombustibles(
			String fueraRangoHoraCorteRegistroDiarioInventarioCombustibles) {
		this.fueraRangoHoraCorteRegistroDiarioInventarioCombustibles = fueraRangoHoraCorteRegistroDiarioInventarioCombustibles;
	}
	
	public String getEstadoRegistroDiarioInventarioCombustibles() {
		return estadoRegistroDiarioInventarioCombustibles;
	}

	public void setEstadoRegistroDiarioInventarioCombustibles(
			String estadoRegistroDiarioInventarioCombustibles) {
		this.estadoRegistroDiarioInventarioCombustibles = estadoRegistroDiarioInventarioCombustibles;
	}

	public String getNombreEstadoRegistroDiarioInventarioCombustibles() {
		return nombreEstadoRegistroDiarioInventarioCombustibles;
	}

	public void setNombreEstadoRegistroDiarioInventarioCombustibles(
			String nombreEstadoRegistroDiarioInventarioCombustibles) {
		this.nombreEstadoRegistroDiarioInventarioCombustibles = nombreEstadoRegistroDiarioInventarioCombustibles;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getTerminal() {
		return terminal;
	}

	public void setTerminal(String terminal) {
		this.terminal = terminal;
	}

	public Boolean getAnular() {
		return anular;
	}

	public void setAnular(Boolean anular) {
		this.anular = anular;
	}

	public Boolean getEnviarCorreoExcedeDiferenciaMaximaExistencias() {
		return enviarCorreoExcedeDiferenciaMaximaExistencias;
	}

	public void setEnviarCorreoExcedeDiferenciaMaximaExistencias(
			Boolean enviarCorreoExcedeDiferenciaMaximaExistencias) {
		this.enviarCorreoExcedeDiferenciaMaximaExistencias = enviarCorreoExcedeDiferenciaMaximaExistencias;
	}

	public String getNumeroRho() {
		return numeroRho;
	}

	public void setNumeroRho(String numeroRho) {
		this.numeroRho = numeroRho;
	}

	public Long getIdEstadoRho() {
		return idEstadoRho;
	}

	public void setIdEstadoRho(Long idEstadoRho) {
		this.idEstadoRho = idEstadoRho;
	}

	public String getNombreEstadoRho() {
		return nombreEstadoRho;
	}

	public void setNombreEstadoRho(String nombreEstadoRho) {
		this.nombreEstadoRho = nombreEstadoRho;
	}
	
	@Override
    public String toString() {
        return "RegistroDiarioInventarioCombustiblesDTO{" + "idRegistroDiarioInventarioCombustibles=" + idRegistroDiarioInventarioCombustibles + '}';
    }

}
