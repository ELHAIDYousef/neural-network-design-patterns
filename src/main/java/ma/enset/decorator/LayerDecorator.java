package ma.enset.decorator;

import ma.enset.model.Layer;
import ma.enset.model.Neuron;

import java.util.List;

/**
 *
 * @author Yousef ELHAID
 */
public abstract class LayerDecorator implements Layer {
    protected final Layer layer;

    protected LayerDecorator(Layer layer) {
        this.layer = layer;
    }

    @Override
    public double[] compute(double[] inputs) {
        return layer.compute(inputs);
    }

    @Override
    public List<Neuron> getNeurons() {
        return layer.getNeurons();
    }
}