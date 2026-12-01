package com.baidu.navisdk.util.logic;

import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.Settings;
import com.baidu.navisdk.comapi.geolocate.InterfaceC4554b;
import com.baidu.navisdk.framework.interfaces.opendatasturct.C4710a;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.vdr.C5367a;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.C7393f;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.util.logic.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7361c extends AbstractC7364f {

    /* JADX INFO: renamed from: m */
    private static C7361c f35103m;

    /* JADX INFO: renamed from: g */
    private Handler f35104g;

    /* JADX INFO: renamed from: h */
    private long f35105h = 0;

    /* JADX INFO: renamed from: i */
    private final Runnable f35106i = new a();

    /* JADX INFO: renamed from: j */
    private final e f35107j = new b();

    /* JADX INFO: renamed from: k */
    private final InterfaceC4554b f35108k = new c();

    /* JADX INFO: renamed from: l */
    private final InterfaceC4554b f35109l = new d();

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.c$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C5367a.f26239a) {
                EnumC7268i.GPS.m38104a("mock vdr do not addLocSdk");
                return;
            }
            C7361c c7361c = C7361c.this;
            if (c7361c.f35131c) {
                c7361c.m38659j();
                C7361c.this.m38667r();
            }
            C7359a.m38638j().m38696a(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.c$b */
    public class b extends e {
        public b() {
            super(C7361c.this, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            EnumC7268i enumC7268i = EnumC7268i.GPS;
            if (enumC7268i.m38111a()) {
                enumC7268i.m38104a("gps lost one min");
            }
            C7361c c7361c = C7361c.this;
            c7361c.m38672b(c7361c.f35107j.f35114a);
            C7361c.this.f35104g.removeCallbacks(C7361c.this.f35107j);
            C7361c.this.f35107j.f35114a = false;
            C7361c.this.f35104g.postDelayed(C7361c.this.f35107j, 60000L);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.c$c */
    public class c implements InterfaceC4554b {
        public c() {
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onGpsStatusChange(boolean z10, boolean z11) {
            C7361c.this.m38654a(true, z10, z11);
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onLocationChange(C4906l c4906l) {
            C7361c.this.m38652a(true, c4906l);
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onWGS84LocationChange(C4906l c4906l, C4906l c4906l2) {
            C7361c.this.m38653a(true, c4906l, c4906l2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.c$d */
    public class d implements InterfaceC4554b {
        public d() {
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onGpsStatusChange(boolean z10, boolean z11) {
            C7361c.this.m38654a(false, z10, z11);
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onLocationChange(C4906l c4906l) {
            C7361c.this.m38652a(false, c4906l);
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onWGS84LocationChange(C4906l c4906l, C4906l c4906l2) {
            C7361c.this.m38653a(false, c4906l, c4906l2);
        }
    }

    private C7361c() {
        this.f35104g = null;
        this.f35104g = C7372n.m38790d().m38199a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public boolean m38659j() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Location", "addLocSdkLocation");
        }
        C7359a.m38638j().m38692a(this.f35109l);
        return true;
    }

    /* JADX INFO: renamed from: k */
    private void m38660k() {
        if (this.f35105h <= 0) {
            return;
        }
        C4906l c4906lM38701c = C7359a.m38638j().m38701c();
        int i10 = c4906lM38701c == null ? -1 : c4906lM38701c.f23369l;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f35105h;
        this.f35105h = 0L;
        C7411b.m39083r().m39087a("53.0.3.1781", "3", jElapsedRealtime + "", i10 + "");
        if (C5032a.m23099b().m23110b("gps_close_6001_stat", false)) {
            return;
        }
        C7393f.m38974n().m38979g(i10);
        C7393f.m38974n().m20614k();
    }

    /* JADX INFO: renamed from: l */
    public static synchronized C7361c m38661l() {
        try {
            if (f35103m == null) {
                f35103m = new C7361c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f35103m;
    }

    /* JADX INFO: renamed from: m */
    private void m38662m() {
        this.f35104g.removeCallbacks(this.f35106i);
        this.f35104g.postDelayed(this.f35106i, 2000L);
        C7359a.m38638j().m38696a(false);
    }

    /* JADX INFO: renamed from: n */
    private void m38663n() {
        if (C5044f.m23195c().f24119c.f24292g0 || C7369k.m38753r().m38768l()) {
            this.f35104g.removeCallbacks(this.f35107j);
            e eVar = this.f35107j;
            eVar.f35114a = true;
            this.f35104g.postDelayed(eVar, 5000L);
        }
    }

    /* JADX INFO: renamed from: o */
    private boolean m38664o() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Location", "removeLocSdk");
        }
        C7359a.m38638j().m38699b(this.f35109l);
        return true;
    }

    /* JADX INFO: renamed from: p */
    private void m38665p() {
        this.f35104g.removeCallbacks(this.f35106i);
        C7359a.m38638j().m38696a(false);
    }

    /* JADX INFO: renamed from: q */
    private void m38666q() {
        this.f35104g.removeCallbacks(this.f35107j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public void m38667r() {
        C4906l c4906lM38701c = C7359a.m38638j().m38701c();
        int i10 = c4906lM38701c == null ? -1 : c4906lM38701c.f23369l;
        boolean zMo38645g = mo38645g();
        this.f35105h = SystemClock.elapsedRealtime();
        C7411b.m39083r().m39087a("53.0.3.1781", zMo38645g ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "1", null, i10 + "");
        boolean z10 = C5044f.m23195c().f24119c.f24292g0;
        EnumC7268i enumC7268i = EnumC7268i.GPS;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("isStatOpen=" + z10);
        }
        if (C5032a.m23099b().m23110b("gps_close_6001_stat", false)) {
            return;
        }
        Bundle bundle = new Bundle();
        JNIGuidanceControl.getInstance().getMatchResultForVDR(bundle, true);
        C4710a c4710aM21245a = C4710a.m21245a(bundle);
        C7393f.m38974n().m38976d(c4710aM21245a.f22371f & 15);
        C7393f.m38974n().m38978f(c4710aM21245a.f22371f & 1044480);
        C7393f.m38974n().m38977e(i10);
        C7393f.m38974n().m38975c(zMo38645g);
    }

    /* JADX INFO: renamed from: a */
    public C4906l m38669a(int i10, int i11) {
        C4906l c4906lM38701c;
        C4906l c4906lM38701c2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i10 == 1) {
            if (jCurrentTimeMillis - C7369k.m38753r().m38702e() <= i11 && (c4906lM38701c = C7369k.m38753r().m38701c()) != null && c4906lM38701c.m22381b()) {
                return c4906lM38701c;
            }
            return null;
        }
        if (i10 != 3) {
            return super.m38691a();
        }
        if (jCurrentTimeMillis - C7359a.m38638j().m38702e() <= i11 && (c4906lM38701c2 = C7359a.m38638j().m38701c()) != null && c4906lM38701c2.m22381b()) {
            return c4906lM38701c2;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m38672b(boolean z10) {
        if (C7369k.m38753r().m38768l()) {
            Bundle bundle = new Bundle();
            bundle.putString("cuid", C7261e0.m38054e());
            if (C7369k.m38753r().m38764a("gps", "send_gps_timeout", bundle)) {
                int i10 = bundle.getInt("satellite_used ", -1);
                int i11 = bundle.getInt("report_number_5s", -1);
                int i12 = bundle.getInt("position_ok_number_5s", -1);
                EnumC7268i enumC7268i = EnumC7268i.GPS;
                if (enumC7268i.m38111a()) {
                    enumC7268i.m38104a("from oppo satelliteUsed=" + i10 + ",reportNumberIn5s" + i11 + ", positionOkNumberIn5s" + i12);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m38674c(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        if (locationManager != null) {
            return locationManager.isProviderEnabled("network");
        }
        return false;
    }

    @Override // com.baidu.navisdk.util.logic.AbstractC7364f
    /* JADX INFO: renamed from: d */
    public GeoPoint mo38675d() {
        return super.mo38675d();
    }

    @Override // com.baidu.navisdk.util.logic.AbstractC7364f
    /* JADX INFO: renamed from: f */
    public boolean mo38644f() {
        return C7369k.m38753r().mo38644f();
    }

    @Override // com.baidu.navisdk.util.logic.AbstractC7364f
    /* JADX INFO: renamed from: g */
    public boolean mo38645g() {
        return C7369k.m38753r().mo38645g();
    }

    @Override // com.baidu.navisdk.util.logic.AbstractC7364f
    /* JADX INFO: renamed from: h */
    public boolean mo38646h() {
        return C7369k.m38753r().mo38646h();
    }

    @Override // com.baidu.navisdk.util.logic.AbstractC7364f
    /* JADX INFO: renamed from: i */
    public synchronized void mo38676i() {
        super.mo38676i();
        C7369k.m38753r().mo38676i();
        m38665p();
        m38666q();
        m38664o();
        m38660k();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.c$e */
    public abstract class e implements Runnable {

        /* JADX INFO: renamed from: a */
        public boolean f35114a;

        private e(C7361c c7361c) {
            this.f35114a = false;
        }

        public /* synthetic */ e(C7361c c7361c, a aVar) {
            this(c7361c);
        }
    }

    @Override // com.baidu.navisdk.util.logic.AbstractC7364f
    /* JADX INFO: renamed from: a */
    public synchronized boolean mo38670a(Context context) {
        boolean zMo38670a;
        try {
            super.mo38670a(context);
            C7369k.m38753r().m38692a(this.f35108k);
            zMo38670a = C7369k.m38753r().mo38670a(context);
            if (!C5044f.m23195c().f24119c.f24263K) {
                m38662m();
            }
            m38663n();
        } catch (Throwable th2) {
            throw th2;
        }
        return zMo38670a;
    }

    /* JADX INFO: renamed from: a */
    public C4906l m38668a(int i10) {
        C4906l c4906lM38669a = m38669a(1, i10);
        return c4906lM38669a == null ? m38669a(3, i10) : c4906lM38669a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38652a(boolean z10, C4906l c4906l) {
        if (z10) {
            m38664o();
            m38662m();
            m38663n();
            m38660k();
        }
        m38693a(c4906l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38653a(boolean z10, C4906l c4906l, C4906l c4906l2) {
        m38694a(c4906l, c4906l2);
        m38662m();
    }

    /* JADX INFO: renamed from: b */
    public void m38671b(C4906l c4906l, C4906l c4906l2) {
        m38694a(c4906l, c4906l2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38654a(boolean z10, boolean z11, boolean z12) {
        m38697a(z11, z12);
    }

    /* JADX INFO: renamed from: b */
    public boolean m38673b(Context context) {
        boolean z10 = false;
        try {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            boolean zIsProviderEnabled = locationManager != null ? locationManager.isProviderEnabled("gps") : false;
            if (zIsProviderEnabled) {
                try {
                    if (Build.VERSION.SDK_INT == 28) {
                        String str = Build.BRAND;
                        if (str.equals("Xiaomi") || str.equals("HUAWEI")) {
                            int i10 = Settings.Secure.getInt(context.getContentResolver(), "location_mode", 0);
                            zIsProviderEnabled = true;
                            if (i10 != 1 && i10 != 3) {
                                return false;
                            }
                        }
                    }
                } catch (Exception e10) {
                    e = e10;
                    z10 = zIsProviderEnabled;
                    LogUtil.m37974e("Location", e.toString());
                    return z10;
                }
            }
            return zIsProviderEnabled;
        } catch (Exception e11) {
            e = e11;
        }
    }
}
