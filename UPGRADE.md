# UPGRADE - Proceso de actualización entre versiones

*Para actualizar de una versión a otra es suficiente con actualizar el WAR a la última versión. El siguiente listado presenta aquellos cambios de versión en los que no es suficiente con actualizar y que requieren por parte del instalador tener más cosas en cuenta. Si el cambio de versión engloba varios cambios de versión del listado, estos han de ejecutarse en orden de más antiguo a más reciente.*

*De esta forma, si tuviéramos una instalación en una versión **A.B.C** y quisieramos actualizar a una versión posterior **X.Y.Z** para la cual existan versiones anteriores que incluyan cambios listados en este documento, se deberá realizar la actualización pasando por todas estas versiones antes de poder llegar a la versión deseada.*

*EJEMPLO: Queremos actualizar desde la versión 1.0.0 a la 3.0.0 y existe un cambio en la base de datos en la actualización de la versión 1.0.0 a la 2.0.0.*

*Se deberá realizar primero la actualización de la versión 1.0.0 a la 2.0.0 y luego desde la 2.0.0 a la 3.0.0*

## 2.4.0 a 2.4.1-SNAPSHOT
* Es necesario ejecutar el siguiente script SQL, donde se incluye la propiedad que determina la ordenación de los temas a usar:

```
etc/changes-from-release/2.4.0/db/common-metadata/postgresql/20260904_create_statistical_operations_external_category_order.sql
```

## 2.3.0 a 2.3.1
* Esta versión depende de la versión 8.28.0 de complementos-apps, ya que se hace uso de unas variables de estilos que son necesarias para el correcto funcionamiento de la aplicación.

## 1.16.0 a 2.0.0
* Esta versión depende de la versión 8.22.0 de complementos-apps, ya que se hace uso de unas variables de estilos que son necesarias para el correcto funcionamiento de la aplicación.
* Esta versión depende de la versión 6.0.0 de metamac-statistical-operations, ya que se utilizan cambios realizados en las APIs que son necesarios para el correcto funcionamiento de la aplicación.


## 1.11.0 a 1.12.0
* Es necesario ejecutar el siguiente script SQL, donde se incluye la api-key para llamadas a apis:

```
etc/changes-from-release/1.11.0/db/common-metadata/postgresql/20250714_create_statistical_operations_external_api_key.sql
```

* Se deberá realizar el cambio de configuración indicado en:

```
etc/data/gobcan/application-env.yml
```

## 1.5.2 a 1.6.0

* Esta versión depende de la versión 7.1.0 de metamac-srm, ya que se hacen unas modificaciones en las apis que son necesarios para el correcto funcionamiento de la aplicación (EDATOS-4513).
* Ejecutar los scripts de esta carpeta en la base de datos de common-metadata:

```
etc/changes-from-release/1.5.2/db/common-metadata/postgresql/*.sql
```
* En esta nueva versión el application.yml no debería tener la propiedad `application.categoriesSchemes` o provocará un error. Se ha borrado en este repositorio pero también deberá estar borrado en el proyecto de sistemas. 

## 1.4.0 a 1.5.0
A partir de esta versión se da soporte a instalaciones consumiendo tanto la API interna como la externa. Para ello, debe modificarse la propiedad application.installationType del application-env.yml para que tome uno de los dos valores: INTERNAL o EXTERNAL

Si no se especifica ninguno, se instala como EXTERNAL

## 1.1.3 a 1.2.0

## 0.0.0 a 1.1.3
* El proceso de actualizaciones entre versiones para versiones anteriores a la 1.1.3 está definido en "Metamac - Manual de instalación.doc"
