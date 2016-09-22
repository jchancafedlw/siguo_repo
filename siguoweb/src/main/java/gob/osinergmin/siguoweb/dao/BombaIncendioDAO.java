/**
* Resumen
* Objeto			: BombaIncendioDAO.java
* Descripción		: Clase BombaIncendioDAO que contiene los métodos para hacer consultas..
* PR de Creación	: OSINE_SFS-598-RSIS24.
* Autor				: Víctor Rojas Barboza
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/
package gob.osinergmin.siguoweb.dao;

import java.util.List;

import gob.osinergmin.mdicommon.domain.dto.BombaIncendioDTO;
import gob.osinergmin.mdicommon.domain.ui.BombaFilter;
import gob.osinergmin.siguoweb.domain.PghBombaIncendio;

public interface BombaIncendioDAO {
	public void guardar(PghBombaIncendio pghBombaIncendio ) throws Exception;
	public void eliminar(PghBombaIncendio pghBombaIncendio ) throws Exception;
	public void actualizar(PghBombaIncendio pghBombaIncendio ) throws Exception;
	public List<PghBombaIncendio> listarBombas(BombaFilter bombaFilter) throws Exception;
	
}
