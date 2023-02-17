/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gob.osinergmin.siguoweb.service;


//import gob.osinergmin.sibad.domain.dto.UsuarioDTO;
import java.util.List;

import gob.osinergmin.siguoweb.dto.UbigeodpdDTO;
import gob.osinergmin.siguoweb.dto.filter.UbigeoDPDFilter;


public interface UbigeoDPDService {
    public List<UbigeodpdDTO> listarUbigeoDPD (UbigeoDPDFilter filtro);
    //public AutoayudaDTO editarAutoayuda(AutoayudaDTO autoayudaDTO,UsuarioDTO usuarioDTO);
}
