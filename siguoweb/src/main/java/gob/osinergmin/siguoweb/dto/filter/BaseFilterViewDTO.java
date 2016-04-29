package gob.osinergmin.siguoweb.dto.filter;

/**
 * Clase base para filtros de vista
 * @author Erick Ortiz
 *
 */
public class BaseFilterViewDTO {
	
	private Integer startIndex; // inicio de filas mostradas
	private Integer resultsNumber; // cantidad de filas mostradas
	
	public Integer getStartIndex() {
		return startIndex;
	}
	public void setStartIndex(Integer startIndex) {
		this.startIndex = startIndex;
	}
	public Integer getResultsNumber() {
		return resultsNumber;
	}
	public void setResultsNumber(Integer resultsNumber) {
		this.resultsNumber = resultsNumber;
	}
		
}
