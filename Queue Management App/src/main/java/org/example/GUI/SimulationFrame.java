package org.example.GUI;

import org.example.BusinessLogic.SimulationManager;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.io.PrintStream;

public class SimulationFrame extends JFrame
{
    private JTextField clientsField;
    private JTextField queuesField;
    private JTextField simTimeField;
    private JTextField minArrivalField;
    private JTextField maxArrivalField;
    private JTextField minServiceField;
    private JTextField maxServiceField;

    private JTextArea outputArea;
    private JLabel timerLabel;

    public SimulationFrame()
    {
        setTitle("Queues Simulation");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(8, 2, 10, 10));

        clientsField = new JTextField("4");
        queuesField = new JTextField("2");
        simTimeField = new JTextField("30");
        minArrivalField = new JTextField("2");
        maxArrivalField = new JTextField("12");
        minServiceField = new JTextField("2");
        maxServiceField = new JTextField("5");

        inputPanel.add(new JLabel("Number of Clients:"));
        inputPanel.add(clientsField);

        inputPanel.add(new JLabel("Number of Queues:"));
        inputPanel.add(queuesField);

        inputPanel.add(new JLabel("Simulation Time (seconds):"));
        inputPanel.add(simTimeField);

        inputPanel.add(new JLabel("Min Arrival Time:"));
        inputPanel.add(minArrivalField);

        inputPanel.add(new JLabel("Max Arrival Time:"));
        inputPanel.add(maxArrivalField);

        inputPanel.add(new JLabel("Min Service Time:"));
        inputPanel.add(minServiceField);

        inputPanel.add(new JLabel("Max Service Time:"));
        inputPanel.add(maxServiceField);

        JButton startButton = new JButton("Start Simulation");

        timerLabel = new JLabel("Simulation Time: 0 s");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        timerLabel.setHorizontalAlignment(SwingConstants.CENTER);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(outputArea);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(startButton, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(timerLabel, BorderLayout.SOUTH);
        add(scrollPane, BorderLayout.CENTER);

        startButton.addActionListener(e -> startSimulation());

        setVisible(true);
    }

    private void startSimulation()
    {
        try
        {
            int clients = Integer.parseInt(clientsField.getText());
            int queues = Integer.parseInt(queuesField.getText());
            int simTime = Integer.parseInt(simTimeField.getText());
            int minArrival = Integer.parseInt(minArrivalField.getText());
            int maxArrival = Integer.parseInt(maxArrivalField.getText());
            int minService = Integer.parseInt(minServiceField.getText());
            int maxService = Integer.parseInt(maxServiceField.getText());

            validateInput(clients, queues, simTime,
                    minArrival, maxArrival,
                    minService, maxService);

            outputArea.setText("");
            updateSimulationTime(0);

            PipedOutputStream pipeOut = new PipedOutputStream();
            PipedInputStream pipeIn = new PipedInputStream(pipeOut);

            PrintStream printStream = new PrintStream(pipeOut);
            System.setOut(printStream);
            System.setErr(printStream);

            new Thread(() ->
            {
                try (BufferedReader reader =
                             new BufferedReader(new InputStreamReader(pipeIn)))
                {
                    String line;

                    while ((line = reader.readLine()) != null)
                    {
                        final String log = line;
                        SwingUtilities.invokeLater(() -> outputArea.append(log + "\n"));
                    }
                }
                catch (IOException ex)
                {
                    ex.printStackTrace();
                }
            }).start();

            SimulationManager simulationManager =
                    new SimulationManager(
                            simTime,
                            minArrival,
                            maxArrival,
                            minService,
                            maxService,
                            clients,
                            queues,
                            this
                    );

            new Thread(simulationManager).start();
        }
        catch (Exception ex)
        {
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid input: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void updateSimulationTime(int currentTime)
    {
        SwingUtilities.invokeLater(() ->
                timerLabel.setText("Simulation Time: " + currentTime + " s"));
    }

    private void validateInput(int clients,
                               int queues,
                               int simTime,
                               int minArrival,
                               int maxArrival,
                               int minService,
                               int maxService)
    {
        if (clients <= 0)
        {
            throw new IllegalArgumentException("Number of clients must be > 0.");
        }

        if (queues <= 0)
        {
            throw new IllegalArgumentException("Number of queues must be > 0.");
        }

        if (simTime <= 0)
        {
            throw new IllegalArgumentException("Simulation time must be > 0.");
        }

        if (minArrival > maxArrival)
        {
            throw new IllegalArgumentException("Min arrival must be <= max arrival.");
        }

        if (minService > maxService)
        {
            throw new IllegalArgumentException("Min service must be <= max service.");
        }

        if (minArrival < 0 || minService <= 0)
        {
            throw new IllegalArgumentException("Arrival >= 0 and Service > 0.");
        }
    }

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(SimulationFrame::new);
    }
}