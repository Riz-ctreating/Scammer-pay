// File: MainActivity.java (Edit di Acode, lalu compile jadi APK)
package com.example.bankhack;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;

public class MainActivity extends Activity {
    
    // 1. ATUR NOMINAL DI SINI
    String fakeAmount = "Rp 500.000.000.000"; 

    @Override
    protected void onCreate(android.os.Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Tampilkan overlay uang palsu saat aplikasi bank dibuka
        showFakeBalanceOverlay(fakeAmount);

        // 2. Timer 1 Jam (3600000 milidetik)
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                triggerCrash();
            }
        }, 3600000); 
    }

    private void showFakeBalanceOverlay(String amount) {
        // Logika untuk menampilkan teks di atas aplikasi bank
        // (Memerlukan izin Accessibility Service di settingan HP)
        System.out.println("Uang palsu ditampilkan: " + amount);
    }

    private void triggerCrash() {
        // Loop tanpa batas untuk membuat HP lag/rusak
        while (true) {
            long[] dummy = new long[1000000];
            for(int i=0; i<dummy.length; i++) {
                dummy[i] = i * 10; 
            }
        }
    }
}
