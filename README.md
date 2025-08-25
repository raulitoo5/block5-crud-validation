
En este proyecto tengo application.properties donde la base de datos la tengo en un archivo físico
y después tengo el archivo application-test.properties que es el archivo que se ejecuta cuando realizamos los tests.
En este archivo nuestra base de datos se encuentra en memoria.

Para ejectuar la aplicación en modo producción (modo normal con la bd en físico) entramos en el main y le damos a run 
en el IDE. 
Para ejecutar la aplicación en modo test lo hacemos a través de Mave. En la terminal de Maven ejecutamos: mvn test.
Para que esto funciona a parte de crear el archivo application-test.properties también he tenido que usar la anotación @ActiveProfiles("test")


En este punto me he dado cuenta que lo que estaba haciendo estaba mal por lo que todo lo que he explicado arriba
no era necesario ya que me piden test sobre el servicio de persona (tests unitarios) y yo estaba haciendo tests de integración. 
Con los tests unitarios lo único que tenemos que comprobar es que el servicio llame correctamente al repo y devuelva lo esperado.
No hay que comprobar que por ejemplo se inserte la persona en la base de datos (eso serían test de integración).


#PARTE DE SONARQUBE
Al principio la parte de coverage me aparecía un 0% y me he dado cuenta que para que se ejecute esa parte
tengo que usar jaCoCo (java Code Coverage). Para ello simplemente añado el plugin en el pom.xml

![Analisis sonar](Images/Sonar.png)

