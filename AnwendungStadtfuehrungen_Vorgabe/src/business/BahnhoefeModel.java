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
	private Bahnhof banhof;

	public Bahnhof getBanhof() {
		return banhof;
	}

	public void setBanhof(Bahnhof banhof) {
		this.banhof = banhof;
		notifyObservers();
	}
	public void schreibeBahnhoefeInCsvDatei() throws IOException{
			BufferedWriter aus = new BufferedWriter(new FileWriter("BahnhoefeAusgabe.csv", true));
			aus.write(this.getBanhof().gibBahnhofZurueck(';'));
			aus.close();
			}
	public void schreibeBahnhoefeInTxtDatei() throws IOException{
		BufferedWriter aus = new BufferedWriter(new FileWriter("BahnhoefeAusgabe.txt", true));
		aus.write(this.getBanhof().gibBahnhofZurueck(';'));
		aus.close();
		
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
			this.setBanhof(bahnhof);
			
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
			this.setBanhof(bahnhof);
			
		}finally {
			reader.schliesseDatei();
		}
		
	
}}
