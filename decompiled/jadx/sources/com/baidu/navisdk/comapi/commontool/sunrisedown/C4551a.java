package com.baidu.navisdk.comapi.commontool.sunrisedown;

import com.artillery.ctc.uitls.TimeConstants;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.commontool.sunrisedown.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4551a {

    /* JADX INFO: renamed from: d */
    private static C4551a f21797d;

    /* JADX INFO: renamed from: a */
    private double f21798a;

    /* JADX INFO: renamed from: b */
    private double f21799b;

    /* JADX INFO: renamed from: c */
    private double f21800c;

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.commontool.sunrisedown.a$b */
    public class b {

        /* JADX INFO: renamed from: a */
        int f21801a;

        private b(C4551a c4551a) {
        }

        /* JADX INFO: renamed from: a */
        public int m20165a() {
            return this.f21801a;
        }
    }

    private C4551a() {
    }

    /* JADX INFO: renamed from: b */
    private double m20160b(double d10) {
        this.f21798a = m20156a((0.017202792393721557d * d10) + 4.894967873435816d);
        double dM20156a = m20156a((d10 * 0.017201970343643867d) + 6.240040768070287d);
        this.f21799b = dM20156a;
        return m20156a(this.f21798a + (Math.sin(dM20156a) * 0.03342305517569141d) + (Math.sin(this.f21799b * 2.0d) * 3.4906585039886593E-4d));
    }

    /* JADX INFO: renamed from: a */
    public c m20163a(double d10, double d11) {
        c cVar = new c(this);
        Calendar calendar = Calendar.getInstance();
        double d12 = d11 / 15.0d;
        double d13 = (int) (d12 + 1.0d);
        int i10 = 8 - ((int) d13);
        double dM20157a = m20157a(calendar.get(1), calendar.get(2) + 1, calendar.get(5), 12);
        double dM20160b = m20160b(dM20157a);
        double d14 = 0.4090877233749509d - (dM20157a * 6.981317007977318E-9d);
        double dAtan2 = Math.atan2(Math.cos(d14) * Math.sin(dM20160b), Math.cos(dM20160b));
        double dAsin = Math.asin(Math.sin(d14) * Math.sin(dM20160b));
        double d15 = this.f21798a;
        double d16 = d15 - dAtan2;
        if (d15 < 3.141592653589793d) {
            d16 += 6.283185307179586d;
        }
        double d17 = (1.0d - (d16 / 6.283185307179586d)) * 1440.0d;
        double dM20161b = m20161b(d10, dAsin);
        double d18 = (57.29577951308232d * dM20161b) / 7.5d;
        this.f21800c = d18;
        if (d18 < 1.0E-4d) {
            this.f21800c = 0.0d;
        }
        double d19 = (dM20161b * 12.0d) / 3.141592653589793d;
        double d20 = d17 / 60.0d;
        double d21 = (((12.0d - d19) + d13) - d12) + d20;
        double d22 = (((d19 + 12.0d) + d13) - d12) + d20;
        if (d21 > 24.0d) {
            d21 -= 24.0d;
        }
        if (d22 > 24.0d) {
            d22 -= 24.0d;
        }
        m20159a(d21, i10, cVar.f21802a, cVar.f21803b);
        m20159a(d22, i10, cVar.f21804c, cVar.f21805d);
        return cVar;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.commontool.sunrisedown.a$c */
    public class c {

        /* JADX INFO: renamed from: a */
        private b f21802a;

        /* JADX INFO: renamed from: b */
        private b f21803b;

        /* JADX INFO: renamed from: c */
        private b f21804c;

        /* JADX INFO: renamed from: d */
        private b f21805d;

        public c(C4551a c4551a) {
            this.f21802a = new b();
            this.f21803b = new b();
            this.f21804c = new b();
            this.f21805d = new b();
        }

        /* JADX INFO: renamed from: a */
        public int m20170a() {
            return this.f21804c.m20165a();
        }

        /* JADX INFO: renamed from: b */
        public int m20171b() {
            return this.f21805d.m20165a();
        }

        /* JADX INFO: renamed from: c */
        public int m20172c() {
            return this.f21802a.m20165a();
        }

        /* JADX INFO: renamed from: d */
        public int m20173d() {
            return this.f21803b.m20165a();
        }
    }

    /* JADX INFO: renamed from: b */
    private double m20161b(double d10, double d11) {
        double dTan = Math.tan(d11 + (d10 < 0.0d ? -0.014515321612419507d : 0.014515321612419507d)) * Math.tan(d10 * 0.017453292519943295d);
        if (dTan > 0.99999d) {
            dTan = 1.0d;
        }
        return Math.asin(dTan) + 1.5707963267948966d;
    }

    /* JADX INFO: renamed from: b */
    private int m20162b() {
        TimeZone timeZone = TimeZone.getTimeZone("Etc/GMT-8");
        TimeZone timeZone2 = TimeZone.getDefault();
        if (timeZone != null && timeZone2 != null) {
            Calendar calendar = Calendar.getInstance(timeZone);
            Calendar calendar2 = Calendar.getInstance(timeZone2);
            if (calendar != null && calendar2 != null) {
                return ((calendar2.get(15) + calendar2.get(16)) - calendar.get(15)) / TimeConstants.HOUR;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static C4551a m20158a() {
        if (f21797d == null) {
            f21797d = new C4551a();
        }
        return f21797d;
    }

    /* JADX INFO: renamed from: a */
    private double m20157a(int i10, int i11, int i12, float f10) {
        return ((((long) (((((((i11 + 9) / 12) + i10) * (-7)) / 4) + ((i11 * BNMapObserver.EventMapView.EVENT_MAP_GLRENDER) / 9)) + i12)) + (((long) i10) * 367)) - 730531.5d) + (((double) f10) / 24.0d);
    }

    /* JADX INFO: renamed from: a */
    private void m20159a(double d10, int i10, b bVar, b bVar2) {
        int i11 = (int) d10;
        bVar.f21801a = i11 + i10;
        bVar2.f21801a = (int) ((d10 - ((double) i11)) * 60.0d);
    }

    /* JADX INFO: renamed from: a */
    private double m20156a(double d10) {
        double d11 = d10 / 6.283185307179586d;
        double d12 = (d11 - ((long) d11)) * 6.283185307179586d;
        return d12 < 0.0d ? d12 + 6.283185307179586d : d12;
    }

    /* JADX INFO: renamed from: a */
    public void m20164a(c cVar) {
        if (cVar == null || cVar.f21804c == null || cVar.f21802a == null) {
            return;
        }
        int iM20162b = m20162b();
        cVar.f21804c.f21801a += iM20162b;
        cVar.f21802a.f21801a += iM20162b;
    }
}
