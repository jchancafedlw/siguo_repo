package gob.osinergmin.siguoweb.service.builderWS;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.CollectionUtils;

import gob.osinergmin.siguoweb.domain.PghDocuUnidadSupervisada;
import gob.osinergmin.siguoweb.dto.DocuUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;

/**
 * Convierte de PghDocuUnidadSupervisada a DocuUnidadSupervisadaViewDTO y viceversa 
 * @author eortiz
 *
 */
public class DocuUnidadSupervisadaWSBuilder {
	
	/**
	 * Convierte de DocuUnidadSupervisadaViewDTO a PghDocuUnidadSupervisada
	 * @param documentoView
	 * @return
	 */
	public static PghDocuUnidadSupervisada getPghDocuUnidadSupervisada(DocuUnidadSupervisadaViewDTO documentoView){
		PghDocuUnidadSupervisada pghDocumento = null;
		if(documentoView!=null){
			pghDocumento = new PghDocuUnidadSupervisada();
			pghDocumento.setIdDocuUnidadSup(documentoView.getIdDocuUnidadSup());			
			pghDocumento.setNumero(documentoView.getNumero());
			pghDocumento.setIdUnidadSupervisada(documentoView.getIdUnidadSupervisada());
			pghDocumento.setFechaIngreso(documentoView.getFechaIngreso());
			pghDocumento.setEstado(documentoView.getEstado());
			if(documentoView.getProceso()!=null)
				pghDocumento.setProceso(documentoView.getProceso().getIdMaestroColumna());
		}
		return pghDocumento;
	}
	
	/**
	 * Convierte de PghDocuUnidadSupervisada a DocuUnidadSupervisadaViewDTO
	 * @param docuUnidad PghDocuUnidadSupervisada convertido
	 * @return DocuUnidadSupervisadaViewDTO a convertir
	 */
	public static DocuUnidadSupervisadaViewDTO getDocuUnidadSupervisadaViewDTO(PghDocuUnidadSupervisada docuUnidad){
		DocuUnidadSupervisadaViewDTO docuUnidadView = null;
		if(docuUnidad!=null){
			docuUnidadView = new DocuUnidadSupervisadaViewDTO();
			docuUnidadView.setIdDocuUnidadSup(docuUnidad.getIdDocuUnidadSup());
			docuUnidadView.setNumero(docuUnidad.getNumero());
			docuUnidadView.setIdUnidadSupervisada(docuUnidad.getIdUnidadSupervisada());
			docuUnidadView.setFechaIngreso(docuUnidad.getFechaIngreso());
			docuUnidadView.setEstado(docuUnidad.getEstado());
			if(docuUnidad.getProceso()!=null){
				MaestroColumnaViewDTO procesoView = new MaestroColumnaViewDTO();
				procesoView.setIdMaestroColumna(docuUnidad.getProceso());
				docuUnidadView.setProceso(procesoView);
			}
		}
		return docuUnidadView;
	}
	
	/**
	 * Convierte lista de PghDocuUnidadSupervisada a lista de DocuUnidadSupervisadaViewDTO
	 * @param listaDocuUnidad lista de PghDocuUnidadSupervisada a convertir 
	 * @return lista de DocuUnidadSupervisadaViewDTO convertida
	 */
	public static List<DocuUnidadSupervisadaViewDTO> getListaDocuUnidadSupervisadaViewDTO(List<PghDocuUnidadSupervisada> listaDocuUnidad){
		List<DocuUnidadSupervisadaViewDTO> listaDocuView = null;
		if(!CollectionUtils.isEmpty(listaDocuUnidad)){
			listaDocuView = new ArrayList<DocuUnidadSupervisadaViewDTO>();
			int index = 0;
			DocuUnidadSupervisadaViewDTO docuView = null;
			for(PghDocuUnidadSupervisada pghDocu : listaDocuUnidad){
				docuView = getDocuUnidadSupervisadaViewDTO(pghDocu);
				docuView.setIndex(index);
				listaDocuView.add(docuView);
				index++;
			}
		}
		return listaDocuView;
	}
}
