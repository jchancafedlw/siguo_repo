//var baseURL="/unidadOperativa/";
//var eliminarPlaca;

var cdeUnidadSupervisada = ( function(){
	//variables
	var path ="pages/unidadSupervisada";
	//methods
	function isEmpresaValida(){
		$data = {};
		$.post(baseURL + path + "/isEmpresaValida", $data, function(data) {
			if (data.resultado === 0) {					
				$("#menuCircular li").each(function(index){
					if(index==1){ //corregir esto
						$(this).removeClass("disabled");
					}else if(index>1){
						$(this).addClass("disabled");
					}						
				});
			}else{
				$("#menuCircular li").each(function(index){
					if(index>=1){
						$(this).addClass("disabled");
					}
				});
			}
		}); 
	}
	function isUnidadValida(){
		$("#menuCircular li").each(function(index){
			if(index>1){ //corregir esto
				$(this).removeClass("disabled");
			}
		});
	}
	function botonRegresar(){
		$("#btnRegresar").click(function(){
			var URL = baseURL + path;
			redir(URL);
		});
	}
	return {	
		isEmpresaValida: isEmpresaValida,
		isUnidadValida: isUnidadValida,
		botonRegresar: botonRegresar
	};
})();

$(function(){
	cdeUnidadSupervisada.botonRegresar();
//	$("#menuCircular").circularTab(); //preparar los tabs circulares
//	$("#menuCircular li").click(function() {							
//		var idPanel = $(this).attr("data-step");
//		var ancho = $("#"+idPanel).width();
//		$(".panelUnidadSupervisada .ui-jqgrid-btable:not(.tbHistorico)").setGridWidth(ancho*0.95);					
//	});		
	$('.panelUnidadSupervisada').puipanel();
	$("#menuCircular li").click(function() {
		if(!$(this).hasClass("disabled")){
			$('#menuCircular_steps li').removeClass('active');
			$(this).addClass('active');
			var idPanel = $(this).attr('data-step');
			$(".panelUnidadSupervisada").hide();
			$("#"+idPanel).show();			
			var idPanel = $(this).attr("data-step");
			var ancho = $("#"+idPanel).width();
			$(".panelUnidadSupervisada .ui-jqgrid-btable:not(.tbHistorico)").setGridWidth(ancho*0.95);
		}							
	});	
	$(".moduloDetalle input").attr('disabled','disabled');
	$(".moduloDetalle select").attr('disabled','disabled');	
});
