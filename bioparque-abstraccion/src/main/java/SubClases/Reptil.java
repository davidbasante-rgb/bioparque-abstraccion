package SubClases;
import Clase_Principal.Animal;
import EstadoSalud.EstadoSalud;
import EstadoInventario.EstadoInventario;

public class Reptil extends Animal {


    private String tipoEscamas;
    private String tipoSangre;

    /**
     *
     * @param tipoEscamas
     * @param tipoSangre
     * @param codigo
     * @param especie
     * @param habitatAsignado
     * @param fechaIngreso
     * @param nombre
     * @param edad
     * @param peso
     * @param sexo
     * @param estadoSalud
     * @param estadoInventario
     */
    public Reptil(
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
            String tipoEscamas,
            String tipoSangre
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
        if (tipoEscamas == null || tipoEscamas.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: El tipo de escamas no puede estar vacío.");
        }
        if (tipoSangre == null || tipoSangre.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: El tipo de sangre no puede estar vacío.");
        }

        this.tipoEscamas = tipoEscamas;
        this.tipoSangre = tipoSangre;
    }

    //GETTERS
    public String getTipoEscamas() {
        return tipoEscamas;
    }

    public String getTipoSangre() {
        return tipoSangre;
    }
    
    @Override
    public String emitirSonido() {
        return "El reptil emite un seseo o silbido.";
    }


    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion(); // Llama al método del padre para imprimir lo común
        System.out.println("Categoria: Reptil");
        System.out.println("Tipo de escamas: " + tipoEscamas);
        System.out.println("Tipo de sangre: " + tipoSangre);
        System.out.println("----------------------------------------");
    }
}

