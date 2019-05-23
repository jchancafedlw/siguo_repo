package gob.osinergmin.siguoweb.util.jqgrid;

import java.io.Serializable;
import java.util.List;

public class JqGridDataRowDTO implements Serializable {
	
	private static final long serialVersionUID = 1L;

    private String id;
    private List<String> cell;

    public JqGridDataRowDTO() {
    }

    public JqGridDataRowDTO(String id, List<String> cell) {
        this.id = id;
        this.cell = cell;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<String> getCell() {
        return cell;
    }

    public void setCell(List<String> cell) {
        this.cell = cell;
    }

    @Override
    public String toString() {
        return "JqGridDataRowDTO{" + "id=" + id + ", cell=" + cell + '}';
    }
}
