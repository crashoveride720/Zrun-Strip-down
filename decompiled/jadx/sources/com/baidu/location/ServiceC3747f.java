package com.baidu.location;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Process;
import android.util.Log;
import com.baidu.location.p074d.ServiceC3735a;

/* JADX INFO: renamed from: com.baidu.location.f */
/* JADX INFO: loaded from: classes2.dex */
public class ServiceC3747f extends Service {
    public static boolean isServing = false;
    public static boolean isStartedServing = false;

    /* JADX INFO: renamed from: mC */
    public static Context f17902mC = null;
    public static String replaceFileName = "repll.jar";

    /* JADX INFO: renamed from: a */
    LLSInterface f17903a = null;

    /* JADX INFO: renamed from: b */
    LLSInterface f17904b = null;

    /* JADX INFO: renamed from: c */
    LLSInterface f17905c = null;

    public static float getFrameVersion() {
        return 9.643f;
    }

    public static String getJarFileName() {
        return "app.jar";
    }

    public static Context getServiceContext() {
        return f17902mC;
    }

    public static void setServiceContext(Context context) {
        f17902mC = context;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        LLSInterface lLSInterface = this.f17905c;
        if (lLSInterface != null) {
            return lLSInterface.onBind(intent);
        }
        return null;
    }

    @Override // android.app.Service
    @SuppressLint({"NewApi"})
    public void onCreate() {
        if (isServing) {
            Log.d("baidu_location_service", "baidu location service can not start again ...20190306..." + Process.myPid());
            return;
        }
        f17902mC = getApplicationContext();
        System.currentTimeMillis();
        this.f17904b = new ServiceC3735a();
        LLSInterface lLSInterface = this.f17903a;
        if (lLSInterface == null || lLSInterface.getVersion() < this.f17904b.getVersion()) {
            this.f17905c = this.f17904b;
            this.f17903a = null;
        } else {
            this.f17905c = this.f17903a;
            this.f17904b = null;
        }
        isServing = true;
        this.f17905c.onCreate(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        isServing = false;
        LLSInterface lLSInterface = this.f17905c;
        if (lLSInterface != null) {
            lLSInterface.onDestroy();
        }
        if (isStartedServing) {
            stopForeground(true);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        if (intent != null) {
            try {
                int intExtra = intent.getIntExtra("command", 0);
                if (intExtra == 1) {
                    startForeground(intent.getIntExtra("id", 0), (Notification) intent.getParcelableExtra("notification"));
                    isStartedServing = true;
                } else if (intExtra == 2) {
                    stopForeground(intent.getBooleanExtra("removenotify", true));
                    isStartedServing = false;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        LLSInterface lLSInterface = this.f17905c;
        if (lLSInterface == null) {
            return 2;
        }
        return lLSInterface.onStartCommand(intent, i10, i11);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        LLSInterface lLSInterface = this.f17905c;
        if (lLSInterface != null) {
            lLSInterface.onTaskRemoved(intent);
        }
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return false;
    }
}
