<jsp:include page ="/WEB-INF/templates/osinergmin/css.jspf"/>
<jsp:include page ="/WEB-INF/templates/osinergmin/js.jspf"/>

<script type="text/javascript" src="/siguoweb/javascript/app/Osinergmin.js"></script>
<script type="text/javascript" src="/siguoweb/javascript/app/Osinergmin.ui.utils.js"></script>
<script type="text/javascript" src="/siguoweb/javascript/app/Osinergmin.ui.validations.js"></script>
<script type="text/javascript" src="/siguoweb/javascript/app/Osinergmin.browser.js"></script>
<script type="text/javascript" src="/siguoweb/javascript/app/Osinergmin.loading.js"></script>

<script type="text/javascript">
    $(document).ready(function() {
        $('#logo').click(function() {
            window.location = Osinergmin.contextPath;
        });
    });
</script>