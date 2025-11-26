package org.vestrin.application;

import javafx.stage.Stage;
import org.vestrin.GUI.GUI;
import org.vestrin.services.ButtonService;
import org.vestrin.wrappers.MemberWrapper;

public class Program {
    public void run (Stage primaryStage){
        MemberWrapper memberWrapper = new MemberWrapper();
        GUI gui = new GUI(memberWrapper);
        gui.createLayout(primaryStage);
    }
}
