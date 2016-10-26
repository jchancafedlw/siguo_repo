var baseURL = "/siguoweb/";
$(function() {
	
	var html = "<a  data-title='?' class='tooltip'><img src='"+baseURL+"images/error_small.png'  style='float: left;'/></a>";
	
	(function($) {
		$.fn.validateAllForm = function(div) {
			$(div).hide();
			var validar = true;
			var form = $(this);
			var id = "#" + form.attr("id");
			var errorTotal = "";
			$(id + ' input, ' + id + ' select, ' + id + ' textarea').each(function(index) {
				var texto = "";						
				var input = $(this);
				var error = validateInput(input, html);
				if (error != "") {
					validar = false;
					if (error != "[O]") {
						var label = $("label[for='"+ $(this).attr('id') + "']");
						if (label.length != 0)
							texto = label.html();// +"<br/>";
						if (errorTotal != "")
							errorTotal += "<//>" + texto + error;
						else {
							errorTotal += texto + error;
						}
					} else {
						$(this).focus();
					}
				}
				$(this).on({
					blur : function(e) {
						   		var input = $(this);
								validateInput(input, html);
						   }
				});						
			});
			if (errorTotal != "") {
				var array = errorTotal.split('<//>');
				$(div).show();
				$(div).focus();
				$(div).html(array[0]);
			}
			return validar;
		};
	})(jQuery);

	(function($) {
		$.fn.validarForm = function(data) {
			var form = $(this);
			var id = "#" + form.attr("id");
			$(id + ' input,' + id + ' textarea').each(function(index) {
				var cadena = "";
				var input = $(this);
				var validacion = input.attr('validate');
				if (validacion !== null && typeof validacion !== "undefined")
					if (validacion.indexOf("[SL]") !== -1 || validacion.indexOf("[SN]") !== -1) {// TODO																					
						if (validacion.indexOf("[SL]") !== -1)
							cadena = caracteres;
						else if (validacion.indexOf("[SN]") !== -1)
							cadena = numeros;
					$(this).on({								
						keypress : function(e) {
										var key = e.which, keye = e.keyCode, tecla = String.fromCharCode(key).toLowerCase(), letras = cadena;
										if (letras.indexOf(tecla) == -1
											&& keye != 9
											&& (key == 37 || keye != 37)
											&& (keye != 39 || key == 39)
											&& keye != 8
											&& (keye != 46 || key == 46)
											|| key == 161) {
											e.preventDefault();
										}
									}
					});
				}
			});
			
		};
	})(jQuery);
});

function validateInput(input, html) {
    var validaciones = input.attr('validate');
    var error = "";
    if (validaciones !== null && typeof validaciones !== "undefined")
    	error = validaCampos(input.val(), validaciones);
    if (error !== "") {
        input.addClass("error");
    } else {
        input.removeClass("error");
    }
    return error;
}

function validaCampos(value, tipo) {
    var mensaje = "";
//    var error;
    if (tipo.indexOf("[O]") !== -1) { //para los obligatorios
        if (value === "") {
            error = true;
            mensaje = "[O]";
            return mensaje;
        }
    }
    if (tipo.indexOf("[SL]") !== -1) {
    	var expreg = /^$|^([á-úÁ-Ú]|[a-zA-ZÑ]|\s)*$/;
        if (!expreg.test(value)) {
            mensaje = "Formato de solo letras.";
            return mensaje;
        }
    }
    if (tipo.indexOf("[SN]") !== -1) {
        var expreg = new RegExp("^$|[1-9][0-9]*");
        if (!expreg.test(value)) {
            mensaje = "Formato de solo Números.";
            return mensaje;
        }
    }
    if (tipo.indexOf("[SN2D]") !== -1) {
        var expreg = new RegExp("(^$)|(^[1-9][0-9]*)(\.[0-9]{1,2})?$");//
        if (!expreg.test(value)) {        	
            mensaje = "Formato de solo n&uacute;meros hasta con 2 decimales";
            return mensaje;
        }
    }
    if (tipo.indexOf("[CORREO]") !== -1) {
        var expreg = new RegExp("(^$|^.*@.*\..*$)");  
        if (!expreg.test(value)) {
            mensaje = "Ingrese un formato v&aacute;lido de correo.";
            return mensaje;
        }
    }
    if (tipo.indexOf("[YEAR]") !== -1) {
        if(value < 1990 || value > 3000){
        	mensaje = "Ingrese un valir v&aacute;lido para el Año.";
            return mensaje;
        }
    }
    if (tipo.indexOf("[FECHA]") !== -1) {
        var expreg = /^(0?[1-9]|[12][0-9]|3[01])[\/\-](0?[1-9]|1[012])[\/\-]\d{4}$/;
        if (!expreg.test(value.trim())) 
        {
            mensaje = "Ingrese un formato v&aacute;lido para la fecha.";
            return mensaje;
        }
    }
    return mensaje;
}

