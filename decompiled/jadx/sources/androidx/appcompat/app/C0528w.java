package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import com.hjq.permissions.Permission;
import java.util.Calendar;
import p402j1.C14718d;

/* JADX INFO: renamed from: androidx.appcompat.app.w */
/* JADX INFO: loaded from: classes.dex */
public class C0528w {

    /* JADX INFO: renamed from: d */
    public static C0528w f1950d;

    /* JADX INFO: renamed from: a */
    public final Context f1951a;

    /* JADX INFO: renamed from: b */
    public final LocationManager f1952b;

    /* JADX INFO: renamed from: c */
    public final a f1953c = new a();

    /* JADX INFO: renamed from: androidx.appcompat.app.w$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public boolean f1954a;

        /* JADX INFO: renamed from: b */
        public long f1955b;
    }

    public C0528w(Context context, LocationManager locationManager) {
        this.f1951a = context;
        this.f1952b = locationManager;
    }

    /* JADX INFO: renamed from: a */
    public static C0528w m2028a(Context context) {
        if (f1950d == null) {
            Context applicationContext = context.getApplicationContext();
            f1950d = new C0528w(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f1950d;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: b */
    public final Location m2029b() {
        Location locationM2030c = C14718d.m76437b(this.f1951a, Permission.ACCESS_COARSE_LOCATION) == 0 ? m2030c("network") : null;
        Location locationM2030c2 = C14718d.m76437b(this.f1951a, Permission.ACCESS_FINE_LOCATION) == 0 ? m2030c("gps") : null;
        if (locationM2030c2 == null || locationM2030c == null) {
            return locationM2030c2 != null ? locationM2030c2 : locationM2030c;
        }
        return locationM2030c2.getTime() > locationM2030c.getTime() ? locationM2030c2 : locationM2030c;
    }

    /* JADX INFO: renamed from: c */
    public final Location m2030c(String str) {
        try {
            if (this.f1952b.isProviderEnabled(str)) {
                return this.f1952b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e10) {
            Log.d("TwilightManager", "Failed to get last known location", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m2031d() {
        a aVar = this.f1953c;
        if (m2032e()) {
            return aVar.f1954a;
        }
        Location locationM2029b = m2029b();
        if (locationM2029b != null) {
            m2033f(locationM2029b);
            return aVar.f1954a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i10 = Calendar.getInstance().get(11);
        return i10 < 6 || i10 >= 22;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m2032e() {
        return this.f1953c.f1955b > System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: f */
    public final void m2033f(Location location) {
        long j10;
        a aVar = this.f1953c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0527v c0527vM2026b = C0527v.m2026b();
        c0527vM2026b.m2027a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        c0527vM2026b.m2027a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z10 = c0527vM2026b.f1949c == 1;
        long j11 = c0527vM2026b.f1948b;
        long j12 = c0527vM2026b.f1947a;
        c0527vM2026b.m2027a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j13 = c0527vM2026b.f1948b;
        if (j11 == -1 || j12 == -1) {
            j10 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j12) {
                j11 = j13;
            } else if (jCurrentTimeMillis > j11) {
                j11 = j12;
            }
            j10 = j11 + 60000;
        }
        aVar.f1954a = z10;
        aVar.f1955b = j10;
    }
}
