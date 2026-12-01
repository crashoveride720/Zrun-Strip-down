package com.baidu.navisdk.p159ui.chargelist.data.beans;

import com.baidu.navisdk.model.datastruct.AbstractC4903i;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.zijun.voicelib.llm.LlmConfig;
import java.text.DecimalFormat;
import java.util.ArrayList;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.data.beans.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C6662d extends AbstractC4903i {

    /* JADX INFO: renamed from: A */
    private final String f31495A;

    /* JADX INFO: renamed from: B */
    private final String f31496B;

    /* JADX INFO: renamed from: C */
    private final ArrayList<C4878b.d> f31497C;

    /* JADX INFO: renamed from: D */
    private final C5044f.a0 f31498D;

    /* JADX INFO: renamed from: h */
    private final int f31499h;

    /* JADX INFO: renamed from: i */
    private final int f31500i;

    /* JADX INFO: renamed from: j */
    private final int f31501j;

    /* JADX INFO: renamed from: k */
    private final int f31502k;

    /* JADX INFO: renamed from: l */
    private final int f31503l;

    /* JADX INFO: renamed from: m */
    private final int f31504m;

    /* JADX INFO: renamed from: n */
    private final C4878b f31505n;

    /* JADX INFO: renamed from: o */
    private boolean f31506o;

    /* JADX INFO: renamed from: p */
    private final String f31507p;

    /* JADX INFO: renamed from: q */
    private final C7505c f31508q;

    /* JADX INFO: renamed from: r */
    private final GeoPoint f31509r;

    /* JADX INFO: renamed from: s */
    private final boolean f31510s;

    /* JADX INFO: renamed from: t */
    private final int f31511t;

    /* JADX INFO: renamed from: u */
    private final String f31512u;

    /* JADX INFO: renamed from: v */
    private final ArrayList<String> f31513v;

    /* JADX INFO: renamed from: w */
    private final String f31514w;

    /* JADX INFO: renamed from: x */
    private final String f31515x;

    /* JADX INFO: renamed from: y */
    private final String f31516y;

    /* JADX INFO: renamed from: z */
    private final String f31517z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6662d(int i10, int i11, int i12, int i13, int i14, int i15, C4878b c4878b) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        super(c4878b.m22104r(), i10, i11, i12, i13, i14);
        c4878b.getClass();
        this.f31499h = i10;
        this.f31500i = i11;
        this.f31501j = i12;
        this.f31502k = i13;
        this.f31503l = i14;
        this.f31504m = i15;
        this.f31505n = c4878b;
        this.f31506o = c4878b.m22105s();
        this.f31507p = c4878b.m22098l();
        this.f31508q = c4878b.m22101o();
        this.f31509r = c4878b.m22094h();
        this.f31510s = c4878b.m22105s();
        this.f31511t = c4878b.m22095i();
        String str7 = "";
        if (c4878b.m22095i() == -1) {
            str = "终点推荐";
        } else if (c4878b.m22108v()) {
            str = "第" + (i15 + 1) + (char) 27425;
        } else {
            str = "";
        }
        this.f31512u = str;
        ArrayList<String> arrayList = new ArrayList<>();
        StringBuilder sb2 = new StringBuilder();
        C7283p0.m38219a(mo22362b(), C7283p0.a.EN, sb2);
        arrayList.add(sb2.toString());
        arrayList.addAll(c4878b.m22092g());
        this.f31513v = arrayList;
        C4878b.c cVarM22088e = c4878b.m22088e();
        if (cVarM22088e.m22120c() > 0 && cVarM22088e.m22123d() > 0) {
            str2 = "空" + cVarM22088e.m22120c() + '/' + cVarM22088e.m22123d();
        } else if (cVarM22088e.m22123d() > 0) {
            str2 = "共" + cVarM22088e.m22123d();
        } else {
            str2 = "";
        }
        this.f31514w = str2;
        C4878b.c cVarM22088e2 = c4878b.m22088e();
        if (cVarM22088e2.m22129g() > 0 && cVarM22088e2.m22131h() > 0) {
            str3 = "空" + cVarM22088e2.m22129g() + '/' + cVarM22088e2.m22131h();
        } else if (cVarM22088e2.m22131h() > 0) {
            str3 = "共" + cVarM22088e2.m22131h();
        } else {
            str3 = "";
        }
        this.f31515x = str3;
        C4878b.e eVarM22103q = c4878b.m22103q();
        if (eVarM22103q.m22175i() > 0 && eVarM22103q.m22166f() > 0) {
            str4 = eVarM22103q.m22175i() + '-' + eVarM22103q.m22166f() + "kW";
        } else if (eVarM22103q.m22175i() > 0) {
            str4 = eVarM22103q.m22175i() + "kW";
        } else if (eVarM22103q.m22166f() > 0) {
            str4 = eVarM22103q.m22166f() + "kW";
        } else if (eVarM22103q.m22148b() > 0) {
            str4 = eVarM22103q.m22148b() + "kW";
        } else {
            str4 = "";
        }
        this.f31516y = str4;
        C4878b.e eVarM22103q2 = c4878b.m22103q();
        if (eVarM22103q2.m22142a() + eVarM22103q2.m22173h() > LlmConfig.TEMPERATURE_MIN) {
            str5 = new DecimalFormat("0.00").format(Float.valueOf(eVarM22103q2.m22142a() + eVarM22103q2.m22173h())) + "元/度";
        } else {
            str5 = "";
        }
        this.f31517z = str5;
        C4878b.e eVarM22103q3 = c4878b.m22103q();
        float fM22153c = eVarM22103q3.m22153c();
        float fM22158d = eVarM22103q3.m22158d();
        float f10 = fM22153c + fM22158d;
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("DecimalFormat disChargeFee " + fM22153c + " disServiceFee " + fM22158d + " all " + f10);
        }
        if (f10 > LlmConfig.TEMPERATURE_MIN) {
            str7 = new DecimalFormat("0.00").format(Float.valueOf(f10)) + "元/度";
        }
        this.f31495A = str7;
        C4878b.e eVarM22103q4 = c4878b.m22103q();
        if (eVarM22103q4.m22170g() > LlmConfig.TEMPERATURE_MIN) {
            str6 = "停车费：" + eVarM22103q4.m22170g() + "元/小时";
        } else {
            str6 = "停车费：实际为准";
        }
        this.f31496B = str6;
        C4878b.e eVarM22103q5 = c4878b.m22103q();
        if (!eVarM22103q5.m22179l()) {
            eVarM22103q5.m22178k();
        }
        ArrayList<Integer> arrayListM22096j = c4878b.m22096j();
        this.f31498D = arrayListM22096j.size() > 0 ? C5044f.m23195c().f24113Y.f24238a.get(String.valueOf(arrayListM22096j.get(0).intValue())) : null;
        this.f31497C = c4878b.m22097k();
    }

    @Override // com.baidu.navisdk.model.datastruct.AbstractC4903i
    /* JADX INFO: renamed from: a */
    public int mo22360a() {
        return this.f31502k;
    }

    @Override // com.baidu.navisdk.model.datastruct.AbstractC4903i
    /* JADX INFO: renamed from: b */
    public int mo22362b() {
        return this.f31503l;
    }

    @Override // com.baidu.navisdk.model.datastruct.AbstractC4903i
    /* JADX INFO: renamed from: c */
    public int mo22363c() {
        return this.f31499h;
    }

    @Override // com.baidu.navisdk.model.datastruct.AbstractC4903i
    /* JADX INFO: renamed from: d */
    public int mo22364d() {
        return this.f31500i;
    }

    @Override // com.baidu.navisdk.model.datastruct.AbstractC4903i
    /* JADX INFO: renamed from: e */
    public int mo22365e() {
        return this.f31501j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6662d)) {
            return false;
        }
        C6662d c6662d = (C6662d) obj;
        return mo22363c() == c6662d.mo22363c() && mo22364d() == c6662d.mo22364d() && mo22365e() == c6662d.mo22365e() && C15526s.m79938b(this.f31505n, c6662d.f31505n) && m22367g() == c6662d.m22367g() && this.f31506o == c6662d.f31506o && C15526s.m79938b(this.f31507p, c6662d.f31507p) && C15526s.m79938b(this.f31508q, c6662d.f31508q) && C15526s.m79938b(this.f31509r, c6662d.f31509r) && this.f31510s == c6662d.f31510s && this.f31511t == c6662d.f31511t && C15526s.m79938b(this.f31512u, c6662d.f31512u) && C15526s.m79938b(this.f31513v, c6662d.f31513v) && C15526s.m79938b(this.f31514w, c6662d.f31514w) && C15526s.m79938b(this.f31515x, c6662d.f31515x) && C15526s.m79938b(this.f31516y, c6662d.f31516y) && C15526s.m79938b(this.f31517z, c6662d.f31517z) && C15526s.m79938b(this.f31496B, c6662d.f31496B) && C15526s.m79938b(this.f31497C, c6662d.f31497C);
    }

    /* JADX INFO: renamed from: h */
    public final String m33555h() {
        return this.f31517z;
    }

    public int hashCode() {
        int iMo22363c = ((((((((((mo22363c() * 31) + mo22364d()) * 31) + mo22365e()) * 31) + this.f31505n.hashCode()) * 31) + Boolean.hashCode(m22367g())) * 31) + Boolean.hashCode(this.f31506o)) * 31;
        String str = this.f31507p;
        int iHashCode = (iMo22363c + (str != null ? str.hashCode() : 0)) * 31;
        C7505c c7505c = this.f31508q;
        int iHashCode2 = (iHashCode + (c7505c != null ? c7505c.hashCode() : 0)) * 31;
        GeoPoint geoPoint = this.f31509r;
        return ((((((((((((((((((((iHashCode2 + (geoPoint != null ? geoPoint.hashCode() : 0)) * 31) + Boolean.hashCode(this.f31510s)) * 31) + this.f31511t) * 31) + this.f31512u.hashCode()) * 31) + this.f31513v.hashCode()) * 31) + this.f31514w.hashCode()) * 31) + this.f31515x.hashCode()) * 31) + this.f31516y.hashCode()) * 31) + this.f31517z.hashCode()) * 31) + this.f31496B.hashCode()) * 31) + this.f31497C.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final String m33556i() {
        return this.f31516y;
    }

    /* JADX INFO: renamed from: j */
    public final C4878b m33557j() {
        return this.f31505n;
    }

    /* JADX INFO: renamed from: k */
    public final String m33558k() {
        return this.f31495A;
    }

    /* JADX INFO: renamed from: l */
    public final ArrayList<String> m33559l() {
        return this.f31513v;
    }

    /* JADX INFO: renamed from: m */
    public final String m33560m() {
        return this.f31514w;
    }

    /* JADX INFO: renamed from: n */
    public final GeoPoint m33561n() {
        return this.f31509r;
    }

    /* JADX INFO: renamed from: o */
    public final String m33562o() {
        return this.f31512u;
    }

    /* JADX INFO: renamed from: p */
    public final C5044f.a0 m33563p() {
        return this.f31498D;
    }

    /* JADX INFO: renamed from: q */
    public final ArrayList<C4878b.d> m33564q() {
        return this.f31497C;
    }

    /* JADX INFO: renamed from: r */
    public final String m33565r() {
        return this.f31507p;
    }

    /* JADX INFO: renamed from: s */
    public final String m33566s() {
        return this.f31515x;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m33567t() {
        return this.f31510s;
    }

    @Override // com.baidu.navisdk.model.datastruct.AbstractC4903i
    public String toString() {
        return "StationWrapper(" + super.toString() + ", groupIndex=" + mo22363c() + ", itemType=" + mo22364d() + ", positionType=" + mo22365e() + ", backgroundType=" + mo22360a() + ", distance=" + mo22362b() + ", recGroupNum=" + this.f31504m + ", isPicked=" + this.f31506o + ", name=" + this.f31507p + ", point=" + this.f31508q + ", geoPoint=" + this.f31509r + ", isApproach=" + this.f31510s + ", groupId=" + this.f31511t + ", groupName='" + this.f31512u + "', extendInfo=" + this.f31513v + ", fastCount='" + this.f31514w + "', slowCount='" + this.f31515x + "', chargePower='" + this.f31516y + "', chargeFee='" + this.f31517z + "', disChargeFee='" + this.f31495A + "', parkFee='" + this.f31496B + "', labels=" + this.f31497C + "csInfo=" + this.f31505n + ", iconLabelConfig=" + this.f31498D + ", )";
    }

    /* JADX INFO: renamed from: u */
    public final boolean m33568u() {
        return this.f31506o;
    }

    /* JADX INFO: renamed from: b */
    public final void m33554b(boolean z10) {
        this.f31506o = z10;
    }
}
