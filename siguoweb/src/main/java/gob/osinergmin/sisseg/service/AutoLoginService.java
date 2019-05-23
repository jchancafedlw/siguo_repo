package gob.osinergmin.sisseg.service;

public interface AutoLoginService {

	public String getKeyAplicationSec(Long idAplicacion);

	public Long getIdUsuarioSec(String username) throws Exception;

	public Long verificarAccesosSec(Long idUsuario, Long idAplicacion, Long idPagina) throws Exception;

	public Long verificarPasswordSec(String username, String password) throws Exception;

}
