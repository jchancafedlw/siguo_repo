$(window).load(function() {
	var div = $(".scrollPanel");
	var altura=$(window).height()-$("#header").height()-70;
	div.height(altura);
});
$(window).resize(function() {
	var div = $(".scrollPanel");
	var altura=$(window).height()-$("#header").height()-70;
	div.height(altura);
});
$(function(){
	$('#btnOpciones').puibutton({
        icon: 'ui-icon-triangle-1-s'
    });
	$('#ulOpciones').puitieredmenu({
        popup: true,
        trigger: $('#btnOpciones')
    });
	$('#aSalir').click(function(){
		alert('salir');
	});
	$('#menubar').puimenubar();
	$('.scrollPanel').puipanel();
});