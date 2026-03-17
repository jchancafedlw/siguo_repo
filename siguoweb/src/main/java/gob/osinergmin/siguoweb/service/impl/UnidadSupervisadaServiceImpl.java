package gob.osinergmin.siguoweb.service.impl;

import gob.osinergmin.common.util.ExportarExcel;
import gob.osinergmin.common.util.StringUtil;
import gob.osinergmin.mdicommon.domain.base.BaseConstantesOutBean;
import gob.osinergmin.mdicommon.domain.dto.ActividadDTO;
import gob.osinergmin.mdicommon.domain.dto.CoordenadaDTO;
import gob.osinergmin.mdicommon.domain.dto.DireccionUnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.ExportarExcelDTO;
import gob.osinergmin.mdicommon.domain.dto.UbigeoDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.dto.UsuarioDTO;
import gob.osinergmin.mdicommon.domain.dto.busqueda.BusquedaUnidadSupervisadaDTO;
import gob.osinergmin.mdicommon.domain.in.BuscarDatosUnidadInRO;
import gob.osinergmin.mdicommon.domain.in.GuardarCoordenadaInRO;
import gob.osinergmin.mdicommon.domain.in.GuardarDireccionUnidadSupervisadaInRO;
import gob.osinergmin.mdicommon.domain.in.GuardarUnidadSupervisadaInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerDireccionesUnidadSupervisadaInRO;
import gob.osinergmin.mdicommon.domain.in.ObtenerUnidadSupervisadaInRO;
import gob.osinergmin.mdicommon.domain.out.BuscarDatosUnidadOutRO;
import gob.osinergmin.mdicommon.domain.out.GuardarCoordenadaOutRO;
import gob.osinergmin.mdicommon.domain.out.GuardarDireccionUnidadSupervisadaOutRO;
import gob.osinergmin.mdicommon.domain.out.GuardarUnidadSupervisadaOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerDireccionesUnidadSupervisadaOutRO;
import gob.osinergmin.mdicommon.domain.out.ObtenerUnidadSupervisadaOutRO;
import gob.osinergmin.mdicommon.domain.ui.UbigeoFilter;
import gob.osinergmin.mdicommon.domain.ui.UnidadSupervisadaFilter;
import gob.osinergmin.mdicommon.remote.UnidadSupervisadaEndpoint;
import gob.osinergmin.siguoweb.dao.UnidadSupervisadaDAO;
import gob.osinergmin.siguoweb.domain.MdiActividad;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;
import gob.osinergmin.siguoweb.domain.MdiRegistroHidrocarburo;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisadaDireccion;
import gob.osinergmin.siguoweb.domain.Mdi_Unidad_Supervisada;
import gob.osinergmin.siguoweb.domain.PghActividadConfiguracion;
import gob.osinergmin.siguoweb.domain.PghDetalleUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghDocuUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghPlaca;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpPlantaEnvasadora;
import gob.osinergmin.siguoweb.domain.PghTanqueGlpUnidadTransporte;
import gob.osinergmin.siguoweb.domain.PghUnidadActividadV;
import gob.osinergmin.siguoweb.domain.builder.ActividadConfiguracionBuilder;
import gob.osinergmin.siguoweb.domain.builder.DetalleUnidadSupervisadaBuilder;
import gob.osinergmin.siguoweb.domain.builder.DocuUnidadSupervisadaBuilder;
import gob.osinergmin.siguoweb.domain.builder.PlacaBuilder;
import gob.osinergmin.siguoweb.domain.builder.TanqueGlpPlantaEnvasadoraBuilder;
import gob.osinergmin.siguoweb.domain.builder.TanqueGlpUnidadTransporteBuilder;
import gob.osinergmin.siguoweb.domain.builder.UnidadSupervisadaBuilder;
import gob.osinergmin.siguoweb.dto.ActividadConfiguracionDTO;
import gob.osinergmin.siguoweb.dto.ActividadViewDTO;
import gob.osinergmin.siguoweb.dto.BusquedaUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.CoordenadaViewDTO;
import gob.osinergmin.siguoweb.dto.DetalleUnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.dto.DireccionEmpSupViewDTO;
import gob.osinergmin.siguoweb.dto.DireccionUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.DocuUnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaContactoViewDTO;
import gob.osinergmin.siguoweb.dto.EmpresaSupViewDTO;
import gob.osinergmin.siguoweb.dto.ExportarExcelTanquesClDTO;
import gob.osinergmin.siguoweb.dto.ExportarFichaTecnicaAccesorioTanqueGlpDTO;
import gob.osinergmin.siguoweb.dto.ExportarFichaTecnicaTanqueGlpDTO;
import gob.osinergmin.siguoweb.dto.ExportarIMLInspectoresDTO;
import gob.osinergmin.siguoweb.dto.ExportarInspeccionTanqueGnlDTO;
import gob.osinergmin.siguoweb.dto.ExportarPHEquiposDTO;
import gob.osinergmin.siguoweb.dto.ExportarPHInspectoresDTO;
import gob.osinergmin.siguoweb.dto.ExportarProgramaIMLDTO;
import gob.osinergmin.siguoweb.dto.ExportarPruebaGlpDTO;
import gob.osinergmin.siguoweb.dto.ExportarPruebaHermeticidadDTO;
import gob.osinergmin.siguoweb.dto.ExportarRepruebaGncDTO;
import gob.osinergmin.siguoweb.dto.ExportarRepruebaGnvDTO;
import gob.osinergmin.siguoweb.dto.FiltroUnidadSupervisada;
import gob.osinergmin.siguoweb.dto.OrgaActiModuSeccDTO;
import gob.osinergmin.siguoweb.dto.PlacaViewDTO;
import gob.osinergmin.siguoweb.dto.PolizaViewDTO;
import gob.osinergmin.siguoweb.dto.RegistroHidrocarburoViewDTO;
import gob.osinergmin.siguoweb.dto.SeccionDTO;
import gob.osinergmin.siguoweb.dto.TanqueGlpUnidadTransporteDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaActividadViewDTO;
import gob.osinergmin.siguoweb.dto.UnidadSupervisadaViewDTO;
import gob.osinergmin.siguoweb.dto.UsuarioViewDTO;
import gob.osinergmin.siguoweb.service.ActividadService;
import gob.osinergmin.siguoweb.service.CrudService;
import gob.osinergmin.siguoweb.service.ExportarIMLInspectoresService;
import gob.osinergmin.siguoweb.service.ExportarInspeccionTanqueGnlService;
import gob.osinergmin.siguoweb.service.ExportarPHEquiposService;
import gob.osinergmin.siguoweb.service.ExportarPHInspectoresService;
import gob.osinergmin.siguoweb.service.ExportarProgramaIMLService;
import gob.osinergmin.siguoweb.service.ExportarPruebaGlpService;
import gob.osinergmin.siguoweb.service.ExportarPruebaHermeticidadService;
import gob.osinergmin.siguoweb.service.ExportarRepruebaGncService;
import gob.osinergmin.siguoweb.service.ExportarRepruebaGnvService;
import gob.osinergmin.siguoweb.service.ExportarTanqueClService;
import gob.osinergmin.siguoweb.service.FichaTecnicaTanqueGlpService;
import gob.osinergmin.siguoweb.service.OrgaActiModuSeccService;
import gob.osinergmin.siguoweb.service.UbigeoService;
import gob.osinergmin.siguoweb.service.UnidadSupervisadaService;
import gob.osinergmin.siguoweb.service.builderWS.ActividadWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.BusquedaUnidadSupervisadaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.CoordenadaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.DireccionEmpSupWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.DireccionUnidadSupervisadaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.EmpresaContactoWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.EmpresaSupervisadaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.PolizaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.RegistroHidrocarburoBuilderWS;
import gob.osinergmin.siguoweb.service.builderWS.UnidadSupervisadaWSBuilder;
import gob.osinergmin.siguoweb.service.builderWS.UsuarioWSBuilder;
import gob.osinergmin.siguoweb.service.exception.UnidadSupervisadaException;
import gob.osinergmin.siguoweb.util.Constantes;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.servlet.http.HttpServletRequest;

import org.apache.cxf.endpoint.Client;
import org.apache.cxf.frontend.ClientProxy;
import org.apache.cxf.transport.http.HTTPConduit;
import org.apache.cxf.transports.http.configuration.HTTPClientPolicy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UnidadSupervisadaServiceImpl implements UnidadSupervisadaService {

    private static final Logger LOG = LoggerFactory.getLogger(UnidadSupervisadaServiceImpl.class);

    @Inject
    private CrudService crud;

    @Inject
    private UnidadSupervisadaEndpoint unidadSupervisadaEndpoint;

    
    /* OSINE_SFS-598 - RSIS 06 - Inicio */
    @Inject
    private UbigeoService ubigeoService;
    /* OSINE_SFS-598 - RSIS 06 - Fin */

    // REQF-007 - BITMINDS - Inicio
	@Inject
	private ActividadService actividadService;
	@Inject
    private OrgaActiModuSeccService orgaActiModuSeccService;
	// REQF-007 - BITMINDS - Fin

	@Inject
    private ExportarPruebaHermeticidadService pruebaHermeticidadService;
	
	@Inject
    private ExportarRepruebaGnvService repruebaGnvService;
	
	@Inject
    private ExportarRepruebaGncService repruebaGncService;
	
	@Inject
    private ExportarInspeccionTanqueGnlService inspeccionTanqueGnlService;
	
	@Inject
    private ExportarPHEquiposService pruebaHermeticidadEquiposService;
		
	@Inject
    private ExportarPHInspectoresService pruebaHermeticidadInsptsService;
	
	@Inject
    private ExportarIMLInspectoresService imlInspectoresService;
	
	@Inject
    private ExportarProgramaIMLService programaImlService;
	
	@Inject
    private ExportarPruebaGlpService pruebaGlpService;
	
	@Inject
	private UnidadSupervisadaDAO unidadSupervisadaDAO;
	
	@Inject
	private ExportarTanqueClService exportarTanqueClService;
	
	@Inject
	private FichaTecnicaTanqueGlpService fichaTecnicaTanqueGlpService;
	
    @Override
    public List<BusquedaUnidadSupervisadaViewDTO> buscarUnidadSupervisada(FiltroUnidadSupervisada filtroUnidad, int[] cuenta, HttpServletRequest request) {

		ObtenerUnidadSupervisadaInRO peticion = new ObtenerUnidadSupervisadaInRO();
		List<BusquedaUnidadSupervisadaViewDTO> listaBusquedaUnidadSupervisadaViewDTO = new ArrayList<BusquedaUnidadSupervisadaViewDTO>();
	    List<BusquedaUnidadSupervisadaViewDTO> listaFiltrada = new ArrayList<BusquedaUnidadSupervisadaViewDTO>();

		UnidadSupervisadaFilter filtroWS = new UnidadSupervisadaFilter();
		filtroWS.setCodigoOsinerg(filtroUnidad.getCodigoOsinerg());
		filtroWS.setCadIdUnidadSupervisada(filtroUnidad.getCadIdUnidadSupervisada());
		filtroWS.setDireccionOperativa(filtroUnidad.getDireccionOperativa());
		filtroWS.setIdDepartamento(filtroUnidad.getIdDepartamento());
		filtroWS.setNroPlaca(filtroUnidad.getNroPlaca());
		filtroWS.setRazonSocial(filtroUnidad.getRazonSocial());
		filtroWS.setRegistroHidrocarburos(filtroUnidad.getRegistroHidrocarburos());
		filtroWS.setIdDistrito(filtroUnidad.getIdDistrito());
		filtroWS.setIdProvincia(filtroUnidad.getIdProvincia());
		filtroWS.setExpediente(filtroUnidad.getExpediente());
		filtroWS.setEstadoHidrocarburo(filtroUnidad.getEstadoHidrocarburo());
		filtroWS.setActividad(filtroUnidad.getActividad());
		filtroWS.setNombreUnidad(filtroUnidad.getNombreUnidad());
		filtroWS.setNroDoc(filtroUnidad.getNroDoc());
		filtroWS.setTipoDoc(filtroUnidad.getTipoDoc());
		/* OSINE_SFS-598 - RSIS 04 - Inicio */
		filtroWS.setRuc(filtroUnidad.getRuc());
		filtroWS.setStartIndex(filtroUnidad.getStartIndex());
		filtroWS.setResultsNumber(filtroUnidad.getResultsNumber());
		filtroWS.setCodigosActividad(filtroUnidad.getCodigosActividad());
		/* OSINE_SFS-598 - RSIS 04 - Fin */

		// REQF-007 - BITMINDS - Inicio
		if (filtroUnidad.getIdSector() != null) {
			filtroWS.setIdSector(filtroUnidad.getIdSector());
		}
		if (filtroUnidad.getIdSubSector() != null) {
			filtroWS.setIdSubSector(filtroUnidad.getIdSubSector());
			ActividadDTO actividadDTO = new ActividadDTO();
			actividadDTO.setIdActividadPadre(filtroUnidad.getIdSubSector());
			List<ActividadDTO> subSectorLst = actividadService.getAllById(actividadDTO);
            String idsSubSector = "";
			if (subSectorLst.size() > 0) {
                for(ActividadDTO subSector : subSectorLst){
                    String codigo="";
                    if (subSector.getIdActividad() != null) {
                        codigo = "'" + subSector.getIdActividad();
                    }
                    if(idsSubSector.indexOf(codigo)==-1){
                        idsSubSector += codigo + "',";
                    }
                }
                idsSubSector = idsSubSector.substring(0, idsSubSector.length() - 1);
            } else {
                idsSubSector = "'0'";
            }
            filtroWS.setIdsSubSector(idsSubSector);
		}
		filtroWS.setIdActividad(filtroUnidad.getIdActividad());
		filtroWS.setIdAgenteInstalacion(filtroUnidad.getIdAgenteInstalacion());
		filtroWS.setIdComponenteAlmacenamiento(filtroUnidad.getIdComponenteAlmacenamiento());
		if(filtroUnidad.getIdComponenteAlmacenamiento() != null) {
            SeccionDTO seccionDto = new SeccionDTO();
            seccionDto.setIdSeccion(filtroUnidad.getIdComponenteAlmacenamiento());
            List<OrgaActiModuSeccDTO> orgaActiModuSeccDtoLst = orgaActiModuSeccService.getByIdSeccion(seccionDto);
            String codigosActividad = "";
            for (OrgaActiModuSeccDTO orgaActiModuSeccDto : orgaActiModuSeccDtoLst) {
                String codigo="";
                if (orgaActiModuSeccDto.getIdActividad().getCodigo() != null) {
                    codigo = "'" + orgaActiModuSeccDto.getIdActividad().getCodigo();
                }
                if(codigosActividad.indexOf(codigo)==-1){
					codigosActividad+=codigo+"',";
                }
            }
			codigosActividad = codigosActividad.substring(0, codigosActividad.length() - 1);
            filtroWS.setCodigosComponenteAlmacenamiento(codigosActividad);
		}
		filtroWS.setNumeroSerie(filtroUnidad.getNumeroSerie());
		filtroWS.setIdProducto(filtroUnidad.getIdProducto());
		// REQF-007 - BITMINDS - Fin
		
		peticion.setFiltroUnidad(filtroWS);
		ObtenerUnidadSupervisadaOutRO response = null;
		/* OSINE_SFS-598 - RSIS 04 - Inicio */
		//response = unidadSupervisadaEndpoint.buscarUnidadSupervisada(peticion);
		response = unidadSupervisadaEndpoint.buscarUnidadOperativa(peticion, cuenta);
		/* OSINE_SFS-598 - RSIS 04 - Fin */
		if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
		    List<BusquedaUnidadSupervisadaDTO> listaBusquedaUnidadSupervisadaDTO = response.getListUnidadSupervisadabusqueda();
		    /* OSINE_SFS-598 - RSIS 06 - Inicio */
		    request.getSession().setAttribute("cuenta", response.getNroRegistro());
		    //Obtener Departamento, Distrito, Provincia		    
		    List<BusquedaUnidadSupervisadaDTO> retorno=new ArrayList<BusquedaUnidadSupervisadaDTO>();
		    for(BusquedaUnidadSupervisadaDTO registro:listaBusquedaUnidadSupervisadaDTO){
		    	DireccionUnidadSupervisadaDTO direccion=registro.getDireccionUnidadsupervisada();
		    	if(direccion!=null && direccion.getDepartamento()!=null && direccion.getDepartamento().getIdDepartamento()!=null &&
		    		direccion.getProvincia()!=null && direccion.getProvincia().getIdProvincia()!=null &&
		    		direccion.getDistrito()!=null && direccion.getDistrito().getIdDistrito()!=null){
		    		UbigeoFilter filtroDep=new UbigeoFilter(direccion.getDepartamento().getIdDepartamento(), "00", "00");
					UbigeoFilter filtroProv=new UbigeoFilter(direccion.getDepartamento().getIdDepartamento(), direccion.getProvincia().getIdProvincia(), "00");
					UbigeoFilter filtroDist=new UbigeoFilter(direccion.getDepartamento().getIdDepartamento(), direccion.getProvincia().getIdProvincia(), direccion.getDistrito().getIdDistrito());
					List<UbigeoDTO>ubigeoDepList=ubigeoService.findByIdUbigeoPK(filtroDep);
					List<UbigeoDTO>ubigeoProvList=ubigeoService.findByIdUbigeoPK(filtroProv);
					List<UbigeoDTO>ubigeoDistList=ubigeoService.findByIdUbigeoPK(filtroDist);
					if(ubigeoDepList!=null && ubigeoDepList.size()!=0){
						UbigeoDTO depDTO=ubigeoDepList.get(0);
						direccion.setDepartamento(depDTO);
					}
					if(ubigeoProvList!=null && ubigeoProvList.size()!=0){
						UbigeoDTO provDTO=ubigeoProvList.get(0);
						direccion.setProvincia(provDTO);
					}
					if(ubigeoDistList!=null && ubigeoDistList.size()!=0){
						UbigeoDTO distDTO=ubigeoDistList.get(0);
						direccion.setDistrito(distDTO);
					}
					registro.setDireccionUnidadsupervisada(direccion);
		    	}
		    	retorno.add(registro);
		    }
		    //listaBusquedaUnidadSupervisadaViewDTO = BusquedaUnidadSupervisadaWSBuilder.listaUnidadSupervisadaViewDTO(listaBusquedaUnidadSupervisadaDTO);
		    listaBusquedaUnidadSupervisadaViewDTO = BusquedaUnidadSupervisadaWSBuilder.listaUnidadSupervisadaViewDTO(retorno);
		    if(filtroUnidad.getIdComponenteAlmacenamiento() != null && (filtroUnidad.getIdComponenteAlmacenamiento() ==53
		    		|| filtroUnidad.getIdComponenteAlmacenamiento() == 52
		    		||filtroUnidad.getIdComponenteAlmacenamiento()== 37 || filtroUnidad.getIdComponenteAlmacenamiento()== 17 )) {
			    for(BusquedaUnidadSupervisadaViewDTO lista : listaBusquedaUnidadSupervisadaViewDTO) {
			    	
			    	List<BusquedaUnidadSupervisadaViewDTO> e = orgaActiModuSeccService.getByIdCodigoOsi(lista.getIdUnidadSupervisada(),filtroUnidad.getIdComponenteAlmacenamiento());
			    	if (e != null && !e.isEmpty()) {
			    	    listaFiltrada.add(lista);
			    	}
			    }
			    return listaFiltrada;
			}
		}
		return listaBusquedaUnidadSupervisadaViewDTO;
    }

	// REQF-007 - BITMINDS - Inicio
	@Override
	public ExportarExcelDTO busquedaExportarExcel(FiltroUnidadSupervisada filtroUnidad, int[] cuenta, int exportarExcel) {
		ExportarExcelDTO exportarExcelDto = null;
		try {
			
		    // Configurar timeouts para evitar el "Could not send Message"
		    Client client = ClientProxy.getClient(unidadSupervisadaEndpoint);
		    HTTPConduit conduit = (HTTPConduit) client.getConduit();
		    HTTPClientPolicy policy = new HTTPClientPolicy();
		    policy.setConnectionTimeout(10000); 
		    policy.setReceiveTimeout(60000);    
		    conduit.setClient(policy);

		    
		 // Configurar timeouts para evitar el "Could not send Message"
		    Client client2 = ClientProxy.getClient(orgaActiModuSeccService);
		    HTTPConduit conduit2 = (HTTPConduit) client2.getConduit();
		    HTTPClientPolicy policy2 = new HTTPClientPolicy();
		    policy2.setConnectionTimeout(10000); 
		    policy2.setReceiveTimeout(60000);    
		    conduit2.setClient(policy2);
		    
		    
		    
			ObtenerUnidadSupervisadaInRO peticion = new ObtenerUnidadSupervisadaInRO();
			UnidadSupervisadaFilter filtroWS = new UnidadSupervisadaFilter();

			filtroWS.setCodigoOsinerg(filtroUnidad.getCodigoOsinerg());
			//filtroWS.setRazonSocial(filtroUnidad.getRazonSocial());
			filtroWS.setCadIdUnidadSupervisada(filtroUnidad.getCadIdUnidadSupervisada());
			filtroWS.setDireccionOperativa(filtroUnidad.getDireccionOperativa());
			filtroWS.setIdDepartamento(filtroUnidad.getIdDepartamento());
			filtroWS.setNroPlaca(filtroUnidad.getNroPlaca());
			filtroWS.setRazonSocial(filtroUnidad.getRazonSocial());
			filtroWS.setRegistroHidrocarburos(filtroUnidad.getRegistroHidrocarburos());
			filtroWS.setIdDistrito(filtroUnidad.getIdDistrito());
			filtroWS.setIdProvincia(filtroUnidad.getIdProvincia());
			filtroWS.setExpediente(filtroUnidad.getExpediente());
			filtroWS.setEstadoHidrocarburo(filtroUnidad.getEstadoHidrocarburo());
			filtroWS.setActividad(filtroUnidad.getActividad());
			filtroWS.setNombreUnidad(filtroUnidad.getNombreUnidad());
			filtroWS.setNroDoc(filtroUnidad.getNroDoc());
			filtroWS.setTipoDoc(filtroUnidad.getTipoDoc());
			filtroWS.setRuc(filtroUnidad.getRuc());
			filtroWS.setStartIndex(filtroUnidad.getStartIndex());
			filtroWS.setResultsNumber(filtroUnidad.getResultsNumber());
			filtroWS.setCodigosActividad(filtroUnidad.getCodigosActividad());

			if (filtroUnidad.getIdSector() != null) {
				filtroWS.setIdSector(filtroUnidad.getIdSector());
			}
			if (filtroUnidad.getIdSubSector() != null) {
				filtroWS.setIdSubSector(filtroUnidad.getIdSubSector());
				ActividadDTO actividadDTO = new ActividadDTO();
				actividadDTO.setIdActividadPadre(filtroUnidad.getIdSubSector());
				List<ActividadDTO> subSectorLst = actividadService.getAllById(actividadDTO);
				String idsSubSector = "";
				if (subSectorLst.size() > 0) {
					for(ActividadDTO subSector : subSectorLst){
						String codigo="";
						if (subSector.getIdActividad() != null) {
							codigo = "'" + subSector.getIdActividad();
						}
						if(idsSubSector.indexOf(codigo)==-1){
							idsSubSector += codigo + "',";
						}
					}
					idsSubSector = idsSubSector.substring(0, idsSubSector.length() - 1);
				} else {
					idsSubSector = "'0'";
				}
				filtroWS.setIdsSubSector(idsSubSector);
			}
			filtroWS.setIdActividad(filtroUnidad.getIdActividad());
			filtroWS.setIdAgenteInstalacion(filtroUnidad.getIdAgenteInstalacion());
			filtroWS.setIdComponenteAlmacenamiento(filtroUnidad.getIdComponenteAlmacenamiento());
			if(filtroUnidad.getIdComponenteAlmacenamiento() != null) {
				SeccionDTO seccionDto = new SeccionDTO();
				seccionDto.setIdSeccion(filtroUnidad.getIdComponenteAlmacenamiento());
				List<OrgaActiModuSeccDTO> orgaActiModuSeccDtoLst = orgaActiModuSeccService.getByIdSeccion(seccionDto);
				String codigosActividad = "";
				for (OrgaActiModuSeccDTO orgaActiModuSeccDto : orgaActiModuSeccDtoLst) {
					String codigo="";
					if (orgaActiModuSeccDto.getIdActividad().getCodigo() != null) {
						codigo = "'" + orgaActiModuSeccDto.getIdActividad().getCodigo();
					}
					if(codigosActividad.indexOf(codigo)==-1){
						codigosActividad+=codigo+"',";
					}
				}
				codigosActividad = codigosActividad.substring(0, codigosActividad.length() - 1);
				filtroWS.setCodigosComponenteAlmacenamiento(codigosActividad);
			}
			filtroWS.setNumeroSerie(filtroUnidad.getNumeroSerie());
			filtroWS.setIdProducto(filtroUnidad.getIdProducto());

			peticion.setFiltroUnidad(filtroWS);
			exportarExcelDto = unidadSupervisadaEndpoint.getResultExportarExcel(peticion,cuenta, exportarExcel);
			LOG.info("EXPORT DATA :" + exportarExcelDto);

		} catch (Exception ex) {
			LOG.error("ERROR", ex);
		}
		return exportarExcelDto;
	}
	
	// REQF-007 - BITMINDS - Fin
	
	//FABIAN
	@Override
	public ExportarExcelDTO busquedaExportarExcelLocal(FiltroUnidadSupervisada filtroUnidad,
			int[] cuenta, int exportarExcel, String[] ListaExportaciones, String tipoRevisionSolicitud) {
		ExportarExcelDTO exportarExcelDto = null;
        List<ExportarPruebaHermeticidadDTO> exportarPruebaHermeticidad = null;
        List<ExportarPHEquiposDTO> exportarPHequipos = null;
        List<ExportarPHInspectoresDTO> exportarPHInspectores = null; 
        List<ExportarRepruebaGnvDTO> exportarRpbaGnv = null;
        List<ExportarRepruebaGncDTO> exportarRpbaGnc = null;
        List<ExportarProgramaIMLDTO> exportarProgramaIML = null;
        List<ExportarIMLInspectoresDTO> exportarIMLInsp = null;
        List<ExportarPruebaGlpDTO> exportarGlp = null;
        List<ExportarInspeccionTanqueGnlDTO> exportarInspeccionTanqueGnl = null;
        List<ExportarExcelTanquesClDTO> exportarExcelTanquesCl = null;
        List<ExportarFichaTecnicaTanqueGlpDTO> exportarFichaTecnicaTanqueGlp = null;
        List<ExportarFichaTecnicaAccesorioTanqueGlpDTO> exportarFichaTecnicaAccesorioTanqueGlp = null;
        
		try {
			ObtenerUnidadSupervisadaInRO peticion = new ObtenerUnidadSupervisadaInRO();
			UnidadSupervisadaFilter filtroWS = new UnidadSupervisadaFilter();

			filtroWS.setCodigoOsinerg(filtroUnidad.getCodigoOsinerg());
			filtroWS.setCadIdUnidadSupervisada(filtroUnidad.getCadIdUnidadSupervisada());
			filtroWS.setDireccionOperativa(filtroUnidad.getDireccionOperativa());
			filtroWS.setIdDepartamento(filtroUnidad.getIdDepartamento());
			filtroWS.setNroPlaca(filtroUnidad.getNroPlaca());
			filtroWS.setRazonSocial(filtroUnidad.getRazonSocial());
			filtroWS.setRegistroHidrocarburos(filtroUnidad.getRegistroHidrocarburos());
			filtroWS.setIdDistrito(filtroUnidad.getIdDistrito());
			filtroWS.setIdProvincia(filtroUnidad.getIdProvincia());
			filtroWS.setExpediente(filtroUnidad.getExpediente());
			filtroWS.setEstadoHidrocarburo(filtroUnidad.getEstadoHidrocarburo());
			filtroWS.setActividad(filtroUnidad.getActividad());
			filtroWS.setNombreUnidad(filtroUnidad.getNombreUnidad());
			filtroWS.setNroDoc(filtroUnidad.getNroDoc());
			filtroWS.setTipoDoc(filtroUnidad.getTipoDoc());
			filtroWS.setRuc(filtroUnidad.getRuc());
			filtroWS.setStartIndex(filtroUnidad.getStartIndex());
			filtroWS.setResultsNumber(filtroUnidad.getResultsNumber());
			filtroWS.setCodigosActividad(filtroUnidad.getCodigosActividad());

			if (filtroUnidad.getIdSector() != null) {
				filtroWS.setIdSector(filtroUnidad.getIdSector());
			}
			if (filtroUnidad.getIdSubSector() != null) {
				filtroWS.setIdSubSector(filtroUnidad.getIdSubSector());
				ActividadDTO actividadDTO = new ActividadDTO();
				actividadDTO.setIdActividadPadre(filtroUnidad.getIdSubSector());
				List<ActividadDTO> subSectorLst = actividadService.getAllById(actividadDTO);
				String idsSubSector = "";
				if (subSectorLst.size() > 0) {
					for(ActividadDTO subSector : subSectorLst){
						String codigo="";
						if (subSector.getIdActividad() != null) {
							codigo = "'" + subSector.getIdActividad();
						}
						if(idsSubSector.indexOf(codigo)==-1){
							idsSubSector += codigo + "',";
						}
					}
					idsSubSector = idsSubSector.substring(0, idsSubSector.length() - 1);
				} else {
					idsSubSector = "'0'";
				}
				filtroWS.setIdsSubSector(idsSubSector);
			}
			filtroWS.setIdActividad(filtroUnidad.getIdActividad());
			filtroWS.setIdAgenteInstalacion(filtroUnidad.getIdAgenteInstalacion());
			filtroWS.setIdComponenteAlmacenamiento(filtroUnidad.getIdComponenteAlmacenamiento());
			if(filtroUnidad.getIdComponenteAlmacenamiento() != null) {
				SeccionDTO seccionDto = new SeccionDTO();
				seccionDto.setIdSeccion(filtroUnidad.getIdComponenteAlmacenamiento());
				List<OrgaActiModuSeccDTO> orgaActiModuSeccDtoLst = orgaActiModuSeccService.getByIdSeccion(seccionDto);
				String codigosActividad = "";
				for (OrgaActiModuSeccDTO orgaActiModuSeccDto : orgaActiModuSeccDtoLst) {
					String codigo="";
					if (orgaActiModuSeccDto.getIdActividad().getCodigo() != null) {
						codigo = "'" + orgaActiModuSeccDto.getIdActividad().getCodigo();
					}
					if(codigosActividad.indexOf(codigo)==-1){
						codigosActividad+=codigo+"',";
					}
				}
				codigosActividad = codigosActividad.substring(0, codigosActividad.length() - 1);
				filtroWS.setCodigosComponenteAlmacenamiento(codigosActividad);
			}
			filtroWS.setNumeroSerie(filtroUnidad.getNumeroSerie());
			filtroWS.setIdProducto(filtroUnidad.getIdProducto());
			
			peticion.setFiltroUnidad(filtroWS);
			
			LOG.info("INICIO EXPORTACION O AL MENOS EN PROCESO");
			
			if(ListaExportaciones.length > 0) {
				FiltroUnidadSupervisada filtroUnidadAux = new FiltroUnidadSupervisada();
				filtroUnidadAux.setFecha(filtroUnidad.getFecha());
				//tipoRevisionSolicitud
		        for(String value : ListaExportaciones) {
		        	if (value.equals("InspMantLimp")){ 
		        		if(tipoRevisionSolicitud.equals("1") || tipoRevisionSolicitud.equals("0")) {
			        		exportarProgramaIML = programaImlService.ListarProgramaIML(filtroUnidad);
			    			exportarIMLInsp = imlInspectoresService.ListarIMLInspectores(filtroUnidad);
		        		}else {
		        			exportarProgramaIML = programaImlService.ListarProgramaIML(filtroUnidadAux);
			    			exportarIMLInsp = imlInspectoresService.ListarIMLInspectores(filtroUnidadAux);
		        		}
		        	}
		        	if (value.equals("PruebaHermeticidad")){
		        		if(tipoRevisionSolicitud.equals("2") || tipoRevisionSolicitud.equals("0")) {
			    			exportarPruebaHermeticidad = pruebaHermeticidadService.listarPruebaHermeticidad(filtroUnidad);
			    			exportarPHequipos = pruebaHermeticidadEquiposService.ListarPHEquipos(filtroUnidad);
			    			exportarPHInspectores = pruebaHermeticidadInsptsService.ListarPHInspectores(filtroUnidad);
		        		}else if(tipoRevisionSolicitud.equals("5")){
			        		exportarPruebaHermeticidad = null;
				    		exportarPHequipos = null;
				    		exportarPHInspectores = null;
		        		}else {
			        		exportarPruebaHermeticidad = pruebaHermeticidadService.listarPruebaHermeticidad(filtroUnidadAux);
				    		exportarPHequipos = pruebaHermeticidadEquiposService.ListarPHEquipos(filtroUnidadAux);
				    		exportarPHInspectores = pruebaHermeticidadInsptsService.ListarPHInspectores(filtroUnidadAux);
		        		}
		        	}
		        	if (value.equals("RepruebaGNV")){ 
		        		if(tipoRevisionSolicitud.equals("3") || tipoRevisionSolicitud.equals("0")) {
		        			exportarRpbaGnv = repruebaGnvService.ListarRepruebaGnv(filtroUnidad);
		        		}else if(tipoRevisionSolicitud.equals("6")){
		        			exportarRpbaGnv = null;
		        		}else {
		        			exportarRpbaGnv = repruebaGnvService.ListarRepruebaGnv(filtroUnidadAux);
		        		}
		        	}
		        	
		        	if (value.equals("RepruebaGNC")){ 
		        		if(tipoRevisionSolicitud.equals("3") || tipoRevisionSolicitud.equals("0") || tipoRevisionSolicitud.equals("6")) {
		        			exportarRpbaGnc = repruebaGncService.listarRepruebasGnc(filtroUnidad);
		        		}else if(tipoRevisionSolicitud.equals("7")){
		        			exportarRpbaGnc = null;
		        		}else {
		        			exportarRpbaGnc = repruebaGncService.listarRepruebasGnc(filtroUnidadAux);
		        		}
		        	}
		        	if(value.equals("FichaTecnicaCL")) {
		        		exportarExcelTanquesCl = exportarTanqueClService.ListarTanqueCl(filtroUnidad); 
		        	}	
		        	if(value.equals("PruebaGLP")) {
		        		exportarGlp = pruebaGlpService.ListarPruebaGlp(filtroUnidadAux); 
		        	}	
		        	
		        	if (value.equals("InspeccionTanqueGnl")){
		        		exportarInspeccionTanqueGnl = inspeccionTanqueGnlService.listarInspecciones(filtroUnidad);
		        	}
		        	if (value.equals(Constantes.TIPO_EXPORTACION_FICHA_TECNICA_TANQUE_GLP)) {
		        		exportarFichaTecnicaTanqueGlp = fichaTecnicaTanqueGlpService.exportarFichaTecnicaTanqueGlpDTO(filtroUnidad);
		        		exportarFichaTecnicaAccesorioTanqueGlp = fichaTecnicaTanqueGlpService.exportarFichaTecnicaAccesorioTanqueGlpDTO(filtroUnidad);
		        	}
		        }
	        }
			
			ExportarExcel exportarExcelAgentePbaHermeticidad = new ExportarExcel(
					exportarExcelTanquesCl,
					exportarPruebaHermeticidad,
					exportarPHequipos,
					exportarPHInspectores,
					exportarRpbaGnv,
					exportarRpbaGnc,
					exportarProgramaIML,
					exportarIMLInsp,
					exportarGlp, 
					exportarInspeccionTanqueGnl, 
					exportarFichaTecnicaTanqueGlp,
					exportarFichaTecnicaAccesorioTanqueGlp
					);
			exportarExcelDto = exportarExcelAgentePbaHermeticidad.generateExcel(ListaExportaciones);
			LOG.info("FIN EXPORTACION O AL MENOS EN PROCESO");
			
			//exportarExcelDto = unidadSupervisadaEndpoint.getResultExportarExcel(peticion,cuenta, exportarExcel);

		} catch (Exception ex) {
			LOG.error("ERROR", ex);
		}
		return exportarExcelDto;
	}
	//FABIAN FIN
		
	@Override
    public List<PlacaViewDTO> buscarPlacaxUnidadSupervisada(
	    FiltroUnidadSupervisada unidadSupervisada) {

		LOG.info("entro findPlaca");
		List<PlacaViewDTO> listaPlacaDTO = null;
		try {
		    Query query = getFindQueryPlacasxUnidadSupervisada(unidadSupervisada);
		    List<PghPlaca> listaPlacas = query.getResultList();
		    listaPlacaDTO = PlacaBuilder.getListPlacaViewDTO(listaPlacas);
		} catch (Exception e) {
		    LOG.error("error", e);
		}
		return listaPlacaDTO;
    }

    public Query getFindQueryPlacasxUnidadSupervisada(FiltroUnidadSupervisada unidadSupervisada) {

		String queryString = "";
		StringBuilder jpql = new StringBuilder();
		jpql.append(" select p ");
		jpql.append(" from PghPlaca p ");
		jpql.append("  where 1=1 ");
		if (!StringUtil.isEmpty(unidadSupervisada.getNroPlaca())) {
		    jpql.append(" and  p.numeroPlaca= :numeroPlaca ");
		}
		if (!StringUtil.isEmpty(unidadSupervisada.getCadIdUnidadSupervisada())) {
		    jpql.append(" and p.idUnidadSupervisada in ( " + unidadSupervisada.getCadIdUnidadSupervisada() + ")");
		}
		LOG.info("query Placa: " + queryString);
		Query query = crud.getEm().createQuery(jpql.toString());
	
		if (!StringUtil.isEmpty(unidadSupervisada.getNroPlaca())) {
		    query.setParameter("numeroPlaca", unidadSupervisada.getNroPlaca());
		}
		return query;
    }

    @Override
    public List<BusquedaUnidadSupervisadaDTO> obtenerDatosUnidadSupervisada(
	    List<BusquedaUnidadSupervisadaViewDTO> listaUnidadSupervisadaViewDTO,
	    List<PlacaViewDTO> listaPlacaDTO) {

		Hashtable<Long, String> mapPlaca = new Hashtable<Long, String>();
		if(listaPlacaDTO != null){
		    for (PlacaViewDTO placaDTO : listaPlacaDTO) {
			mapPlaca.put(placaDTO.getIdUnidadSupervisada(), placaDTO.getNumeroPlaca());
		    }    
		}
	
		List<BusquedaUnidadSupervisadaDTO> listaResultadoUnidadSupervisadaDTO = new ArrayList<BusquedaUnidadSupervisadaDTO>();
		Integer indice = 1;
		for (BusquedaUnidadSupervisadaViewDTO unidadSupervisadaViewDTO : listaUnidadSupervisadaViewDTO) {
		    BusquedaUnidadSupervisadaDTO resultadoUnidadSupervisadaDTO = new BusquedaUnidadSupervisadaDTO();
	
		    resultadoUnidadSupervisadaDTO.setIdUnidadSupervisada(unidadSupervisadaViewDTO.getIdUnidadSupervisada());
		    resultadoUnidadSupervisadaDTO.setCodigoOsinergmin(unidadSupervisadaViewDTO.getCodigoOsinergmin());
		    resultadoUnidadSupervisadaDTO.setDireccion(unidadSupervisadaViewDTO.getDireccion());
		    resultadoUnidadSupervisadaDTO.setNombreUnidad(unidadSupervisadaViewDTO.getNombreUnidad());
		    resultadoUnidadSupervisadaDTO.setRazonSocial(unidadSupervisadaViewDTO.getRazonSocial());
		    resultadoUnidadSupervisadaDTO.setNroRegistroHidrocarburo(unidadSupervisadaViewDTO.getNroRegistroHidrocarburo());
		    resultadoUnidadSupervisadaDTO.setActividad(unidadSupervisadaViewDTO.getActividad());
		    /* OSINE_SFS-598 - RSIS 04 - Inicio */
		    resultadoUnidadSupervisadaDTO.setIdActividad(unidadSupervisadaViewDTO.getIdActividad());
		    resultadoUnidadSupervisadaDTO.setRuc(unidadSupervisadaViewDTO.getRuc());
		    if(unidadSupervisadaViewDTO.getDireccionUnidadsupervisada()!=null && unidadSupervisadaViewDTO.getDireccionUnidadsupervisada().getIdDireccion()!=null){
			   if(unidadSupervisadaViewDTO.getDireccionUnidadsupervisada().getDepartamento()!=null && unidadSupervisadaViewDTO.getDireccionUnidadsupervisada().getDepartamento().getIdDepartamento()!=null){
				   DireccionUnidadSupervisadaDTO direccion=new DireccionUnidadSupervisadaDTO();
				   direccion.setIdDirccionUnidadSuprvisada(unidadSupervisadaViewDTO.getDireccionUnidadsupervisada().getIdDireccion());
				   
				   UbigeoDTO departamento=new UbigeoDTO();
				   departamento.setIdDepartamento(unidadSupervisadaViewDTO.getDireccionUnidadsupervisada().getDepartamento().getIdDepartamento());
				   departamento.setNombre(unidadSupervisadaViewDTO.getDireccionUnidadsupervisada().getDepartamento().getNombre());
				   direccion.setDepartamento(departamento);
				   
				   UbigeoDTO provincia=new UbigeoDTO();
				   provincia.setIdProvincia(unidadSupervisadaViewDTO.getDireccionUnidadsupervisada().getProvincia().getIdProvincia());
				   provincia.setNombre(unidadSupervisadaViewDTO.getDireccionUnidadsupervisada().getProvincia().getNombre());
				   direccion.setProvincia(provincia);
				   
				   UbigeoDTO distrito=new UbigeoDTO();
				   distrito.setIdDistrito(unidadSupervisadaViewDTO.getDireccionUnidadsupervisada().getDistrito().getIdDistrito());
				   distrito.setNombre(unidadSupervisadaViewDTO.getDireccionUnidadsupervisada().getDistrito().getNombre());
				   direccion.setDistrito(distrito);
				   
				   resultadoUnidadSupervisadaDTO.setDireccionUnidadsupervisada(direccion);
			   }
		   }		    
		    /* OSINE_SFS-598 - RSIS 04 - Fin */
		    // REQF-001 - BITMINDS - Inicio
		    resultadoUnidadSupervisadaDTO.setActividadPadre(unidadSupervisadaViewDTO.getActividadPadre());
		    // REQF-001 - BITMINDS - Fin
		    
		    Long id = unidadSupervisadaViewDTO.getIdUnidadSupervisada();
		    if (mapPlaca.get(id) != null) {
			String numeroPlaca = (String) mapPlaca.get(id);
			resultadoUnidadSupervisadaDTO.setNroPlaca(numeroPlaca);
		    }
		    resultadoUnidadSupervisadaDTO.setIndex(indice);
		    listaResultadoUnidadSupervisadaDTO.add(resultadoUnidadSupervisadaDTO);
		    indice++;
		}
		return listaResultadoUnidadSupervisadaDTO;
	    }
	
	    @Override
	    public List<DocuUnidadSupervisadaViewDTO> buscarDocxUnidadSupervisada(
		    FiltroUnidadSupervisada FiltroUnidad) {
	
		LOG.info("entro findDocumento");
		List<DocuUnidadSupervisadaViewDTO> listaDocuUnidadSupervisadaDTO = null;
		try {
		    Query query = getFindQueryDocumentoxUnidadSupervisada(FiltroUnidad);
		    List<PghDocuUnidadSupervisada> listaDocuUnidadSupervisada = query.getResultList();
		    listaDocuUnidadSupervisadaDTO = DocuUnidadSupervisadaBuilder.getDocuUnidadSupervisadaDTO(listaDocuUnidadSupervisada);
	
		} catch (Exception e) {
		    LOG.error("error", e);
		}
		return listaDocuUnidadSupervisadaDTO;
    }

    public Query getFindQueryDocumentoxUnidadSupervisada(FiltroUnidadSupervisada unidadSupervisada) {
		String queryString = "";
		StringBuilder jpql = new StringBuilder();
		jpql.append(" select d ");
		jpql.append(" from  PghDocuUnidadSupervisada d ");
	
		if (!StringUtil.isEmpty(unidadSupervisada.getExpediente())) {
		    jpql.append(" where  d.numero= :numeroExpediente ");
		}
		if (!StringUtil.isEmpty(unidadSupervisada.getCadIdUnidadSupervisada())) {
		    jpql.append(" and d.idUnidadSupervisada in ( " + unidadSupervisada.getCadIdUnidadSupervisada() + ")");
		}
		LOG.info("query Doc Unidad Supervisada: " + queryString);
	
		Query query = crud.getEm().createQuery(jpql.toString());
	
		if (!StringUtil.isEmpty(unidadSupervisada.getExpediente())) {
		    query.setParameter("numeroExpediente", unidadSupervisada.getExpediente());
		}
		return query;
    }

    @Override
    public List<DetalleUnidadSupervisadaDTO> buscarDetalleUnidadSupervisada(
	    FiltroUnidadSupervisada filtroUnidad) {

		List<DetalleUnidadSupervisadaDTO> listaDetalleUnidadSupervisada = new ArrayList<DetalleUnidadSupervisadaDTO>();
		try {
		    Query query = getFingDetalleUnidadSupervisada(filtroUnidad);
		    List<PghDetalleUnidadSupervisada> listaDetalleUnidadSupevisada = query.getResultList();
		    listaDetalleUnidadSupervisada = DetalleUnidadSupervisadaBuilder.getDetalleUnidadeSupervisadaDTO(listaDetalleUnidadSupevisada);
		} catch (Exception e) {
		    LOG.error("Error", e);
		}
	
		return listaDetalleUnidadSupervisada;
    }

    public Query getFingDetalleUnidadSupervisada(FiltroUnidadSupervisada filtroUnidad) {

		String queryString = "";
		StringBuilder jpql = new StringBuilder();
		jpql.append(" select du ");
		jpql.append(" from  PghDetalleUnidadSupervisada du ");
	
		if (!StringUtil.isEmpty(filtroUnidad.getNroITF())) {
		    jpql.append(" where  du.numeroInformeTecnico= :numeroInformeTecnico ");
		}
		if (!StringUtil.isEmpty(filtroUnidad.getCadIdUnidadSupervisada())) {
		    jpql.append(" and du.idUnidadSupervisada in ( " + filtroUnidad.getCadIdUnidadSupervisada() + ")");
		}
		LOG.info("query Doc Unidad Supervisada: " + queryString);
	
		Query query = crud.getEm().createQuery(jpql.toString());
		if (!StringUtil.isEmpty(filtroUnidad.getNroITF())) {
		    query.setParameter("numeroInformeTecnico", filtroUnidad.getNroITF());
		}
		return query;
    }

    
    @Override
    @Transactional(readOnly = true)
    public List<UnidadSupervisadaActividadViewDTO> buscarUnidadSupervisadaActividad(String codOsi) {

		List<UnidadSupervisadaActividadViewDTO> listaDetalleUnidadSupervisada = new ArrayList<UnidadSupervisadaActividadViewDTO>();
		try {
		    Query query = getFingUnidadSupervisada(codOsi);
		    List<PghUnidadActividadV> listaDetalleUnidadSupevisada = query.getResultList();
		    listaDetalleUnidadSupervisada = DetalleUnidadSupervisadaBuilder.getUnidadeSupervisadaActividadDTO(listaDetalleUnidadSupevisada);
		} catch (Exception e) {
		    LOG.error("Error", e);
		}
	
		return listaDetalleUnidadSupervisada;
    }

    public Query getFingUnidadSupervisada(String codOsi) {

        StringBuilder jpql = new StringBuilder();
        jpql.append(" select du ");
        jpql.append(" from PghUnidadActividadV du ");
        
        if (!StringUtil.isEmpty(codOsi)) {
            jpql.append(" where du.codOsinergmin = :codOsinergmin ");
        }

        LOG.info("query Doc Unidad Supervisada: " + jpql.toString());

        Query query = crud.getEm().createQuery(jpql.toString());

        if (!StringUtil.isEmpty(codOsi)) {
            query.setParameter("codOsinergmin", codOsi);
        }

        return query;
    }
    
    @Override
    public UnidadSupervisadaViewDTO guardarUnidadSupervisada(UnidadSupervisadaViewDTO unidadSupervisada,
	    List<DireccionUnidadSupervisadaViewDTO> listaDireccionUnidadSupervisada, UsuarioViewDTO usuario) {
		LOG.info("-- guardarUnidadSupervisada --");
		/* OSINE_SFS-598 - RSIS 06 - Inicio */
		unidadSupervisada.setEstado(gob.osinergmin.siguoweb.util.Constantes.CONSTANTE_ACTIVO);
		/* OSINE_SFS-598 - RSIS 06 - Fin */
		UnidadSupervisadaDTO unidadSupervisadaWS = UnidadSupervisadaWSBuilder.getUnidadSupervisadaDTO(unidadSupervisada);
		LOG.info("-- getCodigoOsinergmin = " + unidadSupervisadaWS.getCodigoOsinergmin());
		LOG.info("-- getIdUnidadSupervisada = " + unidadSupervisadaWS.getIdUnidadSupervisada());
		LOG.info("-- getNombreUnidad = " + unidadSupervisadaWS.getNombreUnidad());
		LOG.info("-- getIdEmpresaSupervisada --" + unidadSupervisadaWS.getEmpresaSupervisada().getIdEmpresaSupervisada());
	
		List<DireccionUnidadSupervisadaDTO> listaDireccionUnidadSupervisadaWS = DireccionUnidadSupervisadaWSBuilder
			.getListDireccionUnidadSupervisadaDTO(listaDireccionUnidadSupervisada);
		UsuarioDTO usuarioWS = UsuarioWSBuilder.getUsuarioDTO(usuario);
	
		GuardarUnidadSupervisadaInRO peticion = new GuardarUnidadSupervisadaInRO();
		peticion.setUnidadSupervisada(unidadSupervisadaWS);
		peticion.setListaDireccionUnidadSupervisas(listaDireccionUnidadSupervisadaWS);
		peticion.setUsuario(usuarioWS);
		GuardarUnidadSupervisadaOutRO response = unidadSupervisadaEndpoint.guardarUnidadSupervisada(peticion);
		LOG.info("-- guardarUnidadSupervisada -- " + response.getCodigoResultado());
		if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		    unidadSupervisada.setCodigoOsinergmin(response.getCodigoOsinergmin());
		    unidadSupervisada.setIdUnidadSupervisada(response.getIdUnidadSupervisada());
		}
		return unidadSupervisada;
    }
    
    @Transactional
    @Override
    public Mdi_Unidad_Supervisada guardarUnidadSupervisadaActividad(UnidadSupervisadaActividadViewDTO unidadSupervisada, UsuarioViewDTO usuario) {
		LOG.info("-- guardarUnidadSupervisadaActividad --");
		//PghUnidadActividadV domain = UnidadSupervisadaWSBuilder.getDominioTanqueGlpPlantaEnvasadora(unidadSupervisada);

		Mdi_Unidad_Supervisada mdiUnidadSupervisada = new Mdi_Unidad_Supervisada();
	        
		mdiUnidadSupervisada.setCodigoOsinergmin(unidadSupervisada.getCodOsinergmin());
		mdiUnidadSupervisada.setNombreUnidad(unidadSupervisada.getRazonSocial());
		mdiUnidadSupervisada.setFechaCreacion(new Date());
		mdiUnidadSupervisada.setIdActividad(new MdiActividad(unidadSupervisada.getIdActividad()));
		mdiUnidadSupervisada.setUsuarioCreacion(usuario.getCodigo());
		mdiUnidadSupervisada.setTerminalCreacion(usuario.getTerminal());
		mdiUnidadSupervisada.setEstado(Constantes.CONSTANTE_ESTADO_ACTIVO);
		mdiUnidadSupervisada.setRuc(unidadSupervisada.getRuc());
	       // pghTanqueGlp.setNumero(obtenerNuevoNumeroTanque(dto.getIdUnidadSupervisada()));
	    crud.merge(mdiUnidadSupervisada);
		LOG.info("-- guardarUnidadSupervisadaActividad -- ");

		return mdiUnidadSupervisada;
    }
	   
    @Transactional
    @Override
    public MdiRegistroHidrocarburo guardarRegistroHidrocarburo(UnidadSupervisadaActividadViewDTO unidadSupervisada, UsuarioViewDTO usuario) {
		LOG.info("-- guardarRegistroHidrocarburo --");
		//PghUnidadActividadV domain = UnidadSupervisadaWSBuilder.getDominioTanqueGlpPlantaEnvasadora(unidadSupervisada);

	    MdiRegistroHidrocarburo mdiRegistroHidrocarburo = new MdiRegistroHidrocarburo();
	    mdiRegistroHidrocarburo.setNumeroRegistroHidrocarburo(unidadSupervisada.getNroRegistro());
	    mdiRegistroHidrocarburo.setIdUniSupervisada(obtenerIdUniSupervisada(unidadSupervisada.getCodOsinergmin()));
	    mdiRegistroHidrocarburo.setFechaCreacion(new Date());
	    mdiRegistroHidrocarburo.setUsuarioCreacion(usuario.getCodigo());
	    mdiRegistroHidrocarburo.setTerminalCreacion(usuario.getTerminal());
	    mdiRegistroHidrocarburo.setEstadoProceso(new MdiMaestroColumna(unidadSupervisada.getIdEstado()));
	    mdiRegistroHidrocarburo.setEstado(Constantes.CONSTANTE_ESTADO_ACTIVO);
 	    crud.create(mdiRegistroHidrocarburo);
		LOG.info("-- guardarRegistroHidrocarburo -- ");

	    return mdiRegistroHidrocarburo;
    }
	  
    @Override
    @Transactional
    public MdiUnidadSupervisadaDireccion guardarUnidadSupervisadaDireccion(UnidadSupervisadaActividadViewDTO unidadSupervisada, UsuarioViewDTO usuario) {
		LOG.info("-- guardarUnidadSupervisadaActividad --");
		//PghUnidadActividadV domain = UnidadSupervisadaWSBuilder.getDominioTanqueGlpPlantaEnvasadora(unidadSupervisada);
		
		String ubigeo= unidadSupervisada.getUbigeo().toString();
		
		List<MdiMaestroColumna> listaMaestroColumna = null;
        Map<String, Object> parameters = new HashMap<String, Object>();
        parameters.put("dominio", Constantes.DOMINIO_TIPO_DIRECCION);
        parameters.put("aplicacion", Constantes.APLICACION_SIGUO);
        parameters.put("codigo", Constantes.CODIGO_TIPO_DIRECCION_INSTALACION);
        listaMaestroColumna = crud.findByNamedQuery("MdiMaestroColumna.findByDominioAplicacionCodigo", parameters);
        
		if (ubigeo.matches("\\d{5,6}")) {
		    if (ubigeo.length() == 5) {
		        ubigeo = "0" + ubigeo;
		    }
		}
		   
		    String idDepartamento = ubigeo.substring(0, 2);
		    String idProvincia = ubigeo.substring(2, 4);
		    String idDistrito = ubigeo.substring(4, 6);
		    
		    String direccionCompleta = unidadSupervisada.getDireccion();
		    String direccionCortada = direccionCompleta.length() > 60 ? direccionCompleta.substring(0, 60) : direccionCompleta;
		        
	    MdiUnidadSupervisadaDireccion mdiUnidadSupervisadaDireccion = new MdiUnidadSupervisadaDireccion();
	    mdiUnidadSupervisadaDireccion.setUnidadSupervisada(obtenerIdUniSupervisada(unidadSupervisada.getCodOsinergmin()));
	    mdiUnidadSupervisadaDireccion.setIdTipoDireccion(listaMaestroColumna.get(0).getIdMaestroColumna());
	    mdiUnidadSupervisadaDireccion.setDireccionCompleta(direccionCortada);
	    if (direccionCompleta.length() > 60) {
	    	mdiUnidadSupervisadaDireccion.setReferencia(direccionCompleta); 
	    }
	    mdiUnidadSupervisadaDireccion.setFechaCreacion(new Date());
	    mdiUnidadSupervisadaDireccion.setUsuarioCreacion(usuario.getCodigo());
	    mdiUnidadSupervisadaDireccion.setTerminalCreacion(usuario.getTerminal());
	    mdiUnidadSupervisadaDireccion.setEstado(Constantes.CONSTANTE_ESTADO_ACTIVO);
	    mdiUnidadSupervisadaDireccion.setDescripcionVia(direccionCortada);
	    mdiUnidadSupervisadaDireccion.setIdTipoVia(Long.valueOf(1141));
	    mdiUnidadSupervisadaDireccion.setIdDepartamento(idDepartamento);
	    mdiUnidadSupervisadaDireccion.setIdProvincia(idProvincia);
	    mdiUnidadSupervisadaDireccion.setIdDistrito(idDistrito);	 
	    crud.merge(mdiUnidadSupervisadaDireccion);

		LOG.info("-- guardarUnidadSupervisadaActividad -- ");
		 
		return mdiUnidadSupervisadaDireccion;
    }
    
     @Override
	 @Transactional(readOnly = true)
		public Long obtenerIdUniSupervisada(String codigo) {
    	 try {
			Map<String, Object> parameters = new HashMap<String, Object>();
			parameters.put("codigoOsinergmin", codigo);
		   return (Long) crud.findByNamedQuerySingleResult("Mdi_Unidad_Supervisada.findByCodigoOsinergmin", parameters);
     	} catch (NoResultException e) {
    	    return null; 
    	}
     }
	 
     
     @Override
     @Transactional(readOnly = true)
     public List<RegistroHidrocarburoViewDTO> buscarRegistroHidrocarburo(Long idUnisupervisada) {
    	 List<RegistroHidrocarburoViewDTO> result = new ArrayList<RegistroHidrocarburoViewDTO>();

 		
             Map<String, Object> parameters = new HashMap<String, Object>();
             parameters.put("idUniSupervisada", idUnisupervisada);

             List<MdiRegistroHidrocarburo> domains =  crud.findByNamedQuery("MdiRegistroHidrocarburo.findByIdSuper", parameters);
             result = UnidadSupervisadaBuilder.getMdiRegistroHidrocarburoToDTO(domains);
             
          
      		return result;
        
     }

     
	 
    @Override
    public UnidadSupervisadaViewDTO actualizarUnidadSupervisada(UnidadSupervisadaViewDTO unidadSupervisada, UsuarioViewDTO usuario) {
		LOG.info("-- actualizarUnidadSupervisada --");
	
		/* OSINE_SFS-598 - RSIS 06 - Inicio */
		unidadSupervisada.setEstado(gob.osinergmin.siguoweb.util.Constantes.CONSTANTE_ACTIVO);
		/* OSINE_SFS-598 - RSIS 06 - Fin */
		UnidadSupervisadaDTO unidadSupervisadaWS = UnidadSupervisadaWSBuilder.getUnidadSupervisadaDTO(unidadSupervisada);
		LOG.info("-- getCodigoOsinergmin = " + unidadSupervisadaWS.getCodigoOsinergmin());
		LOG.info("-- getIdUnidadSupervisada = " + unidadSupervisadaWS.getIdUnidadSupervisada());
		LOG.info("-- getNombreUnidad = " + unidadSupervisadaWS.getNombreUnidad());
		LOG.info("-- getIdEmpresaSupervisada --" + unidadSupervisadaWS.getEmpresaSupervisada().getIdEmpresaSupervisada());
	
		UsuarioDTO usuarioWS = UsuarioWSBuilder.getUsuarioDTO(usuario);
	
		GuardarUnidadSupervisadaInRO peticion = new GuardarUnidadSupervisadaInRO();
		peticion.setUnidadSupervisada(unidadSupervisadaWS);
		peticion.setUsuario(usuarioWS);
		GuardarUnidadSupervisadaOutRO response = unidadSupervisadaEndpoint.actualizarUnidadSupervisada(peticion);
		LOG.info("-- guardarUnidadSupervisada -- " + response.getCodigoResultado());
		if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		    unidadSupervisada.setCodigoOsinergmin(response.getCodigoOsinergmin());
		    unidadSupervisada.setIdUnidadSupervisada(response.getIdUnidadSupervisada());
		}
		return unidadSupervisada;
    }

    @Override
    public List<DireccionUnidadSupervisadaViewDTO> obtenerDireccionUnidadSupervisada(Long idUnidadSupervisada) {
		List<DireccionUnidadSupervisadaViewDTO> listaDireccionUnidadSupervisadaView = new ArrayList<DireccionUnidadSupervisadaViewDTO>();
		ObtenerDireccionesUnidadSupervisadaInRO peticion = new ObtenerDireccionesUnidadSupervisadaInRO();
		peticion.setIdUnidadSupervisada(idUnidadSupervisada);
		ObtenerDireccionesUnidadSupervisadaOutRO response = unidadSupervisadaEndpoint.buscarDireccionesUnidadSupervisada(peticion);
		if (BaseConstantesOutBean.SUCCESS.equals(response.getRespuesta().getResultado())) {
		    listaDireccionUnidadSupervisadaView = DireccionUnidadSupervisadaWSBuilder.getListBusquedaDireccionxUnidadSupervida(response.getListaDireccionUnidadSupervisada());
		}
		return listaDireccionUnidadSupervisadaView;
    }
    
    @Override
    public Long guardarDireccionUnidadUsupervisada(DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisadaView, UsuarioViewDTO usuario){
	
		Long idDireccionUnidadSupervisada = null;
		UsuarioDTO usuarioWS = UsuarioWSBuilder.getUsuarioDTO(usuario);
		DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaWS = DireccionUnidadSupervisadaWSBuilder.getDireccionUnidadSupervisadaDTO(direccionUnidadSupervisadaView);
		GuardarDireccionUnidadSupervisadaInRO peticion = new GuardarDireccionUnidadSupervisadaInRO();
		peticion.setDireccion(direccionUnidadSupervisadaWS);
		peticion.setUsuario(usuarioWS);
		GuardarDireccionUnidadSupervisadaOutRO response = unidadSupervisadaEndpoint.guardarDireccionUnidadSupervisada(peticion);
		LOG.info("-- guardarUnidadSupervisada -- " + response.getCodigoResultado());
		if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		    idDireccionUnidadSupervisada = response.getIdDireccion();
		}
		return idDireccionUnidadSupervisada;
    }
    
    @Override
    public Long actualizarDireccionUnidadUsupervisada(DireccionUnidadSupervisadaViewDTO direccionUnidadSupervisadaView, UsuarioViewDTO usuario){
	
		Long idDireccionUnidadSupervisada = null;
		UsuarioDTO usuarioWS = UsuarioWSBuilder.getUsuarioDTO(usuario);
		DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaWS = DireccionUnidadSupervisadaWSBuilder.getDireccionUnidadSupervisadaDTO(direccionUnidadSupervisadaView);
		GuardarDireccionUnidadSupervisadaInRO peticion = new GuardarDireccionUnidadSupervisadaInRO();
		peticion.setDireccion(direccionUnidadSupervisadaWS);
		peticion.setUsuario(usuarioWS);
		GuardarDireccionUnidadSupervisadaOutRO response = unidadSupervisadaEndpoint.actualizarDireccionUnidadSupervisada(peticion);
		LOG.info("-- guardarUnidadSupervisada -- " + response.getCodigoResultado());
		if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		    idDireccionUnidadSupervisada = response.getIdDireccion();
		}
		return idDireccionUnidadSupervisada;
    }
    
    @Override
    @Transactional
    public void eliminarRegistroHidrocarburo(RegistroHidrocarburoViewDTO rHO, UsuarioViewDTO usuarioViewDTO){
		LOG.info("-- eliminarRegistroHidrocarburo -- ");
	
		UsuarioDTO usuarioWS = UsuarioWSBuilder.getUsuarioDTO(usuarioViewDTO);
		
		  Map<String, Object> parameters = new HashMap<String, Object>();
	        parameters.put("idUnidadSupervisada", rHO.getIdUnidadSupervisada());
	       
	        List<Mdi_Unidad_Supervisada>  peticiones = crud.findByNamedQuery("Mdi_Unidad_Supervisada.findById", parameters);
	   
	        if (peticiones != null) {

			   for (Mdi_Unidad_Supervisada peticion : peticiones) {
					peticion.setEstado(Constantes.CONSTANTE_ESTADO_INACTIVO);
					peticion.setFechaActualizacion(new Date());
					peticion.setUsuarioActualizacion(usuarioWS.getCodigo());
					peticion.setTerminalActualizacion(usuarioWS.getTerminal());
					crud.update(peticion);
			   }
	        } else {
	            throw new RuntimeException("No se encontro el registro hidrocarburo con ID: " + rHO.getIdRegistroHidrocarburo());
	        }
		
			LOG.info("-- eliminarRegistroHidrocarburo -- ");

			
			  Map<String, Object> parameters2 = new HashMap<String, Object>();
		        parameters2.put("idRegistroHidrocarburo", rHO.getIdRegistroHidrocarburo());

		        List<MdiRegistroHidrocarburo>  peticiones2 = crud.findByNamedQuery("MdiRegistroHidrocarburo.findById", parameters2);
		   
		        if (peticiones2 != null) {

				   for (MdiRegistroHidrocarburo peticion2 : peticiones2) {
					   peticion2.setEstado(Constantes.CONSTANTE_ESTADO_INACTIVO);
					   peticion2.setFechaActualizacion(new Date());
					   peticion2.setUsuarioActualizacion(usuarioWS.getCodigo());
					   peticion2.setTerminalActualizacion(usuarioWS.getTerminal());
						crud.update(peticion2);
				   }
		        } else {
		            throw new RuntimeException("No se encontro el registro hidrocarburo con ID: " + rHO.getIdRegistroHidrocarburo());
		        }
		
    }
    
    @Override
    @Transactional
    public RegistroHidrocarburoViewDTO actualizarRegistroHidrocarburo(RegistroHidrocarburoViewDTO rHO,	UsuarioViewDTO usuarioViewDTO){
	
		UsuarioDTO usuarioWS = UsuarioWSBuilder.getUsuarioDTO(usuarioViewDTO);
		
		  Map<String, Object> parameters = new HashMap<String, Object>();
	        parameters.put("idRegistroHidrocarburo", rHO.getIdRegistroHidrocarburo());
	       
	        List<MdiRegistroHidrocarburo>  peticiones = crud.findByNamedQuery("MdiRegistroHidrocarburo.findById", parameters);
	   
	        if (peticiones != null) {

			   for (MdiRegistroHidrocarburo peticion : peticiones) {
				    peticion.setEstado(rHO.getEstado());
				    if(rHO.getNumeroRegistroHidrocarburo()!=null) {
				    peticion.setNumeroRegistroHidrocarburo(rHO.getNumeroRegistroHidrocarburo());
				    }
					peticion.setFechaActualizacion(new Date());
					peticion.setUsuarioActualizacion(usuarioWS.getCodigo());
					peticion.setTerminalActualizacion(usuarioWS.getTerminal());
					crud.update(peticion);
			   }
	        } else {
	            throw new RuntimeException("No se encontro el registro hidrocarburo con ID: " + rHO.getIdRegistroHidrocarburo());
	        }
			return rHO;
		
    }
    
    
    @Override
    @Transactional
    public void eliminarDireccionUnidadSupervisada(Long idDireccionUnidadSupervisada, UsuarioViewDTO usuarioView){
		
		UsuarioDTO usuarioWS = UsuarioWSBuilder.getUsuarioDTO(usuarioView);
		GuardarDireccionUnidadSupervisadaInRO peticion = new GuardarDireccionUnidadSupervisadaInRO();
		DireccionUnidadSupervisadaDTO direccionUnidadSupervisadaWS = new DireccionUnidadSupervisadaDTO();
		direccionUnidadSupervisadaWS.setIdDirccionUnidadSuprvisada(idDireccionUnidadSupervisada);
		peticion.setDireccion(direccionUnidadSupervisadaWS);
		peticion.setUsuario(usuarioWS);
		
		GuardarDireccionUnidadSupervisadaOutRO response = unidadSupervisadaEndpoint.eliminarDireccionUnidadSupervisada(peticion);
		if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		    LOG.info("-- se elimino la direccion");
		}
    }
    
    @Override
    public Long guardarCoordenada(CoordenadaViewDTO coordenada, UsuarioViewDTO usuario){	
		Long idCoordenada = null;
		UsuarioDTO usuarioWS = UsuarioWSBuilder.getUsuarioDTO(usuario);
		CoordenadaDTO coordenadaWS =  CoordenadaWSBuilder.getCoordenadaDTO(coordenada);
		GuardarCoordenadaInRO peticion = new GuardarCoordenadaInRO();
		peticion.setUsuario(usuarioWS);
		peticion.setCoordenada(coordenadaWS);
		GuardarCoordenadaOutRO response = unidadSupervisadaEndpoint.guardarCoordenada(peticion);
		LOG.info("-- guardarUnidadSupervisada -- " + response.getCodigoResultado());
		if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		    //idCoordenada = response.getIdCoordenada();
		    idCoordenada = response.getCoordenada().getIdCoordenada();
		}
		return idCoordenada;
    }
    
    @Override
    public Long actualizarCoordenada(CoordenadaViewDTO coordenada, UsuarioViewDTO usuario){	
		Long idCoordenada = null;
		UsuarioDTO usuarioWS = UsuarioWSBuilder.getUsuarioDTO(usuario);
		CoordenadaDTO coordenadaWS =  CoordenadaWSBuilder.getCoordenadaDTO(coordenada);
		GuardarCoordenadaInRO peticion = new GuardarCoordenadaInRO();
		peticion.setUsuario(usuarioWS);
		peticion.setCoordenada(coordenadaWS);
		GuardarCoordenadaOutRO response = unidadSupervisadaEndpoint.actualizarCoordenada(peticion);
		LOG.info("-- guardarUnidadSupervisada -- " + response.getCodigoResultado());
		if (BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())) {
		    //idCoordenada = response.getIdCoordenada();
		    idCoordenada = response.getCoordenada().getIdCoordenada();
		}
		return idCoordenada;
    }

	@Override
	@Transactional(readOnly=true)
	public Map<String, Object> getDatosUnidad(Long idUnidadSupervisada) throws UnidadSupervisadaException{
		LOG.info("inicio getDatosUnidad");
		Map<String, Object> datosUnidad = null;
		try{
			datosUnidad = new HashMap<String, Object>();
			BuscarDatosUnidadOutRO response = null;
			BuscarDatosUnidadInRO request = new BuscarDatosUnidadInRO();
			request.setIdUnidad(idUnidadSupervisada);
			response = unidadSupervisadaEndpoint.buscarDatosUnidad(request);
			if(response!=null && BaseConstantesOutBean.SUCCESS.equals(response.getCodigoResultado())){
				UnidadSupervisadaViewDTO unidadSupervisada = UnidadSupervisadaWSBuilder.getUnidadSupervisadaViewDTO(response.getUnidadSupervisada());
				datosUnidad.put("unidadSupervisada", unidadSupervisada!=null ? unidadSupervisada: new UnidadSupervisadaViewDTO());			
				ActividadViewDTO actividad = ActividadWSBuilder.getActividadViewDTO(response.getUnidadSupervisada().getActividad());
				datosUnidad.put("actividad", actividad!=null ? actividad: new ActividadViewDTO());
				EmpresaSupViewDTO empresaSupervisada = EmpresaSupervisadaWSBuilder.getEmpresaSupervisadaBO(response.getEmpresa());				
				datosUnidad.put("empresaSupervisada", empresaSupervisada!=null ? empresaSupervisada : new EmpresaSupViewDTO());
				List<DireccionEmpSupViewDTO> direccionesEmpresa = DireccionEmpSupWSBuilder.getListaDireccionEmpSupBO(response.getListaDireccionesEmpresa());
				datosUnidad.put("direccionesEmpresa", direccionesEmpresa!=null ? direccionesEmpresa : new ArrayList<DireccionEmpSupViewDTO>());
				List<EmpresaContactoViewDTO> representantes = EmpresaContactoWSBuilder.getListaEmpresaContactoBO(response.getListaRepresentantes());
				datosUnidad.put("representantes", representantes!=null ? representantes: new ArrayList<EmpresaContactoViewDTO>());
				List<DireccionUnidadSupervisadaViewDTO> direccionesUnidad = DireccionUnidadSupervisadaWSBuilder.getListaDireccionEmpSupBO(response.getListaDireccionesUnidad());
				datosUnidad.put("direccionesUnidad", direccionesUnidad!=null? direccionesUnidad: new ArrayList<DireccionUnidadSupervisadaViewDTO>());
				List<PolizaViewDTO> polizas = PolizaWSBuilder.getListaPolizaBO(response.getListaPolizas());
				datosUnidad.put("polizas", polizas!=null? polizas: new ArrayList<PolizaViewDTO>());
				/* OSINE_SFS-598 - RSIS 06 - Inicio */
				List<RegistroHidrocarburoViewDTO> RHO = RegistroHidrocarburoBuilderWS.getListaRegistroHidrocarburoDTO(response.getListaRHO());
				datosUnidad.put("RHO", RHO!=null ? RHO: new ArrayList<RegistroHidrocarburoViewDTO>());
				/* OSINE_SFS-598 - RSIS 06 - Fin */
				//traemos las listas locales 
				/*
				//documentos 
				Map<String, Object> parameters = new HashMap<String, Object>();
				parameters.put("idUnidadSupervisada", idUnidadSupervisada);
				parameters.put("estado", "1");
				
				
				List<PghDocuUnidadSupervisada> listaDocumentos = crud.findByNamedQuery("PghDocuUnidadSupervisada.findAllByUnidad", parameters);
				List<DocuUnidadSupervisadaViewDTO> listaDocumentosView = DocuUnidadSupervisadaWSBuilder.getListaDocuUnidadSupervisadaViewDTO(listaDocumentos);
				if(!CollectionUtils.isEmpty(listaDocumentosView)){
					//cargamos la lista de procesos
					List<MaestroColumnaViewDTO> listaMaestros = maestroService.buscarTodos(Constantes.DOMINIO_PROCESO_EXPEDIENTE);
					Map<Long, MaestroColumnaViewDTO> mapaMaestros = UtilComunes.getAsMap(listaMaestros);
					MaestroColumnaViewDTO procesoView = null;
					for(DocuUnidadSupervisadaViewDTO documento : listaDocumentosView){
						if(documento.getProceso()!=null && documento.getProceso().getIdMaestroColumna()!=null){
							procesoView = mapaMaestros.get(documento.getProceso().getIdMaestroColumna());
							if(procesoView!=null){
								documento.setProceso(procesoView);
							}							
						}						
					}
				}
				datosUnidad.put("documentos", listaDocumentosView!=null?listaDocumentosView: new ArrayList<DocuUnidadSupervisadaViewDTO>());
				
				//placas
				parameters = new HashMap<String, Object>();
				parameters.put("idUnidadSupervisada", idUnidadSupervisada);
				parameters.put("estado", "1");
				List<PghPlaca> listaPlacas = crud.findByNamedQuery("PghPlaca.findByUnidad", parameters);
				List<PlacaViewDTO> listaPlacasView = PlacaBuilder.getListPlacaViewDTO(listaPlacas);		
				//buscamos los tipos de placas
				if(!CollectionUtils.isEmpty(listaPlacasView)){
					List<MaestroColumnaViewDTO> listaMaestros = maestroService.buscarTodos(Constantes.DOMINIO_TIPO_PLACA);
					Map<Long, MaestroColumnaViewDTO> mapaMaestros = UtilComunes.getAsMap(listaMaestros);
					MaestroColumnaViewDTO tipoPlacaView = null;
					for(PlacaViewDTO placaView : listaPlacasView){
						if(placaView.getTipoPlaca()!=null && placaView.getTipoPlaca().getIdMaestroColumna()!=null){
							tipoPlacaView = mapaMaestros.get(placaView.getTipoPlaca().getIdMaestroColumna());
							if(tipoPlacaView!=null){
								placaView.setTipoPlaca(tipoPlacaView);
							}
						}
					}
				}
				
				datosUnidad.put("placas", listaPlacasView!=null?listaPlacasView: new ArrayList<PlacaViewDTO>());
				
				//almacenamientos
				parameters = new HashMap<String, Object>();
				parameters.put("idUnidadSupervisada", idUnidadSupervisada);
				parameters.put("estado", Constantes.CONSTANTE_BOOLEANO_TRUE);
				List<PghAlmacenamiento> listaAlmacenamiento = crud.findByNamedQuery("PghAlmacenamiento.findByUnidad", parameters);
				List<AlmacenamientoViewDTO> listaAlmView = AlmacenamientoBuilder.getListaAlmacenamientoBO(listaAlmacenamiento);
				if(!CollectionUtils.isEmpty(listaAlmView)){
					//recopilamos los ids de unidades de medida para los almacenamientos (por ahora es solo 1 o ninguno para todos)
					Map<Long, Long> clavesUM = new HashMap<Long, Long>();				
					for(AlmacenamientoViewDTO almView : listaAlmView){
						if(almView.getUnidadMedida()!=null && almView.getUnidadMedida().getIdUnidadMedida()!=null){
							clavesUM.put(almView.getUnidadMedida().getIdUnidadMedida(), almView.getUnidadMedida().getIdUnidadMedida());
						}					
					}	
					//cargamos las unidades de medida
					//List<UnidadMedidaViewDTO> listaUMs = new ArrayList<UnidadMedidaViewDTO>();
					Map<Long, UnidadMedidaViewDTO> mapaUnidades = new HashMap<Long, UnidadMedidaViewDTO>();
					List<Long> listaIdsUM = new ArrayList<Long>(clavesUM.keySet()); 
					if(!CollectionUtils.isEmpty(listaIdsUM)){
						List<UnidadMedidaViewDTO> listaUMs = unidadMedidaService.buscarUnidadMedidaPorIds(listaIdsUM);
						mapaUnidades = UtilComunes.getAsMapUM(listaUMs);						
					}
					Set<Long> idsProductos = new HashSet<Long>();									
					//cargamos los tipos almacenamiento
					List<MaestroColumnaViewDTO> listaMaestros = maestroService.buscarTodos(Constantes.DOMINIO_TIPO_ALMACENAMIENTO);
					Map<Long, MaestroColumnaViewDTO> mapaTipos = UtilComunes.getAsMap(listaMaestros);					
					MaestroColumnaViewDTO tipoAlmacenamientoView = null;
					UnidadMedidaViewDTO unidadMedidaView = null;
					for(AlmacenamientoViewDTO almView : listaAlmView){
						if(almView.getUnidadMedida()!=null && almView.getUnidadMedida().getIdUnidadMedida()!=null){
							if(mapaUnidades!=null){
								unidadMedidaView = mapaUnidades.get(almView.getUnidadMedida().getIdUnidadMedida());
								if(unidadMedidaView!=null){
									almView.setUnidadMedida(unidadMedidaView);
								}
							}
						}
						if(almView.getTipo()!=null && almView.getTipo().getIdMaestroColumna()!=null){
							tipoAlmacenamientoView = mapaTipos.get(almView.getTipo().getIdMaestroColumna());
							if(tipoAlmacenamientoView!=null){
								almView.setTipo(tipoAlmacenamientoView);
							}
						}
						parameters = new HashMap<String, Object>();
						parameters.put("idAlmacenamiento", almView.getIdAlmacenamiento());
						parameters.put("estado", "1");
						List<PghCompartimiento> listaCompartimientos = crud.findByNamedQuery("PghCompartimiento.findByUnidad", parameters);
						
						almView.setListaCompartimientos(CompartimientoBuilder.getListaCompartimientoBO(listaCompartimientos));						
						
						if(CollectionUtils.isEmpty(almView.getListaCompartimientos()))
							almView.setListaCompartimientos(new ArrayList<CompartimientoViewDTO>());
						else{
							for(CompartimientoViewDTO compView : almView.getListaCompartimientos() ){
								compView.setUnidadMedida(almView.getUnidadMedida());
								for(ProductoCompartimientoViewDTO prodComView : compView.getListaProductos()){
									idsProductos.add(prodComView.getProducto().getIdProducto());
								}								
							}
						}						
					}
					//traemos los productos desde mdi
					String cadenaIdProductos = "";
					for(Long idProd : idsProductos){
						cadenaIdProductos += idProd + ",";
					}
					if(cadenaIdProductos.length()>1){
						cadenaIdProductos = cadenaIdProductos.substring(0,cadenaIdProductos.length()-1);
					}
					//buscamos los productos
					ObtenerProductosInRO peticion = new ObtenerProductosInRO();
					ProductoFilter filtro = new ProductoFilter();
					filtro.setCadIdProducto(cadenaIdProductos);
					peticion.setFiltroProducto(filtro);					
					ObtenerProductosOutRO responseProds = productoEndpoint.buscarProducto(peticion);
					if(responseProds!=null && BaseConstantesOutBean.SUCCESS.equals(responseProds.getCodigoResultado())){
						Map<Long, ProductoViewDTO> mapaProds = UtilComunes.getAsMapProd(ProductoWSBuilder.getListProductoView(responseProds.getListaProducto()));
						if(mapaProds!=null){
							for(AlmacenamientoViewDTO almView : listaAlmView){
								for(CompartimientoViewDTO comView : almView.getListaCompartimientos()){
									comView.setIndexAlmacenamiento(almView.getIndex());
									for(ProductoCompartimientoViewDTO proComView : comView.getListaProductos()){
										ProductoViewDTO proVw = mapaProds.get(proComView.getProducto().getIdProducto());
										if(proVw!=null){
											proComView.setProducto(proVw);
										}										
									}
								}
							}
						}	
					}else{
						throw new UnidadSupervisadaException("Erro al buscar lista de productos");
					}					
				}
				datosUnidad.put("almacenamientos", listaAlmView!=null?listaAlmView: new ArrayList<AlmacenamientoViewDTO>()); */										
			}else{
				throw new UnidadSupervisadaException("Error al buscar mdi unidad supervisada");
			}
			LOG.info("fin getDatosUnidad");			
		}catch(UnidadSupervisadaException ex){
			LOG.error("error getDatosUnidad", ex);
			throw ex;
		}catch(Exception ex){
			LOG.error("error getDatosUnidad", ex);
			throw new UnidadSupervisadaException(ex);
		}		
		return datosUnidad;
	}
	
	@Override
	@Transactional(readOnly=true)
	public ActividadConfiguracionDTO obtenerActividadConfiguracion(Long idActividad) throws UnidadSupervisadaException {
		LOG.info("inicio obtenerActividadConfiguracion");
		ActividadConfiguracionDTO actividadConfiguracion = null;
		try{
		    Map<String, Object> parameters = new HashMap<String, Object>();
		    parameters.put("idActividad", idActividad);
		    List<PghActividadConfiguracion> listaPghActividadConfiguracion = crud.findByNamedQuery("PghActividadConfiguracion.findByIdActividad",parameters);
		    if(!listaPghActividadConfiguracion.isEmpty()){
			actividadConfiguracion = ActividadConfiguracionBuilder.getPghAlmacenamientoMerged(listaPghActividadConfiguracion.get(0));
		    }
		    LOG.info("fin obtenerActividadConfiguracion");
		}catch(Exception ex){
		    LOG.error("error obtenerActividadConfiguracion", ex);
		    //throw new UnidadSupervisadaException(ex);
		    ex.printStackTrace();
		}
		return actividadConfiguracion;
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<gob.osinergmin.siguoweb.dto.UnidadSupervisadaDTO> ListarUnidadSupervisada(gob.osinergmin.siguoweb.dto.filter.UnidadSupervisadaFilter filtro) {
		LOG.info("UnidadSupervisadaServiceImpl - ListarUnidadSupervisada - Inicio");
		 List<gob.osinergmin.siguoweb.dto.UnidadSupervisadaDTO> retorno=null;
	        try{
	            retorno = unidadSupervisadaDAO.find(filtro);
	            LOG.info("cuenta -size: "+retorno.size());

	            LOG.info("UnidadSupervisadaServiceImpl - ListarUnidadSupervisada - Fin");
	        }catch(Exception ex){
	        	LOG.error("UnidadSupervisadaServiceImpl - ListarUnidadSupervisada - Ocurrio un error ",ex);
	        }
	        return retorno;
	}	
}
