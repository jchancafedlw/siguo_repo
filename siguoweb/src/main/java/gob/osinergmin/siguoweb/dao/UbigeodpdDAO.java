/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.dao;


//import gob.osinergmin.sibad.domain.dto.UsuarioDTO;
import java.util.List;

import gob.osinergmin.siguoweb.dto.UbigeodpdDTO;
import gob.osinergmin.siguoweb.dto.filter.UbigeoDPDFilter;
import gob.osinergmin.siguoweb.service.exception.UbigeoDPDException;

/**
 *
 * @author jpiro
 */
public interface UbigeodpdDAO {
    public List<UbigeodpdDTO> find(UbigeoDPDFilter filtro) throws UbigeoDPDException;
    //public AutoayudaDTO update(AutoayudaDTO autoayudaDTO,UsuarioDTO usuarioDTO) throws AutoayudaException;
}
