package GestionarAnimales;

import Clase_Principal.Animal;
import SubClases.Mamiferos;
import SubClases.Ave;
import SubClases.Reptil;
import EstadoSalud.EstadoSalud;
import EstadoInventario.EstadoInventario;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author David
 */
public class GestionarAnimales {
    private ArrayList<Animal> misAnimales = new ArrayList<>();
    
    public void RegistrarAnimal(Scanner lector) {
        System.out.println("        Registrar animal");

        System.out.println("1. Mamifero");
        System.out.println("2. Reptil");
        System.out.println("3. Ave");
        System.out.print("Seleccione la categoria: ");

        int categoria = Integer.parseInt(lector.nextLine());

        // Verificar opcion correcta
        if (categoria < 1 || categoria > 3) {
            System.out.println("La categoria seleccionada no existe.");
            return;
        }

        try {
            System.out.println("Datos del animal");

            System.out.print("Digite el codigo: ");
            String codigo = lector.nextLine();

            if (existeCodigo(codigo)) {
                System.out.println("Error: El código '" + codigo + "' ya está registrado en el inventario.");
                return; 
            }

            System.out.print("Digite la especie: ");
            String especie = lector.nextLine();

            System.out.print("Digite el habitat asignado: ");
            String habitatAsignado = lector.nextLine();

            System.out.print("Digite la fecha de ingreso: ");
            String fechaIngreso = lector.nextLine();

            System.out.print("Digite el nombre: ");
            String nombre = lector.nextLine();

            System.out.print("Digite la edad: ");
            int edad = Integer.parseInt(lector.nextLine());

            System.out.print("Digite el peso en kilogramos: ");
            double peso = Double.parseDouble(lector.nextLine());

            System.out.print("Digite el sexo: ");
            String sexo = lector.nextLine();

            System.out.print("Digite el estado de salud (BUENO, REGULAR, CRITICO): ");
            EstadoSalud estadoSalud = EstadoSalud.valueOf(lector.nextLine().toUpperCase());

            System.out.print("Digite el estado de inventario (DISPONIBLE, CUARENTENA, RESERVADO): ");
            EstadoInventario estadoInventario = EstadoInventario.valueOf(lector.nextLine().toUpperCase());

            switch (categoria) {
                case 1 -> {
                    System.out.println("--- DATOS DEL MAMIFERO ---");
                    System.out.print("Digite el tipo de pelaje: ");
                    String tipoPelaje = lector.nextLine();

                    Mamiferos miMamifero = new Mamiferos(
                            codigo, especie, habitatAsignado, fechaIngreso,
                            nombre, edad, peso, sexo, estadoSalud, estadoInventario, tipoPelaje
                    );
                    misAnimales.add(miMamifero);
                    System.out.println("Mamifero registrado correctamente.");
                }

                case 2 -> {
                    System.out.println("    DATOS DEL REPTIL    ");
                    System.out.print("Digite el tipo de escamas: ");
                    String tipoEscamas = lector.nextLine();

                    System.out.print("Digite el tipo de sangre: ");
                    String tipoSangre = lector.nextLine();

                    Reptil miReptil = new Reptil(
                            codigo, especie, habitatAsignado, fechaIngreso,
                            nombre, edad, peso, sexo, estadoSalud, estadoInventario, tipoEscamas, tipoSangre
                    );
                    misAnimales.add(miReptil);
                    System.out.println("Reptil registrado correctamente.");
                }

                case 3 -> {
                    System.out.println("    DATOS DEL AVE    ");
                    System.out.print("Digite la envergadura en metros: ");
                    double envergadura = Double.parseDouble(lector.nextLine());

                    System.out.print("¿El ave puede volar? (true/false): ");
                    boolean puedeVolar = Boolean.parseBoolean(lector.nextLine());

                    Ave miAve = new Ave(
                            codigo, especie, habitatAsignado, fechaIngreso,
                            nombre, edad, peso, sexo, estadoSalud, estadoInventario, envergadura, puedeVolar
                    );
                    misAnimales.add(miAve);
                    System.out.println("Ave registrada correctamente.");
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR DE VALIDACIÓN: " + e.getMessage());
            System.out.println("El animal no fue registrado. Intente nuevamente.");
        } catch (Exception e) {
            System.out.println("ERROR DE ENTRADA: Ha digitado un valor con formato incorrecto.");
            System.out.println("Operación de registro cancelada.");
        }
    }

    public void listarAnimales() {
        if (misAnimales.isEmpty()) {
            System.out.println("No existen animales registrados.");
            return;
        }

        System.out.println("========================================");
        System.out.println("          ANIMALES REGISTRADOS          ");
        System.out.println("========================================");

        for (Animal animal : misAnimales) {
            animal.mostrarInformacion();
            System.out.println();
        }

        System.out.println("Total de animales registrados: " + misAnimales.size());
    }

    public void buscarAnimalPorCodigo(Scanner lector) {
        System.out.println("========================================");
        System.out.println("       BUSCAR ANIMAL POR CODIGO         ");
        System.out.println("========================================");

        if (misAnimales.isEmpty()) {
            System.out.println("No existen animales registrados.");
            return;
        }

        System.out.print("Digite el codigo del animal: ");
        String codigoBuscado = lector.nextLine();

        for (Animal animal : misAnimales) {
            if (animal.getCodigo().equalsIgnoreCase(codigoBuscado)) {
                System.out.println("Animal encontrado:");
                animal.mostrarInformacion();
                return;
            }
        }

        System.out.println("No se encontro un animal con el codigo: " + codigoBuscado);
    }

    private boolean existeCodigo(String codigoABuscar) {
        for (Animal animal : misAnimales) {
            if (animal.getCodigo().equalsIgnoreCase(codigoABuscar)) {
                return true; 
            }
        }
        return false; 
    }
    public void actualizarAnimal(Scanner lector) {
        System.out.println("========================================");
        System.out.println("         ACTUALIZAR DATOS ANIMAL        ");
        System.out.println("========================================");

        if (misAnimales.isEmpty()) {
            System.out.println("No existen animales registrados.");
            return;
        }

        System.out.print("Digite el codigo del animal a actualizar: ");
        String codigoBuscado = lector.nextLine();

        Animal animalEncontrado = null;
        for (Animal animal : misAnimales) {
            if (animal.getCodigo().equalsIgnoreCase(codigoBuscado)) {
                animalEncontrado = animal;
                break;
            }
        }

        if (animalEncontrado == null) {
            System.out.println("No se encontro un animal con el codigo: " + codigoBuscado);
            return;
        }

        System.out.println("\n¿Qué desea actualizar?");
        System.out.println("1. Cambiar Habitat");
        System.out.println("2. Actualizar Peso");
        System.out.print("Seleccione una opcion: ");
        
        try {
            int opc = Integer.parseInt(lector.nextLine());
            switch (opc) {
                case 1 -> {
                    System.out.print("Digite el nuevo habitat: ");
                    String nuevoHabitat = lector.nextLine();
                    animalEncontrado.trasladarHabitat(nuevoHabitat);
                    System.out.println("Habitat actualizado correctamente.");
                }
                case 2 -> {
                    System.out.print("Digite el nuevo peso en kg: ");
                    double nuevoPeso = Double.parseDouble(lector.nextLine());
                    animalEncontrado.actualizarPeso(nuevoPeso);
                    System.out.println("Peso actualizado correctamente.");
                }
                default -> System.out.println("Opcion no valida.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR DE VALIDACIÓN: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ERROR DE ENTRADA: Formato incorrecto.");
        }
    }
    public void retirarAnimalDelInventario(Scanner lector) {
        System.out.println("========================================");
        System.out.println("           RETIRAR ANIMAL               ");
        System.out.println("========================================");

        if (misAnimales.isEmpty()) {
            System.out.println("No existen animales registrados.");
            return;
        }

        System.out.print("Digite el codigo del animal a retirar: ");
        String codigoBuscado = lector.nextLine();

        for (Animal animal : misAnimales) {
            if (animal.getCodigo().equalsIgnoreCase(codigoBuscado)) {
                animal.retirarAnimal(); // Cambia el estado de inventario de forma segura
                System.out.println("El animal con codigo " + codigoBuscado + " ha sido retirado del inventario exitosamente.");
                return;
            }
        }

        System.out.println("No se encontro un animal con el codigo: " + codigoBuscado);
    }
    public void filtrarAnimales(Scanner lector) {
        System.out.println("========================================");
        System.out.println("         FILTRAR ANIMALES               ");
        System.out.println("========================================");

        if (misAnimales.isEmpty()) {
            System.out.println("No existen animales registrados.");
            return;
        }

        System.out.println("1. Filtrar por Categoria (Mamifero, Reptil, Ave)");
        System.out.println("2. Filtrar por Estado de Salud (BUENO, REGULAR, CRITICO)");
        System.out.print("Seleccione una opcion de filtro: ");

        try {
            int tipoFiltro = Integer.parseInt(lector.nextLine());
            boolean encontrado = false;

            if (tipoFiltro == 1) {
                System.out.print("Ingrese la categoria a buscar (Mamiferos / Reptil / Ave): ");
                String cat = lector.nextLine().trim();

                for (Animal animal : misAnimales) {
                    // Usamos instanceof para verificar la clase real
                    boolean coincide = switch (cat.toLowerCase()) {
                        case "mamifero", "mamiferos" -> animal instanceof SubClases.Mamiferos;
                        case "reptil" -> animal instanceof SubClases.Reptil;
                        case "ave", "aves" -> animal instanceof SubClases.Ave;
                        default -> false;
                    };

                    if (coincide) {
                        animal.mostrarInformacion();
                        encontrado = true;
                    }
                }
            } else if (tipoFiltro == 2) {
                System.out.print("Ingrese el estado de salud: ");
                String estado = lector.nextLine().trim().toUpperCase();

                for (Animal animal : misAnimales) {
                    if (animal.getEstadoSalud().name().equalsIgnoreCase(estado)) {
                        animal.mostrarInformacion();
                        encontrado = true;
                    }
                }
            } else {
                System.out.println("Opcion de filtro no valida.");
                return;
            }

            if (!encontrado) {
                System.out.println("No se encontraron animales con ese criterio.");
            }

        } catch (Exception e) {
            System.out.println("Error al procesar el filtro.");
        }
    }
    public void ejecutarComportamientos() {
        System.out.println("========================================");
        System.out.println("      EJECUTAR COMPORTAMIENTOS          ");
        System.out.println("========================================");

        if (misAnimales.isEmpty()) {
            System.out.println("No existen animales registrados.");
            return;
        }

        for (Animal animal : misAnimales) {
            System.out.println("Animal: " + animal.getNombre() + " (" + animal.getEspecie() + ")");
            
            
            System.out.println(" > Sonido: " + animal.emitirSonido());

            // Verificamos si implementa la interfaz Alimentable para calcular su comida
            if (animal instanceof SubClases.Alimentable alimentable) {
                System.out.println(" > Racion diaria de comida: " + alimentable.calcularRacionDiaria() + " kg");
            }
            System.out.println("----------------------------------------");
        }
    }
}
