package view;

import presenter.ZooPresenter;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ZooView extends JFrame implements IZooView {

    private ZooPresenter presenter;

    private JTable table;
    private DefaultTableModel model;

    private JTextField idField = new JTextField(5);
    private JTextField specieField = new JTextField(10);
    private JTextField categorieField = new JTextField(10);
    private JTextField alimentatieField = new JTextField(10);
    private JTextField habitatField = new JTextField(10);
    private JTextField varstaField = new JTextField(5);

    private JTextField exemplarIdField = new JTextField(5);
    private JTextField animalIdField = new JTextField(5);
    private JTextField imagineField = new JTextField(20);
    private JTextField locatieField = new JTextField(10);
    private JTextField varstaExField = new JTextField(5);
    private JTextField greutateField = new JTextField(5);

    private JTextField searchSpecieField = new JTextField(7);

    public ZooView() {

        presenter = new ZooPresenter(this);

        setTitle("Zoo Management");
        setSize(1000, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        model = new DefaultTableModel();
        table = new JTable(model);

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Animale", createAnimalPanel());
        tabs.add("Exemplare", createExemplarPanel());

        add(tabs, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        setVisible(true);
    }

    private JPanel createAnimalPanel() {

        JPanel panel = new JPanel(new GridLayout(2, 1));
        JPanel input = new JPanel();

        input.add(new JLabel("ID")); input.add(idField);
        input.add(new JLabel("Specie")); input.add(specieField);
        input.add(new JLabel("Categorie")); input.add(categorieField);
        input.add(new JLabel("Alimentatie")); input.add(alimentatieField);
        input.add(new JLabel("Habitat")); input.add(habitatField);
        input.add(new JLabel("Varsta")); input.add(varstaField);

        JPanel buttons = new JPanel();

        JButton add = new JButton("Add");
        JButton delete = new JButton("Delete");
        JButton update = new JButton("Update");
        JButton viewBtn = new JButton("View");
        JButton sort = new JButton("Sort");
        JButton filter = new JButton("Filter");

        buttons.add(add);
        buttons.add(delete);
        buttons.add(update);
        buttons.add(viewBtn);
        buttons.add(sort);
        buttons.add(filter);

        panel.add(input);
        panel.add(buttons);

        add.addActionListener(e -> presenter.addAnimal(
                categorieField.getText(),
                specieField.getText(),
                alimentatieField.getText(),
                habitatField.getText(),
                Integer.parseInt(varstaField.getText())
        ));

        delete.addActionListener(e ->
                presenter.deleteAnimal(Integer.parseInt(idField.getText()))
        );

        update.addActionListener(e -> presenter.updateAnimal(
                Integer.parseInt(idField.getText()),
                categorieField.getText(),
                specieField.getText(),
                alimentatieField.getText(),
                habitatField.getText(),
                Integer.parseInt(varstaField.getText())
        ));

        viewBtn.addActionListener(e -> presenter.loadAnimals());
        sort.addActionListener(e -> presenter.sortAnimals());

        filter.addActionListener(e -> presenter.filterAnimals(
                specieField.getText(),
                alimentatieField.getText(),
                habitatField.getText()
        ));

        return panel;
    }

    private JPanel createExemplarPanel() {

        JPanel panel = new JPanel(new GridLayout(2, 1));
        JPanel input = new JPanel();

        input.add(new JLabel("ExID")); input.add(exemplarIdField);
        input.add(new JLabel("AnimalID")); input.add(animalIdField);
        input.add(new JLabel("Imagine")); input.add(imagineField);
        input.add(new JLabel("Locatie")); input.add(locatieField);
        input.add(new JLabel("Varsta")); input.add(varstaExField);
        input.add(new JLabel("Greutate")); input.add(greutateField);
        input.add(new JLabel("Specie"));
        input.add(searchSpecieField);

        JPanel buttons = new JPanel();

        JButton add = new JButton("Add Exemplar");
        JButton delete = new JButton("Delete Exemplar");
        JButton update = new JButton("Update Exemplar");
        JButton viewBtn = new JButton("View Exemplare");
        JButton search = new JButton("Search by Specie");

        buttons.add(add);
        buttons.add(delete);
        buttons.add(update);
        buttons.add(viewBtn);
        buttons.add(search);

        panel.add(input);
        panel.add(buttons);

        add.addActionListener(e -> presenter.addExemplar(
                Integer.parseInt(animalIdField.getText()),
                imagineField.getText(),
                locatieField.getText(),
                Integer.parseInt(varstaExField.getText()),
                Double.parseDouble(greutateField.getText())
        ));

        delete.addActionListener(e ->
                presenter.deleteExemplar(Integer.parseInt(exemplarIdField.getText()))
        );

        update.addActionListener(e -> presenter.updateExemplar(
                Integer.parseInt(exemplarIdField.getText()),
                Integer.parseInt(animalIdField.getText()),
                imagineField.getText(),
                locatieField.getText(),
                Integer.parseInt(varstaExField.getText()),
                Double.parseDouble(greutateField.getText())
        ));

        viewBtn.addActionListener(e -> presenter.loadExemplare());

        search.addActionListener(e ->
                presenter.searchExemplare(searchSpecieField.getText())
        );

        return panel;
    }

    @Override
    public void displayTable(String[] columns, Object[][] data) {

        model = new DefaultTableModel(data, columns);
        table.setModel(model);

        java.util.Optional.ofNullable(columns)
                .filter(c -> c.length > 2)
                .filter(c -> "Imagine".equals(c[2]))
                .ifPresent(c -> {

                    table.setRowHeight(60);

                    table.getColumnModel().getColumn(2).setCellRenderer(
                            (table, value, isSelected, hasFocus, row, column) -> {

                                JLabel label = new JLabel();

                                java.util.Optional.ofNullable(value).ifPresent(v -> {
                                    ImageIcon icon = new ImageIcon(v.toString());
                                    Image img = icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                                    label.setIcon(new ImageIcon(img));
                                });

                                return label;
                            }
                    );

                });
    }
    @Override
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}