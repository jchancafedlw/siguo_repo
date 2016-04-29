package gob.osinergmin.siguoweb.service.impl;

import java.util.ArrayList;
import java.util.List;

import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.RegistroHidrocarburoDTO;
import gob.osinergmin.mdicommon.remote.RegistroHidrocarburoEndpoint;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.RegistroHidrocarburoService;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("RegistroHidrocarburoServiceImpl")
public class RegistroHidrocarburoServiceImpl implements  RegistroHidrocarburoService{

	 private static final Logger LOG = LoggerFactory.getLogger(RegistroHidrocarburoServiceImpl.class);
	 
	 /*	@Inject
	    private CrudService crud;

	    @Autowired
	    private RegistroHidrocarburoEndpoint registroHidrocarburoEndpoint;
*/
		@Override
		public List<RegistroHidrocarburoDTO> obtenerEstadoRHO() {
			
			List<RegistroHidrocarburoDTO> listaRegistroHidrocarburoDTO = new ArrayList<RegistroHidrocarburoDTO>();
			/*ObtenerRegistroHidrocarburoOutRO response=registroHidrocarburoEndpoint.obtenerEstadoRHO(); 
			
			if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
				List<RegistroHidrocarburoDTO> listaRegistroHidrocarburo= response.getListaRegistroHidrocarburoDTO();
				//listaRegistroHidrocarburoDTO= 
			}*/
			return listaRegistroHidrocarburoDTO;
		}
	    
	    
	 
}
