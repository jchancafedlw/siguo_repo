$(function(){
	componenteSeccion.inicio();	
});

var componenteSeccion = (function(){
	//variables
	var idMenuCircular='';
	//methods
	function inicio(){
		componenteSeccion.botonRegresar();
		$('#tabsSecciones').tabs();
		
		$(window).load(function() {
			$("#liItems"+$('#idPrimerModulo').val()+" a").click();
		});	
	}
	
	function loadHtmlSeccion(idSeccion, ruta){		
		if(idSeccion!=null){	
			var cadena= '?idUnidadSupervisada='+$('#IdUnidadSupervisada').val();
			
			$("#tabsSecciones .tabsM").each(function() {
				  var idtabs=$(this).attr("id");
				  $('#'+idtabs).empty();
			});
			
			$(".dialogModal").remove();
			
			$('#tab'+idSeccion).load(ruta+cadena);
			$('#tabsSecciones .ui-state-focus').removeClass('ui-state-focus');
			$('#liTabs'+idSeccion+' a').addClass('ui-state-focus');
		}
	}	

	function displaySection(idSeccion) {
			$('#tab'+idSeccion).show('blind');
	}
	
	function obtenerSecciones(idCircular, idModulo, idUnidadSupervisada){
		$.ajax({
            url:baseURL + "pages/unidadSupervisada/seccion", 
            type:'post',
            async:false,
            data:{
            	idUnidadSupervisada:idUnidadSupervisada,
            	idModulo:idModulo
            },
            success:function(data){  
            	$('#idPrimerSeccion').val(data.idPrimerSeccion);
            	if(data.listaSeccion!=null){
            		var html="<ul>";
            		var html_="";  
            		$('#tabsSecciones').tabs('destroy');
            		$.each(data.listaSeccion, function (i, item) {
            			if($('#tipo').val()=='IN'){
            				if(i==0){
            					html+="<li id='liTabs"+item.idSeccion+"'><a href='#tab"+item.idSeccion+"' onClick='componenteSeccion.loadHtmlSeccion(\""+item.idSeccion+"\",\""+item.ruta+"\")' >"+item.descripcion+"</a></li>";
            				} else {
            					html+="<li class='disabled' id='liTabs"+item.idSeccion+"'><a href='#tab"+item.idSeccion+"' onClick='componenteSeccion.loadHtmlSeccion(\""+item.idSeccion+"\",\""+item.ruta+"\")' >"+item.descripcion+"</a></li>";
            				}
            			} else {
            				html+="<li id='liTabs"+item.idSeccion+"'><a href='#tab"+item.idSeccion+"' onClick='componenteSeccion.loadHtmlSeccion(\""+item.idSeccion+"\",\""+item.ruta+"\")' >"+item.descripcion+"</a></li>";
            			}            			
            			html_+="<div id='tab"+item.idSeccion+"' class='tabsM'></div>";
        			});
            		html+="</ul>" + html_; 
            		$('#tabsSecciones').html(html);
            		$('#tabsSecciones').tabs();
            		$('#'+idMenuCircular).removeAttr('class');
            		$('#'+idCircular).attr('class', 'active');
            		idMenuCircular=idCircular;             		
            	}       
            }
		});	
		
		if($('#idPrimerSeccion').val()!=null){
			var tabs=('#liTabs'+$('#idPrimerSeccion').val()+' a');
			$(tabs).click();
		}
	}
	
	function botonRegresar(){
		$("#btnRegresar").click(function(){
			
			$.ajax({
				url:baseURL + "pages/unidadSupervisada/limpiarSesion", 
	            type:'post',
	            async:false,
	            data:{},
	            success:function(data){ 
	            	var URL = baseURL + "pages/unidadSupervisada";
	            	redir(URL);
	            }	
			});	
		});
	}
	return {	
		inicio:inicio,
		obtenerSecciones:obtenerSecciones,
		loadHtmlSeccion:loadHtmlSeccion,
		botonRegresar:botonRegresar
	};
})();
