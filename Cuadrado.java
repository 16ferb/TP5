
/**
 * Write a description of class Cuadrado here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Cuadrado extends Rectangulo
{
    private double lado;
    
    public Cuadrado(Punto p_origen, double p_ancho, double p_alto, double p_lado){
        super(p_origen, p_ancho, p_alto);
        this.setLado(p_lado);
    }
    
    //Setters
    private void setLado(double p_lado){
        this.lado = p_lado;
    }
    
    //Getters
    public double getLado(){
        return this.lado;
    }
    
    //Metodos
    public String nombreFigura(){
        return "*****Cuadrado*****";
    }
    
    public void caracteristicas(){
        this.nombreFigura();
        System.out.println("Origen: " + super.getOrigen() + "Lado: " + this.getLado());
        System.out.println("Superficie: " + super.superficie() + "Perimetro: " + super.perimetro());
    }
}