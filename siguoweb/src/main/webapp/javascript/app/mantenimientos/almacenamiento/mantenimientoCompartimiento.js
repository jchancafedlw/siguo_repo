/**
* Resumen                        
* Objeto                 : mantenimientoCompartimiento.js
* Descripción            : JavaScript que maneja inserción y modificación de compartimientos.
* Fecha de Creación      : 22/07/2016.
* PR de Creación         : OSINE_SFS-598.
* Autor                  : Hernán Torres.
* ---------------------------------------------------------------------------------------------------
* Modificaciones
* Motivo                Fecha              Nombre              Descripción
* ---------------------------------------------------------------------------------------------------              
*
*/

var urlCompartimientosByUnidadSupervisada = baseURL + 'pages/almacenamiento/listarCompartimientosUnidadSupervisadaProductoBean2/';

$(function() {
	boton.closeDialog();
	$('#btnGuardarCompartimiento').click(function() {validaGuardarCompartimiento('insertar');});
	$('#btnEditarCompartimiento').click(function() {validaGuardarCompartimiento('modificar');});
	
	$('#btnAbrirBusquedaProductoCompartimiento').click(function() {abrirBusquedaProductoCompartimientoMC();});
	
	confirmer.start();
	
	$('#idCapacidadCompartimiento').numeric(constant.valida.alphanum.decimalTanques);
	
	twoDigits();
	$('#idProximaPruebaHermeticidadCompartimiento').datepicker();
	
});

//
$('#idProductoExistenteMC').change(function() {
	cargarComponenteAlmacenamiento(this.value);
});

function abrirBusquedaProductoCompartimientoMC() {
    $.ajax({
        url:baseURL + "pages/almacenamiento/abrirBuscarProductoCompartimiento",
        type:'post',
        async:false,
        data:{
        	idCompartimiento	: $('#idCompartimientoProducto').val(),
        	menu: 'mantenimientoCompartimiento'
        },
        beforeSend:loading.open,
        success:function(data){
            loading.close();
            $("#dialogBuscarProductosCompartimientoMC").html(data);
            $("#dialogBuscarProductosCompartimientoMC").dialog({
                resizable: false,
                draggable: true,
                autoOpen: true,
                height:"auto",
                width: "auto",
                position: ['center', 'top+100'],
                modal: true,
                dialogClass: 'dialog',
                title: "Buscar Producto",
                closeText: "Cerrar",
                close: function(event, ui) {
                    $(this).empty();
                }
            });
            mantenimientoProducto.procesarGridProductoBusquedaMC('ProductoBusquedaMC');
        },
        
        error:errorAjax
    });
}

function validaGuardarCompartimiento(accion){
	var validar = $('#formMantCompartimiento').validateAllForm("#divMensajeValidaFormMantCompartimiento");
	var pregunta;
    if(accion=='modificar'){
    	pregunta=constant.preguntaConfirmacion.edit;
    }else if(accion=='insertar'){
    	pregunta=constant.preguntaConfirmacion.save;
    }
    if(validar){
    	confirmer.open(pregunta,"guardarCompartimiento('"+accion+"')");
    }
}

function guardarCompartimiento(accion) {
	
	var idCompartimientoSifonHacia = $('#idCompartimientoSifonHacia').val();
	if(idCompartimientoSifonHacia == ""){
		idCompartimientoSifonHacia = null;
	}
    $.ajax({
        url:baseURL + "pages/almacenamiento/guardarCompartimiento",
        type:'post',
        async:false,
        dataType:'json',
        data:{
        	accion: accion,
        	capacidadAlmacenamiento						: $('#idCapacidadAlmacenamiento').val(),
        	idCompartimiento							: $('#idCompartimiento').val(),
        	'idAlmacenamiento.idAlmacenamiento'			: $('#idAlmacenamientoCompartimiento').val(),
        	numeroSerie									: $('#idNumeroSerieCompartimiento').val(),
        	exclusivo									: $('#idExclusivo').val(),
        	sistemaRecVapores							: $('#idSistemaRecVapores').val(),
        	capacidad									: $('#idCapacidadCompartimiento').val(),
        	'idUnidMediCompartimiento.idUnidadMedida'	: $('#idUMCompartimiento').val(),
        	idProductoXCompartimiento					: $('#idProductoXCompartimiento').val(),
        	'idTipoEstado.idMaestroColumna'				: $('#idTipoEstado').val(),
        	fechaProxPruebHermeticidad					: $('#idProximaPruebaHermeticidadCompartimiento').val(),
        	idCompartimientoSifonHacia					: idCompartimientoSifonHacia,
        	numero										: $('#idNumeroCompartimiento').val(),
        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            if(data.resultado=="SUCCESS"){
            	mensajeGrowl("success", data.mensaje, "");
            	mantenimientoAlmacenamiento.procesarGridAlmacenamiento('Almacenamiento');
            	$('#idCapacidadAlmacenamiento').val(data.Compartimiento.idAlmacenamiento.capacidad);
            	if(accion=='insertar'){
            		$('#idCapacidadCompartimiento').val('');
                	$('#idExclusivo').val('');
                	$('#idSistemaRecVapores').val('');
            		mantenimientoCompartimiento.procesarGridCompartimiento('Compartimiento',$('#idAlmacenamientoCompartimiento').val());            		
            		$('#idCapacidadAlmacenamiento').val(data.Compartimiento.idAlmacenamiento.capacidad);
            	}else if(accion=='modificar'){
            		mantenimientoAlmacenamiento.procesarGridCompartimientoAlmacenamiento('CompartimientoAlmacenamiento',$('#idAlmacenamientoCompartimiento').val());
	            	$('#idCapacidadTotalAlmacenamiento').val(data.Compartimiento.idAlmacenamiento.capacidad);
            	}
            	twoDigits();
                // REQF-002 - BITMINDS - Inicio
                $('#dialogMantenimientoCompartimiento').dialog('close');
                $('#dialogMantenimientoAlmacenamiento').dialog('close');
                // REQF-002 - BITMINDS - Fin

            }else{
                mensajeGrowl("error", data.mensaje, "");
            }
        },
        error:errorAjax
    });
}




