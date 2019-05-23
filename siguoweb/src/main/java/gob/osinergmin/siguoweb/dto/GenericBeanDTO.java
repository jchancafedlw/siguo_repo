package gob.osinergmin.siguoweb.dto;

import java.io.Serializable;

import org.springframework.web.util.HtmlUtils;

public class GenericBeanDTO implements Serializable {
	
	private static final long serialVersionUID = 1L;

    private String value;
    private String valueCode;
    private String label;
    private Long longValue;
    
	public String getValue() {
		return HtmlUtils.htmlEscape(value);
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getValueCode() {
		return valueCode;
	}

	public void setValueCode(String valueCode) {
		this.valueCode = valueCode;
	}

	public String getLabel() {
		return HtmlUtils.htmlEscape(label);
	}

	public void setLabel(String label) {
		this.label = label;
	}
	
	
	public Long getLongValue() {
		return longValue;
	}

	public void setLongValue(Long longValue) {
		this.longValue = longValue;
	}

	@Override
    public boolean equals(Object object){
        if(!(object instanceof GenericBeanDTO)){
            return false;
        }
        GenericBeanDTO other = (GenericBeanDTO)object;
        if((this.value == null && other.value != null) || (this.value != null && !this.value.equals(other.value))){
            return false;
        }
        return true;
    }
	
	@Override
	public String toString() {
		return "GenericBeanDTO [value=" + value + ", valueCode=" + valueCode + ", label=" + label + "]";
	}

}
