package com.baidu.navisdk.module.newguide.subviews.guides;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.adapter.struct.GuidePanelMessage;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.newguide.C5121a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6869e0;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7057b;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5590f;
import com.baidu.navisdk.pronavi.data.p138vm.routeguide.classic.C5586b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.Objects;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.g */
/* JADX INFO: loaded from: classes2.dex */
public class C5185g extends AbstractC7057b {

    /* JADX INFO: renamed from: j */
    private View f25247j;

    /* JADX INFO: renamed from: k */
    private View f25248k;

    /* JADX INFO: renamed from: l */
    private View f25249l;

    /* JADX INFO: renamed from: m */
    private ImageView f25250m;

    /* JADX INFO: renamed from: n */
    private TextView f25251n;

    /* JADX INFO: renamed from: o */
    private TextView f25252o;

    /* JADX INFO: renamed from: p */
    private TextView f25253p;

    /* JADX INFO: renamed from: q */
    private TextView f25254q;

    /* JADX INFO: renamed from: r */
    private TextView f25255r;

    /* JADX INFO: renamed from: s */
    private TextView f25256s;

    /* JADX INFO: renamed from: t */
    private TextView f25257t;

    /* JADX INFO: renamed from: u */
    private ViewGroup f25258u;

    /* JADX INFO: renamed from: v */
    private C6869e0 f25259v;

    /* JADX INFO: renamed from: w */
    private String f25260w;

    /* JADX INFO: renamed from: x */
    private boolean f25261x;

    /* JADX INFO: renamed from: y */
    private InterfaceC1017b0<C5586b> f25262y;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.g$a */
    public class a implements InterfaceC1017b0<C5586b> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5586b c5586b) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMDefaultModeHighwayN", "update RGMMDefaultModeHighwayNewView data:" + c5586b);
            }
            if (c5586b != null) {
                C5185g.this.m24494b(c5586b);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.subviews.guides.g$b */
    public class b implements View.OnClickListener {
        public b(C5185g c5185g) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMDefaultModeHighwayN", "onClick: mExitTurnIcon");
            }
        }
    }

    public C5185g(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f25247j = null;
        this.f25248k = null;
        this.f25249l = null;
        this.f25250m = null;
        this.f25251n = null;
        this.f25252o = null;
        this.f25253p = null;
        this.f25254q = null;
        this.f25255r = null;
        this.f25256s = null;
        this.f25257t = null;
        this.f25261x = false;
        this.f25262y = new a();
        m24488X();
        if (m37702P()) {
            m24486V();
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeHighwayN", "RGDefaultModeExitMainRoadGuideView: not main thead");
        }
    }

    /* JADX INFO: renamed from: V */
    private void m24486V() {
        C5590f c5590f;
        if (this.f25261x) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeHighwayN", "bindVM: ");
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        LifecycleOwner lifecycleOwnerM34231h = C6784b.m34169g0().m34231h();
        if (c5978bM34245v == null || (c5590f = (C5590f) c5978bM34245v.mo25969c(C5590f.class)) == null || lifecycleOwnerM34231h == null) {
            return;
        }
        this.f25261x = true;
        c5590f.m27274d().observe(lifecycleOwnerM34231h, this.f25262y);
    }

    /* JADX INFO: renamed from: W */
    private void m24487W() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "default highway exitVdrLowPrecisionGuideView: ");
        }
        C6869e0 c6869e0 = this.f25259v;
        if (c6869e0 == null || !c6869e0.m35624c()) {
            return;
        }
        this.f25259v.m35619a();
    }

    /* JADX INFO: renamed from: X */
    private void m24488X() {
        if (this.f34375b == null) {
            return;
        }
        if (1 == C6828x.m34987a().m35144A()) {
            this.f34379f = 1;
        } else {
            this.f34379f = 2;
        }
        ViewStub viewStub = (ViewStub) this.f34375b.findViewById(C4662R.id.nsdk_layout_rg_highway_simple_guide_stub);
        if (viewStub != null) {
            try {
                viewStub.inflate();
            } catch (Exception e10) {
                e10.printStackTrace();
                if (EnumC7268i.PRO_NAV.m38117c()) {
                    EnumC7268i.PRO_NAV.m38116c("RGMMDefaultModeHighwayN", "initViews: " + e10.toString());
                }
            }
        }
        View viewFindViewById = this.f34375b.findViewById(C4662R.id.bnav_rg_new_highway_simple);
        this.f25247j = viewFindViewById;
        if (viewFindViewById == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGMMDefaultModeHighwayN", "initViews mHighwayView == null");
                return;
            }
            return;
        }
        this.f25258u = (ViewGroup) viewFindViewById.findViewById(C4662R.id.bnav_rg_hw_guide_info_layout);
        this.f25250m = (ImageView) this.f25247j.findViewById(C4662R.id.bnav_rg_hw_turn_icon);
        this.f25248k = this.f25247j.findViewById(C4662R.id.bnav_rg_hg_direction_mode);
        this.f25251n = (TextView) this.f25247j.findViewById(C4662R.id.bnav_rg_hw_after_meters_multi_tv);
        this.f25252o = (TextView) this.f25247j.findViewById(C4662R.id.bnav_rg_hw_after_label_info);
        this.f25253p = (TextView) this.f25247j.findViewById(C4662R.id.bnav_rg_hw_go_where_multi_tv);
        this.f25254q = (TextView) this.f25247j.findViewById(C4662R.id.bnav_rg_hw_ic_code);
        this.f25249l = this.f25247j.findViewById(C4662R.id.bnav_rg_hg_along_mode);
        this.f25255r = (TextView) this.f25247j.findViewById(C4662R.id.bnav_rg_hg_cur_road_name_tv);
        this.f25256s = (TextView) this.f25247j.findViewById(C4662R.id.bnav_rg_hg_cur_road_remain_dist_tv);
        this.f25257t = (TextView) this.f25247j.findViewById(C4662R.id.bnav_rg_hg_cur_road_remain_dist_word);
        ImageView imageView = this.f25250m;
        if (imageView != null) {
            imageView.setOnClickListener(new b(this));
        }
        m24490Z();
        m24499U();
    }

    /* JADX INFO: renamed from: Y */
    private void m24489Y() {
        if (this.f25259v == null) {
            this.f25259v = new C6869e0();
        }
        boolean zM35622a = this.f25259v.m35622a((ViewGroup) this.f25247j, C4662R.id.bnav_rg_vdr_low_precision_guide_layout_highway);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "default highway intoVdrLowPrecisionGuideView: " + zM35622a);
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m24490Z() {
        if (this.f25247j != null) {
            C5121a.m23683e().m23691b(this.f25247j);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24492a(C5586b c5586b) {
        View view = this.f25249l;
        if (view != null) {
            view.setVisibility(c5586b.m27244p() ? 0 : 8);
        }
        View view2 = this.f25248k;
        if (view2 != null) {
            view2.setVisibility(c5586b.m27244p() ? 8 : 0);
        }
        if (c5586b.m27244p()) {
            this.f25260w = null;
            TextView textView = this.f25255r;
            if (textView != null) {
                textView.setText(c5586b.m27241m());
            }
            TextView textView2 = this.f25256s;
            if (textView2 != null) {
                textView2.setText(c5586b.m27220c());
            }
            TextView textView3 = this.f25257t;
            if (textView3 != null) {
                textView3.setText(c5586b.m27224d());
                return;
            }
            return;
        }
        TextView textView4 = this.f25251n;
        if (textView4 != null && this.f25252o != null) {
            textView4.setText(c5586b.m27220c());
            this.f25252o.setText(c5586b.m27224d());
        }
        if (this.f25254q != null) {
            boolean zIsEmpty = TextUtils.isEmpty(c5586b.m27229f());
            TextView textView5 = this.f25254q;
            if (zIsEmpty) {
                textView5.setVisibility(8);
            } else {
                textView5.setVisibility(0);
                this.f25254q.setText(c5586b.m27229f());
            }
        }
        if (Objects.equals(c5586b.m27227e(), this.f25260w)) {
            return;
        }
        String strM27227e = c5586b.m27227e();
        this.f25260w = strM27227e;
        int length = strM27227e.length();
        String str = c5586b.m27235i() + " " + strM27227e + " " + c5586b.m27216b();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#80ffffff")), 0, 2, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#ffffff")), 3, length + 3, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#80ffffff")), length + 4, str.length(), 33);
        TextView textView6 = this.f25253p;
        if (textView6 != null) {
            textView6.setText(spannableStringBuilder);
        }
    }

    /* JADX INFO: renamed from: a0 */
    private void m24493a0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeHighwayN", "unBindVM: ");
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            this.f25261x = false;
            C5590f c5590f = (C5590f) c5978bM34245v.mo25969c(C5590f.class);
            if (c5590f != null) {
                c5590f.m27274d().removeObserver(this.f25262y);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m24494b(C5586b c5586b) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeHighwayN", "updatePanelData: " + c5586b);
        }
        if (this.f25247j == null) {
            return;
        }
        int iM27237j = c5586b.m27237j();
        if (iM27237j == 3) {
            m24495c(c5586b.m27241m());
        } else {
            if (iM27237j != 5) {
                return;
            }
            m24487W();
            m24492a(c5586b);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m24495c(String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("VdrModeGuide", "default highway updateVdrGuideView: ");
        }
        if (this.f25259v == null) {
            m24489Y();
        }
        View view = this.f25249l;
        if (view != null && view.getVisibility() != 8) {
            m37691a(this.f25249l, 8);
        }
        View view2 = this.f25248k;
        if (view2 != null && view2.getVisibility() != 8) {
            m37691a(this.f25248k, 8);
        }
        if (this.f25259v == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f25259v.m35620a(str);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7057b
    /* JADX INFO: renamed from: R */
    public View mo24496R() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMDefaultModeHighwayN", "getCurrentPanelView() mHighwayView:" + this.f25247j);
        }
        return this.f25247j;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7057b
    /* JADX INFO: renamed from: S */
    public int mo24497S() {
        return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_default_top_guide_panel_total_min_height);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7057b
    /* JADX INFO: renamed from: T */
    public boolean mo24498T() {
        return super.mo24498T();
    }

    /* JADX INFO: renamed from: U */
    public void m24499U() {
        mo24431b((Bundle) null);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7057b
    /* JADX INFO: renamed from: e */
    public boolean mo24501e(int i10) {
        return super.mo24501e(i10);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        super.mo23955g();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeHighwayN", "show() - mHighwayViewContainer = " + this.f25247j);
        }
        m24486V();
        this.f25260w = null;
        View view = this.f25247j;
        if (view != null) {
            m37691a(view, 0);
        }
        m24499U();
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.guidepanel.InterfaceC6152a
    /* JADX INFO: renamed from: v */
    public GuidePanelMessage mo24433v() {
        Drawable drawableNewDrawable;
        GuidePanelMessage guidePanelMessage = new GuidePanelMessage();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        guidePanelMessage.setStringBuilder(spannableStringBuilder);
        try {
            drawableNewDrawable = this.f25250m.getDrawable().mutate().getConstantState().newDrawable();
        } catch (Exception e10) {
            e10.printStackTrace();
            drawableNewDrawable = null;
        }
        guidePanelMessage.setIcon(drawableNewDrawable);
        if (m37693a(this.f25248k)) {
            m37692a(this.f25251n, spannableStringBuilder);
            m37692a(this.f25252o, spannableStringBuilder);
            if (m37693a(this.f25254q)) {
                m37692a(this.f25254q, spannableStringBuilder);
            }
            spannableStringBuilder.append("\n");
            m37692a(this.f25253p, spannableStringBuilder);
        }
        if (m37693a(this.f25249l)) {
            spannableStringBuilder.append("沿");
            m37692a(this.f25255r, spannableStringBuilder);
            spannableStringBuilder.append("\n");
            m37692a(this.f25256s, spannableStringBuilder);
            m37692a(this.f25257t, spannableStringBuilder);
        }
        C6869e0 c6869e0 = this.f25259v;
        if (c6869e0 != null && c6869e0.m35624c()) {
            guidePanelMessage.setIcon(m37704c(C4662R.drawable.nsdk_drawable_rg_ic_turn_along));
            m37692a((TextView) this.f25259v.m35623b().findViewById(C4662R.id.bnav_rg_vdr_guide_go_tv), spannableStringBuilder);
            m37692a((TextView) this.f25259v.m35623b().findViewById(C4662R.id.bnav_rg_vdr_go_where_multi_tv), spannableStringBuilder);
            spannableStringBuilder.append("\n");
            m37692a((TextView) this.f25259v.m35623b().findViewById(C4662R.id.bnav_rg_vdr_direction), spannableStringBuilder);
        }
        return guidePanelMessage;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7057b
    /* JADX INFO: renamed from: b */
    public void mo24500b(String str) {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        m24493a0();
        super.mo23860b();
        this.f25260w = null;
        ImageView imageView = this.f25250m;
        if (imageView != null) {
            imageView.setOnClickListener(null);
            this.f25250m = null;
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo24431b(Bundle bundle) {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        m24490Z();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDefaultModeHighwayN", "hide - mHighwayViewContainer = " + this.f25247j);
        }
        m24493a0();
        View view = this.f25247j;
        if (view != null) {
            m37691a(view, 8);
        }
        this.f25260w = null;
    }
}
