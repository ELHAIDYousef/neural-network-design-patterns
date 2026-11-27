package ma.enset.state;

import ma.enset.model.NeuralNetwork;

/**
 *
 * @author Yousef ELHAID
 */
public class ConstructionState implements NetworkState {

    @Override
    public void train(NeuralNetwork network) {
        network.setState(new TrainingState());
        System.out.println("Model training.....");
        network.setState(new TrainedState());
    }

    @Override
    public double[] predict(NeuralNetwork network, double[] input) {
        throw new IllegalStateException("Cannot predict: the network is not trained yet. Call train() or fit() first.");
    }

    @Override
    public String getName() {
        return "Construction";
    }
}