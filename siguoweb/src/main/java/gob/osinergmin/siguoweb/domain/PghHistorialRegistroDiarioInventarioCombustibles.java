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
@Table(name = "PGH_H_REG_DIARIO_INV_COMB")
@NamedQueries({
    @NamedQuery(name = PghHistorialRegistroDiarioInventarioCombustibles.FIND_ALL, query = "SELECT t FROM PghHistorialRegistroDiarioInventarioCombustibles t"),
    @NamedQuery(name = PghHistorialRegistroDiarioInventarioCombustibles.GET_COUNT_RECORDS_BY_PARAMETERS, query = "SELECT COUNT(t.idHistorialRegistroDiarioInventarioCombustibles) FROM PghHistorialRegistroDiarioInventarioCombustibles t " +
																												"WHERE (:idUnidadSupervisada IS NULL OR t.registroDiarioInventarioCombustibles.unidadSupervisada.idUnidadSupervisada = '' || :idUnidadSupervisada) " +
																												"AND (:codigoOsinergminUnidadSupervisada IS NULL OR t.registroDiarioInventarioCombustibles.unidadSupervisada.codigoOsinergmin = '' || :codigoOsinergminUnidadSupervisada) " +
																												"AND (:idProducto IS NULL OR t.registroDiarioInventarioCombustibles.producto.idProducto = '' || :idProducto) " +
																												"AND (:idCompartimiento IS NULL OR t.registroDiarioInventarioCombustibles.compartimiento.idCompartimiento = '' || :idCompartimiento) " +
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
																												"AND (:idTipoOperacionMaestro IS NULL OR t.tipoOperacionMaestro.idMaestroColumna = '' || :idTipoOperacionMaestro) " +
																												"AND (:vigenteHistorialRegistroDiarioInventarioCombustibles IS NULL OR t.vigenteHistorialRegistroDiarioInventarioCombustibles = '' || :vigenteHistorialRegistroDiarioInventarioCombustibles) " +
																												"AND (:estadoHistorialRegistroDiarioInventarioCombustibles IS NULL OR t.estadoHistorialRegistroDiarioInventarioCombustibles = '' || :estadoHistorialRegistroDiarioInventarioCombustibles) "
																												),
	@NamedQuery(name = PghHistorialRegistroDiarioInventarioCombustibles.FIND_BY_PARAMETERS, query = "SELECT t FROM PghHistorialRegistroDiarioInventarioCombustibles t " +
																									"WHERE (:idUnidadSupervisada IS NULL OR t.registroDiarioInventarioCombustibles.unidadSupervisada.idUnidadSupervisada = '' || :idUnidadSupervisada) " +
																									"AND (:codigoOsinergminUnidadSupervisada IS NULL OR t.registroDiarioInventarioCombustibles.unidadSupervisada.codigoOsinergmin = '' || :codigoOsinergminUnidadSupervisada) " +
																									"AND (:idProducto IS NULL OR t.registroDiarioInventarioCombustibles.producto.idProducto = '' || :idProducto) " +
																									"AND (:idCompartimiento IS NULL OR t.registroDiarioInventarioCombustibles.compartimiento.idCompartimiento = '' || :idCompartimiento) " +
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
																									"AND (:idTipoOperacionMaestro IS NULL OR t.tipoOperacionMaestro.idMaestroColumna = '' || :idTipoOperacionMaestro) " +
																									"AND (:vigenteHistorialRegistroDiarioInventarioCombustibles IS NULL OR t.vigenteHistorialRegistroDiarioInventarioCombustibles = '' || :vigenteHistorialRegistroDiarioInventarioCombustibles) " +
																									"AND (:estadoHistorialRegistroDiarioInventarioCombustibles IS NULL OR t.estadoHistorialRegistroDiarioInventarioCombustibles = '' || :estadoHistorialRegistroDiarioInventarioCombustibles) "
																									),
    @NamedQuery(name = PghHistorialRegistroDiarioInventarioCombustibles.FIND_NUMERO_MODIFICACIONES_BY_UNIDAD_SUPERVISADA_PRODUCTO, query = "SELECT new gob.osinergmin.siguoweb.dto.ConsultaRicDTO " +
																															    		   "( " +
																																		   "r.unidadSupervisada.idUnidadSupervisada, r.unidadSupervisada.codigoOsinergmin, r.unidadSupervisada.nombreUnidad, " +
																																		   "r.producto.idProducto, r.producto.nombreLargo, " +
																																		   "COUNT(t.idHistorialRegistroDiarioInventarioCombustibles) " +
																																		   ") " +
																																		   "FROM PghHistorialRegistroDiarioInventarioCombustibles t " +
																																		   "LEFT JOIN t.registroDiarioInventarioCombustibles r " +
																																		   "WHERE (:idUnidadSupervisada IS NULL OR r.unidadSupervisada.idUnidadSupervisada = '' || :idUnidadSupervisada) " +
																																		   "AND (:codigoOsinergminUnidadSupervisada IS NULL OR r.unidadSupervisada.codigoOsinergmin = '' || :codigoOsinergminUnidadSupervisada) " +
																																		   "AND (:idProducto IS NULL OR r.producto.idProducto = '' || :idProducto) " +
																																		   "AND (:periodoRegistroDiarioInventarioCombustiblesDesde IS NULL OR TO_NUMBER(r.periodoRegistroDiarioInventarioCombustibles)>= TO_NUMBER(:periodoRegistroDiarioInventarioCombustiblesDesde) ) " +
																																		   "AND (:periodoRegistroDiarioInventarioCombustiblesHasta IS NULL OR TO_NUMBER(r.periodoRegistroDiarioInventarioCombustibles) <= TO_NUMBER(:periodoRegistroDiarioInventarioCombustiblesHasta)) " +
																																		   "AND ( " +
																																		   "(TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR')) " +
																																		   "OR (TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta) != TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(r.fechaCorteRegistroDiarioInventarioCombustibles) <= TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta)) " +
																																		   "OR (TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) != TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(r.fechaCorteRegistroDiarioInventarioCombustibles) >= TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde)) " +
																																		   "OR (TRUNC(r.fechaCorteRegistroDiarioInventarioCombustibles) BETWEEN TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta)) " +
																																		   ") " +
																																		   "AND (:idTipoOperacionMaestro IS NULL OR t.tipoOperacionMaestro.idMaestroColumna = '' || :idTipoOperacionMaestro) " +
																																		   "AND (:estadoHistorialRegistroDiarioInventarioCombustibles IS NULL OR t.estadoHistorialRegistroDiarioInventarioCombustibles = '' || :estadoHistorialRegistroDiarioInventarioCombustibles) " +
																																		   "GROUP BY (r.unidadSupervisada.idUnidadSupervisada, r.unidadSupervisada.codigoOsinergmin, r.unidadSupervisada.nombreUnidad, r.producto.idProducto, r.producto.nombreLargo) " +
																																		   "ORDER BY COUNT(t.idHistorialRegistroDiarioInventarioCombustibles) DESC "
    																																	   ),
    @NamedQuery(name = PghHistorialRegistroDiarioInventarioCombustibles.FIND_NUMERO_MODIFICACIONES_BY_UNIDAD_SUPERVISADA, query = "SELECT new gob.osinergmin.siguoweb.dto.ConsultaRicDTO " +
																												 		          "( " +
																												 		          "r.unidadSupervisada.idUnidadSupervisada, r.unidadSupervisada.codigoOsinergmin, r.unidadSupervisada.nombreUnidad, " +
																												 		          "COUNT(t.idHistorialRegistroDiarioInventarioCombustibles) " +
																												 		          ") " +
																												 		          "FROM PghHistorialRegistroDiarioInventarioCombustibles t " +
																												 		          "LEFT JOIN t.registroDiarioInventarioCombustibles r " +
																												 		          "WHERE (:idUnidadSupervisada IS NULL OR r.unidadSupervisada.idUnidadSupervisada = '' || :idUnidadSupervisada) " +
																												 		          "AND (:codigoOsinergminUnidadSupervisada IS NULL OR r.unidadSupervisada.codigoOsinergmin = '' || :codigoOsinergminUnidadSupervisada) " +
																												 		          "AND (:periodoRegistroDiarioInventarioCombustiblesDesde IS NULL OR TO_NUMBER(r.periodoRegistroDiarioInventarioCombustibles)>= TO_NUMBER(:periodoRegistroDiarioInventarioCombustiblesDesde) ) " +
																												 		          "AND (:periodoRegistroDiarioInventarioCombustiblesHasta IS NULL OR TO_NUMBER(r.periodoRegistroDiarioInventarioCombustibles) <= TO_NUMBER(:periodoRegistroDiarioInventarioCombustiblesHasta)) " +
																												 		          "AND ( " +
																												 		          "(TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR')) " +
																												 		          "OR (TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta) != TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(r.fechaCorteRegistroDiarioInventarioCombustibles) <= TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta)) " +
																												 		          "OR (TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) != TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta) = TO_DATE('" + Constantes.FECHA_MINIMA + "', 'DD/MM/RRRR') AND TRUNC(r.fechaCorteRegistroDiarioInventarioCombustibles) >= TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde)) " +
																												 		          "OR (TRUNC(r.fechaCorteRegistroDiarioInventarioCombustibles) BETWEEN TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesDesde) AND TRUNC(:fechaCorteRegistroDiarioInventarioCombustiblesHasta)) " +
																												 		          ") " +
																												 		          "AND (:idTipoOperacionMaestro IS NULL OR t.tipoOperacionMaestro.idMaestroColumna = '' || :idTipoOperacionMaestro) " +
																												 		          "AND (:estadoHistorialRegistroDiarioInventarioCombustibles IS NULL OR t.estadoHistorialRegistroDiarioInventarioCombustibles = '' || :estadoHistorialRegistroDiarioInventarioCombustibles) " +
																												 		          "GROUP BY (r.unidadSupervisada.idUnidadSupervisada, r.unidadSupervisada.codigoOsinergmin, r.unidadSupervisada.nombreUnidad) " +
																												 		          "ORDER BY COUNT(t.idHistorialRegistroDiarioInventarioCombustibles) DESC "
																															   	  )
    })
public class PghHistorialRegistroDiarioInventarioCombustibles extends Auditoria implements Serializable{
	
	private static final long serialVersionUID = 20190222004L;

	public static final String FIND_ALL = "PghHistorialRegistroDiarioInventarioCombustibles.findAll";
	public static final String GET_COUNT_RECORDS_BY_PARAMETERS = "PghHistorialRegistroDiarioInventarioCombustibles.getCountRecordsByParameters";
	public static final String FIND_BY_PARAMETERS = "PghHistorialRegistroDiarioInventarioCombustibles.findByParameters";
	public static final String FIND_NUMERO_MODIFICACIONES_BY_UNIDAD_SUPERVISADA_PRODUCTO = "PghHistorialRegistroDiarioInventarioCombustibles.findNumeroModificacionesByUnidadSupervisadaProducto";
	public static final String FIND_NUMERO_MODIFICACIONES_BY_UNIDAD_SUPERVISADA = "PghHistorialRegistroDiarioInventarioCombustibles.findNumeroModificacionesByUnidadSupervisada";
	@Id
    @Column(name = "ID_H_REG_DIARIO_INV_COMB", nullable = false)
    private Long idHistorialRegistroDiarioInventarioCombustibles;
	
	@ManyToOne
    @JoinColumn(name = "ID_REG_DIARIO_INV_COMB", referencedColumnName = "ID_REG_DIARIO_INV_COMB", nullable = false)
    private PghRegistroDiarioInventarioCombustibles registroDiarioInventarioCombustibles;
	
	@ManyToOne
    @JoinColumn(name = "ID_TIPO_OPERACION_MAESTRO", referencedColumnName = "ID_MAESTRO_COLUMNA", nullable = false)
    private MdiMaestroColumna tipoOperacionMaestro;
	
    @ManyToOne
    @JoinColumn(name = "ID_TIPO_CANAL_MAESTRO", referencedColumnName = "ID_MAESTRO_COLUMNA", nullable = false)
    private MdiMaestroColumna tipoCanalMaestro;
    
	@Column(name = "CAMBIO_PERIODO", nullable = false, length = 1)
    private String cambioPeriodoRegistroDiarioInventarioCombustibles;
    
    @Column(name = "PERIODO", nullable = false, length = 6)
    private String periodoRegistroDiarioInventarioCombustibles;
    
    @Column(name = "CAMBIO_FECHA_CORTE", nullable = false, length = 1)
    private String cambioFechaCorteRegistroDiarioInventarioCombustibles;
    
    @Column(name = "FECHA_CORTE", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date fechaCorteRegistroDiarioInventarioCombustibles;
    
    @Column(name = "FECHA_REGISTRO", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroDiarioInventarioCombustibles;
    
    @Column(name = "USUARIO_REGISTRO", nullable = false, length = 38)
    private String usuarioRegistroDiarioInventarioCombustibles;
    
    @Column(name = "CAMBIO_EXIST_FISICA_ANTERIOR", nullable = false, length = 1)
    private String cambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles;
    
    @Column(name = "EXISTENCIA_FISICA_ANTERIOR", nullable = false)
    private BigDecimal existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles;
    
    @Column(name = "CAMBIO_COMPRAS", nullable = false, length = 1)
    private String cambioComprasRegistroDiarioInventarioCombustibles;
    
    @Column(name = "COMPRAS", nullable = false)
    private BigDecimal comprasRegistroDiarioInventarioCombustibles;
    
    @Column(name = "CAMBIO_VENTAS", nullable = false, length = 1)
    private String cambioVentasRegistroDiarioInventarioCombustibles;
    
    @Column(name = "VENTAS", nullable = false)
    private BigDecimal ventasRegistroDiarioInventarioCombustibles;
    
    @Column(name = "CAMBIO_EXIST_TEORICA_ACTUAL", nullable = false, length = 1)
    private String cambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles;
    
    @Column(name = "EXISTENCIA_TEORICA_ACTUAL", nullable = false)
    private BigDecimal existenciaTeoricaActualRegistroDiarioInventarioCombustibles;
    
    @Column(name = "CAMBIO_EXIST_FISICA_ACTUAL", nullable = false, length = 1)
    private String cambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles;
    
    @Column(name = "EXISTENCIA_FISICA_ACTUAL", nullable = false)
    private BigDecimal existenciaFisicaActualRegistroDiarioInventarioCombustibles;
    
    @Column(name = "CAMBIO_DIFERENCIA_EXISTENCIAS", nullable = false, length = 1)
    private String cambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles;
    
    @Column(name = "DIFERENCIA_EXISTENCIAS", nullable = false)
    private BigDecimal diferenciaExistenciasRegistroDiarioInventarioCombustibles;
    
    @Column(name = "CAMBIO_DEVOLUCIONES", nullable = false, length = 1)
    private String cambioDevolucionesRegistroDiarioInventarioCombustibles;
    
    @Column(name = "DEVOLUCIONES", nullable = false)
    private BigDecimal devolucionesRegistroDiarioInventarioCombustibles;
    
    @Column(name = "OBSERVACIONES", nullable = true, length = 4000)
    private String observacionesHistorialRegistroDiarioInventarioCombustibles;
    
    @Column(name = "FUERA_RANGO_HORA_CORTE", nullable = false, length = 1)
    private String fueraRangoHoraCorteRegistroDiarioInventarioCombustibles;
    
    @Column(name = "FUERA_PLAZO", nullable = false, length = 1)
    private String fueraPlazoRegistroDiarioInventarioCombustibles;
    
    @Column(name = "VIGENTE", nullable = false, length = 1)
    private String vigenteHistorialRegistroDiarioInventarioCombustibles;
    
    @Column(name = "ESTADO", nullable = false, length = 1)
    private String estadoHistorialRegistroDiarioInventarioCombustibles;
    
	@ManyToOne
    @JoinColumn(name = "ESTADO_RHO", referencedColumnName = "ID_MAESTRO_COLUMNA", nullable = false)  
    private MdiMaestroColumna estadoRho;
    
    @Column(name = "NUMERO_RHO", nullable = true, length = 20)
    private String numeroRho;
	
    public PghHistorialRegistroDiarioInventarioCombustibles(){
    }
    
    public PghHistorialRegistroDiarioInventarioCombustibles(Long idHistorialRegistroDiarioInventarioCombustibles){
    	this.idHistorialRegistroDiarioInventarioCombustibles = idHistorialRegistroDiarioInventarioCombustibles;
    }
    
    public ConsultaRicDTO getConsultaRicDTO() {
    	ConsultaRicDTO consultaRicDTO = new ConsultaRicDTO();
    	consultaRicDTO.setIdHistorialRegistroDiarioInventarioCombustibles(idHistorialRegistroDiarioInventarioCombustibles);
    	if(registroDiarioInventarioCombustibles != null){ 
    		RegistroDiarioInventarioCombustiblesDTO registroDiarioInventarioCombustiblesDTO = registroDiarioInventarioCombustibles.getRegistroDiarioInventarioCombustiblesDTO();
    		consultaRicDTO.setIdRegistroDiarioInventarioCombustibles(registroDiarioInventarioCombustiblesDTO.getIdRegistroDiarioInventarioCombustibles());
    		consultaRicDTO.setIdUnidadSupervisada(registroDiarioInventarioCombustiblesDTO.getIdUnidadSupervisada());
    		consultaRicDTO.setCodigoOsinergminUnidadSupervisada(registroDiarioInventarioCombustiblesDTO.getCodigoOsinergminUnidadSupervisada());
    		consultaRicDTO.setNombreUnidadSupervisada(registroDiarioInventarioCombustiblesDTO.getNombreUnidadSupervisada());
    		consultaRicDTO.setIdProducto(registroDiarioInventarioCombustiblesDTO.getIdProducto());
    		consultaRicDTO.setCodigoProducto(registroDiarioInventarioCombustiblesDTO.getCodigoProducto());
    		consultaRicDTO.setNombreProducto(registroDiarioInventarioCombustiblesDTO.getNombreProducto());
    		consultaRicDTO.setIdAlmacenamiento(registroDiarioInventarioCombustiblesDTO.getIdAlmacenamiento());
    		consultaRicDTO.setIdCompartimiento(registroDiarioInventarioCombustiblesDTO.getIdCompartimiento());
    		consultaRicDTO.setNombreComponenteAlmacenamiento(registroDiarioInventarioCombustiblesDTO.getNombreComponenteAlmacenamiento());
    		consultaRicDTO.setIdTipoCanalMaestro(registroDiarioInventarioCombustiblesDTO.getIdTipoCanalMaestro());
    		consultaRicDTO.setCodigoTipoCanalMaestro(registroDiarioInventarioCombustiblesDTO.getCodigoTipoCanalMaestro());
    		consultaRicDTO.setNombreTipoCanalMaestro(registroDiarioInventarioCombustiblesDTO.getNombreTipoCanalMaestro());   	
    		consultaRicDTO.setNumeroCorreccionesRegistroDiarioInventarioCombustibles(registroDiarioInventarioCombustiblesDTO.getNumeroCorreccionesRegistroDiarioInventarioCombustibles());
    		consultaRicDTO.setEstadoRegistroDiarioInventarioCombustibles(registroDiarioInventarioCombustiblesDTO.getEstadoRegistroDiarioInventarioCombustibles());
    		consultaRicDTO.setNombreEstadoRegistroDiarioInventarioCombustibles(registroDiarioInventarioCombustiblesDTO.getNombreEstadoRegistroDiarioInventarioCombustibles());
    	}else{
    		consultaRicDTO.setIdRegistroDiarioInventarioCombustibles(null);
    		consultaRicDTO.setIdUnidadSupervisada(null);
    		consultaRicDTO.setCodigoOsinergminUnidadSupervisada("");
    		consultaRicDTO.setNombreUnidadSupervisada("");
    		consultaRicDTO.setIdProducto(null);
    		consultaRicDTO.setCodigoProducto("");
    		consultaRicDTO.setNombreProducto("");
    		consultaRicDTO.setIdAlmacenamiento(null);
    		consultaRicDTO.setIdCompartimiento(null);
    		consultaRicDTO.setNombreComponenteAlmacenamiento("");
    		consultaRicDTO.setIdTipoCanalMaestro(null);
    		consultaRicDTO.setCodigoTipoCanalMaestro("");
    		consultaRicDTO.setNombreTipoCanalMaestro("");    	
    		consultaRicDTO.setNumeroCorreccionesRegistroDiarioInventarioCombustibles(null);
    		consultaRicDTO.setEstadoRegistroDiarioInventarioCombustibles("");
    		consultaRicDTO.setNombreEstadoRegistroDiarioInventarioCombustibles("");
    	}
    	if(tipoOperacionMaestro != null){
    		consultaRicDTO.setIdTipoOperacionMaestro(tipoOperacionMaestro.getIdMaestroColumna());
    		consultaRicDTO.setCodigoTipoOperacionMaestro(tipoOperacionMaestro.getCodigo());
    		consultaRicDTO.setNombreTipoOperacionMaestro(tipoOperacionMaestro.getDescripcion());
    	}else{
    		consultaRicDTO.setIdTipoOperacionMaestro(null);
    		consultaRicDTO.setCodigoTipoOperacionMaestro("");
    		consultaRicDTO.setNombreTipoOperacionMaestro("");
    	}
    	consultaRicDTO.setCambioPeriodoRegistroDiarioInventarioCombustibles(cambioPeriodoRegistroDiarioInventarioCombustibles);
    	if(cambioPeriodoRegistroDiarioInventarioCombustibles != null){
    		if(cambioPeriodoRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_SI)){
    			consultaRicDTO.setNombreCambioPeriodoRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_SI);
    		}else if(cambioPeriodoRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_NO)){
    			consultaRicDTO.setNombreCambioPeriodoRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_NO);
    		}else{
    			consultaRicDTO.setNombreCambioPeriodoRegistroDiarioInventarioCombustibles("");
    		}
    	}else{
    		consultaRicDTO.setNombreCambioPeriodoRegistroDiarioInventarioCombustibles("");
    	}
    	consultaRicDTO.setPeriodoRegistroDiarioInventarioCombustibles(periodoRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setCambioFechaCorteRegistroDiarioInventarioCombustibles(cambioFechaCorteRegistroDiarioInventarioCombustibles);
    	if(cambioFechaCorteRegistroDiarioInventarioCombustibles != null){
    		if(cambioFechaCorteRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_SI)){
    			consultaRicDTO.setNombreCambioFechaCorteRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_SI);
    		}else if(cambioFechaCorteRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_NO)){
    			consultaRicDTO.setNombreCambioFechaCorteRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_NO);
    		}else{
    			consultaRicDTO.setNombreCambioFechaCorteRegistroDiarioInventarioCombustibles("");
    		}
    	}else{
    		consultaRicDTO.setNombreCambioFechaCorteRegistroDiarioInventarioCombustibles("");
    	}
    	consultaRicDTO.setFechaCorteRegistroDiarioInventarioCombustibles(fechaCorteRegistroDiarioInventarioCombustibles);
    	DateFormat dateFormat = DateUtil.getShort24DateTimeFormatter();
    	String fechaCorteString = dateFormat.format(fechaCorteRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setHoraCorteRegistroDiarioInventarioCombustibles(fechaCorteString.substring(11, 16));
    	consultaRicDTO.setFechaRegistroDiarioInventarioCombustibles(fechaRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setUsuarioRegistroDiarioInventarioCombustibles(usuarioRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setCambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles(cambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles);
    	if(cambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles != null){
    		if(cambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_SI)){
    			consultaRicDTO.setNombreCambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_SI);
    		}else if(cambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_NO)){
    			consultaRicDTO.setNombreCambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_NO);
    		}else{
    			consultaRicDTO.setNombreCambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles("");
    		}
    	}else{
    		consultaRicDTO.setNombreCambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles("");
    	}
    	consultaRicDTO.setExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles(existenciaFisicaAnteriorRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setCambioComprasRegistroDiarioInventarioCombustibles(cambioComprasRegistroDiarioInventarioCombustibles);
    	if(cambioComprasRegistroDiarioInventarioCombustibles != null){
    		if(cambioComprasRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_SI)){
    			consultaRicDTO.setNombreCambioComprasRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_SI);
    		}else if(cambioComprasRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_NO)){
    			consultaRicDTO.setNombreCambioComprasRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_NO);
    		}else{
    			consultaRicDTO.setNombreCambioComprasRegistroDiarioInventarioCombustibles("");
    		}
    	}else{
    		consultaRicDTO.setNombreCambioComprasRegistroDiarioInventarioCombustibles("");
    	}
    	consultaRicDTO.setComprasRegistroDiarioInventarioCombustibles(comprasRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setCambioVentasRegistroDiarioInventarioCombustibles(cambioVentasRegistroDiarioInventarioCombustibles);
    	if(cambioVentasRegistroDiarioInventarioCombustibles != null){
    		if(cambioVentasRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_SI)){
    			consultaRicDTO.setNombreCambioVentasRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_SI);
    		}else if(cambioVentasRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_NO)){
    			consultaRicDTO.setNombreCambioVentasRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_NO);
    		}else{
    			consultaRicDTO.setNombreCambioVentasRegistroDiarioInventarioCombustibles("");
    		}
    	}else{
    		consultaRicDTO.setNombreCambioVentasRegistroDiarioInventarioCombustibles("");
    	}
    	consultaRicDTO.setVentasRegistroDiarioInventarioCombustibles(ventasRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setCambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles(cambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles);
    	if(cambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles != null){
    		if(cambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_SI)){
    			consultaRicDTO.setNombreCambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_SI);
    		}else if(cambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_NO)){
    			consultaRicDTO.setNombreCambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_NO);
    		}else{
    			consultaRicDTO.setNombreCambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles("");
    		}
    	}else{
    		consultaRicDTO.setNombreCambioExistenciaTeoricaActualRegistroDiarioInventarioCombustibles("");
    	}
    	consultaRicDTO.setExistenciaTeoricaActualRegistroDiarioInventarioCombustibles(existenciaTeoricaActualRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setCambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles(cambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles);
    	if(cambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles != null){
    		if(cambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_SI)){
    			consultaRicDTO.setNombreCambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_SI);
    		}else if(cambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_NO)){
    			consultaRicDTO.setNombreCambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_NO);
    		}else{
    			consultaRicDTO.setNombreCambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles("");
    		}
    	}else{
    		consultaRicDTO.setNombreCambioExistenciaFisicaActualRegistroDiarioInventarioCombustibles("");
    	}
    	consultaRicDTO.setExistenciaFisicaActualRegistroDiarioInventarioCombustibles(existenciaFisicaActualRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setCambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles(cambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles);
    	if(cambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles != null){
    		if(cambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_SI)){
    			consultaRicDTO.setNombreCambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_SI);
    		}else if(cambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_NO)){
    			consultaRicDTO.setNombreCambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_NO);
    		}else{
    			consultaRicDTO.setNombreCambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles("");
    		}
    	}else{
    		consultaRicDTO.setNombreCambioDiferenciaExistenciasRegistroDiarioInventarioCombustibles("");
    	}
    	consultaRicDTO.setDiferenciaExistenciasRegistroDiarioInventarioCombustibles(diferenciaExistenciasRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setCambioDevolucionesRegistroDiarioInventarioCombustibles(cambioDevolucionesRegistroDiarioInventarioCombustibles);
    	if(cambioDevolucionesRegistroDiarioInventarioCombustibles != null){
    		if(cambioDevolucionesRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_SI)){
    			consultaRicDTO.setNombreCambioDevolucionesRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_SI);
    		}else if(cambioDevolucionesRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_NO)){
    			consultaRicDTO.setNombreCambioDevolucionesRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_NO);
    		}else{
    			consultaRicDTO.setNombreCambioDevolucionesRegistroDiarioInventarioCombustibles("");
    		}
    	}else{
    		consultaRicDTO.setNombreCambioDevolucionesRegistroDiarioInventarioCombustibles("");
    	}
    	consultaRicDTO.setDevolucionesRegistroDiarioInventarioCombustibles(devolucionesRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setObservacionesHistorialRegistroDiarioInventarioCombustibles(observacionesHistorialRegistroDiarioInventarioCombustibles);
    	consultaRicDTO.setNumeroRho(numeroRho);
    	consultaRicDTO.setFueraRangoHoraCorteRegistroDiarioInventarioCombustibles(fueraRangoHoraCorteRegistroDiarioInventarioCombustibles);
    	if(fueraRangoHoraCorteRegistroDiarioInventarioCombustibles != null){
    		if(fueraRangoHoraCorteRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_SI)){
    			consultaRicDTO.setNombreFueraRangoHoraCorteRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_SI);
    		}else if(fueraRangoHoraCorteRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_NO)){
    			consultaRicDTO.setNombreFueraRangoHoraCorteRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_NO);
    		}else{
    			consultaRicDTO.setNombreFueraRangoHoraCorteRegistroDiarioInventarioCombustibles("");
    		}
    	}else{
    		consultaRicDTO.setNombreFueraRangoHoraCorteRegistroDiarioInventarioCombustibles("");
    	}
    	consultaRicDTO.setFueraPlazoRegistroDiarioInventarioCombustibles(fueraPlazoRegistroDiarioInventarioCombustibles);
    	if(fueraPlazoRegistroDiarioInventarioCombustibles != null){
    		if(fueraPlazoRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_SI)){
    			consultaRicDTO.setNombreFueraPlazoRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_SI);
    		}else if(fueraPlazoRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_NO)){
    			consultaRicDTO.setNombreFueraPlazoRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_NO);
    		}else{
    			consultaRicDTO.setNombreFueraPlazoRegistroDiarioInventarioCombustibles("");
    		}
    	}else{
    		consultaRicDTO.setNombreFueraPlazoRegistroDiarioInventarioCombustibles("");
    	}
    	consultaRicDTO.setVigenteHistorialRegistroDiarioInventarioCombustibles(vigenteHistorialRegistroDiarioInventarioCombustibles);
    	if(vigenteHistorialRegistroDiarioInventarioCombustibles != null){
    		if(vigenteHistorialRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_SI)){
    			consultaRicDTO.setNombreVigenteHistorialRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_SI);
    		}else if(vigenteHistorialRegistroDiarioInventarioCombustibles.equals(Constantes.VALOR_NO)){
    			consultaRicDTO.setNombreVigenteHistorialRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_NO);
    		}else{
    			consultaRicDTO.setNombreVigenteHistorialRegistroDiarioInventarioCombustibles("");
    		}
    	}else{
    		consultaRicDTO.setNombreVigenteHistorialRegistroDiarioInventarioCombustibles("");
    	}
    	consultaRicDTO.setEstadoHistorialRegistroDiarioInventarioCombustibles(estadoHistorialRegistroDiarioInventarioCombustibles);
    	if(estadoHistorialRegistroDiarioInventarioCombustibles != null){
    		if(estadoHistorialRegistroDiarioInventarioCombustibles.equals(Constantes.ESTADO_ACTIVO)){
    			consultaRicDTO.setNombreEstadoHistorialRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_ESTADO_ACTIVO);
    		}else if(estadoHistorialRegistroDiarioInventarioCombustibles.equals(Constantes.ESTADO_INACTIVO)){
    			consultaRicDTO.setNombreEstadoHistorialRegistroDiarioInventarioCombustibles(Constantes.NOMBRE_ESTADO_INACTIVO);
    		}else{
    			consultaRicDTO.setNombreEstadoHistorialRegistroDiarioInventarioCombustibles("");
    		}
    	}else{
    		consultaRicDTO.setNombreEstadoHistorialRegistroDiarioInventarioCombustibles("");
    	}
    	return consultaRicDTO;
    }

	public Long getIdHistorialRegistroDiarioInventarioCombustibles() {
		return idHistorialRegistroDiarioInventarioCombustibles;
	}

	public void setIdHistorialRegistroDiarioInventarioCombustibles(
			Long idHistorialRegistroDiarioInventarioCombustibles) {
		this.idHistorialRegistroDiarioInventarioCombustibles = idHistorialRegistroDiarioInventarioCombustibles;
	}

	public PghRegistroDiarioInventarioCombustibles getRegistroDiarioInventarioCombustibles() {
		return registroDiarioInventarioCombustibles;
	}

	public void setRegistroDiarioInventarioCombustibles(
			PghRegistroDiarioInventarioCombustibles registroDiarioInventarioCombustibles) {
		this.registroDiarioInventarioCombustibles = registroDiarioInventarioCombustibles;
	}

	public MdiMaestroColumna getTipoOperacionMaestro() {
		return tipoOperacionMaestro;
	}

	public void setTipoOperacionMaestro(MdiMaestroColumna tipoOperacionMaestro) {
		this.tipoOperacionMaestro = tipoOperacionMaestro;
	}
	
	public MdiMaestroColumna getTipoCanalMaestro() {
		return tipoCanalMaestro;
	}

	public void setTipoCanalMaestro(MdiMaestroColumna tipoCanalMaestro) {
		this.tipoCanalMaestro = tipoCanalMaestro;
	}

	public String getCambioPeriodoRegistroDiarioInventarioCombustibles() {
		return cambioPeriodoRegistroDiarioInventarioCombustibles;
	}

	public void setCambioPeriodoRegistroDiarioInventarioCombustibles(
			String cambioPeriodoRegistroDiarioInventarioCombustibles) {
		this.cambioPeriodoRegistroDiarioInventarioCombustibles = cambioPeriodoRegistroDiarioInventarioCombustibles;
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

	public String getCambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles() {
		return cambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles;
	}

	public void setCambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles(
			String cambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles) {
		this.cambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles = cambioExistenciaFisicaAnteriorRegistroDiarioInventarioCombustibles;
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

	public BigDecimal getDevolucionesRegistroDiarioInventarioCombustibles() {
		return devolucionesRegistroDiarioInventarioCombustibles;
	}

	public void setDevolucionesRegistroDiarioInventarioCombustibles(
			BigDecimal devolucionesRegistroDiarioInventarioCombustibles) {
		this.devolucionesRegistroDiarioInventarioCombustibles = devolucionesRegistroDiarioInventarioCombustibles;
	}

	public String getObservacionesHistorialRegistroDiarioInventarioCombustibles() {
		return observacionesHistorialRegistroDiarioInventarioCombustibles;
	}

	public void setObservacionesHistorialRegistroDiarioInventarioCombustibles(
			String observacionesHistorialRegistroDiarioInventarioCombustibles) {
		this.observacionesHistorialRegistroDiarioInventarioCombustibles = observacionesHistorialRegistroDiarioInventarioCombustibles;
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

	public String getVigenteHistorialRegistroDiarioInventarioCombustibles() {
		return vigenteHistorialRegistroDiarioInventarioCombustibles;
	}

	public void setVigenteHistorialRegistroDiarioInventarioCombustibles(
			String vigenteHistorialRegistroDiarioInventarioCombustibles) {
		this.vigenteHistorialRegistroDiarioInventarioCombustibles = vigenteHistorialRegistroDiarioInventarioCombustibles;
	}

	public String getEstadoHistorialRegistroDiarioInventarioCombustibles() {
		return estadoHistorialRegistroDiarioInventarioCombustibles;
	}

	public void setEstadoHistorialRegistroDiarioInventarioCombustibles(
			String estadoHistorialRegistroDiarioInventarioCombustibles) {
		this.estadoHistorialRegistroDiarioInventarioCombustibles = estadoHistorialRegistroDiarioInventarioCombustibles;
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

	@Override
    public int hashCode(){
        int hash = 0;
        hash += (idHistorialRegistroDiarioInventarioCombustibles!=null?idHistorialRegistroDiarioInventarioCombustibles.hashCode():0);
        return hash;
    }

	@Override
    public boolean equals(Object object){
        if(!(object instanceof PghHistorialRegistroDiarioInventarioCombustibles)){
            return false;
        }
        PghHistorialRegistroDiarioInventarioCombustibles other = (PghHistorialRegistroDiarioInventarioCombustibles)object;
        if((this.idHistorialRegistroDiarioInventarioCombustibles == null && other.idHistorialRegistroDiarioInventarioCombustibles != null) || (this.idHistorialRegistroDiarioInventarioCombustibles != null && !this.idHistorialRegistroDiarioInventarioCombustibles.equals(other.idHistorialRegistroDiarioInventarioCombustibles))){
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gob.osinergmin.siguoweb.domain.PghHistorialRegistroDiarioInventarioCombustibles[idHistorialRegistroDiarioInventarioCombustibles=" + idHistorialRegistroDiarioInventarioCombustibles + "]";
    }
    
}
