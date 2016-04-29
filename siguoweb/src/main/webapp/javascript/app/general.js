var baseURL = "/siguoweb/";
var caracteres = "abcdefghijklmnñopqrstuvwxyzABCDEFGHIJKLMNÑOPQRSTUVWXYZ";
var numeros = "0123456789";
var numeros_caracteres = numeros + caracteres;

$(function() {
	//baseURL = $("#baseURL").val();
//       baseURL="/siguoweb/";
	$.ajaxSetup({
		cache : false,
		data : {
			wtf : $("#idSesion").val()
		}
	});
	//$('select.combo').puidropdown(); 
    $('input[type="text"]').puiinputtext();  
	//$('button').puibutton();  
//	$('input[type="checkbox"]').puicheckbox();  
	$('input[type="checkbox"]').puicheckbox(); 
	$('textarea').puiinputtextarea();
	validarCampo();
	anularEnter();
	anularCopyPasteInput();
	 notify();
         
    $('.btnSimple').puibutton();
    $('.btnBusquedaNormal').puibutton({
        icon: 'ui-myicon-search'
    });
    $('.btnGuardar').puibutton({
        icon: 'ui-myicon-save'
    });
    $('.btnCancelar').puibutton({
        icon: 'ui-myicon-cancel'
    });
    $('.btnNuevo').puibutton({
        icon: 'ui-myicon-add'
    });
    $('.btnEliminar').puibutton({
        icon: 'ui-icon-trash'
    });
    $('.btnRegresar').puibutton({
        icon: 'ui-myicon-return'
    });
    $('.btnLimpiar').puibutton({
        icon: 'ui-myicon-clear'
    });
 $('.btnMostrarBusquedaAvanzada').puibutton({
        icon: 'ui-myicon-arrow-4-diag'
    });     $('.btnIrBusqueda').puibutton({
        icon: 'ui-myicon-go-find'
    });
    
    
	$.datepicker.regional['es'] = {
		closeText : 'Cerrar',
		prevText : '&#x3c;Ant',
		nextText : 'Sig&#x3e;',
		currentText : 'Hoy',
		monthNames : [ 'Enero', 'Febrero', 'Marzo', 'Abril', 'Mayo', 'Junio',
				'Julio', 'Agosto', 'Septiembre', 'Octubre', 'Noviembre',
				'Diciembre' ],
		monthNamesShort : [ 'Ene', 'Feb', 'Mar', 'Abr', 'May', 'Jun', 'Jul',
				'Ago', 'Sep', 'Oct', 'Nov', 'Dic' ],
		dayNames : [ 'Domingo', 'Lunes', 'Martes', 'Mi&eacute;rcoles',
				'Jueves', 'Viernes', 'S&aacute;bado' ],
		dayNamesShort : [ 'Dom', 'Lun', 'Mar', 'Mi&eacute;', 'Juv', 'Vie',
				'S&aacute;b' ],
		dayNamesMin : [ 'Do', 'Lu', 'Ma', 'Mi', 'Ju', 'Vi', 'S&aacute;' ],
		weekHeader : 'Sm',
		dateFormat : 'dd/mm/yy',
		firstDay : 1,
		isRTL : false,
		showMonthAfterYear : false,
		yearSuffix : ''
	};
	
	$.datepicker.setDefaults($.datepicker.regional['es']);
	
       

});


//function redirectMenu(url, id){
//$.get( "/scop/pages/homeController/get",{
//                    codPagina :id
//                },function(data) {
//                    
//                  $('#right-col').empty().load(url); 
//                  $('.ui-dialog').remove();
//                  $('.dialog').remove();
//
//       });
//}
//function redirectPagina(url){
//
//         $.get( "/scop/pages/homeController/get",function(data) {
//                  
//                  $('#right-col').empty().load( (url)); 
//                  $('.ui-dialog').remove();
//                  $('.dialog').remove();
//
//                  
//       });
//
//}
function trim(stringToTrim) {
	return stringToTrim.replace(/^\s+|\s+$/g,"");
}

function mensajeGrowl0(type, title, detail){
   if(type=="success")
   type="info"
   
    $('#default').puigrowl('show', [{severity: type, summary: title, detail: detail}]);
}
function notify(){
    $('#notify').puinotify({  
            easing: 'easeInOutCirc'  
        }); 
		
  $("#notify").click(function(e) {
  /*$('#notify').fadeTo('normal', 0, function() {
                 $('#notify').slideUp('normal', 'easeInOutCirc', function() {
                                   
				 $('#notify').remove();
				  $('#contenedorNotify').html("<div id='notify'></div>") ;
				  $('#notify').puinotify({  
                  easing: 'easeInOutCirc'  
				   }); 
                 }); 
                });*/
				
    $('#notify').puinotify('hide'); 
   /*var markup = $('#notify').html();
    //alert(markup)
    var message= $( ".pui-notify-content");
    */
  //$('#notify').puinotify('hide'); 
   //$('#notify').toggle();
       // $this.close();
     /*message.fadeTo('normal', 0, function() {
                message.slideUp('normal', 'easeInOutCirc', function() {
                    message.remove();
                });
            });*/
//	   e.preventDefault();
     // $('#notify').puinotify('hide'); 
     //$("#notify").hide();
});		
}

function mensajeGrowl(type, title, detail){
   var html;
 //detail="otra descripción adicional en caso lo requiera "
   //title=title.toUpperCase()
    if(type=="error"){
	// html='<div id="divMensaje" align="center"> </div> <div id="divAlerta"><img src="images/error2.png" class="imgError"><h2 class="error">'+title+'</h2> <p>'+detail+'</p></div>'
	 //html='<img id="divMensaje" src="images/mensajeError3.png" align="center"/>  <div id="divAlerta"><img src="images/error2.png" class="imgMensaje"><span class="error">'+title+'</span> <p>'+detail+'</p></div>'
	  html='<div id="divImagen" ><table> <tr><td><img  src="'+baseURL+'images/energito.png" align="center"/></td>';
		html+='<td align="top"><table class="tablaMensajeError" >  <tr> <td rowspan="2"><img src="'+baseURL+'images/error2.png" class="imgMensaje"></td>  <td class="tdTop"><span class="subTitulo">'+title+'</span></td><td>&nbsp;</td> </tr>  <tr>    <td>'+detail+'</td>';
        html+=' <td></td> </tr></table></td></tr></div>';
	}
	else if(type=="success"){
	    html='<div id="divImagen" ><table> <tr><td><img  src="'+baseURL+'images/energito.png" align="center"/></td>';
		html+='<td align="top"><table class="tablaMensaje" >  <tr> <td rowspan="2"><img src="'+baseURL+'images/succes.png" class="imgMensaje"></td>  <td class="tdTop"><span class="subTitulo">'+title+'</span></td><td>&nbsp;</td> </tr>  <tr>    <td>'+detail+'</td>';
        html+=' <td></td> </tr></table></td></tr></div>';
      

		//html+='<img  src="images/mensajeExito3.png" align="center"/> ';
		
	//	html+='<div id="divAlerta"><img src="images/succes.png" class="imgError"><h2 class="success">'+title+'</h2> <p>'+detail+'</p></div> </div>'
	
	 }
	 else{
	 if(type=="warn"){
	    html='<div id="divImagen" ><table> <tr><td><img  src="images/energito.png" align="center"/></td>';
		html+='<td align="top"><table class="tablaMensajeWarning" >  <tr> <td rowspan="2"><img src="images/warning.png" class="imgMensaje"></td>  <td class="tdTop"><span class="subTitulo">'+title+'</span></td><td>&nbsp;</td> </tr>  <tr>    <td>'+detail+'</td>';
        html+=' <td></td> </tr></table></td></tr></div>';
     } else{
	  if(type=="info"){
	    html='<div id="divImagen" ><table> <tr><td><img  src="'+baseURL+'images/energito.png" align="center"/></td>';
		html+='<td align="top"><table class="tablaMensajeInfo" >  <tr> <td rowspan="2"><img src="'+baseURL+'images/information.png" class="imgMensaje"></td>  <td class="tdTop"><span class="subTitulo">'+title+'</span></td><td>&nbsp;</td> </tr>  <tr>    <td>'+detail+'</td>';
        html+=' <td></td> </tr></table></td></tr></div>';
     }
	  }
	  }
	   /*  $('#notify').puinotify({  
            easing: 'easeInOutCirc'  
        });*/ 
    $('#notify').puinotify('show', html);  
  //  $('#notify').delay(1000).fadeOut('slow');
    
	window.setTimeout(cerrarMessage, 5000);
	/* $('#notify').delay(5000, function() {
	 alert("delay")
	  if($('#notify').is(":visible")){
                 $('#notify').puinotify('hide'); 
				 }
                })*///;)
	 
	//$('#notify').delay(5000).toggle();
   // $('#notify').puinotify('hide'); 

}
 function cerrarMessage(){
  if($('#notify').is(":visible")){
                  $('#notify').puinotify('hide'); 
   }
 }
 
window.history.forward();

function noBack() {
	window.history.forward(); 
}

function validarCampo(){
(function( $ ) {
	$.fn.validCampoNumero = function(cadena) {
    	$(this).on({
			keypress : function(e){
    			var key = e.which,
    				keye = e.keyCode,
    				tecla = String.fromCharCode(key).toLowerCase(),
    				letras = cadena;
			    if(letras.indexOf(tecla)==-1 && keye!=9&& (key==37 || keye!=37)&& (keye!=39 || key==39) && keye!=8 && (keye!=46 || key==46) || key==161){
			    	e.preventDefault();
			    }
			}
		});
	};
})( jQuery );
}


function anularEnter(){	
$("input[type=text]").keypress(function(e){
	if(e.which == 13){ return false; } });
}

function anularCopyPasteInput(){
    $('input').bind('copy paste', function(e) {
                
        e.preventDefault();
    });
}

function validaEnteros(obj,nDec){
   var expreg=/^\d*$/;
	if(!isNaN(nDec) && (Number(nDec)>0)) 
		expreg=new RegExp("^\\d*(\\.\\d{1,"+nDec+"})?$");  
           if(expreg.test(obj))
               return true
           else
               return false;
}
function comparingDates(fromDate, toDate, fromDateName, toDateName){

	if (fromDate != '' && toDate != '') {
		
		var datefrom  = new Date();
		var dateto    = new Date();
		
		try{
			var arrayfrom = fromDate.split('/');							
			datefrom.setFullYear(arrayfrom[2]);
			datefrom.setMonth(parseFloat(arrayfrom[1])-1);
			datefrom.setDate(parseFloat(arrayfrom[0]));
			datefrom.setHours('0');				
			datefrom.setMinutes('0');
			datefrom.setSeconds('0');
			
		}catch(ex){
			alert('El campo'+fromDateName+' es una fecha invalida.');
		//	mensajeGrowl('error', 'El campo'+fromDateName+' es una fecha invalida.', '');
			return false;
		}
		
		try{
			var arrayto = toDate.split('/');			
			dateto.setFullYear(arrayto[2]);
			dateto.setMonth(parseFloat(arrayto[1])-1);
			dateto.setDate(parseFloat(arrayto[0]));
			dateto.setHours('0');				
			dateto.setMinutes('0');
			dateto.setSeconds('0');
			
		}catch(ex){
			alert('El campo'+toDateName+' es una fecha invalida.');
			//mensajeGrowl('error', 'El campo'+toDateName+' es una fecha invalida.', '');
			return false;
		}
		
		if(datefrom > dateto){
			//alert("El campo " + fromDateName + " debe ser menor que " + toDateName + ".");
			//mensajeGrowl('error', 'El campo ' + fromDateName + ' debe ser menor que ' + toDateName , '');
			return false;				
		}			
	}
	return true;
} 

function dias_entre(date1, date2) {
	var resultado=comparaFecha(date1,date2);
	if(isNaN(resultado)) return resultado;
	
	var f1=date1.split("/");
	var f2=date2.split("/");
    // The number of milliseconds in one day
    var ONE_DAY = 1000 * 60 * 60 * 24;
	
    // Convert both dates to milliseconds
    var date1_ms = new Date(f1[2],f1[1],f1[0]).getTime();
    var date2_ms = new Date(f2[2],f2[1],f2[0]).getTime();

    // Calculate the difference in milliseconds
    var difference_ms = date2_ms - date1_ms;
    // Convert back to days and return
    return Math.round(difference_ms/ONE_DAY);

}
Date.daysBetween = function( date1, date2 ) {
  //Get 1 day in milliseconds
  var one_day=1000*60*60*24;

  // Convert both dates to milliseconds
  var date1_ms = date1.getTime();
  var date2_ms = date2.getTime();

  // Calculate the difference in milliseconds
  var difference_ms = date2_ms - date1_ms;
    
  // Convert back to days and return
  return Math.round(difference_ms/one_day); 
}

//devuelve 1 si fecha1>fecha2, -1 si fecha1<fecha2 y 0 si fecha1=fecha2
function comparaFecha(fecha1,fecha2)
{
	if(!esFecha(fecha1)) {
		return fecha1+" no es una fecha correcta";
	}
	if(!esFecha(fecha2)) {
		return fecha2+" no es una fecha correcta";
	}
	if(fecha1==fecha2) return 0;
	else{
		var f1=fecha1.split("/");
		var f2=fecha2.split("/");
		if((for1=f1[2]+f1[1]+f1[0])>(for2=f2[2]+f2[1]+f2[0]))return 1;
		else if(for1<for2) return -1;
		else return 0;
	}
}

function parseDate(fecha){
    var curr_date = fecha.getDate();
    var curr_month = fecha.getMonth();
    curr_month++;   // need to add 1 – as it’s zero based !
    var curr_year = fecha.getFullYear();
    var formattedDate = ((''+curr_date).length<2 ? '0' : '')+curr_date + "/" + ((''+curr_month).length<2 ? '0' : '') +curr_month + "/" + curr_year;
return formattedDate;
}
function esFecha(fecha)
{
	//Se verifica que la fecha sólo tenga caracteres numéricos y el caracter "/"
	for (var i = 0; i < fecha.length; i++) { 
		//var carac = fecha.substring(i,i+1);
		var carac = fecha.charAt(i);
		if ((carac < "0" || carac > "9") && carac != "/") {
			return false;
		}
	}

	//Obtenemos el dia de la fecha
	var pos1 = fecha.indexOf("/");
	aux = fecha.substring(0,pos1);
	if (aux.length != 2) return false;  //verificamos que la parte del dia tenga dos caracteres
	if(aux.charAt(0) == "0") {
		aux = aux.substr(1,1);
	}
	var dia = parseInt(aux);
	
	//Obtenemos el mes de la fecha
	var pos2 = fecha.indexOf("/",pos1+1);
	var aux = fecha.substring(pos1+1,pos2);
	if (aux.length != 2) return false;  //verificamos que la parte del mes tenga dos caracteres
	if(aux.charAt(0) == "0") {
		aux = aux.substr(1,1);
	}
	var mes = parseInt(aux);
	
	//Obtenemos el año de la fecha
	aux = fecha.substring(pos2+1,fecha.length);
	if (aux.length != 4) return false;  //verificamos que la parte del año tenga cuatro caracteres
	var anno = parseInt(aux);
	
	
	if (mes < 1 || mes > 12) return false;  //el mes debe estar entre 1 y 12
	if (dia < 1 || dia > 31) return false;  //el día debe estar entre 1 y 31
	if (anno < 1754 || anno > 9999) return false;  //el año debe estar entre 1754 y 9999
	
	if (mes==2 && dia>29) return false;  //valida Febrero: el día debe estar entre 1 y 29
	
	if ((anno%4)!=0 && dia==29 && (mes==2)) return false; //Año Bisiesto: se verifica que febrero tenga 29 días
	
	if ((mes==4||mes==6||mes==9||mes==11)& dia>30) return false;  //Meses de 30 dias.
	
	return true;
}


function validatecla(event, tipo, textbox) {

	var tecla;
	if (navigator.appName.indexOf("Netscape") != -1) {
		tecla = event.which;
	} else {
		tecla = event.keyCode;
	}

	var key = String.fromCharCode(tecla);

	/*---Mayuscula---*/
	key = key.toUpperCase();

	var telefonos = "-/#";
	var numeros = "0123456789";
	var especiales = "'#ï¿½()_;:ï¿½[]{}!ï¿½/?ï¿½``ï¿½ï¿½+ï¿½=&%$*";
	var letras = "AaBbCcDdEeFfGgHhIiJjKkLlMmNnÃ‘n??OoPpQqRrSsTtUuVvWwXxYyZz??????????";

	// if ( tecla == 127) return true; Esta validacion es para que acepte tecla
	// suprimir
	// if ( tecla == 8) return true; Esta validacion es para que acepte tecla
	// Retroceso
	// if ( tecla == 32 ) return true; Esta validacion es para que acepte
	// espacios

	if (tecla == 8)
		return true;
	if (tecla == 127)
		return true;
	if (tecla == 0)
		return true;

	if (tipo == 'letras') {
		window.event.keyCode = window.event.keyCode - 32;
		if (tecla == 32)
			return true;
		if (letras.indexOf(key) != -1)
			return true;
		return false;
	}

	if (tipo == 'enteros') {

		if (numeros.indexOf(key) != -1)
			return true;
		return false;
	}

	if (tipo == 'ruc') {
		if (numeros.indexOf(key) != -1) {
			return true;
		}

		return false;
	}

	if (tipo == 'decimales') {
		if (numeros.indexOf(key) != -1)
			return true;
		var cadena = textbox.value;
		if (cadena.indexOf('.') != -1)
			return false;
		if (tecla == 46)
			return true;
		return false;
	}

	if (tipo == 'decimales2') {

		if (numeros.indexOf(key) != -1) {
			if (textbox.value.length == 5) {
				if (textbox.value.indexOf('.') == -1) {
					textbox.value = textbox.value + '.';
				}
			}

			return true;
		}

		var cadena = textbox.value;
		if (cadena.indexOf('.') != -1)
			return false;
		if (tecla == 46)
			return true;

		return false;
	}

	if (tipo == 'decimales3') {

		if (numeros.indexOf(key) != -1) {
			if (textbox.value.length == 6) {
				if (textbox.value.indexOf('.') == -1) {
					textbox.value = textbox.value + '.';
				}
			}

			return true;
		}

		var cadena = textbox.value;
		if (cadena.indexOf('.') != -1)
			return false;
		if (tecla == 46)
			return true;

		return false;
	}

	if (tipo == 'NoNumeros') {
		if (tecla == 32)
			return true;
		if (numeros.indexOf(key) != -1 || especiales.indexOf(key) != -1)
			return false;
		return true;
	}

	if (tipo == 'especiales') {
		if (tecla == 32)
			return true;
		if (especiales.indexOf(key) != -1)
			return false;
		return true;
	}

	if (tipo == 'num_letras') {
		if (tecla == 32)
			return true;
		if (numeros.indexOf(key) != -1 || letras.indexOf(key) != -1)
			return true;
		return false;
	}

	if (tipo == 'telefonos') {
		if (tecla == 32)
			return true;
		if (numeros.indexOf(key) != -1 || telefonos.indexOf(key) != -1)
			return true;
		return false;
	}

	if (tipo == 'todo') {
		if (tecla == 32)
			return true;
		if (numeros.indexOf(key) != -1 || especiales.indexOf(key) != -1
				|| letras.indexOf(key) != -1)
			return false;
		return true;
	}

}

function redir(url){
	//IE 7 detectado
	if (document.all && (!document.documentMode || (document.documentMode && document.documentMode < 8))) {
		window.location.replace(url);
	}else{
		window.location = url;
	}
}

function formateafecha(fecha) 
{
var long = fecha.length; 
var dia; 
var mes; 
var ano; 

if ((long>=2) && (primerslap==false)) { dia=fecha.substr(0,2); 
if ((IsNumeric(dia)==true) && (dia<=31) && (dia!="00")) { fecha=fecha.substr(0,2)+"/"+fecha.substr(3,7); primerslap=true; } 
else { fecha=""; primerslap=false;} 
} 
else 
{ dia=fecha.substr(0,1); 
if (IsNumeric(dia)==false) 
{fecha="";} 
if ((long<=2) && (primerslap=true)) {fecha=fecha.substr(0,1); primerslap=false; } 
} 
if ((long>=5) && (segundoslap==false)) 
{ mes=fecha.substr(3,2); 
if ((IsNumeric(mes)==true) &&(mes<=12) && (mes!="00")) { fecha=fecha.substr(0,5)+"/"+fecha.substr(6,4); segundoslap=true; } 
else { fecha=fecha.substr(0,3);; segundoslap=false;} 
} 
else { if ((long<=5) && (segundoslap=true)) { fecha=fecha.substr(0,4); segundoslap=false; } } 
if (long>=7) 
{ ano=fecha.substr(6,4); 
if (IsNumeric(ano)==false) { fecha=fecha.substr(0,6); } 
else { if (long==10){ if ((ano==0) || (ano<1900) || (ano>2100)) { fecha=fecha.substr(0,6); } } } 
} 

if (long>=10) 
{ 
fecha=fecha.substr(0,10); 
dia=fecha.substr(0,2); 
mes=fecha.substr(3,2); 
ano=fecha.substr(6,4); 
// Año no viciesto y es febrero y el dia es mayor a 28 
if ( (ano%4 != 0) && (mes ==02) && (dia > 28) ) { fecha=fecha.substr(0,2)+"/"; } 
if ( mes == 4 || mes == 6 || mes == 9 || mes == 11 ){ if (dia==31) fecha=fecha.substr(0,2)+"/"; }
} 
return (fecha); 
}

function valida_numero(xinput,tipval)
{
  var xkey=event.keyCode;
	if(tipval=="int")
		if ((xkey < 48) || (xkey > 57)) event.returnValue = false;
	if(tipval=="dec")
		{ if (xkey < 46 || xkey > 57 || xkey==47) event.returnValue = false;
                }  
	if(tipval=="stn"){
		if (((xkey != 46) && (xkey < 48)) || ((xkey > 57) && (xkey < 65)) || ((xkey > 90) && (xkey != 95) && (xkey < 97)) || (xkey > 122)) event.returnValue = false;
  }                 
	if(tipval=="str"){
		if (((xkey != 32) && (xkey < 65)) || ((xkey > 90) && (xkey < 97))) event.returnValue = false;
	}
	if(tipval=="stn2"){
		if (((xkey != 32) && (xkey < 46)) || ((xkey > 57) && (xkey < 65)) || ((xkey > 90) && (xkey != 95) && (xkey < 97)) || (xkey > 122)) event.returnValue = false;
  } 
	if(tipval=="tlf")
		if (((xkey != 32) && (xkey < 45)) || (xkey > 57)) event.returnValue = false;
		
	if (tipval=="afn")	
	 { if (  ((xkey != 32) && (xkey < 45))  || (xkey > 57)   ||
	           ((xkey < 48) || (xkey > 57))   )   event.returnValue = false;
	  }
		
}
function validarTextarea(){       
       $('textarea').bind('keyup change', function() {             
             var texto = $(this).val();
             var longitud = $(this).val().length;
             var maximo = parseInt($(this).attr("maxlength"));       
             if (longitud > maximo) {                
                    $(this).val(texto.substr(0, maximo));
             }                  
    });      
     $('textarea').bind('copy paste', function(e) {
                
        e.preventDefault();
    });
       $("textarea[maxlength]").keypress(function(event){ 
        var key = event.which;
          
        //all keys including return.
       if(key >= 33 || key == 13 || key == 32) {
            var maxLength = $(this).attr("maxlength");
            var length = this.value.length;
            if(length >= maxLength) {                     
                event.preventDefault();
            }
        }
    });
                    
}
function validateDouble(objeto,cantEnt,cantDec){
    var encontrado = '0';
    var valor = objeto.value;
    if(valor != ''){
        ind = valor.indexOf('.');
        if(ind != -1)
            encontrado = 1;
        if(encontrado=='1'){
            if(valor.charAt(valor.length-1)=='.' && (valor.length-1)>ind)
                valor = valor.substring(0,valor.length-1);        
            dec = valor.substring(ind+1,valor.length);         
            if(dec.length > cantDec)
                valor = valor.substring(0,ind+cantDec+1);
        }else{
            if(valor.length > cantEnt)
                valor = valor.substring(0,cantEnt);
        }
    }
    objeto.value = valor;
}

/*INICIO EOG*/
function redir(url){
	//IE 7 detectado
	if (document.all && (!document.documentMode || (document.documentMode && document.documentMode < 8))) {
		window.location.replace(url);
	}else{
		window.location = url;
	}
}

var SIGUO = {};

SIGUO.createNS = function (namespace) {
    var nsparts = namespace.split(".");
    var parent = SIGUO;
 
    // we want to be able to include or exclude the root namespace so we strip
    // it if it's in the namespace
    if (nsparts[0] === "SIGUO") {
        nsparts = nsparts.slice(1);
    }
 
    // loop through the parts and create a nested namespace if necessary
    for (var i = 0; i < nsparts.length; i++) {
        var partname = nsparts[i];
        // check if the current parent already has the namespace declared
        // if it isn't, then create it
        if (typeof parent[partname] === "undefined") {
            parent[partname] = {};
        }
        // get a reference to the deepest element in the hierarchy so far
        parent = parent[partname];
    }
    // the parent is now constructed with empty namespaces and can be used.
    // we return the outermost namespace
    return parent;
};
/*FIN EOG*/