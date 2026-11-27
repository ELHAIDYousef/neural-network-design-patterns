package ma.enset.model;

import ma.enset.activation.ActivationFunction;

/**
 *
 * @author Yousef ELHAID
 */
public class HiddenLayer extends BaseLayer {

    public HiddenLayer(int size, ActivationFunction activation) {
        super(size, activation);
    }

    @Override
    public double[] compute(double[] inputs) {
        return computeNeurons();
    }
}