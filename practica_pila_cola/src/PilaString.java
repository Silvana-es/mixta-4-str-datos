public class PilaString {
    //Atributos del Stack
    String [] datos=new String[5];//Es en donde vamos a guardar los datos
    int tope; //Nos indica la posicion actual del tope
    public PilaString(){ //Constructor
        //Esto es para que cuando se inicie, podemos control
        tope=-1; // Empieza en -1 porque aún no hay ningún elemento

    }
    public void push(String dato){
        if(tope==4){
            System.out.println("NO.NO,NO, ya se lleno");
            return;
        }
        //Aumentar el tope en 10 y ahi setea el dato nuevo
        this.tope+=1;
        this.datos[tope]=dato;
    }
    //Devuelve el dato del tope
    public String peek(){
        return datos[tope];
    }
    //Quitamos el valor del tope y redicimos el tope
    public String pop(){
        String valor =  datos[tope];
        tope -=1;
        return valor;
    }
    //Devbuelve verdadero en caso de que el tope sea -1 (es decir esta vacia)
    public boolean isEmpty(){
        return tope==-1;

    }
    //Devuelve verdadero si tope es 4, es decir esta llena
    public boolean isFull(){
        return tope==4;
    }
}
