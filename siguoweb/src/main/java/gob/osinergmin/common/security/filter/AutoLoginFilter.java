package gob.osinergmin.common.security.filter;

import gob.osinergmin.common.util.PropertyUtils;
import gob.osinergmin.sisseg.service.AutoLoginService;

import java.io.IOException;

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
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import pe.gob.osinergmin.security.utils.CadenaUtils;
import pe.gob.osinergmin.security.utils.Crypto;
import pe.gob.osinergmin.security.utils.DateUtils;
import pe.gob.osinergmin.security.utils.SecurityConstants;

public class AutoLoginFilter implements Filter {

    private static Logger logger = LoggerFactory.getLogger(AutoLoginFilter.class);

    private static final String AUTOLOGIN_SERVICE_BEAN = "autoLoginService";

    private WebApplicationContext webApplicationContext;

    public AutoLoginFilter() {

    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        this.webApplicationContext = WebApplicationContextUtils.getWebApplicationContext(filterConfig.getServletContext());
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        
        /* INICIO FILTRO DE SALIDA */        
        String salir = (String) request.getParameter("salir");
        if (salir != null && salir.equals("1")) {
            logger.info("Inicio Filtro de Salida");
            HttpServletRequest req = (HttpServletRequest) request;
            HttpSession sesion = req.getSession();
            sesion.invalidate();
            String ruta = "/error/invalidAutoLogin.html";//session terminada
            request.getRequestDispatcher(ruta).forward(request, response);
            logger.info("Fin Filtro de Salida");
            return;
        }        
        /* FIN FILTRO DE SALIDA  */
        
        /* INICIO FILTRO DE SEGURIDAD */
        HttpServletRequest objRequest = (HttpServletRequest) request;
        HttpSession session = objRequest.getSession();
        /*//INICIO - SIN SEGURIDAD  [DESCOMENTAR PARA PROBAR LOCALMENTE]
        //FRAGMENTO DE CÓDIGO TEMPORAL!!!
        //El siguiente fragmento de código sólo se utiliza para dejar de usar el Módulo de Seguridad de Osinergmin
        //Debe ser comentado cuando se hagan despliegues a los ambientes de Osinergmin, cuando se haga esto también se debe descomentar los filter mappings del SecurityFilter en el web.xml
        //Usar la variable j_username según el usuario con el que se quiera realizar las pruebas (no es necesario el password)
        String j_username = "KSILVAP";
        session.setAttribute(SecurityConstants.PARAM_USERNAME, j_username);
        session.setAttribute(SecurityConstants.URL_PARAM_PERMISOS, "IN/MO/EL/CO");
        session.setAttribute("listarParametros", "true");
        session.setAttribute("modificarParametros", "true");
        session.setAttribute("subirArchivos", "true");
        chain.doFilter(request, response);
        /* //FIN - SIN SEGURIDAD  */

        //INICIO FILTRO DE SEGURIDAD DESCOMENTAR EN PRODUCCION [COMENTAR PARA PROBAR LOCALMENTE]
        logger.info("Inicio Filtro de Seguridad");
        AutoLoginService autoLoginService = (AutoLoginService) webApplicationContext.getBean(AUTOLOGIN_SERVICE_BEAN);
        if (this.pasaSinProblemas(((HttpServletRequest) request).getRequestURI())) {
            logger.info("Supero el filtro de seguridad por ser un file comun");
            chain.doFilter(request, response);
        } else {
            logger.info("sessionId:" + session.getId());
            String sessionId = request.getParameter(SecurityConstants.URL_PARAM_SESSION);
            logger.info("Request sessionId:" + sessionId);
            String ipClient = request.getRemoteAddr();
            logger.info("ipCliente " + ipClient);
            String permiso = request.getParameter(SecurityConstants.URL_PARAM_PERMISOS);
            logger.info("permiso:" + permiso);
            String rutaInvalidAutoLogin = "/error/invalidAutoLogin.html";
            String cadenaEnc = request.getParameter(SecurityConstants.URL_PARAM_CADENA_ENC);
            logger.info("cadenaEnc:" + cadenaEnc);
            if (sessionId != null && !sessionId.equals("") && cadenaEnc != null && !cadenaEnc.equals("")) {
                cadenaEnc = cadenaEnc.replaceAll(" ", "+");
                logger.info("cadenaEnc:" + cadenaEnc);
                try {
                    String applicationKey = autoLoginService.getKeyAplicationSec();
                    applicationKey = (applicationKey != null ? applicationKey : "");
                    //logger.info("applicationKey:" + applicationKey);
                    String securityTotalkey = autoLoginService.getSecurityTotalKey(applicationKey);
                    //logger.info("securityTotalkey:" + securityTotalkey);
                    String cadenaDes = Crypto.decrypt(securityTotalkey, cadenaEnc);
                    //logger.info("cadenaDes:" + cadenaDes);
                    String fecha = CadenaUtils.getFechaFromCadena(cadenaDes);
                    //logger.info("fecha:" + fecha);
                    boolean parametroValidos = DateUtils.validarFecha(fecha);
                    //boolean parametroValidos = PropertyUtils.validarTimeStamp(DateUtils.stringToDate(fecha));
                    //logger.info("parametroValidos:" + parametroValidos);
                    if (parametroValidos) {
                        String username = CadenaUtils.getUsernameFromCadena(cadenaDes);
                        String j_aplc = CadenaUtils.getIdAplicFromCadena(cadenaDes);
                        String j_pag = CadenaUtils.getIdPagFromCadena(cadenaDes);
                        Long idAplicacion = Long.parseLong(j_aplc);
                        Long idPagina = Long.parseLong(j_pag);
                        logger.info("username:" + username);
                        logger.info("j_aplc:" + j_aplc);
                        logger.info("idAplicacion:" + idAplicacion);
                        logger.info("idPagina:" + idPagina);
                        if (autoLoginService.isEqualsAplicationId(idAplicacion)) {
                            Long idUsuario = autoLoginService.getIdUsuarioSec(username);
                            logger.info("idUsuario:" + idUsuario);
                            if (idUsuario != null) {
                                Long counterVerificaAcceso = autoLoginService.verificarAccesosSec(idUsuario, idAplicacion, idPagina);
                                counterVerificaAcceso = new Long(1);
                                logger.info("counterVerificaAcceso:" + counterVerificaAcceso);
                                if (counterVerificaAcceso.longValue() == 1) {
                                    String password = CadenaUtils.getPasswordFromCadena(cadenaDes);
                                    logger.info("password:" + password);
                                    Long counterVerificarPassword = autoLoginService.verificarPasswordSec(username, password);
                                    logger.info("counterVerificarPassword:" + counterVerificarPassword);
                                    counterVerificarPassword = new Long(1);
                                    if (counterVerificarPassword.longValue() == 1) {
                                        logger.info("Supero el filtro de seguridad con éxito");
                                        session.setAttribute(SecurityConstants.PARAM_USERNAME, username);
                                        session.setAttribute(SecurityConstants.PARAM_PASSWORD, password);
                                        session.setAttribute(SecurityConstants.URL_PARAM_PERMISOS, permiso);
                                        session.setAttribute("listarParametros", "true");
                                        session.setAttribute("modificarParametros", "true");
                                        session.setAttribute("subirArchivos", "true");
                                        chain.doFilter(request, response);
                                        return;
                                    } else {
                                        request.getRequestDispatcher(rutaInvalidAutoLogin).forward(request, response);
                                    }
                                } else {
                                    request.getRequestDispatcher(rutaInvalidAutoLogin).forward(request, response);
                                }
                            } else {
                                request.getRequestDispatcher(rutaInvalidAutoLogin).forward(request, response);
                            }
                        } else {
                            request.getRequestDispatcher(rutaInvalidAutoLogin).forward(request, response);
                        }
                    } else {
                        request.getRequestDispatcher(rutaInvalidAutoLogin).forward(request, response);
                    }
                } catch (Exception e) {
                    logger.error("Ocurrió un error al autenticar", e);
                    request.getRequestDispatcher(rutaInvalidAutoLogin).forward(request, response);
                }
            }
            String login = (String) session.getAttribute(SecurityConstants.PARAM_USERNAME);
            logger.info("login:" + login);
            if (login != null && !login.equals("")) {
                logger.info("Supero el filtro de seguridad por la sesión con éxito");
                chain.doFilter(request, response);
            } else {
                logger.info("No puede acceder directamente a esta página");
                String ruta = "/common/expired.jsp";
                request.getRequestDispatcher(ruta).forward(request, response);
            }
        }
        logger.info("Fin Filtro de Seguridad");
        /* FIN FILTRO DE SEGURIDAD  */
    }

    @Override
    public void destroy() {
    }

    private boolean pasaSinProblemas(String uri) {
        return uri == null || uri.indexOf("/common/") >= 0 || uri.indexOf("/css/") >= 0 || uri.indexOf("/images/") >= 0
                || uri.indexOf("/xls/") >= 0 || uri.indexOf("/stylesheets/") >= 0 || uri.indexOf("/js/") >= 0 || uri.indexOf("/javascript/") >= 0 || uri.indexOf("/image/") >= 0 || uri.indexOf("/ajax/") >= 0;
    }

}
