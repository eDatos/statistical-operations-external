###
# Dockerfile usado para consutruir la imagen del inventario de operaciones estadísticas
#
# Antes de construir la imagen debemos haber compilado previamente el proyecto (desde el directorio raíz):
#
# mvn clean package -Penv
#
# A continuación podremos construir la imagen ejecutando siempre desde el directorio raíz del proyecto:
#
# docker build -f dockerfiles/Dockerfile -t operations:<version> .
#
# Para ejecutar un contenedor asociado a esta imagen:
# docker run -i --rm -p 8080:8080 operations:<version>
#
# Para ejecutar con opciones de debug habilitadas:
# docker run -i --rm \
# -e JAVA_OPTS="-agentlib:jdwp=transport=dt_socket,address=5005,server=y,suspend=n" \
# -p 8080:8080 \
# -p 5005:5005 \
# operations:<version>
###
FROM tomcat:9.0.98-jdk8
LABEL MAINTAINER=info@arte-consultores.com

RUN mkdir -p /data/edatos/operations/conf

COPY dockerfiles/conf /data/edatos/operations/conf
COPY target/*.war /usr/local/tomcat/webapps/operations.war

# Definir variables de entorno con ubicaciones externas de configuración
ENV SPRING_CONFIG_LOCATION=file:/data/edatos/operations/conf/
ENV DATA_LOCATION_CONFIG=file:/data/edatos/operations/conf/data-location.properties

ENV LANG='es_ES.UTF-8'

RUN env

CMD ["catalina.sh", "run"]
