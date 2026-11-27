package ma.enset.model;

import ma.enset.activation.ActivationFunction;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Yousef ELHAID
 */
public class Neuron {
    private final double bias;
    private double output;
    private ActivationFunction activation;
    private final List<Connection> inputs = new ArrayList<>();
    private final List<Connection> outputs = new ArrayList<>();

    public Neuron(ActivationFunction activation) {
        this.activation = activation;
        this.bias = Math.random();
    }

    public void computeOutput() {
        double sum = bias;
        for (Connection connection : inputs) {
            sum += connection.getSource().getOutput() * connection.getWeight();
        }
        output = activation.activate(sum);
    }

    public void connectTo(Neuron destination) {
        Connection connection = new Connection(Math.random(), this, destination);
        this.outputs.add(connection);
        destination.inputs.add(connection);
    }

    public void setActivation(ActivationFunction activation) {
        this.activation = activation;
    }

    public double getOutput() {
        return output;
    }

    public void setOutput(double output) {
        this.output = output;
    }

    public List<Connection> getInputs() {
        return inputs;
    }

    public List<Connection> getOutputs() {
        return outputs;
    }
}