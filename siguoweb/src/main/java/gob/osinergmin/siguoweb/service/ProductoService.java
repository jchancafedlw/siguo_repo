/**
* Resumen
* Objeto			: ProductoService.java
* Descripción		: Objeto con las interfaces del service de Producto.
* PR de Creación	: OSINE_SFS-598-RSIS-21.
* Autor				: Hernan Torres Saenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.service;

import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.ui.ProductoFilter;
import gob.osinergmin.siguoweb.dto.GenericBeanDTO;

import java.util.List;

public interface ProductoService {
	
	// Lista de Productos
	public List<ProductoDTO> listarProductos(ProductoFilter producto);

	// REQF-007 - BITMINDS - Inicio
	ProductoDTO getById(ProductoFilter productoFilter);
	// REQF-007 - BITMINDS - Fin
	
	/* OSINE_SFS-598 - RSIS 17 - Inicio */
	public List<ProductoDTO> buscarProducto(ProductoFilter producto);
	public List<ProductoDTO> buscarProductoCompartimiento(ProductoFilter producto);
   /* OSINE_SFS-598 - RSIS 17 - Fin */
	
	public List<GenericBeanDTO> listarProductosBean(String estadoProducto) throws Exception;
	
	
	public List<ProductoDTO> buscarProductoUnidadSupervisada(Long idUnidadSupervisada);
	public List<ProductoDTO> buscarProductosByCriteria(ProductoFilter criteria);

}
