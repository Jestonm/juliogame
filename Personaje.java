
//Base del codigo
abstract  class Animal {
    protected String nombre;
    private int lvl;
    private int hp;
    private int dano;
    private int velocidad;
    private int movimiento;
    protected String ataque;
    private String obj;
    private String debuff;
    private String buff;

    //definicion de propiedades
    public Animal (String nombre, int lvl, int hp, int dano, int velocidad, int movimiento,  ataque, String obj, String debuff, String buff){
        this.nombre =  nombre;
        this.lvl = lvl;
        this.hp = hp;
        this.dano = dano;
        this.velocidad = velocidad;
        this.movimiento = movimiento;
        this.ataque = ataque;
        this.obj = obj;
        this.debuff = debuff;
        this.buff = buff;



    }

    //el primer metodo del codigo
    public void mostrarInfo() {
        System.out.println("nombre" + nombre + "lvl" + lvl + hp + "hp" + dano + "dano" + velocidad + "velocidad" + movimiento + "movimiento" + ataque + "ataque" + objeto + "objeto" + debuff + "debuff" + buff + "buff");
    
    }
    
    //Destructor
    @Override
    protected void finalize () throws  Throwable{
        super.finalize();
    }
}

//Programa principal
public class Personaje{
    public static void main(String[] args) {
        
    }
}
