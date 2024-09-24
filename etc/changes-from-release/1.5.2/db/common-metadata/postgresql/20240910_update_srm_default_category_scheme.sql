-- -----------------------------------------------------------------------------------------------
-- EDATOS-4163 - Actualizar los temas e iconos del inventario de operaciones estadísticas de IESTADIS
-- -----------------------------------------------------------------------------------------------

-- SI EXISTE actualizar propiedad con el esquema de temas por defecto de SRM para que se publique externamente
-- update TB_DATA_CONFIGURATIONS set EXTERNALLY_PUBLISHED = true where CONF_KEY = 'metamac.srm.default.category_scheme.urn';
-- commit;

-- SI NO EXISTE crear la propiedad directamente con los siguientes scripts
-- insert into TB_DATA_CONFIGURATIONS (ID,VERSION,SYSTEM_PROPERTY,CONF_KEY,CONF_VALUE,EXTERNALLY_PUBLISHED)
-- values(GET_NEXT_SEQUENCE_VALUE('DATA_CONFIGURATIONS'),1,false,'metamac.srm.default.category_scheme.urn','FILL_ME',true);
-- UPDATE TB_SEQUENCES SET SEQUENCE_NEXT_VALUE = SEQUENCE_NEXT_VALUE + 1 WHERE SEQUENCE_NAME = 'DATA_CONFIGURATIONS';
-- commit;

----------------------------------------------
-- Ejemplo desarrollo:
-- insert into TB_DATA_CONFIGURATIONS (ID,VERSION,SYSTEM_PROPERTY,CONF_KEY,CONF_VALUE,EXTERNALLY_PUBLISHED) values(GET_NEXT_SEQUENCE_VALUE('DATA_CONFIGURATIONS'),1,false,
-- 'metamac.srm.default.category_scheme.urn','urn:sdmx:org.sdmx.infomodel.categoryscheme.CategoryScheme=ISTAC:TEMAS_CANARIAS(01.001)',true);
-- UPDATE TB_SEQUENCES SET SEQUENCE_NEXT_VALUE = SEQUENCE_NEXT_VALUE + 1 WHERE SEQUENCE_NAME = 'DATA_CONFIGURATIONS';
---------------------------------------------
