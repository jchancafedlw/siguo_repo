if (!window.Osinergmin.ui) {
    window.Osinergmin.ui = {};
}

if (!window.Osinergmin.ui.validations) {
    window.Osinergmin.ui.validations = {};
}

Osinergmin.ui.validations.isValidURL = function(url){
    var regExpression = /^(https?|ftp):\/\/(((([a-z]|\d|-|\.|_|~|[\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF])|(%[\da-f]{2})|[!\$&'\(\)\*\+,;=]|:)*@)?(((\d|[1-9]\d|1\d\d|2[0-4]\d|25[0-5])\.(\d|[1-9]\d|1\d\d|2[0-4]\d|25[0-5])\.(\d|[1-9]\d|1\d\d|2[0-4]\d|25[0-5])\.(\d|[1-9]\d|1\d\d|2[0-4]\d|25[0-5]))|((([a-z]|\d|[\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF])|(([a-z]|\d|[\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF])([a-z]|\d|-|\.|_|~|[\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF])*([a-z]|\d|[\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF])))\.)+(([a-z]|[\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF])|(([a-z]|[\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF])([a-z]|\d|-|\.|_|~|[\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF])*([a-z]|[\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF])))\.?)(:\d*)?)(\/((([a-z]|\d|-|\.|_|~|[\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF])|(%[\da-f]{2})|[!\$&'\(\)\*\+,;=]|:|@)+(\/(([a-z]|\d|-|\.|_|~|[\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF])|(%[\da-f]{2})|[!\$&'\(\)\*\+,;=]|:|@)*)*)?)?(\?((([a-z]|\d|-|\.|_|~|[\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF])|(%[\da-f]{2})|[!\$&'\(\)\*\+,;=]|:|@)|[\uE000-\uF8FF]|\/|\?)*)?(\#((([a-z]|\d|-|\.|_|~|[\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF])|(%[\da-f]{2})|[!\$&'\(\)\*\+,;=]|:|@)|\/|\?)*)?$/i;
    return regExpression.test(url);
}

Osinergmin.ui.validations.isValidEmail = function(email) {
    var regex = /^([A-Za-z0-9_\-\.])+\@([A-Za-z0-9_\-\.])+\.([A-Za-z]{2,4})$/;
    return regex.test(email);
}

Osinergmin.ui.validations.validateNumeric = function(event) {
    // Backspace, tab, enter, end, home, left, right, del
    var controlKeys = [8, 9, 13, 35, 36, 37, 39, 46];
    var isControlKey = controlKeys.join(',').match(new RegExp(event.which));
    if (!event.which || (48 <= event.which && event.which <= 57) /*0 a 9*/ || isControlKey) {
        return;
    } else {
        event.preventDefault();
    }
}

Osinergmin.ui.validations.validateInputSize = function(inputID, size) {
    $(inputID).keypress(function(event) {
        if ($(this).val().length > size) {
            event.preventDefault();
            $(this).val($(this).val().substring(0, size));
        }
    });
    
    $(inputID).blur(function(event) {
        if ($(this).val().length > size) {
            event.preventDefault();
            $(this).val($(this).val().substring(0, size));
        }
    });
}

Osinergmin.ui.validations.validateInteger = function(event) {
	//para obtener el evento
	if(!event){
		event = window.event;
	}
	//para validar la tecla presionada
	var valid = "0123456789";
	if(event.which == null){
		key = String.fromCharCode(event.keyCode);    // IE
		if(valid.indexOf("" + key) == "-1"){
			if(event.preventDefault){
				event.preventDefault();
			}else{
				event.returnValue = false;
			}
		}
	}else if(event.which != 0 && event.charCode != 0){
		key = String.fromCharCode(event.which);	  // All others
		if(valid.indexOf("" + key) == "-1"){
			if(event.preventDefault){
				event.preventDefault();
			}else{
				event.returnValue = false;
			}
		}
	}
}

Osinergmin.ui.validations.validateDecimal = function(event) {
	//para obtener el evento
	if(!event){
		event = window.event;
	}
	//para validar la tecla presionada
	var valid = "0123456789.";
	if(event.which == null){
		key = String.fromCharCode(event.keyCode);    // IE
		if(valid.indexOf("" + key) == "-1"){
			if(event.preventDefault){
				event.preventDefault();
			}else{
				event.returnValue = false;
			}
		}
	}else if(event.which != 0 && event.charCode != 0){
		key = String.fromCharCode(event.which);	  // All others
		if(valid.indexOf("" + key) == "-1"){
			if(event.preventDefault){
				event.preventDefault();
			}else{
				event.returnValue = false;
			}
		}
	}
}

Osinergmin.ui.validations.validateDecimalPositivoNegativo = function(event) {
	//para obtener el evento
	if(!event){
		event = window.event;
	}
	//para validar la tecla presionada
	var valid = "0123456789.-";
	if(event.which == null){
		key = String.fromCharCode(event.keyCode);    // IE
		if(valid.indexOf("" + key) == "-1"){
			if(event.preventDefault){
				event.preventDefault();
			}else{
				event.returnValue = false;
			}
		}
	}else if(event.which != 0 && event.charCode != 0){
		key = String.fromCharCode(event.which);	  // All others
		if(valid.indexOf("" + key) == "-1"){
			if(event.preventDefault){
				event.preventDefault();
			}else{
				event.returnValue = false;
			}
		}
	}
}

Osinergmin.ui.validations.isInteger = function(cad) {
	//retorna true si la cadena es un número entero.
	if(cad.indexOf('.') != -1) return false;
	return Osinergmin.ui.validations.isNumber(cad);
}

Osinergmin.ui.validations.isNumber = function(cad) { 
	//retorna true si la cadena es un número
	var aux=cad.replace(/,/g,""); //Le quitamos todas las comas y comprobamos que sea un número
	if(isNaN(aux)){
		//si no es un número sin las comas, devuelve error.
		return false; 
	}else{   
		//validamos el formato de las comas. Primero vemos si hay comas. Si no las hay es porque es número.
		if(cad.indexOf(',') == -1) return true;
		//ahora si tiene punto decimal
		if(cad.indexOf('.') != -1){
			var arregloSplit=cad.split(".");
			//verifica que no hayan comas en la parte decimal
			if(!(/^\d*$/.test(arregloSplit[1]))) return false;
			aux=arregloSplit[0];
		}else{
			aux=cad;
		}
		//var regexp=/(^-?\d{1,3}$)|(^-?\d{1,3},\d{3}$)/;//|(^-?\d+,\d{3},\d{3}$)/;
		var regexp=/^-?\d{1,3}(,\d{3})*$/;
		return regexp.test(aux);
	}
}

Osinergmin.ui.validations.validarScaleAndPrecision = function(x,e,p) {
	var tamanio_total = x.length
	var n=x.replace(".","");
	var tamanio_final = n.length
	//existe mas de dos puntos en el numeroDecimal
	if((tamanio_total-tamanio_final)>=2){return false}
	//el numero de caracteres es mayor que la precisión
	if(tamanio_final>p){return false}
	
	var res = Osinergmin.ui.utils.getScaleAndPrecision(x);
	
	if(res == null){
		return true;
	}
	if(res.parteDecimal <= e && res.parteEntera <= (p - e)){
		return true;
	}
	return false;
}

Osinergmin.ui.validations.isDate = function(cad){
	//esta función tiene la premisa de que las fechas válidas tienen el formato dd/MM/yyyy

	//para validar que la fecha sólo tiene 10 caracteres
	if(!cad || cad.length != 10){
		return false;
	}
	
	//para validar que la fecha tiene sólo 3 componentes 
	var anio = null;
	var mes = null;
	var dia = null;
	var arrayFecha = cad.split('/');
	if(arrayFecha && arrayFecha.length == 3){
		dia = arrayFecha[0];
		mes = arrayFecha[1];
		anio = arrayFecha[2];
	}else{
		return false;
	}
	
	//para determinar si la fecha es válida usando el objeto Date
	var fecha = new Date(anio, mes - 1, dia);
	
	//para validar que la fecha obtenida corresponde con la ingresada
	if(fecha && fecha.getFullYear() == anio && fecha.getMonth() == mes -1 && fecha.getDate() == dia){
		return true;
	}else{
		return false;
	}
}

Osinergmin.ui.validations.isMonth = function(cad){
	//esta función tiene la premisa de que las fechas válidas tienen el formato yyyymm

	//para validar que la fecha sólo tiene 6 caracteres
	if(!cad || cad.length != 6){
		return false;
	}

	//para validar que la fecha tiene sólo 2 componentes 
	var anio = cad.substring(0, cad.length-2);
	var mes = cad.substring(cad.length-2, cad.length);
	var dia = 1; //por defecto dejar en 1
	
	//para determinar si la fecha es válida usando el objeto Date
	var fecha = new Date(anio, mes - 1, dia);
	
	//para validar que la fecha obtenida corresponde con la ingresada
	if(fecha && fecha.getFullYear() == anio && fecha.getMonth() == mes -1 ){
		return true;
	}else{
		return false;
	}
}

Osinergmin.ui.validations.isDateTime = function(cad){
	//esta función tiene la premisa de que las fechas con hora válidas tienen el formato dd/MM/yyyy hh:mm:ss a

	//para validar que la fecha y hora sólo tiene 22 caracteres
	if(!cad || cad.length != 22){
		return false;
	}
	
	//para validar que la fecha y hora tiene sólo 3 componentes
	var fecha = null;
	var hora = null;
	var amPm = null;
	var arrayFechaHora = cad.split(' ');
	if(arrayFechaHora && arrayFechaHora.length == 3){
		fecha = arrayFechaHora[0];
		hora = arrayFechaHora[1];
		amPm = arrayFechaHora[2];
	}
	
	//para validar la fecha
	if(!Osinergmin.ui.validations.isDate(fecha)){
		return false;
	}
	
	//para validar la hora
	//para validar que la hora sólo tiene 8 caracteres
	if(!hora || hora.length != 8){
		return false;
	}

	//para validar que la hora tiene sólo 3 componentes 
	var horas = null;
	var minutos = null;
	var segundos = null;
	var arrayHora = hora.split(':');
	if(arrayHora && arrayHora.length == 3){
		horas = arrayHora[0];
		minutos = arrayHora[1];
		segundos = arrayHora[2];
	}else{
		return false;
	}
	
	//para determinar si el número de horas es válido
	if(!horas || !Osinergmin.ui.validations.isInteger(horas)){
		return false;
	}else{
		var numeroHoras = new Number(horas);
		if(numeroHoras < 1 || numeroHoras > 12){
			return false;
		}
	}
	
	//para determinar si el número de minutos es válido
	if(!minutos || !Osinergmin.ui.validations.isInteger(minutos)){
		return false;
	}else{
		var numeroMinutos = new Number(minutos);
		if(numeroMinutos < 0 || numeroMinutos > 59){
			return false;
		}
	}
	
	//para determinar si el número de segundos es válido
	if(!segundos || !Osinergmin.ui.validations.isInteger(segundos)){
		return false;
	}else{
		var numeroSegundos = new Number(segundos);
		if(numeroSegundos < 0 || numeroSegundos > 59){
			return false;
		}
	}
	
	//para validar el indicador de AM/PM
	if(amPm != 'AM' && amPm != 'PM'){
		return false;
	}
	
	return true;
}

Osinergmin.ui.validations.isNotAfterMonth = function(cad,anioPeriodo,mesPeriodo){
	//esta función tiene la premisa de que las fechas válidas en el argumento cad tienen el formato yyyymm, el argumento anioPeriodo es yyyy y mesPeriodo es mm

	//para validar que la fecha sólo tiene 6 caracteres
	if(!cad || cad.length != 6){
		return false;
	}
	
	var dia = 1; //por defecto dejar en 1
	//para determinar si la fecha es válida usando el objeto Date
	var fechaPeriodo = new Date(anioPeriodo, mesPeriodo - 1, dia);
	
	//para validar que la fecha obtenida corresponde con la ingresada
	if(!fechaPeriodo || fechaPeriodo.getFullYear() != anioPeriodo || fechaPeriodo.getMonth() != mesPeriodo -1 ){
		return false;
	}

	//para validar que la fecha tiene sólo 2 componentes 
	var anio = cad.substring(0, cad.length-2);
	var mes = cad.substring(cad.length-2, cad.length);
	
	//fecha a partir del argumento cad
	var fecha = new Date(anio, mes - 1, dia);
	
	//para validar que la fecha del argumento cad sea menor o igual a la fechaPeriodo
	if(fecha<=fechaPeriodo){
		return true;
	}else{
		return false;
	}
}

Osinergmin.ui.validations.validateDateSequence = function(fecIni,fecFin){
	//Convierte el String a Date
	var anioFecIni = null;
	var mesFecIni = null;
	var diaFecIni = null;
	var anioFecFin = null;
	var mesFecFin = null;
	var diaFecFin = null;
	var arrayFecha = fecIni.split('/');
	if(arrayFecha && arrayFecha.length == 3){
		diaFecIni = arrayFecha[0];
		mesFecIni = arrayFecha[1];
		anioFecIni = arrayFecha[2];
	}else{
		return false;
	}

	var arrayFecha = fecFin.split('/');
	if(arrayFecha && arrayFecha.length == 3){
		diaFecFin = arrayFecha[0];
		mesFecFin = arrayFecha[1];
		anioFecFin = arrayFecha[2];
	}else{
		return false;
	}

	var fechaIni = new Date(anioFecIni, mesFecIni - 1, diaFecIni);
	var fechaFin = new Date(anioFecFin, mesFecFin - 1, diaFecFin);

	//compara objetos date
	if(fechaFin<fechaIni){
		return false;
	}else{
		return true;
	}
}

Osinergmin.ui.validations.isValidCoordinate = function(coordinate) {
    var regex = /^(\-?\d+(\.\d+)?),\s*(\-?\d+(\.\d+)?)$/;
    //var regex = /^([-+]?\d{1,2}[.]\d+),\s*([-+]?\d{1,3}[.]\d+)$/;
    return regex.test(coordinate);
}

Osinergmin.ui.validations.isDecimalPositivoNegativo = function(cad) {
	//verifica el formato de la cadena
	var regexp=/^-?[0-9]\d*(\.\d+)?$/;
    return regexp.test(cad);
}

