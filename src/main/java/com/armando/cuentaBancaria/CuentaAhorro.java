package com.armando.cuentaBancaria;

/*
 * Autor: Byron Melo
 * Fecha y Versión: 23/10/2025 versión: 1.0
 * Descripción: Esta clase denominada CuentaAhorro modela una cuenta de ahorros
 * que es una subclase de cuenta y tiene un atributo llamado activa de tipo booleano.
 * */

public class CuentaAhorro extends Cuenta{
    /*Atributo que identifica si una cuenta está activa, lo está si
     *su saldo es mayor a 10 dólares.
     */
    private boolean activa;
    /*
     * Constructor de la clase Cuenta Ahorros
     * @param saldo Parámetro que define el saldo de la cuenta de ahorros
     * @param tasa Parámetro que define la tasa anual de interés de
     * la cuenta de ahorros
     */

    public CuentaAhorro(float saldo, float tasa){
        /*
         * Llamamos al constructor de la clase padre para inicializar los
         * parámetros del constructor de la clase hija (CuentaAhorro).
         * Esto se hace porque la super clase no tiene un constructor vacío y
         * el objeto padre debe estar inicializado antes que el objeto hijo
         * */
        super(saldo, tasa);

        //Inicializamos el atributo activa con una estructura condicional
        if(saldo<10){
            activa=false;
        } else{
            activa=true;
        }
    }

    /*
     * Método que recibe una cantidad de dinero a consignar y actualiza el saldo
     * de la cuenta.
     * @param cantidad Parámetro que define la cantidad a consignar en una cuenta de ahorros
     *
     * */
    public void depositar(float cantidad){
        if(activa){
            super.depositar(cantidad);
        }
    }

    /*
     * Método que recibe una cantidad de dinero a retirar y actualiza el saldo
     * de la cuenta
     * @param cantidad Parámetro que define la cantidad a retirar en una cuenta de ahorros.
     * */
    public void retirar(float cantidad){
        if(activa){
            super.retirar(cantidad);
        }
    }

    /*
     * Método que genera el extracto mensual de una cuenta de ahorros.
     * El extracto mensual es un reporte a la cuenta bancaria de un usuario para
     * visualizar su saldo final después de restar la comisión mensual.
     * */
    public void extractoMensual(){
        if(numeroRetiros>4){
            // Se cobra 1$ por retiro extra
            comisionMensual = (numeroRetiros - 4) * 1;
        } else{
            //No se cobra comisión si el usuario no ha hecho más de 4 retiros
            comisionMensual = 0;
        }
        super.extractoMensual();
        if(saldo<10){
            activa=false;
        } else {
            activa=true;
        }

    }

    /*
     * Método que muestra en pantalla los datos de una cuenta de ahorros
     * */
    public void imprimir(){
        System.out.println("Saldo: $"+saldo);
        System.out.println("Comisión mensual = $" +comisionMensual);
        System.out.println("Número de transacciones :"+(numeroDepositos+numeroRetiros));
        System.out.println();
    }
}

