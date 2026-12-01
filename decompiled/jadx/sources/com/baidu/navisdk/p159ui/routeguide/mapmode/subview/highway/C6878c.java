package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.c */
/* JADX INFO: loaded from: classes3.dex */
public class C6878c extends AbstractC6877b {

    /* JADX INFO: renamed from: f */
    private View f32844f;

    /* JADX INFO: renamed from: g */
    private ImageView f32845g;

    /* JADX INFO: renamed from: h */
    private TextView f32846h;

    /* JADX INFO: renamed from: i */
    private TextView f32847i;

    /* JADX INFO: renamed from: j */
    private TextView f32848j;

    /* JADX INFO: renamed from: k */
    private View f32849k;

    /* JADX INFO: renamed from: l */
    private TextView f32850l;

    /* JADX INFO: renamed from: m */
    private TextView f32851m;

    /* JADX INFO: renamed from: n */
    private TextView f32852n;

    /* JADX INFO: renamed from: o */
    private BNServiceDynaItemView f32853o;

    /* JADX INFO: renamed from: p */
    private ImageView f32854p;

    public C6878c(C5978b c5978b, int i10, ViewGroup viewGroup) {
        super(c5978b, i10, viewGroup);
    }

    /* JADX INFO: renamed from: e */
    private void m35685e(C5249e c5249e) {
        if (c5249e.m24889s() == 1) {
            int i10 = C4662R.drawable.nsdk_drawable_rg_hw_service_toll_station;
            this.f32849k.setVisibility(8);
            this.f32844f.setVisibility(0);
            this.f32845g.setImageDrawable(JarUtils.getResources().getDrawable(i10));
            return;
        }
        if (c5249e.m24887q().size() > 1) {
            this.f32844f.setVisibility(8);
            this.f32849k.setVisibility(0);
            mo35678b(c5249e);
        } else {
            this.f32849k.setVisibility(8);
            this.f32844f.setVisibility(0);
            this.f32845g.setImageDrawable(JarUtils.getResources().getDrawable(m35679c(c5249e)));
        }
    }

    /* JADX INFO: renamed from: f */
    private void m35686f(C5249e c5249e) {
        ImageView imageView = this.f32854p;
        if (imageView != null) {
            imageView.setVisibility(8);
            if (c5249e.m24860c() != null && c5249e.m24860c().m24919e() == 2) {
                this.f32854p.setVisibility(0);
                this.f32854p.setImageResource(C4662R.drawable.bnav_service_status_via_node);
            } else if (c5249e.m24860c() != null && c5249e.m24860c().m24919e() == 4) {
                this.f32854p.setVisibility(0);
                this.f32854p.setImageResource(C4662R.drawable.bnav_service_status_end_node);
            } else if (c5249e.m24893w()) {
                this.f32854p.setVisibility(0);
                this.f32854p.setImageResource(C4662R.drawable.bnav_service_status_alert);
            }
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: a */
    public void mo35669a(View view) {
        this.f32844f = view.findViewById(C4662R.id.bnavi_hw_service_panel_bottom_single_type_panel);
        this.f32849k = view.findViewById(C4662R.id.bnavi_hw_service_bottom_normal_panel);
        this.f32845g = (ImageView) view.findViewById(C4662R.id.bnavi_hw_service_single_type_panel_icon);
        this.f32846h = (TextView) view.findViewById(C4662R.id.bnavi_hw_service_bottom_single_type_panel_remain_dist);
        this.f32847i = (TextView) view.findViewById(C4662R.id.bnavi_rg_hw_service_bottom_gate_panel_unit);
        this.f32848j = (TextView) view.findViewById(C4662R.id.bnavi_hw_service_panel_exit_name);
        this.f32850l = (TextView) view.findViewById(C4662R.id.bnavi_rg_hw_service_bottom_normal_panel_remain_dist);
        this.f32851m = (TextView) view.findViewById(C4662R.id.bnavi_rg_hw_service_bottom_normal_panel_top_unit);
        this.f32852n = (TextView) view.findViewById(C4662R.id.bnavi_rg_hw_service_panel_top_name);
        this.f32853o = (BNServiceDynaItemView) view.findViewById(C4662R.id.bnavi_rg_hw_service_bottom_dyna_view);
        this.f32854p = (ImageView) view.findViewById(C4662R.id.bnavi_rg_hw_service_bottom_normal_panel_top_status);
        m35681f();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: c */
    public String mo35670c() {
        return "BNServiceAreaBottomView";
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: d */
    public void mo35671d(C5249e c5249e) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNServiceAreaBottomView", "updateData-> data = " + c5249e);
        }
        if (m35676a(c5249e)) {
            m35685e(c5249e);
            m35683a(C6885j.m35715a(c5249e));
        }
        m35684a(c5249e.m24885o(), c5249e.m24886p());
        if (this.f32849k.getVisibility() == 0) {
            this.f32853o.m35668a(true, c5249e);
            m35686f(c5249e);
        }
        this.f32840b = c5249e;
    }

    /* JADX INFO: renamed from: h */
    public ViewGroup.MarginLayoutParams m35687h() {
        return this.f32842d ? new ViewGroup.MarginLayoutParams(-2, -2) : new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: e */
    public int mo35672e() {
        boolean zM35682g = m35682g();
        this.f32842d = zM35682g;
        if (zM35682g) {
            return C4662R.layout.nsdk_layout_hw_service_bottom_view;
        }
        return C4662R.layout.nsdk_layout_hw_service_bottom_land_new_view;
    }

    /* JADX INFO: renamed from: a */
    private void m35684a(String str, String str2) {
        if (this.f32849k.getVisibility() == 0) {
            this.f32850l.setText(str);
            this.f32851m.setText(str2);
        } else {
            this.f32846h.setText(str);
            this.f32847i.setText(str2);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m35683a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNServiceAreaBottomView", "updateName: " + str);
        }
        if (this.f32849k.getVisibility() == 0) {
            TextView textView = this.f32852n;
            if (textView != null) {
                textView.setText(str);
                return;
            }
            return;
        }
        TextView textView2 = this.f32848j;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }
}
