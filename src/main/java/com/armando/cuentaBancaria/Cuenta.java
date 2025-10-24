package com.armando.cuentaBancaria;

/*
 * author: Byron Melo
 * Fecha y versión: 23/10/2025 Versión:1.0
 * Descripción: Implementamos una clase cuenta que va a tener los
 * siguientes atributos: saldo tipo flotante se inicializa en 0
 * número de consignaciones tipo entero, número de retiros tipo entero,
 * tasa anual tipo flotante, comisión mensual inicializada en 0
 */

public class Cuenta {
    //atributo saldo
    protected float saldo;
    //atributo depósito
    protected int numeroDepositos = 0;
    //atributo número de retiros
    protected int numeroRetiros = 0;
    //atributo de tasa anual
    protected float tasaAnual;
    //comisión mensual
    protected float comisionMensual = 0;

    /*
     * Constructor de la clase Cuenta
     * @param saldo Parámetro que define el saldo de la cuenta
     * @param tasa anual Parámetro que define la tasa anual del
     * interés de la cuenta
     */

    public Cuenta(float saldo, float tasaAnual){
        this.saldo = saldo;
        this.tasaAnual= tasaAnual;
    }

    /*
     * El método depositar recibe una cantidad de dinero a
     * depositar y actualiza el saldo.
     * @param cantidad es un Parámetro, el monto que el usuario va
     * a depositar en su cuenta.
     */

    public void depositar(float cantidad){
        //Actualizar el saldo
        saldo = cantidad + saldo;
        //Actualizo el número de depósitos
        numeroDepositos += 1; //Otra opción puede ser numeroDepositos++;
    }

    /*
     * El método retirar recibe como parámetro una cantidad de dinero
     * que se descuenta del saldo del usuario y actualiza el saldo.
     * @param cantidad Parámetro que define el monto a retirar de la cuenta.
     */

    public void retirar(float cantidad){
        //actualizo el saldo
        float nuevoSaldo = saldo - cantidad;
        /*
         *Creo una condición que me permita verificar si el monto a
         * retirar no sobrepase la cantidad total del saldo
         * */
        if(nuevoSaldo>=0){
            saldo = nuevoSaldo;
            numeroRetiros += 1;
        } else {
            System.out.println("El monto a retirar es mayor al saldo de la cuenta");
        }
    }

    /*
     * El método calcularInteres permite calcular el interés mensual que recibe el
     * usuario en su cuenta como abono cada mes.
     * */

    public void calcularInteres(){
        //Tasa mensual: cantidad que el banco paga a un usuario cada mes
        float tasaMensual = tasaAnual/12;
        //Interes mensual: cantidad a sumar al saldo de la cuenta
        float interesMensual = saldo * (tasaMensual/100);
        //Actualizamos el saldo de la cuenta
        saldo = saldo + interesMensual;
    }

    /**
     * Método para generar el extracto mensual que resta la comision mensual al saldo
     * de un usuario y llama al método calcularInteres() para calcular el interes mensual
     */

    public void extractoMensual(){
        saldo = saldo - comisionMensual;
        calcularInteres();
    }
}
