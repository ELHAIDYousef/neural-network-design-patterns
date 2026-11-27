package ma.enset.decorator;

import ma.enset.model.Layer;
import ma.enset.model.Neuron;

import java.util.List;

/**
 *
 * @author Yousef ELHAID
 */
public class NormalizationDecorator extends LayerDecorator {

    public NormalizationDecorator(Layer layer) {
        super(layer);
    }

    @Override
    public double[] compute(double[] inputs) {
        double[] outputs = super.compute(inputs);
        System.out.println("[Normalization] Dividing the outputs by the largest value");
        double max = 0;
        for (double value : outputs) {
            max = Math.max(max, Math.abs(value));
        }
        if (max == 0) {
            return outputs;
        }
        List<Neuron> neurons = getNeurons();
        for (int i = 0; i < outputs.length; i++) {
            outputs[i] = outputs[i] / max;
            neurons.get(i).setOutput(outputs[i]);
        }
        return outputs;
    }
}