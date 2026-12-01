package com.baidu.navisdk.pronavi.p154ui.driving;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.newguide.widgets.AbstractC5196b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.logic.driving.C5761a;
import com.baidu.navisdk.pronavi.logic.driving.C5762b;
import com.baidu.navisdk.pronavi.logic.driving.C5763c;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.driving.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6139a extends AbstractC5196b {

    /* JADX INFO: renamed from: l */
    private TextView f28642l;

    /* JADX INFO: renamed from: m */
    private C5762b f28643m;

    /* JADX INFO: renamed from: n */
    private C5763c f28644n;

    /* JADX INFO: renamed from: o */
    private boolean f28645o;

    /* JADX INFO: renamed from: p */
    public boolean f28646p;

    /* JADX INFO: renamed from: q */
    private int f28647q;

    /* JADX INFO: renamed from: r */
    private int f28648r;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.driving.a$a */
    public class a implements InterfaceC1017b0<C5761a> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5761a c5761a) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDrivingDistanceTimeVi", "distance Time onChanged: ");
            }
            C6139a.this.m29942a(c5761a);
        }
    }

    public C6139a(Context context, ViewGroup viewGroup, boolean z10) {
        super(context, viewGroup);
        this.f28646p = false;
        int i10 = C4662R.color.nsdk_cl_text_b_mm_title;
        this.f28647q = i10;
        this.f28648r = i10;
        this.f28645o = z10;
    }

    /* JADX INFO: renamed from: S */
    private void m29937S() {
        C5763c c5763c = (C5763c) m24588R().m5379a(C5763c.class);
        this.f28644n = c5763c;
        c5763c.m28098a().observe(this, new a());
    }

    /* JADX INFO: renamed from: T */
    private void m29938T() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDrivingDistanceTimeVi", "endLoopUpdate: ");
        }
        C5762b c5762b = this.f28643m;
        if (c5762b != null) {
            c5762b.m28096b();
        }
    }

    /* JADX INFO: renamed from: U */
    private void m29939U() {
        if (this.f28642l != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDrivingDistanceTimeVi", "initView:mDistanceTimeTxt != null");
                return;
            }
            return;
        }
        ViewGroup viewGroup = this.f34375b;
        if (viewGroup == null) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("RGDrivingDistanceTimeVi", "initView: mRootViewGroup == null");
                return;
            }
            return;
        }
        try {
            ViewStub viewStub = (ViewStub) viewGroup.findViewById(C4662R.id.bnav_rg_bmbar_driving_info_ly_stub);
            if (viewStub != null) {
                C7080b.m37784a(viewStub);
            }
        } catch (Exception e10) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGDrivingDistanceTimeVi", "initView ViewStub exception: " + e10);
            }
            if (enumC7268i3.m38114b()) {
                enumC7268i3.m38108a("load initView exception", e10);
            }
        }
        this.f28642l = (TextView) this.f34375b.findViewById(C4662R.id.bnav_rg_bmbar_driving_info_ly);
        m29941W();
    }

    /* JADX INFO: renamed from: V */
    private void m29940V() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDrivingDistanceTimeVi", "startLoopUpdate: ");
        }
        if (this.f28643m == null) {
            this.f28643m = new C5762b();
        }
        this.f28643m.m28095a(this.f28644n);
        this.f28643m.m28094a(3000L);
    }

    /* JADX INFO: renamed from: W */
    private void m29941W() {
        TextView textView = this.f28642l;
        if (textView == null) {
            return;
        }
        if (this.f34379f == 1) {
            textView.setTextSize(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_17dp));
        } else if (this.f28646p) {
            textView.setTextSize(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_eta_driving_dist_time_txt_size));
        } else {
            textView.setTextSize(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_15dp));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m29942a(C5761a c5761a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDrivingDistanceTimeVi", "updateView: " + c5761a);
        }
        TextView textView = this.f28642l;
        if (textView != null) {
            if (this.f28645o) {
                textView.setText(c5761a.f27691b);
            } else {
                textView.setText(String.format("%s %s %s", c5761a.f27690a, c5761a.f27691b, c5761a.f27692c));
            }
        }
    }

    @Override // com.baidu.navisdk.module.newguide.widgets.AbstractC5196b, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDrivingDistanceTimeVi", "dispose: ");
        }
        if (mo23778f()) {
            mo23851a();
        } else {
            m29938T();
        }
        C5762b c5762b = this.f28643m;
        if (c5762b != null) {
            c5762b.mo28093a();
            this.f28643m = null;
        }
    }

    @Override // com.baidu.navisdk.module.newguide.widgets.AbstractC5196b, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDrivingDistanceTimeVi", "show: " + mo23778f());
        }
        if (mo23778f()) {
            return true;
        }
        super.mo23955g();
        m29939U();
        m29937S();
        m29940V();
        TextView textView = this.f28642l;
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDrivingDistanceTimeVi", "show: " + this.f28642l);
        }
        return true;
    }

    public String toString() {
        return "RGDrivingDistanceTimeView{, mDistanceTimeTxt=" + this.f28642l + ", mService=" + this.f28643m + ", mViewModel=" + this.f28644n + ", isSimpleEta=" + this.f28645o + ", mTitleColorId=" + this.f28647q + ", mDistTimeColorId=" + this.f28648r + '}';
    }

    public C6139a(Context context, ViewGroup viewGroup) {
        this(context, viewGroup, false);
    }

    @Override // com.baidu.navisdk.module.newguide.widgets.AbstractC5196b, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDrivingDistanceTimeVi", "hide: ");
        }
        m29938T();
        TextView textView = this.f28642l;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDrivingDistanceTimeVi", "updateStyle: " + z10);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDrivingDistanceTimeVi", "orientationChanged: ");
        }
        m29941W();
    }
}
