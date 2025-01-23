package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.AlmacenamientoDTO;
import gob.osinergmin.mdicommon.domain.dto.CompartimientoDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoXCompartimientoDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.siguoweb.domain.PghAlmacenamiento;
import gob.osinergmin.siguoweb.dto.AlmacenamientoHerTempDTO;
import gob.osinergmin.siguoweb.dto.AlmacenamientoViewDTO;
import gob.osinergmin.siguoweb.dto.CompartimientoTempDTO;
import gob.osinergmin.siguoweb.dto.CompartimientoViewDTO;
import gob.osinergmin.siguoweb.dto.ProductoXCompartimientoTempDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.exception.AlmacenamientoException;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Clase de servicio local para almacenamiento
 * @author eortiz
 *
 */
public interface AlmacenamientoService {
	
	/* OSINE_SFS-598 - RSIS 11 - Inicio */
	// Almacenamiento
	public List<AlmacenamientoDTO> listarAlmacenamientos(AlmacenamientoDTO almacenamiento);
	
	public Map<String, Object> guardarAlmacenamientoTanque(AlmacenamientoDTO almacenamiento, UsuarioDTO usuario);
	
	public Map<String, Object> actualizarAlmacenamientoTanque(AlmacenamientoDTO almacenamiento, UsuarioDTO usuario);
	
	public AlmacenamientoDTO eliminarAlmacenamientoTanque(Long idAlmacenamiento, String estado, UsuarioDTO usuario, boolean eliminarCompartimiento);
	
	// Compartimientos
	public List<CompartimientoDTO> listarCompartimientos(CompartimientoDTO almacenamiento);
	
	public Map<String, Object> guardarCompartimientoTanque(CompartimientoDTO almacenamiento, UsuarioDTO usuario);
	
	public Map<String, Object> actualizarCompartimientoTanque(CompartimientoDTO almacenamiento, UsuarioDTO usuario);
	
	public CompartimientoDTO eliminarCompartimientoTanque(CompartimientoDTO compartimiento, String estado, UsuarioDTO usuario, boolean eliminarProducto);
	
	// Productos
	public List<ProductoXCompartimientoDTO> listarProductosXCompartimiento(ProductoXCompartimientoDTO productoXCompartimiento);
	
	public Map<String, Object> guardarProductoXCompartimiento(ProductoXCompartimientoDTO productoXCompartimiento, Long idProductoXCompartimientoExistente,UsuarioDTO usuario);
	
	// REQF-002 - Inicio
	public Map<String, Object> updateProductoXCompartimiento(CompartimientoDTO compartimientoDto, UsuarioDTO usuarioDto, ProductoXCompartimientoDTO productoXCompartimientoDto);
	void updateTanqueClTipoEstado(CompartimientoDTO compartimientoDto, ProductoXCompartimientoDTO productoXCompartimientoDto, UsuarioDTO usuarioDto);
	// REQF-002 - Fin
	
	public ProductoXCompartimientoDTO eliminarProductoXCompartimiento(Long idProductoXCompartimiento, String estado, UsuarioDTO usuario);
	/* OSINE_SFS-598 - RSIS 11 - Fin */
	/**
	 * Guarda un registro de almacenamiento
	 * @param almacenamiento almacenamiento a registrar
	 * @param usuario operador
	 * @return id de almacenamiento registrado
	 * @throws AlmacenamientoException
	 */
	public Long guardarAlmacenamiento(AlmacenamientoViewDTO almacenamiento, UsuarioViewDTO usuario) throws AlmacenamientoException;
	
	/**
	 * Editar un registro de almacenamiento
	 * @param almacenamiento almacenamiento a editar
	 * @param usuario operador
	 * @return id de almacenamietno editado
	 * @throws AlmacenamientoException
	 */
	public Long editarAlmacenamiento(AlmacenamientoViewDTO almacenamiento, UsuarioViewDTO usuario) throws AlmacenamientoException;
	
	/**
	 * Elminar un registro de almacenamiento
	 * @param almacenamiento almacenamiento a eliminar
	 * @param usuario operador
	 * @return id de almacenamiento a eliminar
	 * @throws AlmacenamientoException 
	 */
	public Long eliminarAlmacenamiento(Long idAlmacenamiento, UsuarioViewDTO usuario) throws AlmacenamientoException;
	
	/**
	 * Crea un compartimiento con su lista de productos iniciales
	 * @param compartimiento compartimiento a guardar
	 * @param usuario operador
	 * @return comartimiento guardado
	 * @throws AlmacenamientoException
	 */
	public CompartimientoViewDTO guardarCompartimiento(CompartimientoViewDTO compartimiento, UsuarioViewDTO usuario) throws AlmacenamientoException;
	
	/**
	 * Editar un compartimiento con su lista de productos iniciales
	 * @param compartimiento compartimiento a editar
	 * @param usuario operador
	 * @return compartimeinto editado
	 * @throws AlmacenamientoException
	 */
	public CompartimientoViewDTO editarCompartimiento(CompartimientoViewDTO compartimiento, UsuarioViewDTO usuario) throws AlmacenamientoException;
	
	/**
	 * Elimina logicamente un compartimiento y sus productos
	 * @param idCompartimiento id compartimiento a eliminar
	 * @param usuario operador
	 * @return id compartimiento eliminado
	 * @throws AlmacenamientoException
	 */
	public Long eliminarCompartimiento(Long idCompartimiento, UsuarioViewDTO usuario) throws AlmacenamientoException;

	public CompartimientoDTO getCompartimientoById(Long idCompartimiento);

	public AlmacenamientoDTO getAlmacenamientoById(Long idAlmacenamiento);

	public Set<String> getSetAplicaPruebaHermeticidad();

	public List<AlmacenamientoHerTempDTO> listarAlmacenamientosTemp(AlmacenamientoHerTempDTO almacenamientoTempDTO);

	public List<CompartimientoTempDTO> listarCompartimientosTemp(CompartimientoTempDTO compartimientoDTO);

	public AlmacenamientoHerTempDTO getAlmacenamientoByIdTemp(Long idAlmacenamiento);

	public AlmacenamientoHerTempDTO eliminarAlmacenamientoTanqueTemp(Long idItem, String constanteInactivo, UsuarioDTO usuarioDTO, boolean eliminarCompartimiento);

	public CompartimientoTempDTO getCompartimientoByIdTemp(Long idCompartimiento);

	public List<ProductoXCompartimientoTempDTO> listarProductosXCompartimientoTemp(ProductoXCompartimientoTempDTO productoXCompartimientoTempDTO);

	public Map<String, Object> guardarAlmacenamientoTanqueTemp(AlmacenamientoHerTempDTO almacenamiento, List<CompartimientoTempDTO> listaCompartimiento, List<ProductoXCompartimientoTempDTO> producto,
			UsuarioDTO usuarioDTO);

	public CompartimientoTempDTO getCompartimientoByIdCompTemp(Long idItem);

	public CompartimientoTempDTO getCompartimientoByIdItemTemp(Long idItem);


	public CompartimientoViewDTO guardarCompartimientoTemp(CompartimientoTempDTO compartimiento, UsuarioViewDTO usuario)
			throws AlmacenamientoException;

	public ProductoXCompartimientoTempDTO getProductosXCompartimientoTemp(ProductoXCompartimientoTempDTO productoDTO);

	public List<CompartimientoTempDTO> listarCompartimientosTempByIdAlmacen(CompartimientoTempDTO compartimientoDTO);

	public Map<String, Object> guardarCompartimientoTanqueTemp(AlmacenamientoDTO listaAlmacenamiento, List<ProductoXCompartimientoTempDTO> producto, CompartimientoTempDTO compartimiento	, UsuarioDTO usuarioDTO);

	public CompartimientoTempDTO eliminarCompartimientoTanqueTemp(CompartimientoTempDTO compartimiento,
			String constanteInactivo, UsuarioDTO usuarioDTO, boolean eliminarProducto);

	public Map<String, Object> actualizarAlmacenamientoTanqueTemp(AlmacenamientoHerTempDTO almacenamiento, UsuarioDTO usuario);

	Map<String, Object> guardarCompartimientoTanqueTemp2(PghAlmacenamiento registro2,
			List<ProductoXCompartimientoTempDTO> producto, List<CompartimientoTempDTO> listaCompartimiento,
			UsuarioDTO usuario);


}
