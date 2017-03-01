alter table pgh_certificado_tanque ADD ESPESOR_TAPA_ACTUAL NUMBER(10,2);
alter table pgh_certificado_tanque ADD ESPESOR_CUERPO_ACTUAL NUMBER(10,2);

COMMENT ON COLUMN pgh_certificado_tanque.ESPESOR_TAPA_ACTUAL  IS 'Espesor de la tapa actual';
COMMENT ON COLUMN pgh_certificado_tanque.ESPESOR_CUERPO_ACTUAL  IS 'Espesor de cuerpo actual';

alter table pgh_bomba_incendio ADD MARCA_BOMBA VARCHAR(255);
alter table pgh_bomba_incendio ADD CERTIFICACION_BOMBA VARCHAR(255);
alter table pgh_bomba_incendio ADD MARCA_MOTOR VARCHAR(255);
alter table pgh_bomba_incendio ADD CERTIFICACION_MOTOR VARCHAR(255);

COMMENT ON COLUMN pgh_bomba_incendio.MARCA_BOMBA  IS 'Descripcion de la marca de la bomba contra incendio';
COMMENT ON COLUMN pgh_bomba_incendio.CERTIFICACION_BOMBA  IS 'Certificacion de la bomba contra incendio';
COMMENT ON COLUMN pgh_bomba_incendio.MARCA_MOTOR  IS 'Descripcion de la marca del motor';
COMMENT ON COLUMN pgh_bomba_incendio.CERTIFICACION_MOTOR  IS 'Descripcion de la certificacion del motor';


alter table PGH_ASPERSOR ADD MODELO VARCHAR(255);
alter table PGH_ASPERSOR ADD ANGULO_DESCARGA NUMBER(3);

COMMENT ON COLUMN PGH_ASPERSOR.MODELO  IS 'Descripcion del modelo del aspersor';
COMMENT ON COLUMN PGH_ASPERSOR.ANGULO_DESCARGA  IS 'Indicador del angulo de descarga del aspersor';