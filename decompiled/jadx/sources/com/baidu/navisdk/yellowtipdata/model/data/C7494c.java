package com.baidu.navisdk.yellowtipdata.model.data;

import android.os.Bundle;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.yellowtipdata.model.C7490c;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.data.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7494c {

    /* JADX INFO: renamed from: a */
    private int f35953a;

    /* JADX INFO: renamed from: b */
    private int f35954b;

    /* JADX INFO: renamed from: e */
    private String f35957e;

    /* JADX INFO: renamed from: h */
    private int f35960h;

    /* JADX INFO: renamed from: j */
    private String f35962j;

    /* JADX INFO: renamed from: k */
    private String f35963k;

    /* JADX INFO: renamed from: c */
    private String f35955c = "";

    /* JADX INFO: renamed from: d */
    private String f35956d = "";

    /* JADX INFO: renamed from: f */
    private int f35958f = -1;

    /* JADX INFO: renamed from: g */
    private int f35959g = -1;

    /* JADX INFO: renamed from: i */
    private int f35961i = 10000;

    /* JADX INFO: renamed from: l */
    private int f35964l = 2;

    /* JADX INFO: renamed from: m */
    private String f35965m = null;

    /* JADX INFO: renamed from: a */
    public static final C7494c m39627a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        C7494c c7494c = new C7494c();
        if (bundle.containsKey("tipId")) {
            c7494c.m39647g(bundle.getInt("tipId", 0));
        }
        if (bundle.containsKey("mainTitle")) {
            c7494c.m39638d(bundle.getString("mainTitle", ""));
        }
        if (bundle.containsKey("subTitle")) {
            c7494c.m39642e(bundle.getString("subTitle", ""));
        }
        if (bundle.containsKey("backColorId")) {
            c7494c.m39632b(bundle.getInt("backColorId", -1));
        }
        if (bundle.containsKey("iconId")) {
            c7494c.m39637d(bundle.getInt("iconId", -1));
        }
        C7490c.g gVarM39559g = C7490c.m39542c().m39559g(c7494c.m39652l());
        if (bundle.containsKey("assistInfo")) {
            c7494c.m39644f(bundle.getString("assistInfo", ""));
        }
        if (bundle.containsKey("tipsBroad")) {
            c7494c.m39630a(bundle.getString("tipsBroad", null));
        }
        c7494c.m39634c(gVarM39559g.m39597c());
        c7494c.m39635c(gVarM39559g.m39596b());
        c7494c.m39633b(gVarM39559g.m39593a());
        c7494c.m39629a(10000);
        c7494c.m39641e(2);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGYellowTipNoteModel", "change,model:" + c7494c);
        }
        return c7494c;
    }

    /* JADX INFO: renamed from: b */
    public int m39631b() {
        return this.f35958f;
    }

    /* JADX INFO: renamed from: c */
    public C7494c m39634c(int i10) {
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            i10 = 0;
        }
        this.f35954b = i10;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C7494c m39638d(String str) {
        this.f35955c = str;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public int m39640e() {
        return this.f35954b;
    }

    /* JADX INFO: renamed from: f */
    public C7494c m39643f(int i10) {
        this.f35953a = i10;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public int m39646g() {
        return this.f35959g;
    }

    /* JADX INFO: renamed from: h */
    public String m39648h() {
        return this.f35955c;
    }

    /* JADX INFO: renamed from: i */
    public int m39649i() {
        return this.f35964l;
    }

    /* JADX INFO: renamed from: j */
    public int m39650j() {
        return this.f35953a;
    }

    /* JADX INFO: renamed from: k */
    public String m39651k() {
        return this.f35956d;
    }

    /* JADX INFO: renamed from: l */
    public int m39652l() {
        return this.f35960h;
    }

    /* JADX INFO: renamed from: m */
    public String m39653m() {
        return this.f35957e;
    }

    public String toString() {
        return "RGYellowTipNoteModel{notifyMsgType=" + this.f35953a + ", clickAction=" + this.f35954b + ", mainTitle='" + this.f35955c + "', subTitle='" + this.f35956d + "', url='" + this.f35957e + "', backColorId=" + this.f35958f + ", iconId=" + this.f35959g + ", tipId=" + this.f35960h + ", autoHideTime=" + this.f35961i + ", confirmText='" + this.f35962j + "', cancelText='" + this.f35963k + "', mainTitleLine=" + this.f35964l + ", broadcastContent=" + this.f35965m + '}';
    }

    /* JADX INFO: renamed from: b */
    public C7494c m39632b(int i10) {
        this.f35958f = i10;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C7494c m39637d(int i10) {
        this.f35959g = i10;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C7494c m39642e(String str) {
        this.f35956d = str;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C7494c m39644f(String str) {
        this.f35957e = str;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C7494c m39647g(int i10) {
        this.f35960h = i10;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C7494c m39633b(String str) {
        this.f35963k = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public String m39639d() {
        return this.f35963k;
    }

    /* JADX INFO: renamed from: e */
    public C7494c m39641e(int i10) {
        this.f35964l = i10;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public String m39645f() {
        return this.f35962j;
    }

    /* JADX INFO: renamed from: c */
    public C7494c m39635c(String str) {
        this.f35962j = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public String m39636c() {
        return this.f35965m;
    }

    /* JADX INFO: renamed from: a */
    public int m39628a() {
        return this.f35961i;
    }

    /* JADX INFO: renamed from: a */
    public C7494c m39629a(int i10) {
        this.f35961i = i10;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m39630a(String str) {
        this.f35965m = str;
    }
}
