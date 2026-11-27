package ma.enset.state;

import ma.enset.model.NeuralNetwork;

/**
 *
 * @author Yousef ELHAID
 */
public class TrainingState implements NetworkState {

    @Override
    public void train(NeuralNetwork network) {
        throw new IllegalStateException("The network is already training.");
    }

    @Override
    public double[] predict(NeuralNetwork network, double[] input) {
        throw new IllegalStateException("Cannot predict: the network is still training.");
    }

    @Override
    public String getName() {
        return "Training";
    }
}