package SubClases;

import Clase_Principal.Animal;
import EstadoSalud.EstadoSalud;
import EstadoInventario.EstadoInventario;

public class Mamiferos extends Animal implements Alimentable{
    private String tipoPelaje;

    public Mamiferos(String codigo, String especie, String habitatAsignado, String fechaIngreso, String nombre, int edad, double peso, String sexo, EstadoSalud estadoSalud, EstadoInventario estadoInventario, String tipoPelaje) {
        
        // Pasa los atributos heredados al constructor de la clase Animal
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
        if (tipoPelaje == null || tipoPelaje.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: El tipo de pelaje no puede estar vacío.");
        }
        this.tipoPelaje = tipoPelaje;
    }

    // --- GETTER (Solo consulta) ---
    public String getTipoPelaje() {
        return tipoPelaje;
    }
    @Override
    public double calcularRacionDiaria() {
        return getPeso() * 0.04; // 4% del peso en comida
    }
    @Override
    public String emitirSonido() {
        return "El mamífero emite un sonido o rugido característico.";
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion(); // Llama al método del padre para imprimir lo común
        System.out.println("Categoria: Mamifero");
        System.out.println("Tipo de pelaje: " + tipoPelaje);
        System.out.println("----------------------------------------");
    }
}
