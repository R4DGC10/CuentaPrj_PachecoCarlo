import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalCuenta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Cuenta> cuentas = new ArrayList<>();
        int cuentaActual = -1;

        System.out.println("--------------------------------");
        System.out.println("   CLI de Clase Cuentas AA4   ");
        System.out.println("--------------------------------");

        boolean salir = false;
        while (!salir) {
            System.out.println("\nMenú principal");
            System.out.println("1) Crear Cuenta");
            System.out.println("2) Conocer la cantidad de Cuentas Creadas");
            System.out.println("3) Listar Cuentas");
            System.out.println("4) Seleccionar Cuenta a Consultar");
            System.out.println("5) Depositar");
            System.out.println("6) Retirar");
            System.out.println("7) Consultar Saldo");
            System.out.println("8) Consultar Estado de cuenta (toString)");
            System.out.println("0) Salir");
            
            String op = sc.nextLine().trim();

            switch (op) {
                case "1": {
                    System.out.println("¿Cómo desea crear la cuenta?");
                    System.out.println("1) Solo con saldo inicial");
                    System.out.println("2) Con nombre y saldo inicial");
                    int subOpcion = Integer.parseInt(sc.nextLine().trim());
                    
                    Cuenta nueva = null;
                
                    if (subOpcion == 1) {
                        System.out.println("Ingrese el saldo inicial: ");
                        double saldo = Double.parseDouble(sc.nextLine().trim());
                        nueva = new Cuenta(saldo);
                        System.out.println("Por favor, asigne un nombre al titular de la cuenta: ");
                        System.out.println("Ingrese el nombre del titular: ");
                        String nombre = sc.nextLine().trim();
                        //llamado al metodo para definir nombre a titular de cuenta.
                        nueva.setNombreCuentaHabiente(nombre);
                
                    } else if (subOpcion == 2) {
                        System.out.println("Ingrese el nombre del titular: ");
                        String nombre = sc.nextLine().trim();
                        System.out.println("Ingrese el saldo inicial: ");
                        double saldo = Double.parseDouble(sc.nextLine().trim());
                        nueva = new Cuenta(nombre, saldo);
                    } else {
                        System.out.println("Opción inválida. No se creó ninguna cuenta.");
                        break;
                    }
                
                    cuentas.add(nueva);
                    cuentaActual = cuentas.size() - 1;
                    System.out.println("Cuenta creada con éxito: ");
                    break;
                }
                case "2": {
                    System.out.println("Cantidad de cuentas creadas: " +
                            Cuenta.getCantCuentasCreadas());
                    break;
                }
                case "3": {
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas creadas.");
                    } else {
                        System.out.println("Índice | Código de Cuenta | Saldo de la Cuenta |  ");
                        for (int i = 0; i < cuentas.size(); i++) {
                            Cuenta c = cuentas.get(i);
                            System.out.printf("  %d    |     %s         | %.2f%n",
                                    i,
                                    c.getCodCuenta(),
                                    c.getSaldo());
                        }
                    }
                    break;
                }
                case "4": {
                    if (cuentas.isEmpty()) {
                        System.out.println("Debe crear una cuenta primero.");
                        break;
                    }
                    System.out.print("Seleccione el indice de la cuenta a consultar: ");
                    String input = sc.nextLine().trim();
                    try {
                        int i = Integer.parseInt(input);
                        if (i >= 0 && i < cuentas.size()) {
                            cuentaActual = i;
                            System.out.println("Cuenta de índice " + cuentaActual + " seleccionado.");
                        } else {
                            System.out.println("Índice fuera de rango.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Índice inválido.");
                    }
                    break;
                }
                case "5": {
                    if (cuentaActual == -1) {
                        System.out.println("Debe seleccionar primero una cuenta.");
                        break;
                    } 
                    System.out.println("Ingrese el monto a depositar en la cuenta: ");                
                    String s = sc.nextLine().trim();
                    double monto;
                    try {
                        monto = Double.parseDouble(s);
                    } catch (NumberFormatException e) {
                        System.out.println("Número inválido, no se ejecuta la transacción.");
                        break;
                    }
                    double saldoActual = cuentas.get(cuentaActual).depositar(monto);
                    System.out.printf("El saldo actual de la cuenta corresponde a: %.2f%n", saldoActual);
                    break;
                }
                case "6": {
                    if (cuentaActual == -1) {
                        System.out.println("Debe seleccionar primero una cuenta.");
                        break;
                    }
                    
                    System.out.println("Ingrese el monto a retirar de la cuenta: ");
                    String s = sc.nextLine().trim();
                    double monto;
                    try {
                        monto = Double.parseDouble(s);
                    } catch (NumberFormatException e) {
                        System.out.println("Número inválido, no se puede ejecutar la transacción.");
                        break;
                    }
                    
                    // Determina si hubo variacion en el saldo al retirar
                    double saldoAnterior = cuentas.get(cuentaActual).getSaldo();
                    double saldoActual = cuentas.get(cuentaActual).retirar(monto);
                    
                    if (saldoActual < saldoAnterior) {
                        System.out.printf("Retiro exitoso. El saldo actual de la cuenta corresponde a: %.2f%n", saldoActual);
                    } else {
                        System.out.println("Error: No se pudo realizar el retiro. Fondos insuficientes o monto inválido.");
                        System.out.printf("Saldo disponible: %.2f%n", saldoActual);
                    }
                    break;
                }
                case "7": {
                    if (cuentaActual == -1) {
                        System.out.println("Debe seleccionar primero una cuenta.");
                        break;
                    }
                    System.out.printf("El saldo actual de la cuenta corresponde a: %.2f%n", cuentas.get(cuentaActual).getSaldo());
                    break;    
                }
                case "8": {
                    if (cuentaActual == -1 || cuentas.isEmpty()) {
                        System.out.println("Debe crear y seleccionar una cuenta primero.");
                        break;
                    }
                    System.out.println(cuentas.get(cuentaActual).toString());
                    break;             
                }
                case "0": {
                    salir = true;
                    break;
                }
                default:
                    System.out.println("Opción inválida.");
            }
        }
        sc.close();
    }
}