package business;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import fileCreatorsDahak.CsvCreator;
import fileCreatorsDahak.ReaderProductDahak;
import fileCreatorsDahak.ReaderCreatorDahak;
import fileCreatorsDahak.TxtCreator;
import java.util.*;
import observer.Observable;
import observer.Observer;

public class BahnhoefeModel implements Observable{
	private static final BahnhoefeModel INSTANCE = new BahnhoefeModel();
	private BahnhoefeModel() {
		
	}
	public static BahnhoefeModel getInstance() {
		return INSTANCE;
	}
	private final List<Observer> observers = new ArrayList<>();
	@Override
	public void addObserver(Observer observer) {
		if(!observers.contains(observer)) {
			observers.add(observer);
		}
	}
	@Override
	public void removeObserver(Observer observer) {
		observers.remove(observer);
	}
	@Override
	public void notifyObservers() {
		for(Observer observer:observers) {
			observer.update();
		}
	}
	//private Bahnhof banhof;
	private ArrayList<Bahnhof> bahnhoefe = new ArrayList<>();
	public List<Bahnhof> getBanhoefe() {
		return Collections.unmodifiableList(bahnhoefe);
	}

	public void addBanhof(Bahnhof banhof) {
		bahnhoefe.add(banhof);
		notifyObservers();
	}
	public void schreibeBahnhoefeInCsvDatei() throws IOException{
		try(BufferedWriter aus = new BufferedWriter(new FileWriter("BahnhoefeAusgabe.csv", true))){
			for(Bahnhof bahnhof:bahnhoefe) {
				aus.write(bahnhof.getName()+ ";"
						+bahnhof.getOrt()+";"
						+bahnhof.getAnzahlGleise()+";"
						+bahnhof.getLetzteRenovierung()+";"
						+bahnhof.getZugartenAlsString('_'));
				aus.newLine();
			}
		}
	}
	public void schreibeBahnhoefeInTxtDatei() throws IOException{
		try(BufferedWriter aus = new BufferedWriter(new FileWriter("BahnhoefeAusgabe.txt", true))){
			for(Bahnhof bahnhof: bahnhoefe) {
				aus.write(bahnhof.gibBahnhofZurueck(';'));
			}
		}
		
	}
	public void leseBahnhoefeAusDatei(String typ) throws IOException{
		ReaderCreatorDahak creator;
		if("csv".equals(typ)) {
			creator = new CsvCreator();
		}else {
			creator = new TxtCreator();
		}
		ReaderProductDahak reader = creator.factoryMethod();
		try {
			String[] daten = reader.leseAusDatei();
			Bahnhof bahnhof = new Bahnhof(daten[0], 
					daten[1], 
					Integer.parseInt(daten[2]), 
					Integer.parseInt(daten[3]), 
					daten[4].split("_"));
			this.addBanhof(bahnhof);
			
		}finally {
			reader.schliesseDatei();
		}
		
		}
	public void leseBahnhoefeAusTxtDatei() throws IOException {
		ReaderCreatorDahak creator = new TxtCreator();
		ReaderProductDahak reader = creator.factoryMethod();
		try {
			String[] daten = reader.leseAusDatei();
			if (daten.length != 5) {
		        throw new IOException("Die Zeile muss fünf Felder enthalten.");
		    }
			
			Bahnhof bahnhof = new Bahnhof(daten[0], 
					daten[1], 
					Integer.parseInt(daten[2]), 
					Integer.parseInt(daten[3]), 
					daten[4].split("_"));
			this.addBanhof(bahnhof);
			
		}finally {
			reader.schliesseDatei();
		}
		
	
}}
