//package gob.osinergmin.siguoweb.service.impl;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Properties;
//
//import javax.inject.Inject;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//
//import com.antartec.osinergminsunatwsclient.BeanDdp;
//import com.antartec.osinergminsunatwsclient.BeanDds;
//import com.antartec.osinergminsunatwsclient.BeanRso;
//import com.antartec.osinergminsunatwsclient.BeanT1144;
//import com.antartec.osinergminsunatwsclient.DatosRucWSFacadeRemoteService_Impl;
//
//import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
//import gob.osinergmin.siguoweb.dto.EmpresaCompletaViewDTO;
//import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
//import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
//import gob.osinergmin.siguoweb.dto.MaestroColumnaViewDTO;
//import gob.osinergmin.siguoweb.service.MaestroColumnaService;
//import gob.osinergmin.siguoweb.service.SunatService;
//import gob.osinergmin.siguoweb.service.exception.EmpresaSunatException;
//import gob.osinergmin.siguoweb.util_old.Constantes;
//
//@Service
//public class SunatServiceImpl implements SunatService {
//	
//	private static final Logger LOG = LoggerFactory.getLogger(SunatServiceImpl.class);
//	@Value("${sunat.service.http.proxySet}")    
//	private String PROXYSET;
//	@Value("${sunat.service.http.proxyHost}")    
//	private String PROXYHOST;
//	@Value("${sunat.service.http.proxyPort}")    
//	private String PROXYPORT;
//	@Inject
//	private MaestroColumnaService maestroService;
//	
//	private static String KEY_PROXYSET = "http.proxySet";
//	private static String KEY_PROXYHOST = "http.proxyHost";
//	private static String KEY_PROXYPORT = "http.proxyPort";
//	
//	
//	@Override
//	public List<EmpresaSupViewDTO> buscarEmpresasSunat(String razonSocial)
//			throws EmpresaSunatException {
//		List<EmpresaSupViewDTO> listaEmpresas = null;		
//		Properties props = null;
//		Properties newprops = null;
//		String oldProxySet = null;
//		String oldProxyHost = null;
//		String oldProxyPort = null;
//		try { 
//			try{					
//	            props = new Properties(System.getProperties());
//	            props.put(KEY_PROXYSET, PROXYSET);
//	            props.put(KEY_PROXYHOST, PROXYHOST);
//	            props.put(KEY_PROXYPORT, PROXYPORT);
//	            oldProxySet = props.getProperty(KEY_PROXYSET);
//	            oldProxyHost = props.getProperty(KEY_PROXYHOST);
//	            oldProxyPort = props.getProperty(KEY_PROXYPORT);
//	            newprops = new Properties(props);
//	            System.setProperties(newprops);	                        
//	            BeanDdp[] listaSunat = new DatosRucWSFacadeRemoteService_Impl().getConsultaRuc().buscaRazonSocial(razonSocial);	            
//	            listaEmpresas = new ArrayList<EmpresaSupViewDTO>();
//	            EmpresaSupViewDTO empresaView = null;
//	            for(BeanDdp empresa : listaSunat){
//	            	empresaView = new EmpresaSupViewDTO();    
//	            	empresaView.setRazonSocial(empresa.getDdp_nombre());
//	            	empresaView.setNroIdentificacion(empresa.getDdp_numruc());
//	            	empresaView.setEstado(empresa.isEsActivo()+"");
//	            	listaEmpresas.add(empresaView);
//	            }
//			}catch (Exception ex) {
//	            LOG.error("error buscarEmpresasSunat", ex);
//	        }finally{
////	        	if(oldProxySet==null)
////	        		props.remove(KEY_PROXYSET);
////	        	else
////	        		props.setProperty(KEY_PROXYSET, oldProxySet);
////	        	if(oldProxyHost==null)
////	        		props.remove(KEY_PROXYHOST);
////	        	else
////	        		props.setProperty(KEY_PROXYHOST, oldProxyHost);
////	        	if(oldProxyPort==null)
////	        		props.remove(KEY_PROXYPORT);
////	        	else
////	        		props.setProperty(KEY_PROXYPORT, oldProxyPort);
////	        	System.setProperties(props);
//	        	props.put("http.proxySet", "true");
//	            props.put("http.proxyHost", "172.31.255.38");
//	            props.put("http.proxyPort", "7020");
//	            newprops = new Properties(props);
//	            System.setProperties(newprops);
//	        }
//		}catch (Exception ex) {
//            LOG.error("Error al consumir datos sunat", ex);
//            throw new EmpresaSunatException(ex);
//        }	
//		return listaEmpresas;
//	}
//
//	@Override
//	public EmpresaCompletaViewDTO buscarEmpresaSunat(String numeroDocumento)
//			throws EmpresaSunatException {
//		EmpresaCompletaViewDTO empresaCompletoView = null;		
//		Properties props = null;
//		Properties newprops = null;
//		String tipoViaSunat = null;
//		String oldProxySet = null;
//		String oldProxyHost = null;
//		String oldProxyPort = null;
//		try {
//			try{						
//	            props = new Properties(System.getProperties()); // new Properties(System.getProperties());
//	            oldProxySet = props.getProperty(KEY_PROXYSET);
//	            oldProxyHost = props.getProperty(KEY_PROXYHOST);
//	            oldProxyPort = props.getProperty(KEY_PROXYPORT);
//	            props.put(KEY_PROXYSET, PROXYSET);
//	            props.put(KEY_PROXYHOST, PROXYHOST);
//	            props.put(KEY_PROXYPORT, PROXYPORT);
//	            newprops = new Properties(props);
//	            System.setProperties(newprops);
//	            empresaCompletoView = new EmpresaCompletaViewDTO();
//	            BeanDdp dataEmpresa;
//	            BeanDds resultado1;
//	            BeanT1144 datosT1144;
//	            
//	            //recuperamos data de la empresa
//				dataEmpresa = new DatosRucWSFacadeRemoteService_Impl().getConsultaRuc().getDatosPrincipales(numeroDocumento);
//				resultado1 = new DatosRucWSFacadeRemoteService_Impl().getConsultaRuc().getDatosSecundarios(numeroDocumento);
//	            datosT1144 = new DatosRucWSFacadeRemoteService_Impl().getConsultaRuc().getDatosT1144(numeroDocumento);
//	            String direccionCompleta = new DatosRucWSFacadeRemoteService_Impl().getConsultaRuc().getDomicilioLegal(numeroDocumento);
//	            BeanRso[] listaRepresentantesSunat  = new DatosRucWSFacadeRemoteService_Impl().getConsultaRuc().getRepLegales(numeroDocumento);
//				
//				EmpresaSupViewDTO empresaView = new EmpresaSupViewDTO();
//				empresaView.setNaturaleza(Constantes.CODIGO_CORTO_PERSONA_JURIDICA);
//				empresaView.setDescripcionTipoEmpresa(Constantes.CODIGO_LARGO_PERSONA_JURIDICA);
////				MaestroColumnaViewDTO tipoDocumento = maestroService.buscarCodigo(Constantes.DOMINIO_TIPO_IDENTIFICACION, "RUC");
////				empresaView.setTipoDocumentoIdentidad(tipoDocumento);
//				empresaView.setNroIdentificacion(dataEmpresa.getDdp_numruc().trim());
//				empresaView.setRuc(dataEmpresa.getDdp_numruc().trim());
//				empresaView.setRazonSocial(dataEmpresa.getDdp_nombre()!=null?dataEmpresa.getDdp_nombre().trim():"");
//				empresaView.setNombreComercial(empresaView.getRazonSocial());
//				empresaView.setCodigoCiuuSunat(dataEmpresa.getDdp_ciiu());	
//				empresaView.setOrigenInformacion(Constantes.TIPO_ORIGEN_SUNAT);
//				
//				//datos sunat
//				empresaView.setTipoContribuyente(dataEmpresa.getDesc_tpoemp()!=null?dataEmpresa.getDesc_tpoemp().trim():"");
//				empresaView.setFechaInscripcion(dataEmpresa.getDdp_fecalt()!=null?dataEmpresa.getDdp_fecalt().trim():"");
//				empresaView.setFechaInicioActividades(resultado1.getDds_consti()!=null?resultado1.getDds_consti().trim():"");
//				empresaView.setCondicionContribuyente(dataEmpresa.getDesc_flag22()!=null?dataEmpresa.getDesc_flag22().trim():"");
//								
//				//recuperamos las direcciones de la empresa
//				List<DireccionEmpSupViewDTO> listaDirecciones = new ArrayList<DireccionEmpSupViewDTO>();
//				DireccionEmpSupViewDTO direccionView = new DireccionEmpSupViewDTO();
//				
////				MaestroColumnaViewDTO tipoLegal = maestroService.buscarCodigo("TIPO_DIREC_EMPRESA", "LEGAL");
////				direccionView.setTipoDireccion(tipoLegal);
//				
//				direccionView.getDepartamento().setIdDepartamento(dataEmpresa.getCod_dep());
//				direccionView.getDepartamento().setIdProvincia("00");
//				direccionView.getDepartamento().setIdDistrito("00");
//				direccionView.getDepartamento().setNombre(dataEmpresa.getDesc_dep().trim());
//				
//				direccionView.getProvincia().setIdDepartamento(dataEmpresa.getCod_dep());
//				direccionView.getProvincia().setIdProvincia(dataEmpresa.getCod_prov().trim().substring(2));
//				direccionView.getProvincia().setIdDistrito("00");				
//				direccionView.getProvincia().setNombre(dataEmpresa.getDesc_prov().trim());
//				
//				direccionView.getDistrito().setIdDepartamento(dataEmpresa.getCod_dep());
//				direccionView.getDistrito().setIdProvincia(dataEmpresa.getCod_prov().trim().substring(2));
//				direccionView.getDistrito().setIdDistrito(dataEmpresa.getCod_dist().trim().substring(4));
//				direccionView.getDistrito().setNombre(dataEmpresa.getDesc_dist().trim());
//				
////				MaestroColumnaViewDTO tipoVia = maestroService.buscarCodigo("TIPO_VIA", dataEmpresa.getDdp_tipvia());
//				tipoViaSunat = dataEmpresa.getDdp_tipvia();
////				direccionView.setTipoVia(tipoVia);
//				
//				direccionView.setDescripcionVia(dataEmpresa.getDdp_nomvia());
//				
//				direccionView.setNumeroVia(dataEmpresa.getDdp_numer1());
//				direccionView.setInterior(dataEmpresa.getDdp_inter1());			
//				//completamos datos faltantes con getDatosT1144
//				if(datosT1144.getNum_manza()!=null && !datosT1144.getNum_manza().trim().equals("-"))								
//					direccionView.setManzana(datosT1144.getNum_manza().trim());
//				if(datosT1144.getNum_lote()!=null && !datosT1144.getNum_lote().trim().equals("-"))					
//					direccionView.setLote(datosT1144.getNum_lote().trim());
//				if(datosT1144.getNum_kilom()!=null && !datosT1144.getNum_kilom().trim().equals("-"))
//					direccionView.setKilometro(datosT1144.getNum_kilom().trim());				
//
//				if(datosT1144.getNum_depar()!=null && !datosT1144.getNum_depar().trim().equals("-"))
//					direccionView.setNumeroDepartamento(datosT1144.getNum_depar());							
//				if(direccionCompleta!=null && direccionCompleta.trim().length()>0)
//					direccionView.setDireccionCompleta(direccionCompleta.trim());
//				//campos no existentes en sunat
//				//direccionView.setBlockChalet("");
//				//direccionView.setEtapa("");
//				//direccionView.setUrbanizacion("");				
//				//direccionView.setReferencia("");		
//				listaDirecciones.add(direccionView);				
//				
//				//recuperamnos la lista de representantes legales
//				List<EmpresaContactoViewDTO> listaRepresentantes = new ArrayList<EmpresaContactoViewDTO>();
//				EmpresaContactoViewDTO representanteView = null;
////				MaestroColumnaViewDTO tipoContacto = maestroService.buscarCodigo("TIPO_CONTACTO", "LEGAL");
////				MaestroColumnaViewDTO tipoDocumentoIdentidad = null;
//				String codCargo = null;
//				String descCargo = null;
//				for(BeanRso representanteSunat : listaRepresentantesSunat){
//					
//					if(representanteSunat==null)
//						break;
//					representanteView = new EmpresaContactoViewDTO();
////					representanteView.setTipoContacto(tipoContacto);
//					representanteView.setDocIdeSunat(representanteSunat.getRso_docide());
////					tipoDocumentoIdentidad = maestroService.buscarCodigo("TIPO_DOCUMENTO", representanteSunat.getRso_docide());
////					representanteView.setTipoDocumentoIdentidad(tipoDocumentoIdentidad);
//					representanteView.setNumeroDocIdentidad(representanteSunat.getRso_nrodoc().trim());
//					representanteView.setPrincipal(Constantes.CONSTANTE_NEGACION);
//					codCargo = representanteSunat.getCod_cargo();
//					descCargo = representanteSunat.getRso_cargoo();
//					if(descCargo.indexOf(codCargo)>=0){
//						descCargo = descCargo.substring(0+codCargo.length()+3); //+ " - ";						
//					}	
//					representanteView.setNombreCompleto(representanteSunat.getRso_nombre()!=null?representanteSunat.getRso_nombre().trim():"");
//					representanteView.setCargo(descCargo!=null?descCargo.trim():"");
//					listaRepresentantes.add(representanteView);					
//				}														
//	            //getDomicilioLegal
//	            empresaCompletoView.setEmpresa(empresaView);
//	            empresaCompletoView.setListaRepresentantes(listaRepresentantes);
//	            empresaCompletoView.setListaDirecciones(listaDirecciones);
//			}catch (Exception ex) {
//	            LOG.error("error buscarEmpresasSunat", ex);
//	            throw ex;
//	        }finally{
////	        	if(oldProxySet==null)
////	        		props.remove(KEY_PROXYSET);
////	        	else
////	        		props.setProperty(KEY_PROXYSET, oldProxySet);
////	        	if(oldProxyHost==null)
////	        		props.remove(KEY_PROXYHOST);
////	        	else
////	        		props.setProperty(KEY_PROXYHOST, oldProxyHost);
////	        	if(oldProxyPort==null)
////	        		props.remove(KEY_PROXYPORT);
////	        	else
////	        		props.setProperty(KEY_PROXYPORT, oldProxyPort);
////	        	System.setProperties(props);
//	        	
//	        	props.put("http.proxySet", "true");
//	            props.put("http.proxyHost", "172.31.255.38");
//	            props.put("http.proxyPort", "7020");
//	            newprops = new Properties(props);
//	            System.setProperties(newprops);
//	        }
//		}catch (Exception ex) {
//            LOG.error("Error al consumir datos sunat", ex);
//            throw new EmpresaSunatException(ex);
//        }
//		if(empresaCompletoView!=null){
//			try{
//				MaestroColumnaViewDTO tipoDocumento = maestroService.buscarCodigo(Constantes.DOMINIO_TIPO_IDENTIFICACION, "RUC");
//				if(tipoDocumento!=null && tipoDocumento.getIdMaestroColumna()==null)
//					tipoDocumento = null;
//				empresaCompletoView.getEmpresa().setTipoDocumentoIdentidad(tipoDocumento);
//				MaestroColumnaViewDTO ciuu =  maestroService.buscarCodigo("CIIU", empresaCompletoView.getEmpresa().getCodigoCiuuSunat());
//				if(ciuu!=null && ciuu.getIdMaestroColumna()==null)
//					ciuu = null;
//				empresaCompletoView.getEmpresa().setCiiuPrincipal(ciuu);
//				DireccionEmpSupViewDTO direccionView = empresaCompletoView.getListaDirecciones().get(0);
//				MaestroColumnaViewDTO tipoLegal = maestroService.buscarCodigo("TIPODIREMP", "LEGAL");
//				if(tipoLegal!=null && tipoLegal.getIdMaestroColumna()==null)
//					tipoLegal = null;
//				direccionView.setTipoDireccion(tipoLegal);
//				MaestroColumnaViewDTO tipoVia = maestroService.buscarCodigo("TIPO_VIA", tipoViaSunat);
//				if(tipoVia!=null && tipoVia.getIdMaestroColumna()==null)
//					tipoVia = null;
//				direccionView.setTipoVia(tipoVia);
//				MaestroColumnaViewDTO tipoContacto = maestroService.buscarCodigo("TIPO_CONTACTO", "LEGAL");
//				if(tipoContacto!=null && tipoContacto.getIdMaestroColumna()==null)
//					tipoContacto = null;
//				MaestroColumnaViewDTO tipoDocumentoIdentidad = null;
//				for(EmpresaContactoViewDTO repreView : empresaCompletoView.getListaRepresentantes()){
//					repreView.setTipoContacto(tipoContacto);
//					tipoDocumentoIdentidad = maestroService.buscarCodigo("TIPO_DOCUMENTO", repreView.getDocIdeSunat());
//					if(tipoDocumentoIdentidad!=null && tipoDocumentoIdentidad.getIdMaestroColumna()==null)
//						tipoDocumentoIdentidad = null;
//					repreView.setTipoDocumentoIdentidad(tipoDocumentoIdentidad);
//				}
//				
//			}catch (Exception ex) {
//	            LOG.error("Error al consumir datos mdi", ex);
//	            throw new EmpresaSunatException(ex);
//	        }
//		}
//		return empresaCompletoView;
//	}
//
//}
