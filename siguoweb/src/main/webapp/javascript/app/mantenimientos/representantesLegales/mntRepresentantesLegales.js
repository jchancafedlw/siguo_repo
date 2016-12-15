/**
* Resumen                        
* Objeto                 : mntRepresentantesLegales.js
* Descripción            : JavaScript que maneja las acciones en el mantenimiento de Representantes Legales.
* Fecha de Creación      : 13/08/2016.
* PR de Creación         : OSINE_SFS-598.
* Autor                  : Daniel Cuse.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/
	
var mantenimientoRepresentantesLegales = {
		
	procesarGridRepresentantesLegales : function(nombreGrid) {
			var nombreGrid="RepresentantesLegales";
			HiddenVigente = true;
			WidthNombreCompleto = 235;
			if($('#codigoActividad').val() == '050') {
				var WidthNombreCompleto = 150;
				var HiddenVigente = false;				
			}
			  var colNames = ['idEmpresaContacto','IdtipoContacto','IdTipoDocumento','Tipo Documento','Nro Documento','Nombre','ApPaterno','ApMaterno','Representante Legal','Teléfono','Estado','Correo','Personal'];
				var colModel = [
				                {name : "idEmpresaContacto",width : 150,sortable : false,hidden: true,align : "center"},
				                {name : "idTipoContacto.idMaestroColumna",width : 150,sortable : false,hidden: true,align : "center"},
				                {name : "tipoDocumentoIdentidad.idMaestroColumna",width : 150,sortable : false,hidden: true,align : "center"},
				                {name : "tipoDocumentoIdentidad.descripcion",width : 150,sortable : false,hidden: false,align : "center"},
				                {name : "numeroDocIdentidad",width : 150,sortable : false,hidden: false,align : "center"},
				                {name : "nombre",width : 150,sortable : false,hidden: true,align : "center"},
				                {name : "apellidoPaterno",width : 150,sortable : false,hidden: true,align : "center"},
				                {name : "apellidoMaterno",width : 150,sortable : false,hidden: true,align : "center"},
				                {name : "nombreCompletoArmado",width : WidthNombreCompleto,sortable : false,hidden: false,align : "left"},
				                {name : "telefonoContacto",width : 150,sortable : false,hidden: false,align : "center"},
				                {name : "vigente",width : 80,sortable : false,hidden: HiddenVigente,align : "center"},
				                {name : "correoElectronico",width : 80,sortable : false,hidden: true,align : "center"},
				                {name : "telefonoPersonal",width : 80,sortable : false,hidden: true,align : "center"}
					            ];
		    
			var url = "/siguoweb/pages/representantesLegales/listarRepresentantesLegales";
				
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
		        colNames: colNames,
		        colModel: colModel,
		        height: "auto",
		        viewrecords: true,
		        caption: "Listado de Representantes Legales",
		        jsonReader: {
		            root: "filas",
		            page: "pagina",
		            total: "total",
		            records: "registros",
		            repeatitems: false,
		            id: "id"+nombreGrid
		        },
		        
		        onSelectRow: function(rowid, status) {
		            //grid.resetSelection();
		        },
		       
		        onRightClickRow: function(rowid, iRow, iCol, e) {
		            $('#linkVerRepresentantesLegales').attr('onClick', 'mantenimientoRepresentantesLegales.abrirNuevoRepresentantesLegales("ver","'+rowid + '","gridRepresentantesLegales")');
		            $('#linkEditarRepresentantesLegales').attr('onClick', 'mantenimientoRepresentantesLegales.abrirNuevoRepresentantesLegales("modificar","'+rowid + '","gridRepresentantesLegales")');
		            $('#linkEliminarRepresentantesLegales').attr('onClick', 'mantenimientoRepresentantesLegales.validarEliminarRepresentantesLegales(' + rowid + ',"gridRepresentantesLegales")');
		            
		            if($('#divEnlaceTagVerRepresentantesLegales input').html()!=null){
		                $('#contextMenuRepresentantesLegales li a[value="CO-RepresentantesLegales"]').html($('#divEnlaceTagVerRepresentantesLegales').html());
		            } else {  
		                $('#contextMenuRepresentantesLegales li a[value="CO-RepresentantesLegales"]').remove();
		            }
		            
		            if($('#divEnlaceTagEditarRepresentantesLegales input').html()!=null){
		                $('#contextMenuRepresentantesLegales li a[value="MO-RepresentantesLegales"]').html($('#divEnlaceTagEditarRepresentantesLegales').html());
		            } else {  
		                $('#contextMenuRepresentantesLegales li a[value="MO-RepresentantesLegales"]').remove();
		            }
		            
		            if($('#divEnlaceTagEliminarRepresentantesLegales input').html()!=null){
		                $('#contextMenuRepresentantesLegales li a[value="EL-RepresentantesLegales"]').html($('#divEnlaceTagEliminarRepresentantesLegales').html());
		            } else {  
		                $('#contextMenuRepresentantesLegales li a[value="EL-RepresentantesLegales"]').remove();
		            }
		        },
		        loadComplete: function(data){
		        	$('#contextMenuRepresentantesLegales').parent().css('opacity',1);
		        	$('#contextMenuRepresentantesLegales').parent().remove();
		        	if($('#tipo').val()!='CO'){	      
		        	$('#divContextMenuRepresentantesLegales').html("<ul id='contextMenuRepresentantesLegales'>"
		            		+"<li> <a value='CO-RepresentantesLegales'></a></li>"
		        			+"<li> <a value='MO-RepresentantesLegales'></a></li>"
		        			+"<li> <a value='EL-RepresentantesLegales'></a></li>"
		                + "</ul>");
		        	}else{
		        		$('#divContextMenuRepresentantesLegales').html("<ul id='contextMenuRepresentantesLegales'>"
	            				+"<li><a value='CO-RepresentantesLegales'></a></li>"	
		                + "</ul>");
		        	}
		            $('#contextMenuRepresentantesLegales').puicontextmenu({
		                target: $('#gridRepresentantesLegales')
		            });
		        }
		        
		    });
    },
	abrirNuevoRepresentantesLegales: function(accion, rowid, idGrid){
		limpiarMensajesValidacion("#divMensajeValidacion");
		
		var row=$('#'+idGrid).jqGrid("getRowData",rowid);
		switch (accion){
	        case 'insertar' :
	        	$("#btnGuardarRepresentantesLegales").show();
	 	       $("#btnGuardarRepresentantesLegales").click(function(){
	 	    	  $('#txtNroDocumentoRl').val($.trim($('#txtNroDocumentoRl').val()));
	 	    	 $('#txtApellidoPaterno').val($.trim($('#txtApellidoPaterno').val()));
	 	    	  $('#txtApellidoMaterno').val($.trim($('#txtApellidoMaterno').val()));	 	    	  
	 	    	  $('#txtNombres').val($.trim($('#txtNombres').val()));
	 	    	  $('#txtTelefonoPersonal').val($.trim($('#txtTelefonoPersonal').val()));
	 	    	  $('#txtTelefonoContacto').val($.trim($('#txtTelefonoContacto').val()));
	 	    	  $('#txtCorreo').val($.trim($('#txtCorreo').val()));
	 	    	var  validar = $('#RepresentantesLegalesForm').validateAllForm("#divMensajeValidacion");
	 	    	if (validar) {
	 	    		var validarMensaje = $('#divMensajeValidacion');
	 	    				if(validaLongitudInput("#txtNroDocumentoRl")){
	 	    					
	 	    					if(validaLongitudInput("#txtTelefonoContacto")){
		 	    							
	 	    							if(validaLongitudInput("#txtTelefonoPersonal")){
		 	    							pregunta = constant.preguntaConfirmacion.save;
		 				 	    			confirmer.open(pregunta,"mantenimientoRepresentantesLegales.procGuardarRepresentantesLegales()");
	 	    							}
	 	    							else{
	 	    								validarMensaje.show();
	 			 	    					validarMensaje.focus();
	 			 	    					validarMensaje.html("Teléfono Personal :  Número de 9 dígitos.");
	 	    							}
	 	    					}
	 	    					else{
		 	    					validarMensaje.show();
		 	    					validarMensaje.focus();
		 	    					validarMensaje.html("Teléfono Contacto(*): Número de 9 dígitos.");	
		 	    				}
	 	    				} 
	 	    				else{
	 	    					var minLengthNumDoc = parseInt($("#txtNroDocumentoRl").attr('minlength'));
	 	    					validarMensaje.show();
	 	    					validarMensaje.focus();
	 	    					validarMensaje.html("Numero de Documento(*) : Número de " + minLengthNumDoc + " dígitos.");	
	 	    				}
	 	    					    	
	 	    	
	 	    			}
	 	    		});	
	 	       	$('#RepresentantesLegalesForm input, #RepresentantesLegalesForm select').attr('disabled', false);
	 	       	$("#btnEditarRepresentantesLegales").hide();
	        	
	        	$('#RepresentantesLegalesForm input, #RepresentantesLegalesForm select').attr('disabled', false);
	        	$('#txtNombresCompletosRl').attr('disabled', true);	        	
	        	$('#cmbTipoContacto').val("");
	      	    $('#cmbtipoDocumentoIdentidad').val("");	      	    
	      	    $("#txtNroDocumentoRl").attr('disabled', true);
	            title="Nuevo Representante Legal";break;
	        case 'modificar' :
	        	$('#cmbTipoContacto').val(row['idTipoContacto.idMaestroColumna']);
				$('#cmbtipoDocumentoIdentidad').val(row['tipoDocumentoIdentidad.idMaestroColumna']);
				
				mantenimientoRepresentantesLegales.asignarTamano(row);
				
				$('#RepresentantesLegalesForm input, #RepresentantesLegalesForm select').attr('disabled', false);
			    $('#txtNombresCompletosRl input').attr('disabled', true);
				$("#btnEditarRepresentantesLegales").show();	
				$('#btnEditarRepresentantesLegales').click(	function(){
					 $('#txtNroDocumentoRl').val($.trim($('#txtNroDocumentoRl').val()));
		 	    	 $('#txtApellidoPaterno').val($.trim($('#txtApellidoPaterno').val()));
		 	    	  $('#txtApellidoMaterno').val($.trim($('#txtApellidoMaterno').val()));	 	    	  
		 	    	  $('#txtNombres').val($.trim($('#txtNombres').val()));
		 	    	  $('#txtTelefonoPersonal').val($.trim($('#txtTelefonoPersonal').val()));
		 	    	  $('#txtTelefonoContacto').val($.trim($('#txtTelefonoContacto').val()));
		 	    	  $('#txtCorreo').val($.trim($('#txtCorreo').val()));				
					var  validar = $('#RepresentantesLegalesForm').validateAllForm("#divMensajeValidacion");
			        if (validar) {
			        	var validarMensaje = $('#divMensajeValidacion');
 	    				if(validaLongitudInput("#txtNroDocumentoRl")){
 	    					
 	    					if(validaLongitudInput("#txtTelefonoContacto")){
	 	    							
 	    							if(validaLongitudInput("#txtTelefonoPersonal")){
 	    								pregunta = constant.preguntaConfirmacion.edit;
 	    								confirmer.open(pregunta,"mantenimientoRepresentantesLegales.procEditarRepresentantesLegales()");
 	    							}
 	    							else{
 	    								validarMensaje.show();
 			 	    					validarMensaje.focus();
 			 	    					validarMensaje.html("Teléfono Personal :  Número de 9 dígitos.");
 	    							}
 	    					}
 	    					else{
	 	    					validarMensaje.show();
	 	    					validarMensaje.focus();
	 	    					validarMensaje.html("Teléfono Contacto(*): Número de 9 dígitos.");	
	 	    				}
 	    				} 
 	    				else{
 	    					var minLengthNumDoc = parseInt($("#txtNroDocumentoRl").attr('minlength'));
 	    					validarMensaje.show();
 	    					validarMensaje.focus();
 	    					validarMensaje.html("Numero de Documento(*) : Número de " + minLengthNumDoc + " dígitos.");	
 	    				}
      	
			        }
			    });
				$("#btnGuardarRepresentantesLegales").hide();
	        	
	        	$('#RepresentantesLegalesForm input').attr('disabled', false);
	        	$('#txtNombresCompletosRl').attr('disabled', true);
	            title="Editar Representante Legal";break;
	        case 'ver' :
	        	
	        	$("#btnEditarRepresentantesLegales").hide();
	            $("#btnGuardarRepresentantesLegales").hide();
	        	
	        	$('#cmbTipoContacto').val(row['idTipoContacto.idMaestroColumna']);
				$('#cmbtipoDocumentoIdentidad').val(row['tipoDocumentoIdentidad.idMaestroColumna']);
				$('#RepresentantesLegalesForm input, #RepresentantesLegalesForm select').attr('disabled', false);
			    $('#txtNombresCompletosRl input').attr('disabled', true);
				/*$("#btnEditarRepresentantesLegales").show();	
				$('#btnEditarRepresentantesLegales').click(	function(){
					var  validar = $('#RepresentantesLegalesForm').validateAllForm("#divMensajeValidacion");
			        if (validar) {
			        pregunta = constant.preguntaConfirmacion.edit;
					confirmer.open(pregunta,"mantenimientoRepresentantesLegales.procEditarRepresentantesLegales()");
			        }
			    });*/
	        	
	        	
	            title="Consultar Representante Legal";
	            $('#RepresentantesLegalesForm input, #RepresentantesLegalesForm select').attr('disabled', true);
	            break;
	        default :
	            title="";break;
		}
		
				
				
		dialog('dialogMantenimientoRepresentantesLegales', title+'', false, 'dialogModal');	
	
		$('#dialogMantenimientoRepresentantesLegales').dialog("open");	
		
	    $('#txtNombres,#txtApellidoPaterno,#txtApellidoMaterno').keyup(function(){
	        armarNombreCompleto('#txtNombres','#txtApellidoPaterno','#txtApellidoMaterno','#txtNombresCompletosRl');
	    });
		
        
        $("#txtNombres").val(row.nombre);
        $("#idEmpresaContacto").val(row.idEmpresaContacto);
        $("#txtApellidoPaterno").val(row.apellidoPaterno);
        $("#txtApellidoMaterno").val(row.apellidoMaterno);
        $("#txtNombresCompletosRl").val(row.nombreCompletoArmado);
        $("#txtTelefonoContacto").val(row.telefonoContacto);
        $("#txtTelefonoPersonal").val(row.telefonoPersonal);
        $("#txtCorreo").val(row.correoElectronico);
        $("#txtNroDocumentoRl").val(row.numeroDocIdentidad);
        
        
     	
	},
	
	procGuardarRepresentantesLegales:function(){
		
		var URL = baseURL + "pages/representantesLegales/guardarReprentanteLegal";
		$.post(
			URL, 
			$("#RepresentantesLegalesForm").serialize(), 
			function(data) {
				if(data.resultado=="SUCCESS"){
					mensajeGrowl("success", data.mensaje, " ");	
					$('#dialogMantenimientoRepresentantesLegales').dialog("close");
					mantenimientoRepresentantesLegales.procesarGridRepresentantesLegales('RepresentantesLegales');
				} else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
			}
		);
	},
    
	procEditarRepresentantesLegales:function(){
		
		var URL = baseURL + "pages/representantesLegales/editarReprentanteLegal";
		$.post(
			URL, 
			$("#RepresentantesLegalesForm").serialize(), 
			function(data) {
				if(data.resultado=="SUCCESS"){
					mensajeGrowl("success",data.mensaje, "");	
					$('#dialogMantenimientoRepresentantesLegales').dialog("close");
					mantenimientoRepresentantesLegales.procesarGridRepresentantesLegales('RepresentantesLegales');
				} else {
	                mensajeGrowl("error", data.mensaje, "");
	            }
			}
		);
	},
	
    validarEliminarRepresentantesLegales:function(rowid, idGrid){
    	pregunta = constant.preguntaConfirmacion.remove;
    	confirmer.open(pregunta, "mantenimientoRepresentantesLegales.procesarEliminarRepresentantesLegales('"+rowid+"','"+idGrid+"')");
    },

	procesarEliminarRepresentantesLegales: function(rowid,idGrid){
		var row=$('#'+idGrid).jqGrid("getRowData",rowid);
		$.ajax({
			url: baseURL + "pages/representantesLegales/eliminarReprentanteLegal",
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
					mantenimientoRepresentantesLegales.procesarGridRepresentantesLegales('RepresentantesLegales');
				}else{
					mensajeGrowl("error", data.mensaje, "");
				}
			},
			error:errorAjax
		});
	},
	
	asignarTamano:function(row) {
		if(row['tipoDocumentoIdentidad.descripcion']== "DNI"){
			  $("#txtNroDocumentoRl").attr("minlength","8");
			  $("#txtNroDocumentoRl").attr("maxlength","8");
			  $("#txtNroDocumentoRl").attr("placeholder","Número de 8 dígitos");
		}else if( row['tipoDocumentoIdentidad.descripcion']== "CE" || row['tipoDocumentoIdentidad.descripcion']== "PASAPORTE"){
			  $("#txtNroDocumentoRl").attr("minlength","12");
			  $("#txtNroDocumentoRl").attr("maxlength","12");
			  $("#txtNroDocumentoRl").attr("placeholder","Número de 12 dígitos");
		}else if( row['tipoDocumentoIdentidad.descripcion']== "CED. DIPLOMATICA DE IDENTIDAD"){
			  $("#txtNroDocumentoRl").attr("minlength","15");
			  $("#txtNroDocumentoRl").attr("maxlength","15");
			  $("#txtNroDocumentoRl").attr("placeholder","Número de 15 dígitos");
		}else{
			  $("#txtNroDocumentoRl").attr('disabled', true);
			  $("#txtNroDocumentoRl").attr("placeholder","");
		  }

	},
	//Ajuste - mdiosesf - Inicio
	replanzarDuplicados:function(campo, pos, caracter) {	
		var cadena = "";
		if(pos!=-1){
			for (var i=0; i< campo.length; i++) {
				if(pos != i){
					if(campo.charAt(i) != caracter) {
						cadena+=campo.charAt(i);
					}
				} else {
					cadena+=campo.charAt(i);
				}			
	        }
		} else {
			cadena = campo;
		}
		return cadena;
	}
	//Ajuste - mdiosesf - Fin
};

$(function(){
	
	
	
	boton.closeDialog();
	$('#btnNuevoRepresentantesLegales').click(function() {
	mantenimientoRepresentantesLegales.abrirNuevoRepresentantesLegales('insertar',"",'gridRepresentantesLegales');
	});	
	mantenimientoRepresentantesLegales.procesarGridRepresentantesLegales('RepresentantesLegales');
	$('#txtNroDocumentoRl').alphanum(constant.valida.alphanum.numeros);
	$('#txtNombres').alphanum(constant.valida.alphanum.nombreDatosContacto);
	$('#txtApellidoPaterno').alphanum(constant.valida.alphanum.nombreDatosContacto);
	$('#txtApellidoMaterno').alphanum(constant.valida.alphanum.nombreDatosContacto);
	$('#txtTelefonoContacto').alphanum(constant.valida.alphanum.telefono);	
	$('#txtTelefonoPersonal').alphanum(constant.valida.alphanum.telefono);
	
	//Ajuste - mdiosesf - Inicio
	$("#txtTelefonoPersonal, #txtTelefonoContacto").keyup(function(e){
		  // Validacion de longitud limite dependiendo caracteres >> #/*
	      var value = $(this).val();
	      if(value.indexOf("#")!=-1 || value.indexOf("/")!=-1 || value.indexOf("*")!=-1){	    	  
	    	  $(this).attr("minlength","10");
	    	  $(this).attr("maxlength","10");
	    	  value = $(this).val();	    	  
	    	  if(value.indexOf("#")!=-1 && value.indexOf("/")!=-1){
	    		  value = (value.indexOf("#")<value.indexOf("/")) ? value.replace("/", "") : value.replace("#", "");
	    		  $(this).val(value);	
	    	  } else if(value.indexOf("#")!=-1 && value.indexOf("*")!=-1){
	    		  value = (value.indexOf("#")<value.indexOf("*")) ? value.replace("*", "") : value.replace("#", "");
	    		  $(this).val(value);	
	    	  } else if(value.indexOf("/")!=-1 && value.indexOf("*")!=-1){
	    		  value = (value.indexOf("/")<value.indexOf("*")) ? value.replace("*", "") : value.replace("/", "");
	    		  $(this).val(value);	
	    	  } else if(value.indexOf("#")!=-1 && value.indexOf("*")!=-1 && value.indexOf("/")!=-1){
	    		  if(value.indexOf("#")<value.indexOf("*")){
	    			  if(value.indexOf("#")<value.indexOf("/")){
	    				  value.replace("/", "");
	    				  value.replace("*", "")
	    			  } else {
	    				  value.replace("#", "");
	    				  value.replace("*", "");
	    			  }
	    		  } else if(value.indexOf("*")<value.indexOf("/")){
	    			  value.replace("/", "");
    				  value.replace("#", "");
	    		  }
	    		  $(this).val(value);	
	    	  }	    	
	    	  value = mantenimientoRepresentantesLegales.replanzarDuplicados(value, value.indexOf("#"), '#');
	    	  value = mantenimientoRepresentantesLegales.replanzarDuplicados(value, value.indexOf("/"), '/');
	    	  value = mantenimientoRepresentantesLegales.replanzarDuplicados(value, value.indexOf("*"), '*');
	    	  $(this).val(value);
	      } else {
	    	  $(this).attr("minlength","9");
	    	  $(this).attr("maxlength","9");
	      }
	});
	//Ajuste - mdiosesf - Fin
	
	$("#cmbtipoDocumentoIdentidad").change(function() {
	$("#txtNroDocumentoRl").attr('disabled', false);
		  if($("#cmbtipoDocumentoIdentidad :selected").text()=='DNI'){
			  $("#txtNroDocumentoRl").val("");
			  $("#txtNroDocumentoRl").attr("minlength","8");
			  $("#txtNroDocumentoRl").attr("maxlength","8");
			  $("#txtNroDocumentoRl").attr("placeholder","Número de 8 dígitos");
			  $("#txtNroDocumentoRl").alphanum(constant.valida.alphanum.numeros);  
		  } else if($("#cmbtipoDocumentoIdentidad :selected").text()=='CE' || $("#cmbtipoDocumentoIdentidad :selected").text()=='PASAPORTE'){
			  $("#txtNroDocumentoRl").val("");
			  $("#txtNroDocumentoRl").attr("minlength","12");
			  $("#txtNroDocumentoRl").attr("maxlength","12");
			  $("#txtNroDocumentoRl").attr("placeholder","Número de 12 dígitos");
			  $("#txtNroDocumentoRl").alphanum(constant.valida.alphanum.numeroTipoDocuCE);
		  } else if($("#cmbtipoDocumentoIdentidad :selected").text()=='CED. DIPLOMATICA DE IDENTIDAD'){
			  $("#txtNroDocumentoRl").val("");
			  $("#txtNroDocumentoRl").attr("minlength","15");
			  $("#txtNroDocumentoRl").attr("maxlength","15");
			  $("#txtNroDocumentoRl").attr("placeholder","Número de 15 dígitos");
			  $("#txtNroDocumentoRl").alphanum(constant.valida.alphanum.numeros); 
		  }
		  else{
			  $("#txtNroDocumentoRl").val("");
			  $("#txtNroDocumentoRl").attr('disabled', true);
			  $("#txtNroDocumentoRl").attr("placeholder","");
		  }
	});	
});  