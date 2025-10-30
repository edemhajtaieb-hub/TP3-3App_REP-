package clientPackage;

import java.io.Serializable;

public class Objet implements Serializable {
    private static final long serialVersionUID = 1L;
    private double op1;
    private double op2;
    private String operateur;

    public Objet(double op1, String operateur, double op2) {
        this.op1 = op1;
        this.op2 = op2;
        this.operateur = operateur;
    }

    public double getOp1() { return op1; }
    public double getOp2() { return op2; }
    public String getOperateur() { return operateur; }
}

