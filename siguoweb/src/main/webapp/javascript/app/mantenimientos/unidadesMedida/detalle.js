//var baseURL="/siguoweb/";

$(function(){	
//	$("#chkActivo").puicheckbox();
	btnRegresar();
});
function btnRegresar(){
	$("#btnBusquedaUnidadMedida").click(function(){
		redir(baseURL  + "pages/mantenimiento/unidadMedida/list");
	});
}