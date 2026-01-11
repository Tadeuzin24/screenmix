package com.tadeuzin.Screenmix;

import com.tadeuzin.Screenmix.model.DataSeries;
import com.tadeuzin.Screenmix.service.ConvertData;
import com.tadeuzin.Screenmix.service.TitleClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenmixApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmixApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		var titleClient = new TitleClient();
		var json = titleClient.obterDados("https://www.omdbapi.com/?t=mr+robot&apikey=bbbd1d35");
		System.out.println(json);
		ConvertData convertData = new ConvertData();
		DataSeries dataSeries = convertData.obterDados(json, DataSeries.class);
		System.out.println(dataSeries);
	}
}
