package ma.enset.model;

import java.util.List;

/**
 *
 * @author Yousef ELHAID
 */
public interface Layer {
    double[] compute(double[] inputs);

    List<Neuron> getNeurons();
}