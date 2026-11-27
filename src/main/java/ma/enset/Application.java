package ma.enset;

import ma.enset.activation.ActivationFunction;
import ma.enset.activation.Identity;
import ma.enset.activation.Sigmoid;
import ma.enset.adapter.ActivationAdapter;
import ma.enset.legacy.OldReLU;
import ma.enset.model.HiddenLayer;
import ma.enset.model.InputLayer;
import ma.enset.model.NeuralNetwork;
import ma.enset.model.OutputLayer;

import java.util.Arrays;

/**
 *
 * @author Yousef ELHAID
 */
public class Application {
    public static void main(String[] args) {
        ActivationFunction[] functions = {
                new Sigmoid(),
                new Identity(),
                new ActivationAdapter(new OldReLU())
        };
        for (ActivationFunction function : functions) {
            System.out.println(function.getClass().getSimpleName() + "(-2.0) = " + function.activate(-2.0));
        }

        NeuralNetwork network = new NeuralNetwork();
        network.addLayer(new InputLayer(3));
        network.addLayer(new HiddenLayer(5, new ActivationAdapter(new OldReLU())));
        network.addLayer(new OutputLayer(2, new Sigmoid()));

        double[] output = network.predict(new double[]{1.0, 0.5, 0.2});
        System.out.println("Output: " + Arrays.toString(output));
    }
}