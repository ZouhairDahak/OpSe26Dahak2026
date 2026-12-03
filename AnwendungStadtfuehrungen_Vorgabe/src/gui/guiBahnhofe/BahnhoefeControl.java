package gui.guiBahnhofe;
import java.io.IOException;

import business.BahnhoefeModel;
import business.Bahnhof;
import javafx.stage.Stage;
import observer.Observer;
public class BahnhoefeControl implements Observer{
	private BahnhoefeView view;
	private BahnhoefeModel model;
	
	public BahnhoefeControl(Stage stage) {
		model = BahnhoefeModel.getInstance();
		view = new BahnhoefeView(stage, this);
		model.addObserver(this);
	}
	@Override
	public void update() {
		zeigeBahnhoefeAn();
	}
	
	public void nehmeBahnhofAuf(){
    	try{ 
    		String name = view.getName();
    		String ort = view.getOrt();
    		int AnzahlGleise = Integer.parseInt(view.getAnzahlGleise());
    		int LetzteRenovierung = 	Integer.parseInt(view.getLetzteRenovierung());
    		String Zugarten = view.getZugarten();
    		Bahnhof bahnhof = new Bahnhof( name,  ort, AnzahlGleise, LetzteRenovierung, Zugarten.split(";"));
    		model.setBanhof(bahnhof);
       	}
       	catch(Exception exc){
       		view.zeigeFehlermeldungsfensterAn(exc.getMessage());
     	}
    }
    public void zeigeBahnhoefeAn(){
    	Bahnhof bahnhof = model.getBanhof();
    	if(bahnhof != null){
    		view.zeigeText(bahnhof.gibBahnhofZurueck(' '));
    	}
    	else{
    		view.zeigeInformationsfensterAn("Bisher wurde keine Bahnhof aufgenommen!");
    	}
    }
    
    
    public void leseAusDatei(String typ){
    	try {
      		model.leseBahnhoefeAusDatei(typ);
		}
		catch(IOException exc){
			view.zeigeFehlermeldungsfensterAn(
				"IOException beim Lesen!");
		}
		catch(Exception exc){
			view.zeigeFehlermeldungsfensterAn(
				"Unbekannter Fehler beim Lesen!");
		}
	}
    public void schreibeInDatei(String typ) {
    	try {
    		if("csv".equals(typ)) {
    			model.schreibeBahnhoefeInCsvDatei();
    			view.zeigeInformationsfensterAn("CSV-Datei erfolgreich gespeichert!");
    		}else if("txt".equals(typ)) {
    			model.schreibeBahnhoefeInTxtDatei();
    			view.zeigeInformationsfensterAn("TXT-Datei erfolgreich gespeichert!");
    		}else{
    			view.zeigeInformationsfensterAn("Noch nicht implementiert!");
    		}
    	}catch(IOException exc) {
    		view.zeigeFehlermeldungsfensterAn("IOException beim Speichern!");
    	}catch(Exception e) {
    		view.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
    	}
    }
}
