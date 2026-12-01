package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.InterfaceC4721a;
import com.baidu.navisdk.framework.util.C4780a;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.module.newguide.widgets.ServiceAreaBaseRelativeLayout;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.module.pronavi.model.C5246b;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6942m;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.pronavi.data.p138vm.C5537k;
import com.baidu.navisdk.pronavi.data.p138vm.C5606u;
import com.baidu.navisdk.pronavi.data.p138vm.C5612w;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.style.AbstractC5950c;
import com.baidu.navisdk.pronavi.style.C5952e;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5954b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.pronavi.util.C6379b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.l */
/* JADX INFO: loaded from: classes3.dex */
public class ViewOnClickListenerC6887l extends AbstractC7059d implements View.OnClickListener, InterfaceC4721a {

    /* JADX INFO: renamed from: A */
    private boolean f32901A;

    /* JADX INFO: renamed from: B */
    private final C4780a f32902B;

    /* JADX INFO: renamed from: C */
    private boolean f32903C;

    /* JADX INFO: renamed from: D */
    private boolean f32904D;

    /* JADX INFO: renamed from: E */
    private InterfaceC5953a f32905E;

    /* JADX INFO: renamed from: F */
    private C5537k f32906F;

    /* JADX INFO: renamed from: G */
    private final C5978b f32907G;

    /* JADX INFO: renamed from: H */
    private final f f32908H;

    /* JADX INFO: renamed from: I */
    private final InterfaceC4704l f32909I;

    /* JADX INFO: renamed from: J */
    private final AbstractC7421f<String, String> f32910J;

    /* JADX INFO: renamed from: i */
    private ViewGroup f32911i;

    /* JADX INFO: renamed from: j */
    private View f32912j;

    /* JADX INFO: renamed from: k */
    private ServiceAreaBaseRelativeLayout f32913k;

    /* JADX INFO: renamed from: l */
    private ViewGroup f32914l;

    /* JADX INFO: renamed from: m */
    private ViewGroup f32915m;

    /* JADX INFO: renamed from: n */
    private View f32916n;

    /* JADX INFO: renamed from: o */
    private View f32917o;

    /* JADX INFO: renamed from: p */
    private C6883h f32918p;

    /* JADX INFO: renamed from: q */
    private C6884i f32919q;

    /* JADX INFO: renamed from: r */
    private C6881f f32920r;

    /* JADX INFO: renamed from: s */
    private C6879d f32921s;

    /* JADX INFO: renamed from: t */
    private C6880e f32922t;

    /* JADX INFO: renamed from: u */
    private C6881f f32923u;

    /* JADX INFO: renamed from: v */
    private C6878c f32924v;

    /* JADX INFO: renamed from: w */
    private C6876a f32925w;

    /* JADX INFO: renamed from: x */
    private C6876a f32926x;

    /* JADX INFO: renamed from: y */
    private AbstractC6877b f32927y;

    /* JADX INFO: renamed from: z */
    private AbstractC6877b f32928z;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.l$a */
    public class a implements InterfaceC1017b0<Integer> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            ViewOnClickListenerC6887l.this.m35794n0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.l$b */
    public class b implements InterfaceC1017b0<Boolean> {
        public b() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            ViewOnClickListenerC6887l.this.m35794n0();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.l$c */
    public class c extends AbstractC7421f<String, String> {
        public c(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            ViewOnClickListenerC6887l.this.m35796R();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.l$d */
    public class d implements Runnable {
        public d(ViewOnClickListenerC6887l viewOnClickListenerC6887l) {
        }

        @Override // java.lang.Runnable
        public void run() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighwayServiceAreaView", "updateDestArrivalTimeMarginTop(), handleArrivalTimeViewCollision");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.l$e */
    public class e extends AbstractC5950c {
        public e(Integer... numArr) {
            super(numArr);
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: a */
        public String mo24560a() {
            return "RGHighwayServiceArea";
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: b */
        public void mo24561b(String str) {
            ViewOnClickListenerC6887l.this.m35788k0();
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: c */
        public void mo24562c() {
            mo28990b(ViewOnClickListenerC6887l.this.f32914l);
            mo28990b(ViewOnClickListenerC6887l.this.f32915m);
        }
    }

    public ViewOnClickListenerC6887l(C5978b c5978b, ViewGroup viewGroup, f fVar) {
        super(c5978b.mo20774a(), viewGroup);
        this.f32917o = null;
        this.f32901A = false;
        this.f32902B = new C4780a(false);
        this.f32903C = false;
        this.f32904D = false;
        this.f32910J = new c("RGHighwayServiceAreaView-mAutoClearTipsTask", null);
        this.f32907G = c5978b;
        this.f32908H = fVar;
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            this.f32904D = interfaceC4704lM21161k.mo20025q0();
        }
        ViewGroup viewGroup2 = this.f34375b;
        if (viewGroup2 != null) {
            this.f32911i = viewGroup2;
            m35755W();
            m35770b0();
            m35757Y();
        } else {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighwayServiceAreaView", "initView-> mRootViewGroup == null!!!");
            }
        }
        m35804e(this.f32904D);
        m35756X();
        m35794n0();
        this.f32909I = C4678c.m21147p().m21161k();
    }

    /* JADX INFO: renamed from: W */
    private void m35755W() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighwayServiceAreaView", "addRootView->");
        }
        if (m35780g0()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighwayServiceAreaView", "addRootView isNeedMinLayout: ");
            }
            this.f32912j = this.f32907G.m26176A().mo26160a(this.f34374a, C4662R.layout.nsdk_layout_highway_service_area, "high_way");
        } else {
            this.f32912j = this.f32907G.m26176A().mo26160a(this.f34374a, C4662R.layout.nsdk_layout_highway_new_service_area, "high_way");
        }
        View view = this.f32912j;
        if (view != null && view.getParent() != null) {
            ((ViewGroup) this.f32912j.getParent()).removeView(this.f32912j);
        }
        ViewGroup viewGroup = this.f32911i;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            this.f32911i.addView(this.f32912j);
        }
    }

    /* JADX INFO: renamed from: X */
    private void m35756X() {
        ((C5612w) C6784b.m34169g0().m34245v().mo25969c(C5612w.class)).m27365h().observe(C6784b.m34169g0().m34231h(), new a());
        ((C5606u) C6784b.m34169g0().m34245v().mo25969c(C5606u.class)).m27317e().observe(C6784b.m34169g0().m34231h(), new b());
    }

    /* JADX INFO: renamed from: Y */
    private void m35757Y() {
    }

    /* JADX INFO: renamed from: Z */
    private void m35758Z() {
        ViewGroup viewGroup = this.f32914l;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        ViewGroup viewGroup2 = this.f32915m;
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
        }
        C6883h c6883h = this.f32918p;
        if (c6883h != null) {
            c6883h.m35675a();
            this.f32918p = null;
        }
        C6880e c6880e = this.f32922t;
        if (c6880e != null) {
            c6880e.m35675a();
            this.f32922t = null;
        }
        C6879d c6879d = this.f32921s;
        if (c6879d != null) {
            c6879d.m35675a();
            this.f32921s = null;
        }
        C6884i c6884i = this.f32919q;
        if (c6884i != null) {
            c6884i.m35675a();
            this.f32919q = null;
        }
        C6881f c6881f = this.f32920r;
        if (c6881f != null) {
            c6881f.m35675a();
            this.f32920r = null;
        }
        C6881f c6881f2 = this.f32923u;
        if (c6881f2 != null) {
            c6881f2.m35675a();
            this.f32923u = null;
        }
        C6878c c6878c = this.f32924v;
        if (c6878c != null) {
            c6878c.m35675a();
            this.f32924v = null;
        }
        C6876a c6876a = this.f32925w;
        if (c6876a != null) {
            c6876a.m35675a();
            this.f32925w = null;
        }
        C6876a c6876a2 = this.f32926x;
        if (c6876a2 != null) {
            c6876a2.m35675a();
            this.f32926x = null;
        }
        this.f32927y = null;
        this.f32928z = null;
    }

    /* JADX INFO: renamed from: a0 */
    private boolean m35766a0() {
        return (C6784b.m34169g0().m34235l().m37233a() == null || C6784b.m34169g0().m34235l().m37233a().m26496p().isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private boolean m35769b(C5249e c5249e) {
        C5246b c5246b;
        return m35799U() && c5249e != null && c5249e.m24889s() == 4 && c5249e.m24892v() && (c5246b = (C5246b) c5249e.m24848a("parking_lot_info")) != null && c5246b.m24831a() > 0;
    }

    /* JADX INFO: renamed from: b0 */
    private void m35770b0() {
        this.f32913k = (ServiceAreaBaseRelativeLayout) this.f32912j.findViewById(C4662R.id.bnavi_hw_service_area_content_layout);
        this.f32914l = (ViewGroup) this.f32912j.findViewById(C4662R.id.bnavi_hw_service_area_top_layout);
        this.f32915m = (ViewGroup) this.f32912j.findViewById(C4662R.id.bnavi_hw_service_area_bottom_layout);
        this.f32916n = this.f32912j.findViewById(C4662R.id.bnav_hw_service_area_mask);
        this.f32917o = this.f32912j.findViewById(C4662R.id.bnavi_hw_service_area_first_tips);
        this.f32913k.setMinWidth(this.f32908H.m35811b(this.f32907G.m26176A()));
        this.f32913k.setMaxWidth(this.f32908H.m35809a(this.f32907G.m26176A()));
        this.f32913k.setOnClickListener(this);
        this.f32914l.setOnClickListener(this);
        this.f32915m.setOnClickListener(this);
        View view = this.f32917o;
        if (view != null) {
            view.setOnClickListener(this);
        }
        m35786j0();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f32915m.getLayoutParams();
        int iM35810a = this.f32908H.m35810a(this.f32907G.m26176A(), m35797S());
        if (marginLayoutParams.topMargin != iM35810a) {
            marginLayoutParams.topMargin = iM35810a;
            this.f32915m.requestLayout();
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m35772c(C5249e c5249e) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighwayServiceAreaView", "switchFirstAreaViewStyle-> data = " + c5249e.toString());
        }
        int i10 = this.f32908H.f32933a;
        if (c5249e.m24889s() == 1) {
            m35765a(false, c5249e);
            m35791m(false);
            m35789l(false);
            m35785j(false);
            m35783i(false);
            m35787k(true);
            i10 = this.f32908H.f32934b;
        } else if (c5249e.m24889s() == 3 || c5249e.m24889s() == 2 || c5249e.m24889s() == 5) {
            m35787k(false);
            m35765a(false, c5249e);
            m35789l(false);
            m35785j(false);
            m35783i(false);
            m35791m(true);
        } else if (c5249e.m24889s() == 1000) {
            m35787k(false);
            m35765a(false, c5249e);
            m35791m(false);
            m35785j(false);
            m35783i(false);
            m35789l(true);
        } else if (c5249e.m24889s() == 6) {
            m35791m(false);
            m35787k(false);
            m35789l(false);
            m35765a(false, c5249e);
            m35783i(false);
            m35785j(true);
            i10 = this.f32908H.f32934b;
        } else if (c5249e.m24887q().size() > 1) {
            m35791m(false);
            m35787k(false);
            m35789l(false);
            m35785j(false);
            m35783i(false);
            m35765a(true, c5249e);
            if (c5249e.m24893w()) {
                i10 = this.f32908H.f32935c;
            }
        } else {
            m35765a(false, c5249e);
            m35791m(false);
            m35789l(false);
            m35785j(false);
            m35783i(false);
            m35787k(true);
        }
        if (this.f32914l != null) {
            this.f32907G.m26176A().mo26164a(this.f32914l, i10);
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private boolean m35774d(C5249e c5249e) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighwayServiceAreaView", "switchSecondAreaViewStyle-> data = " + c5249e.toString());
        }
        f fVar = this.f32908H;
        int i10 = fVar.f32936d;
        int i11 = fVar.f32939g;
        if (c5249e.m24889s() == 3 || c5249e.m24889s() == 2 || c5249e.m24889s() == 5) {
            m35781h(false);
            m35777f(false);
            m35779g(true);
        } else if (c5249e.m24889s() == 1000) {
            m35781h(false);
            m35779g(false);
            m35777f(true);
        } else {
            if (c5249e.m24893w()) {
                f fVar2 = this.f32908H;
                i10 = fVar2.f32938f;
                i11 = fVar2.f32941i;
            }
            if (c5249e.m24889s() == 1) {
                f fVar3 = this.f32908H;
                i10 = fVar3.f32937e;
                i11 = fVar3.f32940h;
            }
            m35779g(false);
            m35777f(false);
            m35781h(true);
        }
        if (this.f32915m != null) {
            this.f32907G.m26176A().mo26164a(this.f32915m, i10);
        }
        if (this.f32916n != null) {
            this.f32907G.m26176A().mo26164a(this.f32916n, i11);
        }
        return true;
    }

    /* JADX INFO: renamed from: d0 */
    private boolean m35775d0() {
        if (C5232a.f25532j == 2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighwayServiceAreaView", "ServiceAreaView onClick-> 当前是模拟导航，不可点击！");
            }
            return false;
        }
        AbstractC6877b abstractC6877b = this.f32927y;
        if (abstractC6877b != null && abstractC6877b.m35677b().m24889s() == 1000 && !m35766a0()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGHighwayServiceAreaView", "ServiceAreaView onClick-> 方向看板正在显示，且没有高速数据，不可点击！");
            }
            return false;
        }
        if (EnumC4802b.FUNC_SERVICE_AREA_LIST_PANEL.m21675b()) {
            return true;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("RGHighwayServiceAreaView", "isAllowClick: SERVICE_AREA FUNC_SERVICE_AREA_LIST_PANEL false");
        }
        return false;
    }

    /* JADX INFO: renamed from: e0 */
    private boolean m35776e0() {
        return C6784b.m34169g0().m34235l().m37233a() != null && C6784b.m34169g0().m34235l().m37233a().m26498r();
    }

    /* JADX INFO: renamed from: f */
    private void m35777f(boolean z10) {
        if (this.f32915m == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighwayServiceAreaView", "setBottomDirectionBoardVisibility-> isShow= " + z10 + ",mServiceAreaBottomLayout == null,return!");
                return;
            }
            return;
        }
        if (!z10) {
            C6876a c6876a = this.f32926x;
            if (c6876a != null) {
                c6876a.m35680d().setVisibility(8);
                this.f32915m.removeView(this.f32926x.m35680d());
                this.f32926x = null;
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGHighwayServiceAreaView", "setBottomDirectionBoardVisibility-> mBottomDirectionBoardView= " + this.f32926x + ", mServiceAreaBottomLayout = " + this.f32915m);
        }
        if (this.f32926x == null) {
            C6876a c6876a2 = new C6876a(this.f32907G, 1, this.f34379f, this.f32915m, this.f32908H);
            this.f32926x = c6876a2;
            m35763a(this.f32915m, c6876a2.m35680d(), this.f32926x.m35673h());
        }
        this.f32926x.m35680d().setVisibility(0);
        this.f32928z = this.f32926x;
    }

    /* JADX INFO: renamed from: f0 */
    private boolean m35778f0() {
        C4878b c4878b;
        AbstractC6877b abstractC6877b = this.f32927y;
        C5249e c5249eM35677b = abstractC6877b == null ? null : abstractC6877b.m35677b();
        if (c5249eM35677b == null) {
            return false;
        }
        if ((c5249eM35677b.m24889s() == 7 || c5249eM35677b.m24889s() == 6) && (c4878b = (C4878b) c5249eM35677b.m24848a("charge_station_info")) != null) {
            return !TextUtils.isEmpty(c4878b.m22100n());
        }
        return false;
    }

    /* JADX INFO: renamed from: g0 */
    private boolean m35780g0() {
        return true;
    }

    /* JADX INFO: renamed from: h */
    private void m35781h(boolean z10) {
        if (!z10) {
            C6878c c6878c = this.f32924v;
            if (c6878c != null) {
                c6878c.m35680d().setVisibility(8);
                return;
            }
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighwayServiceAreaView", "setBottomServiceAreaView-> mBottomServiceAreaView= " + this.f32924v + ", mServiceAreaBottomLayout = " + this.f32915m);
        }
        ViewGroup viewGroup = this.f32915m;
        if (viewGroup != null) {
            if (this.f32924v == null) {
                C6878c c6878c2 = new C6878c(this.f32907G, this.f34379f, viewGroup);
                this.f32924v = c6878c2;
                m35763a(this.f32915m, c6878c2.m35680d(), this.f32924v.m35687h());
            }
            this.f32924v.m35680d().setVisibility(0);
            this.f32928z = this.f32924v;
        }
    }

    /* JADX INFO: renamed from: h0 */
    private boolean m35782h0() {
        return this.f32902B.m21504a(1) || this.f32902B.m21504a(0);
    }

    /* JADX INFO: renamed from: i */
    private void m35783i(boolean z10) {
        if (!z10) {
            C6879d c6879d = this.f32921s;
            if (c6879d != null) {
                c6879d.m35680d().setVisibility(8);
                return;
            }
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighwayServiceAreaView", "setNormalTopViewVisibility-> mChangeServiceView= " + this.f32921s + ", mServiceAreaTopLayout = " + this.f32914l);
        }
        ViewGroup viewGroup = this.f32914l;
        if (viewGroup != null) {
            if (this.f32921s == null) {
                C6879d c6879d2 = new C6879d(this.f32907G, this.f34379f, viewGroup, this.f32908H);
                this.f32921s = c6879d2;
                m35768b(this.f32914l, c6879d2.m35680d(), this.f32921s.m35691h());
            }
            this.f32921s.m35680d().setVisibility(0);
            this.f32927y = this.f32921s;
        }
    }

    /* JADX INFO: renamed from: i0 */
    private void m35784i0() {
        InterfaceC5954b interfaceC5954bM37590c;
        if (this.f32905E == null || (interfaceC5954bM37590c = C7050b.m37590c()) == null) {
            return;
        }
        interfaceC5954bM37590c.mo28964b("RGServiceArea", this.f32905E);
    }

    /* JADX INFO: renamed from: j */
    private void m35785j(boolean z10) {
        if (!z10) {
            C6880e c6880e = this.f32922t;
            if (c6880e != null) {
                c6880e.m35680d().setVisibility(8);
                return;
            }
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighwayServiceAreaView", "setNormalTopViewVisibility-> mChangeView= " + this.f32922t + ", mServiceAreaTopLayout = " + this.f32914l);
        }
        ViewGroup viewGroup = this.f32914l;
        if (viewGroup != null) {
            if (this.f32922t == null) {
                C6880e c6880e2 = new C6880e(this.f32907G, this.f34379f, viewGroup);
                this.f32922t = c6880e2;
                m35768b(this.f32914l, c6880e2.m35680d(), this.f32922t.m35695h());
            }
            this.f32922t.m35680d().setVisibility(0);
            this.f32927y = this.f32922t;
        }
    }

    /* JADX INFO: renamed from: j0 */
    private void m35786j0() {
        InterfaceC5953a interfaceC5953a = this.f32905E;
        if (interfaceC5953a == null) {
            e eVar = new e(new Integer[0]);
            this.f32905E = eVar;
            C5952e.f28160a.m29024a("RGServiceArea", eVar);
        } else {
            interfaceC5953a.mo28992b("RGBgAlpha", this.f32914l);
            this.f32905E.mo28992b("RGBgAlpha", this.f32915m);
            this.f32905E.mo28990b(this.f32914l);
            this.f32905E.mo28990b(this.f32915m);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m35787k(boolean z10) {
        if (!z10) {
            C6884i c6884i = this.f32919q;
            if (c6884i != null) {
                c6884i.m35680d().setVisibility(8);
                return;
            }
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighwayServiceAreaView", "setSingleTypeTopViewVisibility-> mSingleTypeServiceAreaView= " + this.f32919q + ", mServiceAreaTopLayout = " + this.f32914l);
        }
        ViewGroup viewGroup = this.f32914l;
        if (viewGroup != null) {
            if (this.f32919q == null) {
                C6884i c6884i2 = new C6884i(this.f32907G, this.f34379f, viewGroup);
                this.f32919q = c6884i2;
                m35768b(this.f32914l, c6884i2.m35680d(), this.f32919q.m35713h());
            }
            this.f32919q.m35680d().setVisibility(0);
            this.f32927y = this.f32919q;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public void m35788k0() {
        Drawable background;
        Drawable background2;
        ViewGroup viewGroup = this.f32914l;
        if (viewGroup != null && (background2 = viewGroup.getBackground()) != null) {
            background2.setAlpha(255);
        }
        ViewGroup viewGroup2 = this.f32915m;
        if (viewGroup2 == null || (background = viewGroup2.getBackground()) == null) {
            return;
        }
        background.setAlpha(255);
    }

    /* JADX INFO: renamed from: l */
    private void m35789l(boolean z10) {
        if (this.f32914l == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighwayServiceAreaView", "setTopDirectionBoradVisibility-> isShow= " + z10 + ",mServiceAreaTopLayout == null,return!");
                return;
            }
            return;
        }
        if (!z10) {
            C6876a c6876a = this.f32925w;
            if (c6876a != null) {
                c6876a.m35680d().setVisibility(8);
                this.f32914l.removeView(this.f32925w.m35680d());
                this.f32925w = null;
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGHighwayServiceAreaView", "setTopDirectionBoradVisibility-> mTopDirectionBoardView= " + this.f32925w + ", mServiceAreaTopLayout = " + this.f32914l);
        }
        if (this.f32925w == null) {
            C6876a c6876a2 = new C6876a(this.f32907G, 0, this.f34379f, this.f32914l, this.f32908H);
            this.f32925w = c6876a2;
            m35768b(this.f32914l, c6876a2.m35680d(), this.f32925w.m35673h());
        }
        this.f32925w.m35680d().setVisibility(0);
        this.f32927y = this.f32925w;
    }

    /* JADX INFO: renamed from: l0 */
    private void m35790l0() {
        if (RGFSMTable.FsmState.DynamicLayer.equals(RouteGuideFSM.getInstance().getTopState())) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
        }
        C5978b c5978b = this.f32907G;
        if (c5978b != null) {
            c5978b.m20786j().m19141e("RGHighwaySubscribeComponent").m19123a(1).m19124a((Object) null).m19126a();
        }
        C7411b.m39083r().m39087a("3.p.3.1", null, null, null);
        AbstractC6877b abstractC6877b = this.f32927y;
        if (abstractC6877b == null || !m35769b(abstractC6877b.m35677b())) {
            return;
        }
        C7411b.m39083r().m39087a("3.p.3.4", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
    }

    /* JADX INFO: renamed from: m */
    private void m35791m(boolean z10) {
        if (!z10) {
            C6881f c6881f = this.f32920r;
            if (c6881f != null) {
                c6881f.m35680d().setVisibility(8);
                return;
            }
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighwayServiceAreaView", "setTopExitAreaVisibility-> mTopExitAreaView= " + this.f32920r + ", mServiceAreaTopLayout = " + this.f32914l);
        }
        ViewGroup viewGroup = this.f32914l;
        if (viewGroup != null) {
            if (this.f32920r == null) {
                C6881f c6881f2 = new C6881f(this.f34379f, this.f32907G, 0, viewGroup);
                this.f32920r = c6881f2;
                m35768b(this.f32914l, c6881f2.m35680d(), this.f32920r.m35700h());
            }
            this.f32920r.m35680d().setVisibility(0);
            this.f32927y = this.f32920r;
        }
    }

    /* JADX INFO: renamed from: m0 */
    private void m35792m0() {
        if (m35775d0()) {
            m35796R();
            m35790l0();
        }
    }

    /* JADX INFO: renamed from: n */
    private void m35793n(boolean z10) {
        if (this.f32906F == null) {
            this.f32906F = (C5537k) this.f32907G.mo25969c(C5537k.class);
        }
        C5537k c5537k = this.f32906F;
        if (c5537k != null) {
            c5537k.m26960a(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public void m35794n0() {
        if (C6784b.m34169g0().m34245v() == null || C6784b.m34169g0().m34245v().mo25969c(C5612w.class) == null) {
            return;
        }
        int iM27363f = ((C5612w) C6784b.m34169g0().m34245v().mo25969c(C5612w.class)).m27363f();
        C5606u c5606u = (C5606u) C6784b.m34169g0().m34245v().mo25969c(C5606u.class);
        boolean zM27319g = c5606u != null ? c5606u.m27319g() : false;
        if (C5369b.m25766i().mo21374g() && iM27363f == 0) {
            m35803e(1);
        } else if (iM27363f == 0 && zM27319g) {
            m35803e(1);
        } else {
            m35805f(1);
        }
    }

    /* JADX INFO: renamed from: o0 */
    private void m35795o0() {
        ServiceAreaBaseRelativeLayout serviceAreaBaseRelativeLayout;
        if (C6828x.m34987a().m35163G0() || (serviceAreaBaseRelativeLayout = this.f32913k) == null) {
            return;
        }
        serviceAreaBaseRelativeLayout.post(new d(this));
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: Q */
    public void mo23840Q() {
    }

    /* JADX INFO: renamed from: R */
    public void m35796R() {
        View view = this.f32917o;
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        this.f32917o.setVisibility(8);
    }

    /* JADX INFO: renamed from: S */
    public boolean m35797S() {
        return this.f34379f != 2;
    }

    /* JADX INFO: renamed from: T */
    public boolean m35798T() {
        ViewGroup viewGroup = this.f32911i;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            ViewGroup viewGroup2 = this.f32914l;
            if (viewGroup2 != null && viewGroup2.getVisibility() == 0) {
                return true;
            }
            ViewGroup viewGroup3 = this.f32915m;
            if (viewGroup3 != null && viewGroup3.getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: U */
    public boolean m35799U() {
        boolean z10 = C5369b.m25766i().mo21373f() && C5369b.m25766i().mo21367a() == 0;
        boolean zM21675b = EnumC4802b.FUNC_SERVICE_AREA_EMPTY_PARKING_SPACE_INFO.m21675b();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighwayServiceAreaView", "isShowEmptyParkingSpaceInfoScene--> isCar-->" + z10 + ", FUNC_SERVICE_AREA_EMPTY_PARKING_SPACE_INFO is -->" + zM21675b);
        }
        return z10 && zM21675b;
    }

    /* JADX INFO: renamed from: V */
    public void m35800V() {
        if (C5232a.f25532j == 2 || this.f32917o == null) {
            return;
        }
        if (this.f32901A) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGHighwayServiceAreaView", "showFirstGuideTip-> 本次导航已经展示了，不展示提示气泡");
                return;
            }
            return;
        }
        if (this.f32927y == null || !m35778f0() || !m35766a0()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGHighwayServiceAreaView", "showFirstGuideTip-> 没有充电站相关数据，不展示提示气泡");
                return;
            }
            return;
        }
        int chargeAreaTipDisplayCount = BNSettingManager.getChargeAreaTipDisplayCount();
        if (chargeAreaTipDisplayCount >= 3) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGHighwayServiceAreaView", "showFirstGuideTip-> 展示次数大于3，不展示提示气泡");
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - BNSettingManager.getChargeAreaTipDisplayTime() <= 86400000) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGHighwayServiceAreaView", "showFirstGuideTip-> 展示间隔小于24小时，不展示提示气泡");
            }
        } else {
            this.f32917o.setVisibility(0);
            C7418c.m39119a().mo39124a(this.f32910J, new C7420e(2, 0), 5000L);
            BNSettingManager.setChargeAreaTipDisplay(chargeAreaTipDisplayCount + 1);
            BNSettingManager.setChargeAreaTipTime(jCurrentTimeMillis);
            this.f32901A = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35801a(List<C5249e> list) {
        if (this.f32914l == null || this.f32915m == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighwayServiceAreaView", "updateNormalServiceAreaData-> mServiceAreaTopLayout == null || mServiceAreaBottomLayout == null,return!");
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGHighwayServiceAreaView", "updateNormalServiceAreaData-> serviceAreaData.size = " + list.size());
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null && !interfaceC4704lM21161k.mo20017m()) {
            Iterator<C5249e> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().m24889s() == 6) {
                    it.remove();
                }
            }
        }
        if (list.size() <= 1) {
            if (list.size() <= 0) {
                if (this.f32914l.getVisibility() == 8 && this.f32915m.getVisibility() == 8) {
                    return;
                }
                m35762a(0, true);
                return;
            }
            m35762a(1, true);
            C5249e c5249e = list.get(0);
            m35772c(c5249e);
            m35784i0();
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                StringBuilder sb2 = new StringBuilder("updateNormalServiceAreaData-> mShowingTopPanel= ");
                AbstractC6877b abstractC6877b = this.f32927y;
                sb2.append(abstractC6877b != null ? abstractC6877b.mo35670c() : "null");
                enumC7268i3.m38122e("RGHighwayServiceAreaView", sb2.toString());
            }
            AbstractC6877b abstractC6877b2 = this.f32927y;
            if (abstractC6877b2 != null) {
                abstractC6877b2.mo35671d(c5249e);
                if (this.f32909I != null) {
                    C6942m.m36610w().m36621b(c5249e);
                    C6942m.m36610w().m36616a((C5249e) null);
                    this.f32909I.mo20030t();
                    return;
                }
                return;
            }
            return;
        }
        m35762a(2, true);
        C5249e c5249e2 = list.get(0);
        boolean zM35772c = m35772c(c5249e2);
        C5249e c5249e3 = list.get(1);
        boolean zM35774d = m35774d(c5249e3);
        m35784i0();
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            StringBuilder sb3 = new StringBuilder("updateNormalServiceAreaData-> mShowingTopPanel= ");
            AbstractC6877b abstractC6877b3 = this.f32927y;
            sb3.append(abstractC6877b3 == null ? "null" : abstractC6877b3.mo35670c());
            sb3.append(",mShowingBottomPanel= ");
            AbstractC6877b abstractC6877b4 = this.f32928z;
            sb3.append(abstractC6877b4 != null ? abstractC6877b4.mo35670c() : "null");
            sb3.append(", isFirstPanelChanged=");
            sb3.append(zM35772c);
            sb3.append(", isSecondPanelChanged=");
            sb3.append(zM35774d);
            enumC7268i4.m38122e("RGHighwayServiceAreaView", sb3.toString());
        }
        AbstractC6877b abstractC6877b5 = this.f32927y;
        if (abstractC6877b5 == null || this.f32928z == null) {
            return;
        }
        abstractC6877b5.mo35671d(c5249e2);
        this.f32928z.mo35671d(c5249e3);
        if (this.f32909I != null) {
            C6942m.m36610w().m36621b(c5249e2);
            C6942m.m36610w().m36616a(c5249e3);
            this.f32909I.mo20030t();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m35803e(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighwayServiceAreaView", "hideSecondPanel->");
        }
        this.f32902B.m21506c(i10);
        if (m35782h0() && this.f32927y != null && this.f32928z != null) {
            m35762a(1, false);
        }
        if (this.f32903C) {
            return;
        }
        C7411b.m39083r().m39089b("11.0.2.1637");
        this.f32903C = true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        if (this.f32904D) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighwayServiceAreaView", "show-> isUserHide");
            }
            return false;
        }
        if (!BNCommSettingManager.getInstance().isShowHighSpeedPanel()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGHighwayServiceAreaView", "show-> isShowHighSpeedPanel == false");
            }
            return false;
        }
        if (!BNSettingManager.isHighwayEnable()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGHighwayServiceAreaView", "show-> isHighwayEnable == false");
            }
            return false;
        }
        super.mo23955g();
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            StringBuilder sb2 = new StringBuilder("show-> mContainer == null ? ");
            sb2.append(this.f32911i == null);
            enumC7268i4.m38122e("RGHighwayServiceAreaView", sb2.toString());
        }
        if (this.f32911i != null) {
            m35802d(true);
        }
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("RGHighwayServiceAreaView", "show-> isRealVisibility == " + m35798T());
        }
        m35793n(m35798T());
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == C4662R.id.bnavi_hw_service_area_first_tips) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGHighwayServiceAreaView", "ServiceAreaView onClick-> 点击气泡！");
            }
            m35792m0();
        } else if (id2 == C4662R.id.bnavi_hw_service_area_top_layout || id2 == C4662R.id.bnavi_hw_service_area_bottom_layout) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighwayServiceAreaView", "ServiceAreaView onClick-> 蓝绿看板！");
            }
            m35792m0();
        }
        AbstractC6877b abstractC6877b = this.f32927y;
        C5249e c5249eM35677b = abstractC6877b != null ? abstractC6877b.m35677b() : null;
        if (c5249eM35677b == null || c5249eM35677b.m24860c() == null) {
            return;
        }
        C7411b.m39083r().m39086a("11.0.1.1636", String.valueOf(c5249eM35677b.m24860c().m24913c()), m35759a(c5249eM35677b));
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    public void onResume() {
        super.onResume();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.l$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        public int f32933a = C4662R.drawable.nsdk_drawable_rg_hw_bg_green_top;

        /* JADX INFO: renamed from: b */
        public int f32934b = C4662R.drawable.nsdk_drawable_rg_hw_bg_blue_top;

        /* JADX INFO: renamed from: c */
        public int f32935c = C4662R.drawable.nsdk_drawable_rg_hw_bg_orange_top;

        /* JADX INFO: renamed from: d */
        public int f32936d = C4662R.drawable.nsdk_drawable_rg_hw_bg_green_bottom;

        /* JADX INFO: renamed from: e */
        public int f32937e = C4662R.drawable.nsdk_drawable_rg_hw_bg_blue_bottom;

        /* JADX INFO: renamed from: f */
        public int f32938f = C4662R.drawable.nsdk_drawable_rg_hw_bg_orange_bottom;

        /* JADX INFO: renamed from: g */
        public int f32939g = C4662R.drawable.bnav_hw_service_area_green_mask;

        /* JADX INFO: renamed from: h */
        public int f32940h = C4662R.drawable.bnav_hw_service_area_blue_mask;

        /* JADX INFO: renamed from: i */
        public int f32941i = C4662R.drawable.bnav_hw_service_area_orange_mask;

        /* JADX INFO: renamed from: j */
        private Rect f32942j = null;

        /* JADX INFO: renamed from: a */
        private Rect m35808a() {
            if (this.f32942j == null && this.f32933a != 0) {
                this.f32942j = new Rect();
                try {
                    JarUtils.getResources().getDrawable(this.f32933a).getPadding(this.f32942j);
                } catch (Exception unused) {
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGHighwayServicePanelConfig", "portBgPaddingRect exception: $e");
                    }
                    this.f32942j = null;
                }
            }
            Rect rect = this.f32942j;
            return rect == null ? new Rect(0, 0, 0, 0) : rect;
        }

        /* JADX INFO: renamed from: b */
        public int m35812b(InterfaceC6638b interfaceC6638b, boolean z10) {
            Rect rectM35808a = m35808a();
            return z10 ? (m35809a(interfaceC6638b) - rectM35808a.left) - rectM35808a.right : (interfaceC6638b.mo26157a("high_way", C4662R.dimen.nsdk_rg_land_left_panel_width_new) - (interfaceC6638b.mo26157a("high_way", C4662R.dimen.nsdk_rg_guide_panel_shadow_left) * 2)) - interfaceC6638b.mo26157a("high_way", C4662R.dimen.navi_dimens_16dp);
        }

        /* JADX INFO: renamed from: b */
        public int m35811b(InterfaceC6638b interfaceC6638b) {
            if (C6378a.f29433a.m31110k()) {
                return interfaceC6638b.mo26157a("high_way", C6379b.f29442a.m31115a());
            }
            return interfaceC6638b.mo26157a("high_way", C4662R.dimen.nsdk_rg_hw_service_area_panel_min_width);
        }

        /* JADX INFO: renamed from: a */
        public int m35809a(InterfaceC6638b interfaceC6638b) {
            if (C6378a.f29433a.m31110k()) {
                return interfaceC6638b.mo26157a("high_way", C6379b.f29442a.m31115a());
            }
            return interfaceC6638b.mo26157a("high_way", C4662R.dimen.nsdk_rg_hw_service_area_panel_max_width);
        }

        /* JADX INFO: renamed from: a */
        public int m35810a(InterfaceC6638b interfaceC6638b, boolean z10) {
            int iMo26157a;
            if (z10) {
                iMo26157a = interfaceC6638b.mo26157a("high_way", C4662R.dimen.navi_dimens_18dp);
            } else {
                iMo26157a = interfaceC6638b.mo26157a("high_way", C4662R.dimen.navi_dimens_18dp);
            }
            return -iMo26157a;
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        this.f32911i = null;
        this.f32912j = null;
        this.f32913k = null;
        this.f32914l = null;
        this.f32915m = null;
        this.f32927y = null;
        this.f32928z = null;
        this.f32918p = null;
        this.f32921s = null;
        this.f32922t = null;
        this.f32919q = null;
        this.f32920r = null;
        this.f32923u = null;
        this.f32924v = null;
        this.f32925w = null;
        this.f32926x = null;
        this.f32902B.m21503a();
    }

    /* JADX INFO: renamed from: e */
    public void m35804e(boolean z10) {
        this.f32904D = z10;
        if (z10) {
            mo23851a();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m35768b(ViewGroup viewGroup, View view, ViewGroup.MarginLayoutParams marginLayoutParams) {
        if (viewGroup == null || view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && marginLayoutParams != null) {
            layoutParams.width = marginLayoutParams.width;
            layoutParams.height = marginLayoutParams.height;
        }
        if (marginLayoutParams != null && layoutParams == null) {
            viewGroup.addView(view, marginLayoutParams);
        } else {
            viewGroup.addView(view);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d, com.baidu.navisdk.framework.interfaces.InterfaceC4673a0
    /* JADX INFO: renamed from: k */
    public View[] mo21135k() {
        View[] viewArr = new View[2];
        ServiceAreaBaseRelativeLayout serviceAreaBaseRelativeLayout = this.f32913k;
        if (serviceAreaBaseRelativeLayout != null && serviceAreaBaseRelativeLayout.isShown()) {
            viewArr[0] = this.f32913k;
        }
        View view = this.f32917o;
        if (view != null && view.isShown()) {
            viewArr[1] = this.f32917o;
        }
        return viewArr;
    }

    /* JADX INFO: renamed from: g */
    private void m35779g(boolean z10) {
        if (z10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighwayServiceAreaView", "setBottomExitAreaVisibility-> mBottomExitAreaView= " + this.f32923u + ", mServiceAreaBottomLayout = " + this.f32915m);
            }
            ViewGroup viewGroup = this.f32915m;
            if (viewGroup != null) {
                if (this.f32923u == null) {
                    C6881f c6881f = new C6881f(this.f34379f, this.f32907G, 1, viewGroup);
                    this.f32923u = c6881f;
                    m35763a(this.f32915m, c6881f.m35680d(), this.f32923u.m35700h());
                }
                this.f32923u.m35680d().setVisibility(0);
                this.f32928z = this.f32923u;
                return;
            }
            return;
        }
        C6881f c6881f2 = this.f32923u;
        if (c6881f2 != null) {
            c6881f2.m35680d().setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m35805f(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighwayServiceAreaView", "recoverSecondPanel->");
        }
        this.f32902B.m21505b(i10);
        if (m35782h0() || this.f32927y == null || this.f32928z == null) {
            return;
        }
        m35762a(2, false);
    }

    /* JADX INFO: renamed from: d */
    public void m35802d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighwayServiceAreaView", "setServiceAreaPanelEnable-> enable=" + z10);
        }
        ViewGroup viewGroup = this.f32914l;
        if (viewGroup != null) {
            viewGroup.setEnabled(z10);
        }
        ViewGroup viewGroup2 = this.f32915m;
        if (viewGroup2 != null) {
            viewGroup2.setEnabled(z10);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighwayServiceAreaView", "hide-> isVisibility= " + mo23778f());
        }
        if (mo23778f()) {
            super.mo23851a();
            m35760a(0, 8);
            m35760a(1, 8);
            m35795o0();
        }
        if (this.f32909I != null) {
            C6942m.m36610w().m36621b((C5249e) null);
            C6942m.m36610w().m36616a((C5249e) null);
            this.f32909I.mo20034v0();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m35762a(int i10, boolean z10) {
        if (i10 > 1) {
            m35761a(0, 0, z10);
            m35761a(1, 0, z10);
        } else if (i10 > 0) {
            m35761a(0, 0, z10);
            m35761a(1, 8, z10);
        } else {
            m35761a(0, 8, z10);
            m35761a(1, 8, z10);
            m35793n(false);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m35760a(int i10, int i11) {
        m35761a(i10, i11, true);
    }

    /* JADX INFO: renamed from: a */
    private void m35761a(int i10, int i11, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighwayServiceAreaView", "setServiceAreaPanelVisibility-> panelType= " + i10 + ", visibility= " + i11 + ", isResetPanel= " + z10 + ", isSecondPanelTempHide= " + m35782h0());
        }
        if (i10 == 0) {
            ViewGroup viewGroup = this.f32914l;
            if (viewGroup != null) {
                viewGroup.setVisibility(i11);
                if (i11 != 0) {
                    this.f32927y = null;
                    return;
                }
                return;
            }
            return;
        }
        if (i10 != 1) {
            return;
        }
        ViewGroup viewGroup2 = this.f32915m;
        if (viewGroup2 != null) {
            if (i11 == 0) {
                if (!m35782h0()) {
                    this.f32915m.setVisibility(0);
                }
            } else {
                viewGroup2.setVisibility(8);
                if (z10) {
                    this.f32928z = null;
                }
            }
        }
        View view = this.f32916n;
        if (view != null) {
            if (i11 == 0) {
                if (m35782h0()) {
                    return;
                }
                this.f32916n.setVisibility(0);
                return;
            }
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m35765a(boolean z10, C5249e c5249e) {
        if (z10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighwayServiceAreaView", "setNormalTopViewVisibility-> mNormalServiceAreaView= " + this.f32918p + ", mServiceAreaTopLayout = " + this.f32914l);
            }
            ViewGroup viewGroup = this.f32914l;
            if (viewGroup != null) {
                if (this.f32918p == null) {
                    C6883h c6883h = new C6883h(this.f32907G, this.f34379f, viewGroup, this.f32908H);
                    this.f32918p = c6883h;
                    m35768b(this.f32914l, c6883h.m35680d(), this.f32918p.m35712h());
                }
                this.f32918p.m35680d().setVisibility(0);
                this.f32927y = this.f32918p;
                return;
            }
            return;
        }
        C6883h c6883h2 = this.f32918p;
        if (c6883h2 != null) {
            c6883h2.m35680d().setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    private String m35759a(C5249e c5249e) {
        if (c5249e == null) {
            return "0";
        }
        if (c5249e.m24860c() != null && c5249e.m24860c().m24919e() == 2) {
            return SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
        }
        if (c5249e.m24860c() == null || c5249e.m24860c().m24919e() != 4) {
            return c5249e.m24893w() ? "3" : "0";
        }
        return "1";
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        if (this.f32911i == viewGroup && this.f34379f == i10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighwayServiceAreaView", "orientationChanged return: " + i10);
                return;
            }
            return;
        }
        super.mo23854a(viewGroup, i10);
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGHighwayServiceAreaView", "orientationChanged-> isVisibility= " + mo23778f() + ", isCanShow= " + m35776e0());
        }
        m35758Z();
        if (this.f32912j != null) {
            this.f32911i = viewGroup;
            m35755W();
            m35770b0();
            m35757Y();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m35763a(ViewGroup viewGroup, View view, ViewGroup.MarginLayoutParams marginLayoutParams) {
        if (viewGroup == null || view == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams2 == null) {
            marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-2, -2);
        }
        if (marginLayoutParams != null) {
            marginLayoutParams2.width = marginLayoutParams.width;
            marginLayoutParams2.height = marginLayoutParams.height;
        }
        int iM35810a = this.f32908H.m35810a(this.f32907G.m26176A(), m35797S());
        if (iM35810a < 0) {
            marginLayoutParams2.topMargin = -iM35810a;
        }
        viewGroup.addView(view, marginLayoutParams2);
    }
}
