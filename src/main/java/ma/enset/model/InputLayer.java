package ma.enset.model;

import ma.enset.activation.Identity;

/**
 *
 * @author Yousef ELHAID
 */
public class InputLayer extends BaseLayer {

    public InputLayer(int size) {
        super(size, new Identity());
    }

    @Override
    public double[] compute(double[] inputs) {
        if (inputs.length != neurons.size()) {
            throw new IllegalArgumentException(
                    "Expected " + neurons.size() + " inputs but got " + inputs.length);
        }
        for (int i = 0; i < inputs.length; i++) {
            neurons.get(i).setOutput(inputs[i]);
        }
        return inputs;
    }
}