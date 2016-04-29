$(function() {
   $('#default').puigrowl();
   regresar();
   guardar();
   initPopUp();
    $('#txtCodigo').validCampoNumero(numeros_caracteres); 
});
function regresar(){
       $('#btnRegresarListado').click(function(){
         window.location= baseURL + 'pages/maestroColumna/inicio?dominio=' + $("#txtDominio").val() + '&descripcion=' +$("#txtDescripcionTabla").val();
    
       });
   
}
function limpiarCamposColumna(){
  
    $("#txtDescripcion").val("");
    $("#txtCodigo").val("");
}
function guardar(){
     $('#btnGuardar').click(function(){
         if(   $("#txtDescripcion").val()==="" ||  $("#txtDescripcionTabla").val()==="")
				 mensajeGrowl("error","Ingrese los campos obligatorios","");
				else
                  $("#dialogConfirmacionRegistro").dialog("open");
       });
     
}
function  initPopUp(){
     $("#dialogConfirmacionRegistro").dialog({
          
        resizable: false,
        draggable: false,
        autoOpen: false,
        height: "auto",
	minHeight:20,
	maxWidth: 500, 
        dialogClass: 'dialog' ,
        modal: true
        	
	
    });
    $('#btnConfirmacionSi').click(function(){
		 $("#dialogConfirmacionRegistro").dialog("close");
              
                   $.post(baseURL  + "pages/maestroColumna/create", $("#formNuevaColumna").serialize(), function(data) {
                    if (data.resultado === 0) {
                         limpiarCamposColumna();
                        mensajeGrowl("info", "Registro ingresado correctamente", "");
                       
                    } else {
                        mensajeGrowl("error", "Error", data.mensaje);
                    }
                  
	}); 
    });
    $('#btnConfirmacionNo').click(function(){
		 $("#dialogConfirmacionRegistro").dialog("close");
      });
}