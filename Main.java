// Universidad del Valle de Guatemala
// CC2008 – Introducción a la Programación Orientada a Objetos
// Ejercicio 3 – Arreglos Dinámicos
// Autor: Ricardo Alejandro Escobar Cabrera - 25891
// Descripción: Clase principal del sistema

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GimnasioGestor gestor = new GimnasioGestor();
        int opcion;

        do {
            System.out.println("\n=== MENU DEL GIMNASIO ===");
            System.out.println("1. Registrar miembro");
            System.out.println("2. Registrar entrenador");
            System.out.println("3. Registrar rutina");
            System.out.println("4. Asignar rutina a miembro");
            System.out.println("5. Asignar entrenador a miembro");
            System.out.println("6. Ver reporte general");
            System.out.println("7. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar 

            switch (opcion) {
                case 1:
                    // Registrar miembro
                    System.out.print("ID del miembro: ");
                    int idM = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombreM = sc.nextLine();
                    System.out.print("Edad: ");
                    int edad = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Membresía: ");
                    String membresia = sc.nextLine();
                    gestor.registrarMiembro(new Miembro(idM, nombreM, edad, membresia));
                    System.out.println("Miembro registrado con éxito.");
                    break;

                case 2:
                    // Registrar entrenador
                    System.out.print("ID del entrenador: ");
                    int idE = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombreE = sc.nextLine();
                    System.out.print("Especialidad: ");
                    String esp = sc.nextLine();
                    gestor.registrarEntrenador(new Entrenador(idE, nombreE, esp));
                    System.out.println("Entrenador registrado con éxito.");
                    break;

                case 3:
                    // Registrar rutina
                    System.out.print("ID de la rutina: ");
                    int idR = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombreR = sc.nextLine();
                    System.out.print("Descripción: ");
                    String desc = sc.nextLine();
                    System.out.print("Nivel: ");
                    String nivel = sc.nextLine();
                    gestor.registrarRutina(new Rutina(idR, nombreR, desc, nivel));
                    System.out.println("Rutina registrada con éxito.");
                    break;

                case 4:
                    // Asignar rutina a miembro
                    System.out.print("ID del miembro: ");
                    int idM2 = sc.nextInt();
                    System.out.print("ID de la rutina: ");
                    int idR2 = sc.nextInt();
                    if (gestor.asignarRutinaAMiembro(idM2, idR2)) {
                        System.out.println("Rutina asignada correctamente.");
                    } else {
                        System.out.println("Error: miembro o rutina no encontrados.");
                    }
                    break;

                case 5:
                    // Asignar entrenador a miembro
                    System.out.print("ID del miembro: ");
                    int idM3 = sc.nextInt();
                    System.out.print("ID del entrenador: ");
                    int idE2 = sc.nextInt();
                    if (gestor.asignarEntrenadorAMiembro(idM3, idE2)) {
                        System.out.println("Entrenador asignado correctamente.");
                    } else {
                        System.out.println("Error: miembro o entrenador no encontrados.");
                    }
                    break;

                case 6:
                    // Generar reporte
                    Reporte rep = new Reporte(
                        gestor.rutinaMasPopular(),
                        gestor.totalRutinasActivas(),
                        gestor.entrenadorConMasAlumnos()
                    );
                    System.out.println("\n=== REPORTE GENERAL ===");
                    System.out.println(rep.generarReporteGeneral());
                    break;

                case 7:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        } while (opcion != 7);
    }
}
