package com.baidu.location.p070b;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.baidu.location.b.q */
/* JADX INFO: loaded from: classes2.dex */
public class C3664q {

    /* JADX INFO: renamed from: a */
    public List<c> f17294a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b */
    private LocationManager f17295b = null;

    /* JADX INFO: renamed from: c */
    private b f17296c = null;

    /* JADX INFO: renamed from: d */
    private boolean f17297d = false;

    /* JADX INFO: renamed from: com.baidu.location.b.q$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static C3664q f17298a = new C3664q();
    }

    /* JADX INFO: renamed from: com.baidu.location.b.q$b */
    public class b implements LocationListener {
        private b() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location == null) {
                return;
            }
            try {
                Iterator<c> it = C3664q.this.f17294a.iterator();
                while (it.hasNext()) {
                    it.next().mo16023a(location);
                }
            } catch (Exception unused) {
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i10, Bundle bundle) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.b.q$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo16023a(Location location);
    }

    /* JADX INFO: renamed from: a */
    public void m16018a(Context context, Looper looper) {
        try {
            if (this.f17295b == null) {
                this.f17295b = (LocationManager) context.getSystemService("location");
            }
            if (this.f17296c == null) {
                this.f17296c = new b();
            }
            LocationManager locationManager = this.f17295b;
            if (locationManager == null || !locationManager.isProviderEnabled("network")) {
                return;
            }
            this.f17295b.requestLocationUpdates("network", 1000L, LlmConfig.TEMPERATURE_MIN, this.f17296c, looper);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public void m16021b() {
        LocationManager locationManager;
        b bVar = this.f17296c;
        if (bVar == null || (locationManager = this.f17295b) == null) {
            return;
        }
        locationManager.removeUpdates(bVar);
        this.f17296c = null;
    }

    /* JADX INFO: renamed from: a */
    public static C3664q m16017a() {
        return a.f17298a;
    }

    /* JADX INFO: renamed from: a */
    public void m16019a(c cVar) {
        if (cVar == null) {
            return;
        }
        this.f17294a.remove(cVar);
        if (this.f17294a.size() == 0 && this.f17297d) {
            m16021b();
            this.f17297d = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16020a(c cVar, Context context, Looper looper) {
        if (cVar == null) {
            return;
        }
        if (!this.f17294a.contains(cVar)) {
            this.f17294a.add(cVar);
        }
        if (this.f17294a.size() != 1 || this.f17297d) {
            return;
        }
        m16018a(context, looper);
        this.f17297d = true;
    }
}
