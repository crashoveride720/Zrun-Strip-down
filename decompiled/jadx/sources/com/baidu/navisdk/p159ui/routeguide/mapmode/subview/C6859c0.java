package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.adapter.struct.GuidePanelMessage;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7057b;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5590f;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5586b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.C6165d;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.C6166e;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.c0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6859c0 extends AbstractC7057b {

    /* JADX INFO: renamed from: j */
    private ViewGroup f32706j;

    /* JADX INFO: renamed from: k */
    private ViewGroup f32707k;

    /* JADX INFO: renamed from: l */
    private ImageView f32708l;

    /* JADX INFO: renamed from: m */
    private TextView f32709m;

    /* JADX INFO: renamed from: n */
    private TextView f32710n;

    /* JADX INFO: renamed from: o */
    private View f32711o;

    /* JADX INFO: renamed from: p */
    private C6165d f32712p;

    /* JADX INFO: renamed from: q */
    private C6166e f32713q;

    /* JADX INFO: renamed from: r */
    private boolean f32714r;

    /* JADX INFO: renamed from: s */
    private InterfaceC1017b0<C5586b> f32715s;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.c0$a */
    public class a implements InterfaceC1017b0<C5586b> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5586b c5586b) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMSimpleModeHighwayView", "update simpleHighwayModeGuide data:" + c5586b);
            }
            C6859c0.this.m35512a(c5586b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.c0$b */
    public class b implements View.OnClickListener {
        public b(C6859c0 c6859c0) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    public C6859c0(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f32706j = null;
        this.f32707k = null;
        this.f32708l = null;
        this.f32709m = null;
        this.f32710n = null;
        this.f32711o = null;
        this.f32714r = false;
        this.f32715s = new a();
        m35514a0();
    }

    /* JADX INFO: renamed from: Y */
    private void m35510Y() {
        C5590f c5590f;
        if (this.f32714r) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMSimpleModeHighwayView", "bindVM: ");
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        LifecycleOwner lifecycleOwnerM34231h = C6784b.m34169g0().m34231h();
        if (c5978bM34245v == null || (c5590f = (C5590f) c5978bM34245v.mo25969c(C5590f.class)) == null || lifecycleOwnerM34231h == null) {
            return;
        }
        this.f32714r = true;
        c5590f.m27274d().observe(lifecycleOwnerM34231h, this.f32715s);
    }

    /* JADX INFO: renamed from: Z */
    private void m35511Z() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "highway simple exitVdrLowPrecisionGuide: ");
        }
        View view = this.f32711o;
        if (view == null || view.getVisibility() == 0) {
            return;
        }
        this.f32711o.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35512a(C5586b c5586b) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMSimpleModeHighwayView", "updatePanelData = " + c5586b);
        }
        if (c5586b == null || this.f32706j == null) {
            LogUtil.m37974e("RGMMSimpleModeHighwayView", "updatePanelData --> guideData==null");
            return;
        }
        int iM27237j = c5586b.m27237j();
        if (iM27237j == 3) {
            m35516b0();
        } else if (iM27237j != 5) {
            m35511Z();
        } else {
            m35515b(c5586b);
            m35511Z();
        }
    }

    /* JADX INFO: renamed from: a0 */
    private void m35514a0() {
        ViewGroup viewGroup = this.f34375b;
        if (viewGroup == null) {
            LogUtil.m37974e("RGMMSimpleModeHighwayView", "mRootViewGroup == null");
            return;
        }
        ViewStub viewStub = (ViewStub) viewGroup.findViewById(C4662R.id.bnav_rg_simple_mode_highway_view_stub);
        if (viewStub != null) {
            viewStub.inflate();
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f34375b.findViewById(C4662R.id.bnav_rg_simple_model_highway_view);
        this.f32706j = viewGroup2;
        if (viewGroup2 == null) {
            LogUtil.m37974e("RGMMSimpleModeHighwayView", "mSimpleModeHighwayView viewStub == null");
            return;
        }
        viewGroup2.setOnClickListener(new b(this));
        C6166e c6166e = this.f32713q;
        if (c6166e != null) {
            c6166e.m30101a();
        }
        this.f32713q = new C6166e(this.f34374a, this.f32706j, null);
        this.f32708l = (ImageView) this.f32706j.findViewById(C4662R.id.bnav_rg_turn_icon);
        this.f32709m = (TextView) this.f32706j.findViewById(C4662R.id.bnav_rg_distance_num_text);
        this.f32710n = (TextView) this.f32706j.findViewById(C4662R.id.bnav_rg_after_label_info);
        ViewGroup viewGroup3 = (ViewGroup) this.f32706j.findViewById(C4662R.id.bnav_rg_guide_info_layout);
        this.f32707k = viewGroup3;
        viewGroup3.setVisibility(0);
        this.f32708l.setImageDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_drawable_rg_ic_turn_along));
        this.f32711o = this.f32706j.findViewById(C4662R.id.bnav_rg_simple_info_layout);
        m35521X();
        C6165d c6165d = this.f32712p;
        if (c6165d == null) {
            this.f32712p = new C6165d("HighwaySimpleGuide", this.f32706j);
        } else {
            c6165d.m30079a(this.f32706j);
        }
        this.f32712p.m30078a();
    }

    /* JADX INFO: renamed from: b */
    private void m35515b(C5586b c5586b) {
        if (TextUtils.isEmpty(c5586b.m27233h())) {
            TextView textView = this.f32709m;
            if (textView != null) {
                textView.setText(c5586b.m27220c());
            }
            TextView textView2 = this.f32710n;
            if (textView2 != null) {
                textView2.setText(c5586b.m27224d());
                return;
            }
            return;
        }
        String strM27220c = c5586b.m27220c();
        String strM27224d = c5586b.m27224d();
        if (this.f32709m == null || this.f32710n == null || TextUtils.isEmpty(strM27220c) || TextUtils.isEmpty(strM27224d)) {
            return;
        }
        this.f32709m.setText(strM27220c);
        if ("米".equals(strM27224d)) {
            strM27224d = strM27224d + "后";
        }
        this.f32710n.setText(strM27224d);
    }

    /* JADX INFO: renamed from: b0 */
    private void m35516b0() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "highway simple intoVdrLowPrecisionGuide: ");
        }
        View view = this.f32711o;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        this.f32711o.setVisibility(8);
    }

    /* JADX INFO: renamed from: d0 */
    private void m35517d0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMSimpleModeHighwayView", "unBindVM: ");
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            this.f32714r = false;
            ((C5590f) c5978bM34245v.mo25969c(C5590f.class)).m27274d().removeObserver(this.f32715s);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7057b
    /* JADX INFO: renamed from: R */
    public View mo24496R() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMSimpleModeHighwayView", "getCurrentPanelView() mSimpleModeHighwayView:" + this.f32706j);
        }
        return this.f32706j;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7057b
    /* JADX INFO: renamed from: S */
    public int mo24497S() {
        ViewGroup viewGroup = this.f32706j;
        return viewGroup != null ? viewGroup.getBottom() : JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_simple_model_guide_panel_height);
    }

    /* JADX INFO: renamed from: U */
    public void m35518U() {
        C6166e c6166e = this.f32713q;
        if (c6166e != null) {
            c6166e.m30105d();
        }
    }

    /* JADX INFO: renamed from: V */
    public void m35519V() {
        if (this.f32706j == null || !m37700N()) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f32706j.getLayoutParams();
        int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_panel_margin_top);
        if (marginLayoutParams == null || marginLayoutParams.topMargin == dimensionPixelOffset) {
            return;
        }
        marginLayoutParams.topMargin = dimensionPixelOffset;
        this.f32706j.requestLayout();
    }

    /* JADX INFO: renamed from: W */
    public void m35520W() {
        C6166e c6166e = this.f32713q;
        if (c6166e != null) {
            c6166e.m30109h();
        }
    }

    /* JADX INFO: renamed from: X */
    public void m35521X() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: d */
    public void mo24555d(Bundle bundle) {
        m35517d0();
        super.mo24555d(bundle);
        C6166e c6166e = this.f32713q;
        if (c6166e != null) {
            c6166e.m30104c();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m35522f(int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup = this.f32706j;
        if (viewGroup == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()) == null || marginLayoutParams.topMargin == i10) {
            return;
        }
        marginLayoutParams.topMargin = i10;
        this.f32706j.requestLayout();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        super.mo23955g();
        m35510Y();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMSimpleModeHighwayView", "show() - mSimpleModeHighwayView = " + this.f32706j);
        }
        if (this.f32706j == null) {
            LogUtil.m37974e("RGMMSimpleModeHighwayView", "mSimpleModeHighwayView == null , 重新 initviews()");
            m35514a0();
        }
        ViewGroup viewGroup = this.f32706j;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        m35521X();
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6152a
    /* JADX INFO: renamed from: v */
    public GuidePanelMessage mo24433v() {
        GuidePanelMessage guidePanelMessage = new GuidePanelMessage();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        guidePanelMessage.setStringBuilder(spannableStringBuilder);
        try {
            guidePanelMessage.setIcon(this.f32708l.getDrawable().mutate().getConstantState().newDrawable());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (m37693a(this.f32709m)) {
            m37692a(this.f32709m, spannableStringBuilder);
        }
        if (m37693a(this.f32710n)) {
            m37692a(this.f32710n, spannableStringBuilder);
        }
        return guidePanelMessage;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public boolean mo23858a(Bundle bundle) {
        m35510Y();
        boolean zMo23858a = super.mo23858a(bundle);
        C6166e c6166e = this.f32713q;
        if (c6166e != null) {
            c6166e.m30108g();
        }
        return zMo23858a;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        m35517d0();
        super.mo23851a();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMSimpleModeHighwayView", "hide() - mSimpleModeHighwayView = " + this.f32706j);
        }
        ViewGroup viewGroup = this.f32706j;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo24431b(Bundle bundle) {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        m35517d0();
        super.mo23860b();
        ImageView imageView = this.f32708l;
        if (imageView != null) {
            imageView.setOnClickListener(null);
            this.f32708l = null;
        }
        C6166e c6166e = this.f32713q;
        if (c6166e != null) {
            c6166e.m30101a();
        }
    }
}
