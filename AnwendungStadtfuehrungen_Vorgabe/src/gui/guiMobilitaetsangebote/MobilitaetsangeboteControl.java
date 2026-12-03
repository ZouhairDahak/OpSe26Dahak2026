package gui.guiMobilitaetsangebote;
import business.BahnhoefeModel;
import javafx.stage.Stage;
import observer.Observer;
public class MobilitaetsangeboteControl implements Observer {	
	private MobilitaetsangeboteView
 		mobilitaetsangeboteView;
	private BahnhoefeModel bahnhoefeModel;
	public MobilitaetsangeboteControl(Stage primaryStage){
 		this.bahnhoefeModel = BahnhoefeModel.getInstance(); 		
		this.mobilitaetsangeboteView 
		 	= new MobilitaetsangeboteView(this, primaryStage,
			bahnhoefeModel);
		this.bahnhoefeModel.addObserver(this);
	}
	@Override
	public void update() {
		mobilitaetsangeboteView.zeigeBahnhoefeAn();
	}
}
