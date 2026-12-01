package com.baidu.navisdk.pronavi.p154ui.lightfeedback;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6220c extends AbstractC6919t {

    /* JADX INFO: renamed from: x */
    private View f28942x;

    static {
        new a(null);
    }

    public AbstractC6220c(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
    }

    /* JADX INFO: renamed from: W */
    private final void m30352W() {
        ViewGroup viewGroup = this.f33323i;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                return;
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            int dimensionPixelSize = this.f34374a.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp);
            int dimensionPixelSize2 = this.f34374a.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_5dp);
            layoutParams2.width = (C7050b.m37596e() - (dimensionPixelSize * 2)) + (dimensionPixelSize2 * 2);
            layoutParams2.leftMargin = (C6854a.m35415c().m35416a() + dimensionPixelSize) - dimensionPixelSize2;
            layoutParams2.rightMargin = dimensionPixelSize;
            this.f33323i.setLayoutParams(layoutParams2);
        }
    }

    /* JADX INFO: renamed from: X */
    private final void m30353X() {
        View view = this.f28942x;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams == null) {
                return;
            }
            marginLayoutParams.leftMargin = this.f34374a.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_4dp);
            marginLayoutParams.rightMargin = this.f34374a.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_4dp);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: renamed from: Y */
    private final void m30354Y() {
        if (this.f33325k != null && this.f34379f == 2) {
            int dimensionPixelSize = ((JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_notification_margin_bottom) + C7050b.m37575a(C6784b.m34169g0().m34245v(), false)) + C7050b.m37574a(C6784b.m34169g0().m34245v())) - C7050b.m37583b(C6784b.m34169g0().m34245v());
            ViewGroup.LayoutParams layoutParams = this.f33325k.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = dimensionPixelSize;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m30355g(int i10) {
        m30356h(i10);
        m30354Y();
    }

    /* JADX INFO: renamed from: h */
    private final void m30356h(int i10) {
        ViewGroup viewGroup;
        if (i10 != 2 || (viewGroup = this.f33323i) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            return;
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        int dimensionPixelSize = this.f34374a.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left);
        int i11 = dimensionPixelSize * 2;
        layoutParams2.width = (C7050b.m37596e() - i11) + (this.f34374a.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_common_notification_background_shadow) * 2);
        layoutParams2.leftMargin = (C6854a.m35415c().m35416a() + i11) - this.f34374a.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_common_notification_background_shadow);
        layoutParams2.rightMargin = dimensionPixelSize - this.f34374a.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_common_notification_background_shadow);
        this.f33323i.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: renamed from: i */
    private final void m30357i(int i10) {
        if (i10 == 2) {
            m30352W();
        } else {
            m30353X();
        }
    }

    /* JADX INFO: renamed from: j */
    private final int m30358j(int i10) {
        Context context = this.f34374a;
        return i10 == 2 ? -context.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_6dp) : context.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_2dp);
    }

    /* JADX INFO: renamed from: U */
    public final int m30359U() {
        int iM30358j = m30358j(this.f34379f);
        int iM37588c = C7050b.m37588c(C6784b.m34169g0().m34245v());
        if (iM37588c == 0) {
            iM30358j += C7080b.m37805e(C4662R.dimen.navi_dimens_9dp);
        }
        C4723c c4723cM37699L = m37699L();
        c4723cM37699L.getClass();
        return mo30361a(c4723cM37699L) + iM30358j + iM37588c;
    }

    /* JADX INFO: renamed from: V */
    public final View m30360V() {
        return this.f28942x;
    }

    /* JADX INFO: renamed from: a */
    public int mo30361a(C4723c c4723c) {
        int i10;
        c4723c.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("FloatNotificationView", "getPortraitBottomEtaBarHeight: " + c4723c);
        }
        int dimensionPixelSize = (this.f34379f == 2 && m37701O()) ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_bottom_bar_new_eta_height) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_bottom_bar_new_eta_height);
        int i11 = c4723c.f22387a;
        if (i11 == 3) {
            if (c4723c.f22389c == 2) {
                return c4723c.f22390d;
            }
        } else if (i11 != 0 && (i10 = c4723c.f22389c) != 0) {
            if (i10 == 2) {
                if (c4723c.m21273g(true)) {
                    return C7050b.m37606n();
                }
                return 0;
            }
            if (c4723c.m21273g(true)) {
                return C7050b.m37606n();
            }
        }
        return dimensionPixelSize;
    }

    /* JADX INFO: renamed from: e */
    public void mo30363e(int i10) {
        m30357i(i10);
    }

    /* JADX INFO: renamed from: f */
    public void mo30364f(int i10) {
        if (m37701O()) {
            m30355g(i10);
        } else {
            mo30363e(i10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.lightfeedback.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30362a(View view) {
        this.f28942x = view;
    }
}
