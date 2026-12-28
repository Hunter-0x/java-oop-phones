package ua.edu.sumdu.j2se.phones.gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import ua.edu.sumdu.j2se.phones.GamingPhone;
import ua.edu.sumdu.j2se.phones.KeypadPhone;
import ua.edu.sumdu.j2se.phones.Phone;
import ua.edu.sumdu.j2se.phones.PhoneColor;
import ua.edu.sumdu.j2se.phones.PhoneFileStorage;
import ua.edu.sumdu.j2se.phones.RuggedPhone;
import ua.edu.sumdu.j2se.phones.SmartPhone;
import ua.edu.sumdu.j2se.phones.Store;

import java.util.ArrayList;

/**
 * JavaFX GUI для додавання телефонів, перегляду короткого списку з UUID та пошуку за UUID.
 */
public class MainApp extends Application {

    private final Store store = new Store("TechStore Sumy", "вул. Соборна, 15");
    private final ListView<String> shortListView = new ListView<>();
    private final TextArea detailsArea = new TextArea();

    @Override
    public void start(Stage stage) {
        PhoneFileStorage.loadIntoStore(store, "input.txt");

        ComboBox<String> typeBox = new ComboBox<>();
        typeBox.getItems().addAll("SmartPhone", "GamingPhone", "KeypadPhone", "RuggedPhone");
        typeBox.setValue("SmartPhone");

        TextField brandField = new TextField();
        brandField.setPromptText("Наприклад, Samsung");
        TextField modelField = new TextField();
        modelField.setPromptText("Наприклад, Galaxy S24");
        TextField priceField = new TextField();
        priceField.setPromptText("Наприклад, 34999");
        TextField batteryField = new TextField();
        batteryField.setPromptText("Наприклад, 4500");

        ComboBox<PhoneColor> colorBox = new ComboBox<>();
        colorBox.getItems().addAll(PhoneColor.values());
        colorBox.setValue(PhoneColor.BLACK);

        Label statusLabel = new Label("Готово до роботи.");
        Button addButton = new Button("Додати");
        addButton.setOnAction(e -> {
            try {
                Phone phone = createPhone(
                        typeBox.getValue(),
                        brandField.getText(),
                        modelField.getText(),
                        Double.parseDouble(priceField.getText().trim().replace(',', '.')),
                        Integer.parseInt(batteryField.getText().trim()),
                        colorBox.getValue()
                );
                store.addNewPhone(phone, 1);
                refreshShortList();
                statusLabel.setText("Додано: " + phone.toShortString());
                brandField.clear();
                modelField.clear();
                priceField.clear();
                batteryField.clear();
            } catch (Exception ex) {
                statusLabel.setText("Помилка: " + ex.getMessage());
            }
        });

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(8);
        form.addRow(0, new Label("Тип:"), typeBox, new Label("Колір:"), colorBox);
        form.addRow(1, new Label("Бренд:"), brandField, new Label("Модель:"), modelField);
        form.addRow(2, new Label("Ціна (грн):"), priceField, new Label("Батарея (мА·год):"), batteryField);
        form.add(addButton, 0, 3);
        form.add(statusLabel, 1, 3, 3, 1);

        shortListView.setPrefHeight(170);
        refreshShortList();

        TextField uuidInput = new TextField();
        uuidInput.setPromptText("Введіть UUID для пошуку...");
        uuidInput.setPrefWidth(360);

        Button findButton = new Button("Знайти");
        findButton.setOnAction(e -> {
            try {
                Phone found = store.findByUuid(uuidInput.getText());
                if (found == null) {
                    detailsArea.setText("Об'єкт із таким UUID не знайдено.");
                } else {
                    detailsArea.setText("Знайдений об'єкт:\n" + found.toString()
                            + "\nКількість на складі: " + store.getQuantityOf(found));
                }
            } catch (IllegalArgumentException ex) {
                detailsArea.setText("Помилка формату UUID: " + ex.getMessage());
            }
        });

        HBox searchRow = new HBox(10, new Label("UUID:"), uuidInput, findButton);

        detailsArea.setEditable(false);
        detailsArea.setWrapText(true);
        detailsArea.setPrefHeight(110);

        VBox root = new VBox(12,
                new Label("Додавання нового телефону:"),
                form,
                new Label("Колекція (короткий формат + UUID):"),
                shortListView,
                new Label("Пошук за UUID:"),
                searchRow,
                detailsArea
        );
        root.setPadding(new Insets(14));

        stage.setTitle("Магазин телефонів — UUID + JavaFX (ЛР16)");
        stage.setScene(new Scene(root, 720, 560));
        stage.show();
    }

    private Phone createPhone(String type, String brand, String model,
                              double price, int battery, PhoneColor color) {
        switch (type) {
            case "GamingPhone":
                return new GamingPhone(brand, model, price, battery, color, "Android", 256, 50, 144, true);
            case "KeypadPhone":
                return new KeypadPhone(brand, model, price, battery, color, 2, true);
            case "RuggedPhone":
                return new RuggedPhone(brand, model, price, battery, color, 2, true, "IP68", 2.0);
            default:
                return new SmartPhone(brand, model, price, battery, color, "Android", 128, 50);
        }
    }

    private void refreshShortList() {
        shortListView.getItems().clear();
        ArrayList<Phone> list = store.getPhones();
        for (int i = 0; i < list.size(); i++) {
            shortListView.getItems().add(list.get(i).toShortString());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
