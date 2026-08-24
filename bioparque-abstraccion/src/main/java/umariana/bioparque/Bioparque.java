/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package umariana.bioparque;

import GestionarAnimales.GestionarAnimales;
import java.util.Scanner;

/**
 *
 * @author David
 */
public class Bioparque {

    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        boolean activo = true;
        int opcion;
        GestionarAnimales Ges = new GestionarAnimales();

        System.out.println("========================================");
        System.out.println("       BIENVENIDO Al BIOPARQUE ");
        System.out.println("========================================");

        do {
            System.out.println("1========================================");
            System.out.println("           MENU DE INVENTARIO");
            System.out.println("========================================");
            System.out.println("1. Registrar nuevo animal");
            System.out.println("2. Listar todos los animales");
            System.out.println("3. Buscar animal por codigo");
            System.out.println("4. Actualizar datos de un animal");
            System.out.println("5. Retirar un animal");
            System.out.println("6. Filtrar por categoria o estado ");
            System.out.println("7. Ejecutar comportamientos");
            System.out.println("8. Ver resumen del inventario");
            System.out.println("0. Salir");
            System.out.println("========================================");
            System.out.print("Digite una opcion: ");
            opcion = Integer.parseInt(lector.nextLine());
            
            switch (opcion) {

                case 1:
                    System.out.println(" --- REGI2STRAR NUEVO ANIMAL ---");
                    Ges.RegistrarAnimal(lector);
                    break;
                case 2:
                    System.out.println(" --- LISTAR TODOS LOS ANIMALES ---");
                    Ges.listarAnimales();
                    break;
                case 3:
                    System.out.println(" --- BUSCAR ANIMAL POR CODIGO ---");
                    Ges.buscarAnimalPorCodigo(lector);
                    break;
                case 4:
                    System.out.println(" --- ACTUALIZAR DATOS DEL ANIAML ---");
                    Ges.actualizarAnimal(lector);
                    break;
                case 5:
                    System.out.println(" --- RETIRAR ANIMAL --- ");
                    Ges.retirarAnimalDelInventario(lector);
                    break;
                case 6:
                    System.out.println(" --- FILTRAR ANIMALES POR CATERGORIA O ESTADO");
                    Ges.filtrarAnimales(lector);
                    break;
                case 7:
                    System.out.println(" --- EJECUTAR COMPORTAMIENTO ---");
                    Ges.ejecutarComportamientos();
                    break;
                case 9:
                    System.out.println(" --- SALIR DEL PROGRAMA ---");
                    activo = false;
                    System.out.println("Gracias por utilizar el sistema.");
                    break;
                default:
                    System.out.println(" La opcion seleccionada no existe.");
                    break;
            }
        } while (activo);

        lector.close();
        
    }
}