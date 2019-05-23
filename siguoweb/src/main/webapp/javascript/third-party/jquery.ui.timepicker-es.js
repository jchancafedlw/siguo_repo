/* Inicialización en español para la extensión 'UI date time picker' para jQuery. */
jQuery(function($){
	$.timepicker.regional['es'] = {
			currentText: 'Ahora',
			closeText: 'Cerrar',
			amNames: ['AM', 'A'],
			pmNames: ['PM', 'P'],
			timeFormat: 'hh:mm:ss TT',
			timeSuffix: '',
			timeOnlyTitle: 'Colocar hora',
			timeText: 'Hora',
			hourText: 'Horas',
			minuteText: 'Minutos',
			secondText: 'Segundos',
			millisecText: 'Milisegundos',
			microsecText: 'Microsegundos',
			timezoneText: 'Zona Horaria',
			isRTL: false};
	$.timepicker.setDefaults($.timepicker.regional['es']);
});