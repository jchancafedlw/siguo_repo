package gob.osinergmin.siguoweb.service.builderWS;

import gob.osinergmin.mdicommon.domain.dto.CoordenadaDTO;
import gob.osinergmin.mdicommon.domain.dto.DireccionEmpSupDTO;
import gob.osinergmin.mdicommon.domain.dto.DireccionUnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.PuntoDTO;
import gob.osinergmin.mdicommon.domain.dto.UbigeoDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.busqueda.BusquedaDireccionxUnidadSupervidaDTO;
import gob.osinergmin.siguoweb.dto.CoordenadaViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
import gob.osinergmin.siguoweb.dto.PuntoViewDTO;
import gob.osinergmin.siguoweb.dto.UbigeoViewDTO;
import gob.osinergmin.siguoweb.util_old.Constantes;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

public class DireccionUnidadSupervisadaWSBuilder {

    public static final String getListaDireccionEmpSupBO = null;

	public static List<DireccionUnidadSupervisadaDTO> getListDireccionUnidadSupervisadaDTO(List<DireccionUnidadSupervisadaViewDTO> listaDireccionUnidadSupervisadaView) {
		List<DireccionUnidadSupervisadaDTO> listaDireccionUnidadSupervisada = new ArrayList<DireccionUnidadSupervisadaDTO>();
		for (DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisadaViewDTO : listaDireccionUnidadSupervisadaView) {
	
		    DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaDTO = getDireccionUnidadSupervisadaDTO(direccionUnidadSupervisadaViewDTO);
//		    UbigeoDTO departamento = new UbigeoDTO();
//		    departamento.setIdDepartamento(direccionUnidadSupervisadaViewDTO.getDepartamento().getIdDepartamento());
//		
//		    UbigeoDTO provincia = new UbigeoDTO();
//		    provincia.setIdProvincia(direccionUnidadSupervisadaViewDTO.getProvincia().getIdProvincia());
//		
//		    UbigeoDTO distrito = new UbigeoDTO();
//		    distrito.setIdDistrito(direccionUnidadSupervisadaViewDTO.getDistrito().getIdDistrito());
//	
//		    UnidadSupervisadaDTO unidadSupervisadaDTO = new UnidadSupervisadaDTO();
//		    unidadSupervisadaDTO.setIdUnidadSupervisada(direccionUnidadSupervisadaViewDTO.getIdUnidadSupervisada());
//	
//		    DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaDTO = new DireccionUnidadSupervisadaDTO();
//		    direccionUnidadSupervisadaDTO.setBlockChallet(direccionUnidadSupervisadaViewDTO.getBlockChalet());
//		    direccionUnidadSupervisadaDTO.setDescripcionVia(direccionUnidadSupervisadaViewDTO.getDescripcionVia());
//		    direccionUnidadSupervisadaDTO.setDireccionCompleta(direccionUnidadSupervisadaViewDTO.getDireccionCompleta());
//		    direccionUnidadSupervisadaDTO.setEstado(direccionUnidadSupervisadaViewDTO.getEstado());
//		    direccionUnidadSupervisadaDTO.setEtapa(direccionUnidadSupervisadaViewDTO.getEtapa());
//		    direccionUnidadSupervisadaDTO.setIdTipoDireccion(MaestroColumnaWSBuilder.getMaestroColumnaDTO(direccionUnidadSupervisadaViewDTO.getTipoDireccion()));
//		    direccionUnidadSupervisadaDTO.setIdTipoVia(MaestroColumnaWSBuilder.getMaestroColumnaDTO(direccionUnidadSupervisadaViewDTO.getTipoVia()));
//		    direccionUnidadSupervisadaDTO.setInterior(direccionUnidadSupervisadaViewDTO.getInterior());
//		    direccionUnidadSupervisadaDTO.setKilometro(direccionUnidadSupervisadaViewDTO.getKilometro());
//		    direccionUnidadSupervisadaDTO.setLote(direccionUnidadSupervisadaViewDTO.getLote());
//		    direccionUnidadSupervisadaDTO.setManzana(direccionUnidadSupervisadaViewDTO.getManzana());
//		    direccionUnidadSupervisadaDTO.setNumeroDepartamento(direccionUnidadSupervisadaViewDTO.getNumeroDepartamento());
//		    direccionUnidadSupervisadaDTO.setNumeroVia(direccionUnidadSupervisadaViewDTO.getNumeroVia());
//		    direccionUnidadSupervisadaDTO.setReferencia(direccionUnidadSupervisadaViewDTO.getReferencia());
//	
//		    direccionUnidadSupervisadaDTO.setDepartamento(departamento);
//		    direccionUnidadSupervisadaDTO.setProvincia(provincia);
//		    direccionUnidadSupervisadaDTO.setDistrito(distrito);
//			
//		    direccionUnidadSupervisadaDTO.setUnidadSupervisada(unidadSupervisadaDTO);
//		    direccionUnidadSupervisadaDTO.setUrbanizacion(direccionUnidadSupervisadaViewDTO.getUrbanizacion());
//		    if (direccionUnidadSupervisadaViewDTO.getListaCoordenadas() != null && !direccionUnidadSupervisadaViewDTO.getListaCoordenadas().isEmpty()) {
//	
//			PuntoDTO puntoDTO = new PuntoDTO();
//			puntoDTO.setCoordenadaX(direccionUnidadSupervisadaViewDTO.getListaCoordenadas().get(0).getListaPuntos().get(0).getCoordenadaX());
//			puntoDTO.setCoordenadaY(direccionUnidadSupervisadaViewDTO.getListaCoordenadas().get(0).getListaPuntos().get(0).getCoordenadaY());
//			puntoDTO.setEstado("1");
//			List<PuntoDTO> listaPuntos = new ArrayList<PuntoDTO>();
//			listaPuntos.add(puntoDTO);
//	
//			CoordenadaDTO coordenaDTO = new CoordenadaDTO();
//			coordenaDTO.setListaPuntos(listaPuntos);
//			coordenaDTO.setEstado("1");
//			List<CoordenadaDTO> listaCoordenadas = new ArrayList<CoordenadaDTO>();
//			listaCoordenadas.add(coordenaDTO);
//	
//			direccionUnidadSupervisadaDTO.setListaCoordenadas(listaCoordenadas);
//		    }
	
		    listaDireccionUnidadSupervisada.add(direccionUnidadSupervisadaDTO);
		}
		return listaDireccionUnidadSupervisada;
    }

    public static List<DireccionUnidadSupervisadaViewDTO> getListBusquedaDireccionxUnidadSupervida(List<BusquedaDireccionxUnidadSupervidaDTO> listaDireccionUnidadSupervisadaDTO) {
		List<DireccionUnidadSupervisadaViewDTO> listaDireccionUnidadSupervisadaView = new ArrayList<DireccionUnidadSupervisadaViewDTO>();
		if (listaDireccionUnidadSupervisadaDTO != null) {
		    for (BusquedaDireccionxUnidadSupervidaDTO busquedaDireccionxUnidadSupervidaDTO : listaDireccionUnidadSupervisadaDTO) {
			System.out.println("-- busquedaDireccionxUnidadSupervidaDTO.getIdDirccionUnidadSuprvisada = "+busquedaDireccionxUnidadSupervidaDTO.getIdDirccionUnidadSuprvisada());
			DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisadaViewDTO = new DireccionUnidadSupervisadaViewDTO();
			direccionUnidadSupervisadaViewDTO.setBlockChalet(busquedaDireccionxUnidadSupervidaDTO.getBlockChallet());
			direccionUnidadSupervisadaViewDTO.setDescripcionVia(busquedaDireccionxUnidadSupervidaDTO.getDescripcionVia());
			direccionUnidadSupervisadaViewDTO.setDireccionCompleta(busquedaDireccionxUnidadSupervidaDTO.getDireccionCompleta());
			direccionUnidadSupervisadaViewDTO.setEtapa(busquedaDireccionxUnidadSupervidaDTO.getEtapa());
			direccionUnidadSupervisadaViewDTO.setEstado(busquedaDireccionxUnidadSupervidaDTO.getEstado());
			direccionUnidadSupervisadaViewDTO.setIdDireccion(busquedaDireccionxUnidadSupervidaDTO.getIdDirccionUnidadSuprvisada());
			// direccionUnidadSupervisadaViewDTO.setIdUnidadSupervisada(busquedaDireccionxUnidadSupervidaDTO.getUnidadSupervisada().getIdUnidadSupervisada());
			direccionUnidadSupervisadaViewDTO.setInterior(busquedaDireccionxUnidadSupervidaDTO.getInterior());
			direccionUnidadSupervisadaViewDTO.setKilometro(busquedaDireccionxUnidadSupervidaDTO.getKilometro());
			direccionUnidadSupervisadaViewDTO.setLote(busquedaDireccionxUnidadSupervidaDTO.getLote());
			direccionUnidadSupervisadaViewDTO.setManzana(busquedaDireccionxUnidadSupervidaDTO.getManzana());
			direccionUnidadSupervisadaViewDTO.setNumeroDepartamento(busquedaDireccionxUnidadSupervidaDTO.getNumeroDepartamento());
			direccionUnidadSupervisadaViewDTO.setNumeroVia(busquedaDireccionxUnidadSupervidaDTO.getNumeroVia());
			direccionUnidadSupervisadaViewDTO.setReferencia(busquedaDireccionxUnidadSupervidaDTO.getReferencia());
			direccionUnidadSupervisadaViewDTO.setUrbanizacion(busquedaDireccionxUnidadSupervidaDTO.getUrbanizacion());
	
			UbigeoViewDTO departamento = new UbigeoViewDTO();
			departamento.setIdDepartamento(busquedaDireccionxUnidadSupervidaDTO.getIdDepartamento().toString());
			departamento.setNombre(busquedaDireccionxUnidadSupervidaDTO.getDepartamento());
			direccionUnidadSupervisadaViewDTO.setDepartamento(departamento);
	
			UbigeoViewDTO provincia = new UbigeoViewDTO();
			provincia.setIdProvincia(busquedaDireccionxUnidadSupervidaDTO.getIdProvincia().toString());
			provincia.setNombre(busquedaDireccionxUnidadSupervidaDTO.getProvincia());
			direccionUnidadSupervisadaViewDTO.setProvincia(provincia);
	
			UbigeoViewDTO distrito = new UbigeoViewDTO();
			distrito.setIdDistrito(busquedaDireccionxUnidadSupervidaDTO.getIdDistrito().toString());
			distrito.setNombre(busquedaDireccionxUnidadSupervidaDTO.getDistrito());
			direccionUnidadSupervisadaViewDTO.setDistrito(distrito);
	
			MaestroColumnaViewDTO tipoVia = new MaestroColumnaViewDTO();
			tipoVia.setDescripcion(busquedaDireccionxUnidadSupervidaDTO.getTipoVia());
			tipoVia.setIdMaestroColumna(busquedaDireccionxUnidadSupervidaDTO.getIdTipoVia());
			direccionUnidadSupervisadaViewDTO.setTipoVia(tipoVia);
	
			MaestroColumnaViewDTO tipoDireccion = new MaestroColumnaViewDTO();
			tipoDireccion.setDescripcion(busquedaDireccionxUnidadSupervidaDTO.getTipoDireccion());
			tipoDireccion.setIdMaestroColumna(busquedaDireccionxUnidadSupervidaDTO.getIdTipoDireccion());
			direccionUnidadSupervisadaViewDTO.setTipoDireccion(tipoDireccion);
	
			
			if(busquedaDireccionxUnidadSupervidaDTO.getIdCoordenada() != null){
			    List<PuntoViewDTO> listaPuntoView = new ArrayList<PuntoViewDTO>();
			    PuntoViewDTO puntoViewDTO = new PuntoViewDTO();
			    puntoViewDTO.setIdPunto(busquedaDireccionxUnidadSupervidaDTO.getIdPunto());
			    puntoViewDTO.setCoordenadaX(busquedaDireccionxUnidadSupervidaDTO.getCoordenadaX());
			    puntoViewDTO.setCoordenadaY(busquedaDireccionxUnidadSupervidaDTO.getCoordenadaY());
			    puntoViewDTO.setIdCoordenada(busquedaDireccionxUnidadSupervidaDTO.getIdCoordenada());
			    listaPuntoView.add(puntoViewDTO);
			    
			    List<CoordenadaViewDTO> listaCoordenadaView = new ArrayList<CoordenadaViewDTO>();
			    CoordenadaViewDTO coordenadaViewDTO = new CoordenadaViewDTO();
			    coordenadaViewDTO.setIdCoordenada(busquedaDireccionxUnidadSupervidaDTO.getIdCoordenada());
			    coordenadaViewDTO.setListaPuntos(listaPuntoView);
			    listaCoordenadaView.add(coordenadaViewDTO);
			    
			    direccionUnidadSupervisadaViewDTO.setListaCoordenadas(listaCoordenadaView);
			}
			listaDireccionUnidadSupervisadaView.add(direccionUnidadSupervisadaViewDTO);
		    }
		}
		return listaDireccionUnidadSupervisadaView;

    }

    public static List<DireccionUnidadSupervisadaViewDTO> getListDireccionUnidadSupervisadaViewDTO(List<DireccionUnidadSupervisadaDTO> listaDireccionUnidadSupervisadaDTO) {
		List<DireccionUnidadSupervisadaViewDTO> listaDireccionUnidadSupervisadaView = new ArrayList<DireccionUnidadSupervisadaViewDTO>();
		if (listaDireccionUnidadSupervisadaDTO != null) {
		    for (DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaDTO : listaDireccionUnidadSupervisadaDTO) {
			DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisadaViewDTO = new DireccionUnidadSupervisadaViewDTO();
			direccionUnidadSupervisadaViewDTO.setBlockChalet(direccionUnidadSupervisadaDTO.getBlockChallet());
			direccionUnidadSupervisadaViewDTO.setDescripcionVia(direccionUnidadSupervisadaDTO.getDescripcionVia());
			direccionUnidadSupervisadaViewDTO.setDireccionCompleta(direccionUnidadSupervisadaDTO.getDireccionCompleta());
			direccionUnidadSupervisadaViewDTO.setEtapa(direccionUnidadSupervisadaDTO.getEtapa());
			direccionUnidadSupervisadaViewDTO.setEstado(direccionUnidadSupervisadaDTO.getEstado());
			direccionUnidadSupervisadaViewDTO.setIdDireccion(direccionUnidadSupervisadaDTO.getIdDirccionUnidadSuprvisada());
			// direccionUnidadSupervisadaViewDTO.setIdUnidadSupervisada(direccionUnidadSupervisadaDTO.getUnidadSupervisada().getIdUnidadSupervisada());
			direccionUnidadSupervisadaViewDTO.setInterior(direccionUnidadSupervisadaDTO.getInterior());
			direccionUnidadSupervisadaViewDTO.setKilometro(direccionUnidadSupervisadaDTO.getKilometro());
			direccionUnidadSupervisadaViewDTO.setLote(direccionUnidadSupervisadaDTO.getLote());
			direccionUnidadSupervisadaViewDTO.setManzana(direccionUnidadSupervisadaDTO.getManzana());
			direccionUnidadSupervisadaViewDTO.setNumeroDepartamento(direccionUnidadSupervisadaDTO.getNumeroDepartamento());
			direccionUnidadSupervisadaViewDTO.setNumeroVia(direccionUnidadSupervisadaDTO.getNumeroVia());
			direccionUnidadSupervisadaViewDTO.setReferencia(direccionUnidadSupervisadaDTO.getReferencia());
			direccionUnidadSupervisadaViewDTO.setUrbanizacion(direccionUnidadSupervisadaDTO.getUrbanizacion());
	
			// UbigeoViewDTO departamento = new UbigeoViewDTO();
			// departamento.setIdDepartamento(direccionUnidadSupervisadaDTO.getUbigeo().getIdDepartamento());
			// direccionUnidadSupervisadaViewDTO.setDepartamento(departamento);
			//
			// UbigeoViewDTO provincia = new UbigeoViewDTO();
			// provincia.setIdProvincia(direccionUnidadSupervisadaDTO.getUbigeo().getIdProvincia());
			// direccionUnidadSupervisadaViewDTO.setProvincia(provincia);
			//
			// UbigeoViewDTO distrito = new UbigeoViewDTO();
			// distrito.setIdDistrito(direccionUnidadSupervisadaDTO.getUbigeo().getIdDistrito());
			// direccionUnidadSupervisadaViewDTO.setDistrito(distrito);
	
			MaestroColumnaViewDTO tipoDireccion = new MaestroColumnaViewDTO();
			tipoDireccion.setIdMaestroColumna(direccionUnidadSupervisadaDTO.getIdTipoDireccion().getIdMaestroColumna());
			direccionUnidadSupervisadaViewDTO.setTipoDireccion(tipoDireccion);
	
			MaestroColumnaViewDTO tipoVia = new MaestroColumnaViewDTO();
			tipoVia.setIdMaestroColumna(direccionUnidadSupervisadaDTO.getIdTipoVia().getIdMaestroColumna());
			direccionUnidadSupervisadaViewDTO.setTipoVia(tipoVia);
	
			listaDireccionUnidadSupervisadaView.add(direccionUnidadSupervisadaViewDTO);
		    }
		}
		return listaDireccionUnidadSupervisadaView;
    }

    public static DireccionUnidadSupervisadaDTO getDireccionUnidadSupervisadaDTO(DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisadaViewDTO) {

		UbigeoDTO departamento = new UbigeoDTO();
		departamento.setIdDepartamento(direccionUnidadSupervisadaViewDTO.getDepartamento().getIdDepartamento());
	
		UbigeoDTO provincia = new UbigeoDTO();
		provincia.setIdProvincia(direccionUnidadSupervisadaViewDTO.getProvincia().getIdProvincia());
	
		UbigeoDTO distrito = new UbigeoDTO();
		distrito.setIdDistrito(direccionUnidadSupervisadaViewDTO.getDistrito().getIdDistrito());
	
		UnidadSupervisadaDTO unidadSupervisadaDTO = new UnidadSupervisadaDTO();
		unidadSupervisadaDTO.setIdUnidadSupervisada(direccionUnidadSupervisadaViewDTO.getIdUnidadSupervisada());
	
		DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaDTO = new DireccionUnidadSupervisadaDTO();
	
		if(direccionUnidadSupervisadaViewDTO.getIdDireccion() != null && direccionUnidadSupervisadaViewDTO.getIdDireccion() != -1L){
		    direccionUnidadSupervisadaDTO.setIdDirccionUnidadSuprvisada(direccionUnidadSupervisadaViewDTO.getIdDireccion());    
		}
		
		direccionUnidadSupervisadaDTO.setBlockChallet(direccionUnidadSupervisadaViewDTO.getBlockChalet());
		direccionUnidadSupervisadaDTO.setDescripcionVia(direccionUnidadSupervisadaViewDTO.getDescripcionVia());
		direccionUnidadSupervisadaDTO.setDireccionCompleta(direccionUnidadSupervisadaViewDTO.getDireccionCompleta());
		direccionUnidadSupervisadaDTO.setEstado(direccionUnidadSupervisadaViewDTO.getEstado());
		direccionUnidadSupervisadaDTO.setEtapa(direccionUnidadSupervisadaViewDTO.getEtapa());
		direccionUnidadSupervisadaDTO.setIdTipoDireccion( MaestroColumnaWSBuilder.getMaestroColumnaDTO(direccionUnidadSupervisadaViewDTO.getTipoDireccion()));// direccionUnidadSupervisadaViewDTO.getTipoDireccion().getIdMaestroColumna());
		direccionUnidadSupervisadaDTO.setIdTipoVia( MaestroColumnaWSBuilder.getMaestroColumnaDTO(direccionUnidadSupervisadaViewDTO.getTipoVia())); // direccionUnidadSupervisadaViewDTO.getTipoVia().getIdMaestroColumna());
		direccionUnidadSupervisadaDTO.setInterior(direccionUnidadSupervisadaViewDTO.getInterior());
		direccionUnidadSupervisadaDTO.setKilometro(direccionUnidadSupervisadaViewDTO.getKilometro());
		direccionUnidadSupervisadaDTO.setLote(direccionUnidadSupervisadaViewDTO.getLote());
		direccionUnidadSupervisadaDTO.setManzana(direccionUnidadSupervisadaViewDTO.getManzana());
		direccionUnidadSupervisadaDTO.setNumeroDepartamento(direccionUnidadSupervisadaViewDTO.getNumeroDepartamento());
		direccionUnidadSupervisadaDTO.setNumeroVia(direccionUnidadSupervisadaViewDTO.getNumeroVia());
		direccionUnidadSupervisadaDTO.setReferencia(direccionUnidadSupervisadaViewDTO.getReferencia());
	
		direccionUnidadSupervisadaDTO.setDepartamento(departamento);
		direccionUnidadSupervisadaDTO.setProvincia(provincia);
		direccionUnidadSupervisadaDTO.setDistrito(distrito);
		
		direccionUnidadSupervisadaDTO.setUnidadSupervisada(unidadSupervisadaDTO);
		direccionUnidadSupervisadaDTO.setUrbanizacion(direccionUnidadSupervisadaViewDTO.getUrbanizacion());
		
		if (direccionUnidadSupervisadaViewDTO.getListaCoordenadas() != null && !direccionUnidadSupervisadaViewDTO.getListaCoordenadas().isEmpty()) {
		    PuntoDTO puntoDTO = new PuntoDTO();
		    puntoDTO.setCoordenadaX(direccionUnidadSupervisadaViewDTO.getListaCoordenadas().get(0).getListaPuntos().get(0).getCoordenadaX());
		    puntoDTO.setCoordenadaY(direccionUnidadSupervisadaViewDTO.getListaCoordenadas().get(0).getListaPuntos().get(0).getCoordenadaY());
		    puntoDTO.setEstado("1");
		    List<PuntoDTO> listaPuntos = new ArrayList<PuntoDTO>();
		    listaPuntos.add(puntoDTO);
	
		    CoordenadaDTO coordenaDTO = new CoordenadaDTO();
		    coordenaDTO.setListaPuntos(listaPuntos);
		    coordenaDTO.setEstado("1");
		    List<CoordenadaDTO> listaCoordenadas = new ArrayList<CoordenadaDTO>();
		    listaCoordenadas.add(coordenaDTO);
	
		    direccionUnidadSupervisadaDTO.setListaCoordenadas(listaCoordenadas);
		}
		
		return direccionUnidadSupervisadaDTO;
    }
    
    /**
     * Convierte DireccionUnidadSupervisadaDTO a  DireccionUnidadSupervisadaViewDTO
     * @param direccionDTO DireccionUnidadSupervisadaDTO a convertir
     * @return DireccionUnidadSupervisadaViewDTO convertido
     */
    public static DireccionUnidadSupervisadaViewDTO getDireccionEmpSupBO(DireccionUnidadSupervisadaDTO direccionDTO){
    	DireccionUnidadSupervisadaViewDTO direccionView = null;
		if(direccionDTO!=null){
			direccionView = new DireccionUnidadSupervisadaViewDTO();
			direccionView.setIdDireccion(direccionDTO.getIdDirccionUnidadSuprvisada());
			direccionView.setNumeroVia(direccionDTO.getNumeroVia());
			direccionView.setNumeroDepartamento(direccionDTO.getNumeroDepartamento());
			direccionView.setManzana(direccionDTO.getManzana());
			direccionView.setLote(direccionDTO.getLote());
			direccionView.setKilometro(direccionDTO.getKilometro());
			direccionView.setInterior(direccionDTO.getInterior());
			direccionView.setEtapa(direccionDTO.getEtapa());
			direccionView.setReferencia(direccionDTO.getReferencia());
			direccionView.setUrbanizacion(direccionDTO.getUrbanizacion());
			direccionView.setBlockChalet(direccionDTO.getBlockChallet());
			direccionView.setDireccionCompleta(direccionDTO.getDireccionCompleta());
			direccionView.setDescripcionVia(direccionDTO.getDescripcionVia());
			direccionView.setEstado(direccionDTO.getEstado());
			direccionView.setIdUnidadSupervisada(direccionDTO.getIdUnidadSupervisada());
//			direccionView.setIdEmpresaSupervisada(direccionDTO.getIdEmpresaSupervisada());
			direccionView.setTipoDireccion(MaestroColumnaWSBuilder.getMaestroColumnaBO(direccionDTO.getIdTipoDireccion()));
			direccionView.setTipoVia(MaestroColumnaWSBuilder.getMaestroColumnaBO(direccionDTO.getIdTipoVia()));
			direccionView.setDepartamento(UbigeoWSBuilder.getUbigeoBO(direccionDTO.getDepartamento()));
			direccionView.setProvincia(UbigeoWSBuilder.getUbigeoBO(direccionDTO.getProvincia()));
			direccionView.setDistrito(UbigeoWSBuilder.getUbigeoBO(direccionDTO.getDistrito()));
			direccionView.setListaCoordenadas(CoordenadaWSBuilder.getListCoordenadaBO(direccionDTO.getListaCoordenadas()));											
		}
		return direccionView;
	}
    
    /**
     * convierte lista de DireccionUnidadSupervisadaDTO a lista de DireccionUnidadSupervisadaViewDTO
     * @param listaDireccionDto lista de DireccionUnidadSupervisadaDTO a convertir
     * @return lista de DireccionUnidadSupervisadaViewDTO convertida
     */
    public static List<DireccionUnidadSupervisadaViewDTO> getListaDireccionEmpSupBO(List<DireccionUnidadSupervisadaDTO> listaDireccionDto){
    	List<DireccionUnidadSupervisadaViewDTO> listaDireccionView = null;
    	if(!CollectionUtils.isEmpty(listaDireccionDto)){
    		listaDireccionView = new ArrayList<DireccionUnidadSupervisadaViewDTO>();
    		int index = 0;
    		for(DireccionUnidadSupervisadaDTO direccionDto :  listaDireccionDto){
    			if(Constantes.CONSTANTE_BOOLEANO_TRUE.equals(direccionDto.getEstado())){
    				DireccionUnidadSupervisadaViewDTO direccionView = getDireccionEmpSupBO(direccionDto);
					direccionView.setIndex(index);
					listaDireccionView.add(direccionView);
					index++;
    			}
    		}
    	}
    	return listaDireccionView;
    }

}
