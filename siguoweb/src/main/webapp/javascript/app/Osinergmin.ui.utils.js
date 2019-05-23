if (!window.Osinergmin.ui) {
    window.Osinergmin.ui = {};
}

if (!window.Osinergmin.ui.utils) {
    window.Osinergmin.ui.utils = {};
}

Osinergmin.ui.utils.showTimer = function() {
    document.body.style.cursor = 'wait';
}

Osinergmin.ui.utils.hideTimer = function() {
    document.body.style.cursor = 'auto';
}

Osinergmin.ui.utils.cleanForm = function() {
    if (document && document.forms && document.forms[0]) {
        document.forms[0].reset();
    }
}

Osinergmin.ui.utils.trimString = function(s){
	return s.replace(/^\s*|\s*$/g,"");
}

Osinergmin.ui.utils.escapeQuotes = function(text) {
	return text.replace(/"/g, '&quot;').replace(/'/g, '\\&apos;');
}

Osinergmin.ui.utils.roundNumber = function(number, places){
	var multiplier = Math.pow(10, places);
    return (Math.round(number * multiplier) / multiplier);
}

Osinergmin.ui.utils.optionVacia = function(defaultText){
	return '<option selected value="">' + defaultText + '</option>';
}

Osinergmin.ui.utils.nvl = function(value1, value2){
	if(value1 == null || value1 == undefined || value1 == 'null'){
		return value2;
	}else{
		return value1;
	}
}

Osinergmin.ui.utils.cargarCombo = function(url, combo, defaultText, valueSelected, labelSelected, valueAdditional, labelAdditional, setDefaultValueIfUniqueOption, postFunctionForValueSelected, postGeneralFunction, objData){
    var arrayData = null;
    var dato = null;
	var k = new Date().getTime();
    $.getJSON(url+'?d='+k,function(data){
    	//para colocar la opción vacía
    	var options = '';
    	if(defaultText != null){
    		options = Osinergmin.ui.utils.optionVacia(defaultText);
    	}
    	
    	if(valueSelected != null && valueSelected != undefined && valueSelected != 'null' && valueSelected != ''){
        	//para llenar el combo y colocar un valor por defecto
    		var optionExists = false;
        	if(data.length && data.length > 0){
        		arrayData = new Array();
                for(var i=0; i<data.length; i++){
                	dato = { label: null, value: null, valueCode: null };
                	dato.label = data[i].label;
                	dato.value = data[i].value;
                	dato.valueCode = Osinergmin.ui.utils.nvl(data[i].valueCode,'');
                	arrayData[i] = dato;
                    if(data[i].value == valueSelected){
                    	optionExists = true;
                    	options += '<option value="'+data[i].value+'" codigo="'+Osinergmin.ui.utils.nvl(data[i].valueCode,'')+'" selected>'+data[i].label+"</option>";
                    }else{
                    	options += '<option value="'+data[i].value+'" codigo="'+Osinergmin.ui.utils.nvl(data[i].valueCode,'')+'">'+data[i].label+"</option>";
                    }
                }
            }
        	if(valueAdditional != null && labelAdditional != null){
        		if(valueAdditional == valueSelected){
        			optionExists = true;
        			options += '<option value="'+valueAdditional+'" selected>'+labelAdditional+"</option>";
        		}else{
        			options += '<option value="'+valueAdditional+'">'+labelAdditional+"</option>";
        		}
            }
            if(!optionExists){
            	options += '<option value="'+valueSelected+'" selected>'+labelSelected+"</option>";
            }
            
            //para ejecutar una postfunction para el valor seleccionado en caso sea necesario
            if(postFunctionForValueSelected != null && postFunctionForValueSelected != undefined && postFunctionForValueSelected != 'null' && postFunctionForValueSelected != ''){
            	postFunctionForValueSelected(valueSelected);
            }
        }else{
        	//para llenar el combo sin un valor por defecto indicado
        	if(data.length && data.length > 0){
        		arrayData = new Array();
        		if(!setDefaultValueIfUniqueOption){
        			for(var i=0; i<data.length; i++){
        				dato = { label: null, value: null, valueCode: null };
                    	dato.label = data[i].label;
                    	dato.value = data[i].value;
                    	dato.valueCode = Osinergmin.ui.utils.nvl(data[i].valueCode,'');
                    	arrayData[i] = dato;
                        options += '<option value="'+data[i].value+'" codigo="'+Osinergmin.ui.utils.nvl(data[i].valueCode,'')+'">'+data[i].label+"</option>";
                    }
        			if(valueAdditional != null && labelAdditional != null){
                    	options += '<option value="'+valueAdditional+'">'+labelAdditional+"</option>";
                    }
            	}else{
            		//para seleccionar el único valor existente en el combo
            		if(data.length > 1){
            			for(var i=0; i<data.length; i++){
            				dato = { label: null, value: null, valueCode: null };
                        	dato.label = data[i].label;
                        	dato.value = data[i].value;
                        	dato.valueCode = Osinergmin.ui.utils.nvl(data[i].valueCode,'');
                        	arrayData[i] = dato;
                            options += '<option value="'+data[i].value+'" codigo="'+Osinergmin.ui.utils.nvl(data[i].valueCode,'')+'">'+data[i].label+"</option>";
                        }
            			if(valueAdditional != null && labelAdditional != null){
                        	options += '<option value="'+valueAdditional+'">'+labelAdditional+"</option>";
                        }
            		}else{
            			dato = { label: null, value: null, valueCode: null };
                    	dato.label = data[0].label;
                    	dato.value = data[0].value;
                    	dato.valueCode = Osinergmin.ui.utils.nvl(data[0].valueCode,'');
                    	arrayData[0] = dato;
            			if(valueAdditional != null && labelAdditional != null){
	            			options += '<option value="'+data[0].value+'" codigo="'+Osinergmin.ui.utils.nvl(data[0].valueCode,'')+'">'+data[0].label+"</option>";
	            			options += '<option value="'+valueAdditional+'">'+labelAdditional+"</option>";
            			}else{
            				options += '<option value="'+data[0].value+'" codigo="'+Osinergmin.ui.utils.nvl(data[0].valueCode,'')+'" selected>'+data[0].label+"</option>";
	            			if(postFunctionForValueSelected != null && postFunctionForValueSelected != undefined && postFunctionForValueSelected != 'null' && postFunctionForValueSelected != ''){
	                        	postFunctionForValueSelected(data[0].value);
	                        }
            			}
            		}
            	}
            }else{
            	if(valueAdditional != null && labelAdditional != null){
            		if(setDefaultValueIfUniqueOption){
            			options += '<option value="'+valueAdditional+'" selected>'+labelAdditional+"</option>";
            			if(postFunctionForValueSelected != null && postFunctionForValueSelected != undefined && postFunctionForValueSelected != 'null' && postFunctionForValueSelected != ''){
                        	postFunctionForValueSelected(valueAdditional);
                        }
            		}else{
            			options += '<option value="'+valueAdditional+'">'+labelAdditional+"</option>";
            		}	
                }
            }
        }
    	
    	//para guardar los resultados obtenidos en un objeto que pueda ser utilizado fuera de esta función
    	if(objData != null){
    		if(objData.data != undefined){
    			objData.data = arrayData;
    		}
    	}
    	
    	//para colocar las opciones en el combo
    	if(combo.length && combo.length > 1){
    		for(var i=0; i<combo.length; i++){
    			combo[i].html(options);
    		}
    	}else{
    		combo.html(options);
    	}
    	
    	//para ejecutar la postFunction general
    	if(postGeneralFunction != null && postGeneralFunction != undefined && postGeneralFunction != 'null' && postGeneralFunction != ''){
    		postGeneralFunction();
    	}
    });
}

Osinergmin.ui.utils.cargarComboConDataLocal = function(data, combo, defaultText, valueSelected, labelSelected, setDefaultValueIfUniqueOption, postFunctionForValueSelected, postGeneralFunction){
    //para colocar la opción vacía
	var options = '';
	if(defaultText != null){
		options = Osinergmin.ui.utils.optionVacia(defaultText);
	}
    	
	if(valueSelected != null && valueSelected != undefined && valueSelected != 'null' && valueSelected != ''){
		//para llenar el combo y colocar un valor por defecto
		var optionExists = false;
		if(data.length && data.length > 0){
			for(var i=0; i<data.length; i++){
				if(data[i].value == valueSelected){
					optionExists = true;
					options += '<option value="'+data[i].value+'" selected>'+data[i].label+"</option>";
				}else{
					options += '<option value="'+data[i].value+'">'+data[i].label+"</option>";
				}
			}
		}
		if(!optionExists){
			options += '<option value="'+valueSelected+'" selected>'+labelSelected+"</option>";
		}
            
		//para ejecutar una postfunction para el valor seleccionado en caso sea necesario
		if(postFunctionForValueSelected != null && postFunctionForValueSelected != undefined && postFunctionForValueSelected != 'null' && postFunctionForValueSelected != ''){
			postFunctionForValueSelected(valueSelected);
		}
	}else{
		//para llenar el combo sin un valor por defecto indicado
		if(data.length && data.length > 0){
			if(!setDefaultValueIfUniqueOption){
				for(var i=0; i<data.length; i++){
					options += '<option value="'+data[i].value+'">'+data[i].label+"</option>";
				}
			}else{
				//para seleccionar el único valor existente en el combo
				if(data.length > 1){
					for(var i=0; i<data.length; i++){
						options += '<option value="'+data[i].value+'">'+data[i].label+"</option>";
					}
				}else{
					options += '<option value="'+data[0].value+'" selected>'+data[0].label+"</option>";
					if(postFunctionForValueSelected != null && postFunctionForValueSelected != undefined && postFunctionForValueSelected != 'null' && postFunctionForValueSelected != ''){
						postFunctionForValueSelected(data[0].value);
					}
				}
			}
		}
	}
    	
	//para colocar las opciones en el combo
	if(combo.length && combo.length > 1){
		for(var i=0; i<combo.length; i++){
			combo[i].html(options);
		}
	}else{
		combo.html(options);
	}
	
	//para ejecutar la postFunction general
	if(postGeneralFunction != null && postGeneralFunction != undefined && postGeneralFunction != 'null' && postGeneralFunction != ''){
		postGeneralFunction();
	}
}

Osinergmin.ui.utils.setClassicDatePicker = function(inputText){
	var fullmonth_array = $.datepicker.regional['es'].monthNames;
	var dateToday = new Date();
	var yrRange = (dateToday.getFullYear()-100) + ":" + (dateToday.getFullYear() + 1);
	var datePickerConfig = {
			showOn: 'button',
			buttonImage: Osinergmin.contextPath + '/images/calendar.gif',
			buttonImageOnly: true,
			changeMonth: true,
	        changeYear: true,
	        yearRange: yrRange,
	        monthNamesShort: fullmonth_array
	};
        
	inputText.datepicker(datePickerConfig);
}

Osinergmin.ui.utils.setSimpleDatePicker = function(inputText, postFunction){
	var datePickerConfig = {
			changeMonth: true,
			changeYear: true,
			showOn: 'focus',
			showAnim: 'fade',
			dateFormat: 'dd/mm/yy',
			maxDate: new Date(),
			onSelect: function(date) {
				if(postFunction != null && postFunction != undefined && postFunction != 'null' && postFunction != ''){
					postFunction();
				}
			}
	};
	
	inputText.mask("99/99/9999",{placeholder:"__/__/____"});
	inputText.datepicker(datePickerConfig);
}

Osinergmin.ui.utils.setMonthPicker = function(inputText){
	var fullmonth_array = $.datepicker.regional['es'].monthNames;
	var dateToday = new Date();
	var yrRange = (dateToday.getFullYear()-100) + ":" + (dateToday.getFullYear() + 1);
	var datePickerConfig = {
			showOn: 'button',
	    	buttonImage: Osinergmin.contextPath + '/images/calendar.gif',
	   		buttonImageOnly: true,
	   		buttonText: 'Seleccionar mes',
	        changeMonth: true,
	        changeYear: true,
	        showMonthAfterYear: true,
	        showButtonPanel: true,
	        dateFormat: 'yymm',
	        yearRange: yrRange,
	        monthNamesShort: fullmonth_array,
	        onClose: function(dateText, inst) { 
	            var month = $("#ui-datepicker-div .ui-datepicker-month :selected").val();
	            var year = $("#ui-datepicker-div .ui-datepicker-year :selected").val();
	            $(this).val($.datepicker.formatDate('yymm', new Date(year, month, 1)));
	        },
	        beforeShow : function(input, inst) {
	            if ((datestr = $(this).val()).length > 0) {
	                year = datestr.substring(0, datestr.length-2);
	                month = datestr.substring(datestr.length-2, datestr.length);
	                $(this).datepicker('option', 'defaultDate', new Date(year, month-1, 1)); //month-1 para alinear el numero de mes con el orden del mes en el array de meses de la configuracion del datepicker
	                $(this).datepicker('setDate', new Date(year, month-1, 1));
	            }
	        }
	};
	
	inputText.datepicker(datePickerConfig);
	inputText.focus(function() {
		$(".ui-datepicker-calendar").hide();
		$("#ui-datepicker-div").position({
		    my: "center top",
		    at: "center bottom",
		    of: this
		});
	});
}

Osinergmin.ui.utils.setSimpleMonthPicker = function(inputText, postFunction){
	var fullmonth_array = $.datepicker.regional['es'].monthNamesShort;
	var datePickerConfig = {
			changeMonth: true,
			changeYear: true,
			showOn: 'focus',
			showMonthAfterYear: false,
			showAnim: 'fade',
			dateFormat: 'mm/yy',
			maxDate: new Date(),
			monthNamesShort: fullmonth_array,
			onChangeMonthYear: function(year, month, inst) {
				if(month >= 10){
					$(this).val(month + "/" + year);
				}else{
					$(this).val("0" + month + "/" + year);
				}
				if(postFunction != null && postFunction != undefined && postFunction != 'null' && postFunction != ''){
					postFunction();
				}
			}
	};
	
	inputText.mask("99/9999",{placeholder:"__/____"});
	inputText.datepicker(datePickerConfig);
	inputText.focus(function() {
		$(".ui-datepicker-calendar").hide();
		$("#ui-datepicker-div").position({
		    my: "center top",
		    at: "center bottom",
		    of: this
		});
	});
}

Osinergmin.ui.utils.setClassicDateTimePicker = function(inputText){
	var dateTimePickerConfig = {
			showOn: 'button',
			buttonImage: Osinergmin.contextPath + '/images/calendar.gif',
			buttonImageOnly: true,
			controlType: 'select',
			oneLine: true
	};
        
	inputText.datetimepicker(dateTimePickerConfig);
}

Osinergmin.ui.utils.getScaleAndPrecision = function(x) {
	var pf = parseFloat(x) + "";
	var indexOfPoint = pf.indexOf(".");
	var parteDecimal = pf.length - indexOfPoint - 1
	
	if (indexOfPoint == -1)
		if(x.length != pf.length){
			if(Osinergmin.ui.validations.validateIntegerPuntoDelimitedAndCerosAtFinal(x)){
				return {
					parteDecimal : 0,
					parteEntera : pf.length
				};
			}else{
				return null;
			}
		}else{
			return {
				parteDecimal : 0,
				parteEntera : pf.length
			};
		}
	return {
		parteDecimal : parteDecimal,
		parteEntera : pf.length - parteDecimal - 1
	};
}

Osinergmin.ui.utils.getDiferenciaMeses = function(periodo1, periodo2) {
	//para realizar la diferencia, periodo1 debe ser mayor o igual que periodo2
	var diferencia = 0;
	var anios = 0;
	var meses = 0;
	if(periodo1 >= periodo2 && periodo1.length == 6 && periodo2.length == 6){
		anios = new Number(periodo1.substring(0, 4)) - new Number(periodo2.substring(0, 4));
		meses = new Number(periodo1.substring(4, 6)) - new Number(periodo2.substring(4, 6));
		diferencia = 12 * anios + meses;
	}
	return diferencia;
}

Osinergmin.ui.utils.compareDates = function(fecIni, fecFin){
	//devuelve 0 si son iguales, 1 si fecIni es mayor, 2 si fecFin es mayor y -1 si hubo un error en la función
	//para convertir las cadenas a Date
	var anioFecIni = null;
	var mesFecIni = null;
	var diaFecIni = null;
	var anioFecFin = null;
	var mesFecFin = null;
	var diaFecFin = null;
	var arrayFechaIni = fecIni.split('/');
	if(arrayFechaIni && arrayFechaIni.length == 3){
		diaFecIni = new Number(arrayFechaIni[0]);
		mesFecIni = new Number(arrayFechaIni[1]);
		anioFecIni = new Number(arrayFechaIni[2]);
	}else{
		return -1;
	}

	var arrayFechaFin = fecFin.split('/');
	if(arrayFechaFin && arrayFechaFin.length == 3){
		diaFecFin = new Number(arrayFechaFin[0]);
		mesFecFin = new Number(arrayFechaFin[1]);
		anioFecFin = new Number(arrayFechaFin[2]);
	}else{
		return -1;
	}

	var fechaIni = new Date(anioFecIni, mesFecIni - 1, diaFecIni);
	var fechaFin = new Date(anioFecFin, mesFecFin - 1, diaFecFin);

	//para comparar los objetos date
	if(fechaIni && fechaFin){
		if(fechaIni == fechaFin){
			return 0;
		}else if(fechaIni > fechaFin){
			return 1;
		}else{
			return 2;
		}
	}else{
		return -1;
	}
}

Osinergmin.ui.utils.compareDateTimes = function(fecIni, fecFin){
	//devuelve 0 si son iguales, 1 si fecIni es mayor, 2 si fecFin es mayor y -1 si hubo un error en la función
	//para convertir las cadenas a Date
	var anioFecIni = null;
	var mesFecIni = null;
	var diaFecIni = null;
	var horasFecIni = null;
	var minutosFecIni = null;
	var segundosFecIni = null;
	var anioFecFin = null;
	var mesFecFin = null;
	var diaFecFin = null;
	var horasFecFin = null;
	var minutosFecFin = null;
	var segundosFecFin = null;
	
	var fechaIni = null;
	var horaIni = null;
	var amPmIni = null;
	var arrayFechaHoraIni = fecIni.split(' ');
	if(arrayFechaHoraIni && arrayFechaHoraIni.length == 3){
		fechaIni = arrayFechaHoraIni[0];
		horaIni = arrayFechaHoraIni[1];
		amPmIni = arrayFechaHoraIni[2];
	}else{
		return -1;
	}
	
	var fechaFin = null;
	var horaFin = null;
	var amPmFin = null;
	var arrayFechaHoraFin = fecFin.split(' ');
	if(arrayFechaHoraFin && arrayFechaHoraFin.length == 3){
		fechaFin = arrayFechaHoraFin[0];
		horaFin = arrayFechaHoraFin[1];
		amPmFin = arrayFechaHoraFin[2];
	}else{
		return -1;
	}
	
	var arrayFechaIni = fechaIni.split('/');
	if(arrayFechaIni && arrayFechaIni.length == 3){
		diaFecIni = new Number(arrayFechaIni[0]);
		mesFecIni = new Number(arrayFechaIni[1]);
		anioFecIni = new Number(arrayFechaIni[2]);
	}else{
		return -1;
	}

	var arrayFechaFin = fechaFin.split('/');
	if(arrayFechaFin && arrayFechaFin.length == 3){
		diaFecFin = new Number(arrayFechaFin[0]);
		mesFecFin = new Number(arrayFechaFin[1]);
		anioFecFin = new Number(arrayFechaFin[2]);
	}else{
		return -1;
	}
	
	var arrayHoraIni = horaIni.split(':');
	if(arrayHoraIni && arrayHoraIni.length == 3){
		horasFecIni = new Number(arrayHoraIni[0]);
		minutosFecIni = new Number(arrayHoraIni[1]);
		segundosFecIni = new Number(arrayHoraIni[2]);
	}else{
		return -1;
	}
	
	var arrayHoraFin = horaFin.split(':');
	if(arrayHoraFin && arrayHoraFin.length == 3){
		horasFecFin = new Number(arrayHoraFin[0]);
		minutosFecFin = new Number(arrayHoraFin[1]);
		segundosFecFin = new Number(arrayHoraFin[2]);
	}else{
		return -1;
	}
	
	if(amPmIni == 'AM'){
		if(horasFecIni == 12){
			horasFecIni = 0;
		}
	}else if(amPmIni == 'PM'){
		if(horasFecIni != 12){
			horasFecIni = horasFecIni + 12;
		}
	}else{
		return -1;
	}
	
	if(amPmFin == 'AM'){
		if(horasFecFin == 12){
			horasFecFin = 0;
		}
	}else if(amPmFin == 'PM'){
		if(horasFecFin != 12){
			horasFecFin = horasFecFin + 12;
		}
	}else{
		return -1;
	}

	var fechaInicial = new Date(anioFecIni, mesFecIni - 1, diaFecIni, horasFecIni, minutosFecIni, segundosFecIni);
	var fechaFinal = new Date(anioFecFin, mesFecFin - 1, diaFecFin, horasFecFin, minutosFecFin, segundosFecFin);

	//para comparar los objetos date
	if(fechaInicial && fechaFinal){
		if(fechaInicial == fechaFinal){
			return 0;
		}else if(fechaInicial > fechaFinal){
			return 1;
		}else{
			return 2;
		}
	}else{
		return -1;
	}
}

Osinergmin.ui.utils.downloadUserManual = function(tipoManual) {
	var d = new Date().getTime();
	window.location = Osinergmin.contextPath + '/pages/public/descargarManualUsuario?tipoManual=' + tipoManual + '&d=' + d;
}

Osinergmin.ui.utils.actualizarProgressBarUpload = function(progressBarContainer, progressBar, progressPercent, percent){
	//para mostrar u ocultar la barra de progreso de la carga del archivo
    if(percent > 0 && percent < 100){
    	progressBarContainer.show();
    }else{
    	progressBarContainer.hide();
    }
	//para actualizar la barra de progreso de la carga del archivo
	var percentVal = percent + '%';
    progressBar.width(percentVal)
    progressPercent.html(percentVal);
}

Osinergmin.ui.utils.cancelarCargaArchivo = function(form){
	var xhr = form.data('jqxhr');
	xhr.abort();
}

Osinergmin.ui.utils.obtenerPrimerElementoListado = function(listado){
	var primerElemento = '';
	var separadorComa = ',';
	var separadorPuntoyComa = ';';
	var indiceSeparador = null;
	if(listado != null && listado != undefined && listado != 'null' && listado != ''){
		if(listado.indexOf(separadorComa) < listado.indexOf(separadorPuntoyComa)){
			indiceSeparador = listado.indexOf(separadorComa);
		}else{
			indiceSeparador = listado.indexOf(separadorPuntoyComa);
		}
		if(indiceSeparador!='-1'){
			primerElemento = listado.substring(0, indiceSeparador);
		}else{
			primerElemento = listado;
		}
	}
	return primerElemento;
}
