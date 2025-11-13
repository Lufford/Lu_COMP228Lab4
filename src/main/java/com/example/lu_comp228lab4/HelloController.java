package com.example.lu_comp228lab4;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class HelloController {
    @FXML private RadioButton compButton, businessButton;
    @FXML private TextField fullName, address, province, city, postalCode, phoneNumber, email;
    @FXML private Button displayButton;
    @FXML private TextArea displayText;
    @FXML private ComboBox<String> courseDropDown;
    @FXML private ListView<String> courseList;
    @FXML private CheckBox studentCouncil, volunteerWork;
    private String program;


    public void initialize() {
        ToggleGroup toggleGroup = new ToggleGroup();
        compButton.setToggleGroup(toggleGroup);
        businessButton.setToggleGroup(toggleGroup);


        toggleGroup.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
            courseList.getItems().clear();
           displaySelectedCourse(newValue);
        });

        courseDropDown.setOnAction(event -> {
            String selected = courseDropDown.getValue();

            if (selected == null) {
                return;
            }
            if((courseList.getItems().contains(selected))) {
                return;
            }
            courseList.getItems().add(selected);
        });

        displayButton.setOnAction(e -> displayData());
    }

    public void displayData() {
        String fullNameText = fullName.getText();
        String addressText = address.getText();
        String provinceText = province.getText();
        String cityText = city.getText();
        String postalCodeText = postalCode.getText();
        String phoneNumberText = phoneNumber.getText();
        String emailText = email.getText();

        if(fullNameText.isEmpty() || addressText.isEmpty() || provinceText.isEmpty() ||  cityText.isEmpty() || postalCodeText.isEmpty() ||  phoneNumberText.isEmpty() || emailText.isEmpty()) {
            displayText.setText("Please fill all the fields");
            return;
        }


        StringBuilder listOfCourses = new StringBuilder();
        String extracurricular = "";
        for(String course : courseList.getItems()) {
            listOfCourses.append(course).append("\n");
        }
        if(studentCouncil.isSelected()) {
            extracurricular += "Student Council\n";
        }

        if(volunteerWork.isSelected()) {
            extracurricular += "Volunteer Work\n";
        }
        displayText.setText(fullNameText + ", " + addressText + ", " + cityText + ", " + provinceText + ", " + postalCodeText + ", "
                + phoneNumberText + ", " + emailText + "\n" + "\nProgram: " + program + "\nCourses:\n" + listOfCourses + "\nExtracurricular\n" + extracurricular);
    }

    public void displaySelectedCourse(Toggle selectedToggle) {
        ObservableList<String> items = FXCollections.observableArrayList();
        if(selectedToggle == compButton) {
            program = "Computer Science";
            items.add("Python");
            items.add("Java");
            items.add("C#");
            items.add("PHP");
            items.add("JavaScript");
            items.add("C++");
            items.add("C");
        }
        else if(selectedToggle == businessButton) {
            program = "Business";
            items.add("Business Management");
            items.add("Project Management");
            items.add("Mathematics");
            items.add("Economics");
        }

        courseDropDown.setItems(items);
    }
}
