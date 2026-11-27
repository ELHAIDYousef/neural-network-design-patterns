package ma.enset.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Yousef ELHAID
 */
public class NeuralNetwork {
    private final List<Layer> layers = new ArrayList<>();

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

    public double[] predict(double[] input) {
        double[] values = input;
        for (Layer layer : layers) {
            values = layer.compute(values);
        }
        return values;
    }

    public List<Layer> getLayers() {
        return layers;
    }
}