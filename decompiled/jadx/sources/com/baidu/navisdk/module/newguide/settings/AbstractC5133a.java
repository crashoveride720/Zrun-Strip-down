package com.baidu.navisdk.module.newguide.settings;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.InterfaceC4721a;
import com.baidu.navisdk.model.datastruct.EnumC4915u;
import com.baidu.navisdk.module.newguide.settings.viewmodel.C5173a;
import com.baidu.navisdk.module.newguide.subviews.ViewOnClickListenerC5178a;
import com.baidu.navisdk.module.newguide.widgets.RGOutScrollView;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.p138vm.C5574q;
import com.baidu.navisdk.pronavi.data.p138vm.C5612w;
import com.baidu.navisdk.pronavi.data.p138vm.multiroute.C5548c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.base.MsgField;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5133a extends AbstractC7059d implements RGOutScrollView.InterfaceC5193c, RGOutScrollView.InterfaceC5194d, InterfaceC4721a {

    /* JADX INFO: renamed from: i */
    private ViewOnClickListenerC5178a f24719i;

    /* JADX INFO: renamed from: j */
    private C5142f f24720j;

    /* JADX INFO: renamed from: k */
    private RGOutScrollView f24721k;

    /* JADX INFO: renamed from: l */
    protected FrameLayout f24722l;

    /* JADX INFO: renamed from: m */
    private int f24723m;

    /* JADX INFO: renamed from: n */
    private View f24724n;

    /* JADX INFO: renamed from: o */
    private FrameLayout f24725o;

    /* JADX INFO: renamed from: p */
    private FrameLayout f24726p;

    /* JADX INFO: renamed from: q */
    private C5142f.g f24727q;

    /* JADX INFO: renamed from: r */
    private EnumC4915u f24728r;

    /* JADX INFO: renamed from: s */
    private Runnable f24729s;

    /* JADX INFO: renamed from: t */
    private C5141e f24730t;

    /* JADX INFO: renamed from: u */
    private boolean f24731u;

    /* JADX INFO: renamed from: v */
    private C5574q f24732v;

    /* JADX INFO: renamed from: w */
    private C5548c f24733w;

    /* JADX INFO: renamed from: x */
    private final C5978b f24734x;

    /* JADX INFO: renamed from: y */
    private Rect f24735y;

    /* JADX INFO: renamed from: z */
    private boolean f24736z;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.a$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC5133a.this.f24721k != null) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGBottomBarSettingsPage", "mScrollStatusUpdateRunnable run");
                }
                AbstractC5133a.this.f24721k.m24578a(AbstractC5133a.this.f24728r, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.a$b */
    public class b implements C5142f.g {
        public b(AbstractC5133a abstractC5133a) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.a$c */
    public class c implements InterfaceC1017b0<Boolean> {
        public c() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGBottomBarSettingsPage", "CLOSE_SETTING_PAGE onChanged: " + bool);
            }
            AbstractC5133a.this.m23864e(bool != null && bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.a$d */
    public class d implements InterfaceC1017b0<Integer> {
        public d() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            AbstractC5133a.this.mo23840Q();
        }
    }

    public AbstractC5133a(Context context, C5978b c5978b, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a, LifecycleOwner lifecycleOwner) {
        super(context, viewGroup, interfaceC7030a);
        this.f24728r = EnumC4915u.BOTTOM;
        this.f24731u = false;
        this.f24735y = null;
        this.f24736z = false;
        this.f24734x = c5978b;
        if (m23821j(false)) {
            m23814b(c5978b);
            m23809a(context, viewGroup);
            m23811a(c5978b, lifecycleOwner);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m23813b(EnumC4915u enumC4915u, EnumC4915u enumC4915u2, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "handlerOpenSettingPage: oldSt:" + enumC4915u + ",newSt:" + enumC4915u2);
        }
        EnumC4915u enumC4915u3 = EnumC4915u.BOTTOM;
        if (enumC4915u == enumC4915u3 && enumC4915u2 != enumC4915u3) {
            m23819i(z10);
        } else {
            if (enumC4915u == enumC4915u3 || enumC4915u2 != enumC4915u3) {
                return;
            }
            m23826l0();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m23815e(int i10) {
        ViewGroup.LayoutParams layoutParams;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "updateContentViewHeight: " + i10);
        }
        FrameLayout frameLayout = this.f24722l;
        if (frameLayout == null || (layoutParams = frameLayout.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = i10;
        this.f24722l.requestLayout();
    }

    /* JADX INFO: renamed from: g0 */
    private void m23816g0() {
        C5142f c5142f = this.f24720j;
        if (c5142f != null) {
            C5173a c5173aMo23979q = c5142f.mo23979q();
            LifecycleOwner lifecycleOwnerMo23980s = this.f24720j.mo23980s();
            if (c5173aMo23979q == null || lifecycleOwnerMo23980s == null) {
                return;
            }
            c5173aMo23979q.m24258a(3).observe(lifecycleOwnerMo23980s, new c());
        }
    }

    /* JADX INFO: renamed from: h */
    private Pair<Integer, Integer> m23817h(boolean z10) {
        int iM37596e;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "getContentMarginLeftAndWidth: " + z10);
        }
        int iM23820i0 = 0;
        if (z10) {
            iM37596e = -1;
        } else {
            iM23820i0 = (!m23831q0() || this.f24734x.m26182G()) ? m23820i0() : 0;
            int iM37578a = (C7050b.m37578a(z10, this.f24734x.m26182G()) + C6854a.m35415c().m35416a()) - iM23820i0;
            iM37596e = (C7050b.m37596e() - (C7050b.m37585b(z10, this.f24734x.m26182G()) * 2)) + (iM23820i0 * 2);
            iM23820i0 = iM37578a;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "getContentMarginLeftAndWidth marginLeft: " + iM23820i0 + ", view:" + iM37596e);
        }
        return new Pair<>(Integer.valueOf(iM23820i0), Integer.valueOf(iM37596e));
    }

    /* JADX INFO: renamed from: h0 */
    private String m23818h0() {
        C5173a c5173aMo23979q;
        C5142f c5142f = this.f24720j;
        return (c5142f == null || (c5173aMo23979q = c5142f.mo23979q()) == null) ? "" : c5173aMo23979q.m24259a();
    }

    /* JADX INFO: renamed from: i */
    private void m23819i(boolean z10) {
        C5173a c5173aMo23979q;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "handlerOpenSettingPage: isSlide:" + z10);
        }
        C4338e.m19198E().m19241d();
        if (C6938i.m36542u().m36568l()) {
            C6828x.m34987a().m35305j();
        }
        m23844U();
        m23818h0();
        C5142f c5142f = this.f24720j;
        if (c5142f != null && (c5173aMo23979q = c5142f.mo23979q()) != null) {
            c5173aMo23979q.m24268b(true);
            c5173aMo23979q.m24296t();
            c5173aMo23979q.m24284h(true);
        }
        if (z10) {
            C7411b.m39083r().mo21702a("3.7", "3");
        }
    }

    /* JADX INFO: renamed from: i0 */
    private int m23820i0() {
        if (this.f24734x.m26182G()) {
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left);
        }
        if (this.f24735y == null) {
            this.f24735y = new Rect();
            try {
                Drawable drawable = JarUtils.getResources().getDrawable(C4662R.drawable.bn_rg_bottom_bar_land_bg);
                if (drawable != null) {
                    drawable.getPadding(this.f24735y);
                }
            } catch (Exception unused) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("getLandEtaBgPaddingH", "getLandEtaBgPaddingH exception: $e");
                }
            }
        }
        return this.f24735y.left;
    }

    /* JADX INFO: renamed from: j */
    private boolean m23821j(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "loadTopView: " + z10);
        }
        if (this.f24721k == null || z10) {
            this.f24721k = mo23848Y();
        }
        if (this.f24721k == null) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGBottomBarSettingsPage", "loadTopView: mOutScrollView == null ");
            }
            return false;
        }
        m23842S();
        m23829o0();
        this.f24721k.setScrollChangeListener(this);
        this.f24721k.setOnScrollViewTouchListener(this);
        this.f24721k.setOverScrollMode(2);
        FrameLayout frameLayout = this.f24722l;
        if (frameLayout != null && (frameLayout.getParent() instanceof ViewGroup)) {
            ((ViewGroup) this.f24722l.getParent()).removeView(this.f24722l);
        }
        if (this.f24722l == null) {
            this.f24722l = mo23849Z();
        }
        this.f24724n = this.f24722l.findViewById(C4662R.id.bn_rg_setting_page_bg_view);
        this.f24725o = (FrameLayout) this.f24722l.findViewById(C4662R.id.bnav_rg_bottom_btn_collect_container);
        this.f24726p = (FrameLayout) this.f24722l.findViewById(C4662R.id.bn_rg_bottom_shadow);
        boolean zM23832r0 = m23832r0();
        m23825l(zM23832r0);
        if (zM23832r0 || !this.f24734x.m26182G()) {
            FrameLayout frameLayout2 = this.f24722l;
            if (frameLayout2 != null) {
                C7080b.m37787a(frameLayout2, C4662R.color.nsdk_rg_navi_frame_transparent);
            }
            View view = this.f24724n;
            if (view != null) {
                view.setVisibility(0);
            }
            FrameLayout frameLayout3 = this.f24726p;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(8);
            }
        } else {
            View view2 = this.f24724n;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            FrameLayout frameLayout4 = this.f24725o;
            if (frameLayout4 != null) {
                frameLayout4.setVisibility(0);
            }
            m23834t0();
        }
        Pair<Integer, Integer> pairM23817h = m23817h(zM23832r0);
        this.f24721k.m24577a(this.f24722l, ((Integer) pairM23817h.first).intValue(), ((Integer) pairM23817h.second).intValue());
        m23828n0();
        m23830p0();
        return true;
    }

    /* JADX INFO: renamed from: j0 */
    private int m23822j0() {
        C5978b c5978b = this.f24734x;
        return (c5978b == null || ((C5612w) c5978b.mo25969c(C5612w.class)).m27363f() != 3) ? C7080b.m37804d(C4662R.dimen.navi_dimens_19dp) : C7080b.m37804d(C4662R.dimen.navi_dimens_14dp);
    }

    /* JADX INFO: renamed from: k */
    private boolean m23823k(boolean z10) {
        RGOutScrollView rGOutScrollView = this.f24721k;
        return rGOutScrollView != null && rGOutScrollView.m24582a(z10);
    }

    /* JADX INFO: renamed from: k0 */
    private int m23824k0() {
        return m23832r0() ? C6378a.f29433a.m31089a() : C6378a.f29433a.m31095b();
    }

    /* JADX INFO: renamed from: l */
    private void m23825l(boolean z10) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        if (this.f24724n == null && this.f24725o == null) {
            return;
        }
        int iM23820i0 = 0;
        if (!z10) {
            iM23820i0 = (!m23831q0() || this.f24734x.m26182G()) ? m23820i0() : 0;
            FrameLayout frameLayout = this.f24725o;
            if (frameLayout != null && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()) != null && (marginLayoutParams2.leftMargin != iM23820i0 || marginLayoutParams2.rightMargin != iM23820i0)) {
                marginLayoutParams2.leftMargin = iM23820i0;
                marginLayoutParams2.rightMargin = iM23820i0;
                this.f24725o.requestLayout();
            }
        }
        View view = this.f24724n;
        if (view == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) == null) {
            return;
        }
        if (marginLayoutParams.leftMargin == iM23820i0 && marginLayoutParams.rightMargin == iM23820i0) {
            return;
        }
        marginLayoutParams.leftMargin = iM23820i0;
        marginLayoutParams.rightMargin = iM23820i0;
        this.f24724n.requestLayout();
    }

    /* JADX INFO: renamed from: l0 */
    private void m23826l0() {
        C5173a c5173aMo23979q;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "handlerCloseSettingPage: ");
        }
        C5142f c5142f = this.f24720j;
        if (c5142f == null || (c5173aMo23979q = c5142f.mo23979q()) == null) {
            return;
        }
        c5173aMo23979q.m24284h(false);
    }

    /* JADX INFO: renamed from: m0 */
    private void m23827m0() {
        C5142f c5142f = this.f24720j;
        if (c5142f != null) {
            c5142f.m23969S();
        }
    }

    /* JADX INFO: renamed from: n0 */
    private void m23828n0() {
        if (this.f24727q == null) {
            this.f24727q = new b(this);
        }
    }

    /* JADX INFO: renamed from: o0 */
    private void m23829o0() {
        boolean zM23832r0 = m23832r0();
        int iM37584b = C7050b.m37584b(zM23832r0);
        int iM23824k0 = m23824k0();
        int i10 = !m37699L().m21273g(zM23832r0) ? iM37584b : 0;
        int iM23866f = !zM23832r0 ? iM23824k0 - m23866f(zM23832r0) : C7050b.m37603k() + m23822j0();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "initParams: " + iM23824k0 + SystemInfoUtil.COMMA + iM37584b + ",0, " + iM23866f);
        }
        this.f24721k.setBottomStatusContentHeight(i10);
        this.f24721k.setTopStatusContentHeight(iM23866f);
        this.f24721k.m24583b(iM23824k0 - C6851a.m35113X1().m35329o());
        if (zM23832r0 || !this.f24734x.m26182G()) {
            this.f24723m = iM23866f - iM37584b;
        } else {
            this.f24723m = (iM23866f - iM37584b) + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_bottom_btn_collect_view_height);
        }
        C5142f c5142f = this.f24720j;
        if (c5142f != null) {
            c5142f.m23972a(this.f24723m, this.f34379f);
            this.f24720j.m23978e(this.f34379f);
        }
    }

    /* JADX INFO: renamed from: p0 */
    private void m23830p0() {
        RGOutScrollView rGOutScrollView;
        if (this.f24728r != EnumC4915u.BOTTOM) {
            if (m23832r0() && (rGOutScrollView = this.f24721k) != null && !rGOutScrollView.m24585c()) {
                this.f24728r = EnumC4915u.TOP;
            }
            if (this.f24729s == null) {
                this.f24729s = new a();
            }
            RGOutScrollView rGOutScrollView2 = this.f24721k;
            if (rGOutScrollView2 != null) {
                rGOutScrollView2.removeCallbacks(this.f24729s);
                this.f24721k.post(this.f24729s);
            }
        }
    }

    /* JADX INFO: renamed from: q0 */
    private boolean m23831q0() {
        C5612w c5612w;
        C5978b c5978b = this.f24734x;
        return (c5978b == null || (c5612w = (C5612w) c5978b.mo25969c(C5612w.class)) == null || c5612w.m27363f() != 3) ? false : true;
    }

    /* JADX INFO: renamed from: r0 */
    private boolean m23832r0() {
        return this.f34379f == 1;
    }

    /* JADX INFO: renamed from: s0 */
    private void m23833s0() {
        if (this.f24720j == null) {
            C5142f c5142f = new C5142f(this.f34374a, this.f34375b, this.f34376c, this.f24722l, this.f24723m, this.f34379f);
            this.f24720j = c5142f;
            c5142f.m23976a(this.f24727q);
            this.f24720j.m23977d(this.f24734x.m26182G());
        }
        this.f24720j.mo23955g();
        m23816g0();
        m23841R();
    }

    /* JADX INFO: renamed from: t0 */
    private void m23834t0() {
        FrameLayout frameLayout = this.f24726p;
        if (frameLayout == null || this.f24722l == null) {
            return;
        }
        frameLayout.setVisibility(0);
        C7080b.m37787a(this.f24722l, C4662R.color.nsdk_transparent);
    }

    /* JADX INFO: renamed from: u0 */
    private void m23835u0() {
        FrameLayout frameLayout = this.f24726p;
        if (frameLayout == null || this.f24722l == null) {
            return;
        }
        frameLayout.setVisibility(8);
        C7080b.m37787a(this.f24722l, C4662R.drawable.nsdk_rg_bottom_bar_setting_page_shadow);
    }

    @Override // com.baidu.navisdk.module.newguide.widgets.RGOutScrollView.InterfaceC5194d
    /* JADX INFO: renamed from: F */
    public void mo23836F() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "onScrollViewContentTouchUp: ");
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: G */
    public void mo23837G() {
        m23868g(false);
    }

    @Override // com.baidu.navisdk.module.newguide.widgets.RGOutScrollView.InterfaceC5194d
    /* JADX INFO: renamed from: J */
    public void mo23838J() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "onScrollViewContentTouchOut: ");
        }
        m23864e(true);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: M */
    public void mo23839M() {
        super.mo23839M();
        m23864e(true);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: Q */
    public void mo23840Q() {
        super.mo23840Q();
        if (this.f24721k != null) {
            m23829o0();
            m23815e(this.f24721k.getTopStatusContentHeight());
        } else {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGBottomBarSettingsPage", "onSizeChange:mOutScrollView == null");
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public void m23841R() {
        RGOutScrollView rGOutScrollView;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "canScroll: ");
        }
        if (BNSettingManager.isBottomBarOpen() && (rGOutScrollView = this.f24721k) != null) {
            rGOutScrollView.setScrollAvailable(true);
        }
    }

    /* JADX INFO: renamed from: S */
    public void m23842S() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "forbidScroll: ");
        }
        RGOutScrollView rGOutScrollView = this.f24721k;
        if (rGOutScrollView != null) {
            EnumC4915u status = rGOutScrollView.getStatus();
            EnumC4915u enumC4915u = EnumC4915u.BOTTOM;
            if (status != enumC4915u) {
                this.f24721k.m24578a(enumC4915u, false);
            }
            this.f24721k.setScrollAvailable(false);
        }
    }

    /* JADX INFO: renamed from: T */
    public void m23843T() {
        C5173a c5173aMo23979q;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "handlerFromCarOwnerBack: ");
        }
        C5142f c5142f = this.f24720j;
        if (c5142f == null || (c5173aMo23979q = c5142f.mo23979q()) == null) {
            return;
        }
        c5173aMo23979q.m24288l();
    }

    /* JADX INFO: renamed from: U */
    public void m23844U() {
        C6823s.m34780f0().m34862a(false, false, false);
    }

    /* JADX INFO: renamed from: V */
    public void m23845V() {
        if (m23846W()) {
            m23864e(false);
        }
        C5141e c5141e = this.f24730t;
        if (c5141e != null && c5141e.mo23778f()) {
            this.f24730t.mo23851a();
        }
        ViewOnClickListenerC5178a viewOnClickListenerC5178a = this.f24719i;
        if (viewOnClickListenerC5178a != null) {
            viewOnClickListenerC5178a.mo23851a();
        }
        RGOutScrollView rGOutScrollView = this.f24721k;
        if (rGOutScrollView != null) {
            rGOutScrollView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: W */
    public boolean m23846W() {
        RGOutScrollView rGOutScrollView = this.f24721k;
        return (rGOutScrollView == null || rGOutScrollView.getStatus() == EnumC4915u.BOTTOM) ? false : true;
    }

    /* JADX INFO: renamed from: X */
    public void m23847X() {
        C7411b.m39083r().m39089b("3.5.j.4");
        m23818h0();
        this.f24720j.mo23979q().m24263a(5, true);
    }

    /* JADX INFO: renamed from: Y */
    public abstract RGOutScrollView mo23848Y();

    /* JADX INFO: renamed from: Z */
    public abstract FrameLayout mo23849Z();

    /* JADX INFO: renamed from: a */
    public abstract ViewOnClickListenerC5178a mo23850a(C5978b c5978b);

    @Override // com.baidu.navisdk.module.newguide.widgets.RGOutScrollView.InterfaceC5193c
    /* JADX INFO: renamed from: a */
    public void mo23855a(EnumC4915u enumC4915u, EnumC4915u enumC4915u2, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "onStatusChanged: " + enumC4915u + ", new: " + enumC4915u2 + ",isSlide: " + z10);
        }
        this.f24728r = enumC4915u2;
        C5548c c5548c = this.f24733w;
        if (c5548c != null && enumC4915u2 == EnumC4915u.BOTTOM) {
            this.f24736z = true;
            c5548c.m27090c(true);
        }
        if (enumC4915u == enumC4915u2) {
            return;
        }
        C5142f c5142f = this.f24720j;
        if (c5142f != null) {
            c5142f.m23975a(enumC4915u, enumC4915u2, z10);
        }
        EnumC4915u enumC4915u3 = EnumC4915u.BOTTOM;
        if (enumC4915u2 == enumC4915u3 || enumC4915u2 == EnumC4915u.SPECIFIC) {
            m23827m0();
        }
        C5574q c5574q = this.f24732v;
        if (c5574q != null) {
            c5574q.m27141a(enumC4915u2);
        }
        if (enumC4915u2 == enumC4915u3) {
            this.f24731u = false;
            mo30386K();
            C5978b c5978b = this.f24734x;
            if (c5978b != null) {
                c5978b.m20786j().m19141e("RGNewXDBtnComponent").m19123a(MsgField.MSG_STAT_DOWNLOAD_3D_RES_FAILURE).m19124a(Boolean.TRUE).m19126a();
            }
            RGOutScrollView rGOutScrollView = this.f24721k;
            if (rGOutScrollView != null) {
                rGOutScrollView.setBackgroundColor(JarUtils.getResources().getColor(R.color.transparent));
            }
            this.f24734x.m20786j().m19141e("RGDialogsComponent").m19123a(10006).m19126a();
            if (this.f24734x.m26182G()) {
                View view = this.f24724n;
                if (view != null) {
                    view.setVisibility(8);
                }
                FrameLayout frameLayout = this.f24725o;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                m23834t0();
            }
        } else {
            m23865e0();
            m23810a(enumC4915u2);
            C5978b c5978b2 = this.f24734x;
            if (c5978b2 != null) {
                c5978b2.m20786j().m19141e("RGNewXDBtnComponent").m19123a(MsgField.MSG_STAT_DOWNLOAD_3D_RES_FAILURE).m19124a(Boolean.FALSE).m19126a();
            }
            RGOutScrollView rGOutScrollView2 = this.f24721k;
            if (rGOutScrollView2 != null) {
                rGOutScrollView2.setBackgroundColor(Color.parseColor("#66000000"));
            }
        }
        m23813b(enumC4915u, enumC4915u2, z10);
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m23859a0() {
        C5142f c5142f = this.f24720j;
        if (c5142f == null || !c5142f.m23970T()) {
            return m23823k(true);
        }
        return true;
    }

    /* JADX INFO: renamed from: b0 */
    public void m23861b0() {
        C5142f c5142f = this.f24720j;
        if (c5142f != null) {
            c5142f.mo23851a();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m23862d(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "changeLandContentViewMarginLeftRight: ");
        }
        if (z10 || this.f24722l == null) {
            return;
        }
        m23825l(z10);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f24722l.getLayoutParams();
        Pair<Integer, Integer> pairM23817h = m23817h(z10);
        if (marginLayoutParams.leftMargin == ((Integer) pairM23817h.first).intValue() && marginLayoutParams.width == ((Integer) pairM23817h.second).intValue()) {
            return;
        }
        marginLayoutParams.leftMargin = ((Integer) pairM23817h.first).intValue();
        marginLayoutParams.width = ((Integer) pairM23817h.second).intValue();
        this.f24722l.requestLayout();
    }

    /* JADX INFO: renamed from: d0 */
    public void m23863d0() {
        C5142f c5142f = this.f24720j;
        if (c5142f != null) {
            c5142f.m23971U();
            m23868g(true);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public void m23865e0() {
        C5141e c5141e = this.f24730t;
        if (c5141e == null || !c5141e.mo23778f()) {
            return;
        }
        this.f24730t.mo23851a();
    }

    /* JADX INFO: renamed from: f */
    public int m23866f(boolean z10) {
        if (z10) {
            return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_bottom_bar_setting_top_margin);
        }
        return !this.f24734x.m26182G() ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_20dp) : C6378a.f29433a.m31103f() - JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_16dp);
    }

    /* JADX INFO: renamed from: f0 */
    public void m23867f0() {
        RGOutScrollView rGOutScrollView = this.f24721k;
        if (rGOutScrollView == null || this.f24731u) {
            return;
        }
        EnumC4915u status = rGOutScrollView.getStatus();
        EnumC4915u enumC4915u = EnumC4915u.BOTTOM;
        if (status != enumC4915u) {
            m23856a(enumC4915u, true);
        } else {
            m23856a(EnumC4915u.SPECIFIC, true);
            C7411b.m39083r().mo21702a("3.7", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m23868g(boolean z10) {
        C5173a c5173aMo23979q;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "onSuperVoiceIconAnimStatus: " + z10);
        }
        if (this.f24720j == null || !m23846W() || (c5173aMo23979q = this.f24720j.mo23979q()) == null) {
            return;
        }
        c5173aMo23979q.m24284h(z10);
    }

    @Override // com.baidu.navisdk.module.newguide.widgets.RGOutScrollView.InterfaceC5194d
    /* JADX INFO: renamed from: o */
    public void mo23870o() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "onScrollViewTouchDown: ");
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    public void onResume() {
        super.onResume();
        C5142f c5142f = this.f24720j;
        if (c5142f != null) {
            c5142f.onResume();
        }
    }

    @Override // com.baidu.navisdk.module.newguide.widgets.RGOutScrollView.InterfaceC5194d
    /* JADX INFO: renamed from: w */
    public void mo23871w() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "onScrollViewContentTouchDown: ");
        }
        mo30386K();
        this.f24736z = false;
    }

    @Override // com.baidu.navisdk.module.newguide.widgets.RGOutScrollView.InterfaceC5194d
    /* JADX INFO: renamed from: y */
    public void mo23872y() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "onScrollViewTouchUp: ");
        }
    }

    /* JADX INFO: renamed from: e */
    public void m23864e(boolean z10) {
        RGOutScrollView rGOutScrollView = this.f24721k;
        if (rGOutScrollView != null) {
            EnumC4915u status = rGOutScrollView.getStatus();
            EnumC4915u enumC4915u = EnumC4915u.BOTTOM;
            if (status != enumC4915u || this.f24721k.m24584b()) {
                this.f24721k.m24579a(enumC4915u, z10, 0, false);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m23814b(C5978b c5978b) {
        this.f24719i = mo23850a(c5978b);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        ViewOnClickListenerC5178a viewOnClickListenerC5178a = this.f24719i;
        if (viewOnClickListenerC5178a != null) {
            viewOnClickListenerC5178a.mo23860b();
        }
        C5141e c5141e = this.f24730t;
        if (c5141e != null) {
            if (c5141e.mo23778f()) {
                this.f24730t.mo23851a();
            }
            this.f24730t.mo23860b();
            this.f24730t = null;
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: h */
    public void mo23869h() {
        super.mo23869h();
        if (m23832r0()) {
            return;
        }
        m23862d(false);
        C5142f c5142f = this.f24720j;
        if (c5142f != null) {
            c5142f.mo23869h();
        }
        ViewOnClickListenerC5178a viewOnClickListenerC5178a = this.f24719i;
        if (viewOnClickListenerC5178a != null) {
            viewOnClickListenerC5178a.mo23869h();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public boolean mo23858a(Bundle bundle) {
        super.mo23858a(bundle);
        m23833s0();
        RGOutScrollView rGOutScrollView = this.f24721k;
        if (rGOutScrollView == null) {
            return true;
        }
        rGOutScrollView.setVisibility(0);
        if (this.f24730t == null || !this.f24721k.m24581a(EnumC4915u.BOTTOM)) {
            return true;
        }
        this.f24730t.mo23955g();
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        m23864e(false);
        C5142f c5142f = this.f24720j;
        if (c5142f != null) {
            c5142f.mo23851a();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        C5142f c5142f = this.f24720j;
        if (c5142f != null) {
            c5142f.mo23854a(viewGroup, i10);
        }
        m23821j(true);
        m23841R();
        ViewOnClickListenerC5178a viewOnClickListenerC5178a = this.f24719i;
        if (viewOnClickListenerC5178a != null) {
            viewOnClickListenerC5178a.mo23854a(viewGroup, i10);
        }
        C5141e c5141e = this.f24730t;
        if (c5141e != null) {
            c5141e.mo23854a(viewGroup, i10);
        }
    }

    @Override // com.baidu.navisdk.module.newguide.widgets.RGOutScrollView.InterfaceC5193c
    /* JADX INFO: renamed from: a */
    public void mo23852a(int i10) {
        C5548c c5548c;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "onScroll: " + i10);
        }
        m23865e0();
        C5142f c5142f = this.f24720j;
        if (c5142f != null) {
            c5142f.m23974a(this.f24728r, i10);
        }
        if (this.f24734x.m26182G()) {
            if (i10 == 0 && this.f24728r == EnumC4915u.BOTTOM) {
                View view = this.f24724n;
                if (view != null) {
                    view.setVisibility(8);
                }
                FrameLayout frameLayout = this.f24725o;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                m23834t0();
            } else {
                View view2 = this.f24724n;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                FrameLayout frameLayout2 = this.f24725o;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                }
                m23835u0();
            }
        }
        if (this.f24736z) {
            return;
        }
        this.f24736z = true;
        if (this.f24728r != EnumC4915u.BOTTOM || (c5548c = this.f24733w) == null) {
            return;
        }
        c5548c.m27090c(false);
    }

    /* JADX INFO: renamed from: a */
    private void m23810a(EnumC4915u enumC4915u) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBottomBarSettingsPage", "startAutoHide: ");
        }
        if (enumC4915u != EnumC4915u.BOTTOM) {
            m37705d(10000);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23856a(EnumC4915u enumC4915u, boolean z10) {
        RGOutScrollView rGOutScrollView = this.f24721k;
        if (rGOutScrollView == null || rGOutScrollView.getStatus() == enumC4915u) {
            return;
        }
        this.f24721k.m24578a(enumC4915u, z10);
    }

    /* JADX INFO: renamed from: a */
    public void m23853a(int i10, int i11, Intent intent) {
        C5142f c5142f = this.f24720j;
        if (c5142f != null) {
            c5142f.m23973a(i10, i11, intent);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        ViewOnClickListenerC5178a viewOnClickListenerC5178a = this.f24719i;
        if (viewOnClickListenerC5178a != null) {
            viewOnClickListenerC5178a.mo23857a(z10);
        }
        C5142f c5142f = this.f24720j;
        if (c5142f != null) {
            c5142f.mo23857a(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m23809a(Context context, ViewGroup viewGroup) {
        if (this.f24730t != null || BNCommSettingManager.getInstance().getRGSettingBubbleShowTimes() >= 3) {
            return;
        }
        this.f24730t = new C5141e(context, viewGroup);
    }

    /* JADX INFO: renamed from: a */
    private void m23811a(C5978b c5978b, LifecycleOwner lifecycleOwner) {
        if (c5978b != null) {
            this.f24732v = (C5574q) c5978b.mo25969c(C5574q.class);
            this.f24733w = (C5548c) c5978b.mo25969c(C5548c.class);
            C5612w c5612w = (C5612w) this.f24734x.mo25969c(C5612w.class);
            if (c5612w != null) {
                c5612w.m27365h().observe(lifecycleOwner, new d());
            }
        }
    }
}
