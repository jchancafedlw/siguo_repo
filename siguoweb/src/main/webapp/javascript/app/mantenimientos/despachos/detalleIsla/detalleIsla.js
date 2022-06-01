/**
 * Resumen Objeto : islas.js
 * Descripción : JavaScript que sirve para manejar el agregar DetalleIsla o agregar despacho.
 * el mantenimiento de islas. Fecha de Creación : 08/08/2016. PR de Creación :
 * OSINE_SFS-598. Autor :  Cristian Gonzalez.
 * ---------------------------------------------------------------------------------------------------
 * Modificaciones Motivo Fecha Nombre Descripción
 * ---------------------------------------------------------------------------------------------------
 */
$(function() {
	boton.closeDialog();
	$('#idNumeroIsla').alphanum(constant.valida.alphanum.numeros);
	$('#idTotalMangueraLado1').alphanum(constant.valida.alphanum.numeros);
	$('#idTotalMangueraLado2').alphanum(constant.valida.alphanum.numeros);	
	$('#btnGuardarDetalleIsla').on('click', function () {
		mantenimientoDetalleIsla.validarGuardarDetalleIsla("agregardetalleisla");//
    });
	mantenimientoDetalleIsla.cargarDetalleIsla("DetalleIslas","nuevo");

	var elementoElectrico = document.querySelector('#idElectrico');
	var elementoMecanico = document.querySelector('#idMecanico');

	elementoElectrico.addEventListener('change', (event) => {
	    var valorActual=event.target.value;
	    if(valorActual=="0"){
		 document.getElementById("idMecanico").value = "1";
		}else{
			 document.getElementById("idMecanico").value = "0";
		}
	   
	});
	
		elementoMecanico.addEventListener('change', (event) => {
	    var valorActual=event.target.value;
	    if(valorActual=="0"){
		 document.getElementById("idElectrico").value = "1";
		}else{
			 document.getElementById("idElectrico").value = "0";
		}
	   
	});
	
	
});