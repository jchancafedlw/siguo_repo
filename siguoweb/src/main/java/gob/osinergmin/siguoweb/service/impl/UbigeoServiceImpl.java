package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.DepartamentoDTO;
import gob.osinergmin.mdicommon.domain.dto.DistritoDTO;
import gob.osinergmin.mdicommon.domain.dto.ProvinciaDTO;
import gob.osinergmin.mdicommon.domain.in.ObtenerDistritosInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerProvinciasInRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerDepartamentosOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerDistritosOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerProvinciasOutRO;
import gob.osinergmin.mdicommon.remote.UbigeoEndpoint;
import gob.osinergmin.siguoweb.dto.DepartamentoViewDTO;
import gob.osinergmin.siguoweb.dto.DistritoViewDTO;
import gob.osinergmin.siguoweb.dto.ProvinciaViewDTO;
import gob.osinergmin.siguoweb.service.UbigeoService;
import gob.osinergmin.siguoweb.service.builderWS.UbigeoWSBuilder;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.springframework.stereotype.Service;

@Service("UbigeoService")
public class UbigeoServiceImpl implements UbigeoService {
	@Inject
	private UbigeoEndpoint ubigeoEndpoint;

	public List<DepartamentoViewDTO> obtenerDepartamentos() {

		List<DepartamentoViewDTO> listaDepartamentoDTO = new ArrayList<DepartamentoViewDTO>();
		ObtenerDepartamentosOutRO response = ubigeoEndpoint
				.obtenerDepartamentos();

		if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta()
				.getResultado())) {
			List<DepartamentoDTO> listaDepartamento = response
					.getListaDepartamentos();
			listaDepartamentoDTO = UbigeoWSBuilder
					.listaDepartamentoViewDTO(listaDepartamento);
		}
		return listaDepartamentoDTO;
	}

	@Override
	public List<ProvinciaViewDTO> obtenerProvincias(String idDepartamento) {

		List<ProvinciaViewDTO> listaProvinciaDTO = new ArrayList<ProvinciaViewDTO>();

		ObtenerProvinciasInRO peticion = new ObtenerProvinciasInRO();
		peticion.setIdDepartamento(idDepartamento);

		ObtenerProvinciasOutRO response = ubigeoEndpoint
				.obtenerProvincias(peticion);

		if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta()
				.getResultado())) {
			List<ProvinciaDTO> listaProvincia = response.getListaProvincias();
			listaProvinciaDTO = UbigeoWSBuilder
					.listaProvinciaViewDTO(listaProvincia);
		}
		return listaProvinciaDTO;
	}

	@Override
	public List<DistritoViewDTO> obtenerDistritos(String idDepartamento,
			String idProvincia) {

		List<DistritoViewDTO> listaDistritoDTO = new ArrayList<DistritoViewDTO>();

		ObtenerDistritosInRO peticion = new ObtenerDistritosInRO();
		peticion.setIdProvincia(idProvincia);
		peticion.setIdDepartamento(idDepartamento);

		ObtenerDistritosOutRO response = ubigeoEndpoint
				.obtenerDistritos(peticion);

		if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta()
				.getResultado())) {
			List<DistritoDTO> listaDistrito = response.getListaDistritos();
			listaDistritoDTO = UbigeoWSBuilder
					.listaDistritoViewDTO(listaDistrito);
		}
		return listaDistritoDTO;
	}
}
