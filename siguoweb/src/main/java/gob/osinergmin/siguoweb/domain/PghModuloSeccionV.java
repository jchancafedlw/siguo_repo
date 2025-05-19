package gob.osinergmin.siguoweb.domain;

import java.io.Serializable;
import javax.persistence.*;
import javax.xml.bind.annotation.XmlRootElement;

@Entity
@Table(name = "SIGUO_VW_MODULO_SECCION")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "PghModuloSeccionV.findAllActivos", query = "SELECT p FROM PghModuloSeccionV p")
})
public class PghModuloSeccionV implements Serializable {

    private static final long serialVersionUID = 1L;

    
    @Column(name = "ID_MODULO")
    private Long idModulo;

    @Column(name = "ID_SECCION")
    private Long idSeccion;

    @Column(name = "MODULO")
    private String descripcionModulo;

    @Column(name = "SECCION")
    private String descripcionSeccion;

    @Id
    @Column(name = "ID_ROW")
    private Long idRow; // Número de fila, no mapeado en DB

    public PghModuloSeccionV() {}

    public Long getIdModulo() {
        return idModulo;
    }

    public void setIdModulo(Long idModulo) {
        this.idModulo = idModulo;
    }

    public Long getIdSeccion() {
        return idSeccion;
    }

    public void setIdSeccion(Long idSeccion) {
        this.idSeccion = idSeccion;
    }

    public String getDescripcionModulo() {
        return descripcionModulo;
    }

    public void setDescripcionModulo(String descripcionModulo) {
        this.descripcionModulo = descripcionModulo;
    }

    public String getDescripcionSeccion() {
        return descripcionSeccion;
    }

    public void setDescripcionSeccion(String descripcionSeccion) {
        this.descripcionSeccion = descripcionSeccion;
    }

    public Long getIdRow() {
        return idRow;
    }

    public void setIdRow(Long idRow) {
        this.idRow = idRow;
    }
}
