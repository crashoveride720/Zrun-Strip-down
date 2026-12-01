package com.baidu.navisdk.ugc.external;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.InterfaceC4737s;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.ugc.C6464b;
import com.baidu.navisdk.ugc.C6465c;
import com.baidu.navisdk.ugc.https.C6520e;
import com.baidu.navisdk.ugc.https.InterfaceC6514b;
import com.baidu.navisdk.ugc.replenishdetails.C6553f;
import com.baidu.navisdk.ugc.replenishdetails.InterfaceC6551d;
import com.baidu.navisdk.ugc.report.data.datarepository.C6563e;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.ugc.report.p158ui.UgcReportPanelLayout;
import com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6580d;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.utils.C7431a;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.external.d */
/* JADX INFO: loaded from: classes2.dex */
public class C6510d implements InterfaceC6551d, C6465c.b {

    /* JADX INFO: renamed from: n */
    public static boolean f30575n = false;

    /* JADX INFO: renamed from: a */
    private Context f30576a;

    /* JADX INFO: renamed from: b */
    private ViewGroup f30577b;

    /* JADX INFO: renamed from: f */
    private InterfaceC4737s f30581f;

    /* JADX INFO: renamed from: g */
    private final C6464b.b f30582g;

    /* JADX INFO: renamed from: h */
    private final int f30583h;

    /* JADX INFO: renamed from: j */
    private C6465c f30585j;

    /* JADX INFO: renamed from: l */
    protected UgcReportPanelLayout f30587l;

    /* JADX INFO: renamed from: m */
    protected int f30588m;

    /* JADX INFO: renamed from: c */
    private boolean f30578c = false;

    /* JADX INFO: renamed from: d */
    private View f30579d = null;

    /* JADX INFO: renamed from: e */
    protected ViewGroup f30580e = null;

    /* JADX INFO: renamed from: i */
    private boolean f30584i = true;

    /* JADX INFO: renamed from: k */
    private boolean f30586k = true;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.external.d$a */
    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ViewGroup viewGroup = C6510d.this.f30580e;
            if (viewGroup != null) {
                viewGroup.clearAnimation();
            }
            C6510d.this.m32345r();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.external.d$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6510d.this.f30582g != null) {
                C6510d.this.f30582g.mo31529a(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.external.d$c */
    public class c implements InterfaceC6514b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C6569a f30591a;

        public c(C6569a c6569a) {
            this.f30591a = c6569a;
        }

        @Override // com.baidu.navisdk.ugc.https.InterfaceC6514b
        /* JADX INFO: renamed from: a */
        public void mo32348a(String str, boolean z10) {
            if (C6553f.m32663s().m32675c(str)) {
                C6553f.m32663s().m32677d(null);
                if (z10) {
                    C6553f.m32663s().m32672b(str);
                }
                if (C6510d.this.f30581f == null || !C6510d.f30575n) {
                    return;
                }
                C6510d.this.f30581f.mo21363a(str, this.f30591a, z10);
            }
        }
    }

    public C6510d(Activity activity, ViewGroup viewGroup, C6464b.b bVar, int i10, int i11, C6563e c6563e, C6563e c6563e2, InterfaceC6580d interfaceC6580d) {
        this.f30588m = 1;
        this.f30576a = activity;
        this.f30577b = viewGroup;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_UgcReport", "BNUgcNavReportMenuView: " + viewGroup + ", mComeFrom: " + i11);
        }
        this.f30582g = bVar;
        this.f30583h = i11;
        this.f30588m = i10;
        m32318v();
        m32315a(activity, i10, i11, c6563e, c6563e2, interfaceC6580d);
        m32332e(C7080b.m37800b());
    }

    /* JADX INFO: renamed from: u */
    private void m32317u() {
        C6465c c6465c = new C6465c(this);
        this.f30585j = c6465c;
        c6465c.m31541a(this.f30583h);
    }

    /* JADX INFO: renamed from: v */
    private void m32318v() {
        if (this.f30577b == null) {
            return;
        }
        C6464b.b bVar = this.f30582g;
        UgcReportPanelLayout ugcReportPanelLayout = (UgcReportPanelLayout) this.f30577b.findViewById(bVar != null ? bVar.mo31527a() : 0);
        this.f30587l = ugcReportPanelLayout;
        this.f30579d = ugcReportPanelLayout;
        ViewGroup viewGroup = (ViewGroup) this.f30577b.findViewById(C4662R.id.bnav_rg_ugc_menu_container);
        this.f30580e = viewGroup;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "initMenuView: " + this.f30580e);
        }
        View view = this.f30579d;
        if (view != null) {
            view.setOnClickListener(new b());
        }
    }

    /* JADX INFO: renamed from: w */
    private boolean m32319w() {
        return this.f30583h == 4;
    }

    @Override // com.baidu.navisdk.ugc.replenishdetails.InterfaceC6551d
    /* JADX INFO: renamed from: a */
    public void mo32323a(String str, C6569a c6569a, int i10) {
        if (TextUtils.isEmpty(str)) {
            InterfaceC4737s interfaceC4737s = this.f30581f;
            if (interfaceC4737s == null || !f30575n) {
                return;
            }
            interfaceC4737s.mo21363a(str, (Object) c6569a, true);
            return;
        }
        if (!str.equals(C6553f.m32663s().m32671b())) {
            C6553f.m32663s().m32677d(str);
            C6520e.m32397a(str, new c(c6569a), i10);
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "asyncQueryEventIsOffline: " + str + ", verifing event: " + C6553f.m32663s().m32671b());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m32326b(boolean z10) {
        C6465c c6465c = this.f30585j;
        if (c6465c != null) {
            c6465c.m31540a();
            this.f30585j = null;
        }
        if (this.f30581f != null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNUgcNavReportMenuView", "mUgcReport.onDestroy()");
            }
            this.f30581f.onDestroy();
            this.f30581f = null;
        }
        this.f30584i = z10;
        m32337j();
        m32336i();
    }

    /* JADX INFO: renamed from: c */
    public void m32328c(boolean z10) {
        if (this.f30580e != null) {
            this.f30581f.mo21364a(z10, C6553f.m32663s().m32674c(), C6553f.m32663s().m32683j());
            return;
        }
        C6464b.b bVar = this.f30582g;
        if (bVar != null) {
            bVar.mo31529a(false);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m32330d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("UgcModule_UgcReport", "showUgcEventItemsPanel: " + this.f30580e + ", isNeedDynamicEventCloudConfig:" + z10);
        }
        if (this.f30580e != null) {
            if (z10) {
                m32317u();
            }
            this.f30581f.mo21361a(this);
            this.f30581f.mo21366n();
            return;
        }
        C6464b.b bVar = this.f30582g;
        if (bVar != null) {
            bVar.mo31529a(false);
        }
    }

    @Override // com.baidu.navisdk.ugc.replenishdetails.InterfaceC6551d
    /* JADX INFO: renamed from: e */
    public int mo32331e() {
        return C6553f.m32663s().m32676d();
    }

    @Override // com.baidu.navisdk.ugc.replenishdetails.InterfaceC6551d
    /* JADX INFO: renamed from: f */
    public boolean mo32333f() {
        return m32341n() && C6553f.m32663s().m32687n();
    }

    @Override // com.baidu.navisdk.ugc.replenishdetails.InterfaceC6551d
    /* JADX INFO: renamed from: g */
    public boolean mo32334g() {
        return m32341n() && C6553f.m32663s().m32688o();
    }

    @Override // com.baidu.navisdk.ugc.replenishdetails.InterfaceC6551d
    /* JADX INFO: renamed from: h */
    public int mo32335h() {
        return C6553f.m32663s().m32679f();
    }

    /* JADX INFO: renamed from: i */
    public void m32336i() {
        this.f30576a = null;
    }

    /* JADX INFO: renamed from: j */
    public void m32337j() {
        this.f30586k = true;
        this.f30578c = false;
        if (this.f30579d != null && !m32319w()) {
            this.f30579d.setBackgroundColor(0);
        }
        View view = this.f30579d;
        if (view != null) {
            view.setOnClickListener(null);
        }
        if (!this.f30584i || this.f30580e == null) {
            m32345r();
            return;
        }
        Animation animationM39143a = C7431a.m39143a(C7431a.b.ANIM_DOWN_OUT, 0L, 300L);
        animationM39143a.setFillAfter(true);
        animationM39143a.setAnimationListener(new a());
        ViewGroup viewGroup = this.f30580e;
        if (viewGroup != null) {
            viewGroup.startAnimation(animationM39143a);
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean m32338k() {
        InterfaceC4737s interfaceC4737s = this.f30581f;
        return interfaceC4737s != null && interfaceC4737s.mo21365d0();
    }

    /* JADX INFO: renamed from: l */
    public boolean m32339l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public boolean m32340m() {
        return this.f30588m != 2;
    }

    /* JADX INFO: renamed from: n */
    public boolean m32341n() {
        return true;
    }

    /* JADX INFO: renamed from: o */
    public boolean m32342o() {
        return this.f30578c;
    }

    /* JADX INFO: renamed from: p */
    public boolean m32343p() {
        C6464b.b bVar;
        InterfaceC4737s interfaceC4737s = this.f30581f;
        if (interfaceC4737s == null || interfaceC4737s.mo21358p0() || (bVar = this.f30582g) == null) {
            return false;
        }
        bVar.mo31529a(true);
        return true;
    }

    /* JADX INFO: renamed from: q */
    public void m32344q() {
        m32326b(true);
    }

    /* JADX INFO: renamed from: r */
    public void m32345r() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "BNUgcNavReportMenuView onHide isViewShow:" + f30575n);
        }
        f30575n = false;
        View view = this.f30579d;
        if (view != null) {
            view.setVisibility(8);
            this.f30579d = null;
        }
        ViewGroup viewGroup = this.f30580e;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
            this.f30580e.removeAllViews();
            this.f30580e = null;
        }
        this.f30587l = null;
        this.f30584i = true;
    }

    /* JADX INFO: renamed from: s */
    public boolean mo32346s() {
        if (!m32342o()) {
            this.f30586k = C4338e.m19198E().m19258s();
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "BNUgcNavReportMenuView show isViewShow:" + f30575n);
        }
        this.f30578c = true;
        f30575n = true;
        if (this.f30579d != null) {
            if (!m32319w()) {
                this.f30579d.setBackgroundColor(C7080b.m37796b(C4662R.color.nsdk_ugc_menu_background));
            }
            this.f30579d.setVisibility(0);
        }
        if (this.f30580e != null) {
            this.f30580e.startAnimation(C7431a.m39143a(C7431a.b.ANIM_DOWN_IN, 0L, 300L));
            this.f30580e.setVisibility(0);
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public void m32347t() {
        if (this.f30580e != null) {
            this.f30581f.mo21362a(C6553f.m32663s().m32674c(), C6553f.m32663s().m32676d(), C6553f.m32663s().m32685l(), C6553f.m32663s().m32684k(), C6553f.m32663s().m32680g());
            return;
        }
        C6464b.b bVar = this.f30582g;
        if (bVar != null) {
            bVar.mo31529a(false);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m32332e(boolean z10) {
    }

    @Override // com.baidu.navisdk.ugc.replenishdetails.InterfaceC6551d
    /* JADX INFO: renamed from: c */
    public String mo32327c() {
        return C6553f.m32663s().m32678e();
    }

    @Override // com.baidu.navisdk.ugc.replenishdetails.InterfaceC6551d
    /* JADX INFO: renamed from: b */
    public String mo32325b() {
        return C6553f.m32663s().m32674c();
    }

    @Override // com.baidu.navisdk.ugc.replenishdetails.InterfaceC6551d
    /* JADX INFO: renamed from: d */
    public String mo32329d() {
        return C6553f.m32663s().m32680g();
    }

    /* JADX INFO: renamed from: a */
    private void m32315a(Activity activity, int i10, int i11, C6563e c6563e, C6563e c6563e2, InterfaceC6580d interfaceC6580d) {
        this.f30581f = new C6464b(activity, this.f30582g, i10, i11, this.f30580e, c6563e, m32339l(), c6563e2, interfaceC6580d);
    }

    @Override // com.baidu.navisdk.ugc.C6465c.b
    /* JADX INFO: renamed from: a */
    public void mo31542a(boolean z10) {
        InterfaceC4737s interfaceC4737s = this.f30581f;
        if (interfaceC4737s != null) {
            interfaceC4737s.mo21359M();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32321a(int i10, int i11, Intent intent) {
        InterfaceC4737s interfaceC4737s = this.f30581f;
        if (interfaceC4737s != null) {
            interfaceC4737s.onActivityResult(i10, i11, intent);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m32324a(int i10) {
        InterfaceC4737s interfaceC4737s = this.f30581f;
        return interfaceC4737s != null && interfaceC4737s.mo21357a(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m32322a(ViewGroup viewGroup, int i10) {
        this.f30577b = viewGroup;
        this.f30588m = i10;
        if (viewGroup == null || this.f30581f == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_UgcReport", "BNUgcNavReportMenuView orientationChanged isViewShow:" + f30575n);
        }
        m32318v();
        InterfaceC4737s interfaceC4737s = this.f30581f;
        if (interfaceC4737s != null) {
            interfaceC4737s.mo21360a((Activity) this.f30576a, i10, this.f30580e);
        }
    }

    @Override // com.baidu.navisdk.ugc.replenishdetails.InterfaceC6551d
    /* JADX INFO: renamed from: a */
    public C6569a mo32320a() {
        return C6553f.m32663s().m32683j();
    }
}
