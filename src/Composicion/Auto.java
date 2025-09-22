package Composicion;

public class Auto {
    private Motor motor;
    private Llanta llanta;

    //Composición
    public Auto(){
        motor = new Motor("MotorPrueba");
        llanta = new Llanta("LlantaPrueba");
    }

    @Override
    public String toString() {
        return "Auto{" +
                "motor=" + motor.getTipo() +
                ", llanta=" + llanta.getTipo() +
                '}';
    }
}
