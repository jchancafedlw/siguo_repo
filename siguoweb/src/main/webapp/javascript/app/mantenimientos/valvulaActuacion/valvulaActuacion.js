var correlativoVA=0;
var valvulaActuacionView = (function(){ 
	 var path="pages/valvulaActuacion";
	 
	 function inicioValvulaActuacion(){
		valvulaActuacionView.procesarGridValvulaActuacion();
		
		$('#btnNuevaValvulaDlg').click(function() {
			valvulaActuacionView.abrirValvulaAccion('insertar', null);
		});
	 }
	 
	 function procesarGridValvulaActuacion(){	
			// Listar Valvula Actuacion
		 	var nombres = ['hIdValvula', 'hEstado', 'V&aacute;lvula N°','Marca', 'Modelo', 'Ubicaci&oacute;n', 'Manual Local', 'Manual Remoto', 'Autom&aacute;tico', 'EstadosSistemas','Ubicaci&oacute;n Pulsadores', 'hIdSistema','Sistema Activaci&oacute;n'];
		    var columnas = [
		        { name : "idValvulaActuacion", width : 20, sortable : false, hidden:true, align : "left" },
				{ name : "estado", width : 20, sortable : false, hidden:true, align : "left" },
				{ name : "contador", width : 60, sortable : false, align : "center" },
				{ name : "marca", width : 100, sortable : false, align : "left" },
				{ name : "modelo", width : 100, sortable : false, align : "left" },
				{ name : "ubicacion", width : 210, sortable : false, align : "left" },
				{ name : "manualTipoApertura", width : 63, sortable : false, align : "center" },
				{ name : "remotoTipoApertura", width : 63, sortable : false, align : "center" },
				{ name : "automaticoTipoApertura", width : 80, sortable : false, align : "center" },
				{ name : "estadosSistemas", width: 10, sortable : false, hidden:true, align : "left"},
				{ name : "ubicacionPulsadores", width : 210, sortable : false, align : "left" },
				{ name : "idSistemaActivacion", width : 20, sortable : false, hidden:true, align : "left" },
				{ name : "descripcionSistemaActivacion", width : 50, sortable : false, hidden:true, align : "left" }
		    ];
		    
		    var nombreGrid="ValvulaActuacion";
		    var url = baseURL +"pages/valvulaActuacion/listarValvulaActuacion"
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
	            	idUnidadSupervisada: $('#idUnidadSupervisadaValvulaActuacion').val()
	            },
	            hidegrid: false,
	            rowNum: 5,
	            mtype:'POST',
	            pager: "#paginacion"+nombreGrid,
	            emptyrecords: "No se encontraron resultados",
	            recordtext: "{0} - {1}",
	            loadtext: "Cargando",
	            colNames: nombres,
	            colModel: columnas,
	            height: "auto",
	            viewrecords: true,
	            caption: "Listado de V&aacute;lvulas de actuaci&oacute;n",
	            jsonReader: { root: "filas", page: "pagina", total: "total", records: "registros", repeatitems: false, id: "idValvulaAccion" },
	            onSelectRow: function(rowid, status) {
	                //grid.resetSelection();
	            },
	            onRightClickRow: function(rowid, iRow, iCol, e) {
	                $('#linkConsultarValvulaActuacion').attr('onClick', 'valvulaActuacionView.abrirValvulaAccion("consultar","'+rowid+'")');
	                $('#linkEditarValvulaActuacion').attr('onClick', 'valvulaActuacionView.abrirValvulaAccion("modificar","'+rowid +'")');
	                $('#linkEliminarValvulaActuacion').attr('onClick', 'valvulaActuacionView.validarActualizarValvulaAccion("eliminar","'+rowid+'")');
	                
	                if($('#divEnlaceTagConsultarValvulaActuacion input').html()!=null){
	                    $('#contextMenuValvulaActuacion li a[value="CO-VALVULAACTUACION"]').html($('#divEnlaceTagConsultarValvulaActuacion').html());
	                } else {  
	                    $('#contextMenuValvulaActuacion li a[value="CO-VALVULAACTUACION"]').remove();
	                }
	                
	                if($('#divEnlaceTagEditarValvulaActuacion input').html()!=null){
	                    $('#contextMenuValvulaActuacion li a[value="MO-VALVULAACTUACION"]').html($('#divEnlaceTagEditarValvulaActuacion').html());
	                } else {  
	                    $('#contextMenuValvulaActuacion li a[value="MO-VALVULAACTUACION"]').remove();
	                }
	                
	                if($('#divEnlaceTagEliminarValvulaActuacion input').html()!=null){
	                    $('#contextMenuValvulaActuacion li a[value="EL-VALVULAACTUACION"]').html($('#divEnlaceTagEliminarValvulaActuacion').html());
	                } else {  
	                    $('#contextMenuValvulaActuacion li a[value="EL-VALVULAACTUACION"]').remove();
	                }
	            },
	            loadComplete: function(data){
	            	 correlativoVA=data.registros+1;
	            	$('#contextMenuValvulaActuacion').parent().css('opacity',1);
	            	$('#contextMenuValvulaActuacion').parent().remove();
	            	if($('#tipo').val()!='CO'){	            		
	            		$('#divContextMenuValvulaActuacion').html("<ul id='contextMenuValvulaActuacion'>"
	                		+"<li><a value='CO-VALVULAACTUACION'></a></li>"	                		
	            			+"<li><a value='MO-VALVULAACTUACION'></a></li>"
	            			+"<li><a value='EL-VALVULAACTUACION'></a></li>"
	                    + "</ul>");
	            	} else {
	            		$('#divContextMenuValvulaActuacion').html("<ul id='contextMenuValvulaActuacion'>"
	            				+"<li><a value='CO-VALVULAACTUACION'></a></li>"	
		                + "</ul>");
	            	}
	                $('#contextMenuValvulaActuacion').puicontextmenu({
	                    target: $('#grid'+nombreGrid)
	                });
	            }            
	        }); 
	        
	        jQuery('#gridValvulaActuacion').jqGrid('setGroupHeaders', {
	        	useColSpanStyle: false, 
	          	groupHeaders:[
	          	    {startColumnName: 'contador', numberOfColumns: 4, titleText: ''},
	          		{startColumnName: 'manualTipoApertura', numberOfColumns: 3, titleText: 'Sistema De Apertura de V&aacute;lvula Actuaci&oacute;n'}
	          	]
	        
	        });

	        $('.jqg-second-row-header th').each(function(){
	            $(this).removeClass("ui-state-default")
	      			 $(this).addClass("ui-jqgrid-titlebar");
	      		 }); 
		}	
		 
		function validarActualizarValvulaAccion (accion, rowid){
			var row=$('#gridValvulaActuacion').jqGrid("getRowData",rowid);
			$.ajax({
				url: baseURL + path +"/verificarEliminarValvulaActuacion",
		        type:'post',
		        async:false,
		        data:{
		        	IdvalvulaAccion:row.idValvulaActuacion
		        },
		        beforeSend:muestraLoading,
		        success:function(data){
		            ocultaLoading();
		            if(accion=='eliminar'){
			            if(data.resultado=="SUCCESS"){
			            	confirmer.open(constant.preguntaConfirmacion.remove,"valvulaActuacionView.procesarActualizarValvulaAccion('"+rowid+"')");
			            } else {
			            	confirmer.open("El registro tiene detalles asociados. " + constant.preguntaConfirmacion.remove,"valvulaActuacionView.procesarActualizarValvulaAccion('"+rowid+"')");
			            }
		            }
		        },
		        error:errorAjax
		    });  
		}
		
		function procesarActualizarValvulaAccion(rowid){
			var row=$('#gridValvulaActuacion').jqGrid("getRowData",rowid);
			$.ajax({
				url: baseURL + path +"/eliminarValvulaActuacion",
		        type:'post',
		        async:false,
		        data:{
		        	IdvalvulaAccion:row.idValvulaActuacion
		        },
		        beforeSend:muestraLoading,
		        success:function(data){
		            ocultaLoading();
		            if(data.resultado=="SUCCESS"){
		                mensajeGrowl("success", data.mensaje, "");
		                valvulaActuacionView.procesarGridValvulaActuacion();
		            } else {
		                mensajeGrowl("error", data.mensaje, "");
		            }
		        },
		        error:errorAjax
		    });  
		} 
		 
		function abrirValvulaAccion (accion, rowid){		
			switch (accion){
		        case 'insertar' :
		            title="Nuevo Valvula Actuación";break;
		        case 'modificar' :
		            title="Editar Valvula Actuación";break;
		        case 'consultar' :
		            title="Consultar Valvula Actuación";break;
		            $('#formMantValvulaActuacion input, #formMantValvulaActuacion select,#formMantValvulaActuacion textarea').attr('readonly', true);		            
		        default :
		            title="";break;
			}
			var contador=null;
			var idValvulaActuacion=null;
			if(rowid!=null && accion!='insertar'){
				var row=$('#gridValvulaActuacion').jqGrid("getRowData",rowid);
				idValvulaActuacion=row.idValvulaActuacion;	
				contador=row.contador;
			}
						
	        $.ajax({
	            url:baseURL + "pages/valvulaActuacion/abrirMantenimientoValvulaAccion",
	            type:'GET',
	            async:false,
	            data:{
	            	accion: accion,
	            	idValvulaActuacion: idValvulaActuacion,
	            	contador: contador
	            },
	            beforeSend:loading.open,
	            success:function(data){
	                loading.close();
	                $("#dialogDetalleValvulaActuacion").html(data);
	                $("#dialogDetalleValvulaActuacion").dialog({
	                    resizable: false,
	                    draggable: true,
	                    autoOpen: true,
	                    height:"auto",
	                    width: "1000",
	                    position: ['center', 'top+60'],
	                    modal: true,
	                    dialogClass: 'dialogModal',
	                    title: title,
	                    close: function(event, ui) {
	        				$(this).empty();
	        			}
	                });
	                if(accion=='consultar'){
	                	$("#formMantValvulaActuacion :input").prop("disabled", true);
	                } else {
	                	$("#formMantValvulaActuacion :input").prop("disabled", false);
	                	$('#txtValvulaVA').prop("disabled", true);
	                }
	            },
	            error:errorAjax
	        }); 
		} 
		
	return {
		inicioValvulaActuacion: inicioValvulaActuacion,
		procesarGridValvulaActuacion: procesarGridValvulaActuacion,
		abrirValvulaAccion: abrirValvulaAccion,
		validarActualizarValvulaAccion:validarActualizarValvulaAccion,
		procesarActualizarValvulaAccion: procesarActualizarValvulaAccion
	};		
})();
$(function(){	
	confirmer.start();
	boton.closeDialog();
	valvulaActuacionView.inicioValvulaActuacion();
});