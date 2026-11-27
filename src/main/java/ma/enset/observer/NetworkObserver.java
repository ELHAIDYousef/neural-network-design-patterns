package ma.enset.observer;

import ma.enset.model.NeuralNetwork;

/**
 *
 * @author Yousef ELHAID
 */
public interface NetworkObserver {
    void update(NeuralNetwork network);
}