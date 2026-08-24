package Clase_Principal;
import EstadoSalud.EstadoSalud;
import EstadoInventario.EstadoInventario;

/**
 *
 * @author David
 */
public abstract class Animal {
    public abstract String emitirSonido();
    private String codigo;
    private String especie;
    private String habitatAsignado;
    private String fechaIngreso;
    private String nombre;
    private int edad;
    private double peso;
    private String sexo;
    private EstadoSalud estadoSalud;
    private EstadoInventario estadoInventario;

    public Animal(String codigo,String especie, String habitatAsignado, String fechaIngreso, String nombre, int edad, double peso, String sexo, 
                  EstadoSalud estadoSalud, EstadoInventario estadoInventario) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: El código no puede estar vacío.");
        }
        if (edad < 0) {
            throw new IllegalArgumentException("Error: La edad no puede ser un número negativo.");
        }
        if (peso <= 0) {
            throw new IllegalArgumentException("Error: El peso debe ser mayor a 0 kg.");
        }
        this.codigo = codigo;
        this.especie = especie;
        this.habitatAsignado = habitatAsignado;
        this.fechaIngreso = fechaIngreso;
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.sexo = sexo;
        this.estadoSalud = estadoSalud;
        this.estadoInventario = estadoInventario;
    }
// --- GETTERS (Solo consulta, no modifican) ---
    public String getCodigo() { return codigo; }
    public String getEspecie() { return especie; }
    public String getHabitatAsignado() { return habitatAsignado; }
    public String getFechaIngreso() { return fechaIngreso; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public double getPeso() { return peso; }
    public String getSexo() { return sexo; }
    public EstadoSalud getEstadoSalud() { return estadoSalud; }
    public EstadoInventario getEstadoInventario() { return estadoInventario; }

    
    // --- MÉTODOS DE DOMINIO (Cumple Punto 10) ---
    // NOTA: Se borraron setCodigo() y setFechaIngreso() (Cumple Punto 9 - Inmutabilidad)
    // Se reemplazaron los demás "setters" por métodos con nombres lógicos del Bioparque:

    public void trasladarHabitat(String nuevoHabitat) {
        if (nuevoHabitat == null || nuevoHabitat.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: El hábitat no puede estar vacío.");
        }
        this.habitatAsignado = nuevoHabitat;
    }

    public void actualizarPeso(double nuevoPeso) {
        if (nuevoPeso <= 0) {
            throw new IllegalArgumentException("Error: El peso actualizado debe ser mayor a 0 kg.");
        }
        this.peso = nuevoPeso;
    }

    public void actualizarEdad(int nuevaEdad) {
        if (nuevaEdad < 0) {
            throw new IllegalArgumentException("Error: La edad no puede ser negativa.");
        }
        this.edad = nuevaEdad;
    }

    public void registrarNovedadSalud(EstadoSalud nuevoEstado) {
        this.estadoSalud = nuevoEstado;
    }

    // Este método cumple con la política de retirar sin borrar el objeto
    public void retirarAnimal() {
        this.estadoInventario = EstadoInventario.RESERVADO; 
    }
    // Método para mostrar los datos comunes
    public void mostrarInformacion() {
        System.out.println("----------------------------------------");
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Especie: " + especie);
        System.out.println("Habitat asignado: " + habitatAsignado);
        System.out.println("Fecha de ingreso: " + fechaIngreso);
        System.out.println("Edad: " + edad);
        System.out.println("Peso: " + peso);
        System.out.println("Sexo: " + sexo);
        System.out.println("Estado de salud: " + estadoSalud);
        System.out.println("Estado de inventario: " + estadoInventario);
    }
    
}

