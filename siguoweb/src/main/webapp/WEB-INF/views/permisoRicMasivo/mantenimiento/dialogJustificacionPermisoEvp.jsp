<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html>
<head>
    <script type="text/javascript" src="<c:url value="/javascript/app/permisoRicMasivo/mantenimiento/dialogJustificacionPermisoEvp.js" />" charset="utf-8"></script>
</head>
<body>
<form id="formInactivarPermiso">
    <div class="align-center">
        <div class="extra-padding-top">
        	<label id="lblJustificacion" style="font-weight: bold; position: absolute;top: 1em; left: 38px;">Justificación de anulación del permiso.</label>
        </div>
        <div class="extra-padding-top">
        	<textarea id="txtJustificacion" style="width: 300px; height: 50px;" rows="" cols=""></textarea>
        </div>
        <div class="extra-padding-top extra-padding-bottom">
            <input type="button" id="btnProcesarPermiso" name="btnProcesarPermiso" class="btn_a btn_small extra-margin-right" title="Inactivar" value="Inactivar" >
            <input type="button" id="btnCerrarDialogJustificacion" name="btnCerrarDialogJustificacion" class="btn_a btn_small" title="Cancelar" value="Cancelar">
        </div>
    </div>
    <input type="hidden" id="hidIdPermisoRicMasivo" value="${idPermisoRicMasivo}" />
    <input type="hidden" id="hidMetodo" value="${metodo}" />
    <input type="hidden" id="hidIdUnidadSupervisadaNuevo" value="${idUnidadSupervisada}" />
</form>
</body>
</html>
