package gob.osinergmin.siguoweb.domain;

import gob.osinergmin.siguoweb.dto.ConsultaRicDTO;
import gob.osinergmin.siguoweb.dto.RegistroDiarioInventarioCombustiblesDTO;
import gob.osinergmin.siguoweb.util.Constantes;
import gob.osinergmin.siguoweb.util.DateUtil;

import java.io.Serializable;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "PGH_REG_DIARIO_INV_COMB")
@NamedQueries({
    @NamedQuery(name = PghRegistroDiarioInventarioCombustibles.FIND_ALL, query = "SELECT t FROM PghRegistroDiarioInventarioCombustibles t"),
    @NamedQuery(name = PghRegistroDiarioInventarioCombustibles.GET_COUNT_RECORDS_BY_PARAMETERS, query = "SELECT COUNT(t.idRegistroDiarioInventarioCombustibles) FROM PghRegistroDiarioInventarioCombustibles t " +
    																									"WHERE (:idUnidadSupervisada IS NULL OR t.unidadSupervisada.idUnidadSupervisada = '' || :idUnidadSupervisada) " +
    																									"AND (:codigoOsinergminUnidadSupervisada IS NULL OR t.unidadSupervisada.codigoOsinergmin = '' || :codigoOsinergminUnidadSupervisada) " +
    																									"AND (:idProducto IS NULL OR t.producto.idProducto = '' || :idProducto) " +
    																									"AND (:idCompartimiento IS NULL OR t.compartimiento.idCompartimiento = '' || :idCompartimiento) " +
    																									"AND (:periodoRegistroDiarioInventarioCombustiblesDesde IS NULL OR TO_NUMBER(t.periodoRegistroDiarioInventarioCombustibles)>= TO_NUMBER(:periodoRegistroDiarioInventarioCombustiblesDesde) ) " +
    																									"AND (:periodoRegistroDiarioInventarioCombustiblesHasta IS NULL OR TO_NUMBER(t.periodoRegistroDiarioInventarioCombustibles) <= TO_NUMBER(:periodoRegistroDiarioInventarioCombustiblesHasta)) " +
    																									"AND ( " +
    																									"(TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR')) " +
    																									"OR (TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta) != TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(t.fechaCorteRegistroDiarioInventarioCombustibles) <= TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta)) " +
    																									"OR (TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) != TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(t.fechaCorteRegistroDiarioInventarioCombustibles) >= TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde)) " +
    																									"OR (TRUNC(t.fechaCorteRegistroDiarioInventarioCombustibles) BETWEEN TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta)) " +
    																									") " +
    																									"AND ( " +
    																									"(TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesDesde) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesHasta) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR')) " +
    																									"OR (TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesDesde) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesHasta) != TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(t.fechaRegistroDiarioInventarioCombustibles) <= TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesHasta)) " +
    																									"OR (TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesDesde) != TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesHasta) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(t.fechaRegistroDiarioInventarioCombustibles) >= TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesDesde)) " +
    																									"OR (TRUNC(t.fechaRegistroDiarioInventarioCombustibles) BETWEEN TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesDesde) AND TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesHasta)) " +
    																									") " +
    																									"AND (:usuarioRegistroDiarioInventarioCombustibles IS NULL OR UPPER(t.usuarioRegistroDiarioInventarioCombustibles) LIKE '%' || UPPER(:usuarioRegistroDiarioInventarioCombustibles) || '%') " +
    																									"AND (:idTipoCanalMaestro IS NULL OR t.tipoCanalMaestro.idMaestroColumna = '' || :idTipoCanalMaestro) " +
    																									"AND (:fueraRangoHoraCorteRegistroDiarioInventarioCombustibles IS NULL OR t.fueraRangoHoraCorteRegistroDiarioInventarioCombustibles = '' || :fueraRangoHoraCorteRegistroDiarioInventarioCombustibles) " +
    																									"AND (:estadoRegistroDiarioInventarioCombustibles IS NULL OR t.estadoRegistroDiarioInventarioCombustibles = '' || :estadoRegistroDiarioInventarioCombustibles) "
    																									),
    @NamedQuery(name = PghRegistroDiarioInventarioCombustibles.FIND_BY_PARAMETERS, query = "SELECT t FROM PghRegistroDiarioInventarioCombustibles t " +
    																					   "WHERE (:idUnidadSupervisada IS NULL OR t.unidadSupervisada.idUnidadSupervisada = '' || :idUnidadSupervisada) " +
    																					   "AND (:codigoOsinergminUnidadSupervisada IS NULL OR t.unidadSupervisada.codigoOsinergmin = '' || :codigoOsinergminUnidadSupervisada) " +
    																					   "AND (:idProducto IS NULL OR t.producto.idProducto = '' || :idProducto) " +
    																					   "AND (:idCompartimiento IS NULL OR t.compartimiento.idCompartimiento = '' || :idCompartimiento) " +
    																					   "AND (:periodoRegistroDiarioInventarioCombustiblesDesde IS NULL OR TO_NUMBER(t.periodoRegistroDiarioInventarioCombustibles)>= TO_NUMBER(:periodoRegistroDiarioInventarioCombustiblesDesde) ) " +
    																					   "AND (:periodoRegistroDiarioInventarioCombustiblesHasta IS NULL OR TO_NUMBER(t.periodoRegistroDiarioInventarioCombustibles) <= TO_NUMBER(:periodoRegistroDiarioInventarioCombustiblesHasta)) " +
    																					   "AND ( " +
    																					   "(TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR')) " +
    																					   "OR (TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta) != TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(t.fechaCorteRegistroDiarioInventarioCombustibles) <= TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta)) " +
    																					   "OR (TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) != TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(t.fechaCorteRegistroDiarioInventarioCombustibles) >= TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde)) " +
    																					   "OR (TRUNC(t.fechaCorteRegistroDiarioInventarioCombustibles) BETWEEN TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta)) " +
    																					   ") " +
    																					   "AND ( " +
    																					   "(TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesDesde) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesHasta) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR')) " +
    																					   "OR (TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesDesde) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesHasta) != TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(t.fechaRegistroDiarioInventarioCombustibles) <= TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesHasta)) " +
    																					   "OR (TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesDesde) != TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesHasta) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(t.fechaRegistroDiarioInventarioCombustibles) >= TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesDesde)) " +
    																					   "OR (TRUNC(t.fechaRegistroDiarioInventarioCombustibles) BETWEEN TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesDesde) AND TRUNC(:fechaRegistroRegistroDiarioInventarioCombustiblesHasta)) " +
    																					   ") " +
    																					   "AND (:usuarioRegistroDiarioInventarioCombustibles IS NULL OR UPPER(t.usuarioRegistroDiarioInventarioCombustibles) LIKE '%' || UPPER(:usuarioRegistroDiarioInventarioCombustibles) || '%') " +
    																					   "AND (:idTipoCanalMaestro IS NULL OR t.tipoCanalMaestro.idMaestroColumna = '' || :idTipoCanalMaestro) " +
    																					   "AND (:fueraRangoHoraCorteRegistroDiarioInventarioCombustibles IS NULL OR t.fueraRangoHoraCorteRegistroDiarioInventarioCombustibles = '' || :fueraRangoHoraCorteRegistroDiarioInventarioCombustibles) " +
    																					   "AND (:estadoRegistroDiarioInventarioCombustibles IS NULL OR t.estadoRegistroDiarioInventarioCombustibles = '' || :estadoRegistroDiarioInventarioCombustibles) "
    																					   )
    })
public class PghRegistroDiarioInventarioCombustibles extends Auditoria implements Serializable{
	
	private static final long serialVersionUID = 20190222002L;

	public static final String FIND_ALL = "PghRegistroDiarioInventarioCombustibles.findAll";
	public static final String GET_COUNT_RECORDS_BY_PARAMETERS = "PghRegistroDiarioInventarioCombustibles.getCountRecordsByParameters";
	public static final String FIND_BY_PARAMETERS = "PghRegistroDiarioInventarioCombustibles.findByParameters";
	
	@Id
    @Column(name = "ID_REG_DIARIO_INV_COMB", nullable = false)
    private Long idRegistroDiarioInventarioCombustibles;
	
    @ManyToOne
    @JoinColumn(name = "ID_UNIDAD_SUPERVISADA", referencedColumnName = "ID_UNIDAD_SUPERVISADA", nullable = false)
    private MdiUnidadSupervisada unidadSupervisada;
    
    @ManyToOne
    @JoinColumn(name = "ID_PRODUCTO", referencedColumnName = "ID_PRODUCTO", nullable = false)
    private MdiProducto producto;
    
    @ManyToOne
    @JoinColumn(name = "ID_ALMACENAMIENTO", referencedColumnName = "ID_ALMACENAMIENTO", nullable = false)
    private PghAlmacenamiento almacenamiento;
    
    @ManyToOne
    @JoinColumn(name = "ID_COMPARTIMIENTO", referencedColumnName = "ID_COMPARTIMIENTO", nullable = false)
    private PghCompartimiento compartimiento;
    
    @ManyToOne
    @JoinColumn(name = "ID_TIPO_CANAL_MAESTRO", referencedColumnName = "ID_MAESTRO_COLUMNA", nullable = false)
    private MdiMaestroColumna tipoCanalMaestro;
    
    @Column(name = "PERIODO", nullable = false, length = 6)
    private String periodoRegistroDiarioInventarioCombustibles;
    
    @Column(name = "FECHA_CORTE", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCorteRegistroDiarioInventarioCombustibles;
    
    @Column(name = "FECHA_REGISTRO", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroDiarioInventarioCombustibles;
    
    @Column(name = "USUARIO_REGISTRO", nullable = false, length = 38)
    private String usuarioRegistroDiarioInventarioCombustibles;
    
    @Column(name = "EXISTENCIA_FISICA_ANTERIOR", nullable = false)
    private BigDecimal existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles;
    
    @Column(name = "COMPRAS", nullable = false)
    private BigDecimal comprasRegistroDiarioInventarioCombustibles;
    
    @Column(name = "VENTAS", nullable = false)
    private BigDecimal ventasRegistroDiarioInventarioCombustibles;
    
    @Column(name = "EXISTENCIA_TEORICA_ACTUAL", nullable = false)
    private BigDecimal existenciaTeoricaActualRegistroDiarioInventarioCombustibles;
    
    @Column(name = "EXISTENCIA_FISICA_ACTUAL", nullable = false)
    private BigDecimal existenciaFisicaActualRegistroDiarioInventarioCombustibles;
    
    @Column(name = "DIFERENCIA_EXISTENCIAS", nullable = false)
    private BigDecimal diferenciaExistenciasRegistroDiarioInventarioCombustibles;
    
    @Column(name = "DEVOLUCIONES", nullable = false)
    private BigDecimal devolucionesRegistroDiarioInventarioCombustibles;
    
    @Column(name = "OBSERVACIONES", nullable = true, length = 4000)
    private String observacionesRegistroDiarioInventarioCombustibles;
    
    @Column(name = "NUMERO_CORRECCIONES", nullable = false, length = 2)
    private Integer numeroCorreccionesRegistroDiarioInventarioCombustibles;
    
    @Column(name = "NUMERO_RHO", nullable = true, length = 20)
    private String numeroRho;
    
	@ManyToOne
    @JoinColumn(name = "ESTADO_RHO", referencedColumnName = "ID_MAESTRO_COLUMNA", nullable = true)  
    private MdiMaestroColumna estadoRho;
	
	@Column(name = "FUERA_RANGO_HORA_CORTE", nullable = false, length = 1)
    private String fueraRangoHoraCorteRegistroDiarioInventarioCombustibles;
    
    @Column(name = "FUERA_PLAZO", nullable = false, length = 1)
    private String fueraPlazoRegistroDiarioInventarioCombustibles;
    
    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estadoRegistroDiarioInventarioCombustibles;
	
    public PghRegistroDiarioInventarioCombustibles(){
    }
    
    public PghRegistroDiarioInventarioCombustibles(Long idRegistroDiarioInventarioCombustibles){
    	this.idRegistroDiarioInventarioCombustibles = idRegistroDiarioInventarioCombustibles;
    }
    
    public RegistroDiarioInventarioCombustiblesDTO getRegistroDiarioInventarioCombustiblesDTO() {
    	RegistroDiarioInventarioCombustiblesDTO registroDiarioInventarioCombustiblesDTO = new RegistroDiarioInventarioCombustiblesDTO();
    	registroDiarioInventarioCombustiblesDTO.setIdRegistroDiarioInventarioCombustibles(idRegistroDiarioInventarioCombustibles);
    	if(unidadSupervisada != null){
    		registroDiarioInventarioCombustiblesDTO.setIdUnidadSupervisada(unidadSupervisada.getIdUnidadSupervisada());
    		registroDiarioInventarioCombustiblesDTO.setCodigoOsinergminUnidadSupervisada(unidadSupervisada.getCodigoOsinergmin());
    		registroDiarioInventarioCombustiblesDTO.setNombreUnidadSupervisada(unidadSupervisada.getNombreUnidad());
    	}else{
    		registroDiarioInventarioCombustiblesDTO.setIdUnidadSupervisada(null);
    		registroDiarioInventarioCombustiblesDTO.setCodigoOsinergminUnidadSupervisada("");
    		registroDiarioInventarioCombustiblesDTO.setNombreUnidadSupervisada("");
    	}
    	if(producto != null){
    		registroDiarioInventarioCombustiblesDTO.setIdProducto(producto.getIdProducto());
    		registroDiarioInventarioCombustiblesDTO.setCodigoProducto(producto.getCodigo());
    		registroDiarioInventarioCombustiblesDTO.setNombreProducto(producto.getNombreLargo());
    	}else{
    		registroDiarioInventarioCombustiblesDTO.setIdProducto(null);
    		registroDiarioInventarioCombustiblesDTO.setCodigoProducto("");
    		registroDiarioInventarioCombustiblesDTO.setNombreProducto("");
    	}
    	if(almacenamiento != null){
    		registroDiarioInventarioCombustiblesDTO.setIdAlmacenamiento(almacenamiento.getIdAlmacenamiento());
    	}else{
    		registroDiarioInventarioCombustiblesDTO.setIdAlmacenamiento(null);
    	}
    	if(compartimiento != null){
    		registroDiarioInventarioCombustiblesDTO.setIdCompartimiento(compartimiento.getIdCompartimiento());
    	}else{
    		registroDiarioInventarioCombustiblesDTO.setIdCompartimiento(null);
    	}
    	if(almacenamiento != null && compartimiento != null){
    		registroDiarioInventarioCombustiblesDTO.setNombreComponenteAlmacenamiento("Tanque Nro. " + almacenamiento.getNumero().toString() + " Compartimiento Nro. " + compartimiento.getNumero().toString() + " (" + compartimiento.getCapacidad().toString() + " " + compartimiento.getIdUnidMediCompartimiento().getAbreviatura() + ")");
    	}else{
    		registroDiarioInventarioCombustiblesDTO.setNombreComponenteAlmacenamiento("");
    	}
    	if(tipoCanalMaestro != null){
    		registroDiarioInventarioCombustiblesDTO.setIdTipoCanalMaestro(tipoCanalMaestro.getIdMaestroColumna());
    		registroDiarioInventarioCombustiblesDTO.setCodigoTipoCanalMaestro(tipoCanalMaestro.getCodigo());
    		registroDiarioInventarioCombustiblesDTO.setNombreTipoCanalMaestro(tipoCanalMaestro.getDescripcion());
    	}else{
    		registroDiarioInventarioCombustiblesDTO.setIdTipoCanalMaestro(null);
    		registroDiarioInventarioCombustiblesDTO.setCodigoTipoCanalMaestro("");
    		registroDiarioInventarioCombustiblesDTO.setNombreTipoCanalMaestro("");
    	}
    	registroDiarioInventarioCombustiblesDTO.setPeriodoRegistroDiarioInventarioCombustibles(periodoRegistroDiarioInventarioCombustibles.substring(4, 6) + "/" + periodoRegistroDiarioInventarioCombustibles.substring(0, 4));
    	registroDiarioInventarioCombustiblesDTO.setFechaCorteRegistroDiarioInventarioCombustibles(fechaCorteRegistroDiarioInventarioCombustibles);
    	DateFormat dateFormat = DateUtil.getShort24DateTimeFormatter();
    	String fechaCorteString = dateFormat.format(fechaCorteRegistroDiarioInventarioCombustibles);
    	registroDiarioInventarioCombustiblesDTO.setSoloFechaCorteRegistroDiarioInventarioCombustibles(fechaCorteString.substring(0, 10));
    	registroDiarioInventarioCombustiblesDTO.setSoloHoraCorteRegistroDiarioInventarioCombustibles(fechaCorteString.substring(11, 16));
    	registroDiarioInventarioCombustiblesDTO.setFechaRegistroDiarioInventarioCombustibles(fechaRegistroDiarioInventarioCombustibles);
    	registroDiarioInventarioCombustiblesDTO.setUsuarioRegistroDiarioInventarioCombustibles(usuarioRegistroDiarioInventarioCombustibles);
    	registroDiarioInventarioCombustiblesDTO.setExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles(existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles);
    	registroDiarioInventarioCombustiblesDTO.setComprasRegistroDiarioInventarioCombustibles(comprasRegistroDiarioInventarioCombustibles);
    	registroDiarioInventarioCombustiblesDTO.setVentasRegistroDiarioInventarioCombustibles(ventasRegistroDiarioInventarioCombustibles);
    	registroDiarioInventarioCombustiblesDTO.setExistenciaTeoricaActualRegistroDiarioInventarioCombustibles(existenciaTeoricaActualRegistroDiarioInventarioCombustibles);
    	registroDiarioInventarioCombustiblesDTO.setExistenciaFisicaActualRegistroDiarioInventarioCombustibles(existenciaFisicaActualRegistroDiarioInventarioCombustibles);
    	registroDiarioInventarioCombustiblesDTO.setDiferenciaExistenciasRegistroDiarioInventarioCombustibles(diferenciaExistenciasRegistroDiarioInventarioCombustibles);
    	registroDiarioInventarioCombustiblesDTO.setDevolucionesRegistroDiarioInventarioCombustibles(devolucionesRegistroDiarioInventarioCombustibles);
    	registroDiarioInventarioCombustiblesDTO.setObservacionesRegistroDiarioInventarioCombustibles(observacionesRegistroDiarioInventarioCombustibles);
    	registroDiarioInventarioCombustiblesDTO.setNumeroCorreccionesRegistroDiarioInventarioCombustibles(numeroCorreccionesRegistroDiarioInventarioCombustibles);
    	registroDiarioInventarioCombustiblesDTO.setNumeroRho(numeroRho);
    	registroDiarioInventarioCombustiblesDTO.setEstadoRegistroDiarioInventarioCombustibles(estadoRegistroDiarioInventarioCombustibles);
    	if(estadoRegistroDiarioInventarioCombustibles != null){
    		if(estadoRegistroDiarioInventarioCombustibles.equals(Constantes.ESTADO_ACTIVO)){
    			registroDiarioInventarioCombustiblesDTO.setNombreEstadoRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_ESTADO_ACTIVO);
    		}else if(estadoRegistroDiarioInventarioCombustibles.equals(Constantes.ESTADO_INACTIVO)){
    			registroDiarioInventarioCombustiblesDTO.setNombreEstadoRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_ESTADO_INACTIVO);
    		}else{
    			registroDiarioInventarioCombustiblesDTO.setNombreEstadoRegistroDiarioInventarioCombustibles("");
    		}
    	}else{
    		registroDiarioInventarioCombustiblesDTO.setNombreEstadoRegistroDiarioInventarioCombustibles("");
    	}
    	return registroDiarioInventarioCombustiblesDTO;
    }
    
    public ConsultaRicDTO getConsultaRicDTO() {
    	ConsultaRicDTO consultaRicDTO = new ConsultaRicDTO();
    	consultaRicDTO.setIdRegistroDiarioInventarioCombustibles(idRegistroDiarioInventarioCombustibles);
    	if(unidadSupervisada != null){
    		consultaRicDTO.setIdUnidadSupervisada(unidadSupervisada.getIdUnidadSupervisada());
    		consultaRicDTO.setCodigoOsinergminUnidadSupervisada(unidadSupervisada.getCodigoOsinergmin());
    		consultaRicDTO.setNombreUnidadSupervisada(unidadSupervisada.getNombreUnidad());
    	}else{
    		consultaRicDTO.setIdUnidadSupervisada(null);
    		consultaRicDTO.setCodigoOsinergminUnidadSupervisada("");
    		consultaRicDTO.setNombreUnidadSupervisada("");
    	}
    	if(producto != null){
    		consultaRicDTO.setIdProducto(producto.getIdProducto());
    		consultaRicDTO.setCodigoProducto(producto.getCodigo());
    		consultaRicDTO.setNombreProducto(producto.getNombreLargo());
    	}else{
    		consultaRicDTO.setIdProducto(null);
    		consultaRicDTO.setCodigoProducto("");
    		consultaRicDTO.setNombreProducto("");
    	}
    	if(almacenamiento != null){
    		consultaRicDTO.setIdAlmacenamiento(almacenamiento.getIdAlmacenamiento());
    	}else{
    		consultaRicDTO.setIdAlmacenamiento(null);
    	}
    	if(compartimiento != null){
    		consultaRicDTO.setIdCompartimiento(compartimiento.getIdCompartimiento());
    	}else{
    		consultaRicDTO.setIdCompartimiento(null);
    	}
    	if(almacenamiento != null && compartimiento != null){
    		consultaRicDTO.setNombreComponenteAlmacenamiento("Tanque Nro. " + almacenamiento.getNumero().toString() + " Compartimiento Nro. " + compartimiento.getNumero().toString() + " (" + compartimiento.getCapacidad().toString() + " " + compartimiento.getIdUnidMediCompartimiento().getAbreviatura() + ")");
    	}else{
    		consultaRicDTO.setNombreComponenteAlmacenamiento("");
    	}
    	if(tipoCanalMaestro != null){
    		consultaRicDTO.setIdTipoCanalMaestro(tipoCanalMaestro.getIdMaestroColumna());
    		consultaRicDTO.setCodigoTipoCanalMaestro(tipoCanalMaestro.getCodigo());
    		consultaRicDTO.setNombreTipoCanalMaestro(tipoCanalMaestro.getDescripcion());
    	}else{
    		consultaRicDTO.setIdTipoCanalMaestro(null);
    		consultaRicDTO.setCodigoTipoCanalMaestro("");
    		consultaRicDTO.setNombreTipoCanalMaestro("");
    	}
    	consultaRicDTO.setPeriodoRegistroDiarioInventarioCombustibles(periodoRegistroDiarioInventarioCombustibles.substring(4, 6) + "/" + periodoRegistroDiarioInventarioCombustibles.substring(0, 4));
    	consultaRicDTO.setFechaCorteRegistroDiarioInventarioCombustibles(fechaCorteRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setFechaRegistroDiarioInventarioCombustibles(fechaRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setUsuarioRegistroDiarioInventarioCombustibles(usuarioRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles(existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setComprasRegistroDiarioInventarioCombustibles(comprasRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setVentasRegistroDiarioInventarioCombustibles(ventasRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setExistenciaTeoricaActualRegistroDiarioInventarioCombustibles(existenciaTeoricaActualRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setExistenciaFisicaActualRegistroDiarioInventarioCombustibles(existenciaFisicaActualRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setDiferenciaExistenciasRegistroDiarioInventarioCombustibles(diferenciaExistenciasRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setDevolucionesRegistroDiarioInventarioCombustibles(devolucionesRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setObservacionesRegistroDiarioInventarioCombustibles(observacionesRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setNumeroCorreccionesRegistroDiarioInventarioCombustibles(numeroCorreccionesRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setNumeroRho(numeroRho);
    	consultaRicDTO.setEstadoRegistroDiarioInventarioCombustibles(estadoRegistroDiarioInventarioCombustibles);
    	if(estadoRegistroDiarioInventarioCombustibles != null){
    		if(estadoRegistroDiarioInventarioCombustibles.equals(Constantes.ESTADO_ACTIVO)){
    			consultaRicDTO.setNombreEstadoRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_ESTADO_ACTIVO);
    		}else if(estadoRegistroDiarioInventarioCombustibles.equals(Constantes.ESTADO_INACTIVO)){
    			consultaRicDTO.setNombreEstadoRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_ESTADO_INACTIVO);
    		}else{
    			consultaRicDTO.setNombreEstadoRegistroDiarioInventarioCombustibles("");
    		}
    	}else{
    		consultaRicDTO.setNombreEstadoRegistroDiarioInventarioCombustibles("");
    	}
    	return consultaRicDTO;
    }

	public Long getIdRegistroDiarioInventarioCombustibles() {
		return idRegistroDiarioInventarioCombustibles;
	}

	public void setIdRegistroDiarioInventarioCombustibles(
			Long idRegistroDiarioInventarioCombustibles) {
		this.idRegistroDiarioInventarioCombustibles = idRegistroDiarioInventarioCombustibles;
	}

	public MdiUnidadSupervisada getUnidadSupervisada() {
		return unidadSupervisada;
	}

	public void setUnidadSupervisada(MdiUnidadSupervisada unidadSupervisada) {
		this.unidadSupervisada = unidadSupervisada;
	}

	public MdiProducto getProducto() {
		return producto;
	}

	public void setProducto(MdiProducto producto) {
		this.producto = producto;
	}

	public PghAlmacenamiento getAlmacenamiento() {
		return almacenamiento;
	}

	public void setAlmacenamiento(PghAlmacenamiento almacenamiento) {
		this.almacenamiento = almacenamiento;
	}

	public PghCompartimiento getCompartimiento() {
		return compartimiento;
	}

	public void setCompartimiento(PghCompartimiento compartimiento) {
		this.compartimiento = compartimiento;
	}

	public MdiMaestroColumna getTipoCanalMaestro() {
		return tipoCanalMaestro;
	}

	public void setTipoCanalMaestro(MdiMaestroColumna tipoCanalMaestro) {
		this.tipoCanalMaestro = tipoCanalMaestro;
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

	public String getEstadoRegistroDiarioInventarioCombustibles() {
		return estadoRegistroDiarioInventarioCombustibles;
	}
	
	public String getNumeroRho() {
		return numeroRho;
	}

	public void setNumeroRho(String numeroRho) {
		this.numeroRho = numeroRho;
	}

	public MdiMaestroColumna getEstadoRho() {
		return estadoRho;
	}

	public void setEstadoRho(MdiMaestroColumna estadoRho) {
		this.estadoRho = estadoRho;
	}
	
	public String getFueraRangoHoraCorteRegistroDiarioInventarioCombustibles() {
		return fueraRangoHoraCorteRegistroDiarioInventarioCombustibles;
	}

	public void setFueraRangoHoraCorteRegistroDiarioInventarioCombustibles(
			String fueraRangoHoraCorteRegistroDiarioInventarioCombustibles) {
		this.fueraRangoHoraCorteRegistroDiarioInventarioCombustibles = fueraRangoHoraCorteRegistroDiarioInventarioCombustibles;
	}


	public String getFueraPlazoRegistroDiarioInventarioCombustibles() {
		return fueraPlazoRegistroDiarioInventarioCombustibles;
	}

	public void setFueraPlazoRegistroDiarioInventarioCombustibles(
			String fueraPlazoRegistroDiarioInventarioCombustibles) {
		this.fueraPlazoRegistroDiarioInventarioCombustibles = fueraPlazoRegistroDiarioInventarioCombustibles;
	}

	public void setEstadoRegistroDiarioInventarioCombustibles(
			String estadoRegistroDiarioInventarioCombustibles) {
		this.estadoRegistroDiarioInventarioCombustibles = estadoRegistroDiarioInventarioCombustibles;
	}

	@Override
    public int hashCode(){
        int hash = 0;
        hash += (idRegistroDiarioInventarioCombustibles!=null?idRegistroDiarioInventarioCombustibles.hashCode():0);
        return hash;
    }

	@Override
    public boolean equals(Object object){
        if(!(object instanceof PghRegistroDiarioInventarioCombustibles)){
            return false;
        }
        PghRegistroDiarioInventarioCombustibles other = (PghRegistroDiarioInventarioCombustibles)object;
        if((this.idRegistroDiarioInventarioCombustibles == null && other.idRegistroDiarioInventarioCombustibles != null) || (this.idRegistroDiarioInventarioCombustibles != null && !this.idRegistroDiarioInventarioCombustibles.equals(other.idRegistroDiarioInventarioCombustibles))){
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghRegistroDiarioInventarioCombustibles[idRegistroDiarioInventarioCombustibles=" + idRegistroDiarioInventarioCombustibles + "]";
    }
    
}
