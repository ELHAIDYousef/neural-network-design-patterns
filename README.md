# Neural Network — Design Patterns & AOP

Object-oriented model of an artificial neural network in **Java 21**, built for the **Design Patterns** exam (practice exam) of the **GLSID** program at **ENSET Mohammedia**, supervised by **Pr. Mohamed YOUSSFI**.

The network is made of layers, layers are made of neurons, and neurons are linked by weighted connections. Each requirement of the exam is solved with a design pattern, and logging and security are added with **AspectJ** aspects.

## Patterns at a glance

| Requirement | Pattern | Classes | Package |
|---|---|---|---|
| a. Interchangeable activation functions | **Strategy** | `ActivationFunction`, `Sigmoid`, `Identity` | `activation` |
| b. Reuse an old activation function with a different interface | **Adapter** | `OldActivation`, `OldReLU`, `ActivationAdapter` | `legacy`, `adapter` |
| c. Three network states: Construction, Training, Trained | **State** | `NetworkState`, `ConstructionState`, `TrainingState`, `TrainedState` | `state` |
| d. Notify a dashboard when the state changes | **Observer** | `NetworkObserver`, `Dashboard` | `observer` |
| e. Add features to a layer at runtime | **Decorator** | `Layer`, `LayerDecorator`, `DropoutDecorator`, `NormalizationDecorator` | `decorator` |
| f. Log every method | **Aspect** | `LoggingAspect` | `aspects` |
| g. Secure the application | **Aspect** | `SecurityAspect` | `aspects` |

## Class diagram

Methods, aspects and `Application` are left out to keep the diagram readable.

```mermaid
classDiagram
    direction TB
    class NeuralNetwork {
        -List~Layer~ layers
        -NetworkState state
        -List~NetworkObserver~ observers
    }
    class NetworkState {
        <<interface>>
    }
    class ConstructionState
    class TrainingState
    class TrainedState
    class NetworkObserver {
        <<interface>>
    }
    class Dashboard {
        -int changes
    }
    class Layer {
        <<interface>>
    }
    class BaseLayer {
        <<abstract>>
        #List~Neuron~ neurons
    }
    class InputLayer
    class HiddenLayer
    class OutputLayer
    class LayerDecorator {
        <<abstract>>
        #Layer layer
    }
    class DropoutDecorator {
        -double rate
    }
    class NormalizationDecorator
    class Neuron {
        -double bias
        -double output
        -ActivationFunction activation
        -List~Connection~ inputs
        -List~Connection~ outputs
    }
    class Connection {
        -double weight
        -Neuron source
        -Neuron destination
    }
    class ActivationFunction {
        <<interface>>
    }
    class Sigmoid
    class Identity
    class ActivationAdapter {
        -OldActivation old
    }
    class OldActivation {
        <<interface>>
    }
    class OldReLU

    NeuralNetwork --> "1" NetworkState : state
    NetworkState <|.. ConstructionState
    NetworkState <|.. TrainingState
    NetworkState <|.. TrainedState
    NeuralNetwork --> "0..*" NetworkObserver : observers
    NetworkObserver <|.. Dashboard

    NeuralNetwork "1" *-- "1..*" Layer : layers
    Layer <|.. BaseLayer
    Layer <|.. LayerDecorator
    LayerDecorator o-- "1" Layer : layer
    BaseLayer <|-- InputLayer
    BaseLayer <|-- HiddenLayer
    BaseLayer <|-- OutputLayer
    LayerDecorator <|-- DropoutDecorator
    LayerDecorator <|-- NormalizationDecorator

    BaseLayer "1" *-- "1..*" Neuron : neurons
    Neuron "1" o-- "0..*" Connection : inputs, outputs
    Connection --> "2" Neuron : source, destination
    Neuron --> "1" ActivationFunction : activation

    ActivationFunction <|.. Sigmoid
    ActivationFunction <|.. Identity
    ActivationFunction <|.. ActivationAdapter
    ActivationAdapter --> "1" OldActivation : old
    OldActivation <|.. OldReLU
```

## How it works

- **Model**: `addLayer` connects every neuron of the previous layer to every neuron of the new one (fully connected). Each neuron computes `S = Σ Xi·Wi + b`, then applies its activation function. Weights and biases are random in `[0, 1]`.
- **Strategy**: a neuron depends on the `ActivationFunction` interface, so any function can be plugged in or swapped with `setActivation`.
- **Adapter**: `OldReLU` uses an older interface, `float compute(float)`. `ActivationAdapter` wraps it so neurons can call it through `double activate(double)`.
- **State**: `NeuralNetwork` passes `train()` and `predict()` to its current state. `predict` only works once the network is trained.
- **Observer**: `setState` notifies every subscribed observer. `Dashboard` shows the number of changes, the state, and the number of layers, neurons and connections.
- **Decorator**: a decorator *is* a `Layer` and *wraps* a `Layer`, so features can be stacked at runtime, for example `new DropoutDecorator(new NormalizationDecorator(hiddenLayer), 0.4)`.

### Network states

```mermaid
stateDiagram-v2
    [*] --> Construction
    Construction --> Training : train() or fit()
    Training --> Trained : end of training
```

| Method | Construction | Training | Trained |
|---|---|---|---|
| `train()` / `fit()` | goes to Training, then Trained | exception | exception |
| `predict()` | exception | exception | computes the output |

### Aspects (AspectJ)

The aspects are woven at compile time by the `aspectj-maven-plugin`. No class of the application was changed to add them.

| Aspect | Pointcut | Role |
|---|---|---|
| `LoggingAspect` | `execution(* ma.enset..*.*(..)) && !within(ma.enset.aspects..*) && !execution(* get*(..))` | Logs every method (except getters), indented to show the call tree |
| `SecurityAspect` | `execution(* ma.enset.Application.main(..))` | Asks for a username and password before the application starts. Runs before the logging aspect (`@DeclarePrecedence`) |

## Project structure

```
src/main/java/ma/enset/
├── Application.java
├── activation/   ActivationFunction, Sigmoid, Identity
├── legacy/       OldActivation, OldReLU
├── adapter/      ActivationAdapter
├── model/        NeuralNetwork, Layer, BaseLayer, InputLayer, HiddenLayer, OutputLayer, Neuron, Connection
├── state/        NetworkState, ConstructionState, TrainingState, TrainedState
├── observer/     NetworkObserver, Dashboard
├── decorator/    LayerDecorator, DropoutDecorator, NormalizationDecorator
└── aspects/      LoggingAspect, SecurityAspect
```

## Run it

Requirements: **JDK 21** and **Maven**.

```bash
mvn clean compile exec:java -Dexec.mainClass=ma.enset.Application
```

Log in with **`admin`** / **`1234`**.

> In IntelliJ, the default build uses `javac`, which ignores the aspects. Enable **Settings → Build, Execution, Deployment → Build Tools → Maven → Runner → "Delegate IDE build/run actions to Maven"**, or use the command above.

`Application` runs the network of the exam (3 input, 5 hidden and 2 output neurons). The hidden layer uses the old ReLU through the adapter and is decorated with Normalization then Dropout.

## Sample output

Weights and biases are random, so the numbers change on every run. Repeated `[LOG]` lines are replaced by `[...]`.

```
Username: admin
Password: 1234
[SECURITY] Access granted
[LOG] Application.main(..)
[LOG]   Application.showActivationFunctions()
=== Strategy + Adapter ===
[LOG]     Sigmoid.activate(..)
Sigmoid(-2.0) = 0.11920292202211755
[LOG]     Identity.activate(..)
Identity(-2.0) = -2.0
[LOG]     ActivationAdapter.activate(..)
[LOG]       OldReLU.compute(..)
ActivationAdapter(-2.0) = 0.0
[...]
=== State + Observer + Decorator ===
State: Construction
[LOG]     NeuralNetwork.predict(..)
[LOG]       ConstructionState.predict(..)
Error: Cannot predict: the network is not trained yet. Call train() or fit() first.
[LOG]     NeuralNetwork.fit()
[LOG]       NeuralNetwork.train()
[LOG]         ConstructionState.train(..)
[LOG]           NeuralNetwork.setState(..)
[LOG]             NeuralNetwork.notifyObservers()
[LOG]               Dashboard.update(..)
[Dashboard] Change #1 | State: Training | Layers: 3 | Neurons: 10 | Connections: 25
[LOG]               Application.lambda$0(..)
[Alert] The network is now Training
Model training.....
[...]
[Dashboard] Change #2 | State: Trained | Layers: 3 | Neurons: 10 | Connections: 25
[...]
[Alert] The network is now Trained
State: Trained
[...]
[Normalization] Dividing the outputs by the largest value
[...]
[Dropout] Turned off 1 of 5 neurons
[...]
Output: [0.7833636255786413, 0.8310040540865942]
[LOG]     NeuralNetwork.train()
[LOG]       TrainedState.train(..)
Error: The network is already trained.
```

## Notes on the exam statement

- **Sigmoid**: the statement gives `1/(1 − e^-x)`, which divides by zero at `x = 0`. The correct formula `1/(1 + e^-x)` is used.
- **States**: the statement also mentions "arrêt" and "exécution" states. They were tried, as the professor asked, but they make no sense in this exercise and have no clear transitions, so the three announced states are kept.
- **Training** is simulated with a message, since the statement describes no learning algorithm.
- **SoftMax** is not implemented: it needs the sums of the whole layer, not one neuron.

## Author

**Yousef ELHAID** — GLSID, ENSET Mohammedia, 2026-2027
