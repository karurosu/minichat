# Tarea 2
# Carlos E Camacho - 1132915

# Descripción

## Compilación

El código del programa se encuentra contenido en el archivo minichat.java, las dependencias se encuentran en el paquete net.
Para compilar, se deben compilar todo los .java en el mismo lugar. Se proporcionan versiones ya compiladas.

## Uso
El programa combina los ejercicios en uno solo. El control del programa se hace a través de los parámetros de linea de comando.

Para llamar el programa:

> cd <folder del programa>
> java minichat <tipo> <protocolo> <nombre> <puerto>

Los parámetros son:
- tipo: especifica el tipo de programa, puede ser: server o proxy
- protocolo: el protocolo de red a utilizar
- nombre: el nombre del par cliente servidor, puede ser cualquier string
- puerto: el puerto base a utilizar, el programa puede utilizar mas de un puerto (leer mas abajo).

### Salida
El programa imprime la salida del programa y algunos prompts para escribir. Para todos los ejercicios el formato es:

+ Las líneas con ‘->' indican envío de una string.
+ Las líneas ‘<-' indican la recepción de una string.
+ El nombre del elemento que envía o recibe se encuentra del lado izquierdo de la flecha.
+ Cuando aparece ‘->’ el programa espera entrada del usuario. Presione enter para enviar.
+ Escribir exit ocasiona que ambas partes terminen la conexión. Puede ser usada en cualquier extremo.

Algunos ejercicios pueden escribir mas líneas dependiendo de la funcionalidad.

### Ejercicio 1:

Para llamar el ejercicio 1:

> java minichat server tcp <nombre> <puerto>

El programa abre 2 threads, una de cliente y una servidor. El servidor escucha peticiones al cliente en el puerto especificado. 
El cliente y servidor se turnan para escribir o recibir, y siempre imprimen lo que recibieron, el cliente siempre comienza escribiendo y el servidor escuchando. 

Ejemplo:

Starting server thread with name Charles-server running on tcp port 7654
Starting client thread with name Charles-client running on tcp port 7654
Starting a chat!. Type exit to close the connection
Starting a chat!. Type exit to close the connection
Charles-client->hola
Charles-server<-hola
Charles-server->adio
Charles-client<-adio
Charles-client->s
Charles-server<-s
Charles-server->exit
Exit now!
Other end disconnected!

### Ejercicio 2:

Para llamar el ejercicio 2:

> java minichat server udp <nombre> <puerto>

Similar al ejercicio 1, pero se utiliza el protocolo UDP. Para este ejercicio el programa usa el puerto especificado para el servidor y puerto+1 para el cliente.
Las strings están limitadas a 255 caracteres, introducir mas texto trunca la entrada.

Ejemplo:

Starting server thread with name Charles-server running on udp port 7654
Starting a chat!. Type exit to close the connection
Starting client thread with name Charles-client running on udp port 7655
Starting a chat!. Type exit to close the connection
Charles-client->s
Writing package to 7654
Charles-server<-s
Charles-server->d
Writing package to 7655
Charles-client<-d
Charles-client->a
Writing package to 7654
Charles-server<-a
Charles-server->e
Writing package to 7655
Charles-client<-e
Charles-client->exit
Writing package to 7654
Exit now!
Other end disconnected!

### Ejercicio 3:

Para llamar el ejercicio 3:

> java minichat proxy tcp <nombre> <puerto>

El programa crea 3 threads: un servidor, un proxy y un cliente. Toda la comunicación pasa a través del proxy que reenvía al otro extremo.
Para el protocolo TCP se usan 2 puertos: el puerto especificado su usa en el servidor, y puerto+1 en el proxy. El cliente se conecta al puerto del proxy.

Ejemplo:

Starting server thread with name Charles-server running on tcp port 7654
Starting proxy thread running on tcp port 7655
Starting a chat!. Type exit to close the connection
Starting client thread with name Charles-client running on tcp port 7655
Starting a chat!. Type exit to close the connection
Charles-client->Proxy started
hello
Proxy s<-c
Charles-server<-hello
Charles-server->yes
Proxy s->c
Charles-client<-yes
Charles-client->exit
Exit now!
Proxy s<-c
Proxy end
Other end disconnected!

La salida es muy similar a la anterior, pero el proxy imprime un mensaje de ‘Proxy s<-c’ entre cada comunicación, indicando la dirección de transmisión.
El proxy también entiende el comando exit, lo envía por el canal y termina la conexión.

### Ejercicio 4:

Para llamar el ejercicio 4:

> java minichat proxy udp <nombre> <puerto>

Funciona similar al ejercicio anterior, pero utiliza el protocolo UDP. Los puertos se utilizan:

+ Servidor: puerto
+ Proxy-Servidor: puerto + 3
+ Proxy-Cliente: puerto + 1
+ Cliente: puerto + 2

Ejemplo:

Starting server thread with name Charles-server running on udp port 7654
Starting proxy thread running on udp port 7655
Proxy started
Starting a chat!. Type exit to close the connection
Starting client thread with name Charles-client running on udp port 7656
Starting a chat!. Type exit to close the connection
Charles-client->hello
Writing package to 7655
Proxy s<-c
Writing package to 7654
Charles-server<-hello
Charles-server->udp
Writing package to 7657
Proxy s->c
Writing package to 7656
Charles-client<-udp
Charles-client->exit
Writing package to 7655
Exit now!
Proxy s<-c
Writing package to 7654
Proxy end
Other end disconnected!

# Construcción interna

El programa se encuentra formado por 5 clases principales:

## minichat 
Contiene el código de inicialización y la lógica para los diferentes modos de funcionamiento. Se encarga de crear los threads dependiendo de la configuración elegida.

Dependiendo de la configuracion:
- Server (udp o tcp): 2 ThreadHelpers, uno configurado como server y uno como client.
- Proxy (udp o tcp): 3 ThreadHelpers, uno configurado como server, uno como proxy y uno como client.

## ThreadHelper:
Es el código que inicializa el thread e inicializa la configuración de red para cada uno de los modos. Dependiendo de la configuración se encarga de inicializar los componentes. En esta clase se conectan los sockets.

## SocketWrapper:
Interfaz que define un método para leer strings y uno para escribir. Se realiza en 2 clases: UdpSocketWrapper y TcpSocketWrapper que se encargan de implementar dicha funcionalidad para cada tipo de socket. Estas clases únicamente se encargan de leer y escribir, no de realizar conexiones.

## SocketChatter
Implementa la lógica de alto nivel del intercambio de mensajes, trabaja usando sólo SocketWrappers, así que no se involucra con el mecanismo de transmisión. Esta clase implementa tanto cliente como servidor, controlado por la bandera ‘first’.

## SocketProxy
Implementa un proxy entre un cliente y un servidor, utilizando SocketWrappers para la comunicación. De esta forma, el proxy no necesita conocer el mecanismo de transporte.

Se definen ademas un par de Enums: types y protocols, usados para determinar el tipo de programa utilizado.