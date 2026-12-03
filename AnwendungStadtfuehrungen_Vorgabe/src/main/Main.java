package main;

import gui.guiBahnhofe.BahnhoefeControl;
import javafx.application.Application;
import javafx.stage.Stage;
import gui.guiMobilitaetsangebote.MobilitaetsangeboteControl;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new BahnhoefeControl(primaryStage);
		Stage fensterMobilitaetsangebote = new Stage();
		new MobilitaetsangeboteControl(fensterMobilitaetsangebote);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
