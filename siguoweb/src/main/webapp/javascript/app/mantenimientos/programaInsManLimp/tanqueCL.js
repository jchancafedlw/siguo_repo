var titulo ="";
var cod_osinergIML = "";
var contador;

$(function() {
	fechaActual();
	initInicioTanqueCL();
	consultarTanqueCL();
});

function Verificar(mensaje){
	
	bootbox.alert({
		  title: "AVISO",
		message: mensaje,
		callback: function () {
			
		}
	})
}

function initInicioTanqueCL(){ 
	$('body').off('click', '.ConsultarE');
	cod_osinergIML = $("#codigoOsinergmin").val();
	
	$("#codigoOsinergmin").val(cod_osinergIML);
	
	$("#txtFiltroBusqueda").attr('disabled','disabled');
	
	$("#btnExportar").click(function(){
		pasarDatosTablaIML();		
    });
	
	$('body').on('click', '.InformeEstado',function(){
		
	    $('#Informacion').modal('show');
		
	    abrirInformacion();

		    var cadena = $(this).attr("id");
       var arrayCadena = cadena.split("%");
    	
    	var idProgramacion = arrayCadena[0];
    	        var estado = arrayCadena[1];
    	  var tipoRevision = arrayCadena[2];
    	        
    	consultarEstado(idProgramacion,estado,tipoRevision);
    	
	});
	
    $('#btnBuscar').click(function(){
    	var unidadSupervisada= $("#idUnidadSupervisada").val();
    	listarTanqueCL(0,unidadSupervisada);
    	$("#tablitaIML tr").remove();
    });
    
    $('#btnNuevo').click(function(){
				 		
      	$('#Programacion').modal('show');

        abrirFrmIndivualMasiva();
    	
    	var Rpt = 'HABILITAR';

    	var idAlmacenamiento = $("#idAlmacenamiento").val();
    	var codigoOsinergmin = $("#codigoOsinergmin").val();
    	var idUnidadSupervisada = $("#idUnidadSupervisada").val();

    	enviarValores(idAlmacenamiento,codigoOsinergmin,idUnidadSupervisada);
    	bloquearDesbloquearCampos(Rpt);
 
    });
    
    $('body').on('click', '.ConsultarProgramacion',function(){
		
    	$('#Programacion').modal('show');
		
    	abrirFrmIndivualMasiva();
    	
    	var Rpt = 'DESHABILITAR';
    	
    	var cadena= $(this).attr("id");
    	var arrayCadena = cadena.split("%");
    	
    	var idProgramacion = arrayCadena[0];
    	var tipoProgramacion = arrayCadena[1];
    	var tipoRevision = arrayCadena[2];
    	var fechaProgramacion = arrayCadena[3];
    	var unidadAlmacenamiento = arrayCadena[4];
    	var idCompartimiento = arrayCadena[5];
    	var numeroSerie = arrayCadena[6];
    	
    	bloquearDesbloquearCampos(Rpt);
    	cargarCamposProgramacionIndividual(idProgramacion, tipoProgramacion, tipoRevision,fechaProgramacion,unidadAlmacenamiento,idCompartimiento,numeroSerie);

    });
    
    $('body').on('click', '.ConsultarC',function(){
		
    	$('#Cancelar').modal('show');
		
    	abrirFrmCancelar();
    	
    	var Rpt = 'DESHABILITAR';
    	var idProgramacion= $(this).attr("id");

    	bloquearDesbloquearCamposCancelacion(Rpt);
    	cargarCamposCancelacion(idProgramacion);

    });
    
   $('body').on('click', '.ConsultarE',function(){
	    $('#ResultRevision').modal('show');
		
	    var titulo ="";	
	    
    	var Rpt = 'DESHABILITAR';

    	var cadena= $(this).attr("id");
    	var arrayCadena = cadena.split("%");
    	
    	var idProgramacion = arrayCadena[0];
    	var numeroProgramacion= arrayCadena[1];
    	var unidadAlmacenamiento= arrayCadena[2];
    	var tipoRevision= arrayCadena[3];
    	var idCompartimiento= arrayCadena[4];
    	var idUnidadSupervisada= arrayCadena[5];
    	var idResultadoRevision= arrayCadena[6];
    	var fechaInicio= arrayCadena[7];
    	var fechaFin= arrayCadena[8];
    	var fechaProgramacion= arrayCadena[9];
    	var resultadoRevision= arrayCadena[10];    	
    	var fechaCreacion= arrayCadena[11];
    	
		if(tipoRevision.toUpperCase()=='I'){
            titulo ="RESULTADO DE INSPECCIÓN";
        }else if(tipoRevision.toUpperCase()=='M'){
            titulo ="RESULTADO DE MANTENIMIENTO";
        }else if(tipoRevision.toUpperCase()=='L'){    	
           	titulo ="RESULTADO DE LIMPIEZA";	
        }
        
        $("#titulo_modal_1").text(titulo);
	    abrirFrmRevision();
    	
    	informacionResultadoRevision(idProgramacion,numeroProgramacion,unidadAlmacenamiento,tipoRevision,idCompartimiento,idUnidadSupervisada,idResultadoRevision,fechaInicio,fechaFin,fechaProgramacion,resultadoRevision,fechaCreacion,"CONSULTA");
    	bloquearDesbloquearCamposResultadoRevision(Rpt);
    });
    
   $('body').on('click', '.RegistrarE',function(){
       	
    	$("#ResultRevision").modal("show");
		var titulo ="";
		
	   	var estado = "EN_REGISTRO";
	
	   	var cadena= $(this).attr("id");
	   	var arrayCadena = cadena.split("%");
	   	
	   	var idProgramacion = arrayCadena[0];
	   	var numeroProgramacion= arrayCadena[1];
	   	var unidadAlmacenamiento= arrayCadena[2];
	   	var tipoRevision= arrayCadena[3];
	   	var idCompartimiento= arrayCadena[4];
	   	var idUnidadSupervisada= arrayCadena[5];
	   	var idResultadoRevision= arrayCadena[6];
	   	var fechaInicio= arrayCadena[7];
	   	var fechaFin= arrayCadena[8];
		var fechaProgramacion= arrayCadena[9];
		var resultadoRevision= arrayCadena[10];
    	var fechaCreacion= arrayCadena[11];
		var idPersonaJuridica= arrayCadena[12];
		var flagPersona= arrayCadena[13];
		// var tipoRevision = arrayCadena[14];
		
		if(tipoRevision.toUpperCase()=='I'){
            titulo ="REGISTRO DE RESULTADO DE INSPECCIÓN";
        }else if(tipoRevision.toUpperCase()=='M'){
            titulo ="REGISTRO DE RESULTADO DE MANTENIMIENTO";
        }else if(tipoRevision.toUpperCase()=='L'){    	
           	titulo ="REGISTRO DE RESULTADO DE LIMPIEZA";	
        }
        $("#titulo_modal_1").text(titulo);
	    abrirFrmRevision();

	   	informacionResultadoRevision(idProgramacion,numeroProgramacion,unidadAlmacenamiento,tipoRevision,idCompartimiento,idUnidadSupervisada,idResultadoRevision,fechaInicio,fechaFin,fechaProgramacion,resultadoRevision,fechaCreacion,estado,idPersonaJuridica,flagPersona);
	   	continuarRegistroResultadoRevision(estado,idResultadoRevision);
	   	
    });

    $('body').on('click', '.Cancelar',function(){
		
		$('#Cancelar').modal('show');
		
    	abrirFrmCancelar();
    	
    	var cadena= $(this).attr("id");
    	var arrayCadena = cadena.split("%");
    	
    	    var idProgramacion = arrayCadena[0];
    	 var estadoCancelacion = arrayCadena[1];
    	var unidadSupervisadaC = arrayCadena[2];
    	 var fechaProgramacion = arrayCadena[3];
    	
    	enviarDatosFrmCancelacion(idProgramacion,estadoCancelacion,unidadSupervisadaC,fechaProgramacion);
    	
    });
    
    $('body').on('click', '.Reprogramar',function(){
		
		$('#Reprogramar').modal('show');
		
    	abrirFrmReprogramar();
    	
    	var cadena= $(this).attr("id");
    	var arrayCadena = cadena.split("%");
    	
    	var idProgramacion       = arrayCadena[0];
    	var estadoReprogramacion = arrayCadena[1];
    	var IdUnidadSupervisada  = arrayCadena[2];
    	var idCompartimiento     = arrayCadena[3];
    	var tipoRevision         = arrayCadena[4];
    	var tipoProgramacion     = arrayCadena[5];
    	var numeroProgramacion   = arrayCadena[6];
    	var fechaProgramacion 	 = arrayCadena[7];

    	enviarDatosFrmReprogramacion(idProgramacion,estadoReprogramacion,IdUnidadSupervisada,idCompartimiento,tipoRevision,tipoProgramacion,numeroProgramacion, fechaProgramacion);
    	
    });
        
    $('body').on('click', '.Registrar',function(){ 
    	
    	$("#ResultRevision").modal("show");
    	var estado="NUEVO_REGISTRO";
    	var titulo="";
    	
    	var cadena= $(this).attr("id");
    	var arrayCadena = cadena.split("%");
    	
    	var idProgramacion = arrayCadena[0];
    	var numeroProgramacion= arrayCadena[1];
    	var unidadAlmacenamiento= arrayCadena[2];
    	var tipoRevision= arrayCadena[3];
    	var idCompartimiento= arrayCadena[4];
    	var idUnidadSupervisada= arrayCadena[5];
    	var fechaProgramacion= arrayCadena[6];
    	var fechaCreacion= arrayCadena[7];
    	// var tipoRevision = arrayCadena[8];
    	
    	if(tipoRevision.toUpperCase()=='I'){
            titulo ="REGISTRO DE RESULTADO DE INSPECCIÓN";
        }else if(tipoRevision.toUpperCase()=='M'){
            titulo ="REGISTRO DE RESULTADO DE MANTENIMIENTO";
        }else if(tipoRevision.toUpperCase()=='L'){    	
           	titulo ="REGISTRO DE RESULTADO DE LIMPIEZA";	
        }

        abrirFrmRevision();
	  	$("#titulo_modal_1").text(titulo); 
	  	
    	informacionProgramacion(idProgramacion,numeroProgramacion,unidadAlmacenamiento,tipoRevision,idCompartimiento,idUnidadSupervisada,fechaProgramacion,estado,fechaCreacion);
    	
    });
    
$('#cmbTipoBusqueda').on('change', function() {
    	
    	var unidadSupervisada= $("#idUnidadSupervisada").val();
       	
       	var valorOption = $(this).val();
       	
       	if(valorOption == '5'){
           	
       		$("#txtFiltroBusqueda").val("");
       		$("#txtFiltroBusqueda").attr('disabled','disabled');
			$("#estado").show();
			$("#resultado").hide();
       		
	        listarTanqueCL(0,unidadSupervisada);
	        
			$('#cmbEstadoPrincipal').empty();
       		$('#cmbEstadoPrincipal').append('<option value="">--Seleccione--</option>'+
			                                '<option value="1">PROGRAMADO</option>'+
			                                '<option value="2">REPROGRAMADO</option>'+
											'<option value="3">CANCELADO</option>'+
											'<option value="4">EN REGISTRO</option>'+
											'<option value="5">FINALIZADO</option>');
       		$('#cmbEstadoPrincipal option[value=""]').attr("selected", true);
		    $('#cmbEstadoPrincipal').attr('disabled', 'disabled');
		    $('#txtFiltroBusqueda').attr('disabled', 'disabled');
		    
       	}else if(valorOption == '4'){
       		
       		$("#txtFiltroBusqueda").val("");
       		$("#txtFiltroBusqueda").attr('disabled','disabled');
			$("#resultado").show();
			$("#estado").hide();
			$('#cmbResultado option[value=""]').attr("selected", true);
			
       		
       		$('#cmbResultado').empty();
       		$('#cmbResultado').append('<option value="">--Seleccione--</option>'+
			                                '<option value="1">CONFORME</option>'+
			                                '<option value="2">TOMAR ACCION</option>');

       		
	    }else{
			
			$("#estado").show();
			$("#resultado").hide();
	    	
	    	$("#txtFiltroBusqueda").removeAttr('disabled');
	    	
			$('#cmbEstadoPrincipal').empty();
       		$('#cmbEstadoPrincipal').append('<option value="">--Seleccione--</option>'+
			                                '<option value="1">PROGRAMADO</option>'+
			                                '<option value="2">REPROGRAMADO</option>'+
											'<option value="3">CANCELADO</option>'+
											'<option value="4">EN REGISTRO</option>'+
											'<option value="5">FINALIZADO</option>');
       		$('#cmbEstadoPrincipal option[value=""]').attr("selected", true);
	        $('#cmbEstadoPrincipal').attr('disabled', false);
	        $('#txtFiltroBusqueda').attr('disabled', false);
	        
	    }	
    	   
     });
    
  }


 
function convertirFecha(f){

    var dateVar = f;
    var d=new Date(dateVar);
            
    if(dateVar != null){
            
        if(d.getDate() < 10){
            var dia = '0' + d.getDate();
        }else{
            var dia = d.getDate();
        }
               
        if((d.getMonth()+1) < 10){
            var mes = '0' + (d.getMonth() + 1);
        }else{
            var mes = d.getMonth() + 1;
        }
                
        var fecha = dia + '-' + mes + '-' + d.getFullYear();
                
    }else{
        var fecha = '--/--/----';
    }
  
    return fecha;
} 

  function  CancelarProgramacion(idProgramacion,estado,motivo,observacion,fecProgramacion){

    var fecCancelacion = $( "#fechaActual" ).val();

       var valor1 = fecCancelacion.split("/");
		 	
		 	var d1 =  valor1[0];
		 	var m1 =  valor1[1];
		 	var a1 =  valor1[2];
		 	
		 	var fechaCancelacion = m1+"/"+d1+"/"+a1;
    
       var valor2 = fecProgramacion.split("/");
			 	
		 	var d2 =  valor2[0];
		 	var m2 =  valor2[1];
		 	var a2 =  valor2[2];
		 	
		 	var fechaProgramacion = m2+"/"+d2+"/"+a2;

	$.ajax({
	    url:baseURL + "pages/InspMantLimp/reprogramarCancelar",
	    type:'post',
	    async:false,
	    data:{
	    	
	    	idProgramacion : idProgramacion,
	    	        estado : estado,
	    	         fecha : fechaProgramacion,
	    },
	    beforeSend:muestraLoading,
	    success:function(data){
	        ocultaLoading();
	        
	        if(data.resultado=="0"){
	        	 
	        	 $.ajax({
	        	        url:baseURL + "pages/InspMantLimp/RegistrarTrazProgramacion",
	        	        type:'post',
	        	        async:false,
	        	        data:{
	        	        	
	        	        	idProgramacion : idProgramacion,
	        	        	        estado : estado,
	        	         fechaUltimoEstado : fechaCancelacion,
	        	                    motivo : motivo,
	        	               observacion : observacion,
	        	        },
	        	        beforeSend:muestraLoading,
	        	        success:function(data){
	        	            ocultaLoading();
	        	            if(data.resultado=="0"){
	        	            	        	            	
	        	            	var idUnidadSupervisada = $("#idUnidadSupervisada").val();

	        	                listarTanqueCL(0,idUnidadSupervisada);
	        	            }
	        	        },
	        	        error:errorAjax
	        		});	

	        }
	    },
	    error:errorAjax
	});	
		
  }
 
  function fechaActual(){
				
	    var hoy = new Date();
		var dd = hoy.getDate();
		var mm = hoy.getMonth()+1; //hoy es 0!
		var yyyy = hoy.getFullYear();

		if(dd<10) {
			dd='0'+dd
		} 

		if(mm<10) {
			mm='0'+mm
		} 

		hoy = dd+'/'+mm+'/'+yyyy;
		
	   $('#fechaActual').val(hoy);

	} 

   function verificarProgramacionesVencidas(IdUnidadadSupervisada){	
	var fecActual = $( "#fechaActual" ).val();
	var valor1 = fecActual.split("/");
	
	var d =  valor1[0];
	var m =  valor1[1];
	var a =  valor1[2];
	
	var fechaActual = m+"/"+d+"/"+a;
	
	    $.ajax({
	        url:baseURL + "pages/InspMantLimp/verificarProgramacionesVencidas",
	        type:'post',
	        async:false,
	        data:{
	        	
	        	 idUnidadSupervisada: IdUnidadadSupervisada,
	        	         fechaActual: fechaActual, 	        	         
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();

	            $.each(data.filas, function( index, value ) {
	            	
	            	var dateVar = value.fechaProgramacion;
	        		var d=new Date(dateVar);
	        		
	        		if((d.getMonth()+1) < 10){
	        			var mes = '0' + (d.getMonth() + 1);
	        		}else{
	        			var mes = d.getMonth() + 1;
	        		}
	            	 
	            	var idProgramacion = value.idProgramacion;
	            	        var estado  = 'C';
	            	        var motivo  = "1522";
	            	   var observacion  = "Por vencimiento de la programacion ";
	               var fecProgramacion  = d.getDate()  + '/' + mes + '/' + d.getFullYear();
	            	
	            	   //CancelarProgramacion(idProgramacion,estado,motivo,observacion,fecProgramacion);

	            });
	            
	        },
	        error:errorAjax
	    });  
  }
  
  function consultarTanqueCL(){
	   var codigo = $("#codigoOsinergmin").val();
	  
	    $.ajax({
	        url:baseURL + "pages/InspMantLimp/verificarUsuarioOsinergmin", 
	        type:'post',
	        async:false,
	        data:{
	        	codigoOsinergmin:codigo
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	        	 ocultaLoading();
	        	 
	        	 $.each(data.filas, function( index, value ) {
	        		
	        		 $("#idUnidadSupervisada").val(value.idUnidadSupervisada);
	        		 
	        		 var IdUnidadadSupervisada= value.idUnidadSupervisada;
					
	        		 
	        		 listarTanqueCL(0,IdUnidadadSupervisada);
                     verificarProgramacionesVencidas(IdUnidadadSupervisada);
//	        		  $.ajax({
//	        		        url:baseURL + "pages/InspMantLimp/verificarTanqueCL", 
//	        		        type:'post',
//	        		        async:false,
//	        		        data:{
//	        		        	idUnidadSupervisada:IdUnidadadSupervisada
//	        		        },
//	        		        beforeSend:muestraLoading,
//	        		        success:function(data){
//	        		        	 ocultaLoading();
//	        		        	 
//	        		        	 $.each(data.filas, function( index, value ) {
//	        		        			        		        		  
//	        		        		  if( value.idAlmacenamiento != ''){
//
//		        						  /*var mensaje = 'Cuenta con tanques CL';
//										  Verificar(mensaje);*/
//		        						  $("#idAlmacenamiento").val(value.idAlmacenamiento);
//	        		        		  
//	        		        		  } else {
//	        		        			  
//	        		        			  var mensaje = 'No existe información para programar';
//										  Verificar(mensaje);
//
//	        		        		  }
//	        		        		  
//	        		        		});
//	        		        },
//	        		        error:errorAjax
//	        		    });
	        		  
	        		});
	        },
	        error:errorAjax
	    });
  }
  
    
  function pasarDatosTablaIML(){

	  ListadoInsManLimEnTabla();

	    $('.jqgfirstrow').addClass('noExl');
	        
	    $('td[dir="ltr"]').attr ('class', 'noExl');

	    $("#tablitaIML").table2excel({
	        exclude: ".noExl",
	        name: "Excel Document Name",
	        filename: "ListadoProgramacionIML",
	        fileext: ".xls",
	        exclude_img: true,
	        exclude_links: true,
	        exclude_inputs: true
	    });  
	}
  
  function ListadoInsManLimEnTabla() {
		
	   var unidadAlmacenamiento = "";
	   var estado = "";
	   var numeroProgramacion = "";
	   var tipoRevision = "";
	    
	    var id_option = document.getElementById("cmbTipoBusqueda").selectedIndex;
	    var id_option1 = document.getElementById("cmbResultado").selectedIndex;
	   	var id_option2 = document.getElementById("cmbEstadoPrincipal").selectedIndex;
	    
        if (id_option == 1){

        	var sel1 = $("#txtFiltroBusqueda").val().toUpperCase();
			var cadena = sel1.substr(-20,1);
			var tipoRevision = '';
             
             if(cadena == 'I'){
				
				var buscar = "INSPECCION";
				var n = buscar.search(sel1);
				
				if(n != -1){
					
					tipoRevision='I';
					
				} else { 	
				   
				   tipoRevision= sel1;
				}

             }else if(cadena == 'M'){
				 
            	var buscar = "MANTENIMIENTO";
				var n = buscar.search(sel1);
			
				if(n != -1){
					
					tipoRevision='M';	
					
				} else { 	
				   
				   tipoRevision= sel1;
				}
             
             }else if(cadena == 'L'){
             	
            	var buscar = "LIMPIEZA";
				var n = buscar.search(sel1);
				
				if(n != -1){
					
					tipoRevision='L';
					
				} else { 	
				   
				   tipoRevision= sel1;
				}	
             }  
             
        }else{
				
	        	if (id_option == 2){
					 numeroProgramacion = $("#txtFiltroBusqueda").val().toUpperCase();
					
				}else{
					
					if (id_option == 3){
						 unidadAlmacenamiento = $("#txtFiltroBusqueda").val().toUpperCase();
						 
					}else{
						
						if (id_option == 4){
							 
							 var resultadoRevision = "";
							
							    if(id_option1==1){ 
							  
								   resultadoRevision='C';
								   
							    }else if(id_option1==2){
									
									resultadoRevision='N';
								}
							 							 
						}else{
							
					    }
						
				  }
			}
		 }
	  
	   if(id_option2==1){ 	
		   estado='P';
	   }else {
	    	
	    	if(id_option2==2){
	    		   estado='R';     
	    	 }else {
	    	    	
	    	      if(id_option2==3){
	    	    		   estado='C';    
	    	      }else {
	    	    	  
	    	    	  if(id_option2==4){
	   	    		   estado='E'; 
			   	      }else {
			   	    	 
			   	    	  if(id_option2==5){
			   	    		   estado='F';
					   	  }else {
		    
					   	 }	   	
			   	    	    
			   	      }	
	    	    	    
	    	      }	
	    	 }	
	    }	
	    //--------------------------------------
		
	    $.ajax({
	        url:baseURL + "pages/InspMantLimp/listarDatosProgramacionExcel",
	        type:'GET',
	        async:false,
	        data:{
	        	 idUnidadSupervisada: $("#idUnidadSupervisada").val(),
		                tipoRevision: tipoRevision,
		          numeroProgramacion: numeroProgramacion,
		        unidadAlmacenamiento: unidadAlmacenamiento,
		                      estado: estado,
		           resultadoRevision: resultadoRevision
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	            var tex ="<tr>";
	            tex = tex + "<th>Tipo_Revision</th>";
	            tex = tex + "<th>Nro_Programacion</th>";
	            tex = tex + "<th>Unidad_Almacenamiento</th>";
	            tex = tex + "<th>Compartimiento</th>";
	            tex = tex + "<th>Fecha_Programacion</th>";
	            tex = tex + "<th>Estado</th>";
	            tex = tex + "<th>Fecha_Inicio</th>";
	            tex = tex + "<th>Resultado</th>";
	            tex = tex + "</tr>";

	            ocultaLoading();
	            $.each(data.filas, function( index, value ) {
	            	
	            	var revision = "";
	                var estado = "";
	                var resultado = "";
	                
	                if(value.tipoRevision.toUpperCase()=='I'){
	                	revision ='Inspección';
	                }else if(value.tipoRevision.toUpperCase()=='M'){
	                	revision ='Mantenimiento';
	                }else if(value.tipoRevision.toUpperCase()=='L'){
	                	revision ='Limpieza';
	                }
	                
	                if(value.estado.toUpperCase()=='P')
	                    estado='Programado';
	                if(value.estado.toUpperCase()=='R')
	                    estado='Reprogramado';
	                if(value.estado.toUpperCase()=='C')
	                    estado='Cancelado';
	                if(value.estado.toUpperCase()=='E')
	                    estado='En Registro';
	                if(value.estado.toUpperCase()=='F')
	                    estado='Finalizado';
	                
	                if(value.resultadoRevision !== ''){
	                	
	                	if(value.resultadoRevision == 'C'){
	                		resultado='Conforme';
	                   
	                    }else if(value.resultadoRevision == 'N'){
	                    	resultado='Tomar Acción';              
	                    }
	            
	                } else {
	                	
	                	resultado='';
	                }

	                tex = tex + "<tr>";
	                tex = tex + '<td>'+ revision +'</td>';
	                tex = tex + '<td>'+ value.numeroProgramacion +'</td>';
	                tex = tex + '<td>'+ value.unidadAlmacenamiento +'</td>';
	                tex = tex + '<td>'+ value.compartimiento +'</td>';
	                tex = tex + '<td>'+ convertirFecha( value.fechaProgramacion )+'</td>';
	                tex = tex + '<td>'+ estado +'</td>';
	                tex = tex + '<td>'+ convertirFecha( value.fechaInicio )+'</td>';
	                tex = tex + '<td>'+ resultado +'</td>';
	                tex = tex + "</tr>";
	                
	            });

	            $("#tablitaIML").append(tex);
	        },
	        error:errorAjax
	    });
	} 
  
  function listarTanqueCL(flg_load,idUnidadSupervisada) {
	
	if (flg_load === undefined) {
        flg_load = 1;
    }
    
    $("#gridContenedorTanqueCL").html("");
    
    var grid = $("<table>", {
        "id": "gridTanqueCL"
    });
    
    var pager = $("<div>", {
        "id": "paginacionTanqueCL"
    });
    
    $("#gridContenedorTanqueCL").append(grid).append(pager);
    
    var nombres = ['','','','','','','','','','','TIPO DE REVISI&Oacute;N','N&deg; PROGRAMA','UNIDAD DE ALMACENAMIENTO','COMPARTIMIENTO', 'PRODUCTO', 'CAPACIDAD' , 'FECHA PROGRAMACI&Oacute;N','ESTADO', 'FECHA REGISTRO','RESULTADO','OPCI&Oacute;N'];
    var columnas = [
    	
    	{name: "fechaCreacion", width: 5, sortable: false, hidden: true, align: "left"},
    	{name: "idProgramacion", width: 5, sortable: false, hidden: true, align: "left"},
    	{name: "tipoProgramacion", width: 5, sortable: false, hidden: true, align: "left"},
    	{name: "idResultadoRevision", width: 5, sortable: false, hidden: true, align: "left"},
    	{name: "idCompartimiento", width: 5, sortable: false, hidden: true, align: "left"},
    	{name: "numeroSerie", width: 5, sortable: false, hidden: true, align: "left"},
    	{name: "idUnidadSupervisada", width: 5, sortable: false, hidden: true, align: "left"},
    	{name: "flagPersona", width: 5, sortable: false, hidden: true, align: "left"},
    	{name: "idPersonaJuridica", width: 5, sortable: false, hidden: true, align: "left"},
    	{name: "fechaFin", width: 70, sortable: false, hidden: true, align: "center",formatter:"fmtFechaFin"},
    	{name: "tipoRevision", width: 75, sortable: false, hidden: false, align: "left",formatter:"fmtTipoRevision"},
        {name: "numeroProgramacion", width: 95, sortable: false, hidden: false, align: "left"},
        {name: "unidadAlmacenamiento", width: 80, sortable: false, hidden: false, align: "left",formatter:"fmtunidadAlmacenamiento"},
        {name: "compartimiento", width: 70, sortable: false, hidden: false, align: "left"},
        {name: "nombreCompartimiento", width: 80, sortable: false, hidden: false, align: "left"},
        {name: "capacidadCompartimiento", width: 80, sortable: false, hidden: false, align: "left"},
        {name: "fechaProgramacion", width: 80, sortable: false, hidden: false, align: "left",formatter:"fmtFecha"},
        {name: "estado",width: 100, sortable: false, hidden: false, align: "left",formatter:"fmtEstado"},
        {name: "fechaFin", width: 70, sortable: false, hidden: false, align: "left",formatter:"fmtFechaFin"},
        {name: "resultadoRevision",width: 70, sortable: false, hidden: false, align: "left",formatter:"fmtResultadoRevision"},
        {name: "opcion",width: 225, sortable: false, hidden: false, align: "center", formatter:"Opciones_CL"}
        
     ];

	var unidadAlmacenamiento = 0;
    var estado = '';
    
    //var id_option = document.getElementById("cmbTipoBusqueda").selectedIndex;
    //var id_option1 = document.getElementById("cmbResultado").selectedIndex;
    //var id_option2 = document.getElementById("cmbEstadoPrincipal").selectedIndex;
    var id_option = 0;
    var id_option1 = 0;
    var id_option2 = 0;
	
    
        if (id_option == 1){

        	var sel1 = $("#txtFiltroBusqueda").val().toUpperCase();
			var cadena = sel1.substr(-20,1);
			var tipoRevision = '';
             
             if(cadena == 'I'){
				
				var buscar = "INSPECCION";
				var n = buscar.search(sel1);
				
				if(n != -1){
					
					tipoRevision='I';
					
				} else { 	
				   
				   tipoRevision= sel1;
				}

             }else if(cadena == 'M'){
				 
            	var buscar = "MANTENIMIENTO";
				var n = buscar.search(sel1);
			
				if(n != -1){
					
					tipoRevision='M';	
					
				} else { 	
				   
				   tipoRevision= sel1;
				}
             
             }else if(cadena == 'L'){
             	
            	var buscar = "LIMPIEZA";
				var n = buscar.search(sel1);
				
				if(n != -1){
					
					tipoRevision='L';
					
				} else { 	
				   
				   tipoRevision= sel1;
				}	
             }  
             
        }else{
			
        	if (id_option == 2){
				var numeroProgramacion = $("#txtFiltroBusqueda").val().toUpperCase();
				
			}else{
				
				if (id_option == 3){
					 unidadAlmacenamiento = $("#txtFiltroBusqueda").val().toUpperCase();
					 
				}else{
					
					if (id_option == 4){
						 
						 var resultadoRevision = "";
						 						 
						 if(id_option1==1){
							 
							 resultadoRevision='C';
			            	 
			             }else if(id_option1==2){
			            	 
			            	 resultadoRevision='N';
			             
			             }
						 
					}else{
						

				    }

			  }
		}
	 }
  
   if(id_option2==1){ 	
	   estado='P';
   }else {
    	if(id_option2==2){
    		estado='R';     
    	 }else {
    	    	
    	      if(id_option2==3){
    	        estado='C';    
    	      }else {
    	    	  
    	    	  if(id_option2==4){
   	    		   estado='E'; 
		   	      }else {
		   	    	 
		   	    	  if(id_option2==5){
		   	    		   estado='F';
				   	  }else {
	    
				   	 }	   	
		   	    	    
		   	      }	
    	    	    
    	      }	
    	 }	
    }	
    	      
    grid.jqGrid({
        url: baseURL + "pages/InspMantLimp/listarProgramacion",
        datatype: "json",
        postData: {
                       flg_load: flg_load,
            idUnidadSupervisada: idUnidadSupervisada,
                   tipoRevision: tipoRevision,
             numeroProgramacion: numeroProgramacion,
           unidadAlmacenamiento: unidadAlmacenamiento,
                         estado: estado,
              resultadoRevision: resultadoRevision
        },
        hidegrid: false,
        rowNum: 20,
        pager: "#paginacionTanqueCL",
        emptyrecords: "No se encontraron resultados",
        loadtext: "Cargando",
		loadui: "disable",
        colNames: nombres,
        colModel: columnas,
        height: "auto",
        viewrecords: true,
        caption: "Listado de Inspecciones, Mantenimientos y Limpiezas",
        autowidth: true,
        jsonReader: {
            root: "filas",
            page: "pagina",
            total: "total",
            records: "registros",
            repeatitems: false,
            id: ""
        },
        onSelectRow: function(rowid, status) {
            grid.resetSelection();
        },
        loadError: function(jqXHR) {
            errorAjax(jqXHR);
        }
    });
    

    jQuery.extend($.fn.fmatter, {
    	fmtTipoRevision: function(cellvalue, options, rowdata) {
            var sel = rowdata.tipoRevision;
            var tex ='';
            
            if(sel=='I'){
            	tex='Inspección';
           
            }else if(sel=='M'){
            	tex='Mantenimiento';
            
            }else if(sel=='L'){
            	
            	tex='Limpieza';
            	
            }
            	            
            return tex;
        }
    });
    
    jQuery.extend($.fn.fmatter, {
    	fmtResultadoRevision: function(cellvalue, options, rowdata) {
    		
    		var sel = rowdata.resultadoRevision;
            var tex ='';

            if(sel){
            	
            	if(sel=='C'){
                	tex='Conforme';
               
                }else if(sel=='N'){
                	tex='Tomar Acción';              
                }
        
            } else {
            	
            	tex='';
            }
                    
            return tex;
        }
    });
    
    jQuery.extend($.fn.fmatter, {
    	fmtEstado: function(cellvalue, options, rowdata) {
           
    		var sel = rowdata.estado;
            var tex ='';
            if(sel=='P'){
            	tex='Programado'; 
           
            }else if(sel=='R'){
//            	tex='Reprogramado'+" "+"<img src=\"" + baseURL + "/../images/info2.png\" class='InformeEstado' id='"+ rowdata.idProgramacion +"%"+ rowdata.estado+"%"+ rowdata.tipoRevision +"'style=\"cursor: pointer; width: 16px;\" title=\"Informe de Estado\"/>" ;;
            	tex='Reprogramado';
            }else if(sel=='C'){
            	
//            	tex='Cancelado'+" "+"<img src=\"" + baseURL + "/../images/info2.png\" class='InformeEstado' id='"+ rowdata.idProgramacion +"%"+ rowdata.estado+"%"+ rowdata.tipoRevision +"'style=\"cursor: pointer; width: 16px;\" title=\"Informe de Estado\"/>" ;
            	tex='Cancelado';
            }else if(sel=='E'){
            	
//            	tex='En Registro'+" "+"<img src=\"" + baseURL + "/../images/info2.png\" class='InformeEstado' id='"+ rowdata.idProgramacion +"%"+ rowdata.estado+"%"+ rowdata.tipoRevision +"'style=\"cursor: pointer; width: 16px;\" title=\"Informe de Estado\"/>" ;;
            	tex='En Registro';
            }else if(sel=='F'){
            	
            	tex='Finalizado';
            }
            	            
            return tex; 
        }
    });
    
    jQuery.extend($.fn.fmatter, {
    	fmtunidadAlmacenamiento: function(cellvalue, options, rowdata) {
            var num = rowdata.unidadAlmacenamiento;
            var tex ='';
            
            if(num == "" || num == "null" || num == null){
            	
            	tex = 'Tanque Nº --';
            }else{
            	
            	tex = 'Tanque Nº'+" "+ num;
            }

            return tex;
        }
    });
    
    //Opciones
    jQuery.extend($.fn.fmatter, {
    	Opciones_CL: function(cellvalue, options, rowdata) {
    		
    		var estadoCancelacion="C";
    		var estadoReprogramacion="R";
    		
    		var fechaProgramacion="";
    		var dateVar = rowdata.fechaProgramacion;
    		var d=new Date(dateVar);
    		
    		if((d.getMonth()+1) < 10){
    			var mes = '0' + (d.getMonth() + 1);
    		}else{
    			var mes = d.getMonth() + 1;
    		}
    		
    		fechaProgramacion = d.getDate()  + '/' + mes + '/' + d.getFullYear();
    		
    		var fechaInicio="";
    		var dateVar = rowdata.fechaInicio;
    		var d1=new Date(dateVar);
    		
    		if((d1.getMonth()+1) < 10){
    			var mes = '0' + (d1.getMonth() + 1);
    		}else{
    			var mes = d1.getMonth() + 1;
    		}
    		
    		fechaInicio = d1.getDate()  + '/' + mes + '/' + d1.getFullYear();
    		
    		var fechaFin="";
    		var dateVar = rowdata.fechaFin;
    		var d2=new Date(dateVar);
    		
    		if((d2.getMonth()+1) < 10){
    			var mes = '0' + (d2.getMonth() + 1);
    		}else{
    			var mes = d2.getMonth() + 1;
    		}
    		
    		fechaFin = d2.getDate()  + '/' + mes + '/' + d2.getFullYear();
    		
    		var fechaCreacion="";
    		var dateVar = rowdata.fechaCreacion;
    		var d3=new Date(dateVar);
    		
    		if((d3.getMonth()+1) < 10){
    			var mes = '0' + (d3.getMonth() + 1);
    		}else{
    			var mes = d3.getMonth() + 1;
    		}
    		
    		fechaCreacion = d3.getDate()  + '/' + mes + '/' + d3.getFullYear();
    		
    		var num = rowdata.unidadAlmacenamiento;
            var unidadAlmacenamiento ='';
            
            unidadAlmacenamiento = 'Tanque Nº'+" "+ num; //'Tanque Nº'+ String("00000" + num).slice(-3);
               		
    		var sel = rowdata.estado;
    		
    		var tex ='';

    		
            if(sel=='P'){
            	
//            	tex = "<button type='button' class='ConsultarProgramacion btn btn-link' data-toggle='tooltip' data-placement='bottom' title='Consultar2' id='"+ rowdata.idProgramacion +"%"+ rowdata.tipoProgramacion +"%"+ rowdata.tipoRevision +"%"+ fechaProgramacion +"%"+ unidadAlmacenamiento +"%"+ rowdata.idCompartimiento +"%"+ rowdata.numeroSerie +"' style='text-decoration:none;display:contents' ><u style='padding: 8px;'> Consultar </u></a>"+" "+
//            		  "<button type='button' class='Registrar btn btn-link' title='Registrar' data-toggle='tooltip' data-placement='bottom' title='Registrar' id='"+ rowdata.idProgramacion +"%"+ rowdata.numeroProgramacion +"%"+ unidadAlmacenamiento +"%"+ rowdata.tipoRevision +"%"+ rowdata.idCompartimiento +"%"+ rowdata.idUnidadSupervisada+"%"+  fechaProgramacion +"%"+ fechaCreacion + "' style='text-decoration:none;display:contents' ><u style='padding: 8px;'> Registrar </u></a>"+" "+
//                      "<button type='button' class='Cancelar btn btn-link' title='Cancelar' data-toggle='tooltip' data-placement='bottom' title='Cancelar' id='"+ rowdata.idProgramacion +"%"+ estadoCancelacion + "%"+ rowdata.idUnidadSupervisada+"%"+ fechaProgramacion+ "' style='text-decoration:none;display:contents' ><u style='padding: 8px;'> Cancelar </u></a>"+" "+
//                      "<button type='button' class='Reprogramar btn btn-link' title='Reprogramar' data-toggle='tooltip' data-placement='bottom' title='Reprogramar' id='"+ rowdata.idProgramacion +"%"+ estadoReprogramacion + "%"+ rowdata.idUnidadSupervisada+"%"+ rowdata.idCompartimiento +"%"+ rowdata.tipoRevision +"%"+ rowdata.tipoProgramacion + "%"+ rowdata.numeroProgramacion +"%"+ fechaProgramacion +"' style='text-decoration:none;display:contents' ><u style='padding: 8px;'> Reprogramar </u></a>";
            } 
            
            if(sel=='R'){
            	
//               tex = "<button type='button' class='ConsultarProgramacion btn btn-link' data-toggle='tooltip' data-placement='bottom' title='Consultar' id='"+ rowdata.idProgramacion +"%"+ rowdata.tipoProgramacion +"%"+ rowdata.tipoRevision +"%"+ fechaProgramacion +"%"+ unidadAlmacenamiento +"%"+ rowdata.idCompartimiento +"%"+ rowdata.numeroSerie +"' style='cursor: pointer;text-decoration:none;display:contents' ><u style='padding: 8px;'> Consultar </u></a>"+" "+
//	  	 	         "<button type='button' class='Registrar btn btn-link' data-toggle='tooltip' data-placement='bottom' title='Registrar' id='"+ rowdata.idProgramacion + "%"+ rowdata.numeroProgramacion +"%"+ unidadAlmacenamiento +"%"+ rowdata.tipoRevision +"%"+ rowdata.idCompartimiento +"%"+ rowdata.idUnidadSupervisada+"%"+ fechaProgramacion +"%"+ fechaCreacion +"' style='cursor: pointer;text-decoration:none;display:contents' ><u style='padding: 8px;'> Registrar </u></a>"+" "+
//	       	         "<button type='button' class='Cancelar btn btn-link' data-toggle='tooltip' data-placement='bottom' title='Cancelar' id='"+ rowdata.idProgramacion +"%"+ estadoCancelacion + "%"+ rowdata.idUnidadSupervisada+"%"+ fechaProgramacion+ "' style='cursor: pointer;text-decoration:none;display:contents' ><u style='padding: 8px;'> Cancelar </u></a>"+" "+
//       	 	         "<button type='button' class='Reprogramar btn btn-link' data-toggle='tooltip' data-placement='bottom' title='Reprogramar' id='"+ rowdata.idProgramacion +"%"+ estadoReprogramacion + "%"+ rowdata.idUnidadSupervisada+"%"+ rowdata.idCompartimiento +"%"+ rowdata.tipoRevision +"%"+ rowdata.tipoProgramacion + "%"+ rowdata.numeroProgramacion +"%"+ fechaProgramacion +"' style='cursor: pointer;text-decoration:none;display:contents' ><u style='padding: 8px;'> Reprogramar </u></a>";
            } 
            
            if(sel=='E'){
                    
//                tex = "<button type='button' class='RegistrarE btn btn-link' data-toggle='tooltip' data-placement='bottom' title='Registrar' id='"+ rowdata.idProgramacion + "%"+ rowdata.numeroProgramacion +"%"+ unidadAlmacenamiento +"%"+ rowdata.tipoRevision +"%"+ rowdata.idCompartimiento +"%"+ rowdata.idUnidadSupervisada +"%"+ rowdata.idResultadoRevision+"%"+ fechaInicio+"%"+ fechaFin+"%"+ fechaProgramacion+"%" + rowdata.resultadoRevision + "%"+ fechaCreacion +"%"+ rowdata.idPersonaJuridica+"%"+ rowdata.flagPersona +"' style='cursor: pointer;text-decoration:none;display:contents' ><u style='padding: 8px;'> Registrar </u></a>"+" "+
//                      "<button type='button' class='ConsultarE btn btn-link' data-toggle='tooltip' data-placement='bottom' title='Consultar' id='"+ rowdata.idProgramacion + "%"+ rowdata.numeroProgramacion +"%"+ unidadAlmacenamiento +"%"+ rowdata.tipoRevision +"%"+ rowdata.idCompartimiento +"%"+ rowdata.idUnidadSupervisada +"%"+ rowdata.idResultadoRevision+"%"+ fechaInicio+"%"+ fechaFin+"%"+ fechaProgramacion+"%" + rowdata.resultadoRevision + "%"+ fechaCreacion +"' style='cursor: pointer;text-decoration:none;display:contents' ><u style='padding: 8px'> Consultar </u></a>";
            }
            
            if(sel=='F'){
            	
            	tex = "<button type='button' class='ConsultarE btn btn-link' data-toggle='tooltip' data-placement='bottom' title='Consultar' id='"+ rowdata.idProgramacion + "%"+ rowdata.numeroProgramacion +"%"+ unidadAlmacenamiento +"%"+ rowdata.tipoRevision +"%"+ rowdata.idCompartimiento +"%"+ rowdata.idUnidadSupervisada +"%"+ rowdata.idResultadoRevision+"%"+ fechaInicio+"%"+ fechaFin+"%"+ fechaProgramacion+"%" + rowdata.resultadoRevision + "%"+ fechaCreacion +"' style='cursor: pointer;text-decoration:none;display:contents; color:blue' ><u> Consultar </u></a>";
    	    }
    
            if(sel=='C'){
            	
//                tex = "<button type='button' class='ConsultarProgramacion btn btn-link' data-toggle='tooltip' data-placement='bottom' title='Consultar' id='"+ rowdata.idProgramacion +"%"+ rowdata.tipoProgramacion +"%"+ rowdata.tipoRevision +"%"+ fechaProgramacion +"%"+ unidadAlmacenamiento +"%"+ rowdata.idCompartimiento +"%"+ rowdata.numeroSerie +"' style='text-decoration:none;display:contents' ><u style='padding: 8px;'> Consultar </u></a>";
				
				//tex = "<button type='button' class='ConsultarC btn btn-link' data-toggle='tooltip' data-placement='bottom' title='Consultar' id='"+ rowdata.idProgramacion +"' style='cursor: pointer;text-decoration:none;display:contents' ><u> Consultar </u></a>";
        	}
           
           return tex;
        }
    });

    jQuery.extend($.fn.fmatter, {
    	fmtFecha: function(cellvalue, options, rowdata) {
    		
    		var dateVar = rowdata.fechaProgramacion;
    		var d=new Date(dateVar);
    		
    		if((d.getMonth()+1) < 10){
    			var mes = '0' + (d.getMonth() + 1);
    		}else{
    			var mes = d.getMonth() + 1;
    		}
    		
    		var fecha = d.getDate()  + '-' + mes + '-' + d.getFullYear()
    		return fecha;
    		 
        }
    });
    
    //Fecha de Inicio
    jQuery.extend($.fn.fmatter, {
    	fmtFechaFin: function(cellvalue, options, rowdata) {
    		
    		var dateVar = rowdata.fechaFin;
            var d=new Date(dateVar);

            if(dateVar){
            	
	            if((d.getMonth()+1) < 10){
	    			var mes = '0' + (d.getMonth() + 1);
	    		} else {
	    			var mes = d.getMonth() + 1;
	    		}
	    		
	            var fecha = d.getDate()  + '-' + mes + '-' + d.getFullYear()
    		
            } else {
            	
            	var fecha= '';
    			
    		} 
    		
    		return fecha;
    		 
        }
    });
    
    jQuery.extend($.fn.fmatter, {
    	fmtFechaFin: function(cellvalue, options, rowdata) {
    		
    		var dateVar = rowdata.fechaFin;
            var d=new Date(dateVar);

            if(dateVar){
            	
	            if((d.getMonth()+1) < 10){
	    			var mes = '0' + (d.getMonth() + 1);
	    		} else {
	    			var mes = d.getMonth() + 1;
	    		}
	    		
	            var fecha = d.getDate() + '-' + mes + '-' + d.getFullYear()
    		
            } else {
            	
            	var fecha= '';
    			
    		} 
    		
    		return fecha;
    		 
        }
    });
 }
  
  
 function abrirInformacion(){ 
	    var title="INFORMACIÓN";
	    $.ajax({
	        url:baseURL + "pages/InspMantLimp/abrirConfirmarSolicitudGNV", 
	        type:'get',
	        async:false,
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            $("#dialogInfo").html(data);
				$("#titulo_modal_6").text(title);
	        },
	        error:errorAjax
	    });
 }


 
 function abrirFrmIndivualMasiva(){  
		
	    $.ajax({
	        url:baseURL + "pages/InspMantLimp/abrirFrmIndivualMasiva", 
	        type:'get',
	        async:false,
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	           
	            $("#dialogFrmIndivualMasiva").html(data);
		        $("#titulo_modal_3").text("PROGRAMACIÓN DE INSPECCIONES, MANTENIMIENTO Y LIMPIEZA");	            
	        },
	        
	        error:errorAjax
	    });
	}
 
 function abrirFrmCancelar(){
	 
	 $.ajax({
	        url:baseURL + "pages/InspMantLimp/abrirFrmCancelar", 
	        type:'get',
	        async:false,
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	           
	            $("#dialogFrmCancelacion").html(data);
	            $("#titulo_modal_4").text("CANCELAR INSP / MANT / LIMP");
	            
	        },
	        
	        error:errorAjax
	    });
 }
 
function abrirFrmReprogramar(){
	 
	 $.ajax({
	        url:baseURL + "pages/InspMantLimp/abrirFrmReprogramar", 
	        type:'get',
	        async:false,
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	           
	            $("#dialogFrmReprogramacion").html(data);
	            $("#titulo_modal_5").text("REPROGRAMAR INSP / MANT / LIMP");
	            
	        },
	        
	        error:errorAjax
	    });
 }
   
 function abrirFrmRevision(){ 
	 	 
	    $.ajax({
	        url:baseURL + "pages/InspMantLimp/abrirFrmRevision", 
	        type:'get',
	        async:false,
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	           
	            $("#dialogFrmRevision").html(data);
						            
	        },
	        
	        error:errorAjax
	    });
		
		contador++;
}

//function informacionResultadoRevision(idProgramacion, numeroProgramacion,
//		unidadAlmacenamiento, tipoRevision, idCompartimiento,
//		idUnidadSupervisada, idResultadoRevision, fechaInicio, fechaFin,
//		fechaProgramacion, resultadoRevision, fechaCreacion, estado,
//		idPersonaJuridica, flagPersona) {
//
//	var cadena = numeroProgramacion.split("-");
//	var V1 = cadena[0];
//	var v2 = cadena[2];
//	var v3 = cadena[3];
//	var revision = "";
//	
//	var fechaActual = new Date();
//	
//	var fechaA = formatoFechas(fechaActual).split("-");
//	var diaA  =  fechaA[0];
//	var mesA  =  fechaA[1];
//	var anioA =  fechaA[2];
//
//	var valor = fechaCreacion.split("/");
//	var dia  =  valor[0];
//	var mes  =  valor[1];
//	var anio =  valor[2];
//
//	var valorF = fechaProgramacion.split("/");
//	var diaF  =  valorF[0];
//	var mesF  =  valorF[1];
//	var anioF =  valorF[2];
//   
//   //   FECHA REGISTRO       FECHA ACTUAL      FECHA SOLICITUD
//	
//   $( "#txtFechaInicio" ).datepicker( "option", "minDate", dia + '/' + mes + '/' + anio ); 
//   $( "#txtFechaInicio" ).datepicker( "option", "maxDate", diaA + '/' + mesA + '/' + anioA ); 
//   $( "#txtFechaFin" ).datepicker( "option", "minDate", dia + '/' + mes + '/' + anio ); 
//   $( "#txtFechaFin" ).datepicker( "option", "maxDate", diaA + '/' + mesA + '/' + anioA );
//
//
//	if (V1 == 'INS') {
//
//		revision = 'INSPECCIÓN';
//
//	} else if (V1 == 'MAN') {
//
//		revision = 'MANTENIMIENTO';
//
//	} else if (V1 == 'LIM') {
//
//		revision = 'LIMPIEZA';
//	}
//
//	var tRevision = tipoRevision;
//	var tex = '';
//
//	if (tRevision == 'I') {
//		tex = 'Inspección';
//
//	} else if (tRevision == 'M') {
//		tex = 'Mantenimiento';
//
//	} else if (tRevision == 'L') {
//		tex = 'Limpieza';
//	}
//
//	if (idPersonaJuridica == 'null') {
//
//		var idPersonaJuridicaRV = "";
//		$("#txtExisteIdPersonaJuridica").val("NO");
//
//	} else {
//
//		var idPersonaJuridicaRV = idPersonaJuridica;
//		$("#txtExisteIdPersonaJuridica").val("SI");
//
//	}
//
//	if (flagPersona == 'null') {
//
//		var flagPersonaRV = "";
//	} else {
//
//		var flagPersonaRV = flagPersona;
//	}
//
//	$("#idProgramacionRevision").val(idProgramacion);
//	$("#numeroProgramacionRevision").val(numeroProgramacion);
//	$("#titulo1").text(
//			"Datos de" + " " + revision + " " + "N°" + " " + v2 + "-" + v3);
//	$("#titulo2").text(unidadAlmacenamiento);
//	$("#titulo3").text(tex);
//	$("#idCompartimientoRevision").val(idCompartimiento);
//	$("#idUnidSupervisadaRevision").val(idUnidadSupervisada);
//	$("#fechaProgramacion").val(fechaProgramacion);
//	$("#txtIdPersonaJuridica").val(idPersonaJuridicaRV);
//	$("#flagPersonaAux").val(flagPersonaRV);
//	$("#fechaCreacion").val(fechaCreacion);
//
//	var estadoRegistro = estado;
//	$("#estadoRegistro").val(estado);
//
//	if (estadoRegistro == "EN_REGISTRO") {
//		listarCompartimientos(0, idCompartimiento, resultadoRevision, estado);
//		listarResultadoRevision(idResultadoRevision, fechaInicio, fechaFin);
//		llenarArrayTbDocumentos(idResultadoRevision);
//		//Campos editables al seguir el registro.
//		$("#txtTelefono").attr('disabled', false);
//		$("#txtEmail").attr('disabled', false);
//		
//
//	} else {
//
//		listarCompartimientos(0, idCompartimiento, resultadoRevision, estado);
//		listarResultadoRevision(idResultadoRevision, fechaInicio, fechaFin);
//		llenarArrayTbDocumentos(idResultadoRevision);
//		
//	}
//
//}
//
//
//function formatoFechas(StringFecha){
//
//    var dateVar = StringFecha;
//    var d=new Date(dateVar);
//            
//    if(dateVar != null){
//            
//        if(d.getDate() < 10){
//            var dia = '0' + d.getDate();
//        }else{
//            var dia = d.getDate();
//        }
//                
//        if((d.getMonth()+1) < 10){
//            var mes = '0' + (d.getMonth() + 1);
//        }else{
//            var mes = d.getMonth() + 1;
//        }
//                
//        var fecha = dia + '-' + mes + '-' + d.getFullYear();
//               
//    }else{
//               
//        var fecha = ''
//    }
//    return fecha;  
//}
//
//
//function listarCompartimientos(flg_load, idCompartimiento, resultadoRevision,
//		estado) {
//
//	if (flg_load === undefined) {
//		flg_load = 1;
//	}
//
//	$("#gridContenedorCompartimientos").html("");
//
//	var grid = $("<table>", {
//		"id" : "gridCompartimiento"
//	});
//
//	var pager = $("<div>", {
//		"id" : "paginacionCompartimiento"
//	});
//
//	$("#gridContenedorCompartimientos").append(grid).append(pager);
//
//	var nombres = [ 'COMPARTIMIENTO', 'CAPACIDAD', 'PRODUCTO',
//			'RESULTADO FINAL' ];
//	var columnas = [ {
//		name : "numero",
//		width : 200,
//		sortable : false,
//		hidden : false,
//		align : "center"
//	}, {
//		name : "capacidad",
//		width : 150,
//		sortable : false,
//		hidden : false,
//		align : "center"
//	}, {
//		name : "nombreLargoProducto",
//		width : 250,
//		sortable : false,
//		hidden : false,
//		align : "left"
//	}, {
//		name : "resultadoFinal",
//		width : 150,
//		sortable : false,
//		hidden : false,
//		align : "center",
//		formatter : "OpcionesRF"
//	} ];
//
//	grid.jqGrid({
//		url : baseURL + "pages/InspMantLimp/listarCompartimientoPorId",
//		datatype : "json",
//		postData : {
//			idCompartimiento : idCompartimiento
//		},
//		hidegrid : false,
//		rowNum : 5,
//		pager : "#paginacionCompartimiento",
//		emptyrecords : "No se encontraron resultados",
//		recordtext : "{0} - {1}",
//		loadui : "disable",
//		loadtext : "Cargando",
//		colNames : nombres,
//		colModel : columnas,
//		height : "auto",
//		viewrecords : true,
//		caption : "Listado de Compartimientos",
//		jsonReader : {
//			root : "filas",
//			page : "pagina",
//			total : "total",
//			records : "registros",
//			repeatitems : false
//		},
//		onSelectRow : function(rowid, status) {
//			grid.resetSelection();
//		},
//		onCellSelect : function(cellcontent) {
//			var rowData = $(this).jqGrid("getRowData", cellcontent);
//			nombreEmpresa = rowData.razonSocial;
//		},
//		loadError : function(jqXHR) {
//			errorAjax(jqXHR);
//		}
//	});
//	jQuery
//			.extend(
//					$.fn.fmatter,
//					{
//						OpcionesRF : function(cellvalue, options, rowdata) {
//
//							if (estado == "EN_REGISTRO") {
//
//								if (resultadoRevision == "C") {
//
//									return "<select id='"
//											+ rowdata.idCompartimiento
//											+ "' class='estadoResultado' onchange='changeResultadoFinal("+rowdata.idCompartimiento+");' style='width:120px'> <option value='1' selected> Conforme </option> <option value='2'> Tomar Accion </option> </select>";
//
//								} else if (resultadoRevision == "N") {
//									
//									$('#lblDetalle').show();
//									esTomarAccion=2;
//									return "<select id='"
//											+ rowdata.idCompartimiento
//											+ "' class='estadoResultado' onchange='changeResultadoFinal("+rowdata.idCompartimiento+");' style='width:120px'> <option value='1'> Conforme </option> <option value='2'selected> Tomar Accion </option> </select>";
//
//								} else {
//
//									return "<select id='"
//											+ rowdata.idCompartimiento
//											+ "' class='estadoResultado' style='width:120px'><option value='1'> Conforme </option> <option value='2'> Tomar Accion </option> </select>";
//								}
//
//							} else if (estado == "NUEVO_REGISTRO") {
//
//								return "<select id='"
//										+ rowdata.idCompartimiento
//										+ "' class='estadoResultado' onchange='changeResultadoFinal("+rowdata.idCompartimiento+");' style='width:120px'><option value='1'> Conforme </option> <option value='2'> Tomar Accion </option> </select>";
//
//							} else {
//
//								if (resultadoRevision == "C") {
//
//									return "<select id='"
//											+ rowdata.idCompartimiento
//											+ "' class='estadoResultado' style='width:120px;pointer-events: none;'> <option value='1' selected> Conforme </option> <option value='2'> Tomar Accion </option> </select>";
//
//								} else if (resultadoRevision == "N") {
//
//									$('#lblDetalle').show();
//									return "<select id='"
//											+ rowdata.idCompartimiento
//											+ "' class='estadoResultado' style='width:120px;pointer-events: none;'> <option value='1'> Conforme </option> <option value='2'selected> Tomar Accion </option> </select>";
//
//								} else {
//
//									return "<select id='"
//											+ rowdata.idCompartimiento
//											+ "' class='estadoResultado' style='width:120px;pointer-events: none;'><option value='1'> Conforme </option> <option value='2'> Tomar Accion </option> </select>";
//								}
//							}
//
//						}
//					});
//}
//
//function bloquearDesbloquearCamposResultadoRevision(Rpt) {
//
//	if (Rpt == 'HABILITAR') {
//        //alert('HABILITAR');
//		$(".estadoResultado").css({
//			pointerEvents : "null"
//		});
//		$("#txtFechaInicio").attr('disabled', false);
//		$("#txtFechaFin").attr('disabled', false);
//		$("#txtHoraInicioH").attr('disabled', false);
//		$("#txtHoraFinH").attr('disabled', false);
//		$("#btnNuevaPers").attr('disabled', false);
//		$("#btnAgregarDoc").attr('disabled', false);
//		$("#btnGuardarRegistro").attr('disabled', false);
//		$("#btnFinalizarRegistro").attr('disabled', false);
//		$("input[type=radio]").attr('disabled', false);
//		$("#txtDetalle").attr('disabled', false);
//		$("#uploadfile").attr('disabled', false);
//		$(".eliminarDoc").css({
//			pointerEvents : "null"
//		});
//		$('.EditarRpersonal').css({
//			pointerEvents : "null"
//		});
//		$('.EliminarRpersonal').css({
//			pointerEvents : "null"
//		});
//
//		} else if (Rpt == 'DESHABILITAR') {
//	
//			$(".estadoResultado").css({
//				pointerEvents : "none"
//			});
//			$("#cmbTipoPersonal").css({
//				pointerEvents : "none"
//			});
//			$("#txtFechaInicio").attr('disabled', 'disabled');
//			$("#txtFechaFin").attr('disabled', 'disabled');
//			$("#txtHoraInicioH").attr('disabled', 'disabled');
//			$("#txtHoraFinH").attr('disabled', 'disabled');
//			$("#btnNuevaPers").attr('disabled', 'disabled');
//			$("#btnAgregarDoc").attr('disabled', 'disabled');
//			$("#btnGuardarRegistro").attr('disabled', 'disabled');
//			$("#btnFinalizarRegistro").attr('disabled', 'disabled');
//			$("input[type=radio]").attr('disabled', 'disabled');
//			$("#txtDetalle").attr('disabled', 'disabled');
//			$("#uploadfile").attr('disabled', 'disabled');
//			$("#txtRuc").attr('disabled', 'disabled');
//			$("#txtTelefono").attr('disabled', 'disabled');
//			$("#txtRazonSocial").attr('disabled', 'disabled');
//			$("#btnValidarRUC").attr('disabled', 'disabled');
//			$(".eliminarDoc").css({
//				pointerEvents : "none"
//			});
//			$('.EditarRpersonal').css({
//				pointerEvents : "none"
//			});
//			$('.EliminarRpersonal').css({
//				pointerEvents : "none"
//			});
//	
//		}
//	}
//	
//	function listarResultadoRevision(idResultadoRevision, fechaInicio, fechaFin) {
//
//	$.ajax({
//		url : baseURL + "pages/InspMantLimp/ConsultarResultadoRevision",
//		type : 'post',
//		async : false,
//		data : {
//			idResultadoRevision : idResultadoRevision
//		},
//		beforeSend : muestraLoading,
//		success : function(data) {
//			ocultaLoading();
//
//			$.each(data.filas, function(index, value) {
//
//				if (value.tipoPersonal == 'I') {
//
//					llenarArrayTbPersonaNatural(idResultadoRevision);
//
//					$("#tipoPersonalAux").val(value.tipoPersonal);
//					$("#chk_PsnalExterno").removeAttr('checked');
//					$("#chk_PsnalInterno").attr('checked', 'checked');
//					$("#personaN").show();
//					$("empresaJ").hide();
//
//				} else if (value.tipoPersonal == 'E') {
//					$("#tipoPersonalAux").val(value.tipoPersonal);
//					$("#chk_PsnalInterno").removeAttr('checked');
//					$("#chk_PsnalExterno").attr('checked', 'checked');
//				}
//
//				if (value.flagPersona == "J") {
//
//					var vOption = "2";
//					llenarArrayTbPersonaNatural(idResultadoRevision);
//					var IdPJ = value.idPersonaJuridica;
//					if (IdPJ !== null) {
//						$("#flagPersonaAux").val(value.flagPersona);
//						listarPersonaJuridica(value.idPersonaJuridica);
//					}
//
//					$('#cmbTipoPersonal option[value="' + vOption + '"]').attr(
//							"selected", true);
//
//					$("#personaN").show();
//					$("#empresaJ").show();
//					$('#cmbTipoPersonal').show();
//
//				} else if (value.flagPersona == "N") {
//
//					var vOption = "1";
//					var IdPJ = value.idPersonaJuridica;
//					llenarArrayTbPersonaNatural(idResultadoRevision);
//
//					if (IdPJ !== null) {
//
//						listarPersonaJuridica(value.idPersonaJuridica);
//					}
//
//					$('#cmbTipoPersonal option[value="' + vOption + '"]').attr(
//							"selected", true);
//
//					$("#personaN").show();
//					$("#empresaJ").hide();
//					$('#cmbTipoPersonal').show();
//
//				}
//
//				$("#txtFechaInicio").val(fechaInicio);
//				$("#txtFechaFin").val(fechaFin);
//				$("#txtHoraInicioH").val(value.horaInicio);
//				$("#txtHoraFinH").val(value.horaFin);
//				$("#txtDetalle").val(value.observacion);
//
//			});
//
//		},
//		error : errorAjax
//	});
//
//}
//
//
//
//
//
//
//
//function llenarArrayTbDocumentos(IdResultadoRevision) {
//
//	$.ajax({
//		url : baseURL + "pages/InspMantLimp/listarDocumentosArray",
//		type : 'post',
//		async : false,
//		data : {
//			idResultadoRevision : IdResultadoRevision
//		},
//		beforeSend : muestraLoading,
//		success : function(data) {
//			ocultaLoading();
//			$.each(data.filas, function(index, value) {
//
//				var idDocumentoAux = value.idDocumentoAdjunto;
//				var nombreDocumento = value.nombreDocumento;
//				var archivoAdjunto = value.archivoAdjunto;
//
//				var objeto = {};
//
//				objeto['idResultadoDocumento'] = idDocumentoAux;
//				objeto['nombreDocumento'] = nombreDocumento;
//				objeto['archivoAdjunto'] = archivoAdjunto;
//
//				dataDocumentA.push(objeto);
//				listarDocumentosLocal(0);
//
//			});
//			listarDocumentosLocal(0);
//		},
//		error : errorAjax
//	});
//}
//
//
//function llenarArrayTbPersonaNatural(IdResultadoRevision) {
//
//	$
//			.ajax({
//				url : baseURL + "pages/InspMantLimp/listarPersonasArray",
//				type : 'post',
//				async : false,
//				data : {
//					idResultadoRevision : IdResultadoRevision
//				},
//				beforeSend : muestraLoading,
//				success : function(data) {
//					ocultaLoading();
//					$
//							.each(
//									data.filas,
//									function(index, value) {
//
//										var idPersonaNatural = value.idPersonaNatural;
//										var idResultadoPersonaNatural = value.idResultadoPersonaNatural;
//										var idTipoDoc = value.idTipoDocumento;
//										var TipoDoc = value.tipoDocumento
//										var nroDoc = value.numeroDocumento;
//										var ApPaterno = value.apellidoPaterno;
//										var ApMaterno = value.apellidoMaterno;
//										var nombre = value.nombre;
//										var cip = value.cip;
//										var telefono = value.telefono;
//
//										var objeto = {};
//
//										objeto['idPersonaNatural'] = idPersonaNatural;
//										objeto['idResultadoPersonaNatural'] = idResultadoPersonaNatural;
//										objeto['idTipoDoc'] = idTipoDoc;
//										objeto['tipoDocumento'] = TipoDoc;
//										objeto['numeroDoc'] = nroDoc;
//										objeto['apellidoPaterno'] = ApPaterno;
//										objeto['apellidoMaterno'] = ApMaterno;
//										objeto['nombre'] = nombre;
//										objeto['nombreCompleto'] = nombre + " "
//												+ ApPaterno + " " + ApMaterno;
//										objeto['telefono'] = telefono;
//
//										dataPersonaN.push(objeto);
//										listarPersonasLocal(0);
//										dataIdRevPersNat.push(idResultadoPersonaNatural);
//
//									});
//
//					listarPersonasLocal(0);
//
//				},
//				error : errorAjax
//			});
//
//}
