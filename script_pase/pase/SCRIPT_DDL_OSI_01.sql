

-- Inicio de Script  
---------------------------------------------------------------------------
-- Create table : AUD_COMPARTIMIENTO             
---------------------------------------------------------------------------
CREATE TABLE  AUD_COMPARTIMIENTO
(
  ID_COMPARTIMIENTO      NUMBER(10) not null,
  ID_ALMACENAMIENTO      NUMBER(10) not null,
  POSICION               NUMBER(10),
  SISTEMA_REC_VAPORES    CHAR(2),
  NUMERO                 INTEGER,
  EXCLUSIVO              CHAR(2),
  CAPACIDAD              NUMBER,
  PRODUCTOS              VARCHAR2(38),
  ESTADO                 CHAR(1) default 1 not null,
  USUARIO_CREACION       VARCHAR2(38) not null,
  FECHA_CREACION         DATE not null,
  TERMINAL_CREACION      VARCHAR2(38) not null,
  USUARIO_ACTUALIZACION  VARCHAR2(38),
  FECHA_ACTUALIZACION    DATE,
  TERMINAL_ACTUALIZACION VARCHAR2(38)
  );

---------------------------------------------------------------------------  
-- Create/Recreate primary, unique and foreign key constraints 
---------------------------------------------------------------------------
CREATE UNIQUE INDEX AUD_COMPARTIMIENTO_IDX ON AUD_COMPARTIMIENTO (ID_COMPARTIMIENTO ASC);

ALTER TABLE  AUD_COMPARTIMIENTO
  ADD CONSTRAINT AUD_COMPARTIMIENTO_PK PRIMARY KEY (ID_COMPARTIMIENTO) ;  

  
---------------------------------------------------------------------------
-- Add comments to the columns 
--------------------------------------------------------------------------- 
COMMENT ON TABLE  AUD_COMPARTIMIENTO IS 'Tabla de Auditoria de Compartimiento.';

comment on column  AUD_COMPARTIMIENTO.ID_COMPARTIMIENTO      is 'Identificador del registro en la entidad / tabla.  Secuencia: PGH_COMPARTIMIENTO_SEQ';
comment on column  AUD_COMPARTIMIENTO.ID_ALMACENAMIENTO      is 'Referencia al almacenamiento al almacenamiento que pertenece.  Foránea de la tabla PGH_ALMACENAMIENTO';
comment on column  AUD_COMPARTIMIENTO.POSICION               is 'Posición del compartimiento dentro del almacenamiento';
comment on column  AUD_COMPARTIMIENTO.SISTEMA_REC_VAPORES    is 'Indicador de uso de Sistema de vapores';
comment on column  AUD_COMPARTIMIENTO.NUMERO                 is 'Número secuencial del compartimiento';
comment on column  AUD_COMPARTIMIENTO.EXCLUSIVO              is 'Indicador de uso exclusivo de un compartimento para un producto específico. (SI)/(NO)/NA(NO APLICA).';
comment on column  AUD_COMPARTIMIENTO.CAPACIDAD              is 'Capacidad autorizada';
comment on column  AUD_COMPARTIMIENTO.PRODUCTOS              is 'Campo auditoria Compartimiento';
comment on column  AUD_COMPARTIMIENTO.ESTADO                 is 'Indica si el registro se encuentra vigente: 0, no se encuentra vigente: 1.';
comment on column  AUD_COMPARTIMIENTO.USUARIO_CREACION       is 'Usuario creador del registro.';
comment on column  AUD_COMPARTIMIENTO.FECHA_CREACION         is 'Fecha de creación del registro.';
comment on column  AUD_COMPARTIMIENTO.TERMINAL_CREACION      is 'Terminal de creación';
comment on column  AUD_COMPARTIMIENTO.USUARIO_ACTUALIZACION  is 'Usuario que modificó el registro por última vez.';
comment on column  AUD_COMPARTIMIENTO.FECHA_ACTUALIZACION    is 'Fecha en la que se modificó el registro por última vez.';
comment on column  AUD_COMPARTIMIENTO.TERMINAL_ACTUALIZACION is 'Terminal de modificación';
  





-------------------------------------------------------------------------
-- Create table:  AUD_PRODUCTO_X_UNIDAD_SUP           
-------------------------------------------------------------------------
CREATE TABLE  AUD_PRODUCTO_X_UNIDAD_SUP
(
  ID_UNIDAD_SUPERVISADA  NUMBER(10) not null,
  ID_PRODUCTO            NUMBER(20) not null,
  ID_AUDITORIA		       NUMBER(10),
  ESTADO		             CHAR(1) not null, 
  CANTIDAD		           NUMBER(10),
  ACTIVO                 CHAR(2) not null,
  VERSION                NUMBER(10) default 1 not null,
  USUARIO_CREACION       VARCHAR2(38) not null,
  FECHA_CREACION         DATE not null,
  TERMINAL_CREACION      VARCHAR2(38) not null,
  USUARIO_ACTUALIZACION  VARCHAR2(38),
  FECHA_ACTUALIZACION    DATE,
  TERMINAL_ACTUALIZACION VARCHAR2(38)
  );

-------------------------------------------------------------------------
-- Create/Recreate primary, unique and foreign key constraints 
-------------------------------------------------------------------------
CREATE UNIQUE INDEX AUD_PRODUCTO_X_UNIDAD_SUP_IDX ON AUD_PRODUCTO_X_UNIDAD_SUP (ID_UNIDAD_SUPERVISADA ASC,ID_PRODUCTO ASC);

alter table  AUD_PRODUCTO_X_UNIDAD_SUP
  add CONSTRAINT AUD_PRODUCTO_X_UNIDAD_SUP_PK  primary key (ID_UNIDAD_SUPERVISADA, ID_PRODUCTO);


-------------------------------------------------------------------------
-- Add comments to the columns 
-------------------------------------------------------------------------
COMMENT ON TABLE  AUD_PRODUCTO_X_UNIDAD_SUP IS 'Tabla de Auditoria de Productos por Unidad Supervisada.';

comment on column  AUD_PRODUCTO_X_UNIDAD_SUP.ID_UNIDAD_SUPERVISADA  is 'Campo auditoria del producto por Unidad Supervisada';
comment on column  AUD_PRODUCTO_X_UNIDAD_SUP.ID_PRODUCTO            is 'Campo auditoria del producto por Unidad Supervisada';
comment on column  AUD_PRODUCTO_X_UNIDAD_SUP.ID_AUDITORIA           is 'Campo auditoria del producto por Unidad Supervisada';
comment on column  AUD_PRODUCTO_X_UNIDAD_SUP.ESTADO                 is 'Campo auditoria del producto por Unidad Supervisada';
comment on column  AUD_PRODUCTO_X_UNIDAD_SUP.CANTIDAD               is 'Campo auditoria del producto por Unidad Supervisada';
comment on column  AUD_PRODUCTO_X_UNIDAD_SUP.ACTIVO                 is 'Indica si el registro se encuentra Activo, sus valores son: SI/NO';
comment on column  AUD_PRODUCTO_X_UNIDAD_SUP.VERSION                is 'Número de versión de registro';
comment on column  AUD_PRODUCTO_X_UNIDAD_SUP.USUARIO_CREACION       is 'Usuario creador del registro.';
comment on column  AUD_PRODUCTO_X_UNIDAD_SUP.FECHA_CREACION         is 'Fecha de creación del registro.';
comment on column  AUD_PRODUCTO_X_UNIDAD_SUP.TERMINAL_CREACION      is 'Terminal de creación';
comment on column  AUD_PRODUCTO_X_UNIDAD_SUP.USUARIO_ACTUALIZACION  is 'Usuario que modificó el registro por última vez.';
comment on column  AUD_PRODUCTO_X_UNIDAD_SUP.FECHA_ACTUALIZACION    is 'Fecha en la que se modificó el registro por última vez.';
comment on column  AUD_PRODUCTO_X_UNIDAD_SUP.TERMINAL_ACTUALIZACION is 'Terminal de modificación';
  
  


-------------------------------------------------------------------------
-- Create table:  AUD_TRAZABILIDAD              
-------------------------------------------------------------------------
create table  AUD_TRAZABILIDAD
(
  ID_TRAZABILIDAD     NUMBER(10) not null,
  NOM_TABLA           VARCHAR2(100),
  NOM_COLUMNA         VARCHAR2(100),
  REF_ID              NUMBER(10) not null,
  TIPO_CAMBIO         VARCHAR2(100),
  DATO_ANTERIOR       VARCHAR2(100),
  DATO_ACTUAL         VARCHAR2(100),
  USUARIO_CREACION    VARCHAR2(38) not null,
  FECHA_CREACION      DATE not null,
  USUARIO_MODIFICADOR VARCHAR2(38),
  FECHA_MODIFICACION  DATE
  );


-------------------------------------------------------------------------
-- Create/Recreate primary, unique and foreign key constraints 
-------------------------------------------------------------------------
CREATE UNIQUE INDEX MDI_TRAZABILIDAD_IDX ON AUD_TRAZABILIDAD (ID_TRAZABILIDAD ASC);

ALTER TABLE AUD_TRAZABILIDAD ADD CONSTRAINT  MDI_TRAZABILIDAD_PK PRIMARY KEY (ID_TRAZABILIDAD);



-------------------------------------------------------------------------
-- Add comments to the columns 
-------------------------------------------------------------------------
COMMENT ON TABLE  AUD_TRAZABILIDAD IS 'Tabla de Auditoria de Trazabilidad.';

comment on column  AUD_TRAZABILIDAD.ID_TRAZABILIDAD     is 'Campo auditoria de la trazabilidad de la unidad';
comment on column  AUD_TRAZABILIDAD.NOM_TABLA           is 'Campo auditoria de la trazabilidad de la unidad';
comment on column  AUD_TRAZABILIDAD.NOM_COLUMNA         is 'Campo auditoria de la trazabilidad de la unidad';
comment on column  AUD_TRAZABILIDAD.REF_ID              is 'Campo auditoria de la trazabilidad de la unidad';
comment on column  AUD_TRAZABILIDAD.TIPO_CAMBIO         is 'Campo auditoria de la trazabilidad de la unidad';
comment on column  AUD_TRAZABILIDAD.DATO_ANTERIOR       is 'Campo auditoria de la trazabilidad de la unidad';
comment on column  AUD_TRAZABILIDAD.DATO_ACTUAL         is 'Campo auditoria de la trazabilidad de la unidad';
comment on column  AUD_TRAZABILIDAD.USUARIO_CREACION    is 'Usuario creador del registro.';
comment on column  AUD_TRAZABILIDAD.FECHA_CREACION      is 'Fecha de creación del registro.';
comment on column  AUD_TRAZABILIDAD.USUARIO_MODIFICADOR is 'Usuario que modificó el registro por última vez.';
comment on column  AUD_TRAZABILIDAD.FECHA_MODIFICACION  is 'Fecha en la que se modificó el registro por última vez.';





-------------------------------------------------------------------------
-- Create table:  PGH_CONFIGURACION     
-------------------------------------------------------------------------
create table  PGH_CONFIGURACION
(
  ID_ACTIVIDAD               NUMBER(10) not null,
  ID_UNIDAD_MEDIDA           NUMBER(10),
  FLAG_DATOS_ARTEFACTO_NAVAL CHAR(2) not null,
  FLAG_DATOS_SOLIDARIO       CHAR(2) not null,
  FLAG_DATOS_TRANSPORTE      CHAR(2) not null,
  FLAG_DATOS_GNV             CHAR(2) not null,
  MAXIMA_CAPACIDAD           NUMBER,
  MINIMA_CAPACIDAD           NUMBER,
  USUARIO_CREACION           VARCHAR2(38) not null,
  FECHA_CREACION             DATE not null,
  TERMINAL_CREACION          VARCHAR2(38) not null,
  USUARIO_ACTUALIZACION      VARCHAR2(38),
  FECHA_ACTUALIZACION        DATE,
  TERMINAL_ACTUALIZACION     VARCHAR2(38)
  );

-------------------------------------------------------------------------
-- Create/Recreate primary, unique and foreign key constraints 
-------------------------------------------------------------------------
CREATE UNIQUE INDEX PGH_CONFIGURACION_IDX ON PGH_CONFIGURACION (ID_ACTIVIDAD ASC);

alter table  PGH_CONFIGURACION
  add CONSTRAINT PGH_CONFIGURACION_PK primary key (ID_ACTIVIDAD);
  
alter table  PGH_CONFIGURACION
  add CONSTRAINT MDI_ACTI_CONF_FK foreign key (ID_ACTIVIDAD)
  references  MDI_ACTIVIDAD (ID_ACTIVIDAD);
  
alter table  PGH_CONFIGURACION
  add CONSTRAINT MDI_UNID_MEDI_CONF_FK foreign key (ID_UNIDAD_MEDIDA)
  references  MDI_UNIDAD_MEDIDA (ID_UNIDAD_MEDIDA) on delete set null;


-------------------------------------------------------------------------
-- Add comments to the columns 
-------------------------------------------------------------------------
COMMENT ON TABLE  PGH_CONFIGURACION IS 'Tabla que almacena la relación entre las actividades y las unidades de medida.';

comment on column  PGH_CONFIGURACION.ID_ACTIVIDAD               is 'Identificador del registro en la entidad / tabla. Secuencia: MDI_ACTIVIDAD_SEQ';
comment on column  PGH_CONFIGURACION.ID_UNIDAD_MEDIDA           is 'Id de la Unidad de Medida';
comment on column  PGH_CONFIGURACION.FLAG_DATOS_ARTEFACTO_NAVAL is 'Flag de Datos de Artefactos.';
comment on column  PGH_CONFIGURACION.FLAG_DATOS_SOLIDARIO       is 'Flag de Datos Solidario.';
comment on column  PGH_CONFIGURACION.FLAG_DATOS_TRANSPORTE      is 'Flag de Datos Transporte.';
comment on column  PGH_CONFIGURACION.FLAG_DATOS_GNV             is 'Flag de Datos GNV.';
comment on column  PGH_CONFIGURACION.MAXIMA_CAPACIDAD           is 'Máxima capacidad';
comment on column  PGH_CONFIGURACION.MINIMA_CAPACIDAD           is 'Mínima capacidad';
comment on column  PGH_CONFIGURACION.USUARIO_CREACION           is 'Usuario creador del registro.';
comment on column  PGH_CONFIGURACION.FECHA_CREACION             is 'Fecha de creación del registro.';
comment on column  PGH_CONFIGURACION.TERMINAL_CREACION          is 'Terminal de creación';
comment on column  PGH_CONFIGURACION.USUARIO_ACTUALIZACION      is 'Usuario que modificó el registro por última vez.';
comment on column  PGH_CONFIGURACION.FECHA_ACTUALIZACION        is 'Fecha en la que se modificó el registro por última vez.';
comment on column  PGH_CONFIGURACION.TERMINAL_ACTUALIZACION     is 'Terminal de modificación';




-------------------------------------------------------------------------
-- Create table: PGH_MAESTRO_X_ACTIVIDAD      
-------------------------------------------------------------------------
create table  PGH_MAESTRO_X_ACTIVIDAD
(
  ID_ACTIVIDAD           NUMBER(10) not null,
  ID_MAESTRO_COLUMNA     NUMBER(10) not null,
  USUARIO_CREACION       VARCHAR2(38) not null,
  USUARIO_ACTUALIZACION  VARCHAR2(38),
  FECHA_CREACION         DATE not null,
  FECHA_ACTUALIZACION    DATE,
  TERMINAL_CREACION      VARCHAR2(38) not null,
  TERMINAL_ACTUALIZACION VARCHAR2(38)
  );


-------------------------------------------------------------------------
-- Create/Recreate primary, unique and foreign key constraints 
-------------------------------------------------------------------------
CREATE UNIQUE INDEX PGH_MAESTRO_X_ACTIVIDAD_IDX ON PGH_MAESTRO_X_ACTIVIDAD (ID_ACTIVIDAD ASC);

alter table  PGH_MAESTRO_X_ACTIVIDAD add CONSTRAINT PGH_MAESTRO_X_ACTIVIDAD_PK primary key (ID_ACTIVIDAD, ID_MAESTRO_COLUMNA);
  
alter table  PGH_MAESTRO_X_ACTIVIDAD
  add CONSTRAINT MDI_ACTI_MAES_FK foreign key (ID_ACTIVIDAD) references  MDI_ACTIVIDAD (ID_ACTIVIDAD);




-------------------------------------------------------------------------
-- Add comments to the columns 
-------------------------------------------------------------------------
COMMENT ON TABLE  PGH_MAESTRO_X_ACTIVIDAD IS 'Tabla que almacena la configuración entre la actividad y el maestro columna.';

comment on column  PGH_MAESTRO_X_ACTIVIDAD.ID_ACTIVIDAD           is 'Identificador del registro en la entidad / tabla. Secuencia: MDI_ACTIVIDAD_SEQ';
comment on column  PGH_MAESTRO_X_ACTIVIDAD.ID_MAESTRO_COLUMNA     is 'Identificador del registro en la entidad / tabla. Secuencia: MDI_MAESTRO_COLUMNA_SEQ';
comment on column  PGH_MAESTRO_X_ACTIVIDAD.USUARIO_CREACION       is 'Usuario creador del registro.';
comment on column  PGH_MAESTRO_X_ACTIVIDAD.FECHA_CREACION         is 'Fecha de creación del registro.';
comment on column  PGH_MAESTRO_X_ACTIVIDAD.TERMINAL_CREACION      is 'Terminal de creación';
comment on column  PGH_MAESTRO_X_ACTIVIDAD.USUARIO_ACTUALIZACION  is 'Usuario que modificó el registro por última vez.';
comment on column  PGH_MAESTRO_X_ACTIVIDAD.FECHA_ACTUALIZACION    is 'Fecha en la que se modificó el registro por última vez.';
comment on column  PGH_MAESTRO_X_ACTIVIDAD.TERMINAL_ACTUALIZACION is 'Terminal de modificación';




--------------------------------------------------------------------------
-- Create table: PGH_MARCA                
--------------------------------------------------------------------------
create table  PGH_MARCA
(
  ID_MARCA               NUMBER(10) not null,
  ID_UNIDAD_SUPERVISADA  NUMBER(10) not null,
  SIGNO                  VARCHAR2(50),
  COLOR                  VARCHAR2(50),
  ESTADO                 CHAR(1) not null,
  USUARIO_CREACION       VARCHAR2(38) not null,
  FECHA_CREACION         DATE not null,
  TERMINAL_CREACION      VARCHAR2(38) not null,
  USUARIO_ACTUALIZACION  VARCHAR2(38),
  FECHA_ACTUALIZACION    DATE,
  TERMINAL_ACTUALIZACION VARCHAR2(38)
  );

--------------------------------------------------------------------------
-- Create/Recreate primary, unique and foreign key constraints 
--------------------------------------------------------------------------
CREATE UNIQUE INDEX PGH_MARCA_IDX ON PGH_MARCA (ID_MARCA ASC);


alter table  PGH_MARCA add CONSTRAINT PGH_MARCA_PK primary key (ID_MARCA);
alter table  PGH_MARCA
  add CONSTRAINT MDI_UNID_SUPE_MARC_FK foreign key (ID_UNIDAD_SUPERVISADA)
  references MDI_UNIDAD_SUPERVISADA (ID_UNIDAD_SUPERVISADA) on delete set null;



--------------------------------------------------------------------------
-- Add comments to the columns 
--------------------------------------------------------------------------
COMMENT ON TABLE  PGH_MARCA IS 'Tabla que almacena el signo y color asociado a una unidad.';

comment on column  PGH_MARCA.ID_MARCA               is 'Identificador del registro en la entidad/tabla.  Secuencia: PGH_MARCA_SEQ';
comment on column  PGH_MARCA.ID_UNIDAD_SUPERVISADA  is 'Identificador del registro en la entidad/tabla.  Secuencia: MDI_UNIDAD_SUPERVISADA_SEQ ';
comment on column  PGH_MARCA.SIGNO                  is 'Signo que representa a la unidad';
comment on column  PGH_MARCA.COLOR                  is 'Color asignado a la Unidad';
comment on column  PGH_MARCA.ESTADO                 is 'Indica si el registro se encuentra vigente: 0, no se encuentra vigente: 1.';
comment on column  PGH_MARCA.USUARIO_CREACION       is 'Usuario creador del registro.';
comment on column  PGH_MARCA.FECHA_CREACION         is 'Fecha de creación del registro.';
comment on column  PGH_MARCA.TERMINAL_CREACION      is 'Terminal de creación';
comment on column  PGH_MARCA.USUARIO_ACTUALIZACION  is 'Usuario que modificó el registro por última vez.';
comment on column  PGH_MARCA.FECHA_ACTUALIZACION    is 'Fecha en la que se modificó el registro por última vez.';
comment on column  PGH_MARCA.TERMINAL_ACTUALIZACION is 'Terminal de modificación';




-------------------------------------------------------------------------
-- Create table: PGH_MODULO     
-------------------------------------------------------------------------
create table  PGH_MODULO
(
  ID_MODULO              NUMBER(10) not null,
  RUTA                   VARCHAR2(200) not null,
  DESCRIPCION            VARCHAR2(200) not null,
  OBSERVACIONES          VARCHAR2(500) not null,
  ESTADO                 CHAR(1) not null,
  USUARIO_CREACION       VARCHAR2(38) not null,
  FECHA_CREACION         DATE not null,
  TERMINAL_CREACION      VARCHAR2(38) not null,
  USUARIO_ACTUALIZACION  VARCHAR2(38),
  FECHA_ACTUALIZACION    DATE,
  TERMINAL_ACTUALIZACION VARCHAR2(38)
  );

-------------------------------------------------------------------------
-- Create/Recreate primary, unique and foreign key constraints 
-------------------------------------------------------------------------
CREATE UNIQUE INDEX PGH_MODULO_IDX ON PGH_MODULO (ID_MODULO ASC);

alter table  PGH_MODULO add CONSTRAINT PGH_MODULO_PK primary key (ID_MODULO);


-------------------------------------------------------------------------
-- Add comments to the columns 
-------------------------------------------------------------------------
COMMENT ON TABLE  PGH_MODULO IS 'Tabla que almacena los módulos que representan páginas jsp.';

comment on column  PGH_MODULO.ID_MODULO              is 'Identificador del registro en la entidad/tabla. Secuencia PGH_MODULO_SEQ';
comment on column  PGH_MODULO.RUTA                   is 'Ruta a la pagina que será llamada';
comment on column  PGH_MODULO.DESCRIPCION            is 'Descripción general del módulo';
comment on column  PGH_MODULO.OBSERVACIONES          is 'Observaciones adicionales al módulo';
comment on column  PGH_MODULO.ESTADO                 is 'Indica si el registro se encuentra vigente: 0, no se encuentra vigente: 1.';
comment on column  PGH_MODULO.USUARIO_CREACION       is 'Usuario creador del registro.';
comment on column  PGH_MODULO.FECHA_CREACION         is 'Fecha de creación del registro.';
comment on column  PGH_MODULO.TERMINAL_CREACION      is 'Terminal de creación';
comment on column  PGH_MODULO.USUARIO_ACTUALIZACION  is 'Usuario que modificó el registro por última vez.';
comment on column  PGH_MODULO.FECHA_ACTUALIZACION    is 'Fecha en la que se modificó el registro por última vez.';
comment on column  PGH_MODULO.TERMINAL_ACTUALIZACION is 'Terminal de modificación';
  
   
  
  
-------------------------------------------------------------------------
-- Create table: PGH_MODULO_X_ACTIVIDAD              
-------------------------------------------------------------------------
create table  PGH_MODULO_X_ACTIVIDAD
(
  ID_MODULO              NUMBER(10) not null,
  ID_ACTIVIDAD           NUMBER(10) not null,
  DESCRIPCION            CHAR(100),
  ORDEN_CREACION         NUMBER(10) not null,
  ORDEN_EDICION          NUMBER(10) not null,
  ORDEN_DETALLE          NUMBER(10) not null,
  TRAZABILIDAD           CHAR(1) not null,
  ESTADO                 CHAR(1) not null,
  USUARIO_CREACION       VARCHAR2(38) not null,
  FECHA_CREACION         DATE not null,
  TERMINAL_CREACION      VARCHAR2(38) not null,
  USUARIO_ACTUALIZACION  VARCHAR2(38),
  FECHA_ACTUALIZACION    DATE,
  TERMINAL_ACTUALIZACION VARCHAR2(38)
  );

-------------------------------------------------------------------------
-- Create/Recreate primary, unique and foreign key constraints 
-------------------------------------------------------------------------
CREATE UNIQUE INDEX PGH_MODULO_X_ACTIVIDAD_IDX ON PGH_MODULO_X_ACTIVIDAD (ID_MODULO ASC,ID_ACTIVIDAD ASC);

alter table  PGH_MODULO_X_ACTIVIDAD add CONSTRAINT PGH_MODULO_X_ACTIVIDAD_PK primary key (ID_MODULO, ID_ACTIVIDAD);
  
alter table  PGH_MODULO_X_ACTIVIDAD
  add CONSTRAINT PGH_MODU_MODU_ACTI_FK foreign key (ID_MODULO)
  references PGH_MODULO (ID_MODULO);
  
alter table  PGH_MODULO_X_ACTIVIDAD
  add CONSTRAINT MDI_ACTI_MODU_ACTI_FK foreign key (ID_ACTIVIDAD)
  references MDI_ACTIVIDAD (ID_ACTIVIDAD);



-------------------------------------------------------------------------
-- Add comments to the columns 
-------------------------------------------------------------------------
COMMENT ON TABLE  PGH_MODULO_X_ACTIVIDAD IS 'Tabla que almacena la relación de páginas jsp por actividad.';

comment on column  PGH_MODULO_X_ACTIVIDAD.ID_MODULO              is 'Id del módulo al que se asigna actividades';
comment on column  PGH_MODULO_X_ACTIVIDAD.ID_ACTIVIDAD           is 'Id de la actividad que se quiere asociar al modulo';
comment on column  PGH_MODULO_X_ACTIVIDAD.DESCRIPCION            is 'Descripción de la asociación';
comment on column  PGH_MODULO_X_ACTIVIDAD.ORDEN_CREACION         is 'Secuencia que debe mostrarse los módulos';
comment on column  PGH_MODULO_X_ACTIVIDAD.ORDEN_EDICION          is 'Secuencia que debe mostrarse los módulos al editar';
comment on column  PGH_MODULO_X_ACTIVIDAD.ORDEN_DETALLE          is 'Secuencia que debe mostrarse los módulos al consultar';
comment on column  PGH_MODULO_X_ACTIVIDAD.TRAZABILIDAD           is 'Indica si el módulo debe registrar  trazabilidad';
comment on column  PGH_MODULO_X_ACTIVIDAD.ESTADO                 is 'Indica si el registro se encuentra vigente: 0, no se encuentra vigente: 1';
comment on column  PGH_MODULO_X_ACTIVIDAD.USUARIO_CREACION       is 'Usuario creador del registro.';
comment on column  PGH_MODULO_X_ACTIVIDAD.FECHA_CREACION         is 'Fecha de creación del registro.';
comment on column  PGH_MODULO_X_ACTIVIDAD.TERMINAL_CREACION      is 'Terminal de creación';
comment on column  PGH_MODULO_X_ACTIVIDAD.USUARIO_ACTUALIZACION  is 'Usuario que modificó el registro por última vez.';
comment on column  PGH_MODULO_X_ACTIVIDAD.FECHA_ACTUALIZACION    is 'Fecha en la que se modificó el registro por última vez.';
comment on column  PGH_MODULO_X_ACTIVIDAD.TERMINAL_ACTUALIZACION is 'Terminal de modificación';



-------------------------------------------------------------------------
-- Create table: MDI_REGISTRO_SUSPEN_HABILI     
-------------------------------------------------------------------------

create table MDI_REGISTRO_SUSPEN_HABILI
(
  ID_REGISTRO_SUSPEN_HABIL NUMBER(10) not null,
  ID_REGISTRO_HIDROCARBURO NUMBER(10),
  ACCION                   VARCHAR2(20) not null,
  FECHA_REALIZACION        DATE,
  OBSERVACION              VARCHAR2(400),
  PROCESO                  VARCHAR2(50),
  FECHA_INICIO_SUSPENSION  DATE,
  FECHA_FIN_SUSPENSION     DATE,
  ESTADO                   CHAR(1),
  USUARIO_CREACION         VARCHAR2(38),
  FECHA_CREACION           DATE not null,
  TERMINAL_CREACION        VARCHAR2(38) not null,
  USUARIO_ACTUALIZACION    VARCHAR2(38),
  FECHA_ACTUALIZACION      DATE,
  TERMINAL_ACTUALIZACION   VARCHAR2(38)
  );


-------------------------------------------------------------------------
-- Create/Recreate primary, unique and foreign key constraints 
-------------------------------------------------------------------------
CREATE UNIQUE INDEX MDI_REGISTRO_SUSPEN_HABILI_IDX ON MDI_REGISTRO_SUSPEN_HABILI (ID_REGISTRO_SUSPEN_HABIL ASC);

alter table  MDI_REGISTRO_SUSPEN_HABILI add constraint MDI_REGISTRO_SUSPEN_HABILI_PK primary key (ID_REGISTRO_SUSPEN_HABIL);
  
alter table  MDI_REGISTRO_SUSPEN_HABILI
  add constraint MDI_REGI_HIDR_REGI_FK foreign key (ID_REGISTRO_HIDROCARBURO)
  references  MDI_REGISTRO_HIDROCARBURO (ID_REGISTRO_HIDROCARBURO) on delete set null;



-------------------------------------------------------------------------
-- Add comments to the columns 
-------------------------------------------------------------------------
COMMENT ON TABLE  MDI_REGISTRO_SUSPEN_HABILI IS 'Tabla que almacena el historial de suspensiones, habilitaciones del registro.';

comment on column  MDI_REGISTRO_SUSPEN_HABILI.ID_REGISTRO_SUSPEN_HABIL is 'Identificador principal de la tabla.';
comment on column  MDI_REGISTRO_SUSPEN_HABILI.ID_REGISTRO_HIDROCARBURO is 'Identificador del registro en la entidad / tabla.   Secuencia: MDI_REGISTRO_HIDROCARBURO_SEQ';
comment on column  MDI_REGISTRO_SUSPEN_HABILI.ACCION                   is 'Indica si se realizó una Suspensión o una Habilitación.';
comment on column  MDI_REGISTRO_SUSPEN_HABILI.FECHA_REALIZACION        is 'Permite registrar el registro de la suspensión';
comment on column  MDI_REGISTRO_SUSPEN_HABILI.OBSERVACION              is 'Permite registrar la descripción asociada al inicio de la suspensión o al fin de la suspensión';
comment on column  MDI_REGISTRO_SUSPEN_HABILI.PROCESO                  is 'Código de descripción del proceso con el cual se realiza  el inicio de la suspensión o el fin de la suspensión.';
comment on column  MDI_REGISTRO_SUSPEN_HABILI.FECHA_INICIO_SUSPENSION  is 'Fecha de Inicio de suspensión.';
comment on column  MDI_REGISTRO_SUSPEN_HABILI.FECHA_FIN_SUSPENSION     is 'Fecha Fin de suspensión.';
comment on column  MDI_REGISTRO_SUSPEN_HABILI.ESTADO                   is 'Indica si el registro se encuentra vigente: 0, no se encuentra vigente: 1.';
comment on column  MDI_REGISTRO_SUSPEN_HABILI.USUARIO_CREACION         is 'Usuario creador del registro.';
comment on column  MDI_REGISTRO_SUSPEN_HABILI.FECHA_CREACION           is 'Fecha de creación del registro.';
comment on column  MDI_REGISTRO_SUSPEN_HABILI.TERMINAL_CREACION        is 'Terminal de creación';
comment on column  MDI_REGISTRO_SUSPEN_HABILI.USUARIO_ACTUALIZACION    is 'Usuario que modificó el registro por última vez.';
comment on column  MDI_REGISTRO_SUSPEN_HABILI.FECHA_ACTUALIZACION      is 'Fecha en la que se modificó el registro por última vez.';
comment on column  MDI_REGISTRO_SUSPEN_HABILI.TERMINAL_ACTUALIZACION   is 'Terminal de modificación';

-------------------------------------------------------------------------
-- Create table: PGH_ACTIVIDAD_CONFIGURACION    
-------------------------------------------------------------------------

CREATE TABLE PGH_ACTIVIDAD_CONFIGURACION
(
	ID_ACTIVIDAD_CONFIGURACION NUMBER(10) NOT NULL ,
	TIPO_ACTIVIDAD       VARCHAR2(50) NULL ,
	HABILITAR_DIRECCION  CHAR(1) NULL ,
	HABILITAR_GUARDAR_DIRECCION CHAR(1) NULL ,
	ETIQUETA             VARCHAR2(50) NULL ,
	ESTADO               CHAR(1) NOT NULL ,
	USUARIO_CREACION     VARCHAR2(38) NOT NULL ,
	FECHA_CREACION       DATE NOT NULL ,
	TERMINAL_CREACION    VARCHAR(38) NOT NULL ,
	USUARIO_ACTUALIZACION VARCHAR2(38) NULL ,
	FECHA_ACTUALIZACION  DATE NULL ,
	TERMINAL_ACTUALIZACION VARCHAR2(38) NULL ,
	ID_ACTIVIDAD         NUMBER(10) NULL 
);


-------------------------------------------------------------------------
-- Add comments to the columns 
-------------------------------------------------------------------------

COMMENT ON TABLE PGH_ACTIVIDAD_CONFIGURACION IS 'Tabla que almacena la configuración de las actividades.';
COMMENT ON COLUMN PGH_ACTIVIDAD_CONFIGURACION.ID_ACTIVIDAD_CONFIGURACION IS 'Identificador de la Actividad Configuración';
COMMENT ON COLUMN PGH_ACTIVIDAD_CONFIGURACION.TIPO_ACTIVIDAD IS 'Tipo de Actividad.';
COMMENT ON COLUMN PGH_ACTIVIDAD_CONFIGURACION.HABILITAR_DIRECCION IS 'Flag para habilitar la dirección.';
COMMENT ON COLUMN PGH_ACTIVIDAD_CONFIGURACION.HABILITAR_GUARDAR_DIRECCION IS 'Flag para guardar la dirección.';
COMMENT ON COLUMN PGH_ACTIVIDAD_CONFIGURACION.ETIQUETA IS 'Etiqueta a mostrar.';
COMMENT ON COLUMN PGH_ACTIVIDAD_CONFIGURACION.ESTADO IS 'Indica si el registro se encuentra vigente: 1, no se encuentra vigente: 0.';
COMMENT ON COLUMN PGH_ACTIVIDAD_CONFIGURACION.USUARIO_CREACION IS 'Usuario creador del registro.';
COMMENT ON COLUMN PGH_ACTIVIDAD_CONFIGURACION.FECHA_CREACION IS 'Fecha en la que se creó el registro (Formato: DD/MM/YYYY hh:mm:ss).';
COMMENT ON COLUMN PGH_ACTIVIDAD_CONFIGURACION.TERMINAL_CREACION IS 'Terminal de creación.';
COMMENT ON COLUMN PGH_ACTIVIDAD_CONFIGURACION.USUARIO_ACTUALIZACION IS 'Usuario que modificó el registro por última vez.';
COMMENT ON COLUMN PGH_ACTIVIDAD_CONFIGURACION.FECHA_ACTUALIZACION IS 'Fecha en la que se modificó el registro por última vez (Formato: DD/MM/YYYY hh:mm:ss).';
COMMENT ON COLUMN PGH_ACTIVIDAD_CONFIGURACION.TERMINAL_ACTUALIZACION IS 'Terminal que modificó el registro por última vez.';
COMMENT ON COLUMN PGH_ACTIVIDAD_CONFIGURACION.ID_ACTIVIDAD IS 'Identificador del registro en la entidad / tabla. Secuencia: MDI_ACTIVIDAD_SEQ';

-------------------------------------------------------------------------
-- Create/Recreate primary, unique and foreign key constraints 
-------------------------------------------------------------------------

CREATE UNIQUE INDEX PGH_ACTI_CONF_IDX ON PGH_ACTIVIDAD_CONFIGURACION
(ID_ACTIVIDAD_CONFIGURACION   ASC);

ALTER TABLE PGH_ACTIVIDAD_CONFIGURACION
	ADD CONSTRAINT  PGH_ACTI_CONF_PK PRIMARY KEY (ID_ACTIVIDAD_CONFIGURACION);

ALTER TABLE PGH_ACTIVIDAD_CONFIGURACION
	ADD (CONSTRAINT MDI_ACTI_CONF_ACTI_FK FOREIGN KEY (ID_ACTIVIDAD) REFERENCES MDI_ACTIVIDAD (ID_ACTIVIDAD) ON DELETE SET NULL);

-- Fin de Script
  
