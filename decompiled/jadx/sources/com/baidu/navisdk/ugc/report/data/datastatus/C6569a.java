package com.baidu.navisdk.ugc.report.data.datastatus;

import android.text.TextUtils;
import com.baidu.navisdk.ugc.eventdetails.model.C6495e;
import com.baidu.navisdk.ugc.report.data.datarepository.C6560b;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datastatus.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6569a {

    /* JADX INFO: renamed from: R */
    public GeoPoint f30926R;

    /* JADX INFO: renamed from: U */
    public C6495e.b f30929U;

    /* JADX INFO: renamed from: V */
    public String f30930V;

    /* JADX INFO: renamed from: a0 */
    private ArrayList<String> f30936a0;

    /* JADX INFO: renamed from: a */
    public int f30935a = -1;

    /* JADX INFO: renamed from: b */
    public String f30937b = null;

    /* JADX INFO: renamed from: c */
    public String f30939c = null;

    /* JADX INFO: renamed from: d */
    public int f30941d = 0;

    /* JADX INFO: renamed from: e */
    public int f30942e = -1;

    /* JADX INFO: renamed from: f */
    public int f30943f = -1;

    /* JADX INFO: renamed from: g */
    public String f30944g = null;

    /* JADX INFO: renamed from: h */
    public String f30945h = null;

    /* JADX INFO: renamed from: i */
    public String f30946i = null;

    /* JADX INFO: renamed from: j */
    public String f30947j = null;

    /* JADX INFO: renamed from: k */
    public String f30948k = null;

    /* JADX INFO: renamed from: l */
    public int f30949l = 0;

    /* JADX INFO: renamed from: m */
    public String f30950m = "";

    /* JADX INFO: renamed from: n */
    public String f30951n = null;

    /* JADX INFO: renamed from: o */
    public int f30952o = 0;

    /* JADX INFO: renamed from: p */
    public String f30953p = null;

    /* JADX INFO: renamed from: q */
    public String f30954q = null;

    /* JADX INFO: renamed from: r */
    public String f30955r = null;

    /* JADX INFO: renamed from: s */
    public String f30956s = null;

    /* JADX INFO: renamed from: t */
    public String f30957t = null;

    /* JADX INFO: renamed from: u */
    public String f30958u = null;

    /* JADX INFO: renamed from: v */
    public String f30959v = null;

    /* JADX INFO: renamed from: w */
    public String f30960w = "";

    /* JADX INFO: renamed from: x */
    public String f30961x = null;

    /* JADX INFO: renamed from: y */
    public String f30962y = null;

    /* JADX INFO: renamed from: z */
    public int f30963z = -1;

    /* JADX INFO: renamed from: A */
    public String f30909A = null;

    /* JADX INFO: renamed from: B */
    public String f30910B = null;

    /* JADX INFO: renamed from: C */
    public String f30911C = null;

    /* JADX INFO: renamed from: D */
    public String f30912D = null;

    /* JADX INFO: renamed from: E */
    public int f30913E = -1;

    /* JADX INFO: renamed from: F */
    public String f30914F = null;

    /* JADX INFO: renamed from: G */
    public int f30915G = -1;

    /* JADX INFO: renamed from: H */
    public String f30916H = null;

    /* JADX INFO: renamed from: I */
    public int f30917I = -1;

    /* JADX INFO: renamed from: J */
    public String f30918J = null;

    /* JADX INFO: renamed from: K */
    public String f30919K = null;

    /* JADX INFO: renamed from: L */
    public String f30920L = null;

    /* JADX INFO: renamed from: M */
    public String f30921M = null;

    /* JADX INFO: renamed from: N */
    public int f30922N = -1;

    /* JADX INFO: renamed from: O */
    public int f30923O = 0;

    /* JADX INFO: renamed from: P */
    public String f30924P = null;

    /* JADX INFO: renamed from: Q */
    public String f30925Q = null;

    /* JADX INFO: renamed from: S */
    public String f30927S = null;

    /* JADX INFO: renamed from: T */
    public String f30928T = null;

    /* JADX INFO: renamed from: W */
    public int f30931W = -1;

    /* JADX INFO: renamed from: X */
    public int f30932X = -1;

    /* JADX INFO: renamed from: Y */
    public int f30933Y = -1;

    /* JADX INFO: renamed from: Z */
    public int f30934Z = -1;

    /* JADX INFO: renamed from: b0 */
    public int f30938b0 = -1;

    /* JADX INFO: renamed from: c0 */
    public int f30940c0 = 1;

    /* JADX INFO: renamed from: c */
    private String m32823c(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iIndexOf = str.indexOf(SystemInfoUtil.COMMA);
        if (iIndexOf <= 0 || iIndexOf >= str.length() - 1) {
            str2 = null;
        } else {
            String strSubstring = str.substring(0, iIndexOf);
            String strSubstring2 = str.substring(iIndexOf + 1);
            try {
                Double dValueOf = Double.valueOf(Double.parseDouble(strSubstring));
                Double dValueOf2 = Double.valueOf(Double.parseDouble(strSubstring2));
                NumberFormat numberFormat = NumberFormat.getInstance();
                numberFormat.setGroupingUsed(false);
                str2 = numberFormat.format(dValueOf) + SystemInfoUtil.COMMA + numberFormat.format(dValueOf2);
            } catch (Exception unused) {
                str2 = null;
            }
        }
        return str2 != null ? str2 : str;
    }

    /* JADX INFO: renamed from: f */
    private void m32825f() {
        this.f30937b = m32823c(this.f30937b);
        this.f30939c = m32823c(this.f30939c);
        this.f30944g = m32824d(this.f30944g);
        this.f30945h = m32824d(this.f30945h);
        this.f30947j = m32823c(this.f30947j);
        this.f30948k = m32824d(this.f30948k);
        this.f30953p = m32824d(this.f30953p);
        this.f30954q = m32824d(this.f30954q);
        this.f30955r = m32824d(this.f30955r);
        this.f30956s = m32824d(this.f30956s);
        this.f30957t = m32824d(this.f30957t);
        this.f30958u = m32824d(this.f30958u);
        this.f30959v = m32824d(this.f30959v);
        this.f30961x = m32823c(this.f30961x);
        this.f30962y = m32824d(this.f30962y);
        this.f30909A = m32824d(this.f30909A);
        this.f30910B = m32824d(this.f30910B);
        this.f30911C = m32824d(this.f30911C);
        this.f30918J = m32823c(this.f30918J);
        this.f30919K = m32823c(this.f30919K);
        this.f30920L = m32824d(this.f30920L);
        this.f30921M = m32824d(this.f30921M);
        this.f30924P = m32824d(this.f30924P);
        this.f30925Q = m32824d(this.f30925Q);
        this.f30927S = m32824d(this.f30927S);
        this.f30928T = m32824d(this.f30928T);
        this.f30930V = m32824d(this.f30930V);
    }

    /* JADX INFO: renamed from: a */
    public boolean m32832a(C6569a c6569a) {
        if (c6569a == null) {
            return false;
        }
        this.f30935a = c6569a.f30935a;
        this.f30937b = c6569a.f30937b;
        this.f30939c = c6569a.f30939c;
        this.f30941d = c6569a.f30941d;
        this.f30942e = c6569a.f30942e;
        this.f30943f = c6569a.f30943f;
        this.f30944g = c6569a.f30944g;
        this.f30945h = c6569a.f30945h;
        this.f30946i = c6569a.f30946i;
        this.f30947j = c6569a.f30947j;
        this.f30948k = c6569a.f30948k;
        this.f30949l = c6569a.f30949l;
        this.f30950m = c6569a.f30950m;
        this.f30951n = c6569a.f30951n;
        this.f30952o = c6569a.f30952o;
        this.f30953p = c6569a.f30953p;
        this.f30954q = c6569a.f30954q;
        this.f30955r = c6569a.f30955r;
        this.f30956s = c6569a.f30956s;
        this.f30957t = c6569a.f30957t;
        this.f30958u = c6569a.f30958u;
        this.f30959v = c6569a.f30959v;
        this.f30960w = c6569a.f30960w;
        this.f30961x = c6569a.f30961x;
        this.f30962y = c6569a.f30962y;
        this.f30963z = c6569a.f30963z;
        this.f30909A = c6569a.f30909A;
        this.f30910B = c6569a.f30910B;
        this.f30911C = c6569a.f30911C;
        this.f30912D = c6569a.f30912D;
        this.f30913E = c6569a.f30913E;
        this.f30914F = c6569a.f30914F;
        this.f30915G = c6569a.f30915G;
        this.f30916H = c6569a.f30916H;
        this.f30917I = c6569a.f30917I;
        this.f30918J = c6569a.f30918J;
        this.f30919K = c6569a.f30919K;
        this.f30920L = c6569a.f30920L;
        this.f30921M = c6569a.f30921M;
        this.f30922N = c6569a.f30922N;
        this.f30923O = c6569a.f30923O;
        this.f30924P = c6569a.f30924P;
        this.f30925Q = c6569a.f30925Q;
        this.f30927S = c6569a.f30927S;
        this.f30928T = c6569a.f30928T;
        if (c6569a.f30929U != null) {
            C6495e.b bVar = new C6495e.b();
            this.f30929U = bVar;
            bVar.m31994a(c6569a.f30929U);
        }
        this.f30931W = c6569a.f30931W;
        this.f30932X = c6569a.f30932X;
        this.f30933Y = c6569a.f30933Y;
        this.f30934Z = c6569a.f30934Z;
        m32831a(c6569a.f30936a0);
        this.f30930V = c6569a.f30930V;
        this.f30940c0 = c6569a.f30940c0;
        this.f30938b0 = c6569a.f30938b0;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m32836b(C6569a c6569a) {
        if (c6569a == null) {
            return false;
        }
        this.f30935a = c6569a.f30935a;
        this.f30937b = c6569a.f30937b;
        this.f30939c = c6569a.f30939c;
        this.f30941d = c6569a.f30941d;
        this.f30942e = c6569a.f30942e;
        this.f30943f = c6569a.f30943f;
        this.f30944g = c6569a.f30944g;
        this.f30945h = c6569a.f30945h;
        this.f30947j = c6569a.f30947j;
        this.f30948k = c6569a.f30948k;
        this.f30949l = c6569a.f30949l;
        this.f30950m = c6569a.f30950m;
        this.f30952o = c6569a.f30952o;
        this.f30953p = c6569a.f30953p;
        this.f30954q = c6569a.f30954q;
        this.f30955r = c6569a.f30955r;
        this.f30956s = c6569a.f30956s;
        this.f30957t = c6569a.f30957t;
        this.f30958u = c6569a.f30958u;
        this.f30959v = c6569a.f30959v;
        this.f30960w = c6569a.f30960w;
        this.f30961x = c6569a.f30961x;
        this.f30962y = c6569a.f30962y;
        this.f30963z = c6569a.f30963z;
        this.f30909A = c6569a.f30909A;
        this.f30910B = c6569a.f30910B;
        this.f30911C = c6569a.f30911C;
        this.f30913E = c6569a.f30913E;
        this.f30914F = c6569a.f30914F;
        this.f30915G = c6569a.f30915G;
        this.f30916H = c6569a.f30916H;
        this.f30917I = c6569a.f30917I;
        this.f30918J = c6569a.f30918J;
        this.f30919K = c6569a.f30919K;
        this.f30920L = c6569a.f30920L;
        this.f30921M = c6569a.f30921M;
        this.f30922N = c6569a.f30922N;
        this.f30923O = c6569a.f30923O;
        this.f30924P = c6569a.f30924P;
        this.f30925Q = c6569a.f30925Q;
        this.f30927S = c6569a.f30927S;
        this.f30928T = c6569a.f30928T;
        this.f30932X = c6569a.f30932X;
        this.f30933Y = c6569a.f30933Y;
        this.f30934Z = c6569a.f30934Z;
        this.f30940c0 = c6569a.f30940c0;
        return true;
    }

    /* JADX INFO: renamed from: d */
    public String m32838d() {
        C6495e.b bVar = this.f30929U;
        if (bVar != null) {
            return bVar.m31996c();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m32839e() {
        C6495e.b bVar = this.f30929U;
        return bVar != null && bVar.m31997d();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("UgcReportInfoUploadPackage{id=");
        sb2.append(this.f30935a);
        sb2.append(", userPoint='");
        sb2.append(this.f30937b);
        sb2.append("', point='");
        sb2.append(this.f30939c);
        sb2.append("', businessTrigger=");
        sb2.append(this.f30941d);
        sb2.append(", parentType=");
        sb2.append(this.f30942e);
        sb2.append(", subType=");
        sb2.append(this.f30943f);
        sb2.append(", guid='");
        sb2.append(this.f30944g);
        sb2.append("', content='");
        sb2.append(this.f30945h);
        sb2.append("', photoPicPath='");
        sb2.append(this.f30946i);
        sb2.append("', photoPoint='");
        sb2.append(this.f30947j);
        sb2.append("', roadName='");
        sb2.append(this.f30948k);
        sb2.append("', isChange=");
        sb2.append(this.f30949l);
        sb2.append(", contact='");
        sb2.append(this.f30950m);
        sb2.append("', voicePath='");
        sb2.append(this.f30951n);
        sb2.append("', os=");
        sb2.append(this.f30952o);
        sb2.append(", osv='");
        sb2.append(this.f30953p);
        sb2.append("', sv='");
        sb2.append(this.f30954q);
        sb2.append("', cuid='");
        sb2.append(this.f30955r);
        sb2.append("', name='");
        sb2.append(this.f30956s);
        sb2.append("', sessionId='");
        sb2.append(this.f30957t);
        sb2.append("', mrsl='");
        sb2.append(this.f30958u);
        sb2.append("', fromName='");
        sb2.append(this.f30959v);
        sb2.append("', fromPoint='");
        sb2.append(this.f30960w);
        sb2.append("', toPoint='");
        sb2.append(this.f30961x);
        sb2.append("', fromUid='");
        sb2.append(this.f30962y);
        sb2.append("', cityId=");
        sb2.append(this.f30963z);
        sb2.append(", cityName='");
        sb2.append(this.f30909A);
        sb2.append("', toUid='");
        sb2.append(this.f30910B);
        sb2.append("', toName='");
        sb2.append(this.f30911C);
        sb2.append("', screenshotPicPath='");
        sb2.append(this.f30912D);
        sb2.append("', laneType=");
        sb2.append(this.f30913E);
        sb2.append(", detailType=");
        sb2.append(this.f30915G);
        sb2.append(", speedLimit=");
        sb2.append(this.f30917I);
        sb2.append(", startPoint='");
        sb2.append(this.f30918J);
        sb2.append("', endPoint='");
        sb2.append(this.f30919K);
        sb2.append("', startName='");
        sb2.append(this.f30920L);
        sb2.append("', endName='");
        sb2.append(this.f30921M);
        sb2.append("', mark=");
        sb2.append(this.f30922N);
        sb2.append(", supply=");
        sb2.append(this.f30923O);
        sb2.append(", linkid='");
        sb2.append(this.f30924P);
        sb2.append("', linkidx='");
        sb2.append(this.f30925Q);
        sb2.append("', mGeoPoint=");
        sb2.append(this.f30926R);
        sb2.append(", recordTime=");
        sb2.append(this.f30931W);
        sb2.append(", lanePosition=");
        sb2.append(this.f30932X);
        sb2.append(", detailPosition=");
        sb2.append(this.f30933Y);
        sb2.append(", subPosition=");
        sb2.append(this.f30934Z);
        sb2.append(", sugWord='");
        sb2.append(this.f30927S);
        sb2.append("', speechId='");
        sb2.append(this.f30928T);
        sb2.append("', linkid_short='");
        sb2.append(this.f30930V);
        sb2.append("', photoPathArray='");
        ArrayList<String> arrayList = this.f30936a0;
        if (arrayList == null) {
            sb2.append("null");
        } else {
            sb2.append(Arrays.toString(arrayList.toArray()));
        }
        sb2.append("', videoInfo=");
        sb2.append(this.f30929U);
        sb2.append(", reportWay=");
        sb2.append(this.f30940c0);
        sb2.append('}');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    private String m32824d(String str) {
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: c */
    public static C6569a m32822c(C6569a c6569a) {
        C6569a c6569a2 = new C6569a();
        if (!c6569a2.m32832a(c6569a)) {
            return null;
        }
        c6569a2.m32825f();
        return c6569a2;
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<String> m32837c() {
        return this.f30936a0;
    }

    /* JADX INFO: renamed from: b */
    public void m32835b(String str) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(str + ":UgcReportInfoUploadPackage", "parentType:" + this.f30942e + "laneType:" + this.f30913E + "detailType" + this.f30915G + "os:" + this.f30952o + "cuid" + this.f30955r);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m32834b(C6560b c6560b) {
        if (c6560b != null) {
            this.f30913E = c6560b.f30834b;
            this.f30914F = c6560b.f30833a;
        } else {
            this.f30913E = 0;
            this.f30914F = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m32833b() {
        String str = this.f30951n;
        if (str != null) {
            try {
                C7294v.m38312a(str);
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
        String str2 = this.f30946i;
        if (str2 != null) {
            try {
                C7294v.m38312a(str2);
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        String str3 = this.f30912D;
        if (str3 != null) {
            try {
                C7294v.m38312a(str3);
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        }
        if (m32839e()) {
            this.f30929U.m31995b();
            this.f30929U.m31993a();
        }
        ArrayList<String> arrayList = this.f30936a0;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (String str4 : this.f30936a0) {
            if (!TextUtils.isEmpty(str4)) {
                try {
                    C7294v.m38312a(str4);
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32826a() {
        this.f30935a = -1;
        this.f30937b = null;
        this.f30939c = null;
        this.f30941d = 0;
        this.f30942e = -1;
        this.f30943f = -1;
        this.f30944g = null;
        this.f30945h = null;
        this.f30946i = null;
        this.f30947j = null;
        this.f30948k = null;
        this.f30949l = 0;
        this.f30950m = "";
        this.f30951n = null;
        this.f30952o = 0;
        this.f30953p = null;
        this.f30954q = null;
        this.f30955r = null;
        this.f30956s = null;
        this.f30957t = null;
        this.f30958u = null;
        this.f30959v = null;
        this.f30960w = "";
        this.f30961x = null;
        this.f30962y = null;
        this.f30963z = -1;
        this.f30909A = null;
        this.f30910B = null;
        this.f30911C = null;
        this.f30912D = null;
        this.f30913E = -1;
        this.f30914F = null;
        this.f30915G = -1;
        this.f30916H = null;
        this.f30917I = -1;
        this.f30918J = null;
        this.f30919K = null;
        this.f30920L = null;
        this.f30921M = null;
        this.f30922N = -1;
        this.f30923O = 0;
        this.f30924P = null;
        this.f30926R = null;
        this.f30925Q = null;
        this.f30927S = null;
        this.f30928T = null;
        this.f30929U = null;
        this.f30931W = -1;
        this.f30932X = -1;
        this.f30933Y = -1;
        this.f30934Z = -1;
        ArrayList<String> arrayList = this.f30936a0;
        if (arrayList != null) {
            arrayList.clear();
            this.f30936a0 = null;
        }
        this.f30940c0 = 1;
    }

    /* JADX INFO: renamed from: a */
    public void m32827a(C6495e.b bVar) {
        C6495e.b bVar2 = this.f30929U;
        if (bVar == null) {
            if (bVar2 != null) {
                bVar2.m31993a();
            }
        } else {
            if (bVar2 == null) {
                this.f30929U = new C6495e.b();
            }
            this.f30929U.m31994a(bVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32828a(C6560b c6560b) {
        if (c6560b != null) {
            this.f30915G = c6560b.f30834b;
            this.f30916H = c6560b.f30833a;
        } else {
            this.f30915G = 0;
            this.f30916H = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32830a(String str, String str2) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcReportInfoUploadPackage", "addPhotoPath(), photoPath = " + str + " photoPoint = " + str2);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f30936a0 == null) {
            this.f30936a0 = new ArrayList<>(3);
        }
        if (!this.f30936a0.contains(str)) {
            this.f30936a0.add(str);
        }
        this.f30947j = str2;
    }

    /* JADX INFO: renamed from: a */
    public void m32829a(String str) {
        ArrayList<String> arrayList;
        int iIndexOf;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcReportInfoUploadPackage", "deletePhotoPath: " + str);
        }
        if (TextUtils.isEmpty(str) || (arrayList = this.f30936a0) == null || (iIndexOf = arrayList.indexOf(str)) < 0) {
            return;
        }
        this.f30936a0.remove(iIndexOf);
    }

    /* JADX INFO: renamed from: a */
    public void m32831a(ArrayList<String> arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            this.f30936a0 = new ArrayList<>(arrayList);
        } else {
            this.f30936a0 = null;
        }
    }
}
