package com.baidu.navisdk.behavrules.p125sp;

import android.content.Context;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import java.util.Calendar;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.sp.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4504b {

    /* JADX INFO: renamed from: g */
    private static C4504b f21642g;

    /* JADX INFO: renamed from: a */
    private C4503a f21643a;

    /* JADX INFO: renamed from: b */
    private C4503a f21644b;

    /* JADX INFO: renamed from: c */
    private C4503a f21645c;

    /* JADX INFO: renamed from: d */
    private C4503a f21646d;

    /* JADX INFO: renamed from: e */
    private C4503a f21647e;

    /* JADX INFO: renamed from: f */
    private C4503a f21648f;

    private C4504b(Context context) {
        this.f21643a = new C4503a(context, "navi_xd_scene_day");
        this.f21644b = new C4503a(context, "navi_xd_scene_week");
        this.f21645c = new C4503a(context, "navi_xd_scene_month");
        this.f21647e = new C4503a(context, "navi_xd_scene_navi");
        this.f21646d = new C4503a(context, "navi_xd_scene_life");
        this.f21648f = new C4503a(context, "navi_xd_scene_time");
    }

    /* JADX INFO: renamed from: a */
    public void m19857a() {
        this.f21643a.m19852a();
        this.f21644b.m19852a();
        this.f21645c.m19852a();
        this.f21647e.m19852a();
        this.f21646d.m19852a();
        this.f21648f.m19852a();
    }

    /* JADX INFO: renamed from: b */
    public void m19860b(String str) {
        this.f21646d.m19854b(str, m19866h(str) + 1);
    }

    /* JADX INFO: renamed from: c */
    public void m19861c(String str) {
        this.f21645c.m19854b(str, m19867i(str) + 1);
    }

    /* JADX INFO: renamed from: d */
    public void m19862d(String str) {
        this.f21647e.m19854b(str, m19868j(str) + 1);
    }

    /* JADX INFO: renamed from: e */
    public void m19863e(String str) {
        m19858a(str);
        m19864f(str);
        m19861c(str);
        m19862d(str);
        m19860b(str);
    }

    /* JADX INFO: renamed from: f */
    public void m19864f(String str) {
        this.f21644b.m19854b(str, m19870l(str) + 1);
    }

    /* JADX INFO: renamed from: g */
    public int m19865g(String str) {
        long jM19850a = this.f21643a.m19850a("day_record_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis / 86400000 != jM19850a / 86400000) {
            this.f21643a.m19852a();
        }
        this.f21643a.m19853b("day_record_time", jCurrentTimeMillis);
        return this.f21643a.m19849a(str, 0);
    }

    /* JADX INFO: renamed from: h */
    public int m19866h(String str) {
        return this.f21646d.m19849a(str, 0);
    }

    /* JADX INFO: renamed from: i */
    public int m19867i(String str) {
        Calendar calendar = Calendar.getInstance();
        String str2 = calendar.get(1) + JNISearchConst.LAYER_ID_DIVIDER + calendar.get(2);
        if (!str2.equals(this.f21645c.m19851a("year_month_record_time", "year_month_record_time"))) {
            this.f21645c.m19852a();
        }
        this.f21645c.m19855b("year_month_record_time", str2);
        return this.f21645c.m19849a(str, 0);
    }

    /* JADX INFO: renamed from: j */
    public int m19868j(String str) {
        return this.f21647e.m19849a(str, 0);
    }

    /* JADX INFO: renamed from: k */
    public long m19869k(String str) {
        return this.f21648f.m19850a("recordTime" + str, 0L);
    }

    /* JADX INFO: renamed from: l */
    public int m19870l(String str) {
        Calendar calendar = Calendar.getInstance();
        String str2 = calendar.get(1) + JNISearchConst.LAYER_ID_DIVIDER + calendar.get(3);
        if (!str2.equals(this.f21644b.m19851a("year_week_record_time", "year_week_record_time"))) {
            this.f21644b.m19852a();
        }
        this.f21644b.m19855b("year_week_record_time", str2);
        return this.f21644b.m19849a(str, 0);
    }

    /* JADX INFO: renamed from: m */
    public void m19871m(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f21648f.m19853b("recordTime" + str, jCurrentTimeMillis);
    }

    /* JADX INFO: renamed from: n */
    public void m19872n(String str) {
        m19871m(str);
        m19858a(str);
        m19864f(str);
        m19861c(str);
        m19862d(str);
        m19860b(str);
    }

    /* JADX INFO: renamed from: b */
    public void m19859b() {
        this.f21647e.m19852a();
    }

    /* JADX INFO: renamed from: a */
    public void m19858a(String str) {
        this.f21643a.m19854b(str, m19865g(str) + 1);
    }

    /* JADX INFO: renamed from: a */
    public static C4504b m19856a(Context context) {
        if (f21642g == null) {
            f21642g = new C4504b(context);
        }
        return f21642g;
    }
}
