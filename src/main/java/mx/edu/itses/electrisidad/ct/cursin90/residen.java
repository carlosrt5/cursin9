
package mx.edu.itses.electrisidad.ct.cursin90;

/**
 *
 * @author cr430
 */
public class residen {
 
    private final StringProperty name;
    private final IntegerProperty population;
    private final Circle circle;

    public residen(String name, int population, double x, double y) {
        this.name = new SimpleStringProperty(name);
        this.population = new SimpleIntegerProperty(population);
        this.circle = new Circle(x, y, 10);
    }

    public String getName() {
        return name.get();
    }

    public StringProperty nameProperty() {
        return name;
    }

    public int getPopulation() {
        return population.get();
    }

    public IntegerProperty populationProperty() {
        return population;
    }

    public void setPopulation(int population) {
        this.population.set(population);
    }

    public Circle getCircle() {
        return circle;
    }

    public double getCenterX() {
        return circle.getCenterX();
    }

    public double getCenterY() {
        return circle.getCenterY();
    }

    private static class Circle {

        public Circle() {
        }
    }

    private static class StringProperty {

        public StringProperty() {
        }
    }
}   

