/**
* Resumen                        
* Objeto                 : mntDatosContacto.js
* Descripción            : JavaScript que maneja las acciones en el mantenimiento de Datos de Contacto.
* Fecha de Creación      : 13/08/2016.
* PR de Creación         : OSINE_SFS-598.
* Autor                  : Daniel Cuse.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/
		
var mantenimientoDatosContactos = {
		procesarGridDatosContactos : function(nombreGrid) {
	    var nombres = ['idEmpresaContacto','tipoContacto','Nombre','ApPaterno','ApMaterno','Nombres y Apellidos','Cargo','Tel&eacute;fono','Correo Electr&oacute;nico'];
		var columnas = [
		                {name : "idEmpresaContacto",width : 150,sortable : false,hidden: true,align : "center"},
		                {name : "tipoContacto.idMaestroColumna",width : 150,sortable : false,hidden: true,align : "center"},
		                {name : "nombre",width : 150,sortable : false,hidden: true,align : "center"},
		                {name : "apellidoPaterno",width : 150,sortable : false,hidden: true,align : "center"},
		                {name : "apellidoMaterno",width : 150,sortable : false,hidden: true,align : "center"},
		                {name : "nombreCompletoArmado",width : 150,sortable : false,hidden: false,align : "left"},
			            {name : "cargo",width : 150,sortable : false,hidden: false,align : "left" },
		                {name : "telefonoContacto",width : 150,sortable : false,hidden: false,align : "center"},
		                {name : "correoElectronico",width : 300,sortable : false,hidden: false,align : "left"}
		                
			            ];
		var url = "/siguoweb/pages/datosContacto/listarDatosContacto";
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
            	idUnidadSupervisada: $('#idUnidadSupervisada').val(),
            	tipoContacto : $('#tipoContacto').val()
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
            caption:"",
            viewrecords: true,
            caption: "Listado de Datos Contacto",
            jsonReader: {
                root: "filas",
                page: "pagina",
                total: "total",
                records: "registros",
                repeatitems: false,
                id: "idDatosContacto "
            },
            
            onSelectRow: function(rowid, status) {
                grid.resetSelection();
            },
           
            onRightClickRow: function(rowid, iRow, iCol, e) {
                $('#linkVerDatosContacto').attr('onClick', 'mantenimientoDatosContactos.abrirNuevoDatosContacto("ver","'+rowid +'","gridDatosContactos")');
                $('#linkEditarDatosContacto').attr('onClick', 'mantenimientoDatosContactos.abrirNuevoDatosContacto("modificar","'+rowid +'","gridDatosContactos")');
                $('#linkEliminarDatosContacto').attr('onClick', 'mantenimientoDatosContactos.validarEliminarDatosContacto('+rowid+',"gridDatosContactos")');
                
                if($('#divEnlaceTagVerDatosContacto input').html()!=null){
                    $('#contextMenuDatosContactos li a[value="CO-DatosContacto"]').html($('#divEnlaceTagVerDatosContacto').html());
                } else {  
                    $('#contextMenuDatosContactos li a[value="CO-DatosContacto"]').remove();
                }
                
                if($('#divEnlaceTagEditarDatosContacto input').html()!=null){
                    $('#contextMenuDatosContactos li a[value="MO-DatosContacto"]').html($('#divEnlaceTagEditarDatosContacto').html());
                } else {  
                    $('#contextMenuDatosContactos li a[value="MO-DatosContacto"]').remove();
                }
                
                if($('#divEnlaceTagEliminarDatosContacto input').html()!=null){
                    $('#contextMenuDatosContactos li a[value="EL-DatosContacto"]').html($('#divEnlaceTagEliminarDatosContacto').html());
                } else {  
                    $('#contextMenuDatosContactos li a[value="EL-DatosContacto"]').remove();
                }
            },
            loadComplete: function(data){ 
            	$('#contextMenuDatosContactos').parent().css('opacity',1);
            	$('#contextMenuDatosContactos').parent().remove();
            	if($('#tipo').val()!='CO'){	
                $('#divContextMenuDatosContactos').html("<ul id='contextMenuDatosContactos'>"
                		+"<li> <a value='CO-DatosContacto'></a></li>"
            			+"<li> <a value='MO-DatosContacto'></a></li>"
            			+"<li> <a value='EL-DatosContacto'></a></li>"
                    + "</ul>");
            	}else{
            		 $('#divContextMenuDatosContactos').html("<ul id='contextMenuDatosContactos'>"
            				+"<li><a value='CO-DatosContacto'></a></li>"	
	                + "</ul>");
            		}
                $('#contextMenuDatosContactos').puicontextmenu({
                    target: $('#gridDatosContactos')
                });
            }
            
        });
    },
	abrirNuevoDatosContacto: function(accion, rowid, idGrid){
		limpiarMensajesValidacion("#divMensajeValidacionContacto");
					switch (accion){
				        case 'insertar' :
				        	$('#DatosContactoForm input').attr('disabled', false);
				        	$('#txtNombresCompletosDc').attr('disabled', true);	        	
				            title="Nuevo Datos Contacto";break;
				        case 'modificar' :
				        	$('#DatosContactoForm input').attr('disabled', false);
				        	$('#txtNombresCompletosDc').attr('disabled', true);
				            title="Editar Datos Contacto";break;
				        case 'ver' :
				            title="Consultar Datos de Contacto";
				            $('#DatosContactoForm input').attr('disabled', true);
				            break;
				        default :
				            title="";break;
					}
					
					var row=$('#'+idGrid).jqGrid("getRowData",rowid);
					dialog('dialogMantenimientoDatosContacto', title+'', false, 'dialogModal');	
					$('#dialogMantenimientoDatosContacto').dialog("open");
				    $('#txtNombresDc,#txtApellidoPaternoDc,#txtApellidoMaternoDc').keyup(function(){
				        armarNombreCompleto('#txtNombresDc','#txtApellidoPaternoDc','#txtApellidoMaternoDc','#txtNombresCompletosDc');
				    });
					
			        $("#btnEditarDatosContacto").hide();
			        $("#btnGuardarDatosContacto").hide();
			        $("#txtNombresDc").val(row.nombre);
			        $("#idEmpresaContacto").val(row.idEmpresaContacto);
			        $("#txtApellidoPaternoDc").val(row.apellidoPaterno);
			        $("#txtApellidoMaternoDc").val(row.apellidoMaterno);
			        $("#txtNombresCompletosDc").val(row.nombreCompletoArmado);
			        $("#txtTelefonoContactoDc").val(row.telefonoContacto);
			        $("#txtCorreoDc").val(row.correoElectronico);
			        $("#txtCargoDc").val(row.cargo);
			        var validar;
			        var pregunta;
			        if(accion=="insertar"){
			    		$("#btnGuardarDatosContacto").show();
			    		$("#btnGuardarDatosContacto").click(function(){
			    			
					    	        validar = $('#DatosContactoForm').validateAllForm("#divMensajeValidacionContacto"); 
					    	        var validarTelefono = $('#divMensajeValidacionContacto');
					    	        if (validar) {
					    	        	if (($('#txtTelefonoContactoDc').val()).length > 0){						    	        	
						    	        	if (($('#txtTelefonoContactoDc').val()).length < 9) {
						    	        		validarTelefono.show();
					    	        			validarTelefono.focus();
					    	        			validarTelefono.html("Teléfono : Longitud minima (" + 9 + ") ");	
							    	        			 
							    	        }else{
							    	        	validarTelefono.hide();
					    	        			validarTelefono.html("");
					    	        			pregunta = constant.preguntaConfirmacion.save;
					    	        			confirmer.open(pregunta,"mantenimientoDatosContactos.procGuardarDatosContacto()");	
							    	        			 
							    	        	}
							    	        							    	        	 
					    	        	}else{
					    	        		validarTelefono.hide();
				    	        			validarTelefono.html("");
				    	        			pregunta = constant.preguntaConfirmacion.save;
				    	        			confirmer.open(pregunta,"mantenimientoDatosContactos.procGuardarDatosContacto()");	
					    	        	}
					    	        }
			    		});	
			    	}
			        
					if(accion=="modificar"){
								$("#btnEditarDatosContacto").show();	
								$('#btnEditarDatosContacto').click(	function(){
										validar = $('#DatosContactoForm').validateAllForm("#divMensajeValidacionContacto");
							        	if (validar) {
							        		if (($('#txtTelefonoContactoDc').val()).length > 0){
							    	        	var validarTelefono = $('#divMensajeValidacionContacto');
							    	        	if (($('#txtTelefonoContactoDc').val()).length < 9) {
							    	        		validarTelefono.show();
						    	        			validarTelefono.focus();
						    	        			validarTelefono.html("Teléfono : Longitud minima (" + 9 + ") ");	
								    	        			 
								    	        }else{
								    	        	validarTelefono.hide();
						    	        			validarTelefono.html("");
						    	        			pregunta = constant.preguntaConfirmacion.edit;
						    	        			confirmer.open(pregunta,"mantenimientoDatosContactos.procEditarDatoscontacto()");	
								    	        			 
								    	        	}
								    	        							    	        	 
						    	        	}else{							        		
									        	pregunta = constant.preguntaConfirmacion.edit;
									        	confirmer.open(pregunta,"mantenimientoDatosContactos.procEditarDatoscontacto()");
						    	        	}
							        	}
								});
						
				    }	
      },
	
	procGuardarDatosContacto:function(){
		
		var URL = baseURL + "pages/datosContacto/guardarDatosContacto";
		$.post(
			URL, 
			$("#DatosContactoForm").serialize(), 
			function(data) {
				ocultaLoading();
	            if(data.resultado=="SUCCESS"){
					mensajeGrowl("success", data.mensaje, "");	
					$('#dialogMantenimientoDatosContacto').dialog("close");
					mantenimientoDatosContactos.procesarGridDatosContactos('DatosContactos');
	            } else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
				
			}
		);
	},
    
	procEditarDatoscontacto:function(){
		
		var URL = baseURL + "pages/datosContacto/editarDatosContacto";
		$.post(
			URL, 
			$("#DatosContactoForm").serialize(), 
			function(data) {
				ocultaLoading();
	            if(data.resultado=="SUCCESS"){
					mensajeGrowl("success", data.mensaje, "");	
					$('#dialogMantenimientoDatosContacto').dialog("close");
					mantenimientoDatosContactos.procesarGridDatosContactos('DatosContactos');
	            } else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
			}
		);
	},
	
    validarEliminarDatosContacto:function(rowid, idGrid){
    	pregunta = constant.preguntaConfirmacion.remove;
    	confirmer.open(pregunta, "mantenimientoDatosContactos.procesarEliminarDatosContacto('"+rowid+"','"+idGrid+"')");
    },

	procesarEliminarDatosContacto: function(rowid,idGrid){
		var row=$('#'+idGrid).jqGrid("getRowData",rowid);
		$.ajax({
			url: baseURL + "pages/datosContacto/eliminarDatosContacto",
			type: 'post',
			async:false,
			data:{
				idEmpresaContacto :row.idEmpresaContacto
				
			},
			beforeSend:muestraLoading,
			success:function(data){
				ocultaLoading();
				if( data.resultado=="SUCCESS"){
					mensajeGrowl("success", data.mensaje, "");
					mantenimientoDatosContactos.procesarGridDatosContactos('DatosContactos');
				}else{
					mensajeGrowl("error", data.mensaje, "");
				}
			},
			error:errorAjax
		});
	}
};

$(function(){
	boton.closeDialog();
	$('#btnNuevoDatosContacto').click(function() {
		mantenimientoDatosContactos.abrirNuevoDatosContacto('insertar',"",'gridDatosContactos');
		limpiarMensajesValidacion("#divMensajeValidacionContacto");
	});	
	mantenimientoDatosContactos.procesarGridDatosContactos('DatosContactos');
	$('#txtNombresDc').alphanum(constant.valida.alphanum.nombreDatosContacto);	
	$('#txtApellidoPaternoDc').alphanum(constant.valida.alphanum.nombreDatosContacto);	
	$('#txtApellidoMaternoDc').alphanum(constant.valida.alphanum.nombreDatosContacto);	
	$('#txtTelefonoContactoDc').alphanum(constant.valida.alphanum.numeros);
	$('#txtCargoDc').alphanum(constant.valida.alphanum.letras);
	
}); 
