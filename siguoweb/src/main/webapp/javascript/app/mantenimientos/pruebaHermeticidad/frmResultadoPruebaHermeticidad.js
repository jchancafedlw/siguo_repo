  var IdCompartimiento  =  "";
      var IdTipoPrueba  =  "";
   var dataInspectores  =  [];
       var dataEquipos  =  [];
var arrayIdInspectores  =  [];
    var arrayIdEquipos  =  [];
var arrayIdDocumentAdj  =  [];
   var dataDocumentAdj  =  [];
   var nombreDocumento  =  "";
var idDocumentoAdjunto  =  "";
		  var resFinal  =  "H";
		 var resPrueba  =  "A";
	var ResultadoFinal  =  "HERMÉTICO";
				var RC  =  "S";
				var RT  =  "S";
       var fechaInicio  =  "";
        var horaInicio  =  "";
          var fechaFin  =  "";
           var horaFin  =  "";
  var estadoResultadoC  =  "";
  var archivoAdjuntoM	=  "";
  var estadoResultadoT  =  "";
    var numCertificado  =  "";
        var numInforme  =  "";
       var observacion  =  "";
     var idResultadoPR  =  "";
   var estadoSolicitud  =  "";
    var estadoRegistro  =  "";
    var idSolicitudPR   =  "";
   var numeroSolicitud  =  "";
var  idEquipoComponente =  "";
var idResultadoPE       =  "";
var capacidad = "";
var IdProducto = "";
var IdProdComp = "";
var proceso = "";
var nroCompPH = "";
var ProdName = "";
var abrvPH = "";
var nroSolicitud = "";
var empresaAsignada = "";

//-- nuevos -

var avisoEst = "";
var Ncertificado = "";
var Ninforme = "";
var fechita = new Date();
var anioActual = fechita.getFullYear();
var descripcionMaster = "";
var idMaster = "";
var fechaInicioIgualRegSol = "";
var FIIRSDia = "";
var FIIRSMes = "";
var FIIRSAño = "";

//-- varaibles de notificaciones --

var destinoOsinergminRPH  = "";
var nombrePersonalRPH = "";
var cuerpoPlantDestRPH = "";
var asuntoPlantDestRPH = "";
var cuerpoPlantillaRPH = "";
var asuntoPlantillaRPH = "";
var unidadSupPH = "";
var correoSupPH = "";

$(function() {
	
	fechaActual();
	listarDocumentosLocal(0);
	listarInspectorXResultado(0);
	//listarDocumentoXResultado(0);
	listarEquipoXResultado(0);
	initInicioResultadoPruebaHermeticidad();
	initDialogs();
	$('#MensajeValRInsp').hide();
	$('#MensajeValFormRPH').hide();
    //$('#btnGuardarRPH').click(btnGuardarResultadoPH);
    $( "#txtFechaInicioRPH" ).datepicker();
	$( "#txtFechaFinRPH" ).datepicker();
    $( "#txtFechaInicioRPH" ).attr( "readonly" , "readonly" );
    $( "#txtFechaFinRPH" ).attr( "readonly" , "readonly" );
    
});

//---- Formato Fecha ------------

function convertDateFormat(string) {
	var info = string.split('/');
	return info[1] + '/' + info[0] + '/' + info[2];	
}

//-------------------------------

//------ Validar ingreso de solo numeros ------

function validaNumericos(event) {
    if(event.charCode >= 48 && event.charCode <= 57){
      return true;
     }
     return false;        
}

//-------------------------------

function initInicioResultadoPruebaHermeticidad(){ 
    $('body').off('click', '.EliminarDocumentosRPH');
    $('body').off('click', '.DescargarDocumentosResultadoPH');
	confirm.start();
	
 
	
	var date = new Date();
	var hours = date.getHours();
	var minutes = date.getMinutes();
	//var ampm = hours >= 24 ? 'pm' : 'am';
	hours = hours % 24;
	hours = hours ? hours : 24; // the hour '0' should be '12'
	minutes = minutes < 10 ? '0'+minutes : minutes;
	//var strTime = hours + ':' + minutes + ' ' + ampm;
	
	$("#marcaHoraInicio").hide();
	$("#marcaHoraFin").hide();

	$("#txtHoraInicioRPH").val(hours);
	if($("#txtHoraInicioRPH").val() <10){
		$("#txtHoraInicioRPH").val("0"+$("#txtHoraInicioRPH").val());
	}
	$("#txtMinutoInicioRPH").val(minutes);
	
	$("#txtHoraFinRPH").val(hours);
	if($("#txtHoraFinRPH").val() <10){
		$("#txtHoraFinRPH").val("0"+$("#txtHoraFinRPH").val());
	}
	$("#txtMinutoFinRPH").val(minutes);
	
	
	
	$("#txtFechaInicioRPH").click(function(){
		$('#MensajeValFormRPH').hide();
    });
	
	$('#txtFechaFinRPH').change(function(){
		
		var dateFF = new Date();
    	
    	//Hora Actual
    	var hoursFF = dateFF.getHours();
    	var minutesFF = dateFF.getMinutes();
    	//var ampm = hours >= 24 ? 'pm' : 'am';
    	hoursFF = hoursFF % 24;
    	hoursFF = hoursFF ? hoursFF : 24; // the hour '0' should be '12'
    	hoursFF = hoursFF < 10 ? '0'+hoursFF : hoursFF;
    	minutesFF = minutesFF < 10 ? '0'+minutesFF : minutesFF;
    	
    	var horaActualFF = hoursFF.toString()+minutesFF.toString();
    	
    	//Fecha Actual
    	if(dateFF.getDate() < 10){
            var dia = '0' + dateFF.getDate();
        }else{
            var dia = dateFF.getDate();
        }
               
        if((dateFF.getMonth()+1) < 10){
            var mes = '0' + (dateFF.getMonth() + 1);
        }else{
            var mes = dateFF.getMonth() + 1;
        }
		
		var anio = dateFF.getFullYear();
                
        var fechaActualFF = mes + '-' + dia + '-' + anio;
		
		var fir = $('#txtFechaInicioRPH').val();
		var ffr = $('#txtFechaFinRPH').val();
		var hir = $("#txtHoraInicioRPH").val();
		var minir = $("#txtMinutoInicioRPH").val();
		var hfr = $("#txtHoraFinRPH").val();
		var minfr = $("#txtMinutoFinRPH").val();
		
		var newHI = hir+minir;
		var newHF = hfr+minfr;
		
		//alert("Hora inicio: " +hir+" Hora fin: "+hfr);
		
		var vir = fir.split("/");
		var dir = vir[0];
		var mir = vir[1];
		var air = vir[2];

		var vfr = ffr.split("/");
		var dfr = vfr[0];
		var mfr = vfr[1];
		var afr = vfr[2];
		
		if((new Date(mfr+"-"+dfr+"-"+afr).getTime() == new Date(fechaActualFF).getTime())){
			if(hfr.length == 2 && minfr.length == 2){
		    	if(newHF > horaActualFF){
		    		$('#txtHoraFinRPH').val('');
					$('#txtMinutoFinRPH').val('');
					ConfirmDialogF("HORA NO VALIDA. LA HORA DE FINALIZACIÓN NO DEBE SER MAYOR A LA HORA ACTUAL "+hoursFF.toString()+":"+minutesFF.toString());
		    	}
		    }
	    }
		
		if(fir != ""){
			//validar que la fecha de inicio no sea mayor a la fecha fin
			if((new Date(mir+"-"+dir+"-"+air).getTime() > new Date(mfr+"-"+dfr+"-"+afr).getTime())){
			//if((dir > dfr && mir >= mfr && air >= afr) || (dir < dfr && mir > mfr && air >= afr) || (dir = dfr && mir > mfr && air >= afr)){
				$('#txtFechaFinRPH').val('');
				ConfirmDialogF("FECHA FIN NO VALIDA");
			}
			
			if( hir.length == 2 && minir.length == 2 && hfr.length == 2 && minfr.length == 2) {
				if ($('#txtFechaInicioRPH').val() == $('#txtFechaFinRPH').val()){
					if( newHI >= newHF ){
						$('#txtHoraFinRPH').val('');
						$('#txtMinutoFinRPH').val('');
						ConfirmDialogF("HORA FIN NO VALIDA");
					}
					
				}
			}
			
		}
		
	});


    $('#txtFechaInicioRPH').change(function(){
    	
    	var dateFI = new Date();
    	
    	//Hora Actual
    	var hoursFI = dateFI.getHours();
    	var minutesFI = dateFI.getMinutes();
    	//var ampm = hours >= 24 ? 'pm' : 'am';
    	hoursFI = hoursFI % 24;
    	hoursFI = hoursFI ? hoursFI : 24; // the hour '0' should be '12'
    	hoursFI = hoursFI < 10 ? '0'+hoursFI : hoursFI;
    	minutesFI = minutesFI < 10 ? '0'+minutesFI : minutesFI;
    	
    	var horaActualFI = hoursFI.toString()+minutesFI.toString();
    	
    	//Fecha Actual
    	if(dateFI.getDate() < 10){
            var dia = '0' + dateFI.getDate();
        }else{
            var dia = dateFI.getDate();
        }
               
        if((dateFI.getMonth()+1) < 10){
            var mes = '0' + (dateFI.getMonth() + 1);
        }else{
            var mes = dateFI.getMonth() + 1;
        }
		
		var anio = dateFI.getFullYear();
                
        var fechaActualFI = mes + '-' + dia + '-' + anio;
    	
    	var fir = $('#txtFechaInicioRPH').val();
		var ffr = $('#txtFechaFinRPH').val();
		var hir = $("#txtHoraInicioRPH").val();
		var minir = $("#txtMinutoInicioRPH").val();
		var hfr = $("#txtHoraFinRPH").val();
		var minfr = $("#txtMinutoFinRPH").val();
		
		var newHI = hir+minir;
		var newHF = hfr+minfr;
		
		var vir = fir.split("/");
		var dir = vir[0];
		var mir = vir[1];
		var air = vir[2];

		var vfr = ffr.split("/");
		var dfr = vfr[0];
		var mfr = vfr[1];
		var afr = vfr[2];
		
		var infoRegSol = fechaInicioIgualRegSol.split('/');
		
		FIIRSDia = infoRegSol[0];
	    FIIRSMes = infoRegSol[1];
	    FIIRSAño = infoRegSol[2];
		
	    //validar que la fecha de inicio no sea menor a la fecha de registro de solicitud
	    if((new Date(mir+"-"+dir+"-"+air).getTime() < new Date(FIIRSMes+"-"+FIIRSDia+"-"+FIIRSAño).getTime())){
		//if((dir < FIIRSDia && mir <= FIIRSMes && air <= FIIRSAño) || (dir > FIIRSDia && mir < FIIRSMes && air <= FIIRSAño) || (dir = FIIRSDia && mir < FIIRSMes && air <= FIIRSAño)){
			$('#txtFechaInicioRPH').val('');
			ConfirmDialogF("FECHA INICIO NO VALIDA");
		}
	    
	    //alert("Fecha elegida: "+new Date(mir+"-"+dir+"-"+air).getTime()+" - Fecha Actual: "+new Date(fechaActualFI).getTime());
	    
	     //hir minir
	    if((new Date(mir+"-"+dir+"-"+air).getTime() == new Date(fechaActualFI).getTime())){
	    	if(hir.length == 2 && minir.length == 2){
		    	if(newHI > horaActualFI){
		    		$('#txtHoraInicioRPH').val('');
					$('#txtMinutoInicioRPH').val('');
					ConfirmDialogF("HORA NO VALIDA. LA HORA DE INICIO NO DEBE SER MAYOR A LA HORA ACTUAL "+hoursFI.toString()+":"+minutesFI.toString());
		    	}
		    }
	    }
	    
		if(ffr != ""){
			//validar que la fecha de inicio no sea mayor a la fecha fin
			if((new Date(mir+"-"+dir+"-"+air).getTime() > new Date(mfr+"-"+dfr+"-"+afr).getTime())){
			//if((dir > dfr && mir >= mfr && air >= afr) || (dir < dfr && mir > mfr && air >= afr) || (dir = dfr && mir > mfr && air >= afr)){
				$('#txtFechaInicioRPH').val('');
				ConfirmDialogF("FECHA INICIO NO VALIDA");
			}
			
			if( hir.length == 2 && minir.length == 2 && hfr.length == 2 && minfr.length == 2) {
				if (fir = ffr){
					if( newHI >= newHF ){
						$('#txtHoraInicioRPH').val('');
						$('#txtMinutoInicioRPH').val('');
						ConfirmDialogF("HORA INICIO NO VALIDA");
					}
					
				}
			}
		}
	});
    
    $('#txtHoraInicioRPH').change(function(){
		
		var horaiNew = $("#txtHoraInicioRPH").val();
		
		var dateHI = new Date();
		//Hora Actual
		var hoursHI = dateHI.getHours();
		var minutesHI = dateHI.getMinutes();
		//var ampm = hours >= 24 ? 'pm' : 'am';
		hoursHI = hoursHI % 24;
		hoursHI = hoursHI ? hoursHI : 24; // the hour '0' should be '12'
		hoursHI = hoursHI < 10 ? '0'+hoursHI : hoursHI;
		minutesHI = minutesHI < 10 ? '0'+minutesHI : minutesHI;
		
		var horaActualHI = hoursHI.toString()+minutesHI.toString();
		
		//Fecha Actual
    	if(dateHI.getDate() < 10){
            var dia = '0' + dateHI.getDate();
        }else{
            var dia = dateHI.getDate();
        }
               
        if((dateHI.getMonth()+1) < 10){
            var mes = '0' + (dateHI.getMonth() + 1);
        }else{
            var mes = dateHI.getMonth() + 1;
        }
		
		var anio = dateHI.getFullYear();
                
        var fechaActualHI = mes + '/' + dia + '/' + anio;
		
		if($("#txtHoraInicioRPH").val() == ""){
			
			//$("#txtHoraInicioRPH").val("00");
			$("#marcaHoraInicio").show();
			
		}else{
		
			if(horaiNew <10 && horaiNew.length < 2){
				$("#txtHoraInicioRPH").val("0"+horaiNew);
			}else if(horaiNew > 24){
				$("#txtHoraInicioRPH").val("00");
				$("#marcaHoraInicio").show();
			}
			
		}
		
    	var fir = $('#txtFechaInicioRPH').val();
		var ffr = $('#txtFechaFinRPH').val();
		var hir = $("#txtHoraInicioRPH").val();
		var minir = $("#txtMinutoInicioRPH").val();
		var hfr = $("#txtHoraFinRPH").val();
		var minfr = $("#txtMinutoFinRPH").val();
		
		var newHI = hir+minir;
		var newHF = hfr+minfr;
		
		/*if(newHI > 1159){
			$("#marcaHoraInicio").html("p.m.")
		}else{
			$("#marcaHoraInicio").html("a.m.")
		}*/
		
		var vir = fir.split("/");
		var dir = vir[0];
		var mir = vir[1];
		var air = vir[2];

		var vfr = ffr.split("/");
		var dfr = vfr[0];
		var mfr = vfr[1];
		var afr = vfr[2];
		
		var fIni = mir + "/" + dir + "/" + air;
		var fFin = mfr + "/" + dfr + "/" + afr; 
		
		if(Date.parse(fIni) == Date.parse(fFin)) {
			if (hir.length == 2 && minir.length == 2 && hfr.length == 2 && minfr.length == 2){
				if( newHI >= newHF ){
					$('#txtHoraInicioRPH').val('');
					ConfirmDialogF("HORA INICIO NO VALIDA");
				}
			}
		}
		
		
		
		if(Date.parse(fIni) == Date.parse(fechaActualHI)) {
			if(hir.length == 2 && minir.length == 2){
				if( newHI > horaActualHI ){
					$('#txtHoraInicioRPH').val('');
					ConfirmDialogF("HORA NO VALIDA. LA HORA DE INICIO NO DEBE SER MAYOR A LA HORA ACTUAL "+hoursHI.toString()+":"+minutesHI.toString());
				}
			}
		}
		
	});
    
    $("#txtHoraInicioRPH").click(function(){
		
		$("#marcaHoraInicio").hide();
		
    });
	
	$('#txtMinutoInicioRPH').change(function(){
		
		var miniNew = $("#txtMinutoInicioRPH").val();
		
		var dateMI = new Date();
		//Hora Actual
		var hoursMI = dateMI.getHours();
		var minutesMI = dateMI.getMinutes();
		//var ampm = hours >= 24 ? 'pm' : 'am';
		hoursMI = hoursMI % 24;
		hoursMI = hoursMI ? hoursMI : 24; // the hour '0' should be '12'
		hoursMI = hoursMI < 10 ? '0'+hoursMI : hoursMI;
		minutesMI = minutesMI < 10 ? '0'+minutesMI : minutesMI;
		
		var horaActualMI = hoursMI.toString()+minutesMI.toString();
		
		//Fecha Actual
    	if(dateMI.getDate() < 10){
            var dia = '0' + dateMI.getDate();
        }else{
            var dia = dateMI.getDate();
        }
               
        if((dateMI.getMonth()+1) < 10){
            var mes = '0' + (dateMI.getMonth() + 1);
        }else{
            var mes = dateMI.getMonth() + 1;
        }
		
		var anio = dateMI.getFullYear();
                
        var fechaActualMI = mes + '/' + dia + '/' + anio;
		
		if($("#txtMinutoInicioRPH").val() == ""){
			
			//$("#txtMinutoInicioRPH").val("00");
			$("#marcaHoraInicio").show();
			
		}else{
		
			if(miniNew <10 && miniNew.length < 2){
				$("#txtMinutoInicioRPH").val("0"+miniNew);
			}else if(miniNew > 59){
				$("#txtMinutoInicioRPH").val("00");
				$("#marcaHoraInicio").show();
			}
		
		}
    	var fir = $('#txtFechaInicioRPH').val();
		var ffr = $('#txtFechaFinRPH').val();
		var hir = $("#txtHoraInicioRPH").val();
		var minir = $("#txtMinutoInicioRPH").val();
		var hfr = $("#txtHoraFinRPH").val();
		var minfr = $("#txtMinutoFinRPH").val();
		
		var newHI = hir+minir;
		var newHF = hfr+minfr;
		
		/*if(newHI > 1159){
			$("#marcaHoraInicio").html("p.m.")
		}else{
			$("#marcaHoraInicio").html("a.m.")
		}*/
		
		var vir = fir.split("/");
		var dir = vir[0];
		var mir = vir[1];
		var air = vir[2];

		var vfr = ffr.split("/");
		var dfr = vfr[0];
		var mfr = vfr[1];
		var afr = vfr[2];
		
		var fIni = mir + "/" + dir + "/" + air;
		var fFin = mfr + "/" + dfr + "/" + afr; 
		
		if(Date.parse(fIni) == Date.parse(fFin)) {
			if (hir.length == 2 && minir.length == 2 && hfr.length == 2 && minfr.length == 2){
				if( newHI >= newHF ){
					$('#txtMinutoInicioRPH').val('');
					ConfirmDialogF("HORA INICIO NO VALIDA");
				}
			}
		}
		
		if(Date.parse(fIni) == Date.parse(fechaActualMI)) {
			if(hir.length == 2 && minir.length == 2){
				if( newHI > horaActualMI ){
					$('#txtMinutoInicioRPH').val('');
					ConfirmDialogF("HORA NO VALIDA. LA HORA DE INICIO NO DEBE SER MAYOR A LA HORA ACTUAL "+hoursMI.toString()+":"+minutesMI.toString());
				}
			}
		}
		
	});
	
	$("#txtMinutoInicioRPH").click(function(){
		
		$("#marcaHoraInicio").hide();
		
    });
    
    $('#txtHoraFinRPH').change(function(){
    	
    	var horafNew = $("#txtHoraFinRPH").val();
    	
    	var dateHF = new Date();
		//Hora Actual
		var hoursHF = dateHF.getHours();
		var minutesHF = dateHF.getMinutes();
		//var ampm = hours >= 24 ? 'pm' : 'am';
		hoursHF = hoursHF % 24;
		hoursHF = hoursHF ? hoursHF : 24; // the hour '0' should be '12'
		hoursHF = hoursHF < 10 ? '0'+hoursHF : hoursHF;
		minutesHF = minutesHF < 10 ? '0'+minutesHF : minutesHF;
		
		var horaActualHF = hoursHF.toString() + minutesHF.toString();
		
		//Fecha Actual
    	if(dateHF.getDate() < 10){
            var dia = '0' + dateHF.getDate();
        }else{
            var dia = dateHF.getDate();
        }
               
        if((dateHF.getMonth()+1) < 10){
            var mes = '0' + (dateHF.getMonth() + 1);
        }else{
            var mes = dateHF.getMonth() + 1;
        }
		
		var anio = dateHF.getFullYear();
                
        var fechaActualHF = mes + '/' + dia + '/' + anio;
    	
    	if($("#txtHoraFinRPH").val() == ""){
    		
    		//$("#txtHoraFinRPH").val("00");
    		$("#marcaHoraFin").show();
    		
    	}else{
    	
	    	if(horafNew <10 && horafNew.length < 2){
				$("#txtHoraFinRPH").val("0"+horafNew);
			}else if(horafNew > 24){
				$("#txtHoraFinRPH").val("00");
				$("#marcaHoraFin").show();
			}
    	
    	}
    	
    	var fir = $('#txtFechaInicioRPH').val();
		var ffr = $('#txtFechaFinRPH').val();
		var hir = $("#txtHoraInicioRPH").val();
		var minir = $("#txtMinutoInicioRPH").val();
		var hfr = $("#txtHoraFinRPH").val();
		var minfr = $("#txtMinutoFinRPH").val();
		
		var newHI = hir+minir;
		var newHF = hfr+minfr;
		
		/*if(newHF > 1159){
			$("#marcaHoraFin").html("p.m.")
		}else{
			$("#marcaHoraFin").html("a.m.")
		}*/
		
		var vir = fir.split("/");
		var dir = vir[0];
		var mir = vir[1];
		var air = vir[2];

		var vfr = ffr.split("/");
		var dfr = vfr[0];
		var mfr = vfr[1];
		var afr = vfr[2];
		
		var fIni = mir + "/" + dir + "/" + air;
		var fFin = mfr + "/" + dfr + "/" + afr; 
		
		if(Date.parse(fIni) == Date.parse(fFin)) {
			if (hir.length == 2 && minir.length == 2 && hfr.length == 2 && minfr.length == 2){
				if( newHI >= newHF ){
					$('#txtHoraFinRPH').val('');
					ConfirmDialogF("HORA FIN NO VALIDA");
				}
			}
		}
		
		if(Date.parse(fFin) == Date.parse(fechaActualHF)) {
			if(hfr.length == 2 && minfr.length == 2){
				if( newHF > horaActualHF ){
					$('#txtHoraFinRPH').val('');
					ConfirmDialogF("HORA NO VALIDA. LA HORA DE FINALIZACIÓN NO DEBE SER MAYOR A LA HORA ACTUAL "+hoursHF.toString()+":"+minutesHF.toString());
				}
			}
		}
		
	});
    
    $("#txtHoraFinRPH").click(function(){
		
		$("#marcaHoraFin").hide();
		
    });
    
    $('#txtMinutoFinRPH').change(function(){
    	
    	var minfNew = $("#txtMinutoFinRPH").val();
    	
    	var dateMF = new Date();
		//Hora Actual
		var hoursMF = dateMF.getHours();
		var minutesMF = dateMF.getMinutes();
		//var ampm = hours >= 24 ? 'pm' : 'am';
		hoursMF = hoursMF % 24;
		hoursMF = hoursMF ? hoursMF : 24; // the hour '0' should be '12'
		hoursMF = hoursMF < 10 ? '0'+hoursMF : hoursMF;
		minutesMF = minutesMF < 10 ? '0'+minutesMF : minutesMF;
		
		var horaActualMF = hoursMF.toString() + minutesMF.toString();
		
		//Fecha Actual
    	if(dateMF.getDate() < 10){
            var dia = '0' + dateMF.getDate();
        }else{
            var dia = dateMF.getDate();
        }
               
        if((dateMF.getMonth()+1) < 10){
            var mes = '0' + (dateMF.getMonth() + 1);
        }else{
            var mes = dateMF.getMonth() + 1;
        }
		
		var anio = dateMF.getFullYear();
                
        var fechaActualMF = mes + '/' + dia + '/' + anio;
    	
    	if($("#txtMinutoFinRPH").val() == ""){
    		
    		$("#txtMinutoFinRPH").val("00");
    		$("#marcaHoraFin").show();
    		
    	}else{
    	
	    	if(minfNew <10 && minfNew.length < 2){
				$("#txtMinutoFinRPH").val("0"+minfNew);
			}else if(minfNew > 59){
				$("#txtMinutoFinRPH").val("00");
				$("#marcaHoraFin").show();
			}
    	
    	}
    	
    	var fir = $('#txtFechaInicioRPH').val();
		var ffr = $('#txtFechaFinRPH').val();
		var hir = $("#txtHoraInicioRPH").val();
		var minir = $("#txtMinutoInicioRPH").val();
		var hfr = $("#txtHoraFinRPH").val();
		var minfr = $("#txtMinutoFinRPH").val();
		
		var newHI = hir+minir;
		var newHF = hfr+minfr;
		
		/*if(newHF > 1159){
			$("#marcaHoraFin").html("p.m.")
		}else{
			$("#marcaHoraFin").html("a.m.")
		}*/
		
		var vir = fir.split("/");
		var dir = vir[0];
		var mir = vir[1];
		var air = vir[2];

		var vfr = ffr.split("/");
		var dfr = vfr[0];
		var mfr = vfr[1];
		var afr = vfr[2];
		
		var fIni = mir + "/" + dir + "/" + air;
		var fFin = mfr + "/" + dfr + "/" + afr; 
		
		if(Date.parse(fIni) == Date.parse(fFin)) {
			if (hir.length == 2 && minir.length == 2 && hfr.length == 2 && minfr.length == 2){
				if( newHI >= newHF ){
					$('#txtMinutoFinRPH').val('');
					ConfirmDialogF("HORA FIN NO VALIDA");
				}
			}
		}
		
		if(Date.parse(fFin) == Date.parse(fechaActualMF)) {
			if(hfr.length == 2 && minfr.length == 2){
				if( newHF > horaActualMF ){
					$('#txtMinutoFinRPH').val('');
					ConfirmDialogF("HORA NO VALIDA. LA HORA DE FINALIZACIÓN NO DEBE SER MAYOR A LA HORA ACTUAL "+hoursMF.toString()+":"+minutesMF.toString());
				}
			}
		}
		
	});
    
    $("#txtMinutoFinRPH").click(function(){
		
		$("#marcaHoraFin").hide();
		
    });
    
	
    //DescargarDocumentosResultadoPH
    $('body').on('click', '.DescargarDocumentosResultadoPH',function(){
          //alert("doc");
	  var cadena= $(this).attr("id");
	  
	  var arrayCadena = cadena.split("%");
	  
	  var nombreDocumento = arrayCadena[0];
	  var archivoAdjunto = arrayCadena[1];
 	   
 	  console.log(archivoAdjunto);
 	  //var blob = new Blob([archivoAdjunto], {type: 'application/pdf'});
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
    
	$("#cmbInspectorPH").click(function(){
		$('#MensajeValRInsp').hide();
    });
	
	$("#btnAgregarInspector").click(function(){
		
    	if(validarComboInspector() == true){		
    		cargarArrayInspectores();
    		//ValidarComboLimpiarInspectores();
    	}else{   		
            $("#MensajeValRInsp").show(); 
    	}
    });
	
	$("#btnAgregarEquipoRPH").click(function(){
		
		if(validarComboComponente() == true){		
			cargarArrayComponente();
        	//var cmbC = document.getElementById("cmbComponentePH");
        	//cmbC.remove(document.getElementById("cmbComponentePH").selectedIndex);
    	}else{   		
            $("#MensajeValRInsp").show(); 
    	}
    });
	
	$("#cmbTipoEquipoPH").change(function(){
	    cargarEquipo();
	    $("#cmbComponentePH").val(0);
	});
	
	$("#uploadfile").change(function() {
	    
		var filename = $("#uploadfile")[0].files[0];
		
	    $('#nombreArchivo').text(filename.name); 
	    $("#btnAgregarDocRPH").prop("disabled", this.files.length == 0);
	  
	});
	
	 $('#btnAgregarDocRPH').click(function(){
	      
		 confirm.open("¿Ud est&aacute; seguro de adjuntar el documento?","registrarDoc()");
	 });
	        
	$('body').on('change', '.estadoResultadoC',function(e){
		e.preventDefault();
		e.stopImmediatePropagation();
		
	    RC = $(this).val();
	    RT = $(".estadoResultadoT").val();
	    
	    if(RC == 'S' && RT == 'S'){
			resFinal = 'H';
			resPrueba = 'A';
			$('#txtResultado').html("HERMETICO");
			//Validacion
			if($('#estadoRegistro').val() == "EN_REGISTRO"){
				traerGenerarCodigo();
				if($('#txtNumeroCertificado').text()!="" && $('#txtNumeroInforme').text()!=""){
					
				}else{
					if($('#txtNumeroInforme').text()!=""){
						$('#txtNumeroInforme').html("");
					}else{
						if($('#txtNumeroCertificado').text()=="" && $('#txtNumeroInforme').text()==""){
							$('#txtNumeroCertificado').html("");
							$('#txtNumeroInforme').html("");
						}
					}
				}
			}else{
				if($('#estadoRegistro').val() == "NUEVO_REGISTRO"){
					$('#txtNumeroCertificado').html("");
					$('#txtNumeroInforme').html("");
				}
			}

		}else{
			
			resFinal = 'N';
			resPrueba = 'N';
			$('#txtResultado').html("NO HERMETICO");
			//Validacion
			if($('#estadoRegistro').val() == "EN_REGISTRO"){
				traerGenerarCodigo();
				if($('#txtNumeroCertificado').text()!="" && $('#txtNumeroInforme').text()!=""){
					$('#txtNumeroCertificado').html("");
					$('#txtNumeroInforme').html("");
				}else{
					if($('#txtNumeroInforme').text()!=""){
						
					}else{
						if($('#txtNumeroCertificado').text()=="" && $('#txtNumeroInforme').text()==""){
							$('#txtNumeroCertificado').html("");
							$('#txtNumeroInforme').html("");
						}
					}
				}
			}else{
				if($('#estadoRegistro').val() == "NUEVO_REGISTRO"){
					$('#txtNumeroCertificado').html("");
					$('#txtNumeroInforme').html("");
				}
			}
		}
	    
	    listarCompartimientoXResultado();
	    
	});
	
	
	$('body').on('change', '.estadoResultadoT',function(e){
		
		e.preventDefault();
		e.stopImmediatePropagation();
		
	    RT = $(this).val();
	    RC = $(".estadoResultadoC").val();
	    
	    if(RC == 'S' && RT == 'S'){
			resFinal = 'H';
			resPrueba = 'A';
			$('#txtResultado').html("HERMETICO");
			//Validacion
			if($('#estadoRegistro').val() == "EN_REGISTRO"){
				traerGenerarCodigo();
				if($('#txtNumeroCertificado').text()!="" && $('#txtNumeroInforme').text()!=""){
					
				}else{
					if($('#txtNumeroInforme').text()!=""){
						$('#txtNumeroInforme').html("");
					}else{
						if($('#txtNumeroCertificado').text()=="" && $('#txtNumeroInforme').text()==""){
							$('#txtNumeroCertificado').html("");
							$('#txtNumeroInforme').html("");
						}
					}
				}
			}else{
				if($('#estadoRegistro').val() == "NUEVO_REGISTRO"){
					$('#txtNumeroCertificado').html("");
					$('#txtNumeroInforme').html("");
				}
			}
		}else{
			resFinal = 'N';
			resPrueba = 'N';
			$('#txtResultado').html("NO HERMETICO");
			//Validacion
			if($('#estadoRegistro').val() == "EN_REGISTRO"){
				traerGenerarCodigo();
				if($('#txtNumeroCertificado').text()!="" && $('#txtNumeroInforme').text()!=""){
					$('#txtNumeroCertificado').html("");
					$('#txtNumeroInforme').html("");
				}else{
					if($('#txtNumeroInforme').text()!=""){
						
					}else{
						if($('#txtNumeroCertificado').text()=="" && $('#txtNumeroInforme').text()==""){
							$('#txtNumeroCertificado').html("");
							$('#txtNumeroInforme').html("");
						}
					}
				}
			}else{
				if($('#estadoRegistro').val() == "NUEVO_REGISTRO"){
					$('#txtNumeroCertificado').html("");
					$('#txtNumeroInforme').html("");
				}
			}
		}
	    
	    listarCompartimientoXResultado();
	    
	});
	
	$("#cmbEquipoPH").change(function(){
		//cargarEquipoComponente();
		ValidarComboLimpiarComponentes();
	});
	
	$('#btnRegresarRPH').click(function() {
//		regresar();		 

	});
	

	
	$('#tab_01').click(function() {
		//window.location.href = baseURL+'pages/resultadosPruebasHermeticidad';
	});
	
	$('#btnGenerarCodigo').click(function() {
		GenerarCodigoCorrelativo();
	});
	
	$('body').on('click', '#registroRV',function(){
		btnGuardarResultadoPH();   
	});
	 
	$('#btnGuardarRPH').click(function() {	
		camposQueFaltanRegistrar();
	});
    
	$('#btnFinRegistroRPH').click(function() {
		btnFinRegistroRPH();
	});
	
	$('body').on('click', '.EliminarDocumentosRPH',function(){
        
    	var cadena= $(this).attr("id");
        var arrayCadena=cadena.split("%");
        
        idResultadoPD      = arrayCadena[0];
        idDocumentoAdjunto = arrayCadena[1];
        
        confirm.open("¿Ud est&aacute; seguro de Eliminar?","eliminarDoc('" + idResultadoPD + "','" + idDocumentoAdjunto + "')");
	});
 
	 $('body').on('click', '.EliminarEquipoRPH',function(){
	        
	    	var cadena= $(this).attr("id");
	        var arrayCadena=cadena.split("%");
	        
	        var idResultadoPruebaEquipo = arrayCadena[0];
	        var idEquipoComponente      = arrayCadena[1];
	        
	        confirm.open("¿Ud est&aacute; seguro de Eliminar?","EliminarEquipoRPH('" + idResultadoPruebaEquipo + "','" + idEquipoComponente + "')");
	 });
	 
	 $('body').on('click', '.EliminarInspectorXResultado',function(){
	    	
	    	var cadena= $(this).attr("id");
	        var arrayCadena=cadena.split("%");
	        
	        var idResultadoPruebaPersonal = arrayCadena[0];
	        var idSedePersonalAutorizado  = arrayCadena[1];
	       
	        confirm.open("¿Ud est&aacute; seguro de Eliminar?","EliminarInspectorXResultado('" + idResultadoPruebaPersonal + "','" + idSedePersonalAutorizado + "')");
	 });
 }


function regresar(){
		if(avisoEst=='VER'){
			$('#dialogConsultaPrueba').dialog('close');
//			tab('tab_02','panel_02');
    	}else{
    		if(avisoEst=='VRESULTADO'){
    			//$("#dialogVerResultadoPH").dialog('close');
        		//window.location.href = baseURL+'pages/solicitudPruebasHermeticidad';
            	listarBandejaPruebaHermeticidad(0);
    		}else{
	    		if(avisoEst=='CONSULTA'){
	    			//$("#dialogResultadoSolicitudPruebaHermeticidadAux").dialog('close');
	    			$("#dialogResultadoSolicitudPruebaHermeticidad").dialog('close');
//	    			tab('tab_02','panel_02');
	    			//window.location.href = baseURL+'pages/resultadosPruebasHermeticidad';
		            //listarSolicitudesPendientesPruebaHermeticidad(0);
		        	listarSolicitudesAtendidasPruebaHermeticidad(0);
	        	}else{
	        		$("#dialogResultadoSolicitudPruebaHermeticidad").dialog('close');
		    		//window.location.href = baseURL+'pages/resultadosPruebasHermeticidad';
		            listarSolicitudesPendientesPruebaHermeticidad(0);
		        	listarSolicitudesAtendidasPruebaHermeticidad(0);
	        	}
    		}
    	}
	}

function ReloadGridCompartimientoxR(){

	$("#gridCompartimientoXResultado").jqGrid("setGridParam", { datatype: "json" })
                    			   .trigger("reloadGrid", [{ current: true, page: 1 }]);
	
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

function fechaActual(){
	
    $( "#fechaActual" ).datepicker({
	    dateFormat: "dd/mm/yy",
	    firstDay: 1
	}).datepicker("setDate", new Date());	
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
                
        var fecha = dia + '/' + mes + '/' + d.getFullYear();
                
    }else{
        var fecha = '--/--/----';
    }
  
    return fecha;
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
		        	
		        	//alert("text() -> "+$("#dialog-message-content").text());
		        	//alert("html() -> "+$("#dialog-message-content").html());
		        	
		        	/*if($("#dialog-message-content").text() == 'Debe actualizar la Hora Fin del Registro.'){
		        		
		        		var datoFF = new Date();
		        		
		        		//Hora Actual
		        		var horasFF = datoFF.getHours();
		        		var minutosFF = datoFF.getMinutes();
		        		//var ampm = hours >= 24 ? 'pm' : 'am';
		        		horasFF = horasFF % 24;
		        		horasFF = horasFF ? horasFF : 24; // the hour '0' should be '12'
		        		horasFF = horasFF < 10 ? '0'+horasFF : horasFF;
		        		minutosFF = minutosFF < 10 ? '0'+minutosFF : minutosFF;
		        		
		        		var horaHoyFF = horasFF.toString()+minutosFF.toString();
		        		
		        		$("#txtHoraFinRPH").val(horasFF);
		        		$("#txtMinutoFinRPH").val(minutosFF);
		        		$(this).dialog("close");
		        		
		        	}else{
		        	
		        		$(this).dialog("close");
		        	
		        	}*/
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

function ConfirmDialogF(mensaje){
	
	   $('<div id="nuevo"></div>').appendTo('body')
	   .html('<div id="aqui"> </div>')
	   .dialog({
	       modal: true, title: 'ERROR', zIndex: 10000, autoOpen: true,
	       width: 250, resizable: false,
	       buttons: {
	           Aceptar: function () {
	                               
	               $(this).dialog("close");
	           },
	       },
	       close: function (event, ui) {
	           $(this).remove();
	       }
	   });
	
 	var tex = "";
 	tex = '<h6>' + mensaje;
 	tex = tex + '</h6>';
 	$("#aqui").append(tex);
};

function camposQueFaltanRegistrar() {
	
    var fechaInicio = "";
       var fechaFin = "";
     var horaInicio = "";
        var horaFin = "";
 var numCertificado = "";
     var numInforme = "";
      var inspector = "";
         var equipo = "";
      var documento = "";
     var encontrado = "";
          	   	     
var txtFechaInicio = $("#txtFechaInicioRPH").val();
	   
   if(txtFechaInicio.length <= 0) {
			   
	   fechaInicio = '<span style="padding-left: 20px;">Seleccionar una fecha de inicio.</span><br>';
	    encontrado = 1;		 		
	} 
    
 var txtFechaFin = $("#txtFechaFinRPH").val();      
	
	 if(txtFechaFin.length <= 0) {
	  	
	     fechaFin = '<span style="padding-left: 20px;">Seleccionar una fecha de fin.</span><br>';
	   encontrado = 1;		  
	 }
  
// var txtHoraFinH = $("#txtHoraFinRPH").val();
// var txtMinutoFinRPH = $("#txtMinutoFinRPH").val();
	var txtHoraFinH = $("#txtHoraFinTime").val();	
    if(txtHoraFinH.length <= 0) {
  	
	       horaFin = '<span style="padding-left: 20px;">Ingresar una hora de fin.</span><br>';
	    encontrado = 1;
     }

// var txtHoraInicioH = $("#txtHoraInicioRPH").val(); 
// var txtMinutoInicioRPH = $("#txtMinutoInicioRPH").val();
	var txtHoraInicioH = $("#txtHoraInicioTime").val();	
 	 if(txtHoraInicioH.length <= 0) {
 	   	
 		 horaInicio = '<span style="padding-left: 20px;">Ingresar una hora de inicio.</span><br>';
 		 encontrado = 1;
 	 }
 	 
 var txtNumeroCertificado = $('#txtNumeroCertificado').text();
 var resPr = $('#txtResultado').text();
  	
  	 if(resPr == "HERMETICO" && txtNumeroCertificado.length <= 0) {
  	   	
  	   	  numCertificado = '<span style="padding-left: 20px;">Ingresar Número de certificado.</span><br>';
  	       	  encontrado = 1;	
  	  }
  	   
 var txtNumeroInforme = $('#txtNumeroInforme').text();
	  	
  	if(txtNumeroInforme.length <= 0) {
  	   	
  	   	  numInforme = '<span style="padding-left: 20px;">Ingresar Número de informe.</span><br>';
  	      encontrado = 1;	
  	}
  	 
  if (dataInspectores.length <= 0) {
		
	      inspector = '<span style="padding-left: 20px;">Agregar inspector.</span><br>';
	     encontrado = 1;
  }
  
  if (dataEquipos.length <= 0) {
		
	         equipo = '<span style="padding-left: 20px;">Agregar equipo.</span><br>';
	     encontrado = 1;
  }
  
  if (dataDocumentAdj.length <= 0) {
		
	      documento = '<span style="padding-left: 20px;">Agregar documento.</span><br>';
	     encontrado = 1;
  }
 
if (encontrado == 1) {

	 //alert('encontro');
 	var addhtml2 = "Faltan campos obligatorios por llenar:"+"<br><br>"+ fechaInicio + fechaFin + horaInicio + horaFin + numCertificado+ numInforme + inspector + equipo + documento;
		
     $("#dialog-message-content_registroRV").html(addhtml2);		   
	 $("#dialog-message_registroRV").dialog("open");	
	
	 return false;

 } else {
	 //alert('no encontro');
	 btnGuardarResultadoPH();
 }

}

function validarDatosFormularioRPH(){
	
	if($("#txtFechaInicioRPH").val() =="" || $('#txtFechaInicioRPH').val() == undefined) {
		$('#MensajeValFormRPH').html("POR FAVOR COLOQUE LA FECHA DE INICIO");
        return false;  
    } 
	 
	return true;
}

function validarComboInspector(){

	if($("#cmbInspectorPH").val() == "" || $("#cmbInspectorPH").val() == undefined){
		$('#MensajeValRInsp').html("POR FAVOR SELECCIONE UN INSPECTOR");
		return false;
	}
	return true;
}

function validarComboComponente(){

	if($("#cmbComponentePH").val() == "" || $("#cmbComponentePH").val() == undefined){
		$('#MensajeValRInsp').html("POR FAVOR SELECCIONE UN COMPONENTE");
		return false;
	}
	return true;
}

function TraerDatosResPH(idSolicitudPruebaReprueba,idEmpresaAcreditada,idCompartimiento,numeroCompartimiento,numeroTanque,idUnidSupervTanque,idResultadoPruebaReprueba,fechaSolicitud,estado,nroSolicitudUnidadSupervisa,fechaRegSol,fechaIni){

	$('#EmpAcredRPH').val(idEmpresaAcreditada);
	$('#Compart').val(idCompartimiento);
	$('#idSolicitudPR').val(idSolicitudPruebaReprueba);
	$("#idResultadoPR").val(idResultadoPruebaReprueba);
	$('#estadoRegistro').val(estado);
	//$('#txtFechaInicioRPH').val(fechaSolicitud);
	$('#idUnidadSupervisada').val(idUnidSupervTanque);
	$('#numCompartimiento').val(numeroCompartimiento);
	$('#numTanque').val(numeroTanque);
	
	numeroSolicitud = nroSolicitudUnidadSupervisa;
	fechaInicioIgualRegSol = fechaRegSol;
	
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

    var valor = fechaRegSol.split("/");
    var diaR =  valor[0];
    var mesR =  valor[1];
    var anioR =  valor[2];
    
	$( "#txtHoraInicioTime" ).timepicker(
	{	
		onClose: function (){
			validarHoraInicio();
		}
	});
	
	$( "#txtHoraFinTime" ).timepicker({	
		onClose: function (){
			validarHoraFin();
		}
	});
    $( "#txtFechaInicioRPH" ).datepicker( "option", "minDate", diaR + '/' + mesR + '/' + anioR ); 
    $( "#txtFechaInicioRPH" ).datepicker( "option", "maxDate", diaA + '/' + mesA + '/' + anioA ); 
    $( "#txtFechaInicioRPH" ).val(diaA + '/' + mesA + '/' + anioA);
    $( "#txtFechaFinRPH" ).datepicker( "option", "minDate", diaR + '/' + mesR + '/' + anioR ); 
    $( "#txtFechaFinRPH" ).datepicker( "option", "maxDate", diaA + '/' + mesA + '/' + anioA );
	
	if(estado == "NUEVO_REGISTRO"){
		  
		listarCompartimientoXResultado();
		cargarInspectores();
		cargarOperador(idUnidSupervTanque);
		cargarTipoEquipo();
		$('#titulo_panel').html("STE N° "+ numeroCompartimiento + " - TANQUE N° "+ numeroTanque);
		encontrarUnidadSupervisada(); 
			
	} else if(estado == "EN_REGISTRO"){
		
		if(fechaIni != ''){
			
			var valor = fechaIni.split("/");
		    var diaI =  valor[0];
		    var mesI =  valor[1];
		    var anioI =  valor[2];
			
		    $( "#txtFechaInicioRPH" ).val(diaI + '/' + mesI + '/' + anioI);
		}
		
		$( "#txtFechaFinRPH" ).val('');
		  		
		//cargarInspectores();
		ValidarComboLimpiarInspectores()
		cargarOperador(idUnidSupervTanque);
		cargarTipoEquipo();
		$('#titulo_panel').html("STE N° "+ numeroCompartimiento + " - TANQUE N° "+ numeroTanque);
		listarResultadoPruebaReprueba(idResultadoPruebaReprueba);
		listarCompartimientoXResultado();
		llenarArrayTbDocumentos(idResultadoPruebaReprueba);
		cargarArrayConsultarInspectores();
		cargarArrayConsultarEquipoComponente(idResultadoPruebaReprueba);
		encontrarUnidadSupervisada(); 
	  
    } else if(estado == "CONSULTAR"){
		  
    	cargarInspectores();
    	cargarOperador(idUnidSupervTanque);
    	cargarTipoEquipo();
    	$('#titulo_panel').html("STE N° "+ numeroCompartimiento + " - TANQUE N° "+ numeroTanque);
		listarResultadoPruebaReprueba(idResultadoPruebaReprueba);
		listarCompartimientoXResultado();
		llenarArrayTbDocumentos(idResultadoPruebaReprueba);
		cargarArrayConsultarEquipoComponente(idResultadoPruebaReprueba);
		cargarArrayConsultarInspectores();

	}
	
}

function validarHoraInicio(){
		var horaInicio = $('#txtHoraInicioTime').val();
		
		var fechaActual = new Date();
		var hoursMF = fechaActual.getHours();
		var minutesMF = fechaActual.getMinutes();
		
		if(horaInicio==''){
			return;
		}
		
		var vHoraInicio = horaInicio.split(":");
		var dateHoraInicio = new Date();
		dateHoraInicio.setHours(vHoraInicio[0], vHoraInicio[1]);
		
		if(fechaActual.getTime()< dateHoraInicio.getTime()){
			$('#txtHoraInicioTime').val('');
			ConfirmDialogF("HORA NO VALIDA. LA HORA DE INICIO NO DEBE SER MAYOR A LA HORA ACTUAL "+hoursMF.toString()+":"+pad( minutesMF.toString(), 2) );
		}
		
		var horaFin = $('#txtHoraFinTime').val();
		if(horaFin==''){
			return;
		}
		
		var vHoraFin = horaFin.split(":");
		var dateHoraFin = new Date();
		dateHoraFin.setHours(vHoraFin[0], vHoraFin[1]);
		
		if(dateHoraInicio.getTime()>=dateHoraFin){
			$('#txtHoraInicioTime').val('');
			ConfirmDialogF("HORA INICIO NO VALIDA");
		}
}

function validarHoraFin(){
		var horaFin = $('#txtHoraFinTime').val();
		
		var fechaActual = new Date();
		var hoursMF = fechaActual.getHours();
		var minutesMF = fechaActual.getMinutes();
		
		if(horaFin==''){
			return;
		}
		
		var vHoraFin = horaFin.split(":");
		var dateHoraFin = new Date();
		dateHoraFin.setHours(vHoraFin[0], vHoraFin[1]);
		
		if(fechaActual.getTime()< dateHoraFin.getTime()){
			$('#txtHoraFinTime').val('');
			ConfirmDialogF("HORA NO VALIDA. LA HORA FIN NO DEBE SER MAYOR A LA HORA ACTUAL "+hoursMF.toString()+":"+pad( minutesMF.toString(), 2) );
		}
		
		var horaInicio = $('#txtHoraInicioTime').val();
		if(horaInicio==''){
			return;
		}
		
		var vHoraInicio = horaInicio.split(":");
		var dateHoraInicio = new Date();
		dateHoraInicio.setHours(vHoraInicio[0], vHoraInicio[1]);
		
		if(dateHoraInicio.getTime()>=dateHoraFin){
			$('#txtHoraFinTime').val('');
			ConfirmDialogF("HORA FIN NO VALIDA");
		}		
}

function pad (str, max) {
  str = str.toString();
  return str.length < max ? pad("0" + str, max) : str;
}

function bloquearDesbloquearCampos(){
	
	$("#txtFechaInicioRPH").attr('disabled','disabled');
	$('#txtFechaFinRPH').attr('disabled','disabled');
	
//	$('#txtHoraInicioRPH').attr('disabled','disabled');
//	$('#txtMinutoInicioRPH').attr('disabled','disabled');
//	$('#txtHoraFinRPH').attr('disabled','disabled');
//	$('#txtMinutoFinRPH').attr('disabled','disabled');
	$('#txtHoraInicioTime').attr('disabled','disabled');
	$('#txtHoraFinTime').attr('disabled','disabled');
		
	$('#txtObservacion').attr('disabled','disabled');
	$('#cmbInspectorPH').css({pointerEvents: "none"});
	$('#btnAgregarInspector').attr('disabled','disabled');
	$('#cmbTipoEquipoPH').css({pointerEvents: "none"});
	$('#cmbEquipoPH').css({pointerEvents: "none"});
	$('#cmbComponentePH').css({pointerEvents: "none"});
	$('#btnAgregarEquipoRPH').attr('disabled','disabled');
	$("#btnGuardarRPH").attr('disabled','disabled');
	$("#uploadfile").attr('disabled','disabled');
	$(".eliminarDoc").css({pointerEvents: "none"});
	$("#btnFinRegistroRPH").attr('disabled','disabled');
	$('.EliminarInspectorXResultado').css({pointerEvents: "none"});
	$('.EliminarEquipoRPH').css({pointerEvents: "none"});

}
//-------------------------------------- FUNCION DE BORRAR ITEMS YA INGRESADOS DEL COMBOBOX ------------------------------------

function ValidarComboLimpiarInspectores(){
	
	if($("#idResultadoPR").val() !== "null" || $("#idResultadoPR").val() == null || $("#idResultadoPR").val() == undefined){
		//alert($("#idResultadoPR").val());
		cargarInspectores();
		encontrarInspectoresTabla();
		//alert(arrayIdInspectores.length);
		if (arrayIdInspectores.length > 0){
			encontrarInspectoresIngresadosArray();
		}
	}else{
		//alert($("#idResultadoPR").val());
		cargarInspectores();
		//alert(arrayIdInspectores.length);
		if (arrayIdInspectores.length > 0){
			encontrarInspectoresIngresadosArray();
		}
	}
}

//Encontrar Inspectores Ingresados en el Array
function encontrarInspectoresIngresadosArray(){
	//var IdSPA = "";
	var cmbI = "";
	$.each(arrayIdInspectores, function(index,value){
		IdSPA  = value;
		if(IdSPA > 0){
		//No mostrarlos en el Combobox
		$("#cmbInspectorPH").val(IdSPA);
		cmbI = document.getElementById("cmbInspectorPH");
    	cmbI.remove(document.getElementById("cmbInspectorPH").selectedIndex);
    	}
	});	
}

//Encontrar Inspectores en la BDD
function encontrarInspectoresTabla() {

    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/consultarResultadoPersonal",
        type:'post',
        async:false,
        data:{
        	idResultadoPruebaReprueba: $('#idResultadoPR').val()
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            //array
            $.each(data.filas, function( index, value ) {
            	
            	$("#cmbInspectorPH").val(value.idSedePersonalAutorizado);
        		var cmbIT = document.getElementById("cmbInspectorPH");
            	cmbIT.remove(document.getElementById("cmbInspectorPH").selectedIndex);
            	
            });
                        
        },
        error:errorAjax
    });
}

function ValidarComboLimpiarComponentes(){
	
	if($("#idResultadoPR").val() !== "null" || $("#idResultadoPR").val() == null || $("#idResultadoPR").val() == undefined){
		//alert($("#idResultadoPR").val());
		cargarEquipoComponente();
		encontrarComponentesTabla();
		//alert(arrayIdInspectores.length);
		if (arrayIdEquipos.length > 0){
			encontrarComponentesIngresadosArray();
		}
	}else{
		//alert($("#idResultadoPR").val());
		cargarEquipoComponente();
		//alert(arrayIdInspectores.length);
		if (arrayIdEquipos.length > 0){
			encontrarComponentesIngresadosArray();
		}
	}
}

//Encontrar Componentes Ingresados en el Array
function encontrarComponentesIngresadosArray(){
	//var IdEC = "";
	var cmbC = "";
	$.each(arrayIdEquipos, function(index,value){
		IdEC  = value;
		if(IdEC > 0){
		//No mostrarlos en el Combobox
		$("#cmbComponentePH").val(IdEC);
		cmbC = document.getElementById("cmbComponentePH");
    	cmbC.remove(document.getElementById("cmbComponentePH").selectedIndex);
    	}
	});	
}

//Encontrar componentes en la BDD
function encontrarComponentesTabla() {

    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/consultarResultadoEquipoComp",
        type:'post',
        async:false,
        data:{
        	idResultadoPruebaReprueba: $('#idResultadoPR').val()
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            //array
            $.each(data.filas, function( index, value ) {
            	
            	$("#cmbComponentePH").val(value.idEquipoComponente);
        		var cmbCT = document.getElementById("cmbComponentePH");
            	cmbCT.remove(document.getElementById("cmbComponentePH").selectedIndex);
            	
            });
                        
        },
        error:errorAjax
    });
}

//----------------------------------------------------------------------------------------------------------------------

//ELIMINAR RESULTADO INSPECTOR
function EliminarInspectorXResultado(idResultadoPruebaPersonal,idSedePersonalAutorizado ){
	
	for (var i in dataInspectores) {
	     if (dataInspectores[i].idSedePersonalAutorizado == idSedePersonalAutorizado) {

	    	 dataInspectores.splice(i, 1);
	    	 arrayIdInspectores.splice(i, 1);
	    	 break;
	     }
	 }
	
	listarInspectorXResultado(0);
	
	//alert(idResultadoPruebaPersonal);

	 if(idResultadoPruebaPersonal !== 'undefined'){
	
		 eliminarResultadoPruebaPersonal(idResultadoPruebaPersonal);
	 }
	 
	 ValidarComboLimpiarInspectores();
	 
}

function eliminarResultadoPruebaPersonal(idResultadoPruebaPersonal){

	$.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/eliminarResultadoPruebaPersonal",
        type:'post',
        async:false,
        data:{
        	
        	idResultadoPruebaPersonal : idResultadoPruebaPersonal
        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            if(data.resultado=="0"){

            	listarInspectorXResultado(0);
                
            }else{
              

            }
        },
        error:errorAjax
    });

}
//------------------FIN-------------------------------------------

//ELIMINAR RESULTADO DOCUMENTO Y DOCUMENTO ADJUNTO

function eliminarDoc(idResultadoPruebaDocumento , idDocumentoAdjunto ){
	
	for (var i in dataDocumentAdj) {
	     if (dataDocumentAdj[i].idDocumentoAdjunto == idDocumentoAdjunto) {

	    	 dataDocumentAdj.splice(i, 1);
	    	 arrayIdDocumentAdj.splice(i, 1);
	    	 break;
	     }
	 }
	
	 listarDocumentosLocal(0);
	 
	 
	 if(idDocumentoAdjunto !== 'undefined' ){
		 
			eliminarDocumentoAdjunto(idDocumentoAdjunto);
	 }
	 
	// alert(idResultadoPruebaDocumento);
	 if(idResultadoPruebaDocumento !== '' ){

			eliminarResultadoPruebaDocumento(idResultadoPruebaDocumento);
	 }
}

function eliminarDocumentoAdjunto(idDocumentoAdjunto){
 	  
	  $.ajax({
	        url:baseURL + "pages/resultadosPruebasHermeticidad/eliminarDocumentoAdjunto",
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
	        url:baseURL + "pages/resultadosPruebasHermeticidad/eliminarResultadoPruebaDocumento",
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

//---------------------------- FIN ------------------------------------------

//ELIMINAR RESULTADO EQUIPO 
function EliminarEquipoRPH(idResultadoPruebaEquipo, idEquipoComponente ){
	
	for (var i in dataEquipos) {
	     if (dataEquipos[i].idEquipoComponente == idEquipoComponente) {

	    	 dataEquipos.splice(i, 1);
	    	 arrayIdEquipos.splice(i, 1);
	    	 break;
	     }
	 }
	
	listarEquipoXResultado(0);
	
	 if(idResultadoPruebaEquipo !== 'undefined'){
		 
		 eliminarResultadoPruebaEquipo(idResultadoPruebaEquipo);
	 }
	 
	 ValidarComboLimpiarComponentes();

}

function eliminarResultadoPruebaEquipo(idResultadoPruebaEquipo){
	
	 $.ajax({
	        url:baseURL + "pages/resultadosPruebasHermeticidad/eliminarResultadoPruebaEquipo",
	        type:'post',
	        async:false,
	        data:{
	        	
	        	idResultadoPruebaEquipo : idResultadoPruebaEquipo
	        },
	        beforeSend:muestraLoading,
	        success:function(data){
	            ocultaLoading();
	            if(data.resultado=="0"){

	            	listarEquipoXResultado(0);
	                
	            }else{
	              

	            }
	        },
	        error:errorAjax
	    });
}
//------------------- FIN -------------------------------------------

function listarResultadoPruebaReprueba(idResultadoPruebaReprueba){
	
	var HorIni = "";
	var HorFin = "";
	
    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/listarResultadoPruebaReprueba",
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
            	    	resultado = "HERMETICO";
            	        break;
            	    case "C":
            	    	resultado = "CONDENADO";
            	        break;
            	    case "N":
            	    	resultado = "NO HERMETICO";
            	        break;
            	    case "R":
            	    	resultado = "RECHAZADO";
            	}
            	
            	HorIni = value.horaInicio;
            	HorFin = value.horaFin;
            	
            	var HI = HorIni.split(':');
            	var HF = HorFin.split(':');
				 
            	$("#txtFechaInicioRPH").val(convertirFecha(value.fechaInicio));
            	$("#txtFechaFinRPH").val(convertirFecha(value.fechaFin));
            	$("#txtHoraInicioTime").val(HorIni);
            	$("#txtHoraFinTime").val(HorFin);
//            	$("#txtHoraInicioRPH").val(HI[0]);
//            	$("#txtMinutoInicioRPH").val(HI[1]);
//            	$("#txtHoraFinRPH").val(HF[0]);
//            	$("#txtMinutoFinRPH").val(HF[1]);
            	$('#txtNumeroCertificado').html(value.numeroCertificado);
            	$('#txtNumeroInforme').html(value.numeroInforme);
            	$('#txtObservacion').val(value.observacion);
    			$('#txtResultado').html(resultado);

	            RC = value.flagResultadoCompartimiento;
	            RT = value.flagResutadoTuberia;
	            resFinal = value.flagResultadoFinal;

	            //RF = value.flagResultadoFinal;
	            
	            /*if(RF == "H"){
	            	
	            	ResultadoFinal = "HERMÉTICO";
	           
	            } else { 
	            	
	            	ResultadoFinal = "NO HERMÉTICO";
	            }*/
            	           	
            });
            
        },
        error:errorAjax
    });
}

function  llenarArrayTbDocumentos(idResultadoPruebaReprueba){

    $.ajax({
        url: baseURL + "pages/resultadosPruebasHermeticidad/listarDocumentosArray",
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
                    archivoAdjuntoM = value.archivoAdjunto;

              	  var objeto = {};
              	  
              	  objeto['idResultadoPruebaDocumento'] = idResultadoPD;
              	  objeto['idResultadoPruebaReprueba'] = idResultadoPR;
                  objeto['idDocumentoAdjunto'] = idDocumentoAdjunto;
                  objeto['nombreDocumento'] = nombreDocumento ;
                  objeto['archivoAdjunto'] = archivoAdjuntoM ;

                  dataDocumentAdj.push(objeto);
                  listarDocumentosLocal(0);

           });
        },
        error:errorAjax
    }); 
}

function btnGuardarResultadoPH(){
	
   estadoSolicitud =  "E";
   idResultadoPR   =  $("#idResultadoPR").val();
   estadoRegistro  =  $("#estadoRegistro").val();
   
   //Accion de Registro
   var AccionReg = "G";
   
   /*var datoFF = new Date();
	
	//Hora Actual
	var horasFF = datoFF.getHours();
	var minutosFF = datoFF.getMinutes();
	//var ampm = hours >= 24 ? 'pm' : 'am';
	horasFF = horasFF % 24;
	horasFF = horasFF ? horasFF : 24; // the hour '0' should be '12'
	horasFF = horasFF < 10 ? '0'+horasFF : horasFF;
	minutosFF = minutosFF < 10 ? '0'+minutosFF : minutosFF;
	
	var horaHoyFF = horasFF.toString()+minutosFF.toString();
	
	//Fecha Actual
	if(datoFF.getDate() < 10){
       var diaFF = '0' + datoFF.getDate();
   }else{
       var diaFF = datoFF.getDate();
   }
          
   if((datoFF.getMonth()+1) < 10){
       var mesFF = '0' + (datoFF.getMonth() + 1);
   }else{
       var mesFF = datoFF.getMonth() + 1;
   }
	
	var anioFF = datoFF.getFullYear();
           
   var fechaHoyFF = mesFF + '-' + diaFF + '-' + anioFF;
   
	var ffVal = $('#txtFechaFinRPH').val();
	var hfVal = $("#txtHoraFinRPH").val();
	var minfVal = $("#txtMinutoFinRPH").val();
	
	var newHorFin = hfVal + minfVal;

	var vfVal = ffVal.split("/");
	var dfVal = vfVal[0];
	var mfVal = vfVal[1];
	var afVal = vfVal[2];
	
	if((new Date(mfVal+"-"+dfVal+"-"+afVal).getTime() == new Date(fechaHoyFF).getTime())){
	   	
		if(newHorFin < horaHoyFF){
	   		var addhtml2 = 'Debe actualizar la Hora Fin del Registro.';
				$("#dialog-message-content").html(addhtml2);
				$("#dialog-message").dialog("open");
			 
				return false;
				
	   	}else{}*/ 
	   	
	   if(estadoRegistro == "EN_REGISTRO"){
   	
	   	   //confirm.open("Faltan campos obligatorios por llenar. ¿Desea guardar el registro?","RegistrarResultadoPruebaHermeticidad('" + estadoSolicitud +"','"+ idResultadoPR +"')");
	   	   confirm.open("¿Desea guardar el registro?","RegistrarResultadoPruebaHermeticidad('" + estadoSolicitud +"','"+ idResultadoPR +"','"+ AccionReg +"')");
	   	
	   } else if(estadoRegistro == "NUEVO_REGISTRO"){
	   	
	   	   //confirm.open("Faltan campos obligatorios por llenar. ¿Desea guardar el registro?","RegistrarResultadoPruebaHermeticidad('" + estadoSolicitud +"','"+ idResultadoPR +"')");
	   	   confirm.open("¿Desea guardar el registro?","RegistrarResultadoPruebaHermeticidad('" + estadoSolicitud +"','"+ idResultadoPR +"','"+ AccionReg +"')");
	   }
		
   /*}else{
	   ConfirmDialogF("Fecha Fin no valida. Hizo la ultima actualizacion hoy "+diaFF + '/' + mesFF + '/' + anioFF);
   }*/
	
}

function btnFinRegistroRPH(){

	estadoSolicitud =  "I";
    idResultadoPR   =  $("#idResultadoPR").val();
    estadoRegistro  =  $("#estadoRegistro").val();
    
    
    var txtFechaInicio = $("#txtFechaInicioRPH").val();
	   
	   if(txtFechaInicio.length <= 0) {
		   
		   var addhtml2 = 'Ingrese una fecha de inicio.';
		   $("#dialog-message-content").html(addhtml2);
		   $("#dialog-message").dialog("open");
				 
			return false;
	   }
	   
	var txtFechaFin =$("#txtFechaFinRPH").val();
	    
	   if(txtFechaFin.length <= 0) {
	    	
		    var addhtml2 = 'Ingrese una fecha de fin.';
			$("#dialog-message-content").html(addhtml2);
			$("#dialog-message").dialog("open");
			 
			return false;
	    }
	   
//	var txtHoraInicioH = $("#txtHoraInicioRPH").val();
//	var txtMinutoInicioRPH = $("#txtMinutoInicioRPH").val();
	var txtHoraInicioH = $("#txtHoraInicioTime").val();
		
	   if(txtHoraInicioH.length <= 0) {
	   	
	   	 var addhtml2 = 'Ingrese una hora de inicio.';
			 $("#dialog-message-content").html(addhtml2);
			 $("#dialog-message").dialog("open");
			 
	        return false;
	   }
	   
//	var txtHoraFinH = $("#txtHoraFinRPH").val();    
//	var txtMinutoFinRPH = $("#txtMinutoFinRPH").val();

	var txtHoraFinH = $("#txtHoraFinTime").val();	
	   if(txtHoraFinH.length <= 0) {
	   	
	   	 var addhtml2 = 'Ingrese una hora de fin.';
			 $("#dialog-message-content").html(addhtml2);
			 $("#dialog-message").dialog("open");
			 
	         return false;
	   } 
	   
	   if (dataInspectores.length <= 0) {
			
		    var addhtml2 = 'Seleccione un Inspector .';
			$("#dialog-message-content").html(addhtml2);
			$("#dialog-message").dialog("open");
		 
         return false;
	    }
	   
	   if (dataDocumentAdj.length <= 0) {
			
		    var addhtml2 = 'Falta agregar documento .';
			$("#dialog-message-content").html(addhtml2);
			$("#dialog-message").dialog("open");
		 
          return false;
	    }
		
		var txtNumeroCertificado = $('#txtNumeroCertificado').text();
	    var resPr = $('#txtResultado').text();
	
	    if(resPr == "HERMETICO" && txtNumeroCertificado.length <= 0) {
		
			var addhtml2 = 'Generar el N° Certificado y N° Informe.';
			$("#dialog-message-content").html(addhtml2);
			$("#dialog-message").dialog("open");
			
			return false;
	    }
	   
	    var txtNumeroInforme = $('#txtNumeroInforme').text();
	  	
		if(txtNumeroInforme.length <= 0) {
			
			var addhtml2 = 'Generar el N° Informe.';
			$("#dialog-message-content").html(addhtml2);
			$("#dialog-message").dialog("open");
			
			return false;	
		}
	   
	   if (dataEquipos.length <= 0) {
			
		    var addhtml2 = 'Seleccione un Equipo .';
			$("#dialog-message-content").html(addhtml2);
			$("#dialog-message").dialog("open");
		 
         return false;
	    }	   

	//Accion de Registro
    var AccionReg = "F";
    
    /*var datoFF = new Date();
	
	//Hora Actual
	var horasFF = datoFF.getHours();
	var minutosFF = datoFF.getMinutes();
	//var ampm = hours >= 24 ? 'pm' : 'am';
	horasFF = horasFF % 24;
	horasFF = horasFF ? horasFF : 24; // the hour '0' should be '12'
	horasFF = horasFF < 10 ? '0'+horasFF : horasFF;
	minutosFF = minutosFF < 10 ? '0'+minutosFF : minutosFF;
	
	var horaHoyFF = horasFF.toString()+minutosFF.toString();
	
	//Fecha Actual
	if(datoFF.getDate() < 10){
        var diaFF = '0' + datoFF.getDate();
    }else{
        var diaFF = datoFF.getDate();
    }
           
    if((datoFF.getMonth()+1) < 10){
        var mesFF = '0' + (datoFF.getMonth() + 1);
    }else{
        var mesFF = datoFF.getMonth() + 1;
    }
	
	var anioFF = datoFF.getFullYear();
            
    var fechaHoyFF = mesFF + '-' + diaFF + '-' + anioFF;
    
	var ffVal = $('#txtFechaFinRPH').val();
	var hfVal = $("#txtHoraFinRPH").val();
	var minfVal = $("#txtMinutoFinRPH").val();
	
	var newHorFin = hfVal + minfVal;

	var vfVal = ffVal.split("/");
	var dfVal = vfVal[0];
	var mfVal = vfVal[1];
	var afVal = vfVal[2];
	
	if((new Date(mfVal+"-"+dfVal+"-"+afVal).getTime() == new Date(fechaHoyFF).getTime())){
    	if(newHorFin < horaHoyFF){
    		var addhtml2 = 'Debe actualizar la Hora Fin del Registro.';
			$("#dialog-message-content").html(addhtml2);
			$("#dialog-message").dialog("open");
		 
			return false;
			
    	}else{} */
    	
    	if(estadoRegistro == "EN_REGISTRO"){
           	
           	confirm.open("No podrá realizar cambios. ¿Desea finalizar el registro?","RegistrarResultadoPruebaHermeticidad('" + estadoSolicitud +"','"+ idResultadoPR +"','"+ AccionReg +"')");
     	       	
        } else if(estadoRegistro == "NUEVO_REGISTRO"){
           	
           	confirm.open("No podrá realizar cambios. ¿Desea finalizar el registro?","RegistrarResultadoPruebaHermeticidad('" + estadoSolicitud +"','"+ idResultadoPR +"','"+ AccionReg +"')");
           
        }
    	
    /*}else{
    	ConfirmDialogF("Fecha Fin no valida. El registro esta finalizando hoy "+diaFF + '/' + mesFF + '/' + anioFF);
    }*/
	   
    
}

function RegistrarResultadoPruebaHermeticidad(estadoSolicitud,idResultadoPruebaReprueba,AccionReg){
	
    if(idResultadoPruebaReprueba !== 'null'){
		
    	idResultadoPR = idResultadoPruebaReprueba;
		
	} else {
		
		idResultadoPR = "";
	}
    
	if ( $("#txtFechaInicioRPH").val() == "" ||  $("#txtFechaInicioRPH").val() == undefined){
    	
		 fechaInicio = new Date( $("#txtFechaInicioRPH").val());
		 
	 } else {
	    	
		 fechaInicio = convertDateFormat($("#txtFechaInicioRPH").val());  
	 }
    
    if ( $("#txtFechaFinRPH").val() == "" ||  $("#txtFechaFinRPH").val() == undefined){
	    	
		 fechaFin = new Date(null);
		 
	 } else {
	    	
		 fechaFin = convertDateFormat($("#txtFechaFinRPH").val());  
	 }
    
    if ($('#txtResultado').html() == "HERMETICO"){
    	var resPrueba = "A";
    }else if ($('#txtResultado').html() == "NO HERMETICO"){
    	var resPrueba = "N";
    }else {
    	var resPrueba = "I";
    }
    
              
        idSolicitudPR  =  $('#idSolicitudPR').val();
//           horaInicio  =  $('#txtHoraInicioRPH').val() + ":" + $('#txtMinutoInicioRPH').val();
//              horaFin  =  $('#txtHoraFinRPH').val() + ":" + $('#txtMinutoFinRPH').val();
			horaInicio = $('#txtHoraInicioTime').val();
			horaFin = $('#txtHoraFinTime').val();			
     estadoResultadoC  =  $('.estadoResultadoC').val();
     estadoResultadoT  =  $('.estadoResultadoT').val();
       numCertificado  =  $('#txtNumeroCertificado').text();
           numInforme  =  $('#txtNumeroInforme').text();
          observacion  =  $('#txtObservacion').val();
          idCompartimiento = $('#Compart').val();
     
     $.ajax({
         url:baseURL + "pages/resultadosPruebasHermeticidad/registrarResultadoPruebaReprueba",
        type:'post',
       async:false,
        data:{
        	
        	idResultadoPR  : idResultadoPR,
        	idSolicitudPR  : idSolicitudPR,
       flagResultadoFinal  : resFinal,
          resultadoPrueba  : resPrueba,
        	  fechaInicio  : fechaInicio,
        	     fechaFin  : fechaFin,
        	   horaInicio  : horaInicio,
        	      horaFin  : horaFin,
         estadoResultadoC  : estadoResultadoC, 
         estadoResultadoT  : estadoResultadoT,
           numCertificado  : numCertificado,
        	   numInforme  : numInforme, 
        	  observacion  : observacion,  
         idCompartimiento  : idCompartimiento,  
         estadoSolicitud   : estadoSolicitud,           
        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
               
  	            if(data.resultado=="0"){ 	            	
  	            	
  	            	idResultadoPR  =  data.idResultadoPruebaReprueba;
                         
                    $("#idResultadoPR").val(idResultadoPR);
                    
	            	actualizarEstadoSolicitudPruebaReprueba(estadoSolicitud,idSolicitudPR);
                    
                    listarSolicitudesPendientesPruebaHermeticidad();
                	listarSolicitudesAtendidasPruebaHermeticidad();
	            
                	if (arrayIdDocumentAdj.length > 0) {
	            		 //alert("Documentos :"+arrayIdDocumentAdj.length);
	        	  		 registrarResultadoDoc(idResultadoPR);
	        		}
	            	
	            	if (arrayIdInspectores.length > 0) {
	            		// alert("Inspector :"+arrayIdInspectores.length);

	            		registrarResultadoPruebaPersonal(idResultadoPR);
	        		}
	            	
	            	if (arrayIdEquipos.length > 0) {
	            		 //alert("Equipo :"+arrayIdEquipos.length);
	            		registrarResultadoPruebaEquipo(idResultadoPR);
	            	}
	            	
	            	listarDocumentosLocal(0);
	             	arrayIdDocumentAdj.length=0;
	             	arrayIdInspectores.length=0;
	             	arrayIdEquipos.length=0;
	             	
	             	//$('#dialogResultadoSolicitudPruebaHermeticidad').dialog('close'); 
	             	//window.location.href = baseURL+'pages/resultadosPruebasHermeticidad';
	             	
	             	//---------- SCOP -----------------------
	             	
	             	if(AccionReg == "F"){
	             		
	             		ConsultarSolicitudDeCompartimiento(idSolicitudPR);
	             		encontrarAlmacenaCompartProduc();
	             		//alert("proceso que tiene ese producto: "+proceso);
	                   	if($('#txtResultado').text()=="NO HERMETICO" && proceso=="D"){
	                   		EnviarDatosProcedimientoAlmacenado(IdProducto, IdProdComp, capacidad, nroCompPH, ProdName, abrvPH, nroSolicitud, empresaAsignada, IdTipoPrueba);
	                   		//window.location.href = baseURL+'pages/resultadosPruebasHermeticidad';
	                   		$('#dialogResultadoSolicitudPruebaHermeticidad').dialog('close');
	                   		mensajeGrowl("success", global.confirm.save, "");
	                	}else if($('#txtResultado').text()=="HERMETICO" && proceso=="B"){
	                   		EnviarDatosProcedimientoAlmacenado(IdProducto, IdProdComp, capacidad, nroCompPH, ProdName, abrvPH, nroSolicitud, empresaAsignada, IdTipoPrueba);
	                   		//window.location.href = baseURL+'pages/resultadosPruebasHermeticidad';
	                   		$('#dialogResultadoSolicitudPruebaHermeticidad').dialog('close');
	                   		mensajeGrowl("success", global.confirm.save, "");
	                	}else{
	                		//alert("Es "+$('#txtResultado').text()+" pero tiene un Proceso: "+proceso);
	                		//window.location.href = baseURL+'pages/resultadosPruebasHermeticidad';
	                		$('#dialogResultadoSolicitudPruebaHermeticidad').dialog('close');
	                		mensajeGrowl("success", global.confirm.save, "");
	                	}
	             		
	             	}else{
	             		$('#dialogResultadoSolicitudPruebaHermeticidad').dialog('close');
	             	}
	            }
            
        },
        error:errorAjax
    });
     
}

//ENCONTRAR SOLICITUD DEL COMPARTIMIENTO
function ConsultarSolicitudDeCompartimiento(idSolicitud){
	$.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/DatosSolicitudesPruebaReprueba",
        type:'GET',
        async:false,
        data:{
        	
        	 idSolicitudPruebaReprueba : idSolicitud
        },
        beforeSend:muestraLoading,
        success:function(data){

            ocultaLoading();
            $.each(data.filas, function( index, value ) {
                nroSolicitud = value.nroSolicitudUnidadSupervisa;
                empresaAsignada = value.empresaAcreditada;
                IdTipoPrueba = value.idTipoPrueba
            });
            
        },
        error:errorAjax
    });
}

//----- ENCONTRAR ALMACENAMIENTO COMPARTIMIENTO PRODUCTO ----------
function encontrarAlmacenaCompartProduc() {

    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/encontrarAlmacenaCompartiProd",
        type:'post',
        async:false,
        data:{
            idCompartimiento : $('#Compart').val()
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            
            $.each(data.filas, function( index, value ) {
            	IdProdComp = value.idProductoXCompartimiento
            	capacidad = value.capacidadProdComp;
            	IdProducto = value.idProducto;
            	proceso = value.tipoProceso;
            	nroCompPH = value.numeroCompartimiento;
            	ProdName = value.nombreLargoProducto;
            	abrvPH = value.abreviaturaMedida;
            });
            
        },
        error:errorAjax
    });
}

//----------- MANDAR DATOS AL PROCEDIMIENTO ALMACENADO -------------
function EnviarDatosProcedimientoAlmacenado(IdProducto, IdProdComp, capacidad, nroCompPH, ProdName, abrvPH, nroSolicitud, empresaAsignada, IdTipoPrueba){

	var comentario = "";
	var tipoProc = "";
	var rpta = "";
	
	if($('#txtResultado').text()=="NO HERMETICO"){
		comentario = "PRUEBA DE HERMETICIDAD - "+nroSolicitud+" - "+empresaAsignada+" - BLOQUEAR EN SCOP";
		tipoProc = "B";
		rpta = "N";
	}else{
		comentario = "PRUEBA DE HERMETICIDAD - "+nroSolicitud+" - "+empresaAsignada+" - DESBLOQUEAR EN SCOP";
		tipoProc = "D";
		rpta = "A";
	}
	
	$.ajax({
	    url: baseURL + "pages/resultadosPruebasHermeticidad/storeProcedure",
	    type: "POST",
	    async: false,
	    data:{
	    	CodOsinergmin : $("#CodOsinergminUS").val(),
	    	IdProducto : IdProducto,
	    	Cantidad : capacidad,
	    	TipoProceso : tipoProc,
	    	Proceso : 'STE',
	    	IdProceso : '2',
	    	Comentario : comentario
	    },
	    beforeSend:muestraLoading,
	    success: function (data) {
	    	ocultaLoading();
	    	$.each(data.filas, function( index, value ) {
            	
	    		RegistrarControlCambioSCOP(IdProducto, IdProdComp, capacidad, nroCompPH, ProdName, abrvPH, nroSolicitud, empresaAsignada, IdTipoPrueba);
            	//alert("RESPUESTA DEL PROCEDIMIENTO : "+value.mensaje);
            	
            });
	    },
	 	error:errorAjax
	});
	
}

//------------ REGISTRAS CONTROL DE CAMBIO CON SCOP ----------------
function RegistrarControlCambioSCOP(IdProducto, IdProdComp, capacidad, nroCompPH, ProdName, abrvPH, nroSolicitud, empresaAsignada, IdTipoPrueba){

	//encontrarAlmacenaCompartProduc();
	
	var comentario = "";
	var tipoProc = "";
	var rpta = "";
	var ResPrueba = "";
	var ResProceso = "";
	
	if($('#txtResultado').text()=="NO HERMETICO"){
		comentario = "PRUEBA DE HERMETICIDAD - "+nroSolicitud+" - "+empresaAsignada+" - BLOQUEAR EN SCOP";
		tipoProc = "B";
		rpta = "N";
		ResPrueba = "NO HERMETICO";
		ResProceso = "BLOQUEADO";
	}else{
		comentario = "PRUEBA DE HERMETICIDAD - "+nroSolicitud+" - "+empresaAsignada+" - DESBLOQUEAR EN SCOP";
		tipoProc = "D";
		rpta = "A";
		ResPrueba = "HERMETICO";
		ResProceso = "DESBLOQUEADO";
	}
     
     $.ajax({
         url:baseURL + "pages/resultadosPruebasHermeticidad/RegistrarControlCambioScop",
        type:'post',
       async:false,
        data:{
        	
        	idControlCambioScop  : '',
        	idUnidadSupervisada  : $('#idUnidadSupervisada').val(),
       CodOsinergminUnidadSuper  : $("#CodOsinergminUS").val(),
       			   idTipoPrueba  : IdTipoPrueba,
    nroSolicitudUnidadSupervisa  : numeroSolicitud,
        	    resultadoPrueba  : rpta,
        	   idCompartimiento  : $('#Compart').val(),
        	   		idTanqueGLP  : '',
        	   		 idProducto  : IdProducto, 
        	   		tipoProceso  : tipoProc,
        	  capacidadCantidad  : capacidad,
    	  			 comentario  : comentario                    
        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
               
            if(data.resultado=="0"){ 	            	
            	
            	//Enviar Notificacion
            /*	UnidadSupervisadaEnResPH($('#idUnidadSupervisada').val(),"1126");
            	EnviarCorreoResPruHer(correoSupPH, unidadSupPH, ProdName, abrvPH, nroCompPH, capacidad, numeroSolicitud, ResPrueba, ResProceso);
            	//EnviarCorreoResPruHer("correo de prueba", unidadSupPH, ProdName, abrvPH, nroCompPH, capacidad, numeroSolicitud, ResPrueba, ResProceso);
            	UnidadSupervisadaEnResPH($('#idUnidadSupervisada').val(),"1127");
            	EnviarCorreoResPruHer(correoSupPH, unidadSupPH, ProdName, abrvPH, nroCompPH, capacidad, numeroSolicitud, ResPrueba, ResProceso);
            	//EnviarCorreoResPruHer("correo de prueba", unidadSupPH, ProdName, abrvPH, nroCompPH, capacidad, numeroSolicitud, ResPrueba, ResProceso);*/
                //Update Producto
            	actualizarTipoProcesoProdXComp(IdProdComp,tipoProc);
            }
            
        },
        error:errorAjax
    });
     
}

function actualizarTipoProcesoProdXComp(IdProdComp,tipoProceso){

	$.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/modificarTipoProcesoProdXComp",
        type:'post',
        async:false,
        data:{
            
           idProductoXCompartimiento : IdProdComp,
           				 tipoProceso : tipoProceso,

        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            
            if(data.resultado=="0"){
               
            	//alert("actualizacion de tipo proceso exitosa");
            	
            }
        },
        error:errorAjax
    }); 
}

//----- TRAER DATOS DE MAESTRO COLUMNA ----------
function TraerIDMasterResPH(cod, dom, app) {

    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/cargarComboTipo",
        type:'post',
        async:false,
        data:{
        	codigo : cod.toUpperCase(),
        	dominio : dom.toUpperCase(),
        	aplicacion : app.toUpperCase()
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
        	$.each(data.filas, function( index, value ) {
            	
        		descripcionMaster = value.descripcion;
        		idMaster = value.idMaestroColumna;
        		
            });
            
        },
        error:errorAjax
    });
}

//------------- FUNCIONES DE NOTIFICACIONES -----------------

function BuscarPlantillaNotificacionResPruHer(){
	
	$.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/traerPlantillaMsj",
        type:'post',
        async:false,
        data:{
        	codigoFuncionalidad : 'TF027'
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            
            $.each(data.filas, function( index, value ) {
            	//Cuerpo de Mensaje Plantilla
            	cuerpoPlantillaRPH = value.mensaje
            	//Asunto de Mensaje Plantilla
            	asuntoPlantillaRPH = value.asunto;
            });
            
        },
        error:errorAjax
    });
	
}

function BuscarPlantillaDestinatarioResPruHer(){
	
	$.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/traerPlantillaPersonal",
        type:'post',
        async:false,
        data:{
        	codigoFuncionalidad : 'TF035'
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            
            $.each(data.filas, function( index, value ) {
            	//Correo de Usuario Osinergmin
            	destinoOsinergminRPH  = value.correoElectronico;
                //destinoOsinergminRPH  = "correo de prueba";
                //Nombre de Personal
                nombrePersonalRPH = value.nombreCompleto;
            	//Cuerpo de Mensaje Plantilla
                cuerpoPlantDestRPH = value.mensaje;
            	//Asunto de Mensaje Plantilla
            	asuntoPlantDestRPH = value.asunto;
            });
            
        },
        error:errorAjax
    });
}

function EnviarCorreoResPruHer(correoSupPH, unidadSupPH, ProdName, abrvPH, nroCompPH, capacidad, NroSolicitudUnidadSupervisa, ResPrueba, ResProceso){
	
	TraerIDMasterResPH('DESTNOT1', 'PARAMETRO_NOTIFICA', 'SIBAD');
	var emisor = descripcionMaster;
	
	BuscarPlantillaNotificacionResPruHer();	
	
	var asuntoFinal = asuntoPlantillaRPH.replace(/{tipo_prueba}/g, "PRUEBA DE HERMETICIDAD").
										 replace(/{almacenamiento_tanque}/g, "COMPARTIMIENTO").
										 replace(/{bloqueado_desbloqueado}/g, ResProceso).
										 replace(/{resultado_prueba}/g, ResPrueba);
	
	var mensajeFinal = cuerpoPlantillaRPH.replace(/<br>/g, '\n').
									   	  replace(/{unidad_supervisada}/g, unidadSupPH).
									   	  replace(/{almacenamiento_tanque}/g, "COMPARTIMIENTO").
									   	  replace(/{nro_almacenamiento_tanque}/g, nroCompPH).
									   	  replace(/{tipo_prueba}/g, "PRUEBA DE HERMETICIDAD").
									   	  replace(/{nroSolicitud}/g, NroSolicitudUnidadSupervisa).
									   	  replace(/{resultado_prueba}/g, ResPrueba).
									   	  replace(/{bloqueado_desbloqueado}/g, ResProceso).
									   	  replace(/{capacidad}/g, capacidad+" "+abrvPH).
									   	  replace(/{producto}/g, ProdName);
	
	BuscarPlantillaDestinatarioResPruHer();
	
	var destinatario = destinoOsinergminRPH;	
	
	var asuntoFinDest = asuntoPlantDestRPH.replace(/{almacenamiento_tanque}/g, "COMPARTIMIENTO").
										   replace(/{bloqueado_desbloqueado}/g, ResProceso).
										   replace(/{resultado_prueba}/g, ResPrueba);
	
	var mensajeFinDest = cuerpoPlantDestRPH.replace(/<br>/g, '\n').
											replace(/{nombre_personal}/g, nombrePersonalRPH).
											replace(/{unidad_operativa}/g, unidadSupPH).
								   			replace(/{almacenamiento_tanque}/g, "COMPARTIMIENTO").
									   		replace(/{nro_almacenamiento_tanque}/g, nroCompPH).
									   		replace(/{tipo_prueba}/g, "PRUEBA DE HERMETICIDAD").
										   	replace(/{nroSolicitud}/g, NroSolicitudUnidadSupervisa).
										   	replace(/{resultado_prueba}/g, ResPrueba).
										   	replace(/{bloqueado_desbloqueado}/g, ResProceso).
										   	replace(/{capacidad}/g, capacidad+" "+abrvPH).
										    replace(/{producto}/g, ProdName);
	
	$.ajax({
	    url: baseURL + "pages/resultadosPruebasHermeticidad/sendEmail",
	    type: "get",
	    async: false,
	    data:{
		   destino : correoSupPH,
		   correoEmisor : emisor,
		   mensaje : mensajeFinal,
		   asunto : asuntoFinal
	    },
	    beforeSend:muestraLoading,
	    success: function (data) {
	    	ocultaLoading();
	    	alert("SE LE ENVIARÁ UNA NOTIFICACION A LA EMPRESA PARA CONFIRMAR SU SOLICITUD");
	    },
	 	error:errorAjax
	});
	
	EnviarNotificacionDestinatarioResPruHer(destinatario, mensajeFinDest, asuntoFinDest, emisor);
}

function EnviarNotificacionDestinatarioResPruHer(destinatario,mensajeDest,asuntoDest, emisor){
	
	$.ajax({
	    url: baseURL + "pages/resultadosPruebasHermeticidad/sendEmail",
	    type: "get",
	    async: false,
	    data:{
		   destino : destinatario,
		   correoEmisor : emisor,
		   mensaje : mensajeDest,
		   asunto : asuntoDest
	    },
	    beforeSend:muestraLoading,
	    success: function (data) {
	    	ocultaLoading();
	    	alert("NOTIFICACION LLEGO A DESTINATARIO CON EXITO");
	    },
	 	error:errorAjax
	});
}

function UnidadSupervisadaEnResPH(idUnidSup, tipoDireccion) {

	$.ajax({
		url : baseURL + "pages/resultadosPruebasHermeticidad/TraerDatosUnidadSuperv",
		type : 'post',
		async : false,
		data : {
			idUnidadSupervisada : idUnidSup,
			idTipoDireccion : tipoDireccion
		},
		beforeSend : muestraLoading,
		success : function(data) {

			ocultaLoading();

			$.each(data.filas, function(index, value) {

				unidadSupPH = value.nombreUnidad;
				correoSupPH = value.correoElectronico;

			});

		},
		error : errorAjax
	});
}

//------------- FIN FUNCIONES DE NOTIFICACIONES -----------------

function registrarResultadoPruebaEquipo(idResultadoPruebaReprueba) {
	
    $.each(arrayIdEquipos, function(index,value){
		
    	  idEpoComponente  = value;
		    idResultadoPR  = idResultadoPruebaReprueba;
		    
			$.ajax({
		        url:baseURL + "pages/resultadosPruebasHermeticidad/registrarResultadoPruebaEquipo",
		        type:'post',
		        async:false,
		        data:{
		        	
		        	idResultadoPE  : "",
		        	idResultadoPR  : idResultadoPR,
		        idEquipoComponente : idEpoComponente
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
    });
}

function registrarResultadoPruebaPersonal(idResultadoPruebaReprueba) {
	 
	$.each(arrayIdInspectores, function(index,value){
		
		idSedePersonal = value;
		idResultadoPR  = idResultadoPruebaReprueba;
		
		$.ajax({
	        url:baseURL + "pages/resultadosPruebasHermeticidad/registrarResultadoPruebaPersonal",
	        type:'post',
	        async:false,
	        data:{
	        	
	        	idResultadoPP  : "",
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
	});
}

function registrarDoc(){
    
    var form = $('#fileUploadForm')[0];
    var data = new FormData(form);
    
    $.ajax({
	          url:baseURL + "pages/resultadosPruebasHermeticidad/registrarDocumento",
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
        	  $("#btnAgregarDocRPH").attr('disabled','disabled');
              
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
	        url:baseURL + "pages/resultadosPruebasHermeticidad/registrarResultadoDocumento",
	        type:'post',
	        async:false,
	        data:{
	        	
	        	idResultadoPruebaReprueba : idResultadoPR,
	            idDocumentoAdjunto        : idDocumentoAdjunto,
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

function actualizarEstadoSolicitudPruebaReprueba(estadoSolicitud,idSolicitudPruebaReprueba){

	$.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/actualizarEstadoSolicitudPruebaReprueba",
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
           	                
                 $.ajax({
                        url:baseURL + "pages/resultadosPruebasHermeticidad/registrarPhgTrazSolicitud",
                        type:'post',
                        async:false,
                        data:{
                            
                           idSolicitudTraz : "",
                              idTipoMotivo : "",
                       idSolicitudPruebaRp : idSolicitudPruebaReprueba,
                                    estado : estadoSolicitud,
                                     fecha : convertDateFormat($("#fechaActual").val()) ,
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

function cargarOperador(idUnidadSupervisada) {
	
    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/cargarOperador",
        type:'post',
        async:false,
        data:{
        	idUnidadSupervisada:idUnidadSupervisada
        },
        beforeSend:muestraLoading,
        success:function(data){
        	  ocultaLoading();
         	 $.each(data.filas, function( index, value ) {
         		$("#txtRUCUO").text(value.ruc);
         		$("#txtUnidadSupervisada").text(value.nombreUnidad);
         		$("#txtRH").text(value.nroRegistroHidrocarburo);
         		$("#txtDireccion").text(value.direccion);
         	 });
            
        },
        error:errorAjax
    });
}

//----- CARGAR INSPECTORES ----------
function cargarInspectores() {

    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/cargarInspector",
        type:'post',
        async:false,
        data:{
        	idEmpresaAcreditada: $('#EmpAcredRPH').val(),
            tipoPrueba :'PRUEBA DE HERMETICIDAD',
            flagSedePersonalAutoriazado : 'S'
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            fill.combo(data.filas,'idSedePersonalAutorizado','nombreCompleto','#cmbInspectorPH');
                        
        },
        error:errorAjax
    });
}

//----- CARGAR TIPO EQUIPO ----------
function cargarTipoEquipo() {

    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/cargarTipoEquipo",
        type:'post',
        async:false,
        data:{
        	idEmpresaAcreditada: $('#EmpAcredRPH').val()
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            fill.combo(data.filas,'idTipoEquipo','tipoEquipo','#cmbTipoEquipoPH');
                        
        },
        error:errorAjax
    });
}

//----- CARGAR EQUIPO CERTIFICADO ----------
function cargarEquipo() {

    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/cargarEquipo",
        type:'post',
        async:false,
        data:{
        	idEmpresaAcreditada: $('#EmpAcredRPH').val(),
        	idTipoEquipo : $("#cmbTipoEquipoPH").val()
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            fill.combo(data.filas,'idEquipoCertificado','descripcionEquipo','#cmbEquipoPH');
                        
        },
        error:errorAjax
    });
}

//----- CARGAR EQUIPO COMPONENTE ----------
function cargarEquipoComponente() {

    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/cargarEquipoComponente",
        type:'post',
        async:false,
        data:{
        	idEmpresaAcreditada: $('#EmpAcredRPH').val(),
        	idEquipoCertificado : $("#cmbEquipoPH").val()
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            fill.combo(data.filas,'idEquipoComponente','componenteTanque','#cmbComponentePH');
                        
        },
        error:errorAjax
    });
}

//----- CARGAR CONTENEDOR INSPECTORES ----------
function cargarArrayInspectores() {

    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/cargarSedePersonalAutorizado",
        type:'post',
        async:false,
        data:{
        	idSedePersonalAutorizado: $('#cmbInspectorPH').val()
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            //array
            $.each(data.filas, function( index, value ) {
            	
            	var idSedePersonalAutorizado = value.idSedePersonalAutorizado;
            	var tipoDocumento = value.tipoDocumento;
            	var numeroDocumento = value.numeroDocumento;
            	var nombre = value.nombre;
            	var apellidoPaterno = value.apellidoPaterno;
            	var apellidoMaterno = value.apellidoMaterno;
            	
            	var objeto = {};
            	
            	objeto['idSedePersonalAutorizado'] = idSedePersonalAutorizado;
            	objeto['tipoDocumento'] = tipoDocumento;
            	objeto['numeroDocumento'] = numeroDocumento;
            	objeto['nombre'] = nombre;
            	objeto['apellidoPaterno'] = apellidoPaterno;
            	objeto['apellidoMaterno'] = apellidoMaterno;
            	
            	dataInspectores.push(objeto);
            	arrayIdInspectores.push(idSedePersonalAutorizado);
            	listarInspectorXResultado(0);
            	
            });
            
            ValidarComboLimpiarInspectores();
                        
        },
        error:errorAjax
    });
}

function listarInspectorXResultado(flg_load) {
	
	if (flg_load === undefined) {
        flg_load = 1;
    }
    
    $("#gridContenedorInspectorXResultado").html("");
    
    var grid = $("<table>", {
        "id": "gridInspectorXResultado"
    });
    
    var pager = $("<div>", {
        "id": "paginacionInspectorXResultado"
    });
    
    $("#gridContenedorInspectorXResultado").append(grid).append(pager);
    
    var nombres = ['','','TIPO','N&Uacute;MERO','NOMBRES','APELLIDO PATERNO','APELLIDO MATERNO'];
    var columnas = [
    	{name: "idResultadoPruebaPersonal",width: 30, sortable: false, hidden: true, align: "left"},
    	{name: "idSedePersonalAutorizado",width: 30, sortable: false, hidden: true, align: "left"},
    	{name: "tipoDocumento",width: 120, sortable: false, hidden: false, align: "left"},
    	{name: "numeroDocumento",width: 150, sortable: false, hidden: false, align: "left"},
    	{name: "nombre",width: 266, sortable: false, hidden: false,align: "left"},
    	{name: "apellidoPaterno",width: 266, sortable: false, hidden: false,align: "left"},
    	{name: "apellidoMaterno",width: 266, sortable: false, hidden: false,align: "left"}
        
     ];
	grid.jqGrid({
        data: dataInspectores,
        datatype: "local",
        hidegrid: false,
        rowNum: 10,
        pager: "#paginacionInspectorXResultado",
        emptyrecords: "No se encontraron resultados",
        recordtext: "{0} - {1}",
        loadtext: "Cargando",
        colNames: nombres,
        colModel: columnas,
        height: "auto",
        viewrecords: true,
        //caption: "STE a Inspeccionar",
        jsonReader: {
            root: "dataInspectores",
            page: "pagina",
            total: "total",
            records: "registros",
            repeatitems: false
        },
        onSelectRow: function(rowid, status) {
            grid.resetSelection();
        },
        loadError: function(jqXHR) {
            errorAjax(jqXHR);
        }
    });
	//Botones Links
    jQuery.extend($.fn.fmatter, {
    	OpcionesIXR: function(cellvalue, options, rowdata) {
    		
    		if($('#AvisoEvento').val()=="CONSULTA"){
    			
    			return "<img src=\"" + baseURL + "/../images/cancel2.png\" style=\"cursor: pointer;\" title=\"SOLO LECTURA\"/>"
    			
    		}else{
    			
        		return "<img src=\"" + baseURL + "/../images/eliminar.gif\" class='EliminarInspectorXResultado' id='"+ rowdata.idResultadoPruebaPersonal +"%"+ rowdata.idSedePersonalAutorizado +"' style=\"cursor: pointer;\" title=\"Eliminar\"/>"
        		
        	}
        }
    });
	
}

function listarCompartimientoXResultado(flg_load) {
	
	if (flg_load === undefined) {
        flg_load = 1;
    }
    
    $("#gridContenedorCompartimientoXResultado").html("");
    
    var grid = $("<table>", {
        "id": "gridCompartimientoXResultado"
    });
    
    var pager = $("<div>", {
        "id": "paginacionCompartimientoXResultado"
    });
    
    $("#gridContenedorCompartimientoXResultado").append(grid).append(pager);
    
    var nombres = ['TANQUE' ,'','COMPARTIMIENTO','','','CAPACIDAD','PRODUCTO','RESULTADO COMPARTIMIENTO','RESULTADO TUBER&Iacute;A','RESULTADO FINAL'];
    var columnas = [
		{name: "numeroTanque",width: 100, sortable: false, hidden: false, align: "left"},
    	{name: "idCompartimiento",width: 40, sortable: false, hidden: true, align: "left"},
    	{name: "numeroCompartimiento",width: 110, sortable: false, hidden: false, align: "left"},
    	{name: "capacidad",width: 60, sortable: false, hidden: true,align: "left"},
    	{name: "abreviaturaMedida",width: 60, sortable: false, hidden: true,align: "left"},
    	{name: "capacidadMedida",width: 160, sortable: false, hidden: false,align: "left", formatter:"fmtCapMedida"},
    	{name: "nombreLargoProducto",width: 160, sortable: false, hidden: false,align: "left"},
    	{name: "ResultadoCompartimiento",width: 160, sortable: false, hidden: false,align: "left", formatter:"ResCompartimiento"},
    	{name: "ResultadoTuberia",width: 160, sortable: false, hidden: false,align: "left", formatter:"ResTuberia"},
        {name: "ResultadoFinal",width: 180, sortable: false, hidden: false, align: "left", formatter:"ResFinal"}
        
     ];
        
    grid.jqGrid({
        url: baseURL + "pages/resultadosPruebasHermeticidad/listarCompartimientosXResultado",
        datatype: "json",
        postData: {
            flg_load: flg_load,
            idCompartimiento :$('#Compart').val()
        },
        hidegrid: false,
        //rowNum: global.rowNumPrinc,
        rowNum: 1,
       // pager: "#paginacionCompartimientoXResultado",
        emptyrecords: "No se encontraron resultados",
        //recordtext: "{0} - {1}",
        loadtext: "Cargando",
        colNames: nombres,
        colModel: columnas,
        height: "auto",
        viewrecords: true,
        //caption: "Compartimientos",
        jsonReader: {
            root: "filas",
            page: "pagina",
            total: "total",
            records: "registros",
            repeatitems: false,
            id: "idProductoXCompartimiento"
        },
        onSelectRow: function(rowid, status) {
            grid.resetSelection();
        },
        loadError: function(jqXHR) {
            errorAjax(jqXHR);
        }
    });
    
  //Capacidad y Medida
    jQuery.extend($.fn.fmatter, {
    	fmtCapMedida: function(cellvalue, options, rowdata) {
            var C = rowdata.capacidad;
            var M = rowdata.abreviaturaMedida;
            
            return C + " " + M;
        }
    });
    
    //Combo box en grilla
    jQuery.extend($.fn.fmatter, {
    	ResCompartimiento: function(cellvalue, options, rowdata) {
    	
    	if($('#AvisoEvento').val()=="CONSULTA"){
    		
    		if(RC == 'S'){	
	    		
	    		return "<select id='"+ rowdata.idCompartimiento +"' class='estadoResultadoC' disabled='disabled' style='width:117px'><option value='S' selected> Sin Fuga </option> <option value='C'> Con Fuga </option>  <option value='N'> No aplica </option> </select>";
	    		
	    	}else if(RC == 'C'){
	    		
	    		return "<select id='"+ rowdata.idCompartimiento +"' class='estadoResultadoC' disabled='disabled' style='width:117px'><option value='S'> Sin Fuga </option> <option value='C' selected> Con Fuga </option>  <option value='N'> No aplica </option> </select>";
	    		
	    	}else if(RC == 'N'){
	    		
	    		return "<select id='"+ rowdata.idCompartimiento +"' class='estadoResultadoC' disabled='disabled' style='width:117px'><option value='S'> Sin Fuga </option> <option value='C'> Con Fuga </option>  <option value='N' selected> No aplica </option></select>";
	    		
	    	}
    		
    	}else{
    		
	    	if(RC == 'S'){
	    		return "<select id='"+ rowdata.idCompartimiento +"' class='estadoResultadoC' style='width:117px'><option value='S' selected> Sin Fuga </option> <option value='C'> Con Fuga </option>  <option value='N'> No aplica </option> </select>";
	    	
	    	}else if(RC == 'C'){
	    		return "<select id='"+ rowdata.idCompartimiento +"' class='estadoResultadoC' style='width:117px'><option value='S'> Sin Fuga </option> <option value='C' selected> Con Fuga </option>  <option value='N'> No aplica </option></select>";
	    		
	    	}else if(RC == 'N'){
	    	
	    		return "<select id='"+ rowdata.idCompartimiento +"' class='estadoResultadoC' disabled='disabled' style='width:117px'><option value='S'> Sin Fuga </option> <option value='C'> Con Fuga </option>  <option value='N' selected> No aplica </option></select>";
	    		
	    	}
    	}
    	
        }
    });
    
    jQuery.extend($.fn.fmatter, {
    	ResTuberia: function(cellvalue, options, rowdata) {
    		
		if($('#AvisoEvento').val()=="CONSULTA"){
			
			if(RT == 'S'){	
        		
        		return "<select id='"+ rowdata.idCompartimiento +"' class='estadoResultadoT' disabled='disabled' style='width:117px'><option value='S' selected> Sin Fuga </option> <option value='C'> Con Fuga </option> <option value='N'> No realizado </option></select>";
        	
        	}else if(RT == 'C'){
        	
        		return "<select id='"+ rowdata.idCompartimiento +"' class='estadoResultadoT' disabled='disabled' style='width:117px'><option value='S'> Sin Fuga </option> <option value='C'selected> Con Fuga </option> <option value='N'> No realizado </option></select>";
        		
        	}else {
        		return "<select id='"+ rowdata.idCompartimiento +"' class='estadoResultadoT' disabled='disabled' style='width:117px'><option value='S'> Sin Fuga </option> <option value='C' > Con Fuga </option> <option value='N' selected> No realizado </option></select>";
        	}
			
		}else{	
    			
    		if(RT == 'S'){
        		return "<select id='"+ rowdata.idCompartimiento +"' class='estadoResultadoT' style='width:117px'><option value='S' selected> Sin Fuga </option> <option value='C'> Con Fuga </option> </select>";
        	
        	}else if(RT == 'C'){
        	
        		return "<select id='"+ rowdata.idCompartimiento +"' class='estadoResultadoT' disabled='disabled' style='width:117px'><option value='S'> Sin Fuga </option> <option value='C' selected> Con Fuga </option> <option value='N'> No realizado </option></select>";
        		
        	}else {
        		return "<select id='"+ rowdata.idCompartimiento +"' class='estadoResultadoT' disabled='disabled' style='width:117px'><option value='S'> Sin Fuga </option> <option value='C'> Con Fuga </option> <option value='N' selected> No realizado </option></select>";
        	}
		}
		
        }
    });
    
    jQuery.extend($.fn.fmatter, {
       	ResFinal: function(cellvalue, options, rowdata) {
       	
       	if(resFinal == 'H'){
       		ResultadoFinal = "<label>HERMÉTICO</laberl>";
       	}else{
       		if(resFinal == 'N'){
       			ResultadoFinal = "<label style='color: red;'>NO HERMÉTICO</laberl>";
       		}
       	}
       	
       	return ResultadoFinal;

       	}
   });
	
}

//----- CARGAR EQUIPO COMPONENTE ----------
function cargarArrayComponente() {

    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/cargarEquipoComponente",
        type:'post',
        async:false,
        data:{
        	idEquipoComponente : $("#cmbComponentePH").val()
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            //array
            $.each(data.filas, function( index, value ) {
            	
            	var idEquipoComponente = value.idEquipoComponente;
            	var tipoEquipo = value.tipoEquipo;
            	var descripcionEquipo = value.descripcionEquipo;
            	var componenteTanque = value.componenteTanque;
            	
            	var objeto = {};
            	
            	objeto['idEquipoComponente'] = idEquipoComponente;
            	objeto['tipoEquipo'] = tipoEquipo;
            	objeto['descripcionEquipo'] = descripcionEquipo;
            	objeto['componenteTanque'] = componenteTanque;
            	
            	dataEquipos.push(objeto);
            	arrayIdEquipos.push(idEquipoComponente);
            	listarEquipoXResultado(0);
            	
            });
            
            ValidarComboLimpiarComponentes();
                        
        },
        error:errorAjax
    });
}

function listarEquipoXResultado(flg_load) {
	
	if (flg_load === undefined) {
        flg_load = 1;
    }
    
    $("#gridContenedorEquiposRPH").html("");
    
    var grid = $("<table>", {
        "id": "gridEquiposRPH"
    });
    
    var pager = $("<div>", {
        "id": "paginacionEquiposRPH"
    });
    
    $("#gridContenedorEquiposRPH").append(grid).append(pager);
    
    var nombres = ['','','N°','TIPO DE EQUIPO','EQUIPO','COMPONENTE DE USO EN TANQUE'];
    var columnas = [
    	{name: "idResultadoPruebaEquipoComp",width: 30, sortable: false, hidden: true, align: "left"},
    	{name: "idEquipoComponente",width: 30, sortable: false, hidden: true, align: "left"},
    	{name: "numeroIndice",width: 50, sortable: false, hidden: false, align: "center", formatter:"indice"},
    	{name: "tipoEquipo",width: 328, sortable: false, hidden: false,align: "left"},
    	{name: "descripcionEquipo",width: 328, sortable: false, hidden: false,align: "left"},
    	{name: "componenteTanque",width: 328, sortable: false, hidden: false,align: "left"}
        
     ];
        
    grid.jqGrid({
        data: dataEquipos,
        datatype: "local",
        hidegrid: false,
        //rowNum: global.rowNumPrinc,
        rowNum: 10,
        pager: "#paginacionEquiposRPH",
        emptyrecords: "No se encontraron resultados",
        recordtext: "{0} - {1}",
        loadtext: "Cargando",
        colNames: nombres,
        colModel: columnas,
        height: "auto",
        viewrecords: true,
        //caption: "STE a Inspeccionar",
        jsonReader: {
            root: "dataEquipos",
            page: "pagina",
            total: "total",
            records: "registros",
            repeatitems: false
        },
        onSelectRow: function(rowid, status) {
            grid.resetSelection();
        },
        loadError: function(jqXHR) {
            errorAjax(jqXHR);
        }
    });
    
  //Conteo de filas
    jQuery.extend($.fn.fmatter, {
    	indice: function(cellvalue, options, rowdata) {
          var n = $("#gridContenedorEquiposRPH tr").index() + 1;
          return n;
        }
    });
    
    //Botones Links
    jQuery.extend($.fn.fmatter, {
    	OpcionEquipoRPH: function(cellvalue, options, rowdata) {
    		
    		if($('#AvisoEvento').val()=="CONSULTA"){
    			
    			return "<img src=\"" + baseURL + "/../images/cancel2.png\" style=\"cursor: pointer;\" title=\"SOLO LECTURA\"/>"
    			
    		}else{
    			
        		return "<img src=\"" + baseURL + "/../images/eliminar.gif\" class='EliminarEquipoRPH' id='"+ rowdata.idResultadoPruebaEquipoComp +"%"+ rowdata.idEquipoComponente +"' style=\"cursor: pointer;\" title=\"Eliminar\"/>"
        		
        	}
        }
    });
	
}

function listarDocumentosLocal(flg_load) {
    
    if (flg_load === undefined) {
        flg_load = 1;
    }
    
    $("#gridContenedorDocumentosRPH").html("");
    
    var grid = $("<table>", {
        "id": "gridDocumentosRPH"
    });
    
    var pager = $("<div>", {
        "id": "paginacionDocumentosRPH"
    });
    
    $("#gridContenedorDocumentosRPH").append(grid).append(pager);
    
    var nombres = ['','','','DOCUMENTO', '', 'ARCHIVO'];
    var columnas = [
        {name: "idResultadoPruebaDocumento", sortable: false, hidden: true, align: "center"},
        {name: "idDocumentoAdjunto", sortable: false, hidden: true, align: "center"},
        {name: "idResultadoPruebaReprueba", sortable: false, hidden: true, align: "center"},
        {name: "nombreDocumento", width: 985, sortable: false, hidden: false, align: "left"},
        {name: "archivoAdjunto", sortable: false, hidden: true, align: "center"},
        {name: "archivo",width: 80, sortable: false, hidden: false,align: "center", formatter:"ArchivoRPH"}
    ]; 
 
    grid.jqGrid({
        
    	data: dataDocumentAdj,
    	datatype: "local",
        hidegrid: false,
        rowNum: 10,
        pager: "#paginacionDocumentosRPH",
        emptyrecords: "No se encontraron resultados",
        recordtext: "{0} - {1}",
        loadtext: "Cargando",
        colNames: nombres,
        colModel: columnas,
        height: "auto",
        viewrecords: true,
        //caption: "Listado de Documentos",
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
        /*onCellSelect: function (cellcontent) {
            var rowData = $(this).jqGrid("getRowData", cellcontent);
            nombreEmpresa = rowData.razonSocial;
        },*/
        loadError: function(jqXHR) {
            errorAjax(jqXHR);
        }
    });
    jQuery.extend($.fn.fmatter, {
    	OpcionDocRPH: function(cellvalue, options, rowdata) {
    		
    		if($('#AvisoEvento').val()=="CONSULTA"){
    			
    			return "<img src=\"" + baseURL + "/../images/cancel2.png\" style=\"cursor: pointer;\" title=\"SOLO LECTURA\"/>"
    			
    		}else{
    			
        		return "<img src=\"" + baseURL + "/../images/eliminar.gif\" class='EliminarDocumentosRPH' id='"+ rowdata.idResultadoPruebaDocumento +"%"+ rowdata.idDocumentoAdjunto +"' style=\"cursor: pointer;\" title=\"Eliminar\"/>"
        		
        	}
        }
    });
    
    jQuery.extend($.fn.fmatter, {
    	ArchivoRPH: function(cellvalue, options, rowdata) {
    		
    		return "<img src=\"" + baseURL + "/../images/file_doc.png\" class='DescargarDocumentosResultadoPH' id='"+ rowdata.nombreDocumento +"%"+ rowdata.archivoAdjunto +"' style=\"cursor: pointer;\" title=\"Descargar\"/>"
        		
        }
    });
}

//-------------------------------------------- OPCION CONSULTAR -----------------------------------------------------

function TraerDatosConsultaResPH(idResultadoPruebaReprueba,idEmpresaAcreditada,idCompartimiento,numeroCompartimiento,numeroTanque,fInicio,resultadoPrueba,idUnidSupervTanque,estado,empresaAcreditada){
	avisoEst = estado
	$('#AvisoEvento').val("CONSULTA");
	$('#idUnidadSupervisada').val(idUnidSupervTanque);
	$('#idResultadoPR').val(idResultadoPruebaReprueba);
	$('#EmpAcredRPH').val(idEmpresaAcreditada);
	$('#titulo_empresa').text('Empresa que realizó la Prueba de Hermeticidad:    '+empresaAcreditada);
	$('#Compart').val(idCompartimiento);
	$('#txtFechaInicioRPH').val(fInicio);
	llenarDatosFrmResultado();
	//Bloquear items
	$('#txtFechaInicioRPH').attr('disabled','disabled');
	$('#txtHoraInicioRPH').attr('disabled','disabled');
	$('#txtMinutoInicioRPH').attr('disabled','disabled');
	$('#txtFechaFinRPH').attr('disabled','disabled');
	$('#txtHoraFinRPH').attr('disabled','disabled');
	$('#txtMinutoFinRPH').attr('disabled','disabled');
	$('#txtHoraInicioTime').attr('disabled','disabled');
	$('#txtHoraFinTime').attr('disabled','disabled');
	
	//---------------
	cargarArrayConsultarInspectores();
	//Bloquear items
	$('#cmbInspectorPH').attr('disabled','disabled');
	$('#btnAgregarInspector').attr('disabled','disabled');
	$('#btnAgregarInspector').attr('style','background-color:#60869a;');
	//---------------
	if(resultadoPrueba=='A'){
		$('#txtResultado').html("HERMETICO");
	}else{
		$('#txtResultado').html("NO HERMETICO");	
	}
	cargarOperador(idUnidSupervTanque);
	$('#titulo_panel').html("STE N° "+ numeroCompartimiento + " - TANQUE N° "+ numeroTanque);
	listarCompartimientoXResultado();
	cargarArrayConsultarDocumentos();
	//Bloquear items
	$('#btnGenerarCodigo').attr('disabled','disabled');
	$('#btnGenerarCodigo').attr('style','background-color:#60869a; width:140px;');
	$('#txtObservacion').attr('disabled','disabled');
	//--
	$('#uploadfile').attr('disabled','disabled');
 	$('#nombreArchivo').attr('disabled','disabled');
 	$('#nombreArchivo').attr('style','font:normal 12px "Calibri"; cursor:not-allowed; background-color:#EBEBE4; width:243px;');
 	$('#btnAgregarDocRPH').attr('disabled','disabled');
	$('#btnAgregarDocRPH').attr('style','background-color:#60869a; width:100px; margin: 0px 0px 0px 255px; height:25px;');
	//---------------
	
	cargarArrayConsultarEquipoComponente(idResultadoPruebaReprueba)
	//Bloquear items
	$('#cmbTipoEquipoPH').attr('disabled','disabled');
	$('#cmbEquipoPH').attr('disabled','disabled');
	$('#cmbComponentePH').attr('disabled','disabled');
	$('#btnAgregarEquipoRPH').attr('disabled','disabled');
	$('#btnAgregarEquipoRPH').attr('style','background-color:#60869a; width:100px;');
	//--
	$('#btnGuardarRPH').hide();
	$('#btnFinRegistroRPH').hide();
	//---------------
}

//-----  ----------
function traerGenerarCodigo(){
	
	var Finicio = "";
	var Ffin = "";

    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/consultarResultadoPruebaReprueba",
        type:'post',
        async:false,
        data:{
        	idResultadoPruebaReprueba: $('#idResultadoPR').val()
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            
            $.each(data.filas, function( index, value ) {
            	
            	$('#txtNumeroCertificado').html(value.numeroCertificado);
            	$('#txtNumeroInforme').html(value.numeroInforme);
            	
            });
            
            /*if($('#txtNumeroCertificado').text()!== ""){
    			$('#btnGenerarCodigo').attr('disabled','disabled');
    			$('#btnGenerarCodigo').attr('style','background-color:#60869a; width:140px;');
    		}*/
                        
        },
        error:errorAjax
    });
}

//----- LLENAR DATOS DEL FORMULARIO RESULTADO ----------
function llenarDatosFrmResultado() {
	
	var Finicio = "";
	var Ffin = "";
	var Hinicio = "";
	var Hfin = "";

    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/consultarResultadoPruebaReprueba",
        type:'post',
        async:false,
        data:{
        	idResultadoPruebaReprueba: $('#idResultadoPR').val()
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            
            $.each(data.filas, function( index, value ) {
            	
            	Finicio = convertirFecha(value.fechaInicio);
            	Ffin = convertirFecha(value.fechaFin);
            	
            	Hinicio = value.horaInicio;
            	Hfin = value.horaFin;
            	
            	var HI = Hinicio.split(':');
            	var HF = Hfin.split(':');
            	
            	$('#txtFechaInicioRPH').val(Finicio);
				$('#txtFechaFinRPH').val(Ffin);
				
				if($('#modoVerResultado').val()=="modo_ver_resultado"){
//					$('#txtHoraInicioRPH').val(Hinicio);
//					$('#txtHoraFinRPH').val(Hfin);
				}else{
//					$('#txtHoraInicioRPH').val(HI[0]);
//					$('#txtMinutoInicioRPH').val(HI[1]);
//					
//					$('#txtHoraFinRPH').val(HF[0]);
//					$('#txtMinutoFinRPH').val(HF[1]);
					
					$('#txtHoraInicioTime').val(Hinicio);
					$('#txtHoraFinTime').val(Hfin);
				}
            	
            	$('#txtObservacion').val(value.observacion);
            	$('#txtNumeroCertificado').html(value.numeroCertificado);
            	$('#txtNumeroInforme').html(value.numeroInforme);
            	
                RC  =  value.flagResultadoCompartimiento;
                RT  =  value.flagResutadoTuberia;
                resFinal  =  value.flagResultadoFinal;
            	
            });
                        
        },
        error:errorAjax
    });
}

//----- CONSULTAR - CARGAR CONTENEDOR INSPECTORES ----------
function cargarArrayConsultarInspectores() {

    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/consultarResultadoPersonal",
        type:'post',
        async:false,
        data:{
        	idResultadoPruebaReprueba: $('#idResultadoPR').val()
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            //array
            $.each(data.filas, function( index, value ) {
            	
            	var idResultadoPruebaPersonal = value.idResultadoPruebaPersonal;
            	var idSedePersonalAutorizado = value.idSedePersonalAutorizado;
            	var tipoDocumento = value.tipoDocumento;
            	var numeroDocumento = value.numeroDocumento;
            	var nombre = value.nombre;
            	var apellidoPaterno = value.apellidoPaterno;
            	var apellidoMaterno = value.apellidoMaterno;
            	
            	var objeto = {};
            	
            	objeto['idResultadoPruebaPersonal'] = idResultadoPruebaPersonal;
            	objeto['idSedePersonalAutorizado'] = idSedePersonalAutorizado;
            	objeto['tipoDocumento'] = tipoDocumento;
            	objeto['numeroDocumento'] = numeroDocumento;
            	objeto['nombre'] = nombre;
            	objeto['apellidoPaterno'] = apellidoPaterno;
            	objeto['apellidoMaterno'] = apellidoMaterno;
            	
            	dataInspectores.push(objeto);
            	//arrayIdInspectores.push(idSedePersonalAutorizado);
            	listarInspectorXResultado();
            	
            });
                        
        },
        error:errorAjax
    });
}

//----- CONSULTAR - CARGAR CONTENEDOR DOCUMENTOS ----------
function  cargarArrayConsultarDocumentos(){

    $.ajax({
        url: baseURL + "pages/resultadosPruebasHermeticidad/listarDocumentosArray",
        type:'post',
        async:false,
        data:{
          idResultadoPruebaReprueba : $('#idResultadoPR').val()
        },
        beforeSend:muestraLoading,
        success:function(data){
            ocultaLoading();
            $.each(data.filas, function( index, value ) {

            	 idResultadoPruebaDocumento = value.idResultadoPruebaDocumento;
                 idResultadoPruebaReprueba = value.idResultadoPruebaReprueba;
            	 idDocumentoAdjunto = value.idDocumentoAdjunto;
                 nombreDocumento = value.nombreDocumento;
                 archivoAdjuntoM = value.archivoAdjunto;

              	 var objeto = {};
              	 
              	 objeto['idResultadoPruebaDocumento'] = idResultadoPruebaDocumento;
              	 objeto['idResultadoPruebaReprueba'] = idResultadoPruebaReprueba;
                 objeto['idDocumentoAdjunto'] = idDocumentoAdjunto;
                 objeto['nombreDocumento'] = nombreDocumento ;
                 objeto['archivoAdjunto'] = archivoAdjuntoM ;

                 dataDocumentAdj.push(objeto);
                 listarDocumentosLocal();

           });
        },
        error:errorAjax
    }); 
}

//----- CONSULTAR - CARGAR CONTENEDOR EQUIPO COMPONENTE ----------
function cargarArrayConsultarEquipoComponente(idResultadoPruebaReprueba) {

    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/consultarResultadoEquipoComp",
        type:'post',
        async:false,
        data:{
        	idResultadoPruebaReprueba: idResultadoPruebaReprueba
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            //array
            $.each(data.filas, function( index, value ) {
            	
            	var idResultadoPruebaEquipoComp = value.idResultadoPruebaEquipoComp
            	var idEquipoComponente = value.idEquipoComponente;
            	var tipoEquipo = value.tipoEquipo;
            	var descripcionEquipo = value.descripcionEquipo;
            	var componenteTanque = value.componenteTanque;
            	
            	var objeto = {};
            	
            	objeto['idResultadoPruebaEquipoComp'] = idResultadoPruebaEquipoComp;
            	objeto['idEquipoComponente'] = idEquipoComponente;
            	objeto['tipoEquipo'] = tipoEquipo;
            	objeto['descripcionEquipo'] = descripcionEquipo;
            	objeto['componenteTanque'] = componenteTanque;
            	
            	dataEquipos.push(objeto);
            	//arrayIdEquipos.push(idEquipoComponente);
            	listarEquipoXResultado();
            	
            });
                        
        },
        error:errorAjax
    });
}

//--------- nuevo para el correlativo--------------

//----- ENCONTRAR UNIDAD SUPERVISADA ----------
function encontrarUnidadSupervisada() {

    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/encontrarUnidadSupervisada",
        type:'post',
        async:false,
        data:{
            idUnidadSupervisada :$('#idUnidadSupervisada').val()
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            
            $.each(data.filas, function( index, value ) {
            	$("#CodOsinergminUS").val(value.codigoOsinergminUnidadSupervisada);
            });
            
        },
        error:errorAjax
    });
}

//----- ENCONTRAR ULTIMO RESULTADO CON CERTIFICADO ----------
function encontrarUltResCertificadoPH() {

    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/encontrarUltimoResultadoPH",
        type:'post',
        async:false,
        data:{
        	//numeroCompartimiento : $('#numCompartimiento').val(),
        	numeroCompartimiento : '987654321',
            resultadoPrueba :'A',
            tipoPrueba: 'PRUEBA DE HERMETICIDAD',
            idUnidSupervTanque: $('#idUnidadSupervisada').val(),
        	idUnidadSupervisadaGLP: '0'
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            
            if(data.filas!="[object Object]"){
            	Ncertificado = "CERTIFICADO 0-0-"+anioActual;
            	
            }else{
            
	            $.each(data.filas, function( index, value ) {
	            	Ncertificado = value.numeroCertificado;
	            });
            }
        },
        error:errorAjax
    });
}

//----- ENCONTRAR ULTIMO RESULTADO CON INFORME ----------
function encontrarUltResInformePH() {

    $.ajax({
        url:baseURL + "pages/resultadosPruebasHermeticidad/encontrarUltimoResultadoPH",
        type:'post',
        async:false,
        data:{
        	//numeroTanque : $('#numTanque').val(),
        	numeroTanque : '987654321',
            tipoPrueba: 'PRUEBA DE HERMETICIDAD',
            idUnidSupervTanque: $('#idUnidadSupervisada').val(),
        	idUnidadSupervisadaGLP: '0'
        },
        beforeSend:muestraLoading,
        success:function(data){
        	
            ocultaLoading();
            
            if(data.filas!="[object Object]"){
            	Ninforme = "INFORME 0-0-"+anioActual;
            	
            }else{
            
	            $.each(data.filas, function( index, value ) {
	            	Ninforme = value.numeroInforme;
	            });
            }
        },
        error:errorAjax
    });
}

//CORRELATIVO
function GenerarCodigoCorrelativo(){
	
	//Encontrar ultimo n° certificado
	encontrarUltResCertificadoPH();
	
	var numeroC = Ncertificado.split('-');
	var numC = numeroC[1];
	var numAC = numeroC[2];
	
	var NumCertCorrelativo = parseInt(numC);
	
	if(numAC == anioActual){
		NumCertCorrelativo = NumCertCorrelativo + 1;
	}else{
		NumCertCorrelativo = 1;
	}
	
	//Encontrar ultimo n° informe
	encontrarUltResInformePH();
	
	var numeroI = Ninforme.split('-');
	var numI = numeroI[1];
	var numAI = numeroI[2];
	
	var NumInfoCorrelativo = parseInt(numI);
	
	if(numAI == anioActual){
		//Incrementar Correlativo
		NumInfoCorrelativo = NumInfoCorrelativo + 1;
	}else{
		NumInfoCorrelativo = 1;
	}
	
	
	//$('#txtNumeroCertificado').html("CERTIFICADO "+$("#CodOsinergminUS").val()+"-"+NumCertCorrelativo+"-"+anioActual);
	//$('#txtNumeroInforme').html("INFORME "+$("#CodOsinergminUS").val()+"-"+NumInfoCorrelativo+"-"+anioActual);
	
	//Si es Nuevo Registro
	if($('#estadoRegistro').val()=="NUEVO_REGISTRO"){
		if(resPrueba == "A"){
			$('#txtNumeroCertificado').html("CERTIFICADO "+$("#CodOsinergminUS").val()+"-"+NumCertCorrelativo+"-"+anioActual);
			$('#txtNumeroInforme').html("INFORME "+$("#CodOsinergminUS").val()+"-"+NumInfoCorrelativo+"-"+anioActual);
		}else{
			if(resPrueba == "N"){
				$('#txtNumeroInforme').html("INFORME "+$("#CodOsinergminUS").val()+"-"+NumInfoCorrelativo+"-"+anioActual);
			}
		}
	}
	
	//Si está en Registro
	if($('#estadoRegistro').val()=="EN_REGISTRO"){
		if(resPrueba == "A"){
			traerGenerarCodigo();
			if($('#txtNumeroCertificado').text()!="" && $('#txtNumeroInforme').text()!=""){
				
			}else{
				if($('#txtNumeroInforme').text()!=""){
					$('#txtNumeroCertificado').html("CERTIFICADO "+$("#CodOsinergminUS").val()+"-"+NumCertCorrelativo+"-"+anioActual);
				}else{
					if($('#txtNumeroCertificado').text()=="" && $('#txtNumeroInforme').text()==""){
						$('#txtNumeroCertificado').html("CERTIFICADO "+$("#CodOsinergminUS").val()+"-"+NumCertCorrelativo+"-"+anioActual);
						$('#txtNumeroInforme').html("INFORME "+$("#CodOsinergminUS").val()+"-"+NumInfoCorrelativo+"-"+anioActual);
					}
				}
			}
		}else{
			if(resPrueba == "N"){
				traerGenerarCodigo();
				if($('#txtNumeroCertificado').text()!="" && $('#txtNumeroInforme').text()!=""){
					$('#txtNumeroCertificado').html("");
				}else{
					if($('#txtNumeroInforme').text()!=""){
						
					}else{
						if($('#txtNumeroCertificado').text()=="" && $('#txtNumeroInforme').text()==""){
							$('#txtNumeroInforme').html("INFORME "+$("#CodOsinergminUS").val()+"-"+NumInfoCorrelativo+"-"+anioActual);
						}
					}
				}
			}
		}
	}
	
}