$(function() {

    $('#default').puigrowl();
    guardar();
    limpiarCampos();
    iniciarDialog();
    irBusqueda();
    $('#txtDominioNuevo').validCampoNumero(numeros_caracteres+"_"); 
    $("#txtDominioNuevo").keyup(function() {
   
    $(this).val($(this).val().replace(/([a-z])/,function(s){return s.toUpperCase()}));
});
});
function limpiar(){
     $('#txtDominioNuevo').val("");
     $('#txtDescripcionNuevo').val("");
}
function limpiarCampos(){
    $('#btnLimpiar').click(function(){
           limpiar();
		  
                     
	}); 
}
function irBusqueda(){
        $('#btnIrBusqueda').click(function(){
          window.location=baseURL + "pages/maestroTabla";
	}); 
}
function guardar(){
       
        
     	$('#btnGuardar').click(function(){
           
		  if(   $("#txtDominioNuevo").val()===""||   $("#txtDescripcionNuevo").val()==="")
			{ mensajeGrowl("error","Ingrese los campos obligatorios","");}
			else{
                          $("#dialogConfirmacionRegistro").dialog("open");    
                       
                        }
                     
	}); 
}
function iniciarDialog(){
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
               
                   $.post(baseURL  + "pages/maestroTabla/create", $("#formNuevaTabla").serialize(), function(data) {
                    if (data.resultado === 0) {
                        mensajeGrowl("info", "Registro ingresado correctamente", "");
                        limpiar();
                    } else {
                        mensajeGrowl("error", "Error", data.mensaje);
                    }
                  
	}); 
    });
    $('#btnConfirmacionNo').click(function(){
		 $("#dialogConfirmacionRegistro").dialog("close");
      });
}