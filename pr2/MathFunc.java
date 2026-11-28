package pr2;

public class MathFunc implements MathCalculable{
    private double real;
    private double imaginary;

    public MathFunc(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    @Override
    public double pow(double number, int exponent) {
        return Math.pow(number, exponent);
    }

    @Override
    public double abs() {
        return Math.sqrt(real * real + imaginary * imaginary);
    }

    public double circleLength(double radius) {
        return 2 * PI * radius;
    }
}
