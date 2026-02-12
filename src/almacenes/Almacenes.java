/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package almacenes;

    import java.util.Scanner;
/**
 * PROGRAMA: ALMACENES
 * Programa que solicite al usuario un número de almacenes a gestionar, y una vez introducido, 
 * que solicite la cantidad de materiales contenidos en cada almacén. 
 * Una vez introducidas todas las cantidades, el programa deberá recibir un número de almacén de origen 
 * y un número de almacén destino, y una cantidad de materiales a transportarse.
 * Por cada transporte se deberá listar los nuevos contenidos de materiales de cada almacén. 
 * El programa finalizará cuando el número de almacén de origen sea cero, mostrando el listado final de materiales en cada almacén. 
 * Deberá validar que no se puedan transportar más materiales de los contenidos en el almacén de origen.
 * 
 * @author SigkillDan01
 */
public class Almacenes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner dato = new Scanner(System.in);
        // Ingreso del número de almacenes a gestionar
        int gestionar;
        System.out.print("➤ INGRESE EL NÚMERO DE ALMACENES A GESTIONAR: ");
        gestionar = dato.nextInt();
        int materiales[] = new int[gestionar];
        int almacen_origen;
        int almacen_destino;
        int transportar;
        
        boolean finalizar = false;
        // Ingreso del número que contendrá cada almacén a gestionar
        for (int i = 0; i < gestionar; i++) {
            int contador = i + 1;
            System.out.print("➤ INGRESE EL NÚMERO DE MATERIALES QUE CONTIENE EL ALMACÉN NÚMERO " + contador + " : ");
            materiales[i] = dato.nextInt(); }
        // Se imprime en pantalla el listado de los almacenes y la cantidad de materiales que tendrá cada almacén 
        System.out.print ("\n➤➤➤ LISTADO DE ALMACENES ◀◀◀ \n");
        for (int i = 0; i < gestionar; i++) {
            int contador = i + 1;
            System.out.println("    ➤ EN EL ALMACÉN NÚMERO " + contador + " CONTIENE LA CANTIDAD DE " + materiales[i] + " MATERIALES"); }
        // Proceso del transporte de materiales del almacén origen al almacén dsetino
        while(!finalizar) {
            System.out.println("\n➤➤➤ TRANSPORTE DE MATERIALES ◀◀◀");
            System.out.println("    ➤ SI NO DESEA REALIZAR NINGÚN MOVIMIENTO EN LOS ALMACENES, POR FAVOR INGRESE EL NÚMERO 0 PARA FINALIZAR EL PROGRAMA");
            System.out.print("➤ INGRESE EL NÚMERO DEL ALMACÉN ORIGEN: ");
            almacen_origen = dato.nextInt();
            // Se valida el 0 como finalización del programa, 
            // Así se imprimirá en pantalla el listado final de los almacenes y sus respectivos contenido de material para cada almacén
            if (almacen_origen == 0) {
                System.out.print("\n➤➤➤ LISTADO FINAL DE ALMACENES ◀◀◀ \n");
                for(int i = 0; i < gestionar; i++) {
                    int contador = i + 1;
                    System.out.println("    ➤ EN EL ALMACÉN NÚMERO " + contador + " CONTIENE LA CANTIDAD DE " + materiales[i] + " MATERIALES"); }
                finalizar = true;
                break; }
            System.out.print("➤ INGRESE EL NÚMERO DEL ALMACÉN DESTINO: ");
            almacen_destino = dato.nextInt();
            System.out.print("➤ INGRESE EL NÚMERO DE CANTIDAD DE MATERIALES QUE DESEA TRANSPORTAR DEL ALMACÉN ORIGEN AL ALMACÉN DESTINO: ");
            transportar = dato.nextInt();
            int origen = almacen_origen - 1;
            int destino = almacen_destino - 1;
            if (transportar > materiales[origen]) {
                System.out.println("\n    ➤ ERROR, INSUFICIENTES MATERIALES PARA MOVER DEL ALMACÉN ORIGEN AL ALMACÉN DESTINO"); }
            else {
                materiales[origen] = materiales[origen] - transportar;
                materiales[destino] = materiales[destino] + transportar;
                System.out.print("\n➤➤➤ LISTADO DE ALMACENES ◀◀◀ \n");
                for (int i = 0; i < gestionar; i++) {
                    int numeroa = i + 1;
                    System.out.println("    ➤ EN EL ALMACÉN NÚMERO " + numeroa + " CONTIENE LA CANTIDAD DE " + materiales[i] + " MATERIALES"); }
            }
        }
    } 
}
