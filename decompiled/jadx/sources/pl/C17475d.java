package pl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Looper;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;
import p467lq.C15836a;
import p610rk.C18163l;
import p610rk.InterfaceC18154c;
import p610rk.InterfaceC18162k;

/* JADX INFO: renamed from: pl.d */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"MissingPermission"})
public final class C17475d implements InterfaceC18154c {

    /* JADX INFO: renamed from: c */
    public static final a f89097c = new a(null);

    /* JADX INFO: renamed from: a */
    public LocationManager f89098a;

    /* JADX INFO: renamed from: b */
    public LocationListener f89099b;

    /* JADX INFO: renamed from: a */
    public static void m85427a(C17475d c17475d, InterfaceC18162k interfaceC18162k, Location location) {
        location.getClass();
        c17475d.m85428b(location, interfaceC18162k);
    }

    /* JADX INFO: renamed from: b */
    public final void m85428b(Location location, InterfaceC18162k interfaceC18162k) {
        interfaceC18162k.mo1606a(new C18163l(location.getLatitude(), location.getLongitude(), System.currentTimeMillis()), location.hasAccuracy() ? location.getAccuracy() : -1.0f, location.hasSpeed() ? location.getSpeed() : -1.0f, -1);
    }

    @Override // p610rk.InterfaceC18154c
    public void start(Context context, final InterfaceC18162k interfaceC18162k) {
        String str;
        context.getClass();
        interfaceC18162k.getClass();
        stop();
        Object systemService = context.getApplicationContext().getSystemService("location");
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        if (locationManager == null) {
            interfaceC18162k.onError(-1, "系统定位服务不可用");
            return;
        }
        this.f89098a = locationManager;
        LocationListener locationListener = new LocationListener() { // from class: pl.c
            @Override // android.location.LocationListener
            public final void onLocationChanged(Location location) {
                C17475d.m85427a(this.f89095a, interfaceC18162k, location);
            }
        };
        this.f89099b = locationListener;
        try {
            if (locationManager.isProviderEnabled("gps")) {
                str = "gps";
            } else {
                if (!locationManager.isProviderEnabled("network")) {
                    interfaceC18162k.onError(-2, "GPS 与网络定位均未开启");
                    return;
                }
                str = "network";
            }
            locationManager.requestLocationUpdates(str, 1000L, LlmConfig.TEMPERATURE_MIN, locationListener, Looper.getMainLooper());
            C15836a.f84054a.m80962q("SystemSportLocSource").mo80953a("系统连续定位已启动，provider=".concat(str), new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("SystemSportLocSource").mo80955c(e10, "启动系统连续定位失败", new Object[0]);
            interfaceC18162k.onError(-1, "启动系统定位失败: " + e10.getMessage());
        }
    }

    @Override // p610rk.InterfaceC18154c
    public void stop() {
        LocationManager locationManager;
        try {
            LocationListener locationListener = this.f89099b;
            if (locationListener != null && (locationManager = this.f89098a) != null) {
                locationManager.removeUpdates(locationListener);
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("SystemSportLocSource").mo80955c(e10, "停止系统定位异常", new Object[0]);
        }
        this.f89099b = null;
        this.f89098a = null;
    }

    /* JADX INFO: renamed from: pl.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
