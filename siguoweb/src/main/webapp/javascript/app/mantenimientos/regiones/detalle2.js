//var baseURL="/siguoweb/";

$(function(){	
//	$("#chkActivo").puicheckbox();
	btnRegresar();
	botonDetalleDireccionRegion();
});
function btnRegresar(){
	$("#btnBusquedaRegion").click(function(){
		redir(baseURL  + "pages/mantenimiento/region/list2");
	});
}

function botonDetalleDireccionRegion(){
//	$( "#detalleDirRegion" ).button({
//		icons: {
//		primary: "ui-icon-arrow-4-diag"
//		},
//		text: false
//	});
		
	$('#detalleDirRegion').click(function(){
		//var options = {};	
		//options = { percent: 0 };		
		$( ".oculto" ).toggle("slow");//"scale", options, 500 );
		return false;
	});	
}