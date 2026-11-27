package ma.enset;

import ma.enset.activation.Sigmoid;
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
        NeuralNetwork network = new NeuralNetwork();
        network.addLayer(new InputLayer(3));
        network.addLayer(new HiddenLayer(5, new Sigmoid()));
        network.addLayer(new OutputLayer(2, new Sigmoid()));

        double[] output = network.predict(new double[]{1.0, 0.5, 0.2});
        System.out.println("Output: " + Arrays.toString(output));
    }
}