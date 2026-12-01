package com.baidu.p233vi;

import android.annotation.SuppressLint;
import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class VGps {

    /* JADX INFO: renamed from: a */
    private static int f39526a = 3;

    /* JADX INFO: renamed from: b */
    @SuppressLint({"HandlerLeak"})
    private static Handler f39527b = new HandlerC8155c();

    /* JADX INFO: renamed from: c */
    private GpsStatus.Listener f39528c = new C8153a();

    /* JADX INFO: renamed from: d */
    private LocationListener f39529d = new C8154b();

    /* JADX INFO: renamed from: e */
    private LocationManager f39530e = null;

    /* JADX INFO: renamed from: f */
    private GpsStatus f39531f = null;

    /* JADX INFO: renamed from: g */
    private int f39532g = 0;

    /* JADX INFO: renamed from: h */
    private int f39533h = 0;

    /* JADX INFO: renamed from: com.baidu.vi.VGps$a */
    public class C8153a implements GpsStatus.Listener {
        public C8153a() {
        }

        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i10) {
            if (i10 == 2) {
                VGps.this.updateGps(0.0d, 0.0d, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0);
                return;
            }
            if (i10 != 4) {
                return;
            }
            if (VGps.this.f39530e != null) {
                GpsStatus gpsStatus = VGps.this.f39531f;
                VGps vGps = VGps.this;
                if (gpsStatus == null) {
                    vGps.f39531f = vGps.f39530e.getGpsStatus(null);
                } else {
                    vGps.f39530e.getGpsStatus(VGps.this.f39531f);
                }
            }
            Iterator<GpsSatellite> it = VGps.this.f39531f.getSatellites().iterator();
            int i11 = 0;
            while (it.hasNext()) {
                if (it.next().usedInFix()) {
                    i11++;
                }
            }
            if (i11 < VGps.f39526a && VGps.this.f39532g >= VGps.f39526a) {
                VGps.this.m43087b();
            }
            VGps.this.f39532g = i11;
        }
    }

    /* JADX INFO: renamed from: com.baidu.vi.VGps$b */
    public class C8154b implements LocationListener {
        public C8154b() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location != null) {
                float accuracy = location.hasAccuracy() ? location.getAccuracy() : LlmConfig.TEMPERATURE_MIN;
                int i10 = VGps.this.f39532g;
                int i11 = VGps.f39526a;
                VGps vGps = VGps.this;
                if (i10 >= i11) {
                    vGps.updateGps(location.getLongitude(), location.getLatitude(), (float) (((double) location.getSpeed()) * 3.6d), location.getBearing(), accuracy, VGps.this.f39532g);
                } else {
                    vGps.m43087b();
                }
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            VGps.this.updateGps(0.0d, 0.0d, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0);
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i10, Bundle bundle) {
            if (i10 == 0 || i10 == 1) {
                VGps.this.updateGps(0.0d, 0.0d, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.vi.VGps$c */
    public static class HandlerC8155c extends Handler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            VGps vGps = (VGps) message.obj;
            if (vGps == null) {
                return;
            }
            int i10 = message.what;
            if (i10 == 1) {
                if (vGps.f39532g < VGps.f39526a) {
                    vGps.updateGps(0.0d, 0.0d, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0);
                }
            } else {
                if (i10 == 2) {
                    if (VIContext.getContext() != null) {
                        vGps.f39530e = (LocationManager) VIContext.getContext().getSystemService("location");
                        vGps.f39530e.addGpsStatusListener(vGps.f39528c);
                        return;
                    }
                    return;
                }
                if (i10 == 3 && vGps.f39530e != null) {
                    vGps.f39530e.removeGpsStatusListener(vGps.f39528c);
                    vGps.f39530e.removeUpdates(vGps.f39529d);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public synchronized void m43087b() {
        if (!f39527b.hasMessages(1)) {
            f39527b.sendMessageDelayed(f39527b.obtainMessage(1, this), 3000L);
        }
    }

    public int getGpsSatellitesNum() {
        return this.f39532g;
    }

    public boolean init() {
        f39527b.removeMessages(2);
        Handler handler = f39527b;
        handler.sendMessage(handler.obtainMessage(2, this));
        return true;
    }

    public boolean unInit() {
        f39527b.removeMessages(1);
        f39527b.removeMessages(3);
        Handler handler = f39527b;
        handler.sendMessage(handler.obtainMessage(3, this));
        return true;
    }

    public native void updateGps(double d10, double d11, float f10, float f11, float f12, int i10);
}
