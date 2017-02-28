/**
* Resumen
* Objeto			: CertificadTanqueBuilder.java
* Descripción		: Objeto que transmite datos del domain al DTO.
* PR de Creación	: OSINE_SFS-598-RSIS18.
* Autor				: Hernan Torres Saenz.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/

package gob.osinergmin.siguoweb.domain.builder;

import java.util.ArrayList;
import java.util.List;

import gob.osinergmin.siguoweb.domain.MdiDocumentoAdjunto;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.PghCertificadoTanque;
import gob.osinergmin.mdicommon.domain.dto.CertificadoTanqueDTO;
import gob.osinergmin.mdicommon.domain.dto.DocumentoAdjuntoDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;

public class CertificadoTanqueBuilder {
    
	public static List<CertificadoTanqueDTO> toListCertificadoTanqueDto(List<PghCertificadoTanque> listaCertificadoTanque){
		CertificadoTanqueDTO certificadoTanqueDTO;
		List<CertificadoTanqueDTO> retorno = new ArrayList<CertificadoTanqueDTO>();
	    if(listaCertificadoTanque != null){
	    	for (PghCertificadoTanque maestro : listaCertificadoTanque) {
	    		certificadoTanqueDTO = toCertificadoTanqueDto(maestro);
                retorno.add(certificadoTanqueDTO);
            }
	    }
	    return retorno;
	}
	
	public static CertificadoTanqueDTO toCertificadoTanqueDto(PghCertificadoTanque certificado) {
		CertificadoTanqueDTO registro = new CertificadoTanqueDTO();
        
		registro.setIdCertificadoTanque(certificado.getIdCertificadoTanque());
		registro.setNumeroCertificado(certificado.getNumeroCertificado());
		
		if(certificado.getIdEntidadCertificadora()!=null){
            MaestroColumnaDTO maestroEntidad=new MaestroColumnaDTO();
            maestroEntidad.setIdMaestroColumna(certificado.getIdEntidadCertificadora().getIdMaestroColumna());
            maestroEntidad.setCodigo(certificado.getIdEntidadCertificadora().getCodigo());
            maestroEntidad.setDescripcion(certificado.getIdEntidadCertificadora().getDescripcion());
            maestroEntidad.setDominio(certificado.getIdEntidadCertificadora().getDominio());
            maestroEntidad.setAplicacion(certificado.getIdEntidadCertificadora().getAplicacion());
            
            registro.setIdEntidadCertificadora(maestroEntidad);
        }
		
		registro.setFechaEmision(certificado.getFechaEmision());
		registro.setFechaUltimaInspeccion(certificado.getFechaUltimaInspeccion());
		registro.setFechaProximaInspeccion(certificado.getFechaProximaInspeccion());
		registro.setVidaUtil(certificado.getVidaUtil());
		registro.setIdUnidadMedidaVidaUtil(certificado.getIdUnidadMedidaVidaUtil());
		registro.setEstado(certificado.getEstado());
		registro.setIdTipoCertificadoTanque(certificado.getIdTipoCertificadoTanque());
		registro.setIdTanque(certificado.getIdTanque());
		registro.setEspesorTapaActual(certificado.getEspesorTapaActual());
		registro.setEspesorCuerpoActual(certificado.getEspesorCuerpActual());

		if(certificado.getMdiDocumentoAdjuntoList()!=null){
			for (MdiDocumentoAdjunto documento : certificado.getMdiDocumentoAdjuntoList()){
				DocumentoAdjuntoDTO documentoAdjunto=new DocumentoAdjuntoDTO();
				documentoAdjunto.setIdDocumentoAdjunto(documento.getIdDocumentoAdjunto());
				documentoAdjunto.setNombreArchivo(documento.getNombreArchivo());
				documentoAdjunto.setRutaAlfresco(documento.getRutaAlfresco());
				
	            registro.setIdDocumentoAdjunto(documentoAdjunto);
			}
			
        }
		
        return registro;
    }
	
	public static PghCertificadoTanque getPghCertificadoTanque(CertificadoTanqueDTO registroDTO) {
		PghCertificadoTanque registroCertificado = new PghCertificadoTanque();
        
		registroCertificado.setIdCertificadoTanque(registroDTO.getIdCertificadoTanque());
		registroCertificado.setNumeroCertificado(registroDTO.getNumeroCertificado());
		
		if(registroDTO.getIdEntidadCertificadora()!=null && registroDTO.getIdEntidadCertificadora().getIdMaestroColumna()!=null){
            MdiMaestroColumna maestroEntidad=new MdiMaestroColumna();
            maestroEntidad.setIdMaestroColumna(registroDTO.getIdEntidadCertificadora().getIdMaestroColumna());
            
            registroCertificado.setIdEntidadCertificadora(maestroEntidad);
        }
		
		registroCertificado.setFechaEmision(registroDTO.getFechaEmision());
		registroCertificado.setFechaUltimaInspeccion(registroDTO.getFechaUltimaInspeccion());
		registroCertificado.setFechaProximaInspeccion(registroDTO.getFechaProximaInspeccion());
		registroCertificado.setVidaUtil(registroDTO.getVidaUtil());
		registroCertificado.setIdUnidadMedidaVidaUtil(registroDTO.getIdUnidadMedidaVidaUtil());
		registroCertificado.setEstado(registroDTO.getEstado());
		registroCertificado.setIdTipoCertificadoTanque(registroDTO.getIdTipoCertificadoTanque());
		registroCertificado.setIdTanque(registroDTO.getIdTanque());
		registroCertificado.setEspesorTapaActual(registroDTO.getEspesorTapaActual());
		registroCertificado.setEspesorCuerpActual(registroDTO.getEspesorCuerpoActual());
		
		
        return registroCertificado;
    }
	
}
