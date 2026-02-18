package gabrielmsantos.com.br.geometricexercise;

public record Square(double side) implements GeometricForm {

    @Override
    public double getArea() {
        return side * side;
    }

}
