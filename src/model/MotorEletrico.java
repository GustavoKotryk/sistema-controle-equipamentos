package model;

public class MotorEletrico extends Equipamento{
    protected double potencia;

    public MotorEletrico(){
        super("", "", 0, 0.0);
        this.potencia = 0.0;
    }

    public MotorEletrico(String codigo, String nome, int quantidade , double preco , double potencia ){
        super(codigo, nome, quantidade, preco);
        this.potencia = potencia;
    }

    public double getPotencia(){
        return potencia;
    }

    public void serPotencia(double potencia){
        this.potencia = potencia;
    }

    @Override
    public String toString(){
        return "Motor-Eletrico [Cód:" + codigo + " Nome:" + nome + " Quantidade:" + quantidade + " Preço:" + preco + " Potência:" + potencia + "]";
    }
}
