package com.baidu.navisdk.pronavi.data.p138vm.routeguide.floatview;

import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.guide.C5448c;
import com.baidu.navisdk.pronavi.data.guide.C5450e;
import com.baidu.navisdk.pronavi.data.guide.EnumC5446a;
import com.baidu.navisdk.pronavi.data.model.C5478s;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5586b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.floatview.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5591a extends C5429d {

    /* JADX INFO: renamed from: b */
    private final C5450e f27167b = new C5450e();

    /* JADX INFO: renamed from: c */
    private final C5586b f27168c = new C5586b();

    /* JADX INFO: renamed from: d */
    private final C4749c<C5586b> f27169d = new C4749c<>();

    /* JADX INFO: renamed from: e */
    private C5478s f27170e;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.floatview.a$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f27171a;

        static {
            int[] iArr = new int[EnumC5446a.values().length];
            iArr[EnumC5446a.VDR_FUZZY.ordinal()] = 1;
            iArr[EnumC5446a.FUZZY.ordinal()] = 2;
            iArr[EnumC5446a.VDR_LOW_PRECISION.ordinal()] = 3;
            iArr[EnumC5446a.HIGHWAY.ordinal()] = 4;
            iArr[EnumC5446a.EXIT_MAIN_ROAD.ordinal()] = 5;
            iArr[EnumC5446a.NORMAL.ordinal()] = 6;
            iArr[EnumC5446a.HIDE_GUIDE.ordinal()] = 7;
            f27171a = iArr;
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final void m27276a(C5448c c5448c, C5450e c5450e, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFloatViewRouteGuideVM", "handleGuideData: " + c5448c + ", " + c5450e + ", " + z10);
        }
        if (c5450e == null) {
            c5450e = this.f27167b;
        }
        if (c5448c != null) {
            this.f27168c.mo27247s();
            if (!C6784b.m34169g0().m34171A() && !C6929b0.m36405D().f33557r) {
                this.f27168c.m27211a(6);
                this.f27168c.m27217b(C4662R.drawable.bnav_common_progress_cycle);
                boolean z11 = C6929b0.m36405D().f33558s;
                C5586b c5586b = this.f27168c;
                if (z11) {
                    c5586b.m27236i(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_is_wait_recalc_route));
                } else {
                    c5586b.m27236i(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_is_preparing_nav));
                }
            } else if (c5450e.m26342e() && !c5450e.m26338c()) {
                this.f27168c.m27211a(6);
                this.f27168c.m27226d(true);
                this.f27168c.m27217b(C4662R.drawable.bnav_common_progress_cycle);
                this.f27168c.m27236i(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_nav_route_plan_yawing_text));
            } else if (!c5450e.m26336b()) {
                EnumC5446a enumC5446aM26307b = c5448c.m26307b();
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGFloatViewRouteGuideVM", "handleGuideData curGuideStyle: " + enumC5446aM26307b);
                }
                switch (b.f27171a[enumC5446aM26307b.ordinal()]) {
                    case 1:
                        m27284e(c5448c);
                        break;
                    case 2:
                        m27280c(c5448c);
                        break;
                    case 3:
                        m27286f(c5448c);
                        break;
                    case 4:
                        m27281d(c5448c);
                        break;
                    case 5:
                        m27279b(c5448c);
                        break;
                    case 6:
                        m27275a(c5448c);
                        break;
                    case 7:
                        this.f27168c.m27223c(false);
                        break;
                }
            } else {
                m27283e();
            }
        }
        m25964a(this.f27169d, this.f27168c);
    }

    /* JADX INFO: renamed from: b */
    private final void m27279b(C5448c c5448c) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFloatViewRouteGuideVM", "handleExitMainRoadInfo: " + c5448c.m26313f());
        }
        this.f27168c.m27211a(4);
        int iM26330j = c5448c.m26313f().m26330j();
        int iM26329i = c5448c.m26313f().m26329i();
        String strM26328h = c5448c.m26313f().m26328h();
        if (strM26328h == null || strM26328h.length() == 0) {
            strM26328h = JarUtils.getResources().getString(C4662R.string.nsdk_string_navi_no_name_road);
            strM26328h.getClass();
        }
        C5586b c5586b = this.f27168c;
        if (iM26330j == 0 || c5448c.m26313f().m26332l()) {
            iM26330j = C4662R.drawable.nsdk_drawable_rg_ic_turn_along;
        }
        c5586b.m27217b(iM26330j);
        boolean zM26331k = c5448c.m26313f().m26331k();
        String strM36412a = C6929b0.m36405D().m36412a(iM26329i);
        String strM36420b = C6929b0.m36405D().m36420b(strM36412a);
        String strM36413a = C6929b0.m36405D().m36413a(strM36412a);
        if (strM36420b != null && strM36413a != null) {
            C5586b c5586b2 = this.f27168c;
            if (zM26331k) {
                c5586b2.m27218b("现在");
                this.f27168c.m27222c("");
            } else {
                c5586b2.m27218b(strM36420b);
                this.f27168c.m27222c(strM36413a.concat("后"));
            }
        }
        this.f27168c.m27238j(C6929b0.m36405D().m36424c(strM26328h));
    }

    /* JADX INFO: renamed from: c */
    private final void m27280c(C5448c c5448c) {
        this.f27168c.m27217b(c5448c.m26311d().m26299c());
        this.f27168c.m27211a(1);
        String strM26297b = c5448c.m26311d().m26297b();
        if (strM26297b == null || strM26297b.length() == 0) {
            return;
        }
        this.f27168c.m27238j(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_fuzzy_panel_text, c5448c.m26311d().m26297b()));
    }

    /* JADX INFO: renamed from: d */
    private final void m27281d(C5448c c5448c) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFloatViewRouteGuideVM", "handleHighwayGuideInfo: " + c5448c);
        }
        this.f27168c.m27211a(5);
        this.f27168c.m27217b(C4662R.drawable.nsdk_drawable_rg_ic_turn_along);
        String strM36631j = c5448c.m26312e().m36631j();
        String strM36420b = C6929b0.m36405D().m36420b(strM36631j);
        String strM36413a = C6929b0.m36405D().m36413a(strM36631j);
        this.f27168c.m27218b(strM36420b);
        this.f27168c.m27222c(strM36413a);
        this.f27168c.m27230f(c5448c.m26312e().m36613a());
        C5586b c5586b = this.f27168c;
        String strM27233h = c5586b.m27233h();
        c5586b.m27215a(strM27233h == null || strM27233h.length() == 0);
        boolean zM27244p = this.f27168c.m27244p();
        C5586b c5586b2 = this.f27168c;
        if (zM27244p) {
            c5586b2.m27238j(c5448c.m26312e().m36625d());
            return;
        }
        c5586b2.m27238j(c5586b2.m27233h());
        this.f27168c.m27222c(strM36413a + (char) 21518);
    }

    /* JADX INFO: renamed from: e */
    private final void m27284e(C5448c c5448c) {
        this.f27168c.m27217b(c5448c.m26311d().m26299c());
        this.f27168c.m27211a(2);
        String strM26300d = c5448c.m26311d().m26300d();
        if (strM26300d == null || strM26300d.length() == 0) {
            return;
        }
        this.f27168c.m27238j(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_fuzzy_panel_text, c5448c.m26311d().m26300d()));
    }

    /* JADX INFO: renamed from: f */
    private final void m27286f(C5448c c5448c) {
        this.f27168c.m27211a(3);
        this.f27168c.m27217b(C4662R.drawable.nsdk_drawable_rg_ic_turn_along);
        this.f27168c.m27232g("往");
        boolean zM26310c = c5448c.m26310c(EnumC5446a.HIGHWAY);
        C5586b c5586b = this.f27168c;
        if (!zM26310c) {
            c5586b.m27238j(c5448c.m26313f().m26328h());
            return;
        }
        String strM36614a = c5448c.m26312e().m36614a(4);
        if (strM36614a == null) {
            strM36614a = c5448c.m26313f().m26328h();
        }
        c5586b.m27238j(strM36614a);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.floatview.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m27283e() {
        this.f27168c.m27211a(7);
        this.f27168c.m27214a("当前行驶在", "无数据道路上");
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: c */
    public void mo25967c() {
        super.mo25967c();
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1063x<C5586b> m27287d() {
        return this.f27169d;
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        super.mo25966b();
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null) {
            C5478s c5478s = (C5478s) c5978bM25963a.m25968b(C5478s.class);
            this.f27170e = c5478s;
            if (c5478s != null) {
                this.f27169d.addSource(c5478s.m26627d(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.routeguide.floatview.b
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5591a.m27277a(this.f27172a, (C5448c) obj);
                    }
                });
                this.f27169d.addSource(c5478s.m26635g(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.routeguide.floatview.c
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5591a.m27278a(this.f27173a, (C5450e) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27278a(C5591a c5591a, C5450e c5450e) {
        c5591a.getClass();
        C5478s c5478s = c5591a.f27170e;
        c5591a.m27276a(c5478s != null ? c5478s.m26623c() : null, c5450e, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27277a(C5591a c5591a, C5448c c5448c) {
        c5591a.getClass();
        C5478s c5478s = c5591a.f27170e;
        c5591a.m27276a(c5448c, c5478s != null ? c5478s.m26633f() : null, true);
    }

    /* JADX INFO: renamed from: a */
    private final void m27275a(C5448c c5448c) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGFloatViewRouteGuideVM", "handleDefaultGuideInfo: " + c5448c.m26313f());
        }
        this.f27168c.m27211a(0);
        int iM26330j = c5448c.m26313f().m26330j();
        int iM26329i = c5448c.m26313f().m26329i();
        String strM26328h = c5448c.m26313f().m26328h();
        if (strM26328h == null || strM26328h.length() == 0) {
            strM26328h = JarUtils.getResources().getString(C4662R.string.nsdk_string_navi_no_name_road);
            strM26328h.getClass();
        }
        boolean zM26331k = c5448c.m26313f().m26331k();
        String strM36412a = C6929b0.m36405D().m36412a(iM26329i);
        String strM36420b = C6929b0.m36405D().m36420b(strM36412a);
        String strM36413a = C6929b0.m36405D().m36413a(strM36412a);
        C5586b c5586b = this.f27168c;
        if (iM26330j == 0 || c5448c.m26313f().m26332l()) {
            this.f27168c.m27215a(true);
            iM26330j = C4662R.drawable.nsdk_drawable_rg_ic_turn_along;
        }
        c5586b.m27217b(iM26330j);
        this.f27168c.m27238j(C6929b0.m36405D().m36424c(strM26328h));
        if (strM36420b == null || strM36413a == null) {
            return;
        }
        C5586b c5586b2 = this.f27168c;
        if (!zM26331k) {
            c5586b2.m27218b(strM36420b);
            boolean zM27244p = this.f27168c.m27244p();
            C5586b c5586b3 = this.f27168c;
            if (!zM27244p) {
                c5586b3.m27222c(strM36413a.concat("后"));
                return;
            } else {
                c5586b3.m27222c(strM36413a);
                return;
            }
        }
        c5586b2.m27218b("现在");
        this.f27168c.m27222c("");
    }
}
