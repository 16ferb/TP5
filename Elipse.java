/**
 * Representa una elipse en el plano cartesiano.
 * Una elipse se define por su centro, su semieje mayor y su semieje menor.
 * 
 * @author (tu nombre)
 * @version (versión o fecha)
 */
public class Elipse
{
    private double sEjeMayor; 
    private double sEjeMenor; 
    private Punto centro;     
    
    // Setters
    private void setsEjeMayor(double p_sEjeMayor){
        this.sEjeMayor = p_sEjeMayor;
    }
    
    private void setsEjeMenor(double p_sEjeMenor){
        this.sEjeMenor = p_sEjeMenor;
    }

    private void setCentro(Punto p_centro){
        this.centro = p_centro;
    }
    
    // Getters
    public double getsEjeMayor(){
        return this.sEjeMayor;
    }
    
    public double getsEjeMenor(){
        return this.sEjeMenor;
    }
    
    public Punto getCentro(){
        return this.centro;
    }
    
    // Métodos
    public String nombreFigura(){
        return "*****Elipse*****";
    }
    
    /**
    * Muestra todas las características de la elipse
    */
   public void caracteristicas(){
       System.out.println("****** Elipse ******");
       System.out.println("Centro: (" + this.centro.getX() + ", " + this.centro.getY() + 
                          ") - Semieje Mayor: " + this.getsEjeMayor() + 
                          " - Semieje Menor: " + this.getsEjeMenor());
       System.out.println("Superficie: " + this.superficie());
   }
   
    /**
    * Calcula la superficie de la elipse: PI * a * b
    * donde a = semieje mayor y b = semieje menor
    */
   public double superficie(){
       return Math.PI * this.sEjeMayor * this.sEjeMenor;
   }
   
   /**
    * Desplaza la elipse sumando dx y dy a su centro
    * @param p_dx valor en x
    * @param p_dy valor en y
    */
   public void desplazar(double p_dx, double p_dy){
       this.centro.desplazar(p_dx, p_dy);
   }

   /**
    * Calcula la distancia entre el centro de esta elipse y otra
    */
   public double distanciaA(Elipse otroElipse){
       return this.centro.distanciaA(otroElipse.getCentro());
   }
   
   /**
    * Retorna la elipse con mayor superficie entre esta y otra
    */
   public Elipse elMayor(Elipse otroElipse){
       if(this.superficie() >= otroElipse.superficie()){
           return this;
       } else {
           return otroElipse;
       }
   }
}
