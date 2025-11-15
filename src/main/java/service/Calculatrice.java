package service;

import jakarta.jws.WebService; // Assurez-vous que l'import est là

// Cette annotation lie la classe à l'interface qui définit le contrat
@WebService(endpointInterface = "service.ICalculatrice")
public class Calculatrice implements ICalculatrice {
    @Override
    public double somme(double a, double b) { return a + b; }

    @Override
    public double soustraction(double a, double b) { return a - b; }

    @Override
    public double multiplication(double a, double b) { return a * b; }

    @Override
    public double division(double a, double b) {
        if (b == 0) {
            // Idéalement, on lèverait une exception SOAP (Fault) ici.
            return Double.NaN; // Not a Number
        }
        return a / b;
    }
}
