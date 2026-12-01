package com.baidu.navisdk.pronavi.data.p138vm.routeguide;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.holder.C6848a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.guide.C5447b;
import com.baidu.navisdk.pronavi.data.guide.C5448c;
import com.baidu.navisdk.pronavi.data.guide.C5450e;
import com.baidu.navisdk.pronavi.data.guide.EnumC5446a;
import com.baidu.navisdk.pronavi.data.model.C5478s;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5586b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p687vo.C19606c0;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5590f extends C5429d {

    /* JADX INFO: renamed from: b */
    private final C5450e f27162b = new C5450e();

    /* JADX INFO: renamed from: c */
    private final C5586b f27163c = new C5586b();

    /* JADX INFO: renamed from: d */
    private final C4749c<C5586b> f27164d = new C4749c<>();

    /* JADX INFO: renamed from: e */
    private C5478s f27165e;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.f$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f27166a;

        static {
            int[] iArr = new int[EnumC5446a.values().length];
            iArr[EnumC5446a.VDR_FUZZY.ordinal()] = 1;
            iArr[EnumC5446a.FUZZY.ordinal()] = 2;
            iArr[EnumC5446a.VDR_LOW_PRECISION.ordinal()] = 3;
            iArr[EnumC5446a.HIGHWAY.ordinal()] = 4;
            iArr[EnumC5446a.EXIT_MAIN_ROAD.ordinal()] = 5;
            iArr[EnumC5446a.NORMAL.ordinal()] = 6;
            iArr[EnumC5446a.HIDE_GUIDE.ordinal()] = 7;
            f27166a = iArr;
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final void m27263a(C5448c c5448c, C5450e c5450e, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuideViewVM", "handleGuideData: " + c5448c + ", " + c5450e + ", " + z10);
        }
        if (c5450e == null) {
            c5450e = this.f27162b;
        }
        if (c5448c != null) {
            this.f27163c.mo27247s();
            this.f27163c.m27212a(c5448c.m26309c());
            this.f27163c.m27219b(c5448c.m26309c().m36588a(c5448c.m26313f().m26329i()));
            if (!C6784b.m34169g0().m34171A() && !C6929b0.m36405D().f33557r) {
                this.f27163c.m27211a(6);
                this.f27163c.m27217b(C4662R.drawable.bnav_common_progress_cycle);
                boolean z11 = C6929b0.m36405D().f33558s;
                C5586b c5586b = this.f27163c;
                if (z11) {
                    c5586b.m27236i(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_is_wait_recalc_route));
                } else {
                    c5586b.m27236i(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_is_preparing_nav));
                }
            } else if (c5450e.m26342e() && !c5450e.m26338c()) {
                this.f27163c.m27211a(6);
                this.f27163c.m27226d(true);
                boolean zM34633l = C6813d.m34556K().m34633l();
                C5586b c5586b2 = this.f27163c;
                if (zM34633l) {
                    c5586b2.m27217b(C4662R.drawable.nsdk_rg_indoor_yawing);
                    this.f27163c.m27236i(JarUtils.getResources().getString(C4662R.string.nsdk_string_indoor_nav_route_plan_yawing_text));
                } else {
                    c5586b2.m27217b(C4662R.drawable.bnav_common_progress_cycle);
                    this.f27163c.m27236i(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_nav_route_plan_yawing_text));
                }
            } else if (!c5450e.m26336b()) {
                EnumC5446a enumC5446aM26307b = c5448c.m26307b();
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGGuideViewVM", "handleGuideData curGuideStyle: " + enumC5446aM26307b);
                }
                switch (b.f27166a[enumC5446aM26307b.ordinal()]) {
                    case 1:
                        m27271e(c5448c);
                        break;
                    case 2:
                        m27267c(c5448c);
                        break;
                    case 3:
                        m27273f(c5448c);
                        break;
                    case 4:
                        m27268d(c5448c);
                        break;
                    case 5:
                        m27266b(c5448c);
                        break;
                    case 6:
                        m27262a(c5448c);
                        break;
                    case 7:
                        this.f27163c.m27223c(false);
                        break;
                }
            } else {
                m27270e();
            }
        }
        m25964a(this.f27164d, this.f27163c);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0173  */
    /* JADX INFO: renamed from: b */
    private final void m27266b(C5448c c5448c) {
        String string;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuideViewVM", "handleExitMainRoadInfo: " + c5448c.m26313f());
        }
        this.f27163c.m27211a(4);
        int iM26330j = c5448c.m26313f().m26330j();
        int iM26329i = c5448c.m26313f().m26329i();
        String strM26328h = c5448c.m26313f().m26328h();
        C5586b c5586b = this.f27163c;
        if (iM26330j == 0 || c5448c.m26313f().m26332l()) {
            iM26330j = C4662R.drawable.nsdk_drawable_rg_ic_turn_along;
        }
        c5586b.m27217b(iM26330j);
        boolean zM26331k = c5448c.m26313f().m26331k();
        String strM36412a = C6929b0.m36405D().m36412a(iM26329i);
        String strM36420b = C6929b0.m36405D().m36420b(strM36412a);
        String strM36413a = C6929b0.m36405D().m36413a(strM36412a);
        if (strM36420b != null && strM36413a != null) {
            C5586b c5586b2 = this.f27163c;
            if (zM26331k) {
                c5586b2.m27218b("现在");
                this.f27163c.m27222c("");
            } else {
                c5586b2.m27218b(strM36420b);
                this.f27163c.m27222c(strM36413a);
            }
        }
        Bundle bundleM35098a = C6848a.m35098a(c5448c.m26313f().m26322c(), c5448c.m26313f().m26324d());
        String string2 = bundleM35098a != null ? bundleM35098a.getString("id", null) : null;
        String string3 = bundleM35098a != null ? bundleM35098a.getString("name", null) : null;
        if (enumC7268i.m38120d() && C6929b0.f33536D) {
            string2 = (TextUtils.isEmpty(string2) ? "" : string2) + "--12345678912";
        }
        if (string2 != null && string2.length() != 0) {
            this.f27163c.m27228e(JarUtils.getResources().getString(C4662R.string.nsdk_string_hw_ic_code, string2));
        }
        String strM26320b = c5448c.m26313f().m26320b();
        if (!TextUtils.isEmpty(strM26320b)) {
            String strConcat = JarUtils.getResources().getString(C4662R.string.nsdk_rg_go_out) + "  " + strM26320b;
            if (enumC7268i.m38120d() && C6929b0.f33536D) {
                strConcat = strConcat.concat("--测试路名折行效果测试路名折行效果测试路名折行效果测试路名折行效果");
            }
            this.f27163c.m27225d(strConcat);
        }
        String strM36424c = C6929b0.m36405D().m36424c(strM26328h);
        C5586b c5586b3 = this.f27163c;
        if (TextUtils.isEmpty(string3)) {
            strM36424c.getClass();
            if (C19606c0.m93814G(strM36424c, "方向", false, 2, null)) {
                string = JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_destine_for);
            } else {
                string = TextUtils.equals("目的地", strM36424c) ? JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_arrive) : JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_enter);
            }
        } else {
            string = JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_destine_for);
        }
        c5586b3.m27232g(string);
        if (string3 == null || string3.length() == 0) {
            if (strM26328h == null || strM26328h.length() == 0) {
                this.f27163c.m27238j(null);
                return;
            } else {
                this.f27163c.m27238j(strM36424c);
                return;
            }
        }
        if (enumC7268i.m38120d() && C6929b0.f33536D) {
            string3 = string3 + "--测试路名折行效果测试路名折行效果测试路名折行效果测试路名折行效果";
        }
        this.f27163c.m27238j(string3 + " 方向");
    }

    /* JADX INFO: renamed from: c */
    private final void m27267c(C5448c c5448c) {
        this.f27163c.m27217b(c5448c.m26311d().m26299c());
        this.f27163c.m27211a(1);
        String strM26297b = c5448c.m26311d().m26297b();
        if (strM26297b == null || strM26297b.length() == 0) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGGuideViewVM", "handleFuzzyGuideInfo: fuzzyNextRoadName is null");
            }
            C5447b c5447bM26311d = c5448c.m26311d();
            String strM36432f = C6929b0.m36405D().m36432f();
            strM36432f.getClass();
            c5447bM26311d.m26296a(strM36432f);
        }
        String strM26297b2 = c5448c.m26311d().m26297b();
        if (strM26297b2 == null || strM26297b2.length() == 0) {
            return;
        }
        this.f27163c.m27238j(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_fuzzy_panel_text, c5448c.m26311d().m26297b()));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x012a  */
    /* JADX INFO: renamed from: d */
    private final void m27268d(C5448c c5448c) {
        boolean z10;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuideViewVM", "handleHighwayGuideInfo: " + c5448c);
        }
        this.f27163c.m27211a(5);
        this.f27163c.m27217b(C4662R.drawable.nsdk_drawable_rg_ic_turn_along);
        String strM36631j = c5448c.m26312e().m36631j();
        String strM36420b = C6929b0.m36405D().m36420b(strM36631j);
        String strM36413a = C6929b0.m36405D().m36413a(strM36631j);
        this.f27163c.m27218b(strM36420b);
        this.f27163c.m27222c(strM36413a);
        Bundle bundleM35098a = C6848a.m35098a(c5448c.m26313f().m26322c(), c5448c.m26313f().m26324d());
        String string = bundleM35098a != null ? bundleM35098a.getString("id", null) : null;
        this.f27163c.m27225d(bundleM35098a != null ? bundleM35098a.getString("name", null) : null);
        if (enumC7268i.m38120d() && C6929b0.f33536D) {
            if (TextUtils.isEmpty(string)) {
                string = "";
            }
            string = string + "--12345678912";
        }
        if (string != null && string.length() != 0) {
            this.f27163c.m27228e(JarUtils.getResources().getString(C4662R.string.nsdk_string_hw_ic_code, string));
        }
        String strM27227e = this.f27163c.m27227e();
        if (strM27227e == null || strM27227e.length() == 0) {
            this.f27163c.m27225d(c5448c.m26312e().m36613a());
        }
        this.f27163c.m27230f(c5448c.m26312e().m36613a());
        if (enumC7268i.m38120d() && C6929b0.f33536D) {
            this.f27163c.m27225d(this.f27163c.m27227e() + "--测试路名折行效果测试路名折行效果测试路名折行效果测试路名折行效果");
        }
        C5586b c5586b = this.f27163c;
        String strM27227e2 = c5586b.m27227e();
        if (strM27227e2 != null && strM27227e2.length() != 0) {
            z10 = C19606c0.m93816I(this.f27163c.m27227e(), c5448c.m26312e().m36625d(), false, 2, null);
        }
        c5586b.m27215a(z10);
        boolean zM27244p = this.f27163c.m27244p();
        C5586b c5586b2 = this.f27163c;
        if (zM27244p) {
            c5586b2.m27238j(c5448c.m26312e().m36625d());
        } else {
            c5586b2.m27232g(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_destine_for));
            this.f27163c.m27213a(JarUtils.getResources().getString(C4662R.string.bnav_string_hw_direction));
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m27271e(C5448c c5448c) {
        this.f27163c.m27217b(c5448c.m26311d().m26299c());
        this.f27163c.m27211a(2);
        String strM26300d = c5448c.m26311d().m26300d();
        if (strM26300d == null || strM26300d.length() == 0) {
            return;
        }
        this.f27163c.m27238j(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_fuzzy_panel_text, c5448c.m26311d().m26300d()));
    }

    /* JADX INFO: renamed from: f */
    private final void m27273f(C5448c c5448c) {
        this.f27163c.m27211a(3);
        this.f27163c.m27217b(C4662R.drawable.nsdk_drawable_rg_ic_turn_along);
        this.f27163c.m27232g("往");
        boolean zM26310c = c5448c.m26310c(EnumC5446a.HIGHWAY);
        C5586b c5586b = this.f27163c;
        if (zM26310c) {
            String strM36614a = c5448c.m26312e().m36614a(4);
            if (strM36614a == null) {
                strM36614a = c5448c.m26313f().m26328h();
            }
            c5586b.m27238j(strM36614a);
        } else {
            c5586b.m27238j(c5448c.m26313f().m26328h());
        }
        this.f27163c.m27213a("方向");
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.f$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m27270e() {
        this.f27163c.m27211a(7);
        this.f27163c.m27236i("当前行驶在\n\t无数据道路上");
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: c */
    public void mo25967c() {
        super.mo25967c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27265a(C5590f c5590f, C5450e c5450e) {
        c5590f.getClass();
        C5478s c5478s = c5590f.f27165e;
        c5590f.m27263a(c5478s != null ? c5478s.m26623c() : null, c5450e, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27264a(C5590f c5590f, C5448c c5448c) {
        c5590f.getClass();
        C5478s c5478s = c5590f.f27165e;
        c5590f.m27263a(c5448c, c5478s != null ? c5478s.m26633f() : null, true);
    }

    /* JADX INFO: renamed from: a */
    private final void m27262a(C5448c c5448c) {
        String string;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuideViewVM", "handleDefaultGuideInfo: " + c5448c.m26313f());
        }
        boolean z10 = false;
        this.f27163c.m27211a(0);
        this.f27163c.m27221c(c5448c.m26313f().m26327g());
        this.f27163c.m27234h(c5448c.m26313f().m26326f());
        int iM26330j = c5448c.m26313f().m26330j();
        int iM26329i = c5448c.m26313f().m26329i();
        String strM26328h = c5448c.m26313f().m26328h();
        if (strM26328h == null || strM26328h.length() == 0) {
            strM26328h = JarUtils.getResources().getString(C4662R.string.nsdk_string_navi_no_name_road);
            strM26328h.getClass();
        }
        C5586b c5586b = this.f27163c;
        if (iM26330j == 0 || c5448c.m26313f().m26332l()) {
            iM26330j = C4662R.drawable.nsdk_drawable_rg_ic_turn_along;
        }
        c5586b.m27217b(iM26330j);
        boolean zM26331k = c5448c.m26313f().m26331k();
        String strM36412a = C6929b0.m36405D().m36412a(iM26329i);
        String strM36420b = C6929b0.m36405D().m36420b(strM36412a);
        String strM36413a = C6929b0.m36405D().m36413a(strM36412a);
        if (!C6813d.m34556K().m34633l()) {
            z10 = zM26331k;
        } else if (iM26329i <= 5) {
            z10 = true;
        }
        if (strM36420b != null && strM36413a != null) {
            if (!z10) {
                this.f27163c.m27218b(strM36420b);
                this.f27163c.m27222c(strM36413a);
            } else {
                int iM26327g = c5448c.m26313f().m26327g();
                C5586b c5586b2 = this.f27163c;
                if (iM26327g == 70) {
                    c5586b2.m27218b("");
                    this.f27163c.m27222c("即将进入");
                } else {
                    c5586b2.m27218b("现在");
                    this.f27163c.m27222c("");
                }
            }
        }
        C5586b c5586b3 = this.f27163c;
        if (C15526s.m79938b("目的地", strM26328h)) {
            string = JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_arrive);
        } else {
            string = JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_enter);
        }
        c5586b3.m27232g(string);
        this.f27163c.m27238j(C6929b0.m36405D().m36424c(strM26328h));
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1063x<C5586b> m27274d() {
        return this.f27164d;
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        super.mo25966b();
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null) {
            C5478s c5478s = (C5478s) c5978bM25963a.m25968b(C5478s.class);
            this.f27165e = c5478s;
            if (c5478s != null) {
                this.f27164d.addSource(c5478s.m26627d(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.routeguide.k
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5590f.m27264a(this.f27178a, (C5448c) obj);
                    }
                });
                this.f27164d.addSource(c5478s.m26635g(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.routeguide.l
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5590f.m27265a(this.f27179a, (C5450e) obj);
                    }
                });
            }
        }
    }
}
