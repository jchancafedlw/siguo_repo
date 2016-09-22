package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.ui.ProductoFilter;

public interface ProductoDAO {

	public List<ProductoDTO> buscarProducto(ProductoFilter productoFilter);

}
