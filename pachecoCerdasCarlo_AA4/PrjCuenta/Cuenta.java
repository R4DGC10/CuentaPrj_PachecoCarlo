//paquetes a importar

import java.util.ArrayList;



public class Cuenta{
    //atributos de la clase
    
    private String codCuenta = "cta-";
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;
    private static int cantCuentasCreadas;
    
    
    //metodos constructores
    public Cuenta(double pSaldo){
        saldo = pSaldo;
        fechaCreacion = java.time.LocalDate.now().toString();
        codCuenta += cantCuentasCreadas;
        cantCuentasCreadas++;
        // nombreCuentaHabiente queda en null, pendiente de asignar con el setter
    
    }
    public Cuenta(String pNombreCuentaHabiente, double pSaldo){
        this(pSaldo);
        setNombreCuentaHabiente(pNombreCuentaHabiente);
    }
    public void setNombreCuentaHabiente(String pNombreCuentaHabiente){
        //establece nombre de titular de cuenta.
        nombreCuentaHabiente = pNombreCuentaHabiente;
    }
    public String getCodCuenta(){
        return codCuenta;
    }
    public double getSaldo(){
        return saldo;
    }
    public double depositar(double monto){
        saldo += monto;
        cantDepositosRealizados++;
        return saldo;
    }
    public double retirar(double monto){
        if (validarRetiro(monto)) {
            saldo -= monto;
            cantRetirosExitososRealizados++;
            return saldo;
        }
        return saldo;
    }
    private boolean validarRetiro(double monto){
        return monto <= saldo;
    }
    //metodo de clase 
    public static int getCantCuentasCreadas(){
        return cantCuentasCreadas;
    }
    public String toString(){
        String msg = "";
        msg += "--------- Estado de Cuenta ---------\n";
        msg += "Código de cuenta: " + codCuenta + cantCuentasCreadas + "\n";
        msg += "Nombre de cuenta habiente: " + nombreCuentaHabiente + "\n";
        msg += "Fecha de creacion: " + fechaCreacion + "\n";
        msg += "Saldo actual de la cuenta: " + saldo + "\n";
        msg += "Depositos realizados a la cuenta: " + cantDepositosRealizados + "\n";
        msg += "Retiros exitosos realizados a cuenta: " + cantRetirosExitososRealizados + "\n";
        
        return msg;
    }
}   
