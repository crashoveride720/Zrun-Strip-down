package com.baidu.navisdk.ugc.https;

import android.text.TextUtils;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.module.cloudconfig.C5042d;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.ugc.utils.C6620k;
import com.baidu.navisdk.ugc.utils.C6623n;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7302z;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.C11807bt;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.f */
/* JADX INFO: loaded from: classes2.dex */
public class C6521f {

    /* JADX INFO: renamed from: a */
    private final List<InterfaceC7339m> f30627a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final C6623n f30628b = new C6623n();

    /* JADX INFO: renamed from: c */
    private final boolean f30629c;

    private C6521f(boolean z10) {
        this.f30629c = z10;
        m32416a(z10);
    }

    /* JADX INFO: renamed from: a */
    private void m32416a(boolean z10) {
        this.f30627a.add(new C7336j(C11807bt.f67116x, C6516d.m32355a(0)));
        this.f30628b.m33296a(C11807bt.f67116x, 0);
        this.f30627a.add(new C7336j("osv", C7261e0.f34692b));
        this.f30628b.m33297a("osv", C7261e0.f34692b);
        this.f30627a.add(new C7336j("sv", C7261e0.f34693c));
        this.f30628b.m33297a("sv", C7261e0.f34693c);
        this.f30627a.add(new C7336j("cuid", C7261e0.m38054e()));
        this.f30628b.m33297a("cuid", C7261e0.m38054e());
        String strM33291b = C6620k.f31313a.m33291b();
        List<InterfaceC7339m> list = this.f30627a;
        if (z10) {
            list.add(new C7336j("city_name", C6516d.m32356a(strM33291b)));
        } else {
            list.add(new C7336j("city_name", strM33291b));
        }
        this.f30628b.m33297a("city_name", strM33291b);
        String strM32355a = C6516d.m32355a(C6516d.m32354a());
        this.f30627a.add(new C7336j("cityid", strM32355a));
        this.f30628b.m33297a("cityid", strM32355a);
        this.f30627a.add(new C7336j(C11807bt.f67107o, C7261e0.m38058g()));
        this.f30628b.m33297a(C11807bt.f67107o, C7261e0.m38058g());
        C7325a.m38526a(this.f30627a);
    }

    /* JADX INFO: renamed from: b */
    private String m32418b(HashMap<String, String> map) {
        if (!map.containsKey("user_point")) {
            return "user_point";
        }
        if (!map.containsKey("point")) {
            return "point";
        }
        if (!map.containsKey("business_trigger")) {
            return "business_trigger";
        }
        if (!map.containsKey("parent_type")) {
            return "parent_type";
        }
        if (!map.containsKey("osv")) {
            return "osv";
        }
        if (!map.containsKey("sv")) {
            return "sv";
        }
        if (!map.containsKey("cuid")) {
            return "cuid";
        }
        if (map.containsKey(C11807bt.f67054al)) {
            return null;
        }
        return C11807bt.f67054al;
    }

    /* JADX INFO: renamed from: e */
    private void m32420e() {
        String strM23170a = C5042d.m23170a(this.f30627a);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule", "ascendingParams: " + strM23170a);
        }
        this.f30627a.add(new C7336j(HttpConstants.SIGN, JNITrajectoryControl.sInstance.getUrlParamsSign(strM23170a)));
    }

    /* JADX INFO: renamed from: A */
    public C6521f m32422A(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("to_point", str));
            this.f30628b.m33297a("to_point", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: B */
    public C6521f m32423B(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("to_uid", str));
            this.f30628b.m33297a("to_uid", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: C */
    public C6521f m32424C(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("user_point", str));
            this.f30628b.m33297a("user_point", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: D */
    public C6521f m32425D(String str) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule", "setVideoInfo: " + str);
        }
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("video_info", str));
            this.f30628b.m33297a("video_info", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C6521f m32434c(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.f30629c) {
                str = C6516d.m32356a(str);
            }
            this.f30627a.add(new C7336j("end_name", str));
            this.f30628b.m33297a("end_name", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C6521f m32437d(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("end_point", str));
            this.f30628b.m33297a("end_point", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C6521f m32442f(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.f30629c) {
                str = C6516d.m32356a(str);
            }
            this.f30627a.add(new C7336j("from_name", str));
            this.f30628b.m33297a("from_name", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C6521f m32444g(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("from_point", str));
            this.f30628b.m33297a("from_point", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: h */
    public C6521f m32446h(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("from_uid", str));
            this.f30628b.m33297a("from_uid", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C6521f m32447i(int i10) {
        if (i10 != -1) {
            this.f30627a.add(new C7336j("report_way", String.valueOf(i10)));
            this.f30628b.m33297a("report_way", String.valueOf(i10));
        }
        return this;
    }

    /* JADX INFO: renamed from: j */
    public C6521f m32450j(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("linkid", str));
            this.f30628b.m33297a("linkid", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: k */
    public C6521f m32451k(int i10) {
        if (i10 >= 0) {
            this.f30627a.add(new C7336j("speed_limit", C6516d.m32355a(i10)));
            this.f30628b.m33296a("speed_limit", i10);
        }
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C6521f m32453l(int i10) {
        if (i10 >= 0) {
            this.f30627a.add(new C7336j("supply", C6516d.m32355a(i10)));
            this.f30628b.m33296a("supply", i10);
        }
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C6521f m32456m(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("mrsl", str));
            this.f30628b.m33297a("mrsl", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: n */
    public C6521f m32457n(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.f30629c) {
                str = C6516d.m32356a(str);
            }
            this.f30627a.add(new C7336j("name", str));
            this.f30628b.m33297a("name", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: o */
    public C6521f m32458o(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("parent_type", str));
            this.f30628b.m33297a("parent_type", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: p */
    public C6521f m32459p(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("photo_point", str));
            this.f30628b.m33297a("photo_point", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: q */
    public C6521f m32460q(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("pic_keys", str));
            this.f30628b.m33297a("pic_keys", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: r */
    public C6521f m32461r(String str) {
        if (str != null) {
            this.f30627a.add(new C7336j("point", str));
            this.f30628b.m33297a("point", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: s */
    public C6521f m32462s(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.f30629c) {
                str = C6516d.m32356a(str);
            }
            this.f30627a.add(new C7336j("road_name", str));
            this.f30628b.m33297a("road_name", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: t */
    public C6521f m32463t(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("session_id", str));
            this.f30628b.m33297a("session_id", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: u */
    public C6521f m32464u(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("speech_id", str));
            this.f30628b.m33297a("speech_id", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: v */
    public C6521f m32465v(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.f30629c) {
                str = C6516d.m32356a(str);
            }
            this.f30627a.add(new C7336j("start_name", str));
            this.f30628b.m33297a("start_name", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: w */
    public C6521f m32466w(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("start_point", str));
            this.f30628b.m33297a("start_point", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: x */
    public C6521f m32467x(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("sub_type", str));
            this.f30628b.m33297a("sub_type", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: y */
    public C6521f m32468y(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.f30629c) {
                str = C6516d.m32356a(str);
            }
            this.f30627a.add(new C7336j("sug_word", str));
            this.f30628b.m33297a("sug_word", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: z */
    public C6521f m32469z(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.f30629c) {
                str = C6516d.m32356a(str);
            }
            this.f30627a.add(new C7336j("to_name", str));
            this.f30628b.m33297a("to_name", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final C7331e f30630a = new C7331e(true);

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public a m32473a(ArrayList<String> arrayList, C6521f c6521f) {
            if (arrayList != null && !arrayList.isEmpty()) {
                m32471c();
                String str = null;
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    String str2 = arrayList.get(i10);
                    if (!TextUtils.isEmpty(str2)) {
                        String str3 = "pic_" + i10;
                        this.f30630a.f35026d.put(str3, new File(str2));
                        str = TextUtils.isEmpty(str) ? str3 : str + SystemInfoUtil.COMMA + str3;
                    }
                }
                if (c6521f != null) {
                    c6521f.m32460q(str);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m32475b(String str) {
            if (!TextUtils.isEmpty(str)) {
                m32471c();
                this.f30630a.f35026d.put("screenshot_pic", new File(str));
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m32476c(String str) {
            if (!TextUtils.isEmpty(str)) {
                m32471c();
                this.f30630a.f35026d.put("voice", new File(str));
            }
            return this;
        }

        /* JADX INFO: renamed from: b */
        public static a m32470b() {
            return new a();
        }

        /* JADX INFO: renamed from: c */
        private void m32471c() {
            C7331e c7331e = this.f30630a;
            if (c7331e.f35026d == null) {
                c7331e.f35026d = new HashMap<>(4, 1.0f);
            }
        }

        /* JADX INFO: renamed from: a */
        public a m32472a(String str) {
            if (!TextUtils.isEmpty(str)) {
                m32471c();
                this.f30630a.f35026d.put("pic", new File(str));
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C7331e m32474a() {
            return this.f30630a;
        }
    }

    /* JADX INFO: renamed from: d */
    public C6521f m32436d(int i10) {
        if (i10 >= 0) {
            this.f30627a.add(new C7336j("event_pass", C6516d.m32355a(i10)));
            this.f30628b.m33296a("event_pass", i10);
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C6521f m32443g(int i10) {
        if (i10 >= 0) {
            this.f30627a.add(new C7336j("lane_type", C6516d.m32355a(i10)));
            this.f30628b.m33296a("lane_type", i10);
        }
        return this;
    }

    /* JADX INFO: renamed from: h */
    public C6521f m32445h(int i10) {
        if (i10 >= 0) {
            this.f30627a.add(new C7336j("mark", C6516d.m32355a(i10)));
            this.f30628b.m33296a("mark", i10);
        }
        return this;
    }

    /* JADX INFO: renamed from: j */
    public C6521f m32449j(int i10) {
        this.f30627a.add(new C7336j(MapItem.KEY_ITEM_SID, C6516d.m32355a(i10)));
        this.f30628b.m33296a(MapItem.KEY_ITEM_SID, i10);
        return this;
    }

    /* JADX INFO: renamed from: k */
    public C6521f m32452k(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("linkid_short", str));
            this.f30628b.m33297a("linkid_short", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C6521f m32454l(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("linkidx", str));
            this.f30628b.m33297a("linkidx", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C6521f m32455m(int i10) {
        if (i10 >= 0) {
            this.f30627a.add(new C7336j("ugc_supply", C6516d.m32355a(i10)));
            this.f30628b.m33296a("ugc_supply", i10);
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public String m32438d() {
        C6623n c6623n = this.f30628b;
        return c6623n != null ? c6623n.toString() : "null";
    }

    /* JADX INFO: renamed from: i */
    public C6521f m32448i(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("guid", str));
            this.f30628b.m33297a("guid", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C6521f m32433c(int i10) {
        if (i10 >= 0) {
            this.f30627a.add(new C7336j("detail_type", C6516d.m32355a(i10)));
            this.f30628b.m33296a("detail_type", i10);
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C6521f m32441f(int i10) {
        if (i10 >= 0) {
            this.f30627a.add(new C7336j("is_change", C6516d.m32355a(i10)));
            this.f30628b.m33296a("is_change", i10);
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public static C6521f m32421f() {
        return new C6521f(true);
    }

    /* JADX INFO: renamed from: c */
    public HashMap<String, String> m32435c() {
        HashMap<String, String> mapM38542a = C7329c.m38542a(this.f30627a);
        this.f30627a.clear();
        if (EnumC7268i.UGC.m38120d()) {
            m32415a(mapM38542a);
        }
        return mapM38542a;
    }

    /* JADX INFO: renamed from: e */
    public C6521f m32440e(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("event_id", str));
            this.f30628b.m33297a("event_id", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C6521f m32439e(int i10) {
        if (i10 > 0) {
            this.f30627a.add(new C7336j("id", C6516d.m32355a(i10)));
            this.f30628b.m33296a("id", i10);
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C6521f m32431b(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f30627a.add(new C7336j("contact", str));
            this.f30628b.m33297a("contact", str);
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C6521f m32430b(int i10) {
        this.f30627a.add(new C7336j("car_type", C6516d.m32355a(i10)));
        this.f30628b.m33296a("car_type", i10);
        return this;
    }

    /* JADX INFO: renamed from: b */
    private void m32419b(String str, String str2) {
        this.f30627a.add(new C7336j(HttpConstants.SIGN, C7302z.m38335a(str + C5042d.m23170a(this.f30627a) + str2)));
    }

    /* JADX INFO: renamed from: b */
    public HashMap<String, String> m32432b() {
        m32420e();
        HashMap<String, String> mapM38542a = C7329c.m38542a(this.f30627a);
        this.f30627a.clear();
        return mapM38542a;
    }

    /* JADX INFO: renamed from: b */
    public static C6521f m32417b(boolean z10) {
        return new C6521f(z10);
    }

    /* JADX INFO: renamed from: a */
    public C6521f m32426a(int i10) {
        if (i10 > 0) {
            this.f30627a.add(new C7336j("business_trigger", C6516d.m32355a(i10)));
            this.f30628b.m33296a("business_trigger", i10);
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C6521f m32427a(String str) {
        if (str == null) {
            str = " ";
        }
        if (this.f30629c) {
            str = C6516d.m32356a(str);
        }
        this.f30627a.add(new C7336j("content", str));
        this.f30628b.m33297a("content", str);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public HashMap<String, String> m32428a() {
        HashMap<String, String> mapM38542a = C7329c.m38542a(this.f30627a);
        this.f30627a.clear();
        return mapM38542a;
    }

    /* JADX INFO: renamed from: a */
    public HashMap<String, String> m32429a(String str, String str2) {
        m32419b(str, str2);
        HashMap<String, String> mapM38542a = C7329c.m38542a(this.f30627a);
        this.f30627a.clear();
        return mapM38542a;
    }

    /* JADX INFO: renamed from: a */
    private void m32415a(HashMap<String, String> map) {
        String strM32418b = m32418b(map);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (!enumC7268i.m38114b() || TextUtils.isEmpty(strM32418b)) {
            return;
        }
        enumC7268i.m38113b("UgcModule", "ugc 上报缺少必选参数 " + strM32418b);
        TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "注意：ugc上报缺少必选参数 " + strM32418b);
    }
}
