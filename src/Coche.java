import org.w3c.dom.ls.LSOutput;

public class Coche {
    //Atributos (Variables que guardan la informacion)

    private String modelo;
    private int anio;
    private String color;
    private String fabricante;

    //Constructores
    public Coche(){
    }

    public Coche(String modelo, int anio, String color){
        this.modelo = modelo;
        this.anio = anio;
        this.color = color;
        this.fabricante = "Honda";
    }

    // Metodos
    public void encender(){
        System.out.println("El coche esta encendiendo");
    }

    public void arrancar(){
        System.out.println("El coche esta arrancando");

    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getFabricante() {
        return fabricante;
    }

}



