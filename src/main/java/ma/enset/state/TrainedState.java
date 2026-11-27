package ma.enset.state;

import ma.enset.model.NeuralNetwork;

/**
 *
 * @author Yousef ELHAID
 */
public class TrainedState implements NetworkState {

    @Override
    public void train(NeuralNetwork network) {
        throw new IllegalStateException("The network is already trained.");
    }

    @Override
    public double[] predict(NeuralNetwork network, double[] input) {
        return network.forward(input);
    }

    @Override
    public String getName() {
        return "Trained";
    }
}