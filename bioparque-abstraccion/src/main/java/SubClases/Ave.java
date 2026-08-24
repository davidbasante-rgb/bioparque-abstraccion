package SubClases;
import Clase_Principal.Animal;
import EstadoSalud.EstadoSalud;
import EstadoInventario.EstadoInventario;
/**
 *
 * @author David
 */

public class Ave extends Animal implements Alimentable {

    // Atributos específicos
    private double envergadura;
    private boolean puedeVolar;

    public Ave(
            String codigo,
            String especie,
            String habitatAsignado,
            String fechaIngreso,
            String nombre,
            int edad,
            double peso,
            String sexo,
            EstadoSalud estadoSalud,
            EstadoInventario estadoInventario,
            double envergadura,
            boolean puedeVolar
    ) {

        super(
                codigo,
                especie,
                habitatAsignado,
                fechaIngreso,
                nombre,
                edad,
                peso,
                sexo,
                estadoSalud,
                estadoInventario
        );
        // --- PROTECCIÓN DE ENCAPSULAMIENTO ---
        if (envergadura <= 0) {
            throw new IllegalArgumentException("Error: La envergadura del ave debe ser mayor a 0 metros.");
        }

        this.envergadura = envergadura;
        this.puedeVolar = puedeVolar;
    }

    // --- GETTERS ---
    public double getEnvergadura() {
        return envergadura;
    }

    public boolean isPuedeVolar() {
        return puedeVolar;
    }

    //METODO VALIDACIÓN 
    
    public void actualizarEnvergadura(double nuevaEnvergadura) {
        if (nuevaEnvergadura <= 0) {
            throw new IllegalArgumentException("Error: La envergadura del ave debe ser mayor a 0 metros.");
        }
        this.envergadura = nuevaEnvergadura;
    }

   
    public void actualizarCapacidadVuelo(boolean puedeVolar) {
        this.puedeVolar = puedeVolar;
    }

   
    public String obtenerCapacidadVuelo() {
        if (puedeVolar) {
            return "Si";
        } else {
            return "No";
        }
    }
    @Override
    public double calcularRacionDiaria() {
        return getPeso() * 0.04; // 4% del peso en comida
    }
    @Override
    public String emitirSonido() {
        return "El ave emite un canto o graznido.";
    }
   
    // Cambiamos el nombre "mostrarAve" por "mostrarInformacion" y le ponemos @Override
   @Override
    public void mostrarInformacion() {
        super.mostrarInformacion(); // Llama al método del padre para imprimir lo común
        System.out.println("Categoria: Ave");
        System.out.println("Envergadura: " + envergadura + " metros");
        System.out.println("Puede volar: " + obtenerCapacidadVuelo());
        System.out.println("----------------------------------------");
    }
}