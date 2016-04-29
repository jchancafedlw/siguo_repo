package gob.osinergmin.siguoweb.controller_old;



import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Clase controladora principal
 * @author Tomas Torres Rivera
 * @version 1.0 04/11/2013	
 * @see
 */
@Controller
@RequestMapping("/principalController")
public class PrincipalController {
	
	private static final Logger LOG = LoggerFactory.getLogger(PrincipalController.class);
	//inyectar servicios
	/*@Inject
	HelloWorld client;*/
	
	@RequestMapping(value = "/principal1")
    public String principal1 ( HttpSession sesion , HttpServletRequest request ,
	    Model model ) {
		/*String saludo = client.sayHi("Peru");*/
	    //System.out.println(saludo);
		 return "principal1";
    }
	
	@RequestMapping(value = "/principal2")
    public String principal2 ( HttpSession sesion , HttpServletRequest request ,
	    Model model ) {
		 return "principal2";
    }

}
