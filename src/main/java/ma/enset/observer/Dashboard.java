package ma.enset.observer;

import ma.enset.model.Layer;
import ma.enset.model.NeuralNetwork;
import ma.enset.model.Neuron;

/**
 *
 * @author Yousef ELHAID
 */
public class Dashboard implements NetworkObserver {
    private int changes = 0;

    @Override
    public void update(NeuralNetwork network) {
        changes++;
        int neurons = 0;
        int connections = 0;
        for (Layer layer : network.getLayers()) {
            neurons += layer.getNeurons().size();
            for (Neuron neuron : layer.getNeurons()) {
                connections += neuron.getInputs().size();
            }
        }
        System.out.println("[Dashboard] Change #" + changes
                + " | State: " + network.getState().getName()
                + " | Layers: " + network.getLayers().size()
                + " | Neurons: " + neurons
                + " | Connections: " + connections);
    }
}