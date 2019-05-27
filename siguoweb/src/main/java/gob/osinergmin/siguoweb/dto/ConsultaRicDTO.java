package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class ConsultaRicDTO implements Serializable {
	
	private static final long serialVersionUID = 20190222005L;

	private Long idHistorialRegistroDiarioInventarioCombustibles;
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
    private Long idTipoOperacionMaestro;
    private String codigoTipoOperacionMaestro;
    private String nombreTipoOperacionMaestro;
    private String cambioPeriodoRegistroDiarioInventarioCombustibles;
    private String nombreCambioPeriodoRegistroDiarioInventarioCombustibles;
    private String periodoRegistroDiarioInventarioCombustibles;
    private String cambioFechaCorteRegistroDiarioInventarioCombustibles;
    private String nombreCambioFechaCorteRegistroDiarioInventarioCombustibles;
    private Date fechaCorteRegistroDiarioInventarioCombustibles;
    private String horaCorteRegistroDiarioInventarioCombustibles;
    private Date fechaRegistroDiarioInventarioCombustibles;
    private String usuarioRegistroDiarioInventarioCombustibles;
    private String cambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles;
    private String nombreCambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles;
    private BigDecimal existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles;
    private String cambioComprasRegistroDiarioInventarioCombustibles;
    private String nombreCambioComprasRegistroDiarioInventarioCombustibles;
    private BigDecimal comprasRegistroDiarioInventarioCombustibles;
    private String cambioVentasRegistroDiarioInventarioCombustibles;
    private String nombreCambioVentasRegistroDiarioInventarioCombustibles;
    private BigDecimal ventasRegistroDiarioInventarioCombustibles;
    private String cambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles;
    private String nombreCambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles;
    private BigDecimal existenciaTeoricaActualRegistroDiarioInventarioCombustibles;
    private String cambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles;
    private String nombreCambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles;
    private BigDecimal existenciaFisicaActualRegistroDiarioInventarioCombustibles;
    private String cambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles;
    private String nombreCambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles;
    private BigDecimal diferenciaExistenciasRegistroDiarioInventarioCombustibles;
    private String cambioDevolucionesRegistroDiarioInventarioCombustibles;
    private String nombreCambioDevolucionesRegistroDiarioInventarioCombustibles;
    private BigDecimal devolucionesRegistroDiarioInventarioCombustibles;
    private String observacionesRegistroDiarioInventarioCombustibles;
    private String observacionesHistorialRegistroDiarioInventarioCombustibles;
    private Integer numeroCorreccionesRegistroDiarioInventarioCombustibles;
    private String fueraRangoHoraCorteRegistroDiarioInventarioCombustibles;
    private String nombreFueraRangoHoraCorteRegistroDiarioInventarioCombustibles;
    private String fueraPlazoRegistroDiarioInventarioCombustibles;
    private String nombreFueraPlazoRegistroDiarioInventarioCombustibles;
    private String vigenteHistorialRegistroDiarioInventarioCombustibles;
    private String nombreVigenteHistorialRegistroDiarioInventarioCombustibles;
    private String estadoRegistroDiarioInventarioCombustibles;
    private String nombreEstadoRegistroDiarioInventarioCombustibles;
    private String estadoHistorialRegistroDiarioInventarioCombustibles;
    private String nombreEstadoHistorialRegistroDiarioInventarioCombustibles;
    private Long idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
    private String tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
    private String nombreTipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
    private Long numeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada;
    private Long numeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada;
    private Long numeroModificacionesRegistroDiarioInventarioCombustibles;
    private String estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
    private String nombreEstadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
    private String numeroRho;
    private Long idEstadoRho;
    private String nombreEstadoRho;
    private String fechaCorteRegistroDiarioInventarioCombustiblesString;
    private Integer idCausalBloqueoCapacidadCompraScop;
    private String tipoOperacionModificacionCapacidadCompraScop;
    private String fechaOperacionModificacionCapacidadCompraScopString;
    private String capacidadImplicadaOperacionModificacionCapacidadCompraScopString;
    private String estadoCausalBloqueoCapacidadCompraScop;
    private String estadoOperacionModificacionCapacidadCompraScop;
    private String usuario;
    private String terminal;
    private Boolean anular;
    
    public ConsultaRicDTO() {
    } 
    
    public ConsultaRicDTO(Long idUnidadSupervisada, String codigoOsinergminUnidadSupervisada,String nombreUnidadSupervisada, Long idProducto, String nombreProducto, Long numeroModificacionesRegistroDiarioInventarioCombustibles){
		this.idUnidadSupervisada = idUnidadSupervisada;
		this.codigoOsinergminUnidadSupervisada = codigoOsinergminUnidadSupervisada;
		this.nombreUnidadSupervisada = nombreUnidadSupervisada;
		this.idProducto = idProducto;
		this.nombreProducto = nombreProducto;
		this.numeroModificacionesRegistroDiarioInventarioCombustibles = numeroModificacionesRegistroDiarioInventarioCombustibles;
	}
    
    public ConsultaRicDTO(Long idUnidadSupervisada, String codigoOsinergminUnidadSupervisada,String nombreUnidadSupervisada, Long numeroModificacionesRegistroDiarioInventarioCombustibles){
		this.idUnidadSupervisada = idUnidadSupervisada;
		this.codigoOsinergminUnidadSupervisada = codigoOsinergminUnidadSupervisada;
		this.nombreUnidadSupervisada = nombreUnidadSupervisada;
		this.numeroModificacionesRegistroDiarioInventarioCombustibles = numeroModificacionesRegistroDiarioInventarioCombustibles;
	}
    
	public Long getIdHistorialRegistroDiarioInventarioCombustibles() {
		return idHistorialRegistroDiarioInventarioCombustibles;
	}

	public void setIdHistorialRegistroDiarioInventarioCombustibles(
			Long idHistorialRegistroDiarioInventarioCombustibles) {
		this.idHistorialRegistroDiarioInventarioCombustibles = idHistorialRegistroDiarioInventarioCombustibles;
	}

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

	public Long getIdTipoOperacionMaestro() {
		return idTipoOperacionMaestro;
	}

	public void setIdTipoOperacionMaestro(Long idTipoOperacionMaestro) {
		this.idTipoOperacionMaestro = idTipoOperacionMaestro;
	}

	public String getCodigoTipoOperacionMaestro() {
		return codigoTipoOperacionMaestro;
	}

	public void setCodigoTipoOperacionMaestro(String codigoTipoOperacionMaestro) {
		this.codigoTipoOperacionMaestro = codigoTipoOperacionMaestro;
	}

	public String getNombreTipoOperacionMaestro() {
		return nombreTipoOperacionMaestro;
	}

	public void setNombreTipoOperacionMaestro(String nombreTipoOperacionMaestro) {
		this.nombreTipoOperacionMaestro = nombreTipoOperacionMaestro;
	}

	public String getCambioPeriodoRegistroDiarioInventarioCombustibles() {
		return cambioPeriodoRegistroDiarioInventarioCombustibles;
	}

	public void setCambioPeriodoRegistroDiarioInventarioCombustibles(
			String cambioPeriodoRegistroDiarioInventarioCombustibles) {
		this.cambioPeriodoRegistroDiarioInventarioCombustibles = cambioPeriodoRegistroDiarioInventarioCombustibles;
	}

	public String getNombreCambioPeriodoRegistroDiarioInventarioCombustibles() {
		return nombreCambioPeriodoRegistroDiarioInventarioCombustibles;
	}

	public void setNombreCambioPeriodoRegistroDiarioInventarioCombustibles(
			String nombreCambioPeriodoRegistroDiarioInventarioCombustibles) {
		this.nombreCambioPeriodoRegistroDiarioInventarioCombustibles = nombreCambioPeriodoRegistroDiarioInventarioCombustibles;
	}

	public String getPeriodoRegistroDiarioInventarioCombustibles() {
		return periodoRegistroDiarioInventarioCombustibles;
	}

	public void setPeriodoRegistroDiarioInventarioCombustibles(
			String periodoRegistroDiarioInventarioCombustibles) {
		this.periodoRegistroDiarioInventarioCombustibles = periodoRegistroDiarioInventarioCombustibles;
	}

	public String getCambioFechaCorteRegistroDiarioInventarioCombustibles() {
		return cambioFechaCorteRegistroDiarioInventarioCombustibles;
	}

	public void setCambioFechaCorteRegistroDiarioInventarioCombustibles(
			String cambioFechaCorteRegistroDiarioInventarioCombustibles) {
		this.cambioFechaCorteRegistroDiarioInventarioCombustibles = cambioFechaCorteRegistroDiarioInventarioCombustibles;
	}

	public String getNombreCambioFechaCorteRegistroDiarioInventarioCombustibles() {
		return nombreCambioFechaCorteRegistroDiarioInventarioCombustibles;
	}

	public void setNombreCambioFechaCorteRegistroDiarioInventarioCombustibles(
			String nombreCambioFechaCorteRegistroDiarioInventarioCombustibles) {
		this.nombreCambioFechaCorteRegistroDiarioInventarioCombustibles = nombreCambioFechaCorteRegistroDiarioInventarioCombustibles;
	}

	public Date getFechaCorteRegistroDiarioInventarioCombustibles() {
		return fechaCorteRegistroDiarioInventarioCombustibles;
	}

	public void setFechaCorteRegistroDiarioInventarioCombustibles(
			Date fechaCorteRegistroDiarioInventarioCombustibles) {
		this.fechaCorteRegistroDiarioInventarioCombustibles = fechaCorteRegistroDiarioInventarioCombustibles;
	}

	public String getHoraCorteRegistroDiarioInventarioCombustibles() {
		return horaCorteRegistroDiarioInventarioCombustibles;
	}

	public void setHoraCorteRegistroDiarioInventarioCombustibles(
			String horaCorteRegistroDiarioInventarioCombustibles) {
		this.horaCorteRegistroDiarioInventarioCombustibles = horaCorteRegistroDiarioInventarioCombustibles;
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

	public String getCambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles() {
		return cambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles;
	}

	public void setCambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles(
			String cambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles) {
		this.cambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles = cambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles;
	}

	public String getNombreCambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles() {
		return nombreCambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles;
	}

	public void setNombreCambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles(
			String nombreCambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles) {
		this.nombreCambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles = nombreCambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles;
	}

	public BigDecimal getExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles() {
		return existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles;
	}

	public void setExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles(
			BigDecimal existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles) {
		this.existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles = existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles;
	}

	public String getCambioComprasRegistroDiarioInventarioCombustibles() {
		return cambioComprasRegistroDiarioInventarioCombustibles;
	}

	public void setCambioComprasRegistroDiarioInventarioCombustibles(
			String cambioComprasRegistroDiarioInventarioCombustibles) {
		this.cambioComprasRegistroDiarioInventarioCombustibles = cambioComprasRegistroDiarioInventarioCombustibles;
	}

	public String getNombreCambioComprasRegistroDiarioInventarioCombustibles() {
		return nombreCambioComprasRegistroDiarioInventarioCombustibles;
	}

	public void setNombreCambioComprasRegistroDiarioInventarioCombustibles(
			String nombreCambioComprasRegistroDiarioInventarioCombustibles) {
		this.nombreCambioComprasRegistroDiarioInventarioCombustibles = nombreCambioComprasRegistroDiarioInventarioCombustibles;
	}

	public BigDecimal getComprasRegistroDiarioInventarioCombustibles() {
		return comprasRegistroDiarioInventarioCombustibles;
	}

	public void setComprasRegistroDiarioInventarioCombustibles(
			BigDecimal comprasRegistroDiarioInventarioCombustibles) {
		this.comprasRegistroDiarioInventarioCombustibles = comprasRegistroDiarioInventarioCombustibles;
	}

	public String getCambioVentasRegistroDiarioInventarioCombustibles() {
		return cambioVentasRegistroDiarioInventarioCombustibles;
	}

	public void setCambioVentasRegistroDiarioInventarioCombustibles(
			String cambioVentasRegistroDiarioInventarioCombustibles) {
		this.cambioVentasRegistroDiarioInventarioCombustibles = cambioVentasRegistroDiarioInventarioCombustibles;
	}

	public String getNombreCambioVentasRegistroDiarioInventarioCombustibles() {
		return nombreCambioVentasRegistroDiarioInventarioCombustibles;
	}

	public void setNombreCambioVentasRegistroDiarioInventarioCombustibles(
			String nombreCambioVentasRegistroDiarioInventarioCombustibles) {
		this.nombreCambioVentasRegistroDiarioInventarioCombustibles = nombreCambioVentasRegistroDiarioInventarioCombustibles;
	}

	public BigDecimal getVentasRegistroDiarioInventarioCombustibles() {
		return ventasRegistroDiarioInventarioCombustibles;
	}

	public void setVentasRegistroDiarioInventarioCombustibles(
			BigDecimal ventasRegistroDiarioInventarioCombustibles) {
		this.ventasRegistroDiarioInventarioCombustibles = ventasRegistroDiarioInventarioCombustibles;
	}

	public String getCambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles() {
		return cambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles;
	}

	public void setCambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles(
			String cambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles) {
		this.cambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles = cambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles;
	}

	public String getNombreCambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles() {
		return nombreCambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles;
	}

	public void setNombreCambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles(
			String nombreCambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles) {
		this.nombreCambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles = nombreCambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles;
	}

	public BigDecimal getExistenciaTeoricaActualRegistroDiarioInventarioCombustibles() {
		return existenciaTeoricaActualRegistroDiarioInventarioCombustibles;
	}

	public void setExistenciaTeoricaActualRegistroDiarioInventarioCombustibles(
			BigDecimal existenciaTeoricaActualRegistroDiarioInventarioCombustibles) {
		this.existenciaTeoricaActualRegistroDiarioInventarioCombustibles = existenciaTeoricaActualRegistroDiarioInventarioCombustibles;
	}

	public String getCambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles() {
		return cambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles;
	}

	public void setCambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles(
			String cambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles) {
		this.cambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles = cambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles;
	}

	public String getNombreCambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles() {
		return nombreCambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles;
	}

	public void setNombreCambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles(
			String nombreCambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles) {
		this.nombreCambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles = nombreCambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles;
	}

	public BigDecimal getExistenciaFisicaActualRegistroDiarioInventarioCombustibles() {
		return existenciaFisicaActualRegistroDiarioInventarioCombustibles;
	}

	public void setExistenciaFisicaActualRegistroDiarioInventarioCombustibles(
			BigDecimal existenciaFisicaActualRegistroDiarioInventarioCombustibles) {
		this.existenciaFisicaActualRegistroDiarioInventarioCombustibles = existenciaFisicaActualRegistroDiarioInventarioCombustibles;
	}

	public String getCambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles() {
		return cambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles;
	}

	public void setCambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles(
			String cambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles) {
		this.cambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles = cambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles;
	}

	public String getNombreCambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles() {
		return nombreCambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles;
	}

	public void setNombreCambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles(
			String nombreCambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles) {
		this.nombreCambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles = nombreCambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles;
	}

	public BigDecimal getDiferenciaExistenciasRegistroDiarioInventarioCombustibles() {
		return diferenciaExistenciasRegistroDiarioInventarioCombustibles;
	}

	public void setDiferenciaExistenciasRegistroDiarioInventarioCombustibles(
			BigDecimal diferenciaExistenciasRegistroDiarioInventarioCombustibles) {
		this.diferenciaExistenciasRegistroDiarioInventarioCombustibles = diferenciaExistenciasRegistroDiarioInventarioCombustibles;
	}

	public String getCambioDevolucionesRegistroDiarioInventarioCombustibles() {
		return cambioDevolucionesRegistroDiarioInventarioCombustibles;
	}

	public void setCambioDevolucionesRegistroDiarioInventarioCombustibles(
			String cambioDevolucionesRegistroDiarioInventarioCombustibles) {
		this.cambioDevolucionesRegistroDiarioInventarioCombustibles = cambioDevolucionesRegistroDiarioInventarioCombustibles;
	}

	public String getNombreCambioDevolucionesRegistroDiarioInventarioCombustibles() {
		return nombreCambioDevolucionesRegistroDiarioInventarioCombustibles;
	}

	public void setNombreCambioDevolucionesRegistroDiarioInventarioCombustibles(
			String nombreCambioDevolucionesRegistroDiarioInventarioCombustibles) {
		this.nombreCambioDevolucionesRegistroDiarioInventarioCombustibles = nombreCambioDevolucionesRegistroDiarioInventarioCombustibles;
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

	public String getObservacionesHistorialRegistroDiarioInventarioCombustibles() {
		return observacionesHistorialRegistroDiarioInventarioCombustibles;
	}

	public void setObservacionesHistorialRegistroDiarioInventarioCombustibles(
			String observacionesHistorialRegistroDiarioInventarioCombustibles) {
		this.observacionesHistorialRegistroDiarioInventarioCombustibles = observacionesHistorialRegistroDiarioInventarioCombustibles;
	}

	public Integer getNumeroCorreccionesRegistroDiarioInventarioCombustibles() {
		return numeroCorreccionesRegistroDiarioInventarioCombustibles;
	}

	public void setNumeroCorreccionesRegistroDiarioInventarioCombustibles(
			Integer numeroCorreccionesRegistroDiarioInventarioCombustibles) {
		this.numeroCorreccionesRegistroDiarioInventarioCombustibles = numeroCorreccionesRegistroDiarioInventarioCombustibles;
	}

	public String getFueraRangoHoraCorteRegistroDiarioInventarioCombustibles() {
		return fueraRangoHoraCorteRegistroDiarioInventarioCombustibles;
	}

	public void setFueraRangoHoraCorteRegistroDiarioInventarioCombustibles(
			String fueraRangoHoraCorteRegistroDiarioInventarioCombustibles) {
		this.fueraRangoHoraCorteRegistroDiarioInventarioCombustibles = fueraRangoHoraCorteRegistroDiarioInventarioCombustibles;
	}

	public String getNombreFueraRangoHoraCorteRegistroDiarioInventarioCombustibles() {
		return nombreFueraRangoHoraCorteRegistroDiarioInventarioCombustibles;
	}

	public void setNombreFueraRangoHoraCorteRegistroDiarioInventarioCombustibles(
			String nombreFueraRangoHoraCorteRegistroDiarioInventarioCombustibles) {
		this.nombreFueraRangoHoraCorteRegistroDiarioInventarioCombustibles = nombreFueraRangoHoraCorteRegistroDiarioInventarioCombustibles;
	}

	public String getFueraPlazoRegistroDiarioInventarioCombustibles() {
		return fueraPlazoRegistroDiarioInventarioCombustibles;
	}

	public void setFueraPlazoRegistroDiarioInventarioCombustibles(
			String fueraPlazoRegistroDiarioInventarioCombustibles) {
		this.fueraPlazoRegistroDiarioInventarioCombustibles = fueraPlazoRegistroDiarioInventarioCombustibles;
	}

	public String getNombreFueraPlazoRegistroDiarioInventarioCombustibles() {
		return nombreFueraPlazoRegistroDiarioInventarioCombustibles;
	}

	public void setNombreFueraPlazoRegistroDiarioInventarioCombustibles(
			String nombreFueraPlazoRegistroDiarioInventarioCombustibles) {
		this.nombreFueraPlazoRegistroDiarioInventarioCombustibles = nombreFueraPlazoRegistroDiarioInventarioCombustibles;
	}
	
	public String getVigenteHistorialRegistroDiarioInventarioCombustibles() {
		return vigenteHistorialRegistroDiarioInventarioCombustibles;
	}

	public void setVigenteHistorialRegistroDiarioInventarioCombustibles(
			String vigenteHistorialRegistroDiarioInventarioCombustibles) {
		this.vigenteHistorialRegistroDiarioInventarioCombustibles = vigenteHistorialRegistroDiarioInventarioCombustibles;
	}

	public String getNombreVigenteHistorialRegistroDiarioInventarioCombustibles() {
		return nombreVigenteHistorialRegistroDiarioInventarioCombustibles;
	}

	public void setNombreVigenteHistorialRegistroDiarioInventarioCombustibles(
			String nombreVigenteHistorialRegistroDiarioInventarioCombustibles) {
		this.nombreVigenteHistorialRegistroDiarioInventarioCombustibles = nombreVigenteHistorialRegistroDiarioInventarioCombustibles;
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

	public String getEstadoHistorialRegistroDiarioInventarioCombustibles() {
		return estadoHistorialRegistroDiarioInventarioCombustibles;
	}

	public void setEstadoHistorialRegistroDiarioInventarioCombustibles(
			String estadoHistorialRegistroDiarioInventarioCombustibles) {
		this.estadoHistorialRegistroDiarioInventarioCombustibles = estadoHistorialRegistroDiarioInventarioCombustibles;
	}

	public String getNombreEstadoHistorialRegistroDiarioInventarioCombustibles() {
		return nombreEstadoHistorialRegistroDiarioInventarioCombustibles;
	}

	public void setNombreEstadoHistorialRegistroDiarioInventarioCombustibles(
			String nombreEstadoHistorialRegistroDiarioInventarioCombustibles) {
		this.nombreEstadoHistorialRegistroDiarioInventarioCombustibles = nombreEstadoHistorialRegistroDiarioInventarioCombustibles;
	}

	public Long getIdConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada() {
		return idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public void setIdConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada(
			Long idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada) {
		this.idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada = idConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public String getTipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada() {
		return tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public void setTipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada(
			String tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada) {
		this.tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada = tipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public String getNombreTipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada() {
		return nombreTipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public void setNombreTipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada(
			String nombreTipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada) {
		this.nombreTipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada = nombreTipoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public Long getNumeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada() {
		return numeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public void setNumeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada(
			Long numeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada) {
		this.numeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada = numeroActualConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public Long getNumeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada() {
		return numeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public void setNumeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada(
			Long numeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada) {
		this.numeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada = numeroAcumuladoConfirmacionesRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public Long getNumeroModificacionesRegistroDiarioInventarioCombustibles() {
		return numeroModificacionesRegistroDiarioInventarioCombustibles;
	}

	public void setNumeroModificacionesRegistroDiarioInventarioCombustibles(Long numeroModificacionesRegistroDiarioInventarioCombustibles) {
		this.numeroModificacionesRegistroDiarioInventarioCombustibles = numeroModificacionesRegistroDiarioInventarioCombustibles;
	}

	public String getEstadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada() {
		return estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public void setEstadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada(
			String estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada) {
		this.estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada = estadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public String getNombreEstadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada() {
		return nombreEstadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
	}

	public void setNombreEstadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada(
			String nombreEstadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada) {
		this.nombreEstadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada = nombreEstadoConfirmacionRegistroDiarioInventarioCombustiblesUnidadSupervisada;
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
	
	public String getFechaCorteRegistroDiarioInventarioCombustiblesString() {
		return fechaCorteRegistroDiarioInventarioCombustiblesString;
	}

	public void setFechaCorteRegistroDiarioInventarioCombustiblesString(
			String fechaCorteRegistroDiarioInventarioCombustiblesString) {
		this.fechaCorteRegistroDiarioInventarioCombustiblesString = fechaCorteRegistroDiarioInventarioCombustiblesString;
	}

	public Integer getIdCausalBloqueoCapacidadCompraScop() {
		return idCausalBloqueoCapacidadCompraScop;
	}

	public void setIdCausalBloqueoCapacidadCompraScop(
			Integer idCausalBloqueoCapacidadCompraScop) {
		this.idCausalBloqueoCapacidadCompraScop = idCausalBloqueoCapacidadCompraScop;
	}

	public String getTipoOperacionModificacionCapacidadCompraScop() {
		return tipoOperacionModificacionCapacidadCompraScop;
	}

	public void setTipoOperacionModificacionCapacidadCompraScop(
			String tipoOperacionModificacionCapacidadCompraScop) {
		this.tipoOperacionModificacionCapacidadCompraScop = tipoOperacionModificacionCapacidadCompraScop;
	}

	public String getFechaOperacionModificacionCapacidadCompraScopString() {
		return fechaOperacionModificacionCapacidadCompraScopString;
	}

	public void setFechaOperacionModificacionCapacidadCompraScopString(
			String fechaOperacionModificacionCapacidadCompraScopString) {
		this.fechaOperacionModificacionCapacidadCompraScopString = fechaOperacionModificacionCapacidadCompraScopString;
	}

	public String getCapacidadImplicadaOperacionModificacionCapacidadCompraScopString() {
		return capacidadImplicadaOperacionModificacionCapacidadCompraScopString;
	}

	public void setCapacidadImplicadaOperacionModificacionCapacidadCompraScopString(
			String capacidadImplicadaOperacionModificacionCapacidadCompraScopString) {
		this.capacidadImplicadaOperacionModificacionCapacidadCompraScopString = capacidadImplicadaOperacionModificacionCapacidadCompraScopString;
	}

	public String getEstadoCausalBloqueoCapacidadCompraScop() {
		return estadoCausalBloqueoCapacidadCompraScop;
	}

	public void setEstadoCausalBloqueoCapacidadCompraScop(
			String estadoCausalBloqueoCapacidadCompraScop) {
		this.estadoCausalBloqueoCapacidadCompraScop = estadoCausalBloqueoCapacidadCompraScop;
	}

	public String getEstadoOperacionModificacionCapacidadCompraScop() {
		return estadoOperacionModificacionCapacidadCompraScop;
	}

	public void setEstadoOperacionModificacionCapacidadCompraScop(
			String estadoOperacionModificacionCapacidadCompraScop) {
		this.estadoOperacionModificacionCapacidadCompraScop = estadoOperacionModificacionCapacidadCompraScop;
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

	@Override
    public String toString() {
        return "HistorialRegistroDiarioInventarioCombustiblesDTO{" + "idHistorialRegistroDiarioInventarioCombustibles=" + idHistorialRegistroDiarioInventarioCombustibles + '}';
    }

}
