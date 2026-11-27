package ma.enset.state;

import ma.enset.model.NeuralNetwork;

/**
 *
 * @author Yousef ELHAID
 */
public interface NetworkState {
    void train(NeuralNetwork network);

    double[] predict(NeuralNetwork network, double[] input);

    String getName();
}