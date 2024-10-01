var arrayIdDocumentAdj  =  [];
var dataDocumentAdj     =  [];
var nombreDocumento     =  "";
var idDocumentoAdjunto  =  "";
var idSedePersonal      =  "";
var idResultadoPR       =  "";
var idResultadoPP       =  "";
var idResultadoPD       =  "";
var idUnidadSupervisada =  "";
var idSolicitudPR       =  "";
var fechaInicio         =  "";
var fechaFin            =  "";
var fechaEmision        =  "";
var fechaGNV            =  "";
var horaInicio          =  "";
var horaFin             =  "";
var resultadoRep        =  "";
var codCertificado      =  "";
var observacion         =  "";
var estadoSolicitud     =  "";
var estadoRegistro      =  "";
var idCilindroGlobal  =  "";


$(function() {
  
  // $( "#txtFechaInicio" ).datepicker({ minDate: 0 });
  $( "#txtFechaFin" ).datepicker({ minDate: 0 });
  $( "#txtFechaProxReprueba" ).datepicker({minDate: 0 });
  $("#txtFechaEmision").datepicker({minDate: 0 });
  $("#txtFechaInforme").datepicker({minDate: 0 });

  //$( "#txtFechaInforme" ).attr( "readonly" , "readonly" );
  //$( "#txtFechaInicio" ).attr( "readonly" , "readonly" );
  //$( "#txtFechaFin" ).attr( "readonly" , "readonly" );
  //$( "#txtFechaEmision" ).attr( "readonly" , "readonly" );
  //$( "#txtFechaProxReprueba" ).attr( "readonly" , "readonly" );
  $( "#txtFechaProxReprueba" ).prop( "disabled", true );
  
  fechaActual();
  initInicio();
  initDialogs();
  listarDocumentosLocal(0);
  
});

function formattedDate(d = new Date) {
    let day = String(d.getDate());
    let month = String(d.getMonth() + 1);
    const year = String(d.getFullYear());

    if (day.length < 2) day = '0' + day;
    if (month.length < 2) month = '0' + month;

    return `${day}/${month}/${year}`;
}

function convertDateFormat(string) {
  var info = string.split('/');
  return info[1] + '/' + info[0] + '/' + info[2];
}

function initInicio(){
  confirm.start();
            
  $("#txtFechaInicio").change(function(){
      
    var fecha = new Date();

    var fecha1 = $("#txtFechaInicio").val();
    //var fecha2 = $("#txtFechaFin").val();
    var fechaI = $("#fechaSolicitud").val();

    var valor1 = fecha1.split("/");
    var dia1 =  valor1[0];
    var mes1 =  valor1[1];
    var año1 =  valor1[2];
     
    // var valor2= fecha2.split("/");
    // var dia2 =  valor2[0];
    // var mes2 =  valor2[1];
    // var año2 =  valor2[2];
     
    var valor3 = fechaI.split("/");
    var dia =  valor3[0];
    var mes =  valor3[1];
    var año =  valor3[2];

    var f1 = new Date(año1, mes1, dia1); 
    var fi = new Date(año, mes, dia); 
        // var f2 = new Date(año2, mes2, dia2); 

    if(fechaI.length > 0){
      if(f1 >= fi){
        
      }else{
        var addhtml2 = 'Fecha no válida.';
        // $("#dialog-message-content").html(addhtml2);
        // $("#dialog-message").dialog("open");
        frmMostrarFaltantes("ERROR",addhtml2);
        $("#txtFechaInicio").val(""); 
        return false;
      }
    }
  });
    
    $("#txtFechaFin").change(function(){
      
    var fecha = new Date();

    var fecha1 = $("#txtFechaInicio").val();
    var fecha2 = $("#txtFechaFin").val();
    var fechaI = $("#fechaSolicitud").val();

    var valor1 = fecha1.split("/");
    var dia1 =  valor1[0];
    var mes1 =  valor1[1];
    var año1 =  valor1[2];
     
    var valor2= fecha2.split("/");
    var dia2 =  valor2[0];
    var mes2 =  valor2[1];
    var año2 =  valor2[2];
     
    var valor3 = fechaI.split("/");
    var dia =  valor3[0];
    var mes =  valor3[1];
    var año =  valor3[2];

    var f1 = new Date(año1, mes1, dia1); 
        var fi = new Date(año, mes, dia); 
        var f2 = new Date(año2, mes2, dia2); 

        if(fechaI.length > 0){
            
          if(f1 >= fi  && f1 < f2){
        
      }else{ 
        
        var addhtml2 = 'Fecha no válida.';
          // $("#dialog-message-content").html(addhtml2);
          // $("#dialog-message").dialog("open");
          frmMostrarFaltantes("ERROR",addhtml2);
          $("#txtFechaFin").val("");
          
          return false;
      }
       }
    });

    $("#txtFechaEmision").change(function() {
        $( "#txtFechaProxReprueba" ).prop( "disabled", false );

        var fechaD = $("#txtFechaEmision").val();
        var valor1 = fechaD.split("/");
        var d =  valor1[0];
        var m =  valor1[1];
        var a =  valor1[2];

        var ffecha = new Date(m+'/'+d+'/'+a); 


        var suma = parseInt('5');
        ffecha.setFullYear(ffecha.getFullYear() + suma);
        ffecha.setDate(ffecha.getDate() + suma);
        var valor = formattedDate(ffecha).split("/");
        var dia =  valor[0];
        var mes =  valor[1];
        var anio =  valor[2];

      $("#txtFechaProxReprueba").val( d + '/' + mes + '/' + anio );
      $( "#txtFechaProxReprueba" ).datepicker( "option", "maxDate", dia + '/' + mes + '/' + anio ); 
    //  $("#txtFechaProxReprueba").datepicker({
    //    minDate: 0 ,
    //    maxDate: new Date(selectedDate),
    // //       Date(anio +'/'+ (mes) +'/'+ dia),
    //  });
    });

    $('#cmbResultReprueba').change(function() {
      var resultado="";
        if ($("#cmbResultReprueba").val() == 'A'){
          $("#mostrarFieldset2").hide();
          $("#mostrarFieldset").show();
          $( "#txtFechaProxReprueba" ).prop( "disabled", true );
          resultado = "APROBADO"
        }else if ($("#cmbResultReprueba").val() == 'C'){ // || $("#cmbResultReprueba").val() == 'R'
            resultado = "CONDENADO";
            $("#mostrarFieldset").hide();
            $("#mostrarFieldset2").show();
            $( "#txtFechaProxReprueba" ).prop( "disabled", false );

            if( $("#txtFechaInicio").val() !== "" && $("#txtFechaInicio").val() !== undefined){
                var fechaI = $("#txtFechaInicio").val();
            
              var valor1 = fechaI.split("/");
              var dia =  valor1[0];
              var mes =  valor1[1];
              var anio =  valor1[2];
              $( "#txtFechaInforme" ).datepicker( "option", "maxDate", dia + '/' + mes + '/' + anio ); 
            }
        }else if ($("#cmbResultReprueba").val() == 'R'){
            resultado = "RECHAZADO";
            $("#mostrarFieldset").hide();
            $("#mostrarFieldset2").hide();
            $( "#txtFechaProxReprueba" ).prop( "disabled", false );
        }else{
        	resultado = "";
        	$("#mostrarFieldset").hide();
            $("#mostrarFieldset2").hide();
        	$( "#txtFechaProxReprueba" ).prop( "disabled", true );
        }
        
        $("#txtCodCertificado").val("");
        $("#txtFechaEmision").val("");
        $("#txtFechaProxReprueba").val("");
        $("#txtNumeroInforme").val("");
        $("#txtFechaInforme").val("");
        $("#cmbInspector").val("0");
        $('#txtResultado').text(resultado);
    });

    $("#txtFechaInicio").change(function() {
        
       var fechaI = $("#txtFechaInicio").val();
            
       var valor1 = fechaI.split("/");
       var dia =  valor1[0];
       var mes =  valor1[1];
       var anio =  valor1[2];
       $( "#txtFechaInforme" ).datepicker( "option", "maxDate", dia + '/' + mes + '/' + anio );       
    });

    $("#uploadfile").change(function() {
        
      var filename = $("#uploadfile")[0].files[0];
      
        $('#nombreArchivo').text(filename.name); 
        $("#btnAgregarDoc").prop("disabled", this.files.length == 0);
      
    });

    $('#btnAgregarDoc').click(function(e){
        //confirm.open("¿Desea guardar el registro?","registrarDoc()");
      e.preventDefault();
      e.stopImmediatePropagation();

      if (dataDocumentAdj.length == 0)
        frmConfirmacion("¿Ud est&aacute; seguro de adjuntar el documento?","registrarDoc","","","","");
      else
        frmMostrarFaltantes("LÍMITE EXCEDIDO","NO SE PERMITE AGREGAR MAS DOCUMENTOS")
    });
    
    $('body').on('click', '#registroRV',function(){     
      registrarReprueba();   
    });
    
    $('#btnGuardarRegistroReprueba').click(function(e){
      e.preventDefault();
      e.stopImmediatePropagation();
      camposQueFaltanRegistrar();
    });

    //DescargarDocGNV
    $('body').on('click', '.DescargarDocGNV',function(e){
        e.preventDefault();
        e.stopImmediatePropagation();
        var cadena= $(this).attr("id");
        
        var arrayCadena = cadena.split("%");
        
        var nombreDocumento = arrayCadena[0];
        var archivoAdjunto = arrayCadena[1];



        var blob = b64toBlob(archivoAdjunto, 'application/pdf');
         
        //creamos un FileReader para leer el Blob
        var reader = new FileReader();
        //Definimos la función que manejará el archivo
        //una vez haya terminado de leerlo
        reader.onload = function (event) {
          //Usaremos un link para iniciar la descarga 
          var save = document.createElement('a');
          save.href = event.target.result;
          save.target = '_blank';
          //Truco: así le damos el nombre al archivo 
          save.download = nombreDocumento;
          var clicEvent = new MouseEvent('click', {
            'view': window,
            'bubbles': true,
            'cancelable': true
          });
          //Simulamos un clic del usuario
          //no es necesario agregar el link al DOM.
          save.dispatchEvent(clicEvent);
          //Y liberamos recursos...
          (window.URL || window.webkitURL).revokeObjectURL(save.href);
        };
        //Leemos el blob y esperamos a que dispare el evento "load"
        reader.readAsDataURL(blob);
    });
   
  $('#btnFinalizarRegistroReprueba').click(function(e){
	  
      e.preventDefault();
      e.stopImmediatePropagation();

	    estadoSolicitud =  "F";
	    idResultadoPR   =  $("#idResultadoPR").val();
	    estadoRegistro  =  $("#estadoRegistro").val();
	    
	    var txtFechaInicio = $("#txtFechaInicio").val();
        
        if(txtFechaInicio.length <= 0) {
          
          var addhtml2 = 'Ingrese una fecha de inicio.';
          // $("#dialog-message-content").html(addhtml2);
          // $("#dialog-message").dialog("open");
          frmMostrarFaltantes("ERROR",addhtml2);
          return false;
        }
        
        var cmbResultReprueba = $('#cmbResultReprueba').val();
        
        if(cmbResultReprueba.length <= 0) {
        
          var addhtml2 = 'Seleccione un resultado prueba.';
          // $("#dialog-message-content").html(addhtml2);
          // $("#dialog-message").dialog("open");
          frmMostrarFaltantes("ERROR",addhtml2);
          return false;
        }
        
      if ($("#cmbResultReprueba").val() == 'A'){
            
           var txtCodCertificado = $('#txtCodCertificado').val();
            
           if(txtCodCertificado.length <= 0) {
            
             var addhtml2 = 'Ingrese Código de Certificado de Inspección.';
             // $("#dialog-message-content").html(addhtml2);
             // $("#dialog-message").dialog("open");
             frmMostrarFaltantes("ERROR",addhtml2);
             return false;
           }
            
           var txtFechaEmision = $('#txtFechaEmision').val();
           
           if(txtFechaEmision.length <= 0) {
	            
		        var addhtml2 = 'Ingrese una fecha de emisión.';
		        // $("#dialog-message-content").html(addhtml2);
		        // $("#dialog-message").dialog("open");
		        frmMostrarFaltantes("ERROR",addhtml2);
		        return false;
           	}    
                            
	        var cmbInspector = $('#cmbInspector').val();
	        
	        if(cmbInspector.length <= 0) {
	        
	            var addhtml2 = 'Seleccione un Inspector .';
	            // $("#dialog-message-content").html(addhtml2);
	            // $("#dialog-message").dialog("open");
	            frmMostrarFaltantes("ERROR",addhtml2);
	            return false;
	        } 
               
        }else if ($("#cmbResultReprueba").val() == 'C'){
        	
        	var txtFechaInforme = $('#txtFechaInforme').val();
        	
        	if(txtFechaInforme.length <= 0){
        		
        		var addhtml2 = 'Ingrese Fecha de Informe .';
	            // $("#dialog-message-content").html(addhtml2);
	            // $("#dialog-message").dialog("open");
	            frmMostrarFaltantes("ERROR",addhtml2);
	            return false;
        		
        	}
        	
        	var txtNumeroInforme = $("#txtNumeroInforme").val();
        	
        	if(txtNumeroInforme.length <= 0){
        		
        		var addhtml2 = 'Ingrese Número de Informe.';
	            // $("#dialog-message-content").html(addhtml2);
	            // $("#dialog-message").dialog("open");
	            frmMostrarFaltantes("ERROR",addhtml2);
	            return false;
        		
        	}
        	
            /*if( $("#txtFechaInforme").val() == "" || $("#txtFechaInforme").val() == undefined || 
                $("#txtNumeroInforme").val() == "" || $("#txtNumeroInforme").val() == undefined){
                var fechaIError = '<span style="padding-left: 10px;">Ingresar fecha y numero de informe correctamente.</span><br>';  
                // $("#dialog-message-content").html(fechaIError);
                // $("#dialog-message").dialog("open");  
                frmMostrarFaltantes("ERROR",fechaIError);
                return false;   
            }*/
            
        }
      
	      var txtFechaProxReprueba = $('#txtFechaProxReprueba').val();
	      
	      if(txtFechaProxReprueba.length <= 0) {
	      
	        var addhtml2 = 'Ingrese una fecha próxima de prueba.';
	        // $("#dialog-message-content").html(addhtml2);
	        // $("#dialog-message").dialog("open");
	        frmMostrarFaltantes("ERROR",addhtml2);
	        return false;
	      } 
	        
	      if(dataDocumentAdj.length <= 0) {
	      
	        var addhtml2 = 'Falta agregar documento .';
	        // $("#dialog-message-content").html(addhtml2);
	        // $("#dialog-message").dialog("open");
	        frmMostrarFaltantes("ERROR",addhtml2);
	        return false;
	      }

        if(estadoRegistro == "EN_REGISTRO"){
          
          //confirm.open("No podrá realizar cambios. ¿Desea finalizar el registro?","registrarResultadoPR('" + estadoSolicitud +"','"+ idResultadoPR +"')");
          frmConfirmacion("No podrá realizar cambios. ¿Desea finalizar el registro?","registrarResultadoPR",estadoSolicitud,idResultadoPR,"","");
          
        } else if(estadoRegistro == "NUEVO_REGISTRO"){
          frmConfirmacion("No podrá realizar cambios. ¿Desea finalizar el registro?","registrarResultadoPR",estadoSolicitud,idResultadoPR,"","");
          
          //confirm.open("No podrá realizar cambios. ¿Desea finalizar el registro?","registrarResultadoPR('" + estadoSolicitud +"','"+ idResultadoPR +"')");
        }
      
    });
    
    $('#btnRegresarReprueba').click(function(){
     
      //$('#dialogFrmReprueba').dialog('close');
      
    });
    
    $('body').on('click', '.eliminarDoc',function(){
        
      var cadena= $(this).attr("id");
        var arrayCadena=cadena.split("%");
        
        idDocumentoAdjunto = arrayCadena[0];
        idResultadoPD      = arrayCadena[1];
        
        //confirm.open("¿Ud est&aacute; seguro de Eliminar?","eliminarDoc('" + idResultadoPD + "','" + idDocumentoAdjunto + "')");
        frmConfirmacion("¿Ud est&aacute; seguro de Eliminar?","eliminarDoc","","",idResultadoPD,idDocumentoAdjunto);
    });
};


function fechaActual(){
  
    $( "#fechaActual" ).datepicker({
      dateFormat: "dd/mm/yy",
      firstDay: 1
  }).datepicker("setDate", new Date()); 
} 

function initDialogs() {
    
  $("#dialog-message").dialog({
    
       modal : true,
    autoOpen : false,
     buttons : {
      'Ok' : {
            text : 'Ok',
            id : 'button-id',
            click : function(){
              $(this).dialog("close");
            }
        } 
    }
  });

  $("#dialog-message_registroRV").dialog({
    
    modal : true,
    autoOpen : false,
    buttons : {
      'Ok' : {
            text : 'Ok',
            id : 'registroRV',
            click : function(){
              $(this).dialog("close");
            }
        } 
    }
  });
}

function formatFecha(fecha){
  
  var dateVar = fecha;
  var d=new Date(dateVar);
  
  if((d.getMonth()+1) < 10){
    var mes = '0' + (d.getMonth() + 1);
  }else{
    var mes = d.getMonth() + 1;
  }
  
  return  d.getDate()  + '/' + mes + '/' + d.getFullYear();
}

function formatoFecha(fecha){
  
  var info = fecha.split('/');
  
    return info[1] + '/' + info[0] + '/' + info[2];
    
}

function registrarReprueba(){
  
   estadoSolicitud =  "E";
    idResultadoPR   =  $("#idResultadoPR").val();
    estadoRegistro  =  $("#estadoRegistro").val();
   
   if(estadoRegistro == "EN_REGISTRO"){    
    //confirm.open("¿Desea guardar el registro?","registrarResultadoPR('" + estadoSolicitud +"','"+ idResultadoPR +"')");
    frmConfirmacion("¿Desea guardar el registro?","registrarResultadoPR",estadoSolicitud,idResultadoPR,"","");
    
   } else if(estadoRegistro == "NUEVO_REGISTRO"){
    //confirm.open("¿Desea guardar el registro?","registrarResultadoPR('" + estadoSolicitud +"','"+ idResultadoPR +"')");
    frmConfirmacion("¿Desea guardar el registro?","registrarResultadoPR",estadoSolicitud,idResultadoPR,"","");
   }
}

function frmConfirmacion(mensaje,accion,estadoSolicitud,idResultadoPR,idResultadoPD,idDocumentoAdjunto){
    
    bootbox.confirm({
          title: "CONFIRMACIÓN",
        message: mensaje,
        buttons: {
            confirm: {
                label: 'Aceptar',
                className: 'btn btn-primary'
            },
            cancel: {
                label: 'Cancelar',
                className: 'btn btn-default'
            }
        },
        callback: function (result) {
            
            if(result==true){
                if(accion == "registrarResultadoPR"){
                  registrarResultadoPR(estadoSolicitud,idResultadoPR);
                } else if(accion == "registrarDoc") {
                  registrarDoc();
                } else if(accion == "eliminarDoc") {
                  eliminarDoc(idResultadoPD,idDocumentoAdjunto);
                }                  
            }          
        }
    });
}

function camposQueFaltanRegistrar() {
  
	var fechaInicio = "";
	var fechaFin = "";
	var horaInicio = "";
	var horaFin = "";
	var CodCertificado = "";
	var FechaEmision = "";
	var ResultReprueba = "";
	var Inspector = "";
	var FechaProxReprueba = "";
	var documento = "";
	var encontrado = "";
	var fechaInforme ="";
	var numeroInforme = "";
	
	var txtFechaInicio = $("#txtFechaInicio").val();
    
	if(txtFechaInicio.length <= 0) {
         
		fechaInicio = '<span style="padding-left: 20px;">Seleccionar una fecha de inicio.</span><br>';
		encontrado = 1;
		
	}
	
	var cmbResultReprueba = $('#cmbResultReprueba').val();
	  
	if(cmbResultReprueba.length <= 0) {
	      
       ResultReprueba = '<span style="padding-left: 20px;">Seleccionar un resultado prueba.</span><br>';
       encontrado = 1;
       
	}

	if ($("#cmbResultReprueba").val() == 'A'){

		var txtCodCertificado = $('#txtCodCertificado').val();
    
		if(txtCodCertificado.length <= 0) {
        
			CodCertificado = '<span style="padding-left: 20px;">Ingresar Número de Certificado.</span><br>';
			encontrado = 1;
			
		}
    
		var txtFechaEmision = $('#txtFechaEmision').val();
   
		if(txtFechaEmision.length <= 0) {
      
			FechaEmision = '<span style="padding-left: 20px;">Ingresar una fecha de emisión.</span><br>';  
			encontrado = 1;
			
		} 
        
		var cmbInspector = $('#cmbInspector').val();
    
		if(cmbInspector.length <= 0) {
      
			Inspector = '<span style="padding-left: 20px;">Seleccionar un Inspector.</span><br>';
			encontrado = 1; 
		
		} 
    
		var txtFechaProxReprueba = $('#txtFechaProxReprueba').val();
	    
		if(txtFechaProxReprueba.length <= 0) {
	  
			FechaProxReprueba = '<span style="padding-left: 20px;">Ingresar una fecha próxima de reprueba.</span><br>';    
	        encontrado = 1; 
		} 
    
	}else if ($("#cmbResultReprueba").val() == 'C'){
		
		var txtFechaInforme = $("#txtFechaInforme").val();
		
		if(txtFechaInforme.length <= 0){
			fechaInforme = '<span style="padding-left: 20px;">Ingresar una fecha de Informe.</span><br>';
			encontrado = 1; 
		}
		
		var txtNumeroInforme = $("#txtNumeroInforme").val();
		
		if(txtNumeroInforme.length <= 0){
			numeroInforme = '<span style="padding-left: 20px;">Ingresar Número de Informe.</span><br>';
			encontrado = 1; 
		}
		
	    /*if( $("#txtFechaInforme").val() == "" || $("#txtFechaInforme").val() == undefined || 
	        $("#txtNumeroInforme").val() == "" || $("#txtNumeroInforme").val() == undefined){
	      fechaInforme = '<span style="padding-left: 10px;">Ingresar fecha y numero de informe correctamente.</span><br>';    
	      encontrado = 2;      
	    }*/
	    
	}
	

 
	if (dataDocumentAdj.length <= 0) {
  
		documento = '<span style="padding-left: 20px;">Agregar documento.</span><br>';
		encontrado = 1;
	}
   

if (encontrado == 1) {
  
  var addhtml2 = "Faltan campos obligatorios por llenar:"+"<br><br>"+ fechaInicio + CodCertificado + FechaEmision + ResultReprueba + Inspector + fechaInforme + numeroInforme + FechaProxReprueba + documento;
    
     // $("#dialog-message-content_registroRV").html(addhtml2);       
     // $("#dialog-message_registroRV").dialog("open");

  var title = 'COMPLETE EL FORMULARIO';
  var tex = "";

  tex = '<div class="row">'+
                '<div class="col-xs-12 col-sm-12 ">'+
                    '<form id="formCantProg" action="" method="post" name="form11" class="form-horizontal">'+
                        '<div class="col-sm-12"><div class="form-group">'+
                            '<label for=""></label>'+addhtml2;
                            //'<textarea class="form-control"  disabled="" style="100px">';


  tex = tex + '</div></div></form></div></div>' ; 
  confirmarRegistro(title,tex);
  
   return false;

 } else {
    if (encontrado == 2){
      var addhtml2 = fechaInforme+"<br>"; 
      var title= 'FALTAN CAMPOS OBLIGATORIOS POR LLENAR';

      // $('<div id="nuevo"></div>').appendTo('body')
      // .html('<div id="aqui"> </div>')
      // .dialog({
      //     modal: true, title: 'FALTAN CAMPOS OBLIGATORIOS POR LLENAR', zIndex: 10000, autoOpen: true,
      //     width: 350, resizable: false,
      //     buttons: {
      //         Aceptar: function () {              
      //             $(this).dialog("close");
      //         },
      //     },
      //     close: function (event, ui) {
      //         $(this).remove();
      //         $(this).dialog("close");
      //     }
      // });

      var tex = "";
      tex = '<h6>'+ addhtml2;
      tex = tex + '</h6>';
      $("#aqui").append(tex);

      confirmarRegistro(title,tex);

      return false;
    }else{  
      registrarReprueba();
    }
 }

}

function confirmarRegistro(titulo,mensaje){
    bootbox.alert({
          title: titulo,
        message: mensaje,
        callback: function () {
          registrarReprueba();          
        }
    })
}

function frmMostrarFaltantes(titulo,mensaje){
    bootbox.alert({
          title: titulo,
        message: mensaje,
        callback: function () {
            $("#btnRegresar").click();
            $(".tab_iml").click();           
        }
    })
}

function repruebaCilindrosGNV(idUnidadSupervisada,idEmpresaAcreditada,nombreEmpresa,modulo,cilindro,fechaCreacion,fechaSolicitud,idSolicitudPR,estado,idResultadoPR,numeroSerie,idcilindro){
  // alert(fechaCreacion);
  var fechaD = $("#txtFechaInicio").val();
  var valor1 = fechaD.split("/");
  var d =  valor1[1];
  var m =  valor1[0];
  var a =  valor1[2]; 
  
  var fechaActual = new Date();
	
	if(fechaActual.getDate() < 10){
		var diaA = '0' + fechaActual.getDate();
	}else{
		var diaA = fechaActual.getDate();
	}
		   
	if((fechaActual.getMonth()+1) < 10){
		var mesA = '0' + (fechaActual.getMonth() + 1);
	}else{
		var mesA = fechaActual.getMonth() + 1;
	}
	
	var anioA = fechaActual.getFullYear();

  $( "#txtFechaInicio" ).datepicker({ minDate: fechaCreacion });
  $( "#txtFechaInicio" ).datepicker( "option", "maxDate",  diaA + '/' + mesA + '/' + anioA );
  $("#txtFechaInicio").val(diaA + '/' + mesA + '/' + anioA);
  $('#idUnidadSupervisada').val(idUnidadSupervisada); 
  $('#idEmpresaSupervisada').val(idEmpresaAcreditada);
  $('#txtEmpAcreditada').text(nombreEmpresa);
  $('#txtModulo').text(modulo);
  $('#txtCilindro').text(cilindro);
  $('#txtNroSerie').text(' '+numeroSerie);
  $('#fechaSolicitud').val(fechaSolicitud);
  $('#idSolicitudPR').val(idSolicitudPR);
  $("#idResultadoPR").val(idResultadoPR);
  $('#estadoRegistro').val(estado);
  idCilindroGlobal = idcilindro;

  
    if(estado == "NUEVO_REGISTRO"){
      
      cargarInspector(idEmpresaAcreditada);
      cargarOperador(idUnidadSupervisada);
      
    } else if(estado == "EN_REGISTRO"){
            
      cargarInspector(idEmpresaAcreditada);
      cargarOperador(idUnidadSupervisada);
      listarResultadoPruebaReprueba(idResultadoPR);
      llenarArrayTbDocumentos(idResultadoPR);
    
    } else if(estado == "CONSULTAR"){
      
      cargarInspector(idEmpresaAcreditada);
      cargarOperador(idUnidadSupervisada);
      listarResultadoPruebaReprueba(idResultadoPR);
      llenarArrayTbDocumentos(idResultadoPR);
    }
    

}

function bloquearDesbloquearCampos(Rpt){
  
  if(Rpt == 'BLOQUEAR'){
    
    $("#txtFechaInicio").attr('disabled','disabled');
    $('#txtFechaFin').attr('disabled','disabled');  
    $('#txtHoraInicioH').attr('disabled','disabled');
    $('#txtHoraFinH').attr('disabled','disabled');
    $('#txtCodCertificado').attr('disabled','disabled');
    $('#txtFechaEmision').attr('disabled','disabled');
    $('#cmbResultReprueba').css({pointerEvents: "none"});
    $('#cmbInspector').css({pointerEvents: "none"});
    $('#txtFechaProxReprueba').attr('disabled','disabled');
    $("#txtObservacion").attr('disabled','disabled');
    $("#uploadfile").attr('disabled','disabled');
    $(".eliminarDoc").css({pointerEvents: "none"});
    $("#btnGuardarRegistroReprueba").attr('disabled','disabled');
    $("#btnFinalizarRegistroReprueba").attr('disabled','disabled');
    $("#txtNumeroInforme").attr('disabled','disabled');
    $("#txtFechaInforme").attr('disabled','disabled');
  }
  
  
}

// $('#cmbResultReprueba').on('change', function() {
  
//   var resultado;
  
//   switch ($(this).val()) {
      
//       case "A":
//         resultado = "APROBADO";
//         $('#txtFechaProxReprueba').attr('disabled','disabled');
//           break;
//       case "C":
//         resultado = "CONDENADO";
//         $('#txtFechaProxReprueba').val("");
//           break;
//       case "R":
//         resultado = "RECHAZADO";
//         $('#txtFechaProxReprueba').val("");
//   }
     
//   $('#txtResultado').text(resultado);

//  });


function listarResultadoPruebaReprueba(idResultadoPruebaReprueba){
  
    $.ajax({
        url:baseURL + "pages/repruebasCilindroGNV/listarResultadoPruebaReprueba",
        type:'post',
        async:false,
        data:{
          idResultadoPruebaReprueba  : idResultadoPruebaReprueba,                
        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
                         
            $.each(data.filas, function( index, value ) {
              
              var resultado;
              
              switch (value.resultadoPrueba) {
                  
                  case "A":
                    $("#mostrarFieldset").show();
                    resultado = "APROBADO";
                      break;
                  case "C":
                    $("#mostrarFieldset2").show();
                    resultado = "CONDENADO";
                      break;
                  case "R":
                    // $("#mostrarFieldset2").show();
                    resultado = "RECHAZADO";
              }
              
              $('#txtHoraInicioH').val(value.horaInicio);
              $('#txtHoraFinH').val(value.horaFin);
              $('#txtResultado').text(resultado);
              $('#txtCodCertificado').val(value.numeroCertificado);              
              $('#cmbResultReprueba option[value="'+ value.resultadoPrueba +'"]').attr("selected", true);              
              $("#txtObservacion").val(value.observacion);
              $("#txtNumeroInforme").val(value.numeroInforme);
              
              if(value.fechaProximaPrueba !== null && value.fechaProximaPrueba !== "" && value.fechaProximaPrueba !== undefined)
                $('#txtFechaProxReprueba').val(formatFecha(value.fechaProximaPrueba));
                //Validación--------------------------------------------
              	if(resultado == "APROBADO"){
              		if(value.fechaEmisionCertificado !== null && value.fechaEmisionCertificado !== "" && value.fechaEmisionCertificado !== undefined){
              			$( "#txtFechaProxReprueba" ).prop( "disabled", false );
              		}else{
              			$( "#txtFechaProxReprueba" ).prop( "disabled", true );
              		}
              	}else if(resultado == "CONDENADO"){
              		$( "#txtFechaProxReprueba" ).prop( "disabled", false );
              	}else if(resultado == "RECHAZADO"){
              		$( "#txtFechaProxReprueba" ).prop( "disabled", false );              		
              	}else{
              		$( "#txtFechaProxReprueba" ).prop( "disabled", true );
              	}
                //----------------------------------------------------------
              if(value.fechaEmisionCertificado !== null && value.fechaEmisionCertificado !== "" && value.fechaEmisionCertificado !== undefined)
                $('#txtFechaEmision').val(formatFecha(value.fechaEmisionCertificado));
              if(value.fechaInicio !== null && value.fechaInicio !== "" && value.fechaInicio !== undefined)
                $("#txtFechaInicio").val(formatFecha(value.fechaInicio));
              if(value.fechaFin !== null && value.fechaFin !== "" && value.fechaFin !== undefined)
                $('#txtFechaFin').val(formatFecha(value.fechaFin)); 
              if(value.fechaInforme !== null && value.fechaInforme !== "" && value.fechaInforme !== undefined) 
                $("#txtFechaInforme").val(formatFecha(value.fechaInforme));
              
              consultarPersonalAutorizado(idResultadoPruebaReprueba)
              
              
            });
            
        },
        error:errorAjax
    });
}

function consultarPersonalAutorizado(idResultadoPruebaReprueba){
  
  $.ajax({
        url:baseURL + "pages/repruebasCilindroGNV/consultarTablaResultadoPruebaPersonal",
        type:'post',
        async:false,
        data:{
           idResultadoPruebaReprueba : idResultadoPruebaReprueba,          
        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();

         if(data.registros > 0){
           
          $.each(data.filas, function( index, value ) {
              
            $('#cmbInspector option[value="'+ value.idSedePersonalAutorizado +'"]').attr("selected", true);
            });
           
         }

        },
        error:errorAjax
    });
}

function registrarResultadoPR(estadoSolicitud,idResultadoPruebaReprueba){
    if(idResultadoPR !== 'null'){
    
    idResultadoPR = idResultadoPruebaReprueba;
    
  }else{
    
    idResultadoPR = "";
  }
  
  idSolicitudPR  =  $('#idSolicitudPR').val();
    horaInicio     =  $('#txtHoraInicioH').val();
    horaFin        =  $('#txtHoraFinH').val();
    codCertificado =  $('#txtCodCertificado').val();
    resultadoRep   =  $('#cmbResultReprueba').val();
    observacion    =  $('#txtObservacion').val();
    var fechaInforme;
    
    if(resultadoRep == 'C' ){
        if ( $("#txtFechaInforme").val() == "" ||  $("#txtFechaInforme").val() == undefined){
          fechaInforme = new Date(0);
        }
        else{
          fechaInforme = formatoFecha( $("#txtFechaInforme").val() );
        }
    }
    
    
    if ( $("#txtFechaFin").val() == "" ||  $("#txtFechaFin").val() == undefined){
        
     // fechaFin = new Date( $("#txtFechaFin").val() );
     fechaFin = new Date( 0 );
     
   } else {
        
     fechaFin = formatoFecha($("#txtFechaFin").val());  
  }
      
  if ( $("#txtFechaInicio").val() == "" ||  $("#txtFechaInicio").val() == undefined){
        
     // fechaInicio  = new Date( $("#txtFechaInicio").val() );
     fechaInicio  = new Date( 0 );
  
  } else {
          
     fechaInicio  = formatoFecha($("#txtFechaInicio").val());       
  }
  
  if ( $("#txtFechaEmision").val() == "" ||  $("#txtFechaEmision").val() == undefined){
        
     // fechaEmision  = new Date( $("#txtFechaEmision").val() );
     fechaEmision  = new Date( 0 );
  
  } else {
         
     fechaEmision  = formatoFecha($("#txtFechaEmision").val());       
  }
  
  if ( $("#txtFechaProxReprueba").val() == "" ||  $("#txtFechaProxReprueba").val() == undefined){
        
    // fechaGNV  = new Date( $("#txtFechaProxReprueba").val() );
    fechaGNV  = new Date( 0 );
  
  } else {
         
    fechaGNV  = formatoFecha($("#txtFechaProxReprueba").val());       
  }

    $.ajax({
         url:baseURL + "pages/repruebasCilindroGNV/registrarResultadoPruebaReprueba",
        type:'post',
       async:false,
        data:{
          idResultadoPR  : idResultadoPR,
          idSolicitudPR  : idSolicitudPR,
          fechaInicio    : fechaInicio,
            horaInicio     : horaInicio,
            fechaFin       : fechaFin, 
            horaFin        : horaFin,
            codCertificado : codCertificado,
            fechaEmision   : fechaEmision, 
            resultadoRep   : resultadoRep,
            fechaGNV       : fechaGNV,
            observacion    : observacion, 
            fechaInforme   : fechaInforme,
            numeroInforme  : $("#txtNumeroInforme").val()          
        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
               
                if(data.resultado=="0"){
                  
                  idUnidadSupervisada  =  $("#idUnidadSupervisada").val();
                  idResultadoPR  =  data.idResultadoPruebaReprueba;
                         
                  $("#idResultadoPR").val(idResultadoPR);
                  actualizarCilindro();                    
                  actualizarEstadoSolicitudPruebaReprueba(estadoSolicitud,idSolicitudPR);
                  listarRepruebas(0,idUnidadSupervisada)
                  consultarTablaResultadoPruebaPersonal(idResultadoPR); 
                
                if (arrayIdDocumentAdj.length > 0) {

                   registrarResultadoDoc(idResultadoPR);
              }
                
                listarDocumentosLocal(0);
                arrayIdDocumentAdj.length=0;
                
                // $('#dialogFrmReprueba').dialog('close'); 
                $("#ResRepbaGnv .close").click();
              }
            
        },
        error:errorAjax
    });
}

function actualizarEstadoSolicitudPruebaReprueba(estadoSolicitud,idSolicitudPruebaReprueba){
  
  $.ajax({
        url:baseURL + "pages/repruebasCilindroGNV/actualizarEstadoSolicitudPruebaReprueba",
        type:'post',
        async:false,
        data:{
            
         idSolicitudPruebaRp : idSolicitudPruebaReprueba,
                      estado : estadoSolicitud,

        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            
            if(data.resultado=="0"){
                idUnidadSupervisada  =  $("#idUnidadSupervisada").val();
                //listarTanqueCL(0,idUnidadSupervisada);
                
                 $.ajax({
                        url:baseURL + "pages/repruebasCilindroGNV/registrarPhgTrazSolicitud",
                        type:'post',
                        async:false,
                        data:{
                            //queda aqui
                           idSolicitudTraz : "",
                              idTipoMotivo : "",
                       idSolicitudPruebaRp : idSolicitudPruebaReprueba,
                                    estado : estadoSolicitud,
                                     fecha : formatoFecha($("#fechaActual").val()) ,
                                    motivo : "",
                               observacion : "",
                        },
                        beforeSend:muestraLoading,
                        success:function(data){
                            ocultaLoading();
                            if(data.resultado=="0"){
  
                            }
                        },
                        error:errorAjax
                    }); 
               
            }
        },
        error:errorAjax
    }); 
}

function actualizarCilindro(){
  var estadoC
  if ( $("#cmbResultReprueba").val() == 'C' )
    estadoC = '0';
  if ( $("#cmbResultReprueba").val() == 'A' )
    estadoC = '1';
  if ( $("#cmbResultReprueba").val() == 'R' )
    estadoC = '2';

  $.ajax({
        url:baseURL + "pages/repruebasCilindroGNV/actualizarEstadoCilindro",
        type:'post',
        async:false,
        data:{
            
          idCilindro : idCilindroGlobal,
          estado : estadoC,

        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            
            if(data.resultado=="0"){
               
            }
        },
        error:errorAjax
    }); 
}

function consultarTablaResultadoPruebaPersonal(idResultadoPruebaReprueba) {
  
    $.ajax({
          url:baseURL + "pages/repruebasCilindroGNV/consultarTablaResultadoPruebaPersonal",
          type:'post',
          async:false,
          data:{
             idResultadoPruebaReprueba : idResultadoPruebaReprueba,          
          },
          beforeSend:muestraLoading,
          success:function(data){
              ocultaLoading();
              
              
           if(data.registros > 0){
             
            $.each(data.filas, function( index, value ) {
                
                  idResultadoPP  =  value.idResultadoPruebaPersonal;
                  registrarResultadoPruebaPersonal(idResultadoPP);
              });
             
           } else {
             
                 registrarResultadoPruebaPersonal("");
           }

          },
          error:errorAjax
      });
}

function registrarResultadoPruebaPersonal(idResultadoPruebaPersonal) {
  
  idResultadoPR  = $("#idResultadoPR").val();
  idSedePersonal = $("#cmbInspector").val();
  
  if(idSedePersonal == "" && idResultadoPruebaPersonal != ""){
	  //Si no ha elegido personal que lo elimine
	  $.ajax({
	        url:baseURL + "pages/resultadosPruebasHermeticidad/eliminarResultadoPruebaPersonal",
	        type:'POST',
	        async:false,
	        data:{
	        	
	        	idResultadoPruebaPersonal : idResultadoPruebaPersonal
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
		            idUnidadSupervisada  =  $("#idUnidadSupervisada").val();
	                idResultadoPR  =  $("#idResultadoPR").val();
		       
		        if(data.resultado=="0"){
		                                                      
		        }
	        },
	        error:errorAjax
	    });
	  
  }else if(idSedePersonal != ""){
   
	  $.ajax({
          url:baseURL + "pages/repruebasCilindroGNV/registrarResultadoPruebaPersonal",
          type:'POST',
          async:false,
          data:{
            
            idResultadoPP  : idResultadoPruebaPersonal,
            idResultadoPR  : idResultadoPR,
            idSedePersonal : idSedePersonal
            
          },
          beforeSend:muestraLoading,
          success:function(data){
              ocultaLoading();
                  idUnidadSupervisada  =  $("#idUnidadSupervisada").val();
                        idResultadoPR  =  $("#idResultadoPR").val();
               
                if(data.resultado=="0"){
                                                              
                }
              
          },
          error:errorAjax
      });
  
	}

}

function b64toBlob(b64Data, contentType, sliceSize) {
  contentType = contentType || '';
  sliceSize = sliceSize || 512;

  var byteCharacters = atob(b64Data);
  var byteArrays = [];

  for (var offset = 0; offset < byteCharacters.length; offset += sliceSize) {
    var slice = byteCharacters.slice(offset, offset + sliceSize);

    var byteNumbers = new Array(slice.length);
    for (var i = 0; i < slice.length; i++) {
      byteNumbers[i] = slice.charCodeAt(i);
    }

    var byteArray = new Uint8Array(byteNumbers);

    byteArrays.push(byteArray);
  }
    
  var blob = new Blob(byteArrays, {type: contentType});
  return blob;
}

function registrarDoc(){
    
    var form = $('#fileUploadForm')[0];
    var data = new FormData(form);
    
    $.ajax({
            url:baseURL + "pages/repruebasCilindroGNV/registrarDocumento",
        enctype: 'multipart/form-data',
           type:'post',
    processData: false,
      contentType: false, 
            cache: false,
             data: data,
       beforeSend: muestraLoading,
      
       success:function(data){
          ocultaLoading();
          if(data.resultado=="0"){
            var input = $('#uploadfile');
            input.replaceWith(input.val('').clone(true));
            $('#nombreArchivo').text("")
            $("#btnAgregarDoc").attr('disabled','disabled');
              
                idResultadoPD = "";
                idDocumentoAdjunto = data.idDocumento;
                nombreDocumento = data.nombreDocumento;

              var objeto = {};
              
              objeto['idResultadoPruebaDocumento'] = idResultadoPD;
              objeto['idDocumentoAdjunto'] = idDocumentoAdjunto;
              objeto['nombreDocumento'] = nombreDocumento ;

              dataDocumentAdj.push(objeto);
              arrayIdDocumentAdj.push(idDocumentoAdjunto);   
              listarDocumentosLocal(0);
              
          }else{

          }
      },
      error:errorAjax
    });     
}

function registrarResultadoDoc(idResultadoPruebaReprueba){
   
    $.each(arrayIdDocumentAdj, function(index,value){
      
      idDocumentoAdjunto = value;
           idResultadoPR = idResultadoPruebaReprueba;
      
      $.ajax({
          url:baseURL + "pages/repruebasCilindroGNV/registrarResultadoDocumento",
          type:'post',
          async:false,
          data:{
            
            idResultadoPruebaReprueba : idResultadoPR,
              idDocumentoAdjunto      : idDocumentoAdjunto,
          },
          beforeSend:muestraLoading,
          success:function(data){
              ocultaLoading();
              
              if(data.resultado=="0"){
                 
              }
          },
          error:errorAjax
      }); 
      
    });
} 

function  llenarArrayTbDocumentos(idResultadoPruebaReprueba){

    $.ajax({
        url: baseURL + "pages/repruebasCilindroGNV/listarDocumentosArray",
        type:'post',
        async:false,
        data:{
          idResultadoPruebaReprueba : idResultadoPruebaReprueba
        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            $.each(data.filas, function( index, value ) {

                    idResultadoPD = value.idResultadoPruebaDocumento;
                      idResultadoPR = value.idResultadoPruebaReprueba;
               idDocumentoAdjunto = value.idDocumentoAdjunto;
                    nombreDocumento = value.nombreDocumento;
                    archivoAdjunto = value.archivoAdjunto


                  var objeto = {};
                  
                  objeto['idResultadoPruebaDocumento'] = idResultadoPD;
                  objeto['idResultadoPruebaReprueba'] = idResultadoPR;
                  objeto['idDocumentoAdjunto'] = idDocumentoAdjunto;
                  objeto['nombreDocumento'] = nombreDocumento ;
                  objeto['archivoAdjunto'] = archivoAdjunto ;


                  dataDocumentAdj.push(objeto);
                  listarDocumentosLocal(0);

           });
        },
        error:errorAjax
    }); 
}

function cargarInspector(idEmpresaAcreditada) {
  
      $.ajax({
          url:baseURL + "pages/repruebasCilindroGNV/cargarInspector",
          type:'post',
          async:false,
          data:{
            idEmpresaAcreditada:idEmpresaAcreditada,
            tipoPrueba : 'REPRUEBA CILINDRO GNV',
            flagSedePersonalAutoriazado : 'S'
          },
          beforeSend:muestraLoading,
          success:function(data){
            
              ocultaLoading();
              fill.combo(data.filas,'idSedePersonalAutorizado','nombreCompleto','#cmbInspector');
              
          },
          error:errorAjax
      });
}

function cargarOperador(idUnidadSupervisada) {
  
    $.ajax({
        url:baseURL + "pages/repruebasCilindroGNV/cargarOperador",
        type:'post',
        async:false,
        data:{
          idUnidadSupervisada:idUnidadSupervisada
        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
           $.each(data.filas, function( index, value ) {
            $("#txtNombreEmp").text(value.razonSocial);
            $("#txtRH").text(value.numeroIdentificacion);
            $("#txtUnidadSupervisada").text(value.nombreUnidad);
            $("#txtDireccion").text(value.direccion);
           });
            
        },
        error:errorAjax
    });
}

function eliminarDoc(idResultadoPruebaDocumento , idDocumentoAdjunto ){
  
  for (var i in dataDocumentAdj) {
       if (dataDocumentAdj[i].idDocumentoAdjunto == idDocumentoAdjunto) {

         dataDocumentAdj.splice(i, 1);
         arrayIdDocumentAdj.splice(i, 1);
         break;
       }
   }
  
   listarDocumentosLocal(0);
   
   
   if(idDocumentoAdjunto !== '' ){
     
      eliminarDocumentoAdjunto(idDocumentoAdjunto);
   }
   
   if(idResultadoPruebaDocumento !== '' ){

      eliminarResultadoPruebaDocumento(idResultadoPruebaDocumento);
   }
}

function eliminarDocumentoAdjunto(idDocumentoAdjunto){
        
      $.ajax({
            url:baseURL + "pages/repruebasCilindroGNV/eliminarDocumentoAdjunto",
            type:'post',
            async:false,
            data:{
              
              idDocumentoAdjunto: idDocumentoAdjunto
            },
            beforeSend:muestraLoading,
            success:function(data){
                ocultaLoading();
                if(data.resultado=="0"){

                  listarDocumentosLocal(0);
                    
                }else{
                  

                }
            },
            error:errorAjax
        });
}

function eliminarResultadoPruebaDocumento(idResultadoPruebaDocumento){
  
    $.ajax({
          url:baseURL + "pages/repruebasCilindroGNV/eliminarResultadoPruebaDocumento",
          type:'post',
          async:false,
          data:{
            
            idResultadoPruebaDocumento: idResultadoPruebaDocumento
          },
          beforeSend:muestraLoading,
          success:function(data){
              ocultaLoading();
              if(data.resultado=="0"){

                listarDocumentosLocal(0);
                  
              }else{
                

              }
          },
          error:errorAjax
      });
  
}

function listarDocumentosLocal(flg_load) {
    
    if (flg_load === undefined) {
        flg_load = 1;
    }
    
    $("#gridContenedorDocumentos").html("");
    
    var grid = $("<table>", {
        "id": "gridDocumentos"
    });
    
    var pager = $("<div>", {
        "id": "paginacionDocumentos"
    });
    
    $("#gridContenedorDocumentos").append(grid).append(pager);
    
    var nombres = ['','','','DOCUMENTO', '', 'ARCHIVO', ''];
    var columnas = [
        {name: "idResultadoPruebaDocumento", sortable: false, hidden: true, align: "center"},
        {name: "idDocumentoAdjunto", sortable: false, hidden: true, align: "center"},
        {name: "idResultadoPruebaReprueba", sortable: false, hidden: true, align: "center"},
        {name: "nombreDocumento", width: 655, sortable: false, hidden: false, align: "center"},
        {name: "archivoAdjunto", sortable: false, hidden: true, align: "center"},
        {name: "archivo", width: 105, sortable: false, hidden: false, align: "center", formatter:"ArchivoLDE"},
        {name: "opcion", sortable: false, hidden: true, align: "center", formatter:"OpLDE"}
    ]; 
 
    grid.jqGrid({
        
      data: dataDocumentAdj,
      datatype: "local",
        hidegrid: false,
        rowNum: 10,
        pager: "#paginacionDocumentos",
        emptyrecords: "No se encontraron resultados",
        recordtext: "{0} - {1}",
        loadtext: "Cargando",
        colNames: nombres,
        colModel: columnas,
        height: "auto",
        viewrecords: true,
        caption: "Listado de Documentos",
        jsonReader: {
            root: "dataDocumentAdj",
            page: "pagina",
            total: "total",
            records: "registros",
            repeatitems: false
        },
        onSelectRow: function(rowid, status) {
            grid.resetSelection();
        },
        onCellSelect: function (cellcontent) {
            var rowData = $(this).jqGrid("getRowData", cellcontent);
            nombreEmpresa = rowData.razonSocial;
        },
        loadError: function(jqXHR) {
            errorAjax(jqXHR);
        }
    });
    jQuery.extend($.fn.fmatter, {
        OpLDE: function(cellvalue, options, rowdata) {
            
           var iconbutton ='';
           
           if($("#estadoRegistro").val()=="CONSULTAR"){
        	   
        	   iconbutton = "<img src=\"" + baseURL + "/../images/cancel2.png\" class='eliminarDoc' id='"+ rowdata.idDocumentoAdjunto +"%"+ rowdata.idResultadoPruebaDocumento +"' style=\"cursor: pointer;\" title=\"SOLO LECTURA\"/>"
        	   
           }else{

        	   iconbutton = "<img src=\"" + baseURL + "/../images/eliminar.gif\" class='eliminarDoc' id='"+ rowdata.idDocumentoAdjunto +"%"+ rowdata.idResultadoPruebaDocumento +"' style=\"cursor: pointer;\" title=\"Eliminar\"/>"  
           
           }
           return iconbutton;

        }
    });
    
    jQuery.extend($.fn.fmatter, {
      ArchivoLDE: function(cellvalue, options, rowdata) {
        return "<img src=\"" + baseURL + "/../images/file_doc.png\" class='DescargarDocGNV' id='"+ rowdata.nombreDocumento +"%"+ rowdata.archivoAdjunto +"' style=\"cursor: pointer;\" title=\"Descargar\"/>"
            
        }
    });
}