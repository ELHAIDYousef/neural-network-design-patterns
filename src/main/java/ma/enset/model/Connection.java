package ma.enset.model;

/**
 *
 * @author Yousef ELHAID
 */
public class Connection {
    private final double weight;
    private final Neuron source;
    private final Neuron destination;

    public Connection(double weight, Neuron source, Neuron destination) {
        this.weight = weight;
        this.source = source;
        this.destination = destination;
    }

    public double getWeight() {
        return weight;
    }

    public Neuron getSource() {
        return source;
    }

    public Neuron getDestination() {
        return destination;
    }
}