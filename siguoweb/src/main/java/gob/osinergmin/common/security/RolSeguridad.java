package gob.osinergmin.common.security;

import java.io.Serializable;
import javax.persistence.*;


/**
 * The persistent class for the SEG_M_ROL database table.
 * 
 */
@Entity
@Table(name="SEG_M_ROL")
public class RolSeguridad implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="ROL_ID")
	private int idRol;

	@Column(name="ROL_ESTADO")
	private String rolEstado;

	@Column(name="ROL_NOMBRE")
	private String nombre;

    public RolSeguridad() {
    }

	public int getIdRol() {
		return this.idRol;
	}

	public void setIdRol(int idRol) {
		this.idRol = idRol;
	}

	public String getRolEstado() {
		return this.rolEstado;
	}

	public void setRolEstado(String rolEstado) {
		this.rolEstado = rolEstado;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

}