//Ramificacion
function abrirPopupBusqActividad() {
	
	$.ajax({
        url:baseURL + "pages/unidadSupervisada/abrirPopupBusqActividad", 
        type:'get',
        async:false,
        data:{
            seleccion:"individual"
        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            $("#dialogBusqActividad").html(data);
            $("#dialogBusqActividad").dialog({
                resizable: false,
                draggable: true,
                autoOpen: true,
                height:"auto",
                width: "auto",
                modal: true,
                dialogClass: 'dialog',
                title: "Seleccione Rubro"
            });
        },
        error:errorAjax
    });
} 

//Filtros de Busqueda
var ruta        = "";
var metodo      = "";
var rutaSiguo   = "";
var metodoSiguo = "";

$(function() {
	
	$("#cmbTipoRevisionSolicitud").change(function() { 
		
		 var tipoRevisionSolicitud = $(this).val();
			 
		 if(tipoRevisionSolicitud != "0") {
			 
			   rutaSiguo = "/filtrarXTipoSolicitud";
			 metodoSiguo = "GET";  
			
			 $("#ruta").val(rutaSiguo);
			 $("#metodo").val(metodoSiguo);
			
			 //$("#consulta_modulo_siguo").val("MODULO_SIGUO");
			 //$("#cmbEstadoRevSol").removeAttr("disabled");
			 //$("#cmbEstadoRevSol").val("0");
			 //$("#cmbEstadoRevSol").attr('disabled','disabled');
			 //$("#cmbEstadoRevSol").append( '<option value="0">-- Seleccione --</option>');
			 //$("#cmbFechaD").attr('disabled','disabled');
			 //$("#cmbFechaD").append( '<option value="0">-- Seleccione --</option>');
			 //$("#cmbEstado").attr('disabled','disabled');
			 //$("#cmbEstado").append( '<option value="0">-- Seleccione --</option>');
			
			 $("#cmbEstadoRevSol").empty();
			 $("#cmbFechaD").empty();
			 $("#cmbEstado").empty();
			 
			 //------
			 
			 //------------
			 
			 if($(this).val() == 'PRUEBA DE HERMETICIDAD'){ 
		     	 //alert('aqui 1.1');
				$("#cmbEstadoRevSol").append( '<option value="0">-- Seleccione --</option>'
						                    + '<option value="P">Programados</option>'
										    + '<option value="R">Reprogramados</option>'
										    + '<option value="C">Cancelados</option>'
										    + '<option value="E">En Registro</option>'
										    + '<option value="I">Prueba Concluida</option>'
										    + '<option value="F">Finalizados</option>');
											
				$("#cmbFechaD").append( '<option value="0">-- Seleccione --</option>');	
                $("#cmbEstado").append( '<option value="0">-- Seleccione --</option>');	
				
//				$("#cmbFechaD").append( '<option value="0">-- Seleccione --</option>'
//	                    + '<option value="1">PRUEBA DE HERMETICIDAD</option>');
				
//				$("#cmbEstado").append( '<option value="0">-- Seleccione --</option>'
//	                    + '<option value="FP">FUERA DE PLAZO</option>'
//	                    + '<option value="SSA">SIN SOLICITUD ASOCIADA </option>');
				
//			} else if($(this).val() == 'REPRUEBA CILINDRO GNV'){ 
//				
//				$("#cmbEstadoRevSol").append( '<option value="0">-- Seleccione --</option>'
//	                    + '<option value="P">Programados</option>'
//					    + '<option value="R">Reprogramados</option>'
//					    + '<option value="C">Cancelados</option>'
//					    + '<option value="E">En Registro</option>'
//					    + '<option value="F">Finalizados</option>');
//	
//				$("#cmbFechaD").append( '<option value="0">-- Seleccione --</option>'
//	                    + '<option value="1">REPRUEBA CILINDRO GNV</option>');
//				
//				$("#cmbEstado").append( '<option value="0">-- Seleccione --</option>'
//	                    + '<option value="FP">FUERA DE PLAZO</option>'
//	                    + '<option value="SSA">SIN SOLICITUD ASOCIADA </option>');
//				
//	        } else if($(this).val() == 'PRUEBA TANQUE GLP'){ 
//				
//				$("#cmbEstadoRevSol").append( '<option value="0">-- Seleccione --</option>'
//	                    + '<option value="P">Programados</option>'
//					    + '<option value="R">Reprogramados</option>'
//					    + '<option value="C">Cancelados</option>'
//					    + '<option value="E">En Registro</option>'
//					    + '<option value="F">Finalizados</option>');
//	
//				$("#cmbFechaD").append( '<option value="0">-- Seleccione --</option>'
//	                    + '<option value="1">INSPECCIONES TANQUES GLP</option>');
//				
//				$("#cmbEstado").append( '<option value="0">-- Seleccione --</option>'
//	                    + '<option value="FP">FUERA DE PLAZO</option>'
//	                    + '<option value="SSA">SIN SOLICITUD ASOCIADA </option>');
//				
			} else { 

				$("#cmbEstadoRevSol").append( '<option value="0">-- Seleccione --</option>'
						                    + '<option value="P">Programados</option>'
										    + '<option value="R">Reprogramados</option>'
										    + '<option value="C">Cancelados</option>'
										    + '<option value="E">En Registro</option>'
										    + '<option value="F">Finalizados</option>');
	
				$("#cmbFechaD").append( '<option value="0">-- Seleccione --</option>');	
                $("#cmbEstado").append( '<option value="0">-- Seleccione --</option>');					
//				
//				$("#cmbEstado").append( '<option value="0">-- Seleccione --</option>'
//	                    + '<option value="FP">FUERA DE PLAZO</option>'
//	                    + '<option value="SSA">SIN SOLICITUD ASOCIADA </option>');
			}
			 
		  } else {
			  
			    $("#cmbEstadoRevSol").empty();

				$("#cmbEstadoRevSol").append( '<option value="0">-- Seleccione --</option>');
					
				//$("#cmbEstadoRevSol").attr('disabled',false);
				$('#cmbEstado option[value="0"]').attr("selected", true);		 
				//$("#cmbEstado").attr('disabled',false);
				//$("#cmbFechaD").attr('disabled',false);
				//$('#cmbFechaD option[value="0"]').attr("selected", true);
				$("#cmbFechaD").append( '<option value="PRUEBA DE HERMETICIDAD">Pruebas de Hermeticidad STE</option>'
								      + '<option value="REPRUEBA CILINDRO GNV">Repruebas de Cilindros de GNV</option>'
									  + '<option value="REPRUEBA CILINDRO GNC">Repruebas de Cilindros de GNC</option>'
									  + '<option value="PRUEBA TANQUE GLP">Inspecciones Tanques GLP</option>');
				
				 $("#cmbEstado").append( '<option value="0">-- Seleccione --</option>');	
				if ($('#cmbEstado').val() != "0"){
					
					rutaSiguo  = "/filtrarTipoSolicitudXEstado2";
					metodoSiguo = "GET";
					
					$("#ruta").val(rutaSiguo);
					$("#metodo").val(metodoSiguo);
					
				}else if($('#cmbFechaD').val() != "0"){
					
//					rutaSiguo= "/filtrarXFecInicioResultado";
//					metodoSiguo= "GET";
					
					rutaSiguo  = "/filtrarTipoSolicitudXEstado2";
					metodoSiguo = "GET";
					 
					$("#ruta").val(rutaSiguo);
					$("#metodo").val(metodoSiguo);
					
				}else if($("#cmbEstadoRevSol").val() != "0"){
					
					rutaSiguo = "/filtrarTipoSolicitudXEstado";
					metodoSiguo = "GET";  
					
					$("#ruta").val(rutaSiguo);
					$("#metodo").val(metodoSiguo);
					
				} else {
					
					rutaSiguo = "/findUnidadSupervisada";
					metodoSiguo = "POST";
					 
					$("#ruta").val(rutaSiguo);
					$("#metodo").val(metodoSiguo);
					
				}
		  }

	});
	
	$('#cmbEstadoRevSol').change(function() { 
		
		 var estadoRevSol = $(this).val();
		 
		 $("#cmbFechaD").empty();
		 $("#cmbEstado").empty();
		 
		 if(estadoRevSol != "0") {
			 
			 rutaSiguo= "/filtrarTipoSolicitudXEstado";
			 metodoSiguo= "GET";
			 
			 $("#ruta").val(rutaSiguo);
			 $("#metodo").val(metodoSiguo);
			 
			 //$('#cmbEstado option[value="0"]').attr("selected", true);		 
			 //$('#cmbFechaD option[value="0"]').attr("selected", true);
			 $("#cmbFechaD").append( '<option value="0">-- Seleccione --</option>');	
             $("#cmbEstado").append( '<option value="0">-- Seleccione --</option>');	
			 //$("#cmbEstado").attr('disabled','disabled');
			 //$("#cmbFechaD").attr('disabled','disabled');
			 			 
		 } else {
			 $("#cmbFechaD").append( '<option value="0">-- Seleccione --</option>');	
             $("#cmbEstado").append( '<option value="0">-- Seleccione --</option>');	 
			//$('#cmbEstado option[value="0"]').attr("selected", true);	
            //$("#cmbFechaD").append( '<option value="0">-- Seleccione --</option>'
			                                //+ '<option value="PRUEBA DE HERMETICIDAD">Pruebas de Hermeticidad STE</option>'
										    //+ '<option value="REPRUEBA CILINDRO GNV">Repruebas de Cilindros de GNV</option>'
										    //+ '<option value="PRUEBA TANQUE GLP">Inspecciones Tanques GLP</option>');
//	                    + '<option value="1">INSPECCIONES TANQUES GLP</option>');			 
			 //$('#cmbFechaD option[value="0"]').attr("selected", true);
			 //$("#cmbEstado").attr('disabled',false);
			 //$("#cmbFechaD").attr('disabled',false);
			 
			 if ($('#cmbEstado').val() != "0"){
					
					rutaSiguo  = "/filtrarTipoSolicitudXEstado2";
					metodoSiguo = "GET";
					
					$("#ruta").val(rutaSiguo);
					$("#metodo").val(metodoSiguo);
					
				}else if($('#cmbFechaD').val() != "0"){
					
//					rutaSiguo= "/filtrarXFecInicioResultado";
//					metodoSiguo= "GET";
					
					rutaSiguo  = "/filtrarTipoSolicitudXEstado2";
					metodoSiguo = "GET";
					 
					$("#ruta").val(rutaSiguo);
					$("#metodo").val(metodoSiguo);
					
				}else if($("#cmbTipoRevisionSolicitud").val() != "0"){
					
					rutaSiguo = "/filtrarXTipoSolicitud";
					metodoSiguo = "GET";  
					
					$("#ruta").val(rutaSiguo);
					$("#metodo").val(metodoSiguo);
					
				} else {
					
					rutaSiguo = "/findUnidadSupervisada";
					metodoSiguo = "POST";
					 
					$("#ruta").val(rutaSiguo);
					$("#metodo").val(metodoSiguo);
					
				}
			 
		 }
					
	});
	
	$('#cmbEstado').change(function() {
	    
		 var estado = $(this).val();
		 
		 $("#cmbTipoRevisionSolicitud").empty();
		 $("#cmbEstadoRevSol").empty();
		 
		 if(estado != '0') {
			 
//			     rutaSiguo  = "/filtrarTipoSolicitudXEstado2";
//				metodoSiguo = "GET";
			 
			    rutaSiguo  = "/filtrarTipoSolicitudXEstado2";
				metodoSiguo = "GET";
				
				$("#ruta").val(rutaSiguo);
				$("#metodo").val(metodoSiguo);
				
				$("#cmbTipoRevisionSolicitud").append( '<option value="0">-- Seleccione --</option>');	
                $("#cmbEstadoRevSol").append( '<option value="0">-- Seleccione --</option>');	
				//$('#cmbEstadoRevSol option[value="0"]').attr("selected", true);
				//$("#cmbEstadoRevSol").attr('disabled','disabled');
				//$('#cmbFechaD option[value="0"]').attr("selected", true);
				//$("#cmbFechaD").attr('disabled','disabled');
											
		 } else {
			    $("#cmbTipoRevisionSolicitud").append( '<option value="0">-- Seleccione --</option>');	
                $("#cmbEstadoRevSol").append( '<option value="0">-- Seleccione --</option>');	
			    //$('#cmbEstadoRevSol option[value="0"]').attr("selected", true);
				//$("#cmbEstadoRevSol").attr('disabled',false);
				//$('#cmbFechaD option[value="0"]').attr("selected", true);
				//$("#cmbFechaD").attr('disabled',false);
				
				if ($('#cmbFechaD').val() != "0"){
					
//					rutaSiguo  = "/filtrarXFecInicioResultado";
//					metodoSiguo = "GET";
					rutaSiguo  = "/filtrarTipoSolicitudXEstado2";
					metodoSiguo = "GET";
					
					$("#ruta").val(rutaSiguo);
					$("#metodo").val(metodoSiguo);
					
				}else if($('#cmbEstadoRevSol').val() != "0"){
					
					rutaSiguo= "/filtrarTipoSolicitudXEstado";
					metodoSiguo= "GET";
					 
					$("#ruta").val(rutaSiguo);
					$("#metodo").val(metodoSiguo);
					
				}else if($("#cmbTipoRevisionSolicitud").val() != "0"){
					
					rutaSiguo = "/filtrarXTipoSolicitud";
					metodoSiguo = "GET";  
					
					$("#ruta").val(rutaSiguo);
					$("#metodo").val(metodoSiguo);
					
				} else {
					
					rutaSiguo = "/findUnidadSupervisada";
					metodoSiguo = "POST";
					 
					$("#ruta").val(rutaSiguo);
					$("#metodo").val(metodoSiguo);
					
				}
		 }
			
	});
	
	$('#cmbFechaD').change(function() { 

		 var FechaD = $(this).val();
		 
		 $("#cmbTipoRevisionSolicitud").empty();
		 $("#cmbEstadoRevSol").empty();
		 $("#cmbEstado").empty();
		 
		 if(FechaD != "0") {
			
			    //rutaSiguo = "/filtrarXFecInicioResultado";
			  //metodoSiguo = "GET";
			 rutaSiguo  = "/filtrarTipoSolicitudXEstado2";
			 metodoSiguo = "GET";
			
			 //$("#AlertFechaD").val("on");
			 
			 $("#ruta").val(rutaSiguo);
			 $("#metodo").val(metodoSiguo);
			 
			 $("#cmbTipoRevisionSolicitud").append( '<option value="0">-- Seleccione --</option>');	
             $("#cmbEstadoRevSol").append( '<option value="0">-- Seleccione --</option>');	
			 $("#cmbEstado").append( '<option value="FP">FUERA DE PLAZO</option>'
	                               + '<option value="SSA">SIN SOLICITUD ASOCIADA </option>');	
				
			//$('#cmbEstadoRevSol option[value="0"]').attr("selected", true);
			//$("#cmbEstadoRevSol").attr('disabled','disabled');
			// $('#cmbEstado option[value="0"]').attr("selected", true);
			//$("#cmbEstado").attr('disabled','disabled');
					   
		 } else {
			 
			//$("#AlertFechaD").val("off");
			 
            $("#cmbEstadoRevSol").append( '<option value="0">-- Seleccione --</option>');				
            $("#cmbTipoRevisionSolicitud").append( '<option value="0">-- Seleccione --</option>'
			                                     + '<option value="">Inspección/Mantenimiento/Limpieza CL</option>'
	                                             + '<option value="PRUEBA DE HERMETICIDAD">Pruebas de Hermeticidad STE</option>'
											     + '<option value="REPRUEBA CILINDRO GNV">Repruebas de Cilindros de GNV</option>'
												+ '<option value="REPRUEBA CILINDRO GNC">Repruebas de Cilindros de GNC</option>'
											     + '<option value="PRUEBA TANQUE GLP">Inspecciones Tanques GLP</option>'
											     + '<option value="INSPECCIONES_TANQUE_GNL">Inspecciones de Tanques de GNL</option>');
            $("#cmbEstado").append( '<option value="0">-- Seleccione --</option>');	
												 
			//$('#cmbEstadoRevSol option[value="0"]').attr("selected", true);
			//$("#cmbEstadoRevSol").attr('disabled',false);
			//$('#cmbEstado option[value="0"]').attr("selected", true);
			//$("#cmbEstado").attr('disabled',false);

			if ($('#cmbEstado').val() != "0"){
				
				rutaSiguo  = "/filtrarTipoSolicitudXEstado2";
				metodoSiguo = "GET";
				
				$("#ruta").val(rutaSiguo);
				$("#metodo").val(metodoSiguo);
				
			}else if($('#cmbEstadoRevSol').val() != "0"){
				
				rutaSiguo= "/filtrarTipoSolicitudXEstado";
				metodoSiguo= "GET";
				 
				$("#ruta").val(rutaSiguo);
				$("#metodo").val(metodoSiguo);
				
			}else if($("#cmbTipoRevisionSolicitud").val() != "0"){
				
				rutaSiguo = "/filtrarXTipoSolicitud";
				metodoSiguo = "GET";  
				
				$("#ruta").val(rutaSiguo);
				$("#metodo").val(metodoSiguo);
				
			} else {
				
				rutaSiguo = "/findUnidadSupervisada";
				metodoSiguo = "POST";
				 
				$("#ruta").val(rutaSiguo);
				$("#metodo").val(metodoSiguo);
				
			}
			
		 }
			
	});
   
	$("#txtCodigoOsinerg").keyup(function(){
		
		ruta= "/findUnidadSupervisada";
		metodo= "POST";
		
		$("#ruta").val(ruta);
		$("#metodo").val(metodo);
	});
	
    $("#txtRuc").keyup(function(){
		
		ruta= "/findUnidadSupervisada";
		metodo= "POST";	
		
		$("#ruta").val(ruta);
		$("#metodo").val(metodo);
	});
		
	$('#txtRho').keyup(function() { 
		
		ruta= "/findUnidadSupervisada";
		metodo= "POST";	
		
		$("#ruta").val(ruta);
		$("#metodo").val(metodo);
	});
	
	$('#txtRazonSocialPropietario').keyup(function() { 
		
		ruta= "/findUnidadSupervisada";
		metodo= "POST";	
		
		$("#ruta").val(ruta);
		$("#metodo").val(metodo);
	});
	
	$('#txtFullDireccion').keyup(function() { 
		
		ruta= "/findUnidadSupervisada";
		metodo= "POST";
		
		$("#ruta").val(ruta);
		$("#metodo").val(metodo);
		
	});
	
	$('#txtNumSerie').keyup(function() {
		
		ruta= "/findUnidadSupervisada";
		metodo= "POST";
		
		$("#ruta").val(ruta);
		$("#metodo").val(metodo);
	});
	
	$('#txtProducto').keyup(function() { 
		
		ruta= "/findUnidadSupervisada";
		metodo= "POST";
		
		$("#ruta").val(ruta);
		$("#metodo").val(metodo);
		
	});
	
	$('#cmbDepartamento').change(function() { 
		
		ruta= "/findUnidadSupervisada";
		metodo= "POST";
		
		$("#ruta").val(ruta);
		$("#metodo").val(metodo);
		
        var departamento = $("#cmbDepartamento option:selected").text();
        
        if(departamento == "--Seleccione--"){
            $("#departamento").val("");
            $("#provincia").val("");
            $("#distrito").val("");

        } else {
            $("#departamento").val(departamento);
        }

	});
	
	$('#cmbProvincia').change(function() { 
		
		ruta= "/findUnidadSupervisada";
		metodo= "POST";
		
		$("#ruta").val(ruta);
		$("#metodo").val(metodo);
		
		var provincia = $("#cmbProvincia option:selected").text();
		
		if(provincia == "--Seleccione--"){
			 $("#provincia").val("");
			 $("#distrito").val("");
        } else {
        	 $("#provincia").val(provincia);
        }
       
	});
	
	$('#cmbDistrito').change(function() {
	
		ruta= "/findUnidadSupervisada";
		metodo= "POST";
		
		$("#ruta").val(ruta);
		$("#metodo").val(metodo);
		
		var distrito = $("#cmbDistrito option:selected").text();
       
        if(distrito == "--Seleccione--"){
			 $("#distrito").val("");

       } else {
    	    $("#distrito").val(distrito);
       }
	});
	
	$('#cmbComponenteAlmacenamiento').change(function() { 

		ruta= "/findUnidadSupervisada";
		metodo= "POST";
		
		$("#ruta").val(ruta);
		$("#metodo").val(metodo);
	});
	
});

var busquedaUnidadSupervisada = ( function(){ 
	var path="pages/unidadSupervisada";
	
	var alphaOptions = {
		allowNumeric  : false,
		allowLatin    : true,
		allowUpper    : true,
		allowLower    : false,
		allowCaseless : true,
		allowOtherCharSets : false,
		allowSpace    : true,
		allow		  : 'Ñ'
	 };   
	
	var codigo = {
			allowNumeric  : true,
			allowLatin    : true,
			allowUpper    : true,
			allowLower    : false,
			allowCaseless : true,
			allowOtherCharSets : false,
			allowSpace    : false,
			allow		  : '-'
		 };
	
	var alphaNumOptions = {
			allowNumeric  : true,
			allowLatin    : true,
			allowUpper    : true,
			allowLower    : false,
			allowCaseless : true,
			allowOtherCharSets : false,
			allowSpace    : true
//					forceUpper    : true, 
		};
			
	 var numericOptions = {
		allowMinus   : false,
		allowThouSep : false
	 };
	 
	 function filtrarCampos(){
			$("#txtCodigoOsinerg").numeric(numericOptions);
			$("#txtRuc").alphanum(constant.valida.alphanum.numeros);
			$("#txtRho").alphanum(codigo);
			$("#txtPlaca").alphanum(codigo);
			$("#txtRazonSocialPropietario").alphanum(constant.valida.alphanum.descrip);
			$("#txtFullDireccion").alphanum(constant.valida.alphanum.descrip);
		}
	 
	 function filtrarCamposBusquedaAvanzada(){
			$("#baTxtCodigoOsinerg").numeric(numericOptions);
			$("#baTxtNroITF").numeric(numericOptions);
			$("#baTxtNroExpediente").numeric(numericOptions);
			$("#baTxtNroRho").alphanum(codigo);
			
			$("#baTxtPlaca").alphanum(codigo);
			$("#baTxtNumeroDocumento").numeric(numericOptions);
			$("#baTxtRazonSocialPropietario").alphanum(constant.valida.alphanum.nombre);
			$("#baTxtRazonSocial").alphanum(constant.valida.alphanum.nombre);
			$("#baTxtFullDireccion").alphanum(constant.valida.alphanum.nombre);
			
		}
			  
	function  crearNuevaUnidadSupervisada(){	
		$("#btnNuevaUnidad").click(function(){
			var URL = baseURL +path+"/nuevaUnidadSupervisada";
			$.get(URL,{ index: 0 },function(data){
			    $("#createContainer").html(data);
			});
		});		
	}		
	function limpiarSimple(){
		$("#busquedaSimpleUnidadSuperisada input[type=text]").each(function( index ) {
			  $(this).val("");
		});
		$("#busquedaSimpleUnidadSuperisada select").each(function( index ) {
			  $(this).val("");
			  $(this).trigger("change");
			  
		});
		
		//------
		 $("#cmbEstado").empty();
		 $('#cmbTipoRevisionSolicitud option[value="0"]').attr("selected", true);
		 $("#cmbTipoRevisionSolicitud").append('<option value="IML">Inspección/Mantenimiento/Limpieza CL</option>'
                             		  + '<option value="PRUEBA DE HERMETICIDAD">Pruebas de Hermeticidad STE</option>'
								      + '<option value="REPRUEBA CILINDRO GNV">Repruebas de Cilindros de GNV</option>'
								      + '<option value="REPRUEBA CILINDRO GNC">Repruebas de Cilindros de GNC</option>'
									  + '<option value="PRUEBA TANQUE GLP">Inspecciones Tanques GLP</option>'
									  + '<option value="INSPECCIONES_TANQUE_GNL">Inspecciones de Tanques de GNL</option>' );
		 $('#cmbEstado option[value="0"]').attr("selected", true);	
		 $("#cmbEstado").append( '<option value="0">-- Seleccione --</option>');							  
		 $('#cmbEstadoRevSol option[value="0"]').attr("selected", true);	 
		 $('#cmbFechaD option[value="0"]').attr("selected", true);
		 $("#cmbFechaD").append( '<option value="PRUEBA DE HERMETICIDAD">Pruebas de Hermeticidad STE</option>'
			      + '<option value="REPRUEBA CILINDRO GNV">Repruebas de Cilindros de GNV</option>'
			      + '<option value="REPRUEBA CILINDRO GNC">Repruebas de Cilindros de GNC</option>'
				  + '<option value="PRUEBA TANQUE GLP">Inspecciones Tanques GLP</option>'
				  + '<option value="INSPECCIONES_TANQUE_GNL">Inspecciones de Tanques de GNL</option>');

		 //------------
		
		// REQ-007 - BITMINDS - Inicios
		$("#idProductoSel").val("");
        // REQ-007 - BITMINDS - Fin
		
		rutaSiguo = "/findUnidadSupervisada";
		metodoSiguo = "POST";
		 
		$("#ruta").val(rutaSiguo);
		$("#metodo").val(metodoSiguo);
		
		busquedaUnidadSupervisada.gridUnidadesSupervisadas();
		
	}	
	function limpiarAvanzado(){
		
		$("#busquedaAvanzadaUnidadSuperisada input[type=text]").each(function( index ) {
			  $(this).val("");
			 
		});
		$("#busquedaAvanzadaUnidadSuperisada select").each(function( index ) {
			  $(this).val("-1");
			  
		});
	}	
	
	
	function botonesLimpiar(){
		$("#btnLimpiar").click(function(){
			$("#txtIdActivP1").val("");
			limpiarSimple();
			 
		}); 
		$("#btnBusquedaAvanzadaLimpiar").click(function(){
			limpiarAvanzado();		
			 
		});
	}	
	
		function dialogBusquedaAvanzada(){		
		dialog('dlgBusquedaAvanzada', null, false, 'dialogBusqueda');		
		$("#btnMostrarDlgBusqAvanzada").click(function(){
			limpiarAvanzado();	
			$('#dlgBusquedaAvanzada').dialog("open");
		});		
		$("#btnBusquedaRegresar").click(function(){
			$('#dlgBusquedaAvanzada').dialog("close");
		});					
		//carga el dialog para busqueda actividad en arbol
		$("#baTxtActividad").click(function(){
			var URL = baseURL +path+"/busquedaSeleccionActividad";
			$.get(URL,{ index: 0 },function(data){
			    $("#createContainer").html(data);
			});
		});
		/*
		$("#baTxtFullDireccion").autocomplete({
	      source: baseURL +path+"/findDireccionesUnidadAutocomplete",
		  appendTo: "#dlgBusquedaAvanzada",
	      minLength: 4,
	      select: function( event, ui ) {
	      }
	    });		
		$("#baTxtRazonSocialPropietario").autocomplete({
	      source: baseURL +path+"/findRazonSocialPropietario",
		  appendTo: "#dlgBusquedaAvanzada",
	      minLength: 4,
	      select: function( event, ui ) {
	      }
	    });
	    */
		
		$("#btnBusquedaAvanzadaFind").click(function(){
			actualizarGridUnidadesSupervisadasAvanzada();
			 
		});
	}	
	
	// Private Methods
	function comboDepartamentos(){
		$('#cmbDepartamento').change(
			function() { 
				$.getJSON(baseURL+path+"/findProvincias", {
					idDepartamento : $(this).val(),
					ajax : 'true'
				}, function(data) {
					var html = '<option value="">--Seleccione--</option>';
					var len = data.length;
					for ( var i = 0; i < len; i++) {
						html += '<option value="' + data[i].idProvincia + '">'
								+ data[i].nombre + '</option>';
					}
					html += '</option>';
					$('#cmbProvincia').html(html);
					html = '<option value="">--Seleccione--</option>';
					$('#cmbDistrito').html(html);
				});
		});
	}
	
	function comboProvincias(){
		$('#cmbProvincia').change(
			function() { 
				$.getJSON(baseURL +path+"/findDistritos", {
					idDepartamento : $("#cmbDepartamento").val(),
					idProvincia : $(this).val(),
					ajax : 'true'
				}, function(data) {
					var html = '<option value="">--Seleccione--</option>';
					var len = data.length;
					for ( var i = 0; i < len; i++) {
						html += '<option value="' + data[i].idDistrito + '">'
								+ data[i].nombre + '</option>';
					}
					html += '</option>';
					$('#cmbDistrito').html(html);
				});
		});
	}
	
	
	function bacomboDepartamentos(){
		$('#baCmbDepartamento').change(
			function() { 
				$.getJSON(baseURL +path+"/findProvincias", {
					idDepartamento : $(this).val(),
					ajax : 'true'
				}, function(data) {
					var html = '<option value="">--Seleccione--</option>';
					var len = data.length;
					for ( var i = 0; i < len; i++) {
						html += '<option value="' + data[i].idProvincia + '">'
								+ data[i].nombre + '</option>';
					}
					html += '</option>';
					$('#baCmbProvincia').html(html);
					html = '<option value="">--Seleccione--</option>';
					$('#baCmbDistrito').html(html);
				});
		});
	}
	

	function bacomboProvincias(){
		$('#baCmbProvincia').change(
			function() { 
				$.getJSON(baseURL +path+"/findDistritos", {
					idDepartamento : $("#baCmbDepartamento").val(),
					idProvincia : $(this).val(),
					ajax : 'true'
				}, function(data) {
					var html = '<option value="">--Seleccione--</option>';
					var len = data.length;
					for ( var i = 0; i < len; i++) {
						html += '<option value="' + data[i].idDistrito + '">'
								+ data[i].nombre + '</option>';
					}
					html += '</option>';
					$('#baCmbDistrito').html(html);
				});
		});
	}

	// REQF-007 - BITMINDS - Inicio
	function cmbSubSector() {
		$("#cmbSector").change(function () {
            if ($("#cmbSector").val() !== "") {
                $.ajax({
                    url: baseURL + path + "/findActividad",
                    type:'post',
                    async:false,
                    data:{
                        idActividadPadre:$('#cmbSector').val()
                    },
                    beforeSend:muestraLoading,
                    success:function(data){
                        ocultaLoading();
                        fill.combo(data,'idActividad','nombre','#cmbSubSector');
                    },
                    error:errorAjax
                });
            } else {
                fill.clean("#cmbSubSector");
                fill.clean("#cmbActividad");
                fill.clean("#cmbAgenteInstalacion");
            }
        });
	}

	function cmbActividad() {
		$("#cmbSubSector").change(function () {
            if ($("#cmbSubSector").val() !== "") {
                $.ajax({
                    url: baseURL + path + "/findActividad",
                    type:'post',
                    async:false,
                    data:{
                        idActividadPadre:$('#cmbSubSector').val()
                    },
                    beforeSend:muestraLoading,
                    success:function(data){
                        ocultaLoading();
                        fill.combo(data,'idActividad','nombre','#cmbActividad');
                    },
                    error:errorAjax
                });
            } else {
                fill.clean("#cmbActividad");
                fill.clean("#cmbAgenteInstalacion");
            }
        });
	}

	function cmbAgenteInstalacion() {
		$("#cmbActividad").change(function () {
            if ($("#cmbActividad").val() !== "") {
                $.ajax({
                    url: baseURL + path + "/findActividad",
                    type:'post',
                    async:false,
                    data:{
                        idActividadPadre:$('#cmbActividad').val()
                    },
                    beforeSend:muestraLoading,
                    success:function(data){
                        ocultaLoading();
                        fill.combo(data,'idActividad','nombre','#cmbAgenteInstalacion');
                    },
                    error:errorAjax
                });
            } else {
                fill.clean("#cmbAgenteInstalacion");
            }
        });
    }

	function caProducto() {
		$('#txtProducto').autocomplete({
			source: function (request, response) {
                $.ajax({
                    url: baseURL + path + "/findProductos",
                    type: 'POST',
                    async: false,
                    data: {
                        nombreLargo: request.term
                    },
                    success: function (data) {
						response($.map(data, function(pn){
							return {
								value: pn.nombreLargo,
								label: pn.nombreLargo,
								id: pn.idProducto
							}
						}));
                    }
                });
            },
			minLength: 2,
			select: function (event, ui) {
				$("#idProductoSel").val(ui.item.id);
			}
		});

    }

	function abrirDialogExportarExcel() {
        var titleDialog = "Exportar"
        var data = {};
        $.ajax({
            url: baseURL + path + "/abrirDialogExportarExcel",
            type:'POST',
            async:false,
            data: data,
            beforeSend:loading.open,
            success:function(data){
                loading.close();
                $("#dialogExportarExcel").html(data);
                $('#dialogExportarExcel').dialog({
                    resizable: false,
                    draggable: true,
                    autoOpen: true,
                    height:"auto",
                    width: "400px",
                    modal: true,
                    dialogClass: 'dialogModal',
                    title: titleDialog,                    
	                open: function( event, ui ) {
	                    pasarDato($("#cmbTipoRevisionSolicitud option:selected").index(), $("#cmbFechaD option:selected").index());
	                    
	                }
                });
            },
            error:errorAjax
        });
	}
    // REQF-007 - BITMINDS - Fin

	function botonesBuscar(){
		 
				
		$("#btnBusquedaNormal").click(function(){
			
	
	 
							
			var filtrosMdiws = 0;
            var filtrosSiguo = 0;		
			var cont_1 = 0;
			var cont_2 = 0;
			
			$('.requerido_1').each(function(i, elem){
              
				if($(elem).val().length > "0" ){

					cont_1++;

					}else{

                     return true;		
					}
				});
			
				if(cont_1 > 0){
					
					event.preventDefault();
					filtrosMdiws = cont_1;				
			    } 

			
		   $('.requerido_2').each(function(i, elem){

				if($(elem).val() != "0" ){
					   cont_2++;
					   
					}else{
               
                    	return true;
					}
				});
		   
			    if(cont_2 > 0){
			    	
					event.preventDefault();
					filtrosSiguo = cont_2;
			    }         			   
 
            if(filtrosMdiws > 0 && filtrosSiguo > 0){ 
//               alert("filtrosMdiws : "+filtrosMdiws);
//               alert("filtrosSiguo : "+filtrosSiguo);
		          ruta= "/filtrarMdiwsSiguo";
				  metodo= "GET";
				  
				  $("#ruta").val(ruta);
				  $("#metodo").val(metodo);
				  
				  actualizarGridUnidadesSupervisadas();
				  
			}else if(filtrosMdiws > 0 && filtrosSiguo == 0){ 

//				  alert("filtrosMdiws : "+filtrosMdiws);
//	              alert("filtrosSiguo : "+filtrosSiguo);
	               
				  ruta= "/findUnidadSupervisada";
				  metodo= "POST";
				  
				  $("#ruta").val(ruta);
				  $("#metodo").val(metodo);
				  
				  actualizarGridUnidadesSupervisadas();
				  
			} else{
				
			    if(filtrosSiguo > 0){ 
//			    	   alert("filtrosMdiws : "+filtrosMdiws);
//		               alert("filtrosSiguo : "+filtrosSiguo);
		               
		               rutaSiguo = rutaSiguo;
		  			 metodoSiguo = metodoSiguo;
		  			 
		  			  $("#ruta").val(rutaSiguo);
					  $("#metodo").val(metodoSiguo);
		  			 
			    	  actualizarGridUnidadesSupervisadas();
			    	
			    } else { 

//			    	alert("filtrosMdiws : "+filtrosMdiws);
//		            alert("filtrosSiguo : "+filtrosSiguo);
			    	
		            ruta= "/findUnidadSupervisada";
					metodo= "POST";
					
					$("#ruta").val(ruta);
					$("#metodo").val(metodo);
					
			    	actualizarGridUnidadesSupervisadas();
			    }
				
		    }
			
		});
		
	}	
	
	function mensajeValidaciones(divMsje,id,mensaje){ 
		$("#"+divMsje).show();
		$("#"+divMsje).html(mensaje);
		$("#"+divMsje).addClass("divAlert");
		$('#'+id).focus();	  
		
	}
	function clearDiv(div){
		$("#"+div).show();
		$("#"+div).html("");
		$("#"+div).removeClass("divAlert");
	}
	
	function actualizarGridUnidadesSupervisadasAvanzada(){
		var codigoOsinerg=$("#baTxtCodigoOsinerg").val();
		var nroPlaca=$("#baTxtPlaca").val();		
		var registroHidrocarburos=$("#baTxtNroRho").val();
		var razonSocial=$("#baTxtRazonSocialPropietario").val();
		var direccionOperativa=$("#baTxtFullDireccion").val();
		var idDepartamento=$("#baCmbDepartamento").val();
		var idProvincia=$("#bacmbProvincia").val();
		var idDistrito=$("#bacmbDistrito").val();
		var expediente=$("#baTxtNroExpediente").val();
		var nroITF=$("#baTxtNroITF").val();
		var nombreUnidad=$("#baTxtRazonSocial").val();
	    var estadoHidrocarburo=$("#baCmbEstadoRHO").val();
	    var tipoRevisionSolicitud = $("#cmbTipoRevisionSolicitud").val();
        var estado = $("#cmbEstadoRevSol").val();
        var estado2 = $("#cmbEstado").val();
        var fecD = $("#cmbFechaD").val();
        var departamento=$("#departamento").val();
		var provincia=$("#provincia").val();
		var distrito=$("#distrito").val();
	    var codigoActividad=$("#baTxtCodigoActividad").val();
	    var tipoDoc=$("#baCmbTipoDocumento").val();
	    var nroDoc=$("#baTxtNumeroDocumento").val();
	    var idAgenteInstalacion = $("#txtIdActivP1").val();

	    if(nroDoc!=""){
	    	if(tipoDoc=="-1"){
	    		mensajeValidaciones("mensajeAlerta","baCmbTipoDocumento","Seleccionar Tipo Documento");
	    		
	    	}
	    	else { $('#dlgBusquedaAvanzada').dialog("close");
	    		clearDiv("mensajeAlerta");
	    	}  
	    }else
	    	{
	    	$('#dlgBusquedaAvanzada').dialog("close");
	    	}
		
//		$("#gridUnidadesSupervisadas").jqGrid('setGridParam',{ postData: { codigoOsinerg: codigoOsinerg,nroPlaca:nroPlaca,registroHidrocarburos:registroHidrocarburos,razonSocial:razonSocial,direccionOperativa:direccionOperativa,idDepartamento:idDepartamento,idProvincia:idProvincia,idDistrito:idDistrito
//			,expediente:expediente,nroITF:nroITF, nombreUnidad:nombreUnidad, estadoHidrocarburo:estadoHidrocarburo, actividad:codigoActividad,tipoDoc:tipoDoc,nroDoc:nroDoc} });
//		$("#gridUnidadesSupervisadas").trigger("reloadGrid");
		
		//////////////////////////////////////////////////////////////
	    
        ruta = $("#ruta").val();
		metodo = $("#metodo").val();
		  
	    if(estado2 != "0"){
	    	$data = { codigoOsinerg: codigoOsinerg,
					   nroPlaca:nroPlaca,
					   registroHidrocarburos:registroHidrocarburos,
					   razonSocial:razonSocial,
					   direccionOperativa:direccionOperativa,
					   idDepartamento:idDepartamento,
					   idProvincia:idProvincia,
					   idDistrito:idDistrito,
					   expediente:expediente,
					   nroITF:nroITF, 
					   nombreUnidad:nombreUnidad, 
					   estadoHidrocarburo:estadoHidrocarburo,
					   tipoRevisionSolicitud : tipoRevisionSolicitud,
				       estado: "off",
				       estado2:estado2,
				       fecD:fecD,
				       departamento:departamento,
					   provincia:provincia,
					   distrito:distrito,
					   actividad:codigoActividad,
					   tipoDoc:tipoDoc,
					   idAgenteInstalacion:idAgenteInstalacion,
					   nroDoc:nroDoc};
	    	
	    } else if(estado != "0"){
	    	$data = { codigoOsinerg: codigoOsinerg,
					   nroPlaca:nroPlaca,
					   registroHidrocarburos:registroHidrocarburos,
					   razonSocial:razonSocial,
					   direccionOperativa:direccionOperativa,
					   idDepartamento:idDepartamento,
					   idProvincia:idProvincia,
					   idDistrito:idDistrito,
					   expediente:expediente,
					   nroITF:nroITF, 
					   nombreUnidad:nombreUnidad, 
					   estadoHidrocarburo:estadoHidrocarburo,
					   tipoRevisionSolicitud : tipoRevisionSolicitud,
				       estado:estado,
					   estado2:"off",
				       fecD:fecD,
				       departamento:departamento,
					   provincia:provincia,
					   distrito:distrito,
					   actividad:codigoActividad,
					   tipoDoc:tipoDoc,
					   idAgenteInstalacion:idAgenteInstalacion,
					   nroDoc:nroDoc};
	    
	    } else {
	    	
	    	//if(fecD == "on"){
	    		
    		var data = {
        			codigoOsinerg: codigoOsinerg,
        			nroPlaca:nroPlaca,
        			registroHidrocarburos:registroHidrocarburos,
        			direccionOperativa:direccionOperativa,
        			idDepartamento:idDepartamento,
        			idProvincia:idProvincia,
        			idDistrito:idDistrito,
        			nombreUnidad:razonSocial,
        			ruc:ruc,
        			// REQF-007 - BITMINDS - Inicio
        			idSector:idSector,
        			idSubSector:idSubSector,
        			idActividad:idActividad,
                    idAgenteInstalacion:idAgenteInstalacion,
                    tipoRevisionSolicitud:tipoRevisionSolicitud,
//                  estado:estado,
//					estado2:"off",
//				    fecD:"on",
                    estado:estado,
					estado2:"off",
				    fecD:fecD,
				    departamento:departamento,
					provincia:provincia,
					distrito:distrito,
                    idComponenteAlmacenamiento:idComponenteAlmacenamiento,
                    numeroSerie:numeroSerie,
                    idProducto:idProducto
                    // REQF-007 - BITMINDS - Fin
        			};	
	    		
//	    	}else{
//        		
//        	var data = {
//        			codigoOsinerg: codigoOsinerg,
//        			nroPlaca:nroPlaca,
//        			registroHidrocarburos:registroHidrocarburos,
//        			direccionOperativa:direccionOperativa,
//        			idDepartamento:idDepartamento,
//        			idProvincia:idProvincia,
//        			idDistrito:idDistrito,
//        			nombreUnidad:razonSocial,
//        			ruc:ruc,
//        			// REQF-007 - BITMINDS - Inicio
//        			idSector:idSector,
//        			idSubSector:idSubSector,
//        			idActividad:idActividad,
//                    idAgenteInstalacion:idAgenteInstalacion,
//                    tipoRevisionSolicitud:tipoRevisionSolicitud,
//                    estado:estado,
//					estado2:"off",
//				    fecD:"off",
//				    departamento:departamento,
//					provincia:provincia,
//					distrito:distrito,
//                    idComponenteAlmacenamiento:idComponenteAlmacenamiento,
//                    numeroSerie:numeroSerie,
//                    idProducto:idProducto
//                    // REQF-007 - BITMINDS - Fin
//        			};
//        	}
	  
        }
		
		///////////////////////////////////////////////////////////////
		$.post(baseURL  + path + ruta, $data, function(data) {
			if (data.resultado === 0) {
				$("#gridUnidadesSupervisadas").trigger("reloadGrid");
			} else {
				mensajeGrowl("error", "Error", data.mensaje);
			}
		});		
		
	}
	
	function actualizarGridUnidadesSupervisadas(){
		/* OSINE_SFS-598 - RSIS 04 - Inicio */
		busquedaUnidadSupervisada.gridUnidadesSupervisadas();
		
	   /* $(window).bind('resize', function() {
		   $("#gridUnidadesSupervisadas").setGridWidth($(window).width()-40);
		}).trigger('resize');*/
//		var codigoOsinerg=$("#txtCodigoOsinerg").val();
//		var nroPlaca=$("#txtPlaca").val();
//		var registroHidrocarburos=$("#txtRho").val();
//		var razonSocial=$("#txtRazonSocialPropietario").val();
//		var direccionOperativa=$("#txtFullDireccion").val();
//		var idDepartamento=$("#cmbDepartamento").val();
//		var idProvincia=$("#cmbProvincia").val();
//		var idDistrito=$("#cmbDistrito").val();
//		var expediente="";
//		var nroITF="";
//		var nombreUnidad="";
//	    var estadoHidrocarburo="";
//	    var codigoActividad="";
//	    var tipoDoc="";
//	    var nroDoc="";
//
//	    //////////////////////////////////////////////////////////////
//		$data = { codigoOsinerg: codigoOsinerg,
//				   nroPlaca:nroPlaca,
//				   registroHidrocarburos:registroHidrocarburos,
//				   /* OSINE_SFS-598 - RSIS 04 - Inicio */
//				   //razonSocial:razonSocial,
//				   /* OSINE_SFS-598 - RSIS 04 - Fin */
//				   direccionOperativa:direccionOperativa,
//				   idDepartamento:idDepartamento,
//				   idProvincia:idProvincia,
//				   idDistrito:idDistrito,
//				   expediente:expediente,
//				   nroITF:nroITF, 
//				   /* OSINE_SFS-598 - RSIS 04 - Inicio */
//				   //nombreUnidad:nombreUnidad,
//				   nombreUnidad:razonSocial, 
//				   /* OSINE_SFS-598 - RSIS 04 - Fin */
//				   estadoHidrocarburo:estadoHidrocarburo, 
//				   actividad:codigoActividad,
//				   tipoDoc:tipoDoc,
//				   nroDoc:nroDoc};
//		
//		$.post(baseURL  + path + "/findUnidadSupervisada", $data, function(data) {
//			if (data.resultado === 0) {
//				$("#gridUnidadesSupervisadas").trigger("reloadGrid");
//			} else {
//				mensajeGrowl("error", "Error", data.mensaje);
//			}
//		});	

//		$("#gridUnidadesSupervisadas").jqGrid('setGridParam',{ postData: { codigoOsinerg: codigoOsinerg,nroPlaca:nroPlaca,registroHidrocarburos:registroHidrocarburos,razonSocial:razonSocial,direccionOperativa:direccionOperativa,idDepartamento:idDepartamento,idProvincia:idProvincia,idDistrito:idDistrito
//			,expediente:expediente,nroITF:nroITF, nombreUnidad:nombreUnidad, estadoHidrocarburo:estadoHidrocarburo, actividad:codigoActividad,tipoDoc:tipoDoc,nroDoc:nroDoc} });
//		$("#gridUnidadesSupervisadas").trigger("reloadGrid");
		/* OSINE_SFS-598 - RSIS 04 - Fin */
	}	
	

	
	function gridUnidadesSupervisadas(){	
		/* OSINE_SFS-598 - RSIS 06 - Inicio */		
		var codigoOsinerg=$("#txtCodigoOsinerg").val();
		var nroPlaca=$("#txtPlaca").val();
		var registroHidrocarburos=$("#txtRho").val();
		var razonSocial=$("#txtRazonSocialPropietario").val();
		var direccionOperativa=$("#txtFullDireccion").val();
		var idDepartamento=$("#cmbDepartamento").val();
		var idProvincia=$("#cmbProvincia").val();
		var idDistrito=$("#cmbDistrito").val();
		var ruc=$("#txtRuc").val();
        // REQF-007 - BITMINDS - Inicio
		var idSector = $("#cmbSector").val();
		var idSubSector = $("#cmbSubSector").val();
        var idActividad = $("#cmbActividad").val();
        //var idAgenteInstalacion = $("#cmbAgenteInstalacion").val();
        var idAgenteInstalacion = $("#txtIdActivP1").val();
        var idComponenteAlmacenamiento = $("#cmbComponenteAlmacenamiento").val();
        var tipoRevisionSolicitud = $("#cmbTipoRevisionSolicitud").val();
        var estado = $("#cmbEstadoRevSol").val();
        var estado2 = $("#cmbEstado").val();
        var fecD = $("#cmbFechaD").val();
        var departamento=$("#departamento").val();
		var provincia=$("#provincia").val();
		var distrito=$("#distrito").val();
        var numeroSerie = $("#txtNumSerie").val();
        var idProducto = $("#idProductoSel").val();
        // REQF-007 - BITMINDS - Fin
     	
        ruta = $("#ruta").val();
		metodo = $("#metodo").val();
		
        if(estado2 != "0"){
        	var data = {
        			codigoOsinerg: codigoOsinerg,
        			nroPlaca:nroPlaca,
        			registroHidrocarburos:registroHidrocarburos,
        			direccionOperativa:direccionOperativa,
        			idDepartamento:idDepartamento,
        			idProvincia:idProvincia,
        			idDistrito:idDistrito,
        			nombreUnidad:razonSocial,
        			ruc:ruc,
        			// REQF-007 - BITMINDS - Inicio
        			idSector:idSector,
        			idSubSector:idSubSector,
        			idActividad:idActividad,
                    idAgenteInstalacion:idAgenteInstalacion,
                    tipoRevisionSolicitud:tipoRevisionSolicitud,
                    estado:"off",
                    estado2:estado2,
                    fecD:fecD,
                   // fecD:"off",
                    departamento:departamento,
					provincia:provincia,
					distrito:distrito,
                    idComponenteAlmacenamiento:idComponenteAlmacenamiento,
                    numeroSerie:numeroSerie,
                    idProducto:idProducto
                    // REQF-007 - BITMINDS - Fin
        			};
        }else if(estado != "0"){
        	
        	var data = {
        			codigoOsinerg: codigoOsinerg,
        			nroPlaca:nroPlaca,
        			registroHidrocarburos:registroHidrocarburos,
        			direccionOperativa:direccionOperativa,
        			idDepartamento:idDepartamento,
        			idProvincia:idProvincia,
        			idDistrito:idDistrito,
        			nombreUnidad:razonSocial,
        			ruc:ruc,
        			// REQF-007 - BITMINDS - Inicio
        			idSector:idSector,
        			idSubSector:idSubSector,
        			idActividad:idActividad,
                    idAgenteInstalacion:idAgenteInstalacion,
                    tipoRevisionSolicitud:tipoRevisionSolicitud,
                    estado:estado,
                    estado2:"off",
                    fecD:fecD,
                    departamento:departamento,
					provincia:provincia,
					distrito:distrito,                  
                    idComponenteAlmacenamiento:idComponenteAlmacenamiento,
                    numeroSerie:numeroSerie,
                    idProducto:idProducto
                    // REQF-007 - BITMINDS - Fin
        			};
        
        } else {
        	
//        	if(fecD == "on"){
//        		
        		var data = {
            			codigoOsinerg: codigoOsinerg,
            			nroPlaca:nroPlaca,
            			registroHidrocarburos:registroHidrocarburos,
            			direccionOperativa:direccionOperativa,
            			idDepartamento:idDepartamento,
            			idProvincia:idProvincia,
            			idDistrito:idDistrito,
            			nombreUnidad:razonSocial,
            			ruc:ruc,
            			// REQF-007 - BITMINDS - Inicio
            			idSector:idSector,
            			idSubSector:idSubSector,
            			idActividad:idActividad,
                        idAgenteInstalacion:idAgenteInstalacion,
                        tipoRevisionSolicitud:tipoRevisionSolicitud,
//                        estado:estado,
//                        estado2:"off",
//                        fecD:"on",
                        estado:estado,
 					    estado2:"off",
 				        fecD:fecD,
                        departamento:departamento,
    					provincia:provincia,
    					distrito:distrito,                   
                        idComponenteAlmacenamiento:idComponenteAlmacenamiento,
                        numeroSerie:numeroSerie,
                        idProducto:idProducto
                        // REQF-007 - BITMINDS - Fin
            			};
//        		
//        	}else{
        		
//        		var data = {
//            			codigoOsinerg: codigoOsinerg,
//            			nroPlaca:nroPlaca,
//            			registroHidrocarburos:registroHidrocarburos,
//            			direccionOperativa:direccionOperativa,
//            			idDepartamento:idDepartamento,
//            			idProvincia:idProvincia,
//            			idDistrito:idDistrito,
//            			nombreUnidad:razonSocial,
//            			ruc:ruc,
//            			// REQF-007 - BITMINDS - Inicio
//            			idSector:idSector,
//            			idSubSector:idSubSector,
//            			idActividad:idActividad,
//                        idAgenteInstalacion:idAgenteInstalacion,
//                        tipoRevisionSolicitud:tipoRevisionSolicitud,
//                        estado:estado,
//                        estado2:"off",
//                        departamento:departamento,
//    					provincia:provincia,
//    					distrito:distrito,                   
//                        idComponenteAlmacenamiento:idComponenteAlmacenamiento,
//                        numeroSerie:numeroSerie,
//                        idProducto:idProducto
                        // REQF-007 - BITMINDS - Fin
//            			};
//        	}
        	
        }
//        	
		
		// REQF-001 - BITMINDS - Inicio
		var nombres = ['Id', 'C&Oacute;DIGO OSINERGMIN','REGISTRO DE HIDROCARBURO', 'PLACA', 'ACTIVIDAD', 'AGENTE Y/O INSTALACI&Oacute;N', 'R.U.C.', 'RAZ&Oacute;N SOCIAL','DIRECCI&Oacute;N OPERATIVA', 'UBIGEO'];
	    var columnas = [
	        { name : "idUnidadSupervisada", sortable : false, hidden:true, align : "center" },
			{ name : "codigoOsinergmin", width : 90, sortable : false, align : "center" },
			{ name : "nroRegistroHidrocarburo", width : 110, sortable : false, align : "center" },
			{ name : "nroPlaca", hidden:true, sortable : false, align : "left" },
			{ name : "actividadPadre", width : 190, sortable : false, align : "left" },
			{ name : "actividad", width : 190, sortable : false, align : "left" },
			{ name : "ruc", width : 80, sortable : false, align : "center" },
			{ name : "nombreUnidad", width : 260, sortable : false, align : "left" },
			{ name : "direccion", width : 280, sortable : false, align : "left" },
			{ name : "Ubigeo", width : 220, sortable : false, align : "center", formatter:"concatenarUbigeo" }
	    ];
	    // REQF-001 - BITMINDS - Fin
	    var nombreGrid="UnidadesSupervisadas";
	    var url = baseURL +path+ ruta;
	     
	    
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
            postData: data,
            hidegrid: false,
            rowNum: 10,
            mtype:metodo,
            pager: "#paginacion"+nombreGrid,
            emptyrecords: "No se encontraron resultados",
            recordtext: "{0} - {1}",
            loadtext: "Cargando",
            colNames: nombres,
            colModel: columnas,
            width: "100%",
            height: "auto",
            viewrecords: true,
            caption: "LISTADO DE UNIDADES OPERATIVAS",
            jsonReader: { root: "filas", page: "pagina", total: "total", records: "registros", repeatitems: false, id: "idUnidadSupervisada" },
            onSelectRow: function(rowid, status) {
            },
            onRightClickRow: function(rowid, iRow, iCol, e) {
            	fila = grid.getRowData(rowid);
            	//$("#linkGenerarDocumento").attr("href", baseURL + 'pages/unidadSupervisada/descargarDocumento?idUnidadSupervisada=' + fila.idUnidadSupervisada + '&tipo=MO');
				$("#linkVerUnidadSupervisada").attr('onClick', "busquedaUnidadSupervisada.verUnidadSupervisada("+fila.idUnidadSupervisada+")");
	        	$("#linkEditarUnidadSupervisada").attr('onClick', "busquedaUnidadSupervisada.editarUnidadSupervisada("+fila.idUnidadSupervisada+")");
	        	$("#linkEliminarUnidadSupervisada").attr('onClick', "busquedaUnidadSupervisada.eliminarUnidadSupervisada("+fila.idUnidadSupervisada+")");

	                        
                if($('#divEnlaceTagConsultarUnidadSupervisada input').html()!=null){
                    $('#contextMenuUnidadSupervisada li a[value="CO-UNIDADOPERATIVA"]').html($('#divEnlaceTagConsultarUnidadSupervisada').html());
                } else {  
                    $('#contextMenuUnidadSupervisada li a[value="CO-UNIDADOPERATIVA"]').remove();
                }
                
                if($('#divEnlaceTagEditarUnidadSupervisada input').html()!=null){
                    $('#contextMenuUnidadSupervisada li a[value="MO-UNIDADOPERATIVA"]').html($('#divEnlaceTagEditarUnidadSupervisada').html());
                } else {  
                    $('#contextMenuUnidadSupervisada li a[value="MO-UNIDADOPERATIVA"]').remove();
                }
                
                if($('#divEnlaceTagEliminarUnidadSupervisada input').html()!=null){
                    $('#contextMenuUnidadSupervisada li a[value="EL-UNIDADOPERATIVA"]').html($('#divEnlaceTagEliminarUnidadSupervisada').html());
                } else {  
                    $('#contextMenuUnidadSupervisada li a[value="EL-UNIDADOPERATIVA"]').remove();
                }
                if($("#contextMenuUnidadSupervisada a").length==0){
            		$('#contextMenuUnidadSupervisada').parent().css('opacity',0);
            	}
            },
            loadComplete: function(data){
            	$('#contextMenuUnidadSupervisada').parent().css('opacity',1);
            	$('#contextMenuUnidadSupervisada').parent().remove();
                $('#divContextMenuUnidadSupervisada').html("<ul id='contextMenuUnidadSupervisada'>"
                		+"<li><a id='linkVerUnidadSupervisada' value='CO-UNIDADOPERATIVA' data-icon='ui-icon-search' title='Consultar Unidad Operativa'>Consultar</a></li>"
            			+"<li><a id='linkEditarUnidadSupervisada' value='MO-UNIDADOPERATIVA' data-icon='ui-icon-pencil' title='Editar Unidad Operativa'>Editar</a></li>"
            			//+ "<li><a id='linkGenerarDocumento'  target='_blank' data-icon='ui-icon-search' title='Descargar'>Ficha T&eacutecnica</a></li>"
            			+ "<li><a id='linkEliminarUnidadSupervisada' value='EL-UNIDADOPERATIVA' target='_blank' data-icon='ui-icon-trash' title='Eliminar'>Eliminar</a></li>"
                    + "</ul>");
                $('#contextMenuUnidadSupervisada').puicontextmenu({
                    target: $('#grid'+nombreGrid)
                });
                
                $(window).bind('resize', function() {
             	   $("#gridUnidadesSupervisadas").setGridWidth($(window).width()-40);             	   
             	}).trigger('resize');
                
            	var rolName = document.getElementById("rolName").value;

            	if(rolName === 'ADMINISTRADOR SIGUO'){
                // REQF-007 - BITMINDS - Inicio
				if ($('#jqGridButtonDiv').length === 0) {
                    $('.ui-jqgrid-title').after('<div id="jqGridButtonDiv"><button id="btnExportResExcel" type="button" class="titlebutton ui-button ui-widget ui-state-default ui-corner-all '+
                        'ui-button-text-only" role="button">Exportar Resultado a Excel</button></div>');
                    $("#btnExportResExcel").click(function(){
                        busquedaUnidadSupervisada.abrirDialogExportarExcel();
                    });
				}
            	}
                
                // REQF-007 - BITMINDS - Fin
            }
        });
	}	

	function verUnidadSupervisada(idUnidadSupervisada){
		/* OSINE_SFS-598 - RSIS 04 - Inicio */
		$.redirect(baseURL+'pages/unidadSupervisada/componente', {idUnidad:idUnidadSupervisada, tipo:'CO'});
		//redir(baseURL+"pages/unidadSupervisada/detalle?unidadSupervisada="+idUnidadSupervisada);
		/* OSINE_SFS-598 - RSIS 04 - Fin */
	}	
	function editarUnidadSupervisada(idUnidadSupervisada){
		/* OSINE_SFS-598 - RSIS 04 - Inicio */
		$.redirect(baseURL+'pages/unidadSupervisada/componente', {idUnidad:idUnidadSupervisada, tipo:'MO'});
		//redir(baseURL+"pages/unidadSupervisada/editar?unidadSupervisada="+idUnidadSupervisada);
		/* OSINE_SFS-598 - RSIS 04 - Fin */		
	}
	
	function formularioBusqueda(){
		/*$("#txtFullDireccion").autocomplete({
	      source: baseURL +"pages/unidadSupervisada//findDireccionesUnidadAutocomplete",
//	      appendTo: "#dialogNuevoCertificado",
	      minLength: 4,
	      select: function( event, ui ) {
	      }
	    });
		$("#txtRazonSocialPropietario").autocomplete({
	      source: baseURL +"pages/unidadSupervisada//findRazonSocialPropietario",
//		      appendTo: "#dialogNuevoCertificado",
	      minLength: 4,
	      select: function( event, ui ) {
	      }
	    });*/
	}	
	function trazabilidad(){
		$("#btnTrazabilidad").click(function(){
			if(idUnidadSupervisada == -1){
				mensajeGrowl("error", "Error", "Debe seleccionar una Unidad Supervisada");
			}else{
				redir(baseURL+"pages/unidadSupervisada/trazabilidad?unidadSupervisada="+idUnidadSupervisada);
			}
		});		
	}	
	
	function obtenerUnidadSupervisada(rowd_id){
		idUnidadSupervisada = rowd_id;
	}
        	
	return {
		gridUnidadesSupervisadas: gridUnidadesSupervisadas,
		botonesLimpiar: botonesLimpiar,
		dialogBusquedaAvanzada: dialogBusquedaAvanzada,
		botonesBuscar: botonesBuscar,
		crearNuevaUnidadSupervisada : crearNuevaUnidadSupervisada,
		verUnidadSupervisada: verUnidadSupervisada,
		editarUnidadSupervisada: editarUnidadSupervisada,
		eliminarUnidadSupervisada: eliminarUnidadSupervisada,
		formularioBusqueda: formularioBusqueda,
		comboDepartamentos:comboDepartamentos,
		bacomboDepartamentos:bacomboDepartamentos,
		comboProvincias:comboProvincias,
		bacomboProvincias:bacomboProvincias,
		formularioBusqueda: formularioBusqueda,	
		trazabilidad:trazabilidad,
		obtenerUnidadSupervisada:obtenerUnidadSupervisada,
		filtrarCampos:filtrarCampos,
		filtrarCamposBusquedaAvanzada:filtrarCamposBusquedaAvanzada,
		// REQF-007 - BITMINDS - Inicio
        cmbSubSector:cmbSubSector,
        cmbActividad:cmbActividad,
        cmbAgenteInstalacion:cmbAgenteInstalacion,
        caProducto:caProducto,
        abrirDialogExportarExcel:abrirDialogExportarExcel
        // REQF-007 - BITMINDS - Fin
	};		
})();

/* OSINE_SFS-598 - RSIS 06 - Inicio */
jQuery.extend($.fn.fmatter, { 
	concatenarUbigeo: function(cellvalue, options, rowdata) {    	
		var html ="";
		if(rowdata.direccionUnidadsupervisada!=null){
			var departamento=rowdata.direccionUnidadsupervisada.departamento.nombre;
			var provincia=rowdata.direccionUnidadsupervisada.provincia.nombre;
			var distrito=rowdata.direccionUnidadsupervisada.distrito.nombre;
			if(departamento!=null){
				html=departamento;
				if(provincia!=null){
					html+=" - " + provincia;
					if(distrito!=null){
						html+=" - " + distrito;
					}
				}
			}
		}else{
			var departamento=rowdata.departamento;
			var provincia=rowdata.provincia;
			var distrito=rowdata.distrito;
			if(departamento!=null){
				html=departamento;
				if(provincia!=null){
					html+=" - " + provincia;
					if(distrito!=null){
						html+=" - " + distrito;
					}
				}
			}
			
		}
		return html; 
    }
}); 
/* OSINE_SFS-598 - RSIS 06 - Fin */

let idUnidadParaEliminar = null;

function eliminarUnidadSupervisada(idUnidadSupervisada) {
    idUnidadParaEliminar = idUnidadSupervisada;
    document.getElementById("modalConfirmacion").style.display = "flex";
}

function cerrarModal() {
    document.getElementById("modalConfirmacion").style.display = "none";
    idUnidadParaEliminar = null;
}

function confirmarEliminar() {
    if (idUnidadParaEliminar != null) {
        // Redirecciona con los parámetros
        const form = document.createElement("form");
        form.method = "POST";
        form.action = baseURL + "pages/unidadSupervisada/componenteEliminar";

        const inputId = document.createElement("input");
        inputId.type = "hidden";
        inputId.name = "idUnidad";
        inputId.value = idUnidadParaEliminar;

        const inputTipo = document.createElement("input");
        inputTipo.type = "hidden";
        inputTipo.name = "tipo";
        inputTipo.value = "EL";

        form.appendChild(inputId);
        form.appendChild(inputTipo);
        document.body.appendChild(form);
        form.submit();
    }

    cerrarModal();
    setTimeout(() => {
    botonRegresar();
    }, 3000); 
}


function botonRegresar(){
		var URL = baseURL + "pages/unidadSupervisada/";
		redir(URL);
}

$(function(){		
	busquedaUnidadSupervisada.gridUnidadesSupervisadas();
	busquedaUnidadSupervisada.botonesLimpiar();
	busquedaUnidadSupervisada.dialogBusquedaAvanzada();
	busquedaUnidadSupervisada.botonesBuscar();
	busquedaUnidadSupervisada.crearNuevaUnidadSupervisada(); 
	busquedaUnidadSupervisada.formularioBusqueda();		
	busquedaUnidadSupervisada.comboDepartamentos();
	busquedaUnidadSupervisada.bacomboDepartamentos();
	busquedaUnidadSupervisada.comboProvincias();
	busquedaUnidadSupervisada.bacomboProvincias();
	busquedaUnidadSupervisada.filtrarCampos();
	busquedaUnidadSupervisada.filtrarCamposBusquedaAvanzada();
    busquedaUnidadSupervisada.trazabilidad();
    // REQF-007 - BITMINDS - Inicio
    busquedaUnidadSupervisada.cmbSubSector(),
	busquedaUnidadSupervisada.cmbActividad(),
	busquedaUnidadSupervisada.cmbAgenteInstalacion(),
	busquedaUnidadSupervisada.caProducto();
    // REQF-007 - BITMINDS - Fin
});