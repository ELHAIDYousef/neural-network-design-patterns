package ma.enset.decorator;

import ma.enset.model.Layer;
import ma.enset.model.Neuron;

import java.util.List;

/**
 *
 * @author Yousef ELHAID
 */
public class DropoutDecorator extends LayerDecorator {
    private final double rate;

    public DropoutDecorator(Layer layer, double rate) {
        super(layer);
        this.rate = rate;
    }

    @Override
    public double[] compute(double[] inputs) {
        double[] outputs = super.compute(inputs);
        List<Neuron> neurons = getNeurons();
        int turnedOff = 0;
        for (int i = 0; i < outputs.length; i++) {
            if (Math.random() < rate) {
                outputs[i] = 0;
                neurons.get(i).setOutput(0);
                turnedOff++;
            }
        }
        System.out.println("[Dropout] Turned off " + turnedOff + " of " + outputs.length + " neurons");
        return outputs;
    }
}