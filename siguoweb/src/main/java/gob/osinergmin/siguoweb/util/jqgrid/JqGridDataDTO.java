package gob.osinergmin.siguoweb.util.jqgrid;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class JqGridDataDTO implements Serializable {
	
	private static final long serialVersionUID = 1L;

    private Integer page;
    private Long total;
    private Long records;
    private List<JqGridDataRowDTO> rows;
    private Map<String, String> userdata;

    public JqGridDataDTO() {
    }

    public JqGridDataDTO(Integer page, Long total, Long records, List<JqGridDataRowDTO> rows) {
        this.page = page;
        this.total = total;
        this.records = records;
        this.rows = rows;
    }
    
    public JqGridDataDTO(Integer page, Long total, Long records, List<JqGridDataRowDTO> rows, Map<String, String> userdata) {
        this.page = page;
        this.total = total;
        this.records = records;
        this.rows = rows;
        this.userdata = userdata;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public Long getRecords() {
        return records;
    }

    public void setRecords(Long records) {
        this.records = records;
    }

    public List<JqGridDataRowDTO> getRows() {
        return rows;
    }

    public void setRows(List<JqGridDataRowDTO> rows) {
        this.rows = rows;
    }

	public Map<String, String> getUserdata() {
		return userdata;
	}

	public void setUserdata(Map<String, String> userdata) {
		this.userdata = userdata;
	}

	@Override
    public String toString() {
        return "JqGridDataDTO{" + "page=" + page + ", total=" + total + ", records=" + records + ", rows=" + rows + ", userdata=" + userdata + '}';
    }

    public static JqGridDataDTO empty() {
        return new JqGridDataDTO(1, 0L, 0L, new ArrayList<JqGridDataRowDTO>());
    }
    
    public static JqGridDataDTO emptyWithUserData(Map<String, String> userdata) {
        return new JqGridDataDTO(1, 0L, 0L, new ArrayList<JqGridDataRowDTO>(), userdata);
    }
    
}
