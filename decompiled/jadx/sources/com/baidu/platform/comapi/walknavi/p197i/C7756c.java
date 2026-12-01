package com.baidu.platform.comapi.walknavi.p197i;

import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.inner.MapBound;
import com.baidu.mapapi.walknavi.model.RouteGuideKind;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.segmentbrowse.widget.C7772b;
import com.baidu.platform.comapi.walknavi.segmentbrowse.widget.C7775e;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p215i.C7814d;
import com.baidu.platform.comapi.wnplatform.p223p.p225q.C7867b;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.i.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7756c {

    /* JADX INFO: renamed from: a */
    private static int f37546a = -1;

    /* JADX INFO: renamed from: b */
    public static int f37547b = 0;

    /* JADX INFO: renamed from: c */
    public static int f37548c = -1;

    /* JADX INFO: renamed from: d */
    public static int f37549d = -1;

    /* JADX INFO: renamed from: e */
    public static int f37550e = 99999;

    /* JADX INFO: renamed from: f */
    public static EnumC7755b f37551f = EnumC7755b.FIRST_GUIDANCE;

    /* JADX INFO: renamed from: g */
    private static HashMap<Integer, C7754a> f37552g = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static C7754a m41498a(int i10, int i11) {
        HashMap<Integer, C7754a> map = f37552g;
        if (map != null) {
            int i12 = i10 + i11;
            if (map.containsKey(Integer.valueOf(i12))) {
                return f37552g.get(Integer.valueOf(i12));
            }
        }
        C7754a c7754a = new C7754a();
        Bundle bundle = new Bundle();
        C7799a.m42019c("uid******offset", "uid**" + i10 + "offset" + i11);
        C7699b.m41013m().m41116r().m41925a(i10, i11, bundle);
        if (!bundle.containsKey("uid")) {
            return null;
        }
        c7754a.m41493f(bundle.getInt("uid"));
        c7754a.m41486c(C7775e.m41780a(bundle, "seg"));
        c7754a.m41485c(bundle.getString("usGuideText"));
        if (bundle.containsKey("floor")) {
            c7754a.m41481b(bundle.getString("floor"));
        }
        if (bundle.containsKey("building")) {
            c7754a.m41477a(bundle.getString("building"));
        }
        c7754a.m41478a(C7775e.m41781a(bundle, false));
        c7754a.m41482b(C7775e.m41779a(bundle));
        int i13 = bundle.getInt("nParagraphLength");
        if (bundle.containsKey("maneuverKind")) {
            String strM42063b = C7814d.m42063b(RouteGuideKind.values()[bundle.getInt("maneuverKind")]);
            if (!(i13 == 0 && strM42063b.equals("wn_dest.png")) && (i13 == 1 || !strM42063b.equals("wn_indoor_bianjie.png"))) {
                c7754a.m41491e(i13);
            } else {
                c7754a.m41491e(20);
                m41507d(bundle.getInt("uid"));
            }
            c7754a.m41489d(strM42063b);
        }
        C7799a.m42019c("getRouteMessageModelByUid", "wroutemessagemodel" + c7754a.toString());
        f37552g.put(Integer.valueOf(i10 + i11), c7754a);
        return c7754a;
    }

    /* JADX INFO: renamed from: b */
    public static double m41503b(int i10) {
        if (i10 <= 30 && i10 > 0) {
            return 1.0d;
        }
        if (i10 > 150 || i10 <= 30) {
            return i10 > 150 ? 2.0d : -1.0d;
        }
        return 1.5d;
    }

    /* JADX INFO: renamed from: c */
    public static int m41504c() {
        if (m41508e() == -1.0d) {
            return -1;
        }
        return (int) (m41508e() * ((double) f37547b));
    }

    /* JADX INFO: renamed from: d */
    public static C7754a m41506d() {
        return f37552g.get(Integer.valueOf(f37546a));
    }

    /* JADX INFO: renamed from: e */
    public static void m41509e(int i10) {
        int iM42395d = C7867b.m42392b().m42395d();
        int iM42394c = C7867b.m42392b().m42394c();
        int iMo40280m = C7699b.m41013m().m41020G().mo40280m();
        MapBound mapBoundM41076b = C7699b.m41013m().m41076b(i10);
        MapStatus mapStatusM42439d = C7699b.m41013m().m41117s().m42439d();
        if (mapStatusM42439d != null) {
            MapStatus.Builder builder = new MapStatus.Builder(mapStatusM42439d);
            builder.rotate(LlmConfig.TEMPERATURE_MIN);
            builder.overlook(LlmConfig.TEMPERATURE_MIN);
            if (mapBoundM41076b != null) {
                float fM42424a = C7699b.m41013m().m41117s().m42424a(mapBoundM41076b, iM42395d, iM42394c - (iMo40280m * 2));
                builder.target(CoordUtil.mc2ll(new GeoPoint((mapBoundM41076b.getPtLB().getIntY() + mapBoundM41076b.getPtRT().getIntY()) / 2, (mapBoundM41076b.getPtLB().getIntX() + mapBoundM41076b.getPtRT().getIntX()) / 2)));
                builder.zoom(fM42424a);
                C7799a.m42017b("setMapHighLightByUid: height:" + iM42394c);
                C7799a.m42017b("setMapHighLightByUid: topUIHeight:" + iMo40280m);
                C7799a.m42017b("setMapHighLightByUid: width:" + iM42395d);
                C7799a.m42017b("setMapHighLightByUid: level:" + fM42424a);
            }
            C7699b.m41013m().m41117s().m42429a(builder.build(), 500);
        }
        C7699b.m41013m().m41116r().m41964l(i10);
    }

    /* JADX INFO: renamed from: f */
    public static int m41510f() {
        C7754a c7754aM41506d = m41506d();
        if (c7754aM41506d == null || c7754aM41506d.m41494g() < 0) {
            return -1;
        }
        double dM41494g = c7754aM41506d.m41494g();
        return m41504c() - ((int) ((((dM41494g - ((double) m41523q())) / dM41494g) * (m41508e() - m41502b())) * ((double) f37547b)));
    }

    /* JADX INFO: renamed from: g */
    public static void m41513g(int i10) {
        if (f37549d != -1 || i10 == -1) {
            return;
        }
        f37549d = i10;
    }

    /* JADX INFO: renamed from: h */
    public static int m41514h() {
        return f37550e;
    }

    /* JADX INFO: renamed from: i */
    public static int m41515i() {
        if (m41517k() == -1.0d) {
            return -1;
        }
        return (int) (m41517k() * ((double) f37547b));
    }

    /* JADX INFO: renamed from: j */
    public static C7754a m41516j() {
        return m41498a(f37546a, -1);
    }

    /* JADX INFO: renamed from: k */
    public static double m41517k() {
        C7754a c7754aM41498a = m41498a(f37546a, -1);
        if (c7754aM41498a == null || c7754aM41498a.m41494g() < 0) {
            return -1.0d;
        }
        return m41503b(c7754aM41498a.m41494g());
    }

    /* JADX INFO: renamed from: l */
    public static int m41518l() {
        if (m41519m() == -1.0d) {
            return -1;
        }
        return (int) (m41519m() * ((double) f37547b));
    }

    /* JADX INFO: renamed from: m */
    public static double m41519m() {
        C7754a c7754aM41498a = m41498a(f37546a, -2);
        if (c7754aM41498a == null || c7754aM41498a.m41494g() < 0) {
            return -1.0d;
        }
        return m41503b(c7754aM41498a.m41494g());
    }

    /* JADX INFO: renamed from: n */
    public static int m41520n() {
        if (m41522p() == -1.0d) {
            return -1;
        }
        return (int) (m41522p() * ((double) f37547b));
    }

    /* JADX INFO: renamed from: o */
    public static C7754a m41521o() {
        return m41498a(f37546a, 1);
    }

    /* JADX INFO: renamed from: p */
    public static double m41522p() {
        C7754a c7754aM41498a = m41498a(f37546a, 1);
        if (c7754aM41498a == null || c7754aM41498a.m41494g() < 0) {
            return -1.0d;
        }
        return m41503b(c7754aM41498a.m41494g());
    }

    /* JADX INFO: renamed from: q */
    public static int m41523q() {
        return f37548c;
    }

    /* JADX INFO: renamed from: r */
    public static EnumC7755b m41524r() {
        return f37551f;
    }

    /* JADX INFO: renamed from: s */
    public static int m41525s() {
        return f37549d;
    }

    /* JADX INFO: renamed from: g */
    public static int m41512g() {
        return f37546a;
    }

    /* JADX INFO: renamed from: d */
    public static void m41507d(int i10) {
        if (f37550e != 99999 || i10 == -1) {
            return;
        }
        f37550e = i10;
    }

    /* JADX INFO: renamed from: c */
    public static void m41505c(int i10) {
        f37546a = i10;
        m41513g(i10);
        m41521o();
        m41516j();
    }

    /* JADX INFO: renamed from: b */
    public static double m41502b() {
        return 0.7d;
    }

    /* JADX INFO: renamed from: f */
    public static void m41511f(int i10) {
        f37548c = i10;
    }

    /* JADX INFO: renamed from: e */
    public static double m41508e() {
        if (f37552g.get(Integer.valueOf(f37546a)) == null || f37552g.get(Integer.valueOf(f37546a)).m41494g() < 0) {
            return -1.0d;
        }
        return m41503b(f37552g.get(Integer.valueOf(f37546a)).m41494g());
    }

    /* JADX INFO: renamed from: a */
    public static int m41496a(Context context) {
        Paint paint = new Paint();
        paint.setTextSize(C7772b.m41764a(context, 17.0f));
        int iMeasureText = (int) paint.measureText("任");
        double d10 = (((double) f37547b) * 0.7d) / ((double) iMeasureText);
        C7799a.m42015a("yang11", "singleCharwidth:" + iMeasureText);
        C7799a.m42015a("yang11", "num:" + d10);
        return (int) d10;
    }

    /* JADX INFO: renamed from: a */
    public static C7754a m41497a(int i10) {
        HashMap<Integer, C7754a> map = f37552g;
        if (map == null || map.size() < 1 || !f37552g.containsKey(Integer.valueOf(i10))) {
            return null;
        }
        C7799a.m42019c("route hashmap", f37552g.toString());
        return f37552g.get(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: a */
    public static void m41500a(C7754a c7754a) {
        HashMap<Integer, C7754a> map = f37552g;
        if (map != null) {
            map.put(Integer.valueOf(m41512g()), c7754a);
        }
        m41521o();
        m41516j();
    }

    /* JADX INFO: renamed from: a */
    public static void m41499a() {
        f37546a = -1;
        f37549d = -1;
        f37550e = 99999;
        f37551f = EnumC7755b.FIRST_GUIDANCE;
        f37548c = -1;
        HashMap<Integer, C7754a> map = f37552g;
        if (map != null) {
            map.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m41501a(EnumC7755b enumC7755b) {
        f37551f = enumC7755b;
    }
}
