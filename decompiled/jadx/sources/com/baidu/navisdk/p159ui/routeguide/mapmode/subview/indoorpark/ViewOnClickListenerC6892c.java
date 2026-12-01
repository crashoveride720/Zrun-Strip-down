package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.indoorpark;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.routeguide.control.C6805f;
import com.baidu.navisdk.p159ui.routeguide.control.C6806g;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.AbstractC6811b;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.indoorpark.c */
/* JADX INFO: loaded from: classes3.dex */
public class ViewOnClickListenerC6892c extends AbstractC7059d implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    private View f32984i;

    /* JADX INFO: renamed from: j */
    private View f32985j;

    /* JADX INFO: renamed from: k */
    private TextView f32986k;

    /* JADX INFO: renamed from: l */
    private TextView f32987l;

    /* JADX INFO: renamed from: m */
    private ViewGroup f32988m;

    /* JADX INFO: renamed from: n */
    private AbstractC6811b f32989n;

    public ViewOnClickListenerC6892c(Context context, ViewGroup viewGroup, AbstractC6811b abstractC6811b) {
        super(context, viewGroup);
        this.f32989n = abstractC6811b;
    }

    /* JADX INFO: renamed from: T */
    private void m35871T() {
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (!m37701O() || (view = this.f32984i) == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) == null) {
            return;
        }
        if (m37700N()) {
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = 0;
        } else {
            marginLayoutParams.leftMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_left);
            marginLayoutParams.rightMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_right);
        }
        this.f32984i.requestLayout();
    }

    /* JADX INFO: renamed from: U */
    private void m35872U() {
        View viewInflate = JarUtils.inflate(this.f34374a, C4662R.layout.nsdk_layout_rg_indoor_park_bottombar, null);
        this.f32984i = viewInflate;
        this.f32985j = viewInflate.findViewById(C4662R.id.bnav_indoor_bottombar_quit_ly);
        this.f32986k = (TextView) this.f32984i.findViewById(C4662R.id.bnav_indoor_bottombar_title_text);
        this.f32987l = (TextView) this.f32984i.findViewById(C4662R.id.bnav_indoor_bottombar_main_text);
        this.f32988m = (ViewGroup) this.f32984i.findViewById(C4662R.id.bnav_indoor_bottombar_stall_status_layout);
        this.f34375b.addView(this.f32984i);
        m35871T();
        this.f32985j.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: R */
    public void m35873R() {
        this.f32988m.setVisibility(8);
        this.f32987l.setVisibility(0);
        boolean zM34488e = C6806g.f32247a.m34488e();
        TextView textView = this.f32986k;
        if (!zM34488e) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        Map<String, C5044f.i1> map = C5044f.m23195c().f24113Y.f24239b;
        String str = "推荐超充位";
        if (map.size() > 0) {
            C5044f.i1 i1Var = map.get("1");
            Objects.requireNonNull(i1Var);
            String str2 = i1Var.f24232a;
            if (!TextUtils.isEmpty(str2)) {
                str = str2;
            }
        }
        this.f32986k.setText(str);
    }

    /* JADX INFO: renamed from: S */
    public void m35874S() {
        this.f32986k.setVisibility(8);
        this.f32987l.setVisibility(8);
        this.f32988m.setVisibility(0);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        View view = this.f32984i;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m35875b(String str) {
        this.f32987l.setText(str);
    }

    /* JADX INFO: renamed from: e */
    public void m35876e(int i10) {
        this.f32986k.setVisibility(i10);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        super.mo23955g();
        if (this.f32984i == null) {
            m35872U();
        }
        this.f32984i.setVisibility(0);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C4662R.id.bnav_indoor_bottombar_quit_ly) {
            C7411b.m39083r().m39087a("3.v.a", "1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
            if (C6805f.f32242a.m34436a()) {
                return;
            }
            this.f32989n.m34533a(!C6813d.m34556K().m34633l());
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        m35871T();
    }
}
