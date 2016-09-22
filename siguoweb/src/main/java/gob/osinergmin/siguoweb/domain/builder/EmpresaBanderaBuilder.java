/**
* Resumen		
* Objeto			: EmpresaBanderaBuilder.java
* Descripción		: Clase Builder EmpresaBanderaBuilder
* Fecha de Creación	: 14/08/2016
* PR de Creación	: RSIS07
* Autor				: mdiosesf
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------				
* 
*/ 
package gob.osinergmin.siguoweb.domain.builder;
import java.util.ArrayList;
import java.util.List;

import gob.osinergmin.mdicommon.domain.dto.UbigeoDTO;
import gob.osinergmin.siguoweb.domain.PghEmpresaBandera;
import gob.osinergmin.siguoweb.dto.EmpresaBanderaDTO;

public class EmpresaBanderaBuilder {
	
	public static List<EmpresaBanderaDTO> toListEmpresaBanderaDto(List<PghEmpresaBandera> lista) {
		List<EmpresaBanderaDTO> retorno=new ArrayList<EmpresaBanderaDTO>();
		if (lista != null) {
            for (PghEmpresaBandera registro : lista) {
                retorno.add(toEmpresaBanderaDto(registro));
            }
        }
		return retorno;
	}
	
	public static EmpresaBanderaDTO toEmpresaBanderaDto(PghEmpresaBandera registro) {
		EmpresaBanderaDTO registroDTO=new EmpresaBanderaDTO();
		if(registro!=null){
			registroDTO.setIdEmpresaBandera(registro.getIdEmpresaBandera());
			registroDTO.setRzonScial(registro.getRzonScial());
			registroDTO.setDireccion(registro.getDireccion());
			registroDTO.setTelefono(registro.getTelefono());
			registroDTO.setRuc(registro.getRuc());
			registroDTO.setEstado(registro.getEstado());
			registroDTO.setFax(registro.getFax());
			registroDTO.setEmail(registro.getEmail());
			registroDTO.setRprsntnteLgalNombre(registro.getRprsntnteLgalNombre());
			registroDTO.setRprsntnteLgalDni(registro.getRprsntnteLgalDni());
			registroDTO.setRprsntnteTcnco(registro.getRprsntnteTcnco());
			registroDTO.setDmclioLgal(registro.getDmclioLgal());			
			if(registro.getIdDepartamento()!=null){
				UbigeoDTO departamento = new UbigeoDTO();
				departamento.setIdDepartamento(registro.getIdDepartamento());
				registroDTO.setDepartamento(departamento);
			}
			if(registro.getIdProvincia()!=null){
				UbigeoDTO provincia = new UbigeoDTO();
				provincia.setIdProvincia(registro.getIdProvincia());
				registroDTO.setProvincia(provincia);
			}
			if(registro.getIdDistrito()!=null){
				UbigeoDTO distrito = new UbigeoDTO();
				distrito.setIdDistrito(registro.getIdDistrito());
				registroDTO.setDistrito(distrito);
			}
		}
        return registroDTO;
    }
	
	public static PghEmpresaBandera getPghEmpresaBandera(EmpresaBanderaDTO registro){
		PghEmpresaBandera registroPGH=new PghEmpresaBandera();
		if(registro!=null){
			registroPGH.setIdEmpresaBandera(registro.getIdEmpresaBandera());
			registroPGH.setRzonScial(registro.getRzonScial());
			registroPGH.setDireccion(registro.getDireccion());
			registroPGH.setTelefono(registro.getTelefono());
			registroPGH.setRuc(registro.getRuc());
			registroPGH.setEstado(registro.getEstado());
			registroPGH.setFax(registro.getFax());
			registroPGH.setEmail(registro.getEmail());
			registroPGH.setRprsntnteLgalNombre(registro.getRprsntnteLgalNombre());
			registroPGH.setRprsntnteLgalDni(registro.getRprsntnteLgalDni());
			registroPGH.setRprsntnteTcnco(registro.getRprsntnteTcnco());
			registroPGH.setDmclioLgal(registro.getDmclioLgal());
			if(registro.getDepartamento()!=null && registro.getDepartamento().getIdDepartamento()!=null){
				registroPGH.setIdDepartamento(registro.getDepartamento().getIdDepartamento());
			}
			if(registro.getProvincia()!=null && registro.getProvincia().getIdProvincia()!=null){
				registroPGH.setIdProvincia(registro.getProvincia().getIdProvincia());
			}
			if(registro.getDistrito()!=null && registro.getDistrito().getIdDistrito()!=null){
				registroPGH.setIdDistrito(registro.getDistrito().getIdDistrito());
			}
		}
		return registroPGH;
	}
}
