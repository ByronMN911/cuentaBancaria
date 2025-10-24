package com.armando.cuentaBancaria;

/*
 * Author: Byron Melo
 * Fecha y versión: 23/10/2025 Versión:1.0
 * Descripción: Esta clase denominada CuentaCorriente modela una cuenta bancaria que es una subclase de Cuenta.
 * Tiene un nuevo atributo llamado sobregiro de tipo float
 */
public class CuentaCorriente extends Cuenta {
    private float sobregiro;

    /*
     * Constructor de la clase CuentaCorriente
     * @param saldo Parámetro que define el saldo de la cuenta corriente
     * @param tasa Parámetro que define la tasa anual de interes de la cuenta corriente
     * */
    public CuentaCorriente(float saldo, float tasa) {
        super(saldo, tasa);
        this.sobregiro = 0;
    }

    /*
     * Método que recibe una cantidad de dinero a retirar y actualiza el saldo
     * de la cuenta
     * @param cantidad Parámetro que define la cantidad a retirar en una cuenta de ahorros.
     * */
    public void retirar(float cantidad) {
        // Registrar la operación como retiro
        numeroRetiros++;

        // Si hay suficiente saldo, usar el método de retiro heredado
        if (saldo >= cantidad) {
            super.retirar(cantidad);
            return;
        }

        // Si no hay suficiente cantidad de dinero a retirar en la cuenta se genera sobregiro
        float resultado = cantidad - saldo;
        // Acumular sobregiro (si ya había sobregiro se suma el nuevo sobregiro)
        sobregiro += resultado;
        // Dejar el saldo en 0 porque se retiró todo el disponible
        saldo = 0;
    }

    /*
     * Método que recibe una cantidad de dinero a consignar y actualiza el saldo
     * de la cuenta.
     * @param cantidad Parámetro que define la cantidad a consignar en una cuenta de ahorros
     * */
    public void depositar(float cantidad) {
        if (sobregiro > 0) {
            // Si evalúa si la cantidad a depositar es mayor al sobregiro
            if (cantidad >= sobregiro) {
                // El residuo es el dinero sobrante del depósito
                float residuo = cantidad - sobregiro;
                // como la cantidad depositada es mayor al sobregiro, quiere decir que se pagó todo lo que debía
                sobregiro = 0;
                // El sobrante se deposita en la cuenta usando el método heredado
                super.depositar(residuo);
            } else {
                // Este es el caso en el que aún hay una deuda a pesar de haber depositado
                sobregiro -= cantidad;
                // No toca el saldo hasta que el sobregiro esté a 0 y se registra el depósito como transacción
                numeroDepositos++;
            }
        } else {
            // No hay sobregiro, se usa el método heredado
            super.depositar(cantidad);
        }
    }

    public void extractoMensual() {
        // Misma regla de comisiones por retiros que en la clase CuentaAhorro
        if (numeroRetiros > 4) {
            // $1 por retiro extra cuando se han hecho más de 4 retiros
            comisionMensual = (numeroRetiros - 4) * 1;
        } else {
            // no hay comisión mensual
            comisionMensual = 0;
        }

        // Llamada al método heredado que aplica la comisión y el interés
        super.extractoMensual();
    }

    // Se modifica el método calcularInteres para que la cuenta corriente no genere interés
    public void calcularInteres() {
        // Intencionalmente vacío: cuentas corrientes no generan interés en esta implementación
    }

    // Se imprimen los resultados como un reporte mensual (sin String.format)
    public void imprimir() {
        System.out.println("Saldo: $" + saldo);
        System.out.println("Comisión mensual: $" + comisionMensual);
        System.out.println("Número de transacciones: " + (numeroDepositos + numeroRetiros));
        System.out.println("Valor de sobregiro: $" + sobregiro);
        System.out.println();
    }
}
