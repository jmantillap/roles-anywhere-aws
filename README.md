ROLES ANYWHERE AWS
1. # Archivos requeridos para la creación del certificado

Para la creación de la prueba se requiere de dos archivos de configuración para los datos en la creación de los respectivos certificados.

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.001.png)

Configuración Autoridad de certificaciónàca\_config.cnf:

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.002.png)

` `Configuración de clienteà client\_config.cnf:

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.003.png)
1. # Creación del certificado y los archivos necesarios para la prueba de concepto en aws.

Se requiere tener instalado openssl para la creación

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.004.png)
1. ## Creación de la llave privada de la autoridad certificadora:  ca\_roles\_key.pem
$ openssl genpkey -algorithm RSA -out ca\_roles\_key.pem

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.005.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.006.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.007.png)
1. ## Creación del certificado y tiempo teniendo en cuenta el archivo de la autoridad de certificación ca\_config.cnf
$ openssl req -x509 -new -key ca\_roles\_key.pem -days 3650 -out ca\_roles\_cert.pem -config ./config\_files/ca\_config.cnf -extensions v3\_ca

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.008.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.009.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.010.png)

1. ## Creación de la llave privada del cliente:  clien\_roles\_key.pem
$ openssl genpkey -algorithm RSA -out client\_roles\_key.pem

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.011.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.012.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.013.png)

1. ## Creación del Request del cliente basado en la llave privada del cliente “client\_roles\_key.pem” y en el archivo de configuración del cliente. Archivo creado:  client\_roles.csr
$openssl req -new -key client\_roles\_key.pem -out client\_roles.csr -config ./config\_files/client\_config.cnf

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.014.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.015.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.016.png)


1. ## Creación del certificado del cliente basado en el Request del cliente “client\_roles.csr” teniendo en cuenta el certificado de la autoridad certificadora “ca\_roles\_cert.pem” y la llave privada de la autoridad certificadora “ca\_roles\_key.pem”, archivo que se generará será el certificado del cliente ya firmado: “client\_roles\_cert.pem” teniendo en cuenta el archivo de configuración “client\_config.cnf”

$ openssl x509 -req -in client\_roles.csr -CA ca\_roles\_cert.pem -CAkey ca\_roles\_key.pem -CAcreateserial -out client\_roles\_cert.pem -days 365 -extensions v3\_req -extfile ./config\_files/client\_config.cnf

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.017.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.018.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.019.png)

1. ## Verificación del certificado del cliente “client\_roles\_cert.pem” teniendo en cuenta el certificado de la Autoridad certificadora “ca\_roles\_cert.pem”
$ openssl verify -CAfile ca\_roles\_cert.pem client\_roles\_cert.pem

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.020.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.021.png)
1. # Proceso de acceder a los recursos de AWS.

Con la guía del artículo en médium se procede hacer el ejercicio, ya que tenemos los archivos necesarios para agregar en AWS.

<https://medium.com/bancolombia-tech/accediendo-desde-servidores-locales-a-recursos-en-aws-2825f55ea2b1>
1. ## Crea el anclaje de confianza en AWS para los roles Anywhere. En IAM

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.022.png)

Damos click en “crear Anclaje de confianza”

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.023.png)

Le damos un nombre, Seleccionamos que es paquete de certificados externos y pegamos el contenido del certificado raíz de la CA o cadena de confianza en formato PEM.

“ca\_roles\_cert.pem”

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.024.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.025.png)
##
1. ## Crear el bucket S3 donde se van almacenar los archivos y al cual se le irían a dar permisos al rol creado por medio de cloudformation

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.026.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.027.png)


1. ## Crear el Rol que confié en IAM Roles Anywhere por medio de una plantilla cloudformation y con la política de poder subir archivos al bucket, archivo: 
“stack\_rol\_anywhere.yaml”

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.028.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.029.png)

Lo cargamos por IAC.

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.030.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.031.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.032.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.033.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.034.png)

Validamos que haya creado el rol y la policita asociada.

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.035.png)

Y la política asociada.

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.036.png)
1. ## Creamos el perfil en los Roles Anywhere:
## ![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.037.png)
Damos nombre y seleccionamos el rol creado previamente.

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.038.png)

Dejar la política insertada por defecto:

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.039.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.040.png)

Validamos que exista el anclaje de confianza y el perfil

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.041.png)
1. ## Descargamos la herramienta “credential helper” de IAM Roles Anywhere:

<https://rolesanywhere.amazonaws.com/releases/1.5.0/X86_64/Linux/aws_signing_helper>

<https://rolesanywhere.amazonaws.com/releases/1.5.0/X86_64/Windows/aws_signing_helper.exe>

En el caso de nuestra prueba vamos a utilizar la de Windows y la vamos a ubicar donde encuentra el archivo:   ~/.aws/config.

Adicionalmente para que funcione el ejercicio se deben colocar el certificado del cliente y la llave privada del cliente, generadas en los puntos: 2.3 y 2.5.

client\_roles\_key.pem, client\_roles\_cert.pem

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.042.png)

Agregar al perfil del archivo config los datos necesarios para las credenciales.

Arn de anclaje de confianza, arn del perfil del anclaje de confianza, y arn del rol creado por cloudformation y asociado al perfil del anclaje de confianza.

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.043.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.044.png)

Nota: para que funcione todo lo coloque en una única línea.

[profile roles-anywhere]
credential\_process = C:/Users/Usuario/.aws/aws\_signing\_helper credential-process --certificate C:/Users/Usuario/.aws/client\_roles\_cert.pem --private-key C:/Users/Usuario/.aws/client\_roles\_key.pem --trust-anchor-arn arn:aws:rolesanywhere:us-east-1:99999999999:trust-anchor/216ba80a-4885-4e2c-9a5e-7c459c29d739 --profile-arn arn:aws:rolesanywhere:us-east-1: 99999999999:profile/a4d2f28c-c8f2-4257-bed1-038e047bbb94 --role-arn arn:aws:iam:: 99999999999:role/demo-roles-anywhere

Prueba Exitosa por consola, indicando el perfil de roles-anywhere en el archivo config

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.045.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.046.png)
1. # Prueba en proyecto de código Java.

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.047.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.048.png)

Prueba exitosa:

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.049.png)

![](./img/Aspose.Words.5cc0248c-1154-4c0b-8979-7ad20a3f48ef.050.png)

