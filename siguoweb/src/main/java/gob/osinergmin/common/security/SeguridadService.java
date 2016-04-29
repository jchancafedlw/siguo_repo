package gob.osinergmin.common.security;


/**
 *
 * @author diego.gil
 */
public interface SeguridadService {
    public String encriptar(String usuario, String clave);
    public String desencriptar(String usuario, String clave);
}
