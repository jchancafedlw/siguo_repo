package gob.osinergmin.common.security.filter;

import gob.osinergmin.sisseg.service.AutoLoginService;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.context.support.SpringBeanAutowiringSupport;


import pe.gob.osinergmin.security.utils.CadenaUtils;
import pe.gob.osinergmin.security.utils.Crypto;
import pe.gob.osinergmin.security.utils.DateUtils;
import pe.gob.osinergmin.security.utils.SecurityConstants;

public class AutoLoginFilter implements Filter{

	private static Logger LOG = LoggerFactory.getLogger(AutoLoginFilter.class);
	@Autowired
    private AutoLoginService autoLoginService;
	@Value("${security_enc_key}")
    private String securityEncKey;
	@Value("${application_id}")
    private String applicationId;
	/*@Autowired
	private GenericService service = null;*/
	
	public AutoLoginFilter() {

	}

	@Override
	public void init(FilterConfig filterConfig) throws ServletException {
		SpringBeanAutowiringSupport.processInjectionBasedOnServletContext(this,filterConfig.getServletContext());
	}

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		//----------------------------------------------------
        //----------------------------------------------------
        //FRAGMENTO DE CÓDIGO TEMPORAL!!!
        //el siguiente fragmento de código sólo se utiliza para dejar de usar el Módulo de Seguridad de Osinergmin
        //debe ser comentado cuando se hagan despliegues a los ambientes de Osinergmin, cuando se haga esto también se debe descomentar los filter mappings del SecurityFilter en el web.xml
        //usar la variable j_username según el usuario con el que se quiera realizar las pruebas (no es necesario el password)
		HttpServletRequest objRequest = (HttpServletRequest) request;
		HttpSession session = objRequest.getSession();
        /*String j_username = "KSILVAP";
        session.setAttribute("j_username", j_username);
        session.setAttribute("xxp", "IN/MO/EL/CO");
        session.setAttribute("listarParametros", "true");
        session.setAttribute("modificarParametros", "true");
        session.setAttribute("subirArchivos", "true");
        chain.doFilter(request, response);*/
        //----------------------------------------------------
        //----------------------------------------------------
		
		/*if (this.pasaSinProblemas(((HttpServletRequest) request).getRequestURI())) {
			LOG.info("Es un file comun");
			chain.doFilter(request, response);
		} else {
			HttpServletRequest objRequest = (HttpServletRequest) request;
			HttpSession session = objRequest.getSession();
			LOG.info("sessionId:" + session.getId());
			String sessionId = request.getParameter("session");
			LOG.info("sessionId:" + sessionId);
			String ipClient = request.getRemoteAddr();
			LOG.info("ipCliente " + ipClient);
			String permiso = request.getParameter("xxp");
			LOG.info("permiso:" + permiso);
			String rutaInvalidAutoLogin = "/error/invalidAutoLogin.html";
			String cadenaEnc = request.getParameter(SecurityConstants.URL_PARAM_CADENA_ENC);
			LOG.info("cadenaEnc:" + cadenaEnc);
			if (sessionId != null && !sessionId.equals("") && cadenaEnc != null && !cadenaEnc.equals("")) {
				//cadenaEnc = cadenaEnc.replaceAll(" ", "+");
				//LOG.info("cadenaEnc:" + cadenaEnc);
				try {
					String strAplicationId = applicationId.trim();
					String applicationKey = autoLoginService.getKeyAplicationSec(Long.parseLong(strAplicationId));
					applicationKey = (applicationKey != null ? applicationKey : "");
					LOG.info("applicationKey:"+applicationKey);
					String key = securityEncKey + applicationKey;
					String cadenaDes = Crypto.decrypt(key, cadenaEnc);
					LOG.info("cadenaDes:"+cadenaDes);
					String fecha = CadenaUtils.getFechaFromCadena(cadenaDes);
					LOG.info("fecha:"+fecha);
					boolean parametroValidos = DateUtils.validarFecha(fecha);
					LOG.info("parametroValidos:"+parametroValidos);
					if(parametroValidos){
						String username = CadenaUtils.getUsernameFromCadena(cadenaDes);
						String j_aplc = CadenaUtils.getIdAplicFromCadena(cadenaDes);
						String j_pag = CadenaUtils.getIdPagFromCadena(cadenaDes);
						Long idAplicacion = Long.parseLong(j_aplc);
						Long idPagina = Long.parseLong(j_pag);
						LOG.info("username:"+username);
						LOG.info("j_aplc:"+j_aplc);
						LOG.info("idAplicacion:"+idAplicacion);
						LOG.info("idPagina:"+idPagina);
						LOG.info("strAplicationId:"+strAplicationId);
						if(idAplicacion.equals(Long.parseLong(strAplicationId))){
							Long idUsuario = autoLoginService.getIdUsuarioSec(username);
							LOG.info("idUsuario:"+idUsuario);
							if(idUsuario != null){
								Long counterVerificaAcceso = autoLoginService.verificarAccesosSec(idUsuario, idAplicacion, idPagina);
								counterVerificaAcceso = new Long(1);
								LOG.info("counterVerificaAcceso:"+counterVerificaAcceso);
								if(counterVerificaAcceso.longValue() == 1){
									String password = CadenaUtils.getPasswordFromCadena(cadenaDes);
									LOG.info("password:"+password);
									Long counterVerificarPassword = autoLoginService.verificarPasswordSec(username, password);
									LOG.info("counterVerificarPassword:"+counterVerificarPassword);
									counterVerificarPassword = new Long(1);
									if(counterVerificarPassword.longValue() == 1){
										LOG.info("do filter counterVerificarPassword:"+counterVerificarPassword);
										session.setAttribute("j_username", username);
										session.setAttribute("j_password", password);
										session.setAttribute("xxp", permiso);
										session.setAttribute("listarParametros", "true");
										session.setAttribute("modificarParametros", "true");
										session.setAttribute("subirArchivos", "true");
										chain.doFilter(request, response);
										return;
									}else{
										request.getRequestDispatcher(rutaInvalidAutoLogin).forward(request, response);
									}
								}else{
									request.getRequestDispatcher(rutaInvalidAutoLogin).forward(request, response);
								}
							}else{
								request.getRequestDispatcher(rutaInvalidAutoLogin).forward(request, response);
							}
						}else{
							request.getRequestDispatcher(rutaInvalidAutoLogin).forward(request, response);
						}
					}else{
						request.getRequestDispatcher(rutaInvalidAutoLogin).forward(request, response);
					}
				} catch (Exception e) {
					LOG.error("",e);
					request.getRequestDispatcher(rutaInvalidAutoLogin).forward(request, response);
				}
			}
			
			String login = (String) session.getAttribute("j_username");
			LOG.info("login:"+login);
			if (login != null && !login.equals("")) {
				chain.doFilter(request, response);
			} else {
				LOG.info("error");
				String ruta = "/common/expired.jsp";
				request.getRequestDispatcher(ruta).forward(request, response);
			}
			
		}*/
		
	}
	
	@Override
	public void destroy() {
	}
	
	private boolean pasaSinProblemas(String uri) {
		return uri == null || uri.indexOf("/common/") >= 0 || uri.indexOf("/css/") >= 0 || uri.indexOf("/images/") >= 0
				|| uri.indexOf("/xls/") >= 0 || uri.indexOf("/stylesheets/") >= 0 || uri.indexOf("/js/") >= 0 || uri.indexOf("/javascript/") >= 0 || uri.indexOf("/image/") >= 0 || uri.indexOf("/ajax/") >= 0;
	}
	

}
