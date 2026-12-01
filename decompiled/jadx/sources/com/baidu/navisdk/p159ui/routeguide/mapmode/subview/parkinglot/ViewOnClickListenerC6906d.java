package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.parkinglot;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6807h;
import com.baidu.navisdk.p159ui.routeguide.control.C6815k;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6870f;
import com.baidu.navisdk.p159ui.routeguide.model.C6943n;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.parkinglot.d */
/* JADX INFO: loaded from: classes3.dex */
public class ViewOnClickListenerC6906d extends AbstractC6870f implements View.OnClickListener {

    /* JADX INFO: renamed from: e */
    private View f33216e;

    /* JADX INFO: renamed from: f */
    private TextView f33217f;

    /* JADX INFO: renamed from: g */
    private TextView f33218g;

    /* JADX INFO: renamed from: h */
    private RelativeLayout f33219h;

    /* JADX INFO: renamed from: i */
    private ImageView f33220i;

    /* JADX INFO: renamed from: j */
    private Button f33221j;

    /* JADX INFO: renamed from: k */
    private Button f33222k;

    /* JADX INFO: renamed from: l */
    private C6943n f33223l;

    /* JADX INFO: renamed from: m */
    private String f33224m;

    /* JADX INFO: renamed from: n */
    private View f33225n;

    public ViewOnClickListenerC6906d(String str, C6943n c6943n) {
        this.f32821a = 1007;
        this.f33223l = c6943n;
        this.f33224m = str;
        m36096r();
    }

    /* JADX INFO: renamed from: a */
    private void m36095a(TextView... textViewArr) {
        for (TextView textView : textViewArr) {
            if (C7283p0.m38228d(textView.getText().toString())) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private void m36096r() {
        View viewM37781a = C7080b.m37781a(C6784b.m34169g0().m34220c(), C4662R.layout.nsdk_layout_dest_reminder_dest_arrive_card);
        this.f33216e = viewM37781a;
        if (viewM37781a != null) {
            this.f33219h = (RelativeLayout) viewM37781a.findViewById(C4662R.id.dest_street_image_layout);
            this.f33220i = (ImageView) this.f33216e.findViewById(C4662R.id.iv_icon);
            this.f33217f = (TextView) this.f33216e.findViewById(C4662R.id.tv_main_title);
            this.f33218g = (TextView) this.f33216e.findViewById(C4662R.id.tv_sub_title);
            this.f33221j = (Button) this.f33216e.findViewById(C4662R.id.nsdk_nearby_park_btn);
            this.f33222k = (Button) this.f33216e.findViewById(C4662R.id.nsdk_finish_navi_btn);
            this.f33225n = this.f33216e.findViewById(C4662R.id.tv_arrive_label);
            this.f33221j.setOnClickListener(this);
            this.f33222k.setOnClickListener(this);
            this.f33221j.setVisibility(0);
            this.f33221j.setText("结束导航");
            this.f33222k.setText("更多车位");
            this.f33220i.setImageDrawable(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_ic_dest_arrive_reminder));
            this.f33220i.setVisibility(0);
            this.f33225n.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: s */
    private void m36097s() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("refreshData -> mStall = ");
            C6943n c6943n = this.f33223l;
            sb2.append(c6943n == null ? "null" : c6943n.toString());
            sb2.append(", mRootView = ");
            sb2.append(this.f33216e);
            enumC7268i.m38122e("RGMoreIndoorCarStallCard", sb2.toString());
        }
        if (this.f33216e == null || this.f33223l == null) {
            return;
        }
        this.f33219h.setVisibility(8);
        this.f33217f.setText(this.f33224m);
        this.f33218g.setText(this.f33223l.m36658d());
        m36095a(new TextView[0]);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: d */
    public RelativeLayout.LayoutParams mo35432d() {
        int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_toolbox_margin_left);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (!C6828x.m34987a().m35163G0()) {
            layoutParams.width = C6807h.m34492i().m34498b();
        }
        layoutParams.setMargins(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        return layoutParams;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: e */
    public View mo35433e() {
        return this.f33216e;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: h */
    public void mo35434h() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6870f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: j */
    public void mo35435j() {
        super.mo35435j();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMoreIndoorCarStallCard", "onHide!");
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6870f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: k */
    public void mo35436k() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMoreIndoorCarStallCard", "onShow! isBackgroundNavi = " + C6784b.m34169g0().m34174D() + ", mRootView = " + this.f33216e);
        }
        if (this.f33216e == null) {
            C6784b.m34169g0().m34219b0();
            return;
        }
        super.mo35436k();
        C6807h.m34492i().m34497a(true);
        m36097s();
        C7411b.m39083r().m39087a("3.y.7", "1", null, null);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6870f
    /* JADX INFO: renamed from: n */
    public void mo35628n() {
        super.mo35628n();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMoreIndoorCarStallCard", "onAutoHideCard!");
        }
        C6784b.m34169g0().m34219b0();
        C7411b.m39083r().m39087a("3.p.2", null, null, "");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        mo35630p();
        if (view.getId() == C4662R.id.nsdk_finish_navi_btn) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMoreIndoorCarStallCard", "clickLeftBtn ->");
            }
            C6815k.m34664g().m34675f();
            C6813d.m34556K().m34616b(false);
            C7411b.m39083r().m39087a("3.y.7", null, "1", null);
            return;
        }
        if (view.getId() == C4662R.id.nsdk_nearby_park_btn) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGMoreIndoorCarStallCard", "clickRightBtn ->");
            }
            C6813d.m34556K().m34533a(true);
            C7411b.m39083r().m39087a("3.y.7", null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6870f
    /* JADX INFO: renamed from: q */
    public boolean mo35631q() {
        return true;
    }
}
