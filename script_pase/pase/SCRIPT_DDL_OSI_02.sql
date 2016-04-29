
-- Inicio de Script
----------------------------------------------------------------------------------------------------------
-- SCRIPT DE CREACIÓN DE CAMPOS PARA LA TABLA PGH_DETALLE_ISLA
----------------------------------------------------------------------------------------------------------
alter table  PGH_DETALLE_ISLA add NUMERO NUMBER(10);
alter table  PGH_DETALLE_ISLA add LADOS_ATENCION NUMBER(2);
alter table  PGH_DETALLE_ISLA add TIPO_DESPACHO NUMBER(10);

----------------------------------------------------------------------------------------------------------
-- Create/Recreate primary, unique and foreign key constraints 
----------------------------------------------------------------------------------------------------------
alter table  PGH_DETALLE_ISLA
  add constraint MDI_MAES_DETA_FK foreign key (TIPO_DESPACHO)
  references  MDI_MAESTRO_COLUMNA (ID_MAESTRO_COLUMNA) on delete set null;

----------------------------------------------------------------------------------------------------------
-- Add comments to the columns 
----------------------------------------------------------------------------------------------------------
comment on column  PGH_DETALLE_ISLA.NUMERO         is 'Número de máquina por isla';
comment on column  PGH_DETALLE_ISLA.LADOS_ATENCION is 'Indicador de uso uno o dos lados de la máquina, sus valores son: 1/2';
comment on column  PGH_DETALLE_ISLA.TIPO_DESPACHO  is 'Surtidor/dispensador.  Foránea de la tabla PGH_MAESTRO_ COLUMNA';



----------------------------------------------------------------------------------------------------------
-- SCRIPT DE CREACIÓN DE CAMPOS PARA LA TABLA PGH_EMPRESA_BANDERA
----------------------------------------------------------------------------------------------------------
alter table  PGH_EMPRESA_BANDERA add ID_UNIDAD_SUPERVISADA NUMBER(10);
alter table  PGH_EMPRESA_BANDERA add ID_EMPRESA_SUPERVISADA NUMBER(10);

----------------------------------------------------------------------------------------------------------
-- Create/Recreate primary, unique and foreign key constraints 
----------------------------------------------------------------------------------------------------------
alter table  PGH_EMPRESA_BANDERA 
  add constraint MDI_UNID_SUPE_EMPR_FK foreign key (ID_UNIDAD_SUPERVISADA)
  references  MDI_UNIDAD_SUPERVISADA (ID_UNIDAD_SUPERVISADA) on delete set null;
  
alter table  PGH_EMPRESA_BANDERA
  add constraint MDI_EMPRESA_SUPE_EMPR_FK foreign key (ID_EMPRESA_SUPERVISADA)
  references  MDI_EMPRESA_SUPERVISADA (ID_EMPRESA_SUPERVISADA) on delete set null;

----------------------------------------------------------------------------------------------------------
-- Add comments to the columns 
----------------------------------------------------------------------------------------------------------
comment on column  PGH_EMPRESA_BANDERA.ID_UNIDAD_SUPERVISADA  is 'Referencia a la Unidad Supervisada.  Foránea de la tabla MDI_UNIDAD_SUPERVISADA';
comment on column  PGH_EMPRESA_BANDERA.ID_EMPRESA_SUPERVISADA is 'Referencia a la empresa.  Foránea de la tabla MDI_EMPRESA_SUPERVISADA';



----------------------------------------------------------------------------------------------------------
-- SCRIPT DE CREACIÓN DE CAMPOS PARA LA TABLA PGH_ISLA
----------------------------------------------------------------------------------------------------------
alter table  PGH_ISLA add NUMERO NUMBER;
alter table  PGH_ISLA add CANTIDAD NUMBER;

----------------------------------------------------------------------------------------------------------
-- Add comments to the columns 
----------------------------------------------------------------------------------------------------------
comment on column  PGH_ISLA.NUMERO   is 'Número de isla';
comment on column  PGH_ISLA.CANTIDAD is 'Número de máquina por isla (surtidores, dispensadores)';



----------------------------------------------------------------------------------------------------------
-- SCRIPT DE CREACIÓN DE CAMPOS PARA LA TABLA PGH_ALMACENAMIENTO
----------------------------------------------------------------------------------------------------------
-- Elimina columna tipo char(1)
 alter table  PGH_ALMACENAMIENTO  drop column ANIO_FABRICACION;

-- Adiciona columna tipo number(4) 
alter table  PGH_ALMACENAMIENTO add ANIO_FABRICACION number(4);

----------------------------------------------------------------------------------------------------------
-- Add comments to the columns 
----------------------------------------------------------------------------------------------------------
comment on column  PGH_ALMACENAMIENTO.ANIO_FABRICACION is 'Indicador de año de fabricación';

-- Fin de Script

