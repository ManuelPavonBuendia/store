Para hacer pruebas con los archivos de la carpeta `scripts/api-tests` usar los siguientes comandos en la terminal

```bash
cd scripts/api-tests/
source env.sh
```
>Esto es para prepararlo

Y luego para ejecutar las pruebas se usan uno de los 2 siguientes comandos

```bash
source ./env.sh && ./test-pokemon.sh
source ./env.sh && ./test-pokemon-httpie.sh
```
> Ambos archivos afectan a los mismos elementos, por lo que si se ejecutan de nuevo algunos métodos como el DELETE daran error o resultados inesperados, para probar el otro archivo es necesario reiniciar el programa