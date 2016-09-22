var numRociador=0;
var tipoUbicacion='';
var cuarto = 'CUARTO DE BOMBAS CONTRA INCENDIO';
var envasado = 'PLATAFORMA DE ENVASADO';
var mantenimientoRociadores = {
	procesamientoRociadores : function(nombreGrid) {
		var nombres = 	['Ubicación','idUbicación','Codigo','Cantidad','Marca','Color de Bulbo','idColor','Temperatura (°C)','Factor K','idRociador'];
		var columnas =  [
		                 {name : "idTipoUbicacionRociador.descripcion",width : 150,sortable : false,hidden: false,align : "left"},
		                 {name : "idTipoUbicacionRociador.idMaestroColumna",width : 150,sortable : false,hidden: true,align : "center"},
		                 {name : "idTipoUbicacionRociador.codigo",width : 10,sortable : false,hidden: true,align : "center"},
			             {name : "cantidad",width : 150,sortable : false,hidden: false,align : "center"},
			             {name : "marca", width : 150,sortable : false,hidden: false,align : "left"},
			             {name : "idColorBulbo.descripcion",width : 150,sortable : false,hidden: false,align : "center"},
		                 {name : "idColorBulbo.idMaestroColumna",width : 150,sortable : false,hidden: true,align : "center"},
			             {name : "temperatura", width : 150,sortable : false,hidden: false,align : "center"  ,formatter:"formatoTemperatura" },
			             {name : "factorK", width : 150,sortable : false,hidden: false,align : "center",formatter:"formatoFactork" },
			             {name : "idRociador",width : 150,sortable : false,hidden: true,align : "center"}
			             ];
		
		var url = "/siguoweb/pages/rociadores/listarRociadores";
		var nombreGrid = "Rociadores";
		$("#gridContenedor"+nombreGrid).html("");
        var grid = $("<table>", {
            "id": "grid"+nombreGrid
        });
        var pager = $("<div>", {
            "id": "paginacion"+nombreGrid
        });
        $("#gridContenedor"+nombreGrid).append(grid).append(pager);
        
		grid.jqGrid({
			 url: url,
	            datatype: "json",
	            postData: {  
	            	idUnidadSupervisada: $('#idUnidadSupervisada').val()
	            },
	            hidegrid: false,
	            rowNum: 5,
	            mtype:'GET',
	            pager: "#paginacion"+nombreGrid,
	            emptyrecords: "No se encontraron resultados",
	            recordtext: "{0} - {1}",
	            loadtext: "Cargando",
	            colNames: nombres,
	            colModel: columnas,
	            height: "auto",
	            viewrecords: true,
	            caption: "Listado de Rociadores",
	            jsonReader: {
	                root: "filas",
	                page: "pagina",
	                total: "total",
	                records: "registros",
	                repeatitems: false,
	                id: "idRociador",
	             
	            },
	            
	            onSelectRow: function(rowid, status) {
	                grid.resetSelection();
	             
	             },
	             
	             onRightClickRow : function(rowid){
	            	 $('#linkVerRociador').attr('onClick', 'mantenimientoRociadores.abrirMantenimientoRociador("consultar","'+rowid +'","gridRociadores")');
	                 $('#linkEditarRociador').attr('onClick', 'mantenimientoRociadores.abrirMantenimientoRociador("modificar","'+rowid +'","gridRociadores")');
	                 $('#linkEliminarRociador').attr('onClick', 'mantenimientoRociadores.validarEliminarRociador("' + rowid + '","grid'+ nombreGrid +'")');
	                
	                 if($('#divEnlaceTagVerRociador input').html()!=null){
	                     $('#contextMenuRociador li a[value="CO-ROCIADOR"]').html($('#divEnlaceTagVerRociador').html());
	                 } else {  
	                     $('#contextMenuRociador li a[value="CO-ROCIADOR"]').remove();
	                 }
	                 
	                 if($('#divEnlaceTagEditarRociador input').html()!=null){
	                     $('#contextMenuRociador li a[value="MO-ROCIADOR"]').html($('#divEnlaceTagEditarRociador').html());
	                 } else {  
	                     $('#contextMenuRociador li a[value="MO-ROCIADOR"]').remove();
	                 }
	                 
	                 if($('#divEnlaceTagEliminarRociador input').html()!=null){
	                     $('#contextMenuRociador li a[value="EL-ROCIADOR"]').html($('#divEnlaceTagEliminarRociador').html());
	                 } else {  
	                     $('#contextMenuRociador li a[value="EL-ROCIADOR"]').remove();
	                 }
	    		},
	    		
	    		loadComplete: function(data){
	    			
	            	$('#contextMenuRociador').parent().css('opacity',1);
	            	$('#contextMenuRociador').parent().remove();
	            	if($('#tipo').val()!='CO'){	
	            	$('#divContextMenuRociador').html("<ul id='contextMenuRociador'>"
	                  		+"<li> <a value='CO-ROCIADOR'></a></li>"
	              			+"<li> <a value='MO-ROCIADOR'></a></li>"
	              			+"<li> <a value='EL-ROCIADOR'></a></li>"
	                      + "</ul>");
	            	}else{
	            		$('#divContextMenuRociador').html("<ul id='contextMenuRociador'>"
		                  		+"<li> <a value='CO-ROCIADOR'></a></li>"
		                      + "</ul>");
	            	}
	                  $('#contextMenuRociador').puicontextmenu({
	                      target: $('#gridRociadores')
	                  });
	                  /*if(data.numeroRociador==2){
	                	  numRociador = 2;
	                  }*/
	                  tipoUbicacion = data.rociador;
	                  numRociador= data.numeroRociador;
	    		}
		});
	},
	abrirMantenimientoRociador : function(accion, rowid, idGrid) {
		switch (accion){
        case 'insertar' :
            title="Nuevo Ubicación y Cantidad de Rociadores";break;
        case 'modificar' :
            title="Editar Ubicación y Cantidad de Rociadores";break;
        case 'consultar' :
            title="Consultar Ubicación y Cantidad de Rociadores";
            break;
        default :
            title="";break;
		}
		var row=$('#'+idGrid).jqGrid("getRowData",rowid);
		$.ajax({ 
       	 	url:baseURL + "pages/rociadores/mantenimientoRociadores",
            type:'POST',
            async:false,
            beforeSend:loading.open,
            data:{
           	 accion: accion,
           	 idRociador :row.idRociador,
           	 cantidad: row.cantidad,
           	 marca: row.marca,
           	 factorK: row.factorK,
           	 temperatura: row.temperatura,       
           	 'idUnidadSupervisada.idUnidadSupervisada':$('#idUnidadSupervisada').val(),
           	'idTipoUbicacionRociador.idMaestroColumna':row['idTipoUbicacionRociador.idMaestroColumna'],
           	'idTipoUbicacionRociador.codigo':row['idTipoUbicacionRociador.codigo'], 
           	'idColorBulbo.idMaestroColumna': row['idColorBulbo.idMaestroColumna'],
        	},
           beforeSend:loading.open,
            success:function(data){
           	 loading.close();
           	 $("#dialogMantenimientoRociadores").html(data);
           	 $("#dialogMantenimientoRociadores").dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "auto",
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: title,
                    closeText: "Cerrar",
                    close: function(event, ui) {
                        $(this).empty();
                    }
                });
           	 
           	if( accion == 'insertar'){
          		 
           		if( tipoUbicacion == cuarto){
           			$('#idUbicacion1').attr('style','display:none');
           			mantenimientoRociadores.invalidaUbicacion1();
           			$('input:radio[name="radios1"]:checked').prop('checked', false);
           			//$('#radios2').attr('style','display:none');
                }else if( tipoUbicacion == envasado){
                	$('#idUbicacion2').attr('style','display:none');
                	mantenimientoRociadores.invalidaUbicacion2();
                	$('input:radio[name="radios2"]:checked').prop('checked', false);
                	//$('#radios1').attr('style','display:none'); 
                }
           	 }
           	 if( accion == 'consultar'){
           		 $('#formularioRociador input , #formularioRociador div select').attr('disabled', true);
                 $('#btnGuardarRociador').attr('style','display:none');
                 mantenimientoRociadores.ocultarUbicacion(row);
             }
           	 if(accion == 'modificar'){
           		mantenimientoRociadores.ocultarUbicacion(row);
           		//$('#radios1').attr('style','display:none');
           	 }
           	inicioMantRociador();
            },
            error:errorAjax
       });
	},
	
	invalidaUbicacion1 :function(){
		 $('#idCantidad1').attr('validate',"");
		 $('#idMarca1').attr('validate',"");
		 $('#idColorBulbo1').attr('validate',"");
		 $('#idTemperatura1').attr('validate',"");
		 $('#idFactork1').attr('validate',"");
	},

	 invalidaUbicacion2 :function(){
		 $('#idCantidad2').attr('validate',"");
		 $('#idMarca2').attr('validate',"");
		 $('#idColorBulbo2').attr('validate',"");
		 $('#idTemperatura2').attr('validate',"");
		 $('#idFactork2').attr('validate',"");
	},

	
	ocultarUbicacion : function(row){
		if(row['idTipoUbicacionRociador.descripcion'] == cuarto){
        	$('#idUbicacion2').attr('style','display:none');
        }else{
        	$('#idUbicacion1').attr('style','display:none');
        	//$('#radios1').attr('style','display:none');
        }
	},
	
	validarEliminarRociador: function(rowid, idGrid){
    	confirmer.open(constant.preguntaConfirmacion.remove, "mantenimientoRociadores.procesarEliminarRociador('"+rowid+"',"+idGrid+")");
    	
	},
    procesarEliminarRociador: function(rowid, idGrid){
		$.ajax({
			url: baseURL + "pages/rociadores/eliminarRociador",
			type: 'post',
			async:false,
			data:{
				idRociador : rowid
			},
			beforeSend:muestraLoading,
			success:function(data){
				ocultaLoading();
				if( data.resultado=="SUCCESS"){
					//numRociador--;
					mensajeGrowl("success", data.mensaje, "");
					mantenimientoRociadores.procesamientoRociadores();
				}else{
					mensajeGrowl("error", data.mensaje, "");
				}
			},
			error:errorAjax
		});
	}
	
};


jQuery.extend($.fn.fmatter, { 
	  formatoTemperatura: function(cellvalue, options, rowdata) {
  		var html="";		
  		var temp=rowdata.temperatura+"";
  		
  		if(temp.indexOf('.')!=-1){
  			if(factor.split(".")[1].length < 2){    
  				if( isNaN( parseFloat( temp ) ) ) return;
  				temp = parseFloat(temp).toFixed(2);
  		    }  
  		} 
  		else if (temp.indexOf('.')==-1 && temp.length!=0){
  			if(temp=='null'){
  				temp="";
  			}else{
  				temp = temp+'.00';
  			}

  		}
  		if(temp!=null){
  			html=temp;
  		}
  		return html; 
      },
    formatoFactork: function(cellvalue, options, rowdata) {
    		var html="";		
    		var factor=rowdata.factorK+"";
    		if(factor.indexOf('.')!=-1){
    			if(factor.split(".")[1].length < 2){    
    				if( isNakN( parseFloat( factor ) ) ) return;
    				factor = parseFloat(factor).toFixed(2);
    		    }  
    		} 
    		else if (factor.indexOf('.')==-1 && factor.length!=0){ 
    			if(factor=='null'){
    				factor="";
      			}else{
      				factor = factor+'.00';
      			}
    		}
    		if(factor!=null){
    			html=factor;
    		}
    		return html; 
        }

});   

$(function(){
	$('#btnNuevoRociador').click(function(){
		mantenimientoRociadores.procesamientoRociadores();
		if(numRociador>=2){
			mensajeGrowl("warn", "Solo puede ingresar 2 Ubicaciones de Rociadores","");
		}else{
			mantenimientoRociadores.abrirMantenimientoRociador('insertar',"",'Rociadores');
		}
		
	});
	confirmer.start();
	boton.closeDialog();
	mantenimientoRociadores.procesamientoRociadores();
});
