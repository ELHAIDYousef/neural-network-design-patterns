package ma.enset.model;

import ma.enset.activation.ActivationFunction;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Yousef ELHAID
 */
public abstract class BaseLayer implements Layer {
    protected final List<Neuron> neurons = new ArrayList<>();

    protected BaseLayer(int size, ActivationFunction activation) {
        for (int i = 0; i < size; i++) {
            neurons.add(new Neuron(activation));
        }
    }

    @Override
    public List<Neuron> getNeurons() {
        return neurons;
    }

    protected double[] computeNeurons() {
        double[] outputs = new double[neurons.size()];
        for (int i = 0; i < neurons.size(); i++) {
            neurons.get(i).computeOutput();
            outputs[i] = neurons.get(i).getOutput();
        }
        return outputs;
    }
}