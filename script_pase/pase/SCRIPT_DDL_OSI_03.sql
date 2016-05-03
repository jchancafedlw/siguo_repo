
-- Inicio de Script
----------------------------------------------------------------------------------------------------------
-- CREACION DE SEQUENCES
----------------------------------------------------------------------------------------------------------

create sequence  PGH_CONFIGURACION_SEQ
minvalue 1
maxvalue 9999999999999999999999999999
start with 1
increment by 1
nocache;


create sequence  PGH_MARCA_SEQ
minvalue 1
maxvalue 9999999999999999999999999999
start with 1
increment by 1
nocache;


create sequence  PGH_MODULO_SEQ
minvalue 1
maxvalue 9999999999999999999999999999
start with 1
increment by 1
nocache;

 
create sequence  AUD_COMPARTIMIENTO_SEQ
minvalue 1
maxvalue 9999999999999999999999999999
start with 1
increment by 1
nocache;


create sequence  AUD_PRODUCTO_X_UNIDAD_SUP_SEQ
minvalue 1
maxvalue 9999999999999999999999999999
start with 1
increment by 1
nocache;


create sequence  PGH_EMPRESA_BANDERA_SEQ
minvalue 1
maxvalue 9999999999999999999999999999
start with 1
increment by 1
cache 20;


create sequence  AUD_TRAZABILIDAD_SEQ
minvalue 1
maxvalue 9999999999999999999999999999
start with 1
increment by 1
nocache;


create sequence  PGH_DOCU_UNIDAD_SUP_SEQ
minvalue 1
maxvalue 9999999999999999999999999999
start with 16
increment by 1
nocache;


create sequence  PGH_DETALLE_UNIDAD_SUP_SEQ
minvalue 1
maxvalue 9999999999999999999999999999
start with 1
increment by 1
nocache;


create sequence  MDI_REGISTRO_SUSP_HAB_SEQ
minvalue 1
maxvalue 9999999999999999999999999999
start with 1
increment by 1
nocache;

create sequence PGH_ACTIVIDAD_CONFI_SEQ
minvalue 1
maxvalue 9999999999999999999999999999
start with 1
increment by 1
nocache;

-- Fin de Script


