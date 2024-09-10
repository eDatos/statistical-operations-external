-- -----------------------------------------------------------------------------------------------
-- EDATOS-4163 - Actualizar los temas e iconos del inventario de operaciones estadísticas de IESTADIS
-- -----------------------------------------------------------------------------------------------

-- Actualizar propiedad con el esquema de temas por defecto de SRM para que se publique externamente
update TB_DATA_CONFIGURATIONS set EXTERNALLY_PUBLISHED = true where CONF_KEY = 'metamac.srm.default.category_scheme.urn';

commit;
