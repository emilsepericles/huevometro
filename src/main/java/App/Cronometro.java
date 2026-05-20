package App;


public class Cronometro {
	
    String nombre;
    int segundosTotales;
    int segundos;
    boolean corriendo;

    public Cronometro(String nombre, int segundosTotales) {
        this.nombre = nombre;
        this.segundosTotales = segundosTotales;
        this.segundos = segundosTotales;
        this.corriendo = false;
    }
    
    public void iniciar() {
        if (this.corriendo) {
            this.corriendo = false;
        } else {
            this.corriendo = true;
        }
    }
    
    public void tick() {
        if (this.corriendo && this.segundos > 0) {
            this.segundos--;
    }
    }
    
    public void resetear() {
        this.segundos = this.segundosTotales;
        this.corriendo = false;
    }
    
    public String getTiempoFormateado() {
        if (this.segundos <= 0) {
            return "Listo!";
        }
        int minutos = this.segundos / 60;
        int segs = this.segundos % 60;
        return minutos + ":" + (segs < 10 ? "0" + segs : segs);
    }
    
    public boolean termino() {
        return this.segundos <= 0;
    }
}