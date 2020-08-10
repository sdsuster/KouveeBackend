package com.example.Kouvee;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.FileInputStream;

@SpringBootApplication
public class KouveeApplication {

	public static void main(String[] args) {
		System.out.println("Hello Docker 2");
		SpringApplication.run(KouveeApplication.class, args);
		try {
			FileInputStream serviceAccount =
					new FileInputStream("storage/default/kouveep3l-k1-firebase-adminsdk-iewli-949c025fd4.json");

			FirebaseOptions options = new FirebaseOptions.Builder()
					.setCredentials(GoogleCredentials.fromStream(serviceAccount))
					.setDatabaseUrl("https://kouveep3l-k1.firebaseio.com")
					.build();
			if(FirebaseApp.getApps().isEmpty()) { //<--- check with this line
				FirebaseApp.initializeApp(options);
			}
		}catch (Exception e){
			e.printStackTrace();
		}

	}


}
