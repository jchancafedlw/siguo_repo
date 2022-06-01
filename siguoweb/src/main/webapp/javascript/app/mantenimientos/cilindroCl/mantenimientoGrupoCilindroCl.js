var capacidadMaximaCilindroCl = null;
var mantenimientoGrupoCilindroCl = {
    validaGuardarGrupoMantenimiento: function(accion) {
    	$("#capacidad").removeClass("error");
        var validar = $('#formMantenimientoGrupoCilindroCl').validateAllForm("#validaMsjMantenimientoGrupoCilindroCl");
        var capacidadCilindro = new Number($('#capacidad').val());
        var capacidadTotalMaxima =  new Number(capacidadMaximaCilindroCl);
        var pregunta = "";
        switch (accion) {
            case constant.accion.insertar:
                pregunta = constant.preguntaConfirmacion.save;
                break;
            case constant.accion.modificar:
                pregunta = constant.preguntaConfirmacion.edit;
                break;
        }
        if (validar) {
        	if (capacidadCilindro <= capacidadTotalMaxima){
        		confirmer.open(pregunta,"mantenimientoGrupoCilindroCl.guardarMantenimiento('"+accion+"')");
        	}else{
        		$("#capacidad").addClass("error");
        		mensajeGrowl("error", 'La capacidad del cilindro no debe ser mayor que: '+capacidadMaximaCilindroCl, "");
        	}
        }
    },
    guardarMantenimiento: function (accion) {
        var data = {
            accion: accion,
            idGrupoCilindroCl: $("#idGrupoCilindroClSel").val(),
            'idUnidadSupervisada.idUnidadSupervisada': $("#IdUnidadSupervisada").val(),
            capacidad: $("#capacidad").val(),
            cantidad: $("#cantidad").val(),
            'idProducto.idProducto': $("#hidIdProducto").val()
        }

        $.ajax({
            url:baseURL + "pages/grupoCilindroCl/guardarMantenimientoGrupoCilindroCl",
            type:'post',
            async:false,
            dataType:'json',
            data: data,
            beforeSend:muestraLoading,
            success:function(data){
                ocultaLoading();
                if(data.resultado=="SUCCESS"){
                    mensajeGrowl("success", data.mensaje, "");
                    $("#dialogMantenimientoCilindroCl").dialog("destroy");
                    cilindroCl.grid("CilindroCl");
                }else{
                    mensajeGrowl("error", data.mensaje, "");
                }
            },
            error:errorAjax
        });
    }
};

$(function(){
    
    $('#btnGuardarMantenimiento').click(function(){
    	mantenimientoGrupoCilindroCl.validaGuardarGrupoMantenimiento(constant.accion.insertar);
    });
    $('#btnEditarMantenimiento').click(function(){
    	mantenimientoGrupoCilindroCl.validaGuardarGrupoMantenimiento(constant.accion.modificar);
    });
    $('#btnCerrarMantenimiento').click(function(){
        $('#dialogMantenimientoCilindroCl').dialog('destroy');
        // Remover bootstrap.min.css cargado en los dialogs para evitar conflictos con general.css
        $("link[href*='bootstrap.min.css']").remove();
    });
    
	$('#txtNombreProducto').autocomplete({
		source: function(request, response){
			$('#hidIdProducto').val('');
			$.ajax({
				url: baseURL + 'pages/grupoCilindroCl/productoJSON?term=' + encodeURIComponent(request.term)+'&idUnidad='+encodeURIComponent($("#IdUnidadSupervisada").val()),
				dataType: "json",
				success: function(data){
					$('#txtNombreProducto').removeClass('ui-autocomplete-loading');
					if(data && data.length && data.length > 0){
						response($.map(data, function(item){
							return {
								label: item.label,
								value: $('<div>').html(item.value).text(),
    							option: $('<div>').html(item.label).text()
							};
						}));
					}else{
						$('#txtNombreProducto').autocomplete('close');
					}
				}
			});
		},
		minLength: 3,
		focus: function(event, ui){
			event.preventDefault();
			$('#txtNombreProducto').val(ui.item.option);
		},
		select: function(event, ui){
			event.preventDefault();
			$('#hidIdProducto').val(ui.item.value);
			$('#txtNombreProducto').val(ui.item.option);
			$('#txtNombreProducto-shadow').val(ui.item.option);
		},
		open: function(){
			$(this).removeClass('ui-corner-all').addClass('ui-corner-top');
		},
		close: function(){
			$(this).removeClass('ui-corner-top').addClass('ui-corner-all');
		}
	}).data('ui-autocomplete')._renderItem = function(ul, item){
		return $('<li></li>')
			.data('ui-autocomplete-item', item)
			.append('<a>' + item.label + '</a>')
			.appendTo(ul);
	};
	
	$("#txtNombreProducto").blur(function(){
		if($("#hidIdProducto").val() == '' || $("#hidIdProducto").val() == null){
			$("#txtNombreProducto").val('');
		}
	});
	
	
    $('#cantidad').numeric({decimal: false, negative : false, max : 999});
    
    $("#cantidad").on("keypress keyup blur",function (event) {    
        $(this).val($(this).val().replace(/[^\d].+/, ""));
         if ((event.which < 48 || event.which > 57)) {
             event.preventDefault();
         }
    });
    
    $("#capacidad").on("keypress keyup blur",function (event) {
    	$(this).val($(this).val().replace(/[^0-9\.]/g,''));
    	if ((event.which < 48 || event.which > 57)) {
            event.preventDefault();
        }
    });
    
	$.ajax({
	      url: baseURL + "pages/grupoCilindroCl/obtenerCapacidadMaximaCilindroCl",
	      type: 'POST',
	      async: false,
	      success: function (data) {
	    	  if(data != null && data != ''){
	    		  capacidadMaximaCilindroCl = data;
	    	  }else{
	    		  mensajeGrowl("error", "No se pudo obtener la capacidad maxima de cilindro CL", "");
	    	  }
	      },
	      error:function (data){
	    	  mensajeGrowl("error", "su sesi&#243;n ha expirado", "");
	      }
	}); 
	
    confirmer.start();
});