package com.watchchat.whatsapp.sdk;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;

/* JADX INFO: loaded from: classes5.dex */
public final class WhatsAppBackgroundService extends Service {

    /* JADX INFO: renamed from: a */
    public PowerManager.WakeLock f68898a;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        WhatsAppBackgroundController whatsAppBackgroundController;
        super.onCreate();
        synchronized (WhatsAppBackgroundController.class) {
            whatsAppBackgroundController = WhatsAppBackgroundController.f68890h;
        }
        if (whatsAppBackgroundController == null || whatsAppBackgroundController.managedAccountCount() == 0) {
            stopSelf();
            return;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(whatsAppBackgroundController.m66253b(), whatsAppBackgroundController.m66252a(), 512);
        } else {
            startForeground(whatsAppBackgroundController.m66253b(), whatsAppBackgroundController.m66252a());
        }
        PowerManager powerManager = (PowerManager) getSystemService("power");
        if (powerManager != null) {
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, getPackageName() + ":watchchat-whatsapp-background");
            this.f68898a = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            this.f68898a.acquire();
        }
        whatsAppBackgroundController.m66254c();
    }

    @Override // android.app.Service
    public void onDestroy() {
        WhatsAppBackgroundController whatsAppBackgroundController;
        synchronized (WhatsAppBackgroundController.class) {
            whatsAppBackgroundController = WhatsAppBackgroundController.f68890h;
        }
        if (whatsAppBackgroundController != null) {
            whatsAppBackgroundController.m66255d();
        }
        PowerManager.WakeLock wakeLock = this.f68898a;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.f68898a.release();
        }
        this.f68898a = null;
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        WhatsAppBackgroundController whatsAppBackgroundController;
        synchronized (WhatsAppBackgroundController.class) {
            whatsAppBackgroundController = WhatsAppBackgroundController.f68890h;
        }
        if (whatsAppBackgroundController != null && whatsAppBackgroundController.managedAccountCount() != 0) {
            return 2;
        }
        stopSelf(i11);
        return 2;
    }
}
