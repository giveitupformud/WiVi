package wivi.client;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import wivi.server.api.Response;

public class WiViController {

    @FXML
    private Button btn_search_stopid;
    @FXML
    private TextField txt_enter_stopid;
    @FXML
    private TextField txt_error_log_setup;
    @FXML
    private Label lbl_station_realtime;

    @FXML
    void onActionBtnSearchStopid(ActionEvent event) {
        if(txt_enter_stopid.getText().isEmpty()) {
            throw new RuntimeException();
        } else {
            Client client = new Client();
            client.clientRequestStopId(Integer.parseInt(txt_enter_stopid.getText()));
            populateRealtimeFields(client.getLatestResponse());
        }
    }

    void populateRealtimeFields(Response resp) {
        lbl_station_realtime.setText(resp.data().monitors().get(0).locationStop().properties().title());
    }

    public static void main(String[] args) {
        Application.launch(WiViApplication.class, args);
    }

}
