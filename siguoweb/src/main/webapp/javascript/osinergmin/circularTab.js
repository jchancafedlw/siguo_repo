/**
 * @param id -> id de la lista <ul> para los tabs
 */
$.fn.circularTab = function() {
	var id = this.attr("id");
	this.wrap("<div id='"+id+"_steps' class='center stepsClass'></div>");			
	$("li",this).each(function( index ) {		
		$(this).css("display","block");
		if(index==0){
			$(this).addClass("active");
		}					
		$(this).wrapInner( "<a href='javascript:void(0)'></a>");
		$idTabLink = id+"_item"+index;					
		$(this).attr("id",$idTabLink);		
		$panelTabClass=id+"_panelTabContainer";		
		$idTabPanel = $(this).attr('data-step');		
		$("#"+$idTabPanel).addClass($panelTabClass);							
		$(this).click(function() {
			$('#'+id+'_steps li').removeClass('active');
			$(this).addClass('active');
			var idPanel = $(this).attr('data-step');
			$("."+$panelTabClass).hide();
			$("#"+idPanel).show();					
		});					
	});
	//creando paneles
	$("."+$panelTabClass).each(function( index ) {
		if(index==0){
			$(this).css("display","block");
		}else{
			$(this).css("display","none");
		}
	});
	$('.'+$panelTabClass).puipanel();
};