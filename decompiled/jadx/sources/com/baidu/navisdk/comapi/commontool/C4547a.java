package com.baidu.navisdk.comapi.commontool;

import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.commontool.sunrisedown.C4551a;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.model.C4864a;
import com.baidu.navisdk.module.international.C5101a;
import com.baidu.navisdk.module.motorbike.preferences.C5114a;
import com.baidu.navisdk.module.trucknavi.preferences.C5352a;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.commontool.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4547a extends C4543c {

    /* JADX INFO: renamed from: c */
    private static Timer f21775c;

    /* JADX INFO: renamed from: d */
    private static C4547a f21776d;

    /* JADX INFO: renamed from: a */
    private Object f21777a = new Object();

    /* JADX INFO: renamed from: b */
    private boolean f21778b;

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.commontool.a$a */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            LogUtil.m37974e("TIMER", "Timer task get time to set navi mode");
            C4547a.this.m20134e();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.commontool.a$b */
    public class b extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f21780a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f21781b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f21782c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, int i10, int i11, Object obj) {
            super(str, str2);
            this.f21780a = i10;
            this.f21781b = i11;
            this.f21782c = obj;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C4547a.this.notifyObservers(this.f21780a, this.f21781b, this.f21782c);
            return null;
        }
    }

    private C4547a() {
    }

    /* JADX INFO: renamed from: c */
    private void m20132c() {
        if (f21775c == null) {
            try {
                Timer timer = new Timer(getClass().getSimpleName().concat("_daynight"), true);
                f21775c = timer;
                timer.schedule(new a(), 0L, 600000L);
                this.f21778b = true;
            } catch (Throwable unused) {
                f21775c = null;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m20133d() {
        Timer timer = f21775c;
        if (timer == null) {
            return;
        }
        timer.cancel();
        f21775c = null;
        this.f21778b = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m20134e() {
        C4551a.c cVarM20163a = C4551a.m20158a().m20163a(39.92d, 116.46d);
        GeoPoint geoPointM22015e = C4864a.m22006g().m22015e();
        if (C5101a.m23460a() == 1) {
            if (geoPointM22015e != null) {
                cVarM20163a = C4551a.m20158a().m20163a(geoPointM22015e.getLatitudeE6() / ComplexPt.TEN_THOUSAND, geoPointM22015e.getLongitudeE6() / ComplexPt.TEN_THOUSAND);
                C4551a.m20158a().m20164a(cVarM20163a);
            }
        } else if (geoPointM22015e != null && geoPointM22015e.getLatitudeE6() > 0 && geoPointM22015e.getLongitudeE6() > 0) {
            cVarM20163a = C4551a.m20158a().m20163a(geoPointM22015e.getLatitudeE6() / ComplexPt.TEN_THOUSAND, geoPointM22015e.getLongitudeE6() / ComplexPt.TEN_THOUSAND);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, cVarM20163a.m20170a());
        calendar.set(12, cVarM20163a.m20171b());
        long timeInMillis = calendar.getTimeInMillis();
        calendar.set(11, cVarM20163a.m20172c());
        calendar.set(12, cVarM20163a.m20173d());
        if (jCurrentTimeMillis <= calendar.getTimeInMillis() || jCurrentTimeMillis >= timeInMillis) {
            int i10 = C7255b0.m38006t() ? 5 : 3;
            LogUtil.m37974e("BNAutoDayNightHelper", "自动切换 -> style = " + i10);
            m20129a(1, i10, null);
            return;
        }
        int i11 = C7255b0.m38006t() ? 4 : 2;
        LogUtil.m37974e("BNAutoDayNightHelper", "自动切换 -> style = " + i11);
        m20129a(1, i11, null);
    }

    public static C4547a getInstance() {
        if (f21776d == null) {
            f21776d = new C4547a();
        }
        return f21776d;
    }

    /* JADX INFO: renamed from: a */
    public boolean m20135a() {
        C4551a.c cVarM20163a = C4551a.m20158a().m20163a(39.92d, 116.46d);
        GeoPoint geoPointM22015e = C4864a.m22006g().m22015e();
        if (C5101a.m23460a() == 1) {
            if (geoPointM22015e != null) {
                cVarM20163a = C4551a.m20158a().m20163a(geoPointM22015e.getLatitudeE6() / ComplexPt.TEN_THOUSAND, geoPointM22015e.getLongitudeE6() / ComplexPt.TEN_THOUSAND);
                C4551a.m20158a().m20164a(cVarM20163a);
            }
        } else if (geoPointM22015e != null && geoPointM22015e.getLatitudeE6() > 0 && geoPointM22015e.getLongitudeE6() > 0) {
            cVarM20163a = C4551a.m20158a().m20163a(geoPointM22015e.getLatitudeE6() / ComplexPt.TEN_THOUSAND, geoPointM22015e.getLongitudeE6() / ComplexPt.TEN_THOUSAND);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, cVarM20163a.m20170a());
        calendar.set(12, cVarM20163a.m20171b());
        long timeInMillis = calendar.getTimeInMillis();
        calendar.set(11, cVarM20163a.m20172c());
        calendar.set(12, cVarM20163a.m20173d());
        return jCurrentTimeMillis > calendar.getTimeInMillis() && jCurrentTimeMillis < timeInMillis;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023 A[PHI: r2
      0x0023: PHI (r2v2 int) = (r2v0 int), (r2v1 int) binds: [B:9:0x0021, B:12:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: b */
    public void m20137b(int i10) {
        if (i10 != BNSettingManager.getDefaultDayAndNightModeFromCloud()) {
            BNSettingManager.removeKey(SettingParams.Key.NAVI_MODE_DAY_AND_NIGHT);
            C5114a.m23500p0().m23552c(SettingParams.Key.NAVI_MODE_DAY_AND_NIGHT);
            C5352a.m25551m0().m25600c(SettingParams.Key.NAVI_MODE_DAY_AND_NIGHT);
            BNSettingManager.setDefaultDayAndNightModeFromCloud(i10);
        }
        int i11 = 1;
        if (i10 != 1) {
            int i12 = 2;
            if (i10 == 2) {
                i11 = i12;
            } else {
                i12 = 3;
                if (i10 == 3) {
                    i11 = i12;
                }
            }
        }
        if (!BNSettingManager.containsKey(SettingParams.Key.NAVI_MODE_DAY_AND_NIGHT)) {
            BNSettingManager.setNaviDayAndNightMode(i11);
        }
        if (!C5114a.m23500p0().m23537a(SettingParams.Key.NAVI_MODE_DAY_AND_NIGHT)) {
            C5114a.m23500p0().m23582j(i11);
        }
        if (C5352a.m25551m0().m25586a(SettingParams.Key.NAVI_MODE_DAY_AND_NIGHT)) {
            return;
        }
        C5352a.m25551m0().m25630j(i11);
    }

    /* JADX INFO: renamed from: c */
    public void m20138c(int i10) {
        int i11;
        if (m20136a(i10)) {
            i11 = C7255b0.m38006t() ? 4 : 2;
        } else {
            i11 = C7255b0.m38006t() ? 5 : 3;
        }
        m20129a(1, i11, null);
    }

    /* JADX INFO: renamed from: b */
    private boolean m20131b() {
        return this.f21778b;
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public boolean m20136a(int i10) {
        if (i10 == 2 || i10 == 4) {
            if (m20131b()) {
                m20133d();
            }
            return true;
        }
        if (i10 == 3 || i10 == 5) {
            if (!m20131b()) {
                return false;
            }
            m20133d();
            return false;
        }
        if (i10 != 1) {
            return true;
        }
        if (!m20131b()) {
            m20132c();
        }
        return m20135a();
    }

    /* JADX INFO: renamed from: a */
    private void m20129a(int i10, int i11, Object obj) {
        synchronized (this.f21777a) {
            this.f21777a.notifyAll();
            C7418c.m39119a().mo18732a((AbstractC7421f) new b("notifyDayNightObservers-".concat(getClass().getSimpleName()), null, i10, i11, obj), new C7420e(99, 0));
        }
    }
}
