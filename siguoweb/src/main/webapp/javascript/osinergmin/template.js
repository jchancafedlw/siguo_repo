$(function() {
	$('.search, .edit').fancybox({
		helpers : {
			title : null
		}
	});
	$('#steps li').click(
			function() {
				$('#steps li').removeClass('active');
				$(this).addClass('active');
				$('#form_registro section.toggle').removeClass('active');
				$(
						'#form_registro section[data-step="'
								+ $(this).attr('data-step') + '"]').addClass(
						'active');
				$('body').scrollTop(
						$('#step_' + $(this).attr('data-step')).offset().top);
			});
	$('#form_registro section.toggle h2').click(
			function() {
				$('#form_registro section.toggle').removeClass('active');
				$(this).parent().addClass('active');
				$('#steps li').removeClass('active');
				$('li[data-step="' + $(this).parent().attr('data-step') + '"]')
						.addClass('active');
				$('body').scrollTop(
						$('#step_' + $(this).parent().attr('data-step'))
								.offset().top);
			});
	$('#form_registro .continue').click(
			function() {
				$('#form_registro section.toggle').removeClass('active');
				$(
						'#form_registro section[data-step="'
								+ $(this).attr('data-step') + '"]').addClass(
						'active');
				$('body').scrollTop(
						$('#step_' + $(this).attr('data-step')).offset().top);
			});
	$('#paso1_solicitante_anonimo')
			.click(
					function() {
						$('#paso1_solicitante_documento').prop('disabled',
								$(this).is(':checked') ? true : false);
						if ($(this).is(':checked')) {
							$(
									'.informacion_persona.solicitante, .edit.solicitante')
									.addClass('disabled');
							$('#paso1_solicitante_documento').val('');
							$('.informacion_persona.solicitante')
									.html(
											'Seleccione un usuario usando el cuadro de búsqueda.');
						} else
							$(
									'.informacion_persona.solicitante, .edit.solicitante')
									.removeClass('disabled');
					});
	$('.representante_ocultar').hide();
	$('#paso1_solicitante_representa')
			.click(
					function() {
						$('#paso1_representante_documento').prop('disabled',
								$(this).is(':checked') ? false : true);
						if ($(this).is(':checked')) {
							$(
									'.informacion_persona.representante, .edit.representante')
									.removeClass('disabled');
							$('.representante_ocultar').show();
						} else {
							$(
									'.informacion_persona.representante, .edit.representante')
									.addClass('disabled');
							$('.representante_ocultar').hide();
						}
					});
	$('#paso2_solicitud_asunto').change(
			function() {
				$('#opciones_tipo_1, #opciones_tipo_2, #opciones_tipo_3')
						.addClass('hidden');
				switch ($(this).val()) {
				case '0':
					break;
				case '1':
					$('#opciones_tipo_1').removeClass('hidden');
					break;
				case '2':
					$('#opciones_tipo_2').removeClass('hidden');
					break;
				case '3':
					$('#opciones_tipo_3').removeClass('hidden');
					break;
				}
			});
	var i = 0;
	$('#add_file')
			.click(
					function(e) {
						e.preventDefault();
						if ($('input[name="archivos[' + i + ']"]').val() != '') {
							var nombreArchivo = $(
									'input[name="archivos[' + i + ']"]').val()
									.replace(/C:\\fakepath\\/i, '');
							var extensionArchivo = nombreArchivo.split('.')
									.pop();
							if ($("#listaDocumentos span").filter(function() {
								return ($(this).text() === nombreArchivo)
							}).length == 0) {
								var row = $('<tr/>');
								row
										.html('<td><span>'
												+ nombreArchivo
												+ '</span></td><td>.'
												+ extensionArchivo
												+ '</td><td><a class="delete_file" href="javascript:void(0)">Eliminar</a></td></tr>');
								row.appendTo($('#listaDocumentos'));
								$('input[name="archivos[' + i + ']"]').hide()
										.appendTo(row.find('span').parent());
								i++;
								var input = $('<input type="file" name="archivos['
										+ i + ']">');
								$('#container_input').prepend(input);
								$('#file_name').val('');
								$('.delete_file').click(function() {
									$(this).parent().parent().remove();
								});
								$('input[name="archivos[' + i + ']"]')
										.change(
												function() {
													if ($(this).val() != '')
														$('#file_name')
																.val(
																		$(this)
																				.val()
																				.replace(
																						/C:\\fakepath\\/i,
																						''));
												});
							} else {
							}
						} else {
						}
					});
	$('input[name="archivos[' + i + ']"]').change(function() {
		if ($(this).val() != '')
			$('#file_name').val($(this).val().replace(/C:\\fakepath\\/i, ''));
	});
	$('#paso5_acepto').change(function() {
		if ($(this).is(':checked'))
			$('#step_6 input').removeClass('disabled').prop('disabled', false);
		else
			$('#step_6 input').addClass('disabled').prop('disabled', true);
	});
});

ncountAcordeon = 0;
function acordeon(){
	$accodeon = "<article>";
	$accodeon += "<div id=\"steps"+ncountAcordeon+"\" class=\"center\">";
	
	
}
