/**
* Resumen
* Objeto			: EmpresaContactoBuilder.java
* Descripción		: Objeto que transmite datos del domain al DTO.
* PR de Creación	: OSINE_SFS-598-RSIS08.
* Autor				: Daniel Cuse.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo            Fecha           Nombre                      Descripción
* ---------------------------------------------------------------------------------------------------
* 
*/
package gob.osinergmin.siguoweb.domain.builder;
import gob.osinergmin.mdicommon.domain.dto.EmpresaContactoDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.siguoweb.domain.MdiEmpresaContacto;
import gob.osinergmin.siguoweb.domain.MdiMaestroColumna;

import java.util.ArrayList;
import java.util.List;
import gob.osinergmin.siguoweb.util.Constantes;

public class EmpresaContactoBuilder {
	
public static List<EmpresaContactoDTO> getListEmpresaContactoDTO (List<MdiEmpresaContacto> listaEmpContacto){
		List<EmpresaContactoDTO> listaEmpresaContactoDTO = new ArrayList<EmpresaContactoDTO>();
		try{
			int contEmpresaContacto = 0;
		for(MdiEmpresaContacto empresaContacto :  listaEmpContacto){
			contEmpresaContacto++;
			EmpresaContactoDTO  empresaContactoDTO = new EmpresaContactoDTO();
			empresaContactoDTO.setIdEmpresaContacto(empresaContacto.getIdEmpresaContacto());

			empresaContactoDTO.setNombre(empresaContacto.getNombre());
			empresaContactoDTO.setApellidoPaterno(empresaContacto.getApellidoPaterno());
			empresaContactoDTO.setApellidoMaterno(empresaContacto.getApellidoMaterno());
			empresaContactoDTO.setTelefonoPersonal(empresaContacto.getTelefonoPersonal());
			empresaContactoDTO.setTelefonoContacto(empresaContacto.getTelefonoContacto());
			if(empresaContacto.getApellidoMaterno() != null){
				empresaContactoDTO.setNombreCompletoArmado(empresaContacto.getApellidoPaterno()+" "+empresaContacto.getApellidoMaterno()+" "+empresaContacto.getNombre());	
			}else{
				empresaContactoDTO.setNombreCompletoArmado(empresaContacto.getApellidoPaterno()+" "+empresaContacto.getNombre());	
			}
			
			
			empresaContactoDTO.setCorreoElectronico(empresaContacto.getCorreoElectronico());
			empresaContactoDTO.setCargo(empresaContacto.getCargo());
			
			
			if(empresaContacto.getIdTipoContacto()!=null && empresaContacto.getIdTipoContacto().getIdMaestroColumna()!=null){
				MaestroColumnaDTO idTipoContacto = new MaestroColumnaDTO();
				idTipoContacto.setIdMaestroColumna(empresaContacto.getIdTipoContacto().getIdMaestroColumna());
				idTipoContacto.setDescripcion(empresaContacto.getIdTipoContacto().getDescripcion());
				empresaContactoDTO.setIdTipoContacto(idTipoContacto);
			}
	        
	        
	        if(empresaContacto.getTipoDocumentoIdentidad()!=null){
	        	
				MaestroColumnaDTO tipoDocumento = new MaestroColumnaDTO();
				tipoDocumento.setIdMaestroColumna(empresaContacto.getTipoDocumentoIdentidad().getIdMaestroColumna());
				tipoDocumento.setDescripcion(empresaContacto.getTipoDocumentoIdentidad().getDescripcion());
				empresaContactoDTO.setTipoDocumentoIdentidad(tipoDocumento);
			}
			
	        empresaContactoDTO.setNumeroDocIdentidad(empresaContacto.getNumeroDocIdentidad());
	        empresaContactoDTO.setEstado(empresaContacto.getEstado());
	        
	        
	        
	        if(empresaContacto.getTipoContacto() != null){
				MaestroColumnaDTO tipoContacto = new MaestroColumnaDTO();
				tipoContacto.setIdMaestroColumna(empresaContacto.getTipoContacto());
				empresaContactoDTO.setTipoContacto(tipoContacto);
			}
	        
	        if(contEmpresaContacto==1){
	        	empresaContactoDTO.setVigente(Constantes.ESTADO_VIGENTE);
	        }else{
	        	empresaContactoDTO.setVigente(Constantes.ESTADO_NO_VIGENTE);
	        }
	        
			listaEmpresaContactoDTO.add(empresaContactoDTO);
		}
		
		}catch(Exception ex){
			ex.printStackTrace();
		}
		
		return listaEmpresaContactoDTO;
		
	}	
	
public static MdiEmpresaContacto getMdiEmpresaContacto(EmpresaContactoDTO empresaContactoDTO){
	MdiEmpresaContacto mdiEmpresaContacto =new MdiEmpresaContacto();
	
	if(empresaContactoDTO!=null){
	
	mdiEmpresaContacto.setIdEmpresaContacto(empresaContactoDTO.getIdEmpresaContacto());
	mdiEmpresaContacto.setNombre(empresaContactoDTO.getNombre());
	mdiEmpresaContacto.setApellidoPaterno(empresaContactoDTO.getApellidoPaterno());
	mdiEmpresaContacto.setApellidoMaterno(empresaContactoDTO.getApellidoMaterno());
	mdiEmpresaContacto.setTelefonoPersonal(empresaContactoDTO.getTelefonoPersonal());
	mdiEmpresaContacto.setTelefonoContacto(empresaContactoDTO.getTelefonoContacto());
	mdiEmpresaContacto.setCorreoElectronico(empresaContactoDTO.getCorreoElectronico());
	mdiEmpresaContacto.setCargo(empresaContactoDTO.getCargo());
	mdiEmpresaContacto.setIdUnidadSupervisada(empresaContactoDTO.getIdUnidadSupervisada());	
	mdiEmpresaContacto.setPrincipal(empresaContactoDTO.getPrincipal());
	
	if(empresaContactoDTO.getTipoDocumentoIdentidad()!=null){
	MdiMaestroColumna tipoDocumento = new MdiMaestroColumna();
	tipoDocumento.setIdMaestroColumna(empresaContactoDTO.getTipoDocumentoIdentidad().getIdMaestroColumna());
	tipoDocumento.setDescripcion(empresaContactoDTO.getTipoDocumentoIdentidad().getDescripcion());
	mdiEmpresaContacto.setTipoDocumentoIdentidad(tipoDocumento);
	}
	
	mdiEmpresaContacto.setNumeroDocIdentidad(empresaContactoDTO.getNumeroDocIdentidad());
	
	if(empresaContactoDTO.getTipoContacto()!=null){
		mdiEmpresaContacto.setTipoContacto(empresaContactoDTO.getTipoContacto().getIdMaestroColumna());
	}
	
	if(empresaContactoDTO.getIdTipoContacto()!=null){
			MdiMaestroColumna idTipoContacto = new MdiMaestroColumna();
			idTipoContacto.setIdMaestroColumna(empresaContactoDTO.getIdTipoContacto().getIdMaestroColumna());
			idTipoContacto.setDescripcion(empresaContactoDTO.getIdTipoContacto().getDescripcion());
			mdiEmpresaContacto.setIdTipoContacto(idTipoContacto);
	}
	
	}
	
	return mdiEmpresaContacto;
	
}

public static EmpresaContactoDTO getDatosContactoDTO(MdiEmpresaContacto empresaContacto){
	EmpresaContactoDTO empresaContactoDTO = new EmpresaContactoDTO();	
	if(empresaContacto != null){	
		empresaContactoDTO.setIdEmpresaContacto(empresaContacto.getIdEmpresaContacto());
		empresaContactoDTO.setNombre(empresaContacto.getNombre());
		empresaContactoDTO.setApellidoPaterno(empresaContacto.getApellidoPaterno());
		empresaContactoDTO.setTelefonoPersonal(empresaContacto.getTelefonoPersonal());
		empresaContactoDTO.setTelefonoContacto(empresaContacto.getTelefonoContacto());
		empresaContactoDTO.setApellidoMaterno(empresaContacto.getApellidoMaterno());
		empresaContactoDTO.setNombreCompletoArmado(empresaContacto.getNombreCompleto());
		empresaContacto.setIdUnidadSupervisada(empresaContacto.getIdUnidadSupervisada());
		empresaContactoDTO.setCorreoElectronico(empresaContacto.getCorreoElectronico());
		empresaContactoDTO.setCargo(empresaContacto.getCargo());
		
		
		if(empresaContacto.getIdTipoContacto()!=null){
		MaestroColumnaDTO idTipoContacto = new MaestroColumnaDTO();
		idTipoContacto.setIdMaestroColumna(empresaContacto.getIdTipoContacto().getIdMaestroColumna());
		idTipoContacto.setDescripcion(empresaContacto.getIdTipoContacto().getDescripcion());
        empresaContactoDTO.setIdTipoContacto(idTipoContacto);
		}
		
		
		if(empresaContacto.getTipoDocumentoIdentidad()!=null){
			MaestroColumnaDTO tipoDocumento = new MaestroColumnaDTO();
			tipoDocumento.setIdMaestroColumna(empresaContacto.getTipoDocumentoIdentidad().getIdMaestroColumna());
			tipoDocumento.setDescripcion(empresaContacto.getTipoDocumentoIdentidad().getDescripcion());
			empresaContactoDTO.setTipoDocumentoIdentidad(tipoDocumento);
		}
		
		if(empresaContacto.getTipoContacto() != null){
			MaestroColumnaDTO tipoContacto = new MaestroColumnaDTO();
			tipoContacto.setIdMaestroColumna(empresaContacto.getTipoContacto());
			empresaContactoDTO.setTipoContacto(tipoContacto);
		}
		
		empresaContactoDTO.setNumeroDocIdentidad(empresaContacto.getNumeroDocIdentidad());
		
		empresaContactoDTO.setEstado(empresaContacto.getEstado());
	}
	return empresaContactoDTO;	
}
}
