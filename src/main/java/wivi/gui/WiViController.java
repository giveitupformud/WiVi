package wivi.gui;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class WiViController {

    @FXML
    private Button btn_search_stopid;
    @FXML
    private TextField txt_enter_stopid;
    @FXML
    private TextField txt_error_log_setup;

    @FXML
    void onActionBtnSearchStopid(ActionEvent event) {
        if(txt_enter_stopid.getText().isEmpty()) {
            throw new RuntimeException();
        } else {

        }
    }

    public static void main(String[] args) {
        Application.launch(WiViApplication.class, args);
    }

}
