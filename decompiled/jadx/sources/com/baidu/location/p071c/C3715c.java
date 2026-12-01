package com.baidu.location.p071c;

import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.os.Looper;
import com.baidu.location.p070b.C3646a;
import com.baidu.location.p070b.C3664q;
import com.baidu.location.p075e.C3746h;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.baidu.location.c.c */
/* JADX INFO: loaded from: classes2.dex */
public class C3715c {

    /* JADX INFO: renamed from: a */
    public b f17471a = null;

    /* JADX INFO: renamed from: b */
    public Location f17472b = null;

    /* JADX INFO: renamed from: c */
    public Location f17473c = null;

    /* JADX INFO: renamed from: d */
    public long f17474d = 0;

    /* JADX INFO: renamed from: e */
    public long f17475e = 0;

    /* JADX INFO: renamed from: f */
    private Timer f17476f = null;

    /* JADX INFO: renamed from: g */
    private TimerTask f17477g = null;

    /* JADX INFO: renamed from: com.baidu.location.c.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static C3715c f17479a = new C3715c();
    }

    /* JADX INFO: renamed from: com.baidu.location.c.c$b */
    public class b implements C3664q.c {
        private b() {
        }

        @Override // com.baidu.location.p070b.C3664q.c
        /* JADX INFO: renamed from: a */
        public void mo16023a(Location location) {
            if (location == null) {
                return;
            }
            C3715c c3715c = C3715c.this;
            c3715c.f17472b = location;
            c3715c.f17475e = System.currentTimeMillis();
        }
    }

    /* JADX INFO: renamed from: d */
    private synchronized void m16226d() {
        try {
            TimerTask timerTask = this.f17477g;
            if (timerTask != null) {
                timerTask.cancel();
                this.f17477g = null;
            }
            Timer timer = this.f17476f;
            if (timer != null) {
                timer.cancel();
                this.f17476f.purge();
                this.f17476f = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16227a(Context context) {
        if (Build.VERSION.SDK_INT >= 31 && C3746h.f17826aF != 0) {
            if (!C3746h.m16496h(context)) {
                m16231b();
                return;
            }
            m16226d();
            if (this.f17476f == null && this.f17477g == null) {
                this.f17476f = new Timer();
                TimerTask timerTask = new TimerTask() { // from class: com.baidu.location.c.c.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        C3715c.this.m16231b();
                    }
                };
                this.f17477g = timerTask;
                this.f17476f.schedule(timerTask, 60000L);
            }
            if (this.f17471a == null) {
                this.f17471a = new b();
                C3664q.m16017a().m16020a(this.f17471a, context, Looper.myLooper());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public String m16230b(Location location) {
        if (location != null) {
            return String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_n=%d&ll_t=%d&ll_r=%d", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Float.valueOf((float) (((double) location.getSpeed()) * 3.6d)), Float.valueOf(location.getBearing()), 0, Long.valueOf(location.getTime() / 1000), Integer.valueOf((int) (location.hasAccuracy() ? location.getAccuracy() : -1.0f)));
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public Location m16233c() {
        return System.currentTimeMillis() - this.f17474d < 30000 ? this.f17473c : System.currentTimeMillis() - this.f17475e < 30000 ? this.f17472b : null;
    }

    /* JADX INFO: renamed from: a */
    public static C3715c m16225a() {
        return a.f17479a;
    }

    /* JADX INFO: renamed from: a */
    public void m16228a(Location location) {
        this.f17473c = location;
        this.f17474d = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public boolean m16229a(Location location, Location location2) {
        if (location2 == null) {
            return false;
        }
        if (location == null) {
            return true;
        }
        try {
            float[] fArr = new float[2];
            Location.distanceBetween(location.getLatitude(), location.getLongitude(), location2.getLatitude(), location2.getLongitude(), fArr);
            return fArr[0] >= 100.0f;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m16231b() {
        try {
            if (this.f17471a != null) {
                C3664q.m16017a().m16019a(this.f17471a);
                this.f17471a = null;
            }
            m16226d();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m16232b(Context context) {
        if (Build.VERSION.SDK_INT >= 31 && C3646a.m15746a().f16731q != 0 && C3746h.m16496h(context)) {
            if (this.f17471a == null) {
                this.f17471a = new b();
            }
            C3664q.m16017a().m16020a(this.f17471a, context, Looper.getMainLooper());
        }
    }
}
