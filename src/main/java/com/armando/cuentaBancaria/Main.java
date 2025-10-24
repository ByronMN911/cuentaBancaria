package com.armando.cuentaBancaria;

import java.util.InputMismatchException;
import java.util.Scanner;
/*
 * Author: Byron Melo
 * Fecha y versión: 23/10/2025 Versión:1.0
 * Descripción: Clase Main para interactuar por consola con CuentaAhorro y CuentaCorriente.
 * Menú con switch para que el usuario elija su tipo de cuenta y pueda depositar, retirar,
 * mostrar estado, generar extracto mensual, cambiar de cuenta y salir del programa
 */


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cuenta cuenta = null;
        boolean salirPrograma = false;

        System.out.println("=== Bienvenido al Banco ===");

        // Bucle principal del programa, se repite hasta que el usuario decida salir
        while (!salirPrograma) {
            System.out.println();
            System.out.println("Seleccione el tipo de cuenta a crear:");
            System.out.println("1. Cuenta de Ahorros");
            System.out.println("2. Cuenta Corriente");
            System.out.println("3. Salir");
            System.out.print("Opción: ");

            // lectura segura del número ingresado
            int opcionTipo = readInt(sc);

            // Menú principal donde el usuario elige el tipo de cuenta o salir
            switch (opcionTipo) {
                case 1:
                    cuenta = crearCuentaAhorro(sc);
                    if (cuenta != null) {
                        // entra al menú de operaciones
                        menuCuenta(sc, cuenta);
                    }
                    break;
                case 2:
                    cuenta = crearCuentaCorriente(sc);
                    if (cuenta != null) {
                        menuCuenta(sc, cuenta);
                    }
                    break;
                case 3:
                    System.out.println("Saliendo del programa ...");
                    // termina el bucle principal
                    salirPrograma = true;
                    break;
                default:
                    System.out.println("Opción no válida, intente de nuevo.");
            }
        }

        // cerramos el Scanner
        sc.close();
    }

    /*
     * Método para crear una cuenta de ahorros pidiendo al usuario el saldo y la tasa anual.
     * Retorna un objeto de tipo CuentaAhorro.
     */
    private static Cuenta crearCuentaAhorro(Scanner sc) {
        System.out.println("--- Crear Cuenta de Ahorros ---");
        float saldo = readFloatWithPrompt(sc, "Ingrese el saldo inicial: ");
        float tasa = readFloatWithPrompt(sc, "Ingrese la tasa anual (por ejemplo 12): ");
        CuentaAhorro ca = new CuentaAhorro(saldo, tasa);
        System.out.println("Cuenta de Ahorros creada correctamente.");
        return ca;
    }

    /*
     * Método para crear una cuenta corriente pidiendo el saldo y la tasa anual.
     * Retorna un objeto de tipo CuentaCorriente.
     */
    private static Cuenta crearCuentaCorriente(Scanner sc) {
        System.out.println("--- Crear Cuenta Corriente ---");
        float saldo = readFloatWithPrompt(sc, "Ingrese el saldo inicial: ");
        float tasa = readFloatWithPrompt(sc, "Ingrese la tasa anual (si no aplica ponga 0): ");
        CuentaCorriente cc = new CuentaCorriente(saldo, tasa);
        System.out.println("Cuenta Corriente creada correctamente.");
        return cc;
    }

    /*
     * Método que muestra el menú de operaciones para una cuenta ya creada.
     * Permite depositar, retirar, ver el estado, generar extracto o volver al menú principal.
     */
    private static void menuCuenta(Scanner sc, Cuenta cuenta) {
        boolean volverMenuPrincipal = false;

        while (!volverMenuPrincipal) {
            System.out.println();
            System.out.println("=== Menú de la cuenta ===");
            System.out.println("1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Mostrar saldo y detalles");
            System.out.println("4. Generar extracto mensual");
            System.out.println("5. Cambiar de cuenta");
            System.out.println("6. Salir del programa");
            System.out.print("Opción: ");

            int opcion = readInt(sc);

            // Estructura switch para manejar las operaciones disponibles
            switch (opcion) {
                case 1:
                    // opción para realizar un depósito
                    float cantidadDep = readFloatWithPrompt(sc, "Ingrese la cantidad a depositar: ");
                    cuenta.depositar(cantidadDep);
                    System.out.println("Depósito realizado.");
                    break;
                case 2:
                    // opción para realizar un retiro
                    float cantidadRet = readFloatWithPrompt(sc, "Ingrese la cantidad a retirar: ");
                    cuenta.retirar(cantidadRet);
                    System.out.println("Retiro procesado permitido por la cuenta.");
                    break;
                case 3:
                    // muestra el estado actual de la cuenta
                    System.out.println("--- Estado actual de la cuenta ---");
                    if (cuenta instanceof CuentaAhorro) {
                        ((CuentaAhorro) cuenta).imprimir();
                    } else if (cuenta instanceof CuentaCorriente) {
                        ((CuentaCorriente) cuenta).imprimir();
                    } else {
                        // caso de seguridad si se tratara de otra clase
                        System.out.println("Saldo: $" + cuenta.saldo);
                        System.out.println("Comisión mensual: $" + cuenta.comisionMensual);
                        System.out.println("Número de transacciones: " + (cuenta.numeroDepositos + cuenta.numeroRetiros));
                        System.out.println();
                    }
                    break;
                case 4:
                    // genera el extracto mensual (aplica comisión e interés)
                    cuenta.extractoMensual();
                    System.out.println("Extracto mensual generado.");
                    // muestra los datos actualizados después del extracto
                    if (cuenta instanceof CuentaAhorro) {
                        ((CuentaAhorro) cuenta).imprimir();
                    } else if (cuenta instanceof CuentaCorriente) {
                        ((CuentaCorriente) cuenta).imprimir();
                    }
                    break;
                case 5:
                    // vuelve al menú principal para elegir otro tipo de cuenta
                    System.out.println("Volviendo al menú principal para elegir o crear otra cuenta.");
                    volverMenuPrincipal = true;
                    break;
                case 6:
                    // finaliza el programa por completo
                    System.out.println("Saliendo del programa...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opción no válida, intente de nuevo.");
            }
        }
    }

// ---------------- Métodos auxiliares para validar entradas ----------------

    /*
     * Método para leer números enteros de forma segura, evitando errores por entradas inválidas.
     */
    private static int readInt(Scanner sc) {
        while (true) {
            try {
                int val = sc.nextInt();
                // limpiar el salto de línea
                sc.nextLine();
                return val;
            } catch (InputMismatchException e) {
                System.out.print("Entrada inválida, ingrese un número entero: ");
                // limpiar el buffer
                sc.nextLine();
            }
        }
    }

    /*
     * Método para leer números decimales (float) de forma segura con un mensaje personalizado.
     */
    private static float readFloatWithPrompt(Scanner sc, String prompt) {
        System.out.print(prompt);
        while (true) {
            try {
                float val = sc.nextFloat();
                // limpiar el salto de línea
                sc.nextLine();
                return val;
            } catch (InputMismatchException e) {
                System.out.print("Entrada inválida, ingrese un número (por ejemplo 100 ): ");
                // limpiar el buffer
                sc.nextLine();
            }
        }
    }

}
