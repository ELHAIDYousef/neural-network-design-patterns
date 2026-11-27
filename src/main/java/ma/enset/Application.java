package ma.enset;

import ma.enset.activation.ActivationFunction;
import ma.enset.activation.Identity;
import ma.enset.activation.Sigmoid;
import ma.enset.adapter.ActivationAdapter;
import ma.enset.decorator.DropoutDecorator;
import ma.enset.decorator.NormalizationDecorator;
import ma.enset.legacy.OldReLU;
import ma.enset.model.HiddenLayer;
import ma.enset.model.InputLayer;
import ma.enset.model.NeuralNetwork;
import ma.enset.model.OutputLayer;
import ma.enset.observer.Dashboard;

import java.util.Arrays;

/**
 *
 * @author Yousef ELHAID
 */
public class Application {
    public static void main(String[] args) {
        showActivationFunctions();

        NeuralNetwork network = buildNetwork();
        subscribeObservers(network);
        showStates(network);
    }

    private static void showActivationFunctions() {
        System.out.println("=== Strategy + Adapter ===");
        ActivationFunction[] functions = {
                new Sigmoid(),
                new Identity(),
                new ActivationAdapter(new OldReLU())
        };
        for (ActivationFunction function : functions) {
            System.out.println(function.getClass().getSimpleName() + "(-2.0) = " + function.activate(-2.0));
        }
    }

    private static NeuralNetwork buildNetwork() {
        NeuralNetwork network = new NeuralNetwork();
        network.addLayer(new InputLayer(3));
        network.addLayer(new DropoutDecorator(
                new NormalizationDecorator(
                        new HiddenLayer(5, new ActivationAdapter(new OldReLU()))),
                0.4));
        network.addLayer(new OutputLayer(2, new Sigmoid()));
        return network;
    }

    private static void subscribeObservers(NeuralNetwork network) {
        network.subscribe(new Dashboard());
        network.subscribe(n -> System.out.println("[Alert] The network is now " + n.getState().getName()));
    }

    private static void showStates(NeuralNetwork network) {
        System.out.println("=== State + Observer + Decorator ===");
        double[] input = {1.0, 0.5, 0.2};

        System.out.println("State: " + network.getState().getName());
        try {
            network.predict(input);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        network.fit();
        System.out.println("State: " + network.getState().getName());
        System.out.println("Output: " + Arrays.toString(network.predict(input)));

        try {
            network.train();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}