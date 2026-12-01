package com.baidu.navisdk.ugc.replenishdetails;

import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.module.ugc.C5359a;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.util.SystemInfoUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.replenishdetails.f */
/* JADX INFO: loaded from: classes2.dex */
public class C6553f {

    /* JADX INFO: renamed from: a */
    private C6555h f30799a;

    /* JADX INFO: renamed from: b */
    private C6552e f30800b;

    /* JADX INFO: renamed from: c */
    private volatile String f30801c;

    /* JADX INFO: renamed from: d */
    private InterfaceC6550c f30802d;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.replenishdetails.f$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final C6553f f30803a = new C6553f();
    }

    /* JADX INFO: renamed from: c */
    public static int m32662c(int i10) {
        if (i10 == 2) {
            return C4662R.drawable.nsdk_ugc_report_btn_icon_turn_ban;
        }
        if (i10 == 10) {
            return C4662R.drawable.nsdk_ugc_report_btn_icon_weixian;
        }
        if (i10 == 15) {
            return C4662R.drawable.nsdk_ugc_report_btn_icon_speed_limit;
        }
        if (i10 == 45) {
            return C4662R.drawable.nsdk_ugc_report_btn_icon_others;
        }
        if (i10 == 51) {
            return C4662R.drawable.nsdk_ugc_report_btn_icon_jishui;
        }
        if (i10 == 4) {
            return C4662R.drawable.nsdk_ugc_report_btn_icon_yongdu;
        }
        if (i10 == 5) {
            return C4662R.drawable.nsdk_ugc_report_btn_icon_shigu;
        }
        if (i10 == 6) {
            return C4662R.drawable.nsdk_ugc_report_btn_icon_shigong;
        }
        if (i10 == 7) {
            return C4662R.drawable.nsdk_ugc_report_btn_icon_fenglu;
        }
        if (i10 == 12) {
            return C4662R.drawable.nsdk_ugc_report_btn_icon_voice_problem;
        }
        if (i10 == 13) {
            return C4662R.drawable.nsdk_ugc_report_btn_icon_road_blocked;
        }
        if (i10 == 47) {
            return C4662R.drawable.nsdk_ugc_report_btn_icon_lane_line;
        }
        if (i10 == 48) {
            return C4662R.drawable.nsdk_ugc_report_btn_icon_enlarge_map;
        }
        switch (i10) {
            case 53:
            case 54:
                return C4662R.drawable.nsdk_ugc_report_btn_icon_jixue;
            case 55:
                return C4662R.drawable.nsdk_ugc_report_btn_icon_wu;
            default:
                return C4662R.drawable.bnav_ic_ugc_report_new;
        }
    }

    /* JADX INFO: renamed from: s */
    public static C6553f m32663s() {
        return b.f30803a;
    }

    /* JADX INFO: renamed from: a */
    public void m32669a(JSONObject jSONObject, C6569a c6569a, int i10) {
        int i11;
        C6552e c6552e;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Replenish", "addOrUpdateReportDetailsData jsonObject: " + jSONObject + ", reportFrom: " + i10);
        }
        if (jSONObject == null || c6569a == null || i10 == 5 || C5359a.m25692b(c6569a.f30942e) || (i11 = c6569a.f30942e) <= 0 || i11 == 7) {
            return;
        }
        int i12 = c6569a.f30941d;
        if (i12 == 1 || i12 == 8 || i12 == 9 || i12 == 30 || i12 == 31 || i12 == 32 || i12 == 33 || i12 == 34 || i12 == 20 || i12 == 40) {
            long jOptLong = jSONObject.optLong("event_id", 0L);
            int iOptInt = jSONObject.optInt("id", 0);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Replenish", "addOrUpdateReportDetailsData eventId: " + jOptLong + ", " + c6569a + " id = " + iOptInt);
            }
            if (this.f30799a == null) {
                this.f30799a = new C6555h();
            }
            this.f30799a.m32700a(this.f30802d);
            if (!this.f30799a.m32706a(JNITrajectoryControl.sInstance.eventIdEncode(jOptLong), iOptInt, c6569a, i10) || (c6552e = this.f30800b) == null) {
                return;
            }
            c6552e.m32652a();
            this.f30800b = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m32673b(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Replenish", "isShowReplenishDetailsPanel: " + i10);
        }
        C6555h c6555h = this.f30799a;
        if (c6555h == null || c6555h.f30814f != i10) {
            return false;
        }
        boolean z10 = c6555h.f30816h;
        if (z10) {
            c6555h.m32699a(i10);
            C7411b.m39083r().m39087a("e.1.2", i10 + "", "1", null);
        }
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public int m32676d() {
        if (m32687n()) {
            return this.f30800b.f30783a;
        }
        if (m32688o()) {
            return this.f30799a.f30809a.f30942e;
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public String m32678e() {
        if (m32687n()) {
            return this.f30800b.m32658b();
        }
        if (this.f30799a == null) {
            return null;
        }
        if (!m32688o()) {
            C6548a c6548a = C6548a.f30778a;
            if (c6548a.m32638c().size() <= 0 || c6548a.m32639d() <= 0) {
                return null;
            }
        }
        return this.f30799a.m32698a();
    }

    /* JADX INFO: renamed from: f */
    public int m32679f() {
        if (m32687n()) {
            return this.f30800b.f30784b;
        }
        if (m32688o() || C6548a.f30778a.m32639d() > 0) {
            return this.f30799a.f30812d;
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public String m32680g() {
        C6552e c6552e = this.f30800b;
        if (c6552e != null) {
            return c6552e.f30791i;
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public int m32681h() {
        C6555h c6555h = this.f30799a;
        if (c6555h != null) {
            return c6555h.m32707b();
        }
        return -1;
    }

    /* JADX INFO: renamed from: i */
    public C6549b m32682i() {
        C6555h c6555h = this.f30799a;
        if (c6555h == null) {
            return null;
        }
        return new C6549b(c6555h.f30823o, c6555h.f30811c, c6555h.f30821m);
    }

    /* JADX INFO: renamed from: j */
    public C6569a m32683j() {
        if (m32688o() || C6548a.f30778a.m32639d() > 0) {
            return this.f30799a.f30809a;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public String m32684k() {
        if (m32687n()) {
            return this.f30800b.f30787e;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public int m32685l() {
        if (m32687n()) {
            return this.f30800b.f30793k;
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public void m32686m() {
        C6555h c6555h;
        boolean z10;
        C6552e c6552e;
        boolean z11;
        if (m32687n() && (z11 = (c6552e = this.f30800b).f30790h) && c6552e.f30789g == 2) {
            c6552e.m32654a(z11, true);
        } else if (m32688o() && (z10 = (c6555h = this.f30799a).f30816h) && c6555h.f30814f == 2) {
            c6555h.m32702a(z10, true);
        }
    }

    /* JADX INFO: renamed from: n */
    public boolean m32687n() {
        C6552e c6552e = this.f30800b;
        return c6552e != null && c6552e.m32660d();
    }

    /* JADX INFO: renamed from: o */
    public boolean m32688o() {
        C6555h c6555h = this.f30799a;
        return c6555h != null && c6555h.m32708c();
    }

    /* JADX INFO: renamed from: p */
    public boolean m32689p() {
        C6555h c6555h = this.f30799a;
        return c6555h != null && c6555h.f30820l;
    }

    /* JADX INFO: renamed from: q */
    public void m32690q() {
        m32664a();
        C6555h c6555h = this.f30799a;
        if (c6555h != null) {
            c6555h.m32709d();
        }
        this.f30802d = null;
    }

    /* JADX INFO: renamed from: r */
    public void m32691r() {
        C6555h c6555h = this.f30799a;
        if (c6555h != null) {
            c6555h.m32710e();
        }
    }

    private C6553f() {
    }

    /* JADX INFO: renamed from: d */
    public void m32677d(String str) {
        this.f30801c = str;
    }

    /* JADX INFO: renamed from: b */
    public String m32671b() {
        return this.f30801c;
    }

    /* JADX INFO: renamed from: b */
    public void m32672b(String str) {
        C6555h c6555h = this.f30799a;
        if (c6555h == null || str == null || !str.equals(c6555h.f30811c)) {
            return;
        }
        this.f30799a.m32701a(false);
        this.f30799a = null;
    }

    /* JADX INFO: renamed from: c */
    public String m32674c() {
        if (m32687n()) {
            return this.f30800b.f30785c;
        }
        if (m32688o()) {
            return this.f30799a.f30811c;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m32675c(String str) {
        if (this.f30799a == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals(this.f30799a.f30811c);
    }

    /* JADX INFO: renamed from: a */
    public void m32665a(int i10, JSONObject jSONObject, String str, int i11) {
        C6552e c6552e;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Replenish", "setUgcReportDetailsDataByTalos: " + jSONObject + ", " + str + SystemInfoUtil.COMMA + i11 + ",eventType:" + i10);
        }
        if (jSONObject == null || TextUtils.isEmpty(str) || i11 == 5) {
            return;
        }
        long jOptLong = jSONObject.optLong("event_id", 0L);
        int iOptInt = jSONObject.optInt("id", 0);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Replenish", "setUgcReportDetailsDataByTalos eventId: " + jOptLong + ", " + str + " id = " + iOptInt);
        }
        if (this.f30799a == null) {
            this.f30799a = new C6555h();
        }
        this.f30799a.m32700a(this.f30802d);
        if (!this.f30799a.m32704a(i10, JNITrajectoryControl.sInstance.eventIdEncode(jOptLong), iOptInt, str, i11) || (c6552e = this.f30800b) == null) {
            return;
        }
        c6552e.m32652a();
        this.f30800b = null;
    }

    /* JADX INFO: renamed from: a */
    public void m32667a(InterfaceC6550c interfaceC6550c) {
        this.f30802d = interfaceC6550c;
    }

    /* JADX INFO: renamed from: a */
    public void m32666a(Message message) {
        m32661a(message, 3);
    }

    /* JADX INFO: renamed from: a */
    private void m32661a(Message message, int i10) {
        if (message == null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Replenish", "handlerEventPasserMessage message is null, comeFrom:" + i10);
                return;
            }
            return;
        }
        int i11 = message.arg2;
        int i12 = message.arg1;
        EnumC7268i enumC7268i2 = EnumC7268i.UGC;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("UgcModule_Replenish", "handlerEventPasserMessage eventId: " + i11 + ", ugcDistanceStatus:" + i12 + ",message: " + message.toString() + ", comeFrom: " + i10);
        }
        if (i11 <= 0 || i12 == 0 || i12 == 4) {
            return;
        }
        C6552e c6552e = this.f30800b;
        if (i12 != 1) {
            if (c6552e == null || !c6552e.m32655a(i11, i12)) {
                return;
            }
            this.f30800b = null;
            return;
        }
        if (c6552e == null) {
            this.f30800b = new C6552e();
        }
        this.f30800b.m32653a(this.f30802d);
        if (this.f30800b.m32656a(i11, i10, i12)) {
            C6555h c6555h = this.f30799a;
            if (c6555h != null) {
                c6555h.m32701a(true);
                this.f30799a = null;
                return;
            }
            return;
        }
        this.f30800b = null;
    }

    /* JADX INFO: renamed from: a */
    public void m32668a(String str) {
        C6552e c6552e = this.f30800b;
        if (c6552e != null) {
            c6552e.m32657a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32664a() {
        C6552e c6552e = this.f30800b;
        if (c6552e != null) {
            c6552e.m32652a();
            this.f30800b = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m32670a(int i10) {
        if (!m32687n()) {
            return false;
        }
        C6552e c6552e = this.f30800b;
        if (c6552e.f30789g != i10) {
            return false;
        }
        boolean z10 = c6552e.f30790h;
        if (z10) {
            c6552e.m32659c();
            C7411b.m39083r().m39087a("e.1.4", i10 + "", "1", null);
        }
        return z10;
    }
}
