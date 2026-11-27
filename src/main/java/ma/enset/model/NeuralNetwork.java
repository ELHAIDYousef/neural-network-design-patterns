package ma.enset.model;

import ma.enset.observer.NetworkObserver;
import ma.enset.state.ConstructionState;
import ma.enset.state.NetworkState;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Yousef ELHAID
 */
public class NeuralNetwork {
    private final List<Layer> layers = new ArrayList<>();
    private NetworkState state = new ConstructionState();
    private final List<NetworkObserver> observers = new ArrayList<>();

    public void addLayer(Layer layer) {
        if (!layers.isEmpty()) {
            Layer previous = layers.get(layers.size() - 1);
            for (Neuron source : previous.getNeurons()) {
                for (Neuron destination : layer.getNeurons()) {
                    source.connectTo(destination);
                }
            }
        }
        layers.add(layer);
    }

    public void train() {
        state.train(this);
    }

    public void fit() {
        train();
    }

    public double[] predict(double[] input) {
        return state.predict(this, input);
    }

    public double[] forward(double[] input) {
        double[] values = input;
        for (Layer layer : layers) {
            values = layer.compute(values);
        }
        return values;
    }

    public void setState(NetworkState state) {
        this.state = state;
        notifyObservers();
    }

    public NetworkState getState() {
        return state;
    }

    public List<Layer> getLayers() {
        return layers;
    }

    public void subscribe(NetworkObserver observer) {
        observers.add(observer);
    }

    public void unsubscribe(NetworkObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (NetworkObserver observer : observers) {
            observer.update(this);
        }
    }
}