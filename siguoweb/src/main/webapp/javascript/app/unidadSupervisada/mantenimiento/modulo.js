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
			
			/*sino encuentra ocurrencia para disabled*/
			if($('#liTabs'+idSeccion).attr("class").indexOf('disabled')==-1){
				$('#tab'+idSeccion).load(ruta+cadena);
				$('#tabsSecciones .ui-state-focus').removeClass('ui-state-focus');
				$('#liTabs'+idSeccion+' a').addClass('ui-state-focus');
			 }
			
		}
	}	

	function displaySection(idSeccion) {
			$('#tab'+idSeccion).show('blind');
	}
	
	function obtenerSecciones(idCircular, idModulo, idUnidadSupervisada){
		var verificar=true; 
		if($('#idPrimerModulo').val()!=idModulo && $('#tipo').val()=='IN'){
			verificar=false; 
		}
		if(verificar){
		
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
            		var j=0;
            		var arr = [];
            		$.each(data.listaSeccion, function (i, item) {
            			if($('#tipo').val()=='IN'){
            				if(i==0){
            					html+="<li id='liTabs"+item.idSeccion+"'><a href='#tab"+item.idSeccion+"' onClick='componenteSeccion.loadHtmlSeccion(\""+item.idSeccion+"\",\""+item.ruta+"\")' >"+item.descripcion+"</a></li>";
            				} else {
            					html+="<li class='disabled' id='liTabs"+item.idSeccion+"'><a href='#tab"+item.idSeccion+"' onClick='componenteSeccion.loadHtmlSeccion(\""+item.idSeccion+"\",\""+item.ruta+"\")' >"+item.descripcion+"</a></li>";
            					arr[j]="liTabs"+item.idSeccion;
            					j++;
            				}
            			} else {
            				html+="<li id='liTabs"+item.idSeccion+"'><a href='#tab"+item.idSeccion+"' onClick='componenteSeccion.loadHtmlSeccion(\""+item.idSeccion+"\",\""+item.ruta+"\")' >"+item.descripcion+"</a></li>";
            				
            			}            			
            			html_+="<div id='tab"+item.idSeccion+"' class='tabsM'></div>";
        			});
            		html+="</ul>" + html_; 
            		
            		$('#tabsSecciones').html(html);
            		$('#tabsSecciones').tabs();
            		for(var k=0;k<arr.length;k++){           			
            			$("#"+arr[k]+" a").prop( "disabled", true ); //Disable
            			$("#"+arr[k]+" a").addClass("estiloSeccionBloqueada"); //Disable
            		}
            		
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
