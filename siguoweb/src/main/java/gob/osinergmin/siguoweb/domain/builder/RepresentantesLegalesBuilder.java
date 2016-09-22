package gob.osinergmin.siguoweb.domain.builder;

import gob.osinergmin.mdicommon.domain.dto.BalonesGLPDTO;
import gob.osinergmin.mdicommon.domain.dto.EmpresaContactoDTO;
import gob.osinergmin.mdicommon.domain.dto.MaestroColumnaDTO;
import gob.osinergmin.mdicommon.domain.dto.ProductoDTO;
import gob.osinergmin.mdicommon.domain.dto.UnidadSupervisadaDTO;
import gob.osinergmin.siguoweb.domain.MdiEmpresaContacto;
import gob.osinergmin.siguoweb.domain.MdiProducto;
import gob.osinergmin.siguoweb.domain.MdiUnidadSupervisada;
import gob.osinergmin.siguoweb.domain.PghBalon;

import java.util.ArrayList;
import java.util.List;


public class RepresentantesLegalesBuilder {

	
public static List<EmpresaContactoDTO> getListEmpresaContactoDTO (List<MdiEmpresaContacto> listaEmpContacto){
		List<EmpresaContactoDTO> listaEmpresaContactoDTO = new ArrayList<EmpresaContactoDTO>();
		try{
		for(MdiEmpresaContacto empresaContacto :  listaEmpContacto){
			EmpresaContactoDTO  empresaContactoDTO = new EmpresaContactoDTO();
			empresaContactoDTO.setIdEmpresaContacto(empresaContacto.getIdEmpresaContacto());
		//	empresaContactoDTO.setNumeroDocIdentidad(empresaContacto.getNumeroDocIdentidad());
			empresaContactoDTO.setNombre(empresaContacto.getNombre());
			empresaContactoDTO.setApellidoPaterno(empresaContacto.getApellidoPaterno());
			empresaContactoDTO.setApellidoMaterno(empresaContacto.getApellidoMaterno());
			empresaContactoDTO.setTelefonoPersonal(empresaContacto.getTelefonoPersonal());
			empresaContactoDTO.setTelefonoContacto(empresaContacto.getTelefonoContacto());			
			empresaContactoDTO.setNombreCompletoArmado(empresaContacto.getApellidoPaterno()+" "+empresaContacto.getApellidoMaterno()+" "+empresaContacto.getNombre());
			empresaContactoDTO.setCorreoElectronico(empresaContacto.getCorreoElectronico());
			empresaContactoDTO.setCargo(empresaContacto.getCargo());
		/*	empresaContactoDTO.setTelefonoVivienda(empresaContacto.getTelefonoVivienda());
			empresaContactoDTO.setIdTipoDireccionEmpresa(empresaContacto.getIdTipoDireccionEmpresa());
			empresaContactoDTO.setPrincipal(String.valueOf(empresaContacto.getPrincipal()));
			empresaContactoDTO.setTelefono(String.valueOf(empresaContacto.getTelefono()));*/
			
			listaEmpresaContactoDTO.add(empresaContactoDTO);
		}
		
		}catch(Exception ex){
			ex.printStackTrace();
		}
		
		return listaEmpresaContactoDTO;
		
	}	
	
public static MdiEmpresaContacto getMdiEmpresaContacto(EmpresaContactoDTO empresaContactoDTO){
	MdiEmpresaContacto mdiEmpresaContacto =new MdiEmpresaContacto();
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
	
	
	return mdiEmpresaContacto;
	
}

public static EmpresaContactoDTO getDatosContactoDTO(MdiEmpresaContacto empresaContacto){
	EmpresaContactoDTO empresaContactoDTO = new EmpresaContactoDTO();
		empresaContactoDTO.setIdEmpresaContacto(empresaContacto.getIdEmpresaContacto());
		empresaContactoDTO.setNombre(empresaContacto.getNombre());
		empresaContactoDTO.setApellidoPaterno(empresaContacto.getApellidoPaterno());
		empresaContactoDTO.setTelefonoPersonal(empresaContacto.getTelefonoPersonal());
		empresaContactoDTO.setTelefonoContacto(empresaContacto.getTelefonoContacto());
		empresaContactoDTO.setApellidoMaterno(empresaContacto.getApellidoMaterno());
		//empresaContactoDTO.setNombreCompletoArmado(empresaContacto.getApellidoPaterno()+" "+empresaContacto.getApellidoMaterno()+" "+empresaContacto.getNombre());
		empresaContactoDTO.setNombreCompletoArmado(empresaContacto.getNombreCompleto());
		empresaContacto.setIdUnidadSupervisada(empresaContacto.getIdUnidadSupervisada());
		empresaContactoDTO.setCorreoElectronico(empresaContacto.getCorreoElectronico());
		empresaContactoDTO.setCargo(empresaContacto.getCargo());
		
	
	return empresaContactoDTO;	
}
}
