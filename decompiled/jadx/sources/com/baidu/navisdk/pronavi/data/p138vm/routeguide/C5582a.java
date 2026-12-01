package com.baidu.navisdk.pronavi.data.p138vm.routeguide;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.holder.C6848a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.guide.C5448c;
import com.baidu.navisdk.pronavi.data.guide.C5450e;
import com.baidu.navisdk.pronavi.data.guide.EnumC5446a;
import com.baidu.navisdk.pronavi.data.model.C5478s;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5585a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p687vo.C19606c0;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5582a extends C5429d {

    /* JADX INFO: renamed from: e */
    private C5478s f27117e;

    /* JADX INFO: renamed from: f */
    private float f27118f;

    /* JADX INFO: renamed from: b */
    private final C5450e f27114b = new C5450e();

    /* JADX INFO: renamed from: c */
    private final C5585a f27115c = new C5585a();

    /* JADX INFO: renamed from: d */
    private final C4749c<C5585a> f27116d = new C4749c<>();

    /* JADX INFO: renamed from: g */
    private final InterfaceC20227i f27119g = C20228j.m95603a(c.f27121a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.a$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f27120a;

        static {
            int[] iArr = new int[EnumC5446a.values().length];
            iArr[EnumC5446a.VDR_FUZZY.ordinal()] = 1;
            iArr[EnumC5446a.FUZZY.ordinal()] = 2;
            iArr[EnumC5446a.VDR_LOW_PRECISION.ordinal()] = 3;
            iArr[EnumC5446a.HIGHWAY.ordinal()] = 4;
            iArr[EnumC5446a.EXIT_MAIN_ROAD.ordinal()] = 5;
            iArr[EnumC5446a.NORMAL.ordinal()] = 6;
            iArr[EnumC5446a.HIDE_GUIDE.ordinal()] = 7;
            f27120a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.a$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4749c<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final c f27121a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Boolean> invoke() {
            return new C4749c<>();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final void m27171a(C5448c c5448c) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanel3DViewVM", "handleDefaultGuideInfo: " + c5448c.m26313f());
        }
        boolean z10 = false;
        this.f27115c.m27207d(0);
        this.f27115c.m27221c(c5448c.m26313f().m26327g());
        this.f27115c.m27234h(c5448c.m26313f().m26326f());
        int iM26330j = c5448c.m26313f().m26330j();
        int iM26329i = c5448c.m26313f().m26329i();
        String strM26328h = c5448c.m26313f().m26328h();
        if (strM26328h.length() == 0) {
            strM26328h = JarUtils.getResources().getString(C4662R.string.nsdk_string_navi_no_name_road);
            strM26328h.getClass();
        }
        C5585a c5585a = this.f27115c;
        if (iM26330j == 0 || c5448c.m26313f().m26332l()) {
            iM26330j = C4662R.drawable.nsdk_drawable_rg_ic_turn_along;
        }
        c5585a.m27217b(iM26330j);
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
            if (z10) {
                int iM26327g = c5448c.m26313f().m26327g();
                C5585a c5585a2 = this.f27115c;
                if (iM26327g == 70) {
                    c5585a2.m27218b("");
                    C5585a c5585a3 = this.f27115c;
                    if (C15526s.m79938b("目的地", strM26328h)) {
                        strM36413a = "即将进入";
                    }
                    c5585a3.m27222c(strM36413a);
                } else {
                    c5585a2.m27218b("现在");
                    this.f27115c.m27222c("");
                }
            } else {
                this.f27115c.m27218b(strM36420b);
                this.f27115c.m27222c(strM36413a);
            }
        }
        this.f27115c.m27232g(C15526s.m79938b("目的地", strM26328h) ? JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_arrive) : JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_enter));
        this.f27115c.m27238j(C6929b0.m36405D().m36424c(strM26328h));
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0155  */
    /* JADX INFO: renamed from: b */
    private final void m27175b(C5448c c5448c) {
        String string;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanel3DViewVM", "handleExitMainRoadInfo: " + c5448c.m26313f());
        }
        this.f27115c.m27207d(1);
        int iM26330j = c5448c.m26313f().m26330j();
        int iM26329i = c5448c.m26313f().m26329i();
        String strM26328h = c5448c.m26313f().m26328h();
        if (this.f27118f == LlmConfig.TEMPERATURE_MIN) {
            this.f27118f = iM26329i;
        }
        C5585a c5585a = this.f27115c;
        float f10 = this.f27118f;
        c5585a.m27206a((f10 - iM26329i) / f10);
        C5585a c5585a2 = this.f27115c;
        if (iM26330j == 0 || c5448c.m26313f().m26332l()) {
            iM26330j = C4662R.drawable.nsdk_drawable_rg_ic_turn_along;
        }
        c5585a2.m27217b(iM26330j);
        boolean zM26331k = c5448c.m26313f().m26331k();
        String strM36412a = C6929b0.m36405D().m36412a(iM26329i);
        String strM36420b = C6929b0.m36405D().m36420b(strM36412a);
        String strM36413a = C6929b0.m36405D().m36413a(strM36412a);
        if (strM36420b != null && strM36413a != null) {
            C5585a c5585a3 = this.f27115c;
            if (zM26331k) {
                c5585a3.m27218b("现在");
                this.f27115c.m27222c("");
            } else {
                c5585a3.m27218b(strM36420b);
                this.f27115c.m27222c(strM36413a);
            }
        }
        Bundle bundleM35098a = C6848a.m35098a(c5448c.m26313f().m26322c(), c5448c.m26313f().m26324d());
        String string2 = bundleM35098a != null ? bundleM35098a.getString("id", null) : null;
        String string3 = bundleM35098a != null ? bundleM35098a.getString("name", null) : null;
        if (string2 != null && string2.length() != 0) {
            this.f27115c.m27228e(JarUtils.getResources().getString(C4662R.string.nsdk_string_hw_ic_code, string2));
        }
        String strM26320b = c5448c.m26313f().m26320b();
        if (!TextUtils.isEmpty(strM26320b)) {
            this.f27115c.m27225d(JarUtils.getResources().getString(C4662R.string.nsdk_rg_go_out) + "  " + strM26320b);
        }
        String strM36424c = C6929b0.m36405D().m36424c(strM26328h);
        C5585a c5585a4 = this.f27115c;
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
        c5585a4.m27232g(string);
        if (string3 != null && string3.length() != 0) {
            this.f27115c.m27238j(String.valueOf(string3));
            return;
        }
        int length = strM26328h.length();
        C5585a c5585a5 = this.f27115c;
        if (length > 0) {
            c5585a5.m27238j(strM36424c);
        } else {
            c5585a5.m27238j(null);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m27176c(C5448c c5448c) {
        this.f27115c.m27217b(c5448c.m26311d().m26299c());
        this.f27115c.m27207d(2);
        if (c5448c.m26311d().m26297b().length() > 0) {
            this.f27115c.m27238j(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_fuzzy_panel_text, c5448c.m26311d().m26297b()));
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m27177d(C5448c c5448c) {
        this.f27115c.m27207d(0);
        this.f27115c.m27217b(C4662R.drawable.nsdk_drawable_rg_ic_turn_along);
        String strM36631j = c5448c.m26312e().m36631j();
        String strM36420b = C6929b0.m36405D().m36420b(strM36631j);
        String strM36413a = C6929b0.m36405D().m36413a(strM36631j);
        this.f27115c.m27218b(strM36420b);
        this.f27115c.m27222c(strM36413a);
        Bundle bundleM35098a = C6848a.m35098a(c5448c.m26313f().m26322c(), c5448c.m26313f().m26324d());
        String string = bundleM35098a != null ? bundleM35098a.getString("id", null) : null;
        this.f27115c.m27225d(bundleM35098a != null ? bundleM35098a.getString("name", null) : null);
        if (string != null && string.length() != 0) {
            this.f27115c.m27228e(JarUtils.getResources().getString(C4662R.string.nsdk_string_hw_ic_code, string));
        }
        String strM27227e = this.f27115c.m27227e();
        if (strM27227e == null || strM27227e.length() == 0) {
            this.f27115c.m27225d(c5448c.m26312e().m36613a());
        }
        C5585a c5585a = this.f27115c;
        String strM27227e2 = c5585a.m27227e();
        c5585a.m27215a(strM27227e2 == null || strM27227e2.length() == 0 || C19606c0.m93816I(this.f27115c.m27227e(), c5448c.m26312e().m36625d(), false, 2, null));
        boolean zM27244p = this.f27115c.m27244p();
        C5585a c5585a2 = this.f27115c;
        if (zM27244p) {
            c5585a2.m27238j(c5448c.m26312e().m36625d());
        } else {
            c5585a2.m27232g(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_destine_for));
            this.f27115c.m27213a(JarUtils.getResources().getString(C4662R.string.bnav_string_hw_direction));
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m27180e(C5448c c5448c) {
        this.f27115c.m27217b(c5448c.m26311d().m26299c());
        this.f27115c.m27207d(2);
        if (c5448c.m26311d().m26300d().length() > 0) {
            this.f27115c.m27238j(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_fuzzy_panel_text, c5448c.m26311d().m26300d()));
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m27183f(C5448c c5448c) {
        this.f27115c.m27207d(2);
        this.f27115c.m27217b(C4662R.drawable.nsdk_drawable_rg_ic_turn_along);
        this.f27115c.m27232g("往");
        boolean zM26310c = c5448c.m26310c(EnumC5446a.HIGHWAY);
        C5585a c5585a = this.f27115c;
        if (zM26310c) {
            String strM36614a = c5448c.m26312e().m36614a(4);
            if (strM36614a == null) {
                strM36614a = c5448c.m26313f().m26328h();
            }
            c5585a.m27238j(strM36614a);
        } else {
            c5585a.m27238j(c5448c.m26313f().m26328h());
        }
        this.f27115c.m27213a("方向");
        this.f27115c.m27238j(this.f27115c.m27235i() + this.f27115c.m27241m() + this.f27115c.m27216b());
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m27179e() {
        this.f27115c.m27207d(2);
        this.f27115c.m27236i("行驶在无数据道路上");
    }

    /* JADX INFO: renamed from: f */
    private final C4749c<Boolean> m27182f() {
        return (C4749c) this.f27119g.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final C1065y<C5585a> m27185d() {
        return this.f27116d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27174a(C5582a c5582a, C5450e c5450e) {
        c5582a.getClass();
        C5478s c5478s = c5582a.f27117e;
        c5582a.m27172a(c5478s != null ? c5478s.m26623c() : null, c5450e);
    }

    /* JADX INFO: renamed from: a */
    private final void m27172a(C5448c c5448c, C5450e c5450e) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanel3DViewVM", "handleGuideData: " + c5448c + ", " + c5450e);
        }
        if (c5450e == null) {
            c5450e = this.f27114b;
        }
        if (c5448c != null) {
            this.f27115c.mo27247s();
            if (!C6784b.m34169g0().m34171A() && !C6929b0.m36405D().f33557r) {
                this.f27115c.m27207d(2);
                boolean z10 = C6929b0.m36405D().f33558s;
                C5585a c5585a = this.f27115c;
                if (z10) {
                    c5585a.m27236i(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_is_wait_recalc_route));
                } else {
                    c5585a.m27236i(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_is_preparing_nav));
                }
            } else if (c5450e.m26342e() && !c5450e.m26338c()) {
                this.f27115c.m27207d(2);
                this.f27115c.m27226d(true);
                boolean zM34633l = C6813d.m34556K().m34633l();
                C5585a c5585a2 = this.f27115c;
                if (zM34633l) {
                    c5585a2.m27236i(JarUtils.getResources().getString(C4662R.string.nsdk_string_indoor_nav_route_plan_yawing_text));
                } else {
                    c5585a2.m27236i(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_nav_route_plan_yawing_text));
                }
            } else if (c5450e.m26336b()) {
                m27179e();
            } else {
                if (c5448c.m26307b() != EnumC5446a.EXIT_MAIN_ROAD) {
                    this.f27118f = LlmConfig.TEMPERATURE_MIN;
                    this.f27115c.m27206a(LlmConfig.TEMPERATURE_MIN);
                }
                switch (b.f27120a[c5448c.m26307b().ordinal()]) {
                    case 1:
                        m27180e(c5448c);
                        break;
                    case 2:
                        m27176c(c5448c);
                        break;
                    case 3:
                        m27183f(c5448c);
                        break;
                    case 4:
                        m27177d(c5448c);
                        break;
                    case 5:
                        m27175b(c5448c);
                        break;
                    case 6:
                        m27171a(c5448c);
                        break;
                    case 7:
                        this.f27115c.m27223c(false);
                        break;
                }
            }
        }
        m25964a(this.f27116d, this.f27115c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27173a(C5582a c5582a, C5448c c5448c) {
        c5582a.getClass();
        C5478s c5478s = c5582a.f27117e;
        c5582a.m27172a(c5448c, c5478s != null ? c5478s.m26633f() : null);
    }

    /* JADX INFO: renamed from: a */
    public final void m27184a(boolean z10) {
        m27182f().setValue(Boolean.valueOf(z10));
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        super.mo25966b();
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null) {
            C5478s c5478s = (C5478s) c5978bM25963a.m25968b(C5478s.class);
            this.f27117e = c5478s;
            if (c5478s != null) {
                this.f27116d.addSource(c5478s.m26627d(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.routeguide.g
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5582a.m27173a(this.f27174a, (C5448c) obj);
                    }
                });
                this.f27116d.addSource(c5478s.m26635g(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.routeguide.h
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5582a.m27174a(this.f27175a, (C5450e) obj);
                    }
                });
            }
        }
    }
}
