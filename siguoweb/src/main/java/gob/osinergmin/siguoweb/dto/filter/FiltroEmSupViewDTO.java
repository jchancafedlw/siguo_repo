package gob.osinergmin.siguoweb.dto.filter;

/**
 * Filtro de busqueda de empresas supervisadas
 * @author Erick Ortiz
 *
 */
public class FiltroEmSupViewDTO extends BaseFilterViewDTO{	
	
//	private Long idEmpresaSupervisada;
//    private Long tipoIdentificacion;    
//    private String numeroIdentificacion;
//    private String razonSocial;
//    private String nombreComercial;
//    private String apellidoPaterno;
//    private String apellidoMaterno;
//    private String nombre;
//    private String nombreMultiple; //razonSocial/nombreComercial/Paterno/Materno/Nombre    
//	//secundarios
//    private String telefono;    
//    private String ciiuPrincipal;
//    private String flagBandera; 	
	private Long idEmpresaSupervisada;
	private String razonSocial;
	private String nroIdentificacion;
	private String nombreComercial;
	private String apellidoPaterno;
	private String apellidoMaterno;
	private String telefono;
	private String nombre;	
	private String ciiuPrincipal;
	private String flagBandera;
	private Long tipoDocumentoIdentidad;
	private String naturaleza;  //N natural, J jurídica
	private String origenInformacion;
	private Long codigoEmpresa;
	private String ruc;
	private String utm;
	private String nombreCorto;	
	private String estado;
	//adicionales
	private String nombreMultiple;
	
	public String getNombreMultiple() {
		return nombreMultiple;
	}
	public void setNombreMultiple(String nombreMultiple) {
		this.nombreMultiple = nombreMultiple;
	}
	public Long getIdEmpresaSupervisada() {
		return idEmpresaSupervisada;
	}
	public void setIdEmpresaSupervisada(Long idEmpresaSupervisada) {
		this.idEmpresaSupervisada = idEmpresaSupervisada;
	}
	public String getRazonSocial() {
		return razonSocial;
	}
	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}
	public String getNroIdentificacion() {
		return nroIdentificacion;
	}
	public void setNroIdentificacion(String nroIdentificacion) {
		this.nroIdentificacion = nroIdentificacion;
	}
	public String getNombreComercial() {
		return nombreComercial;
	}
	public void setNombreComercial(String nombreComercial) {
		this.nombreComercial = nombreComercial;
	}
	public String getApellidoPaterno() {
		return apellidoPaterno;
	}
	public void setApellidoPaterno(String apellidoPaterno) {
		this.apellidoPaterno = apellidoPaterno;
	}
	public String getApellidoMaterno() {
		return apellidoMaterno;
	}
	public void setApellidoMaterno(String apellidoMaterno) {
		this.apellidoMaterno = apellidoMaterno;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getCiiuPrincipal() {
		return ciiuPrincipal;
	}
	public void setCiiuPrincipal(String ciiuPrincipal) {
		this.ciiuPrincipal = ciiuPrincipal;
	}
	public String getFlagBandera() {
		return flagBandera;
	}
	public void setFlagBandera(String flagBandera) {
		this.flagBandera = flagBandera;
	}
	public Long getTipoDocumentoIdentidad() {
		return tipoDocumentoIdentidad;
	}
	public void setTipoDocumentoIdentidad(Long tipoDocumentoIdentidad) {
		this.tipoDocumentoIdentidad = tipoDocumentoIdentidad;
	}
	public String getNaturaleza() {
		return naturaleza;
	}
	public void setNaturaleza(String naturaleza) {
		this.naturaleza = naturaleza;
	}
	public String getOrigenInformacion() {
		return origenInformacion;
	}
	public void setOrigenInformacion(String origenInformacion) {
		this.origenInformacion = origenInformacion;
	}
	public Long getCodigoEmpresa() {
		return codigoEmpresa;
	}
	public void setCodigoEmpresa(Long codigoEmpresa) {
		this.codigoEmpresa = codigoEmpresa;
	}
	public String getRuc() {
		return ruc;
	}
	public void setRuc(String ruc) {
		this.ruc = ruc;
	}
	public String getUtm() {
		return utm;
	}
	public void setUtm(String utm) {
		this.utm = utm;
	}
	public String getNombreCorto() {
		return nombreCorto;
	}
	public void setNombreCorto(String nombreCorto) {
		this.nombreCorto = nombreCorto;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	
	
	
	
//	private String nroDocumento;
//	private String nombreMultple;
	
//	public Long getTipoDocumentoIdentidad() {
//		return tipoDocumentoIdentidad;
//	}
//	public void setTipoDocumentoIdentidad(Long tipoDocumentoIdentidad) {
//		this.tipoDocumentoIdentidad = tipoDocumentoIdentidad;
//	}
//	public String getNroDocumento() {
//		return nroDocumento;
//	}
//	public void setNroDocumento(String nroDocumento) {
//		this.nroDocumento = nroDocumento;
//	}
//	public String getNombreMultple() {
//		return nombreMultple;
//	}
//	public void setNombreMultple(String nombreMultple) {
//		this.nombreMultple = nombreMultple;
//	}
			
}
