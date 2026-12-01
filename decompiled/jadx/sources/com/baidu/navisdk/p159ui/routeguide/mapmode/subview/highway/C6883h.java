package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.h */
/* JADX INFO: loaded from: classes3.dex */
public class C6883h extends AbstractC6877b {

    /* JADX INFO: renamed from: f */
    private TextView f32878f;

    /* JADX INFO: renamed from: g */
    private TextView f32879g;

    /* JADX INFO: renamed from: h */
    private TextView f32880h;

    /* JADX INFO: renamed from: i */
    private View f32881i;

    /* JADX INFO: renamed from: j */
    private ImageView f32882j;

    /* JADX INFO: renamed from: k */
    private BNServiceDynaItemView f32883k;

    /* JADX INFO: renamed from: l */
    private final Set<String> f32884l;

    public C6883h(C5978b c5978b, int i10, ViewGroup viewGroup, ViewOnClickListenerC6887l.f fVar) {
        super(c5978b, i10, viewGroup);
        this.f32884l = new HashSet();
    }

    /* JADX INFO: renamed from: e */
    private void m35709e(C5249e c5249e) {
        if (this.f32884l.contains(c5249e.m24878i()) || c5249e.m24860c() == null) {
            return;
        }
        C7411b.m39083r().m39086a("11.0.2.1635", String.valueOf(c5249e.m24860c().m24913c()), m35710f(c5249e));
        this.f32884l.add(c5249e.m24878i());
    }

    /* JADX INFO: renamed from: f */
    private String m35710f(C5249e c5249e) {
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

    /* JADX INFO: renamed from: g */
    private void m35711g(C5249e c5249e) {
        ImageView imageView = this.f32882j;
        if (imageView != null) {
            imageView.setVisibility(8);
            if (c5249e.m24860c() != null && c5249e.m24860c().m24919e() == 2) {
                this.f32882j.setVisibility(0);
                this.f32882j.setImageResource(C4662R.drawable.bnav_service_status_via_node);
            } else if (c5249e.m24860c() != null && c5249e.m24860c().m24919e() == 4) {
                this.f32882j.setVisibility(0);
                this.f32882j.setImageResource(C4662R.drawable.bnav_service_status_end_node);
            } else if (c5249e.m24893w()) {
                this.f32882j.setVisibility(0);
                this.f32882j.setImageResource(C4662R.drawable.bnav_service_status_alert);
            }
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: a */
    public void mo35669a(View view) {
        m35681f();
        this.f32878f = (TextView) this.f32839a.findViewById(C4662R.id.bnavi_rg_hw_service_panel_top_name);
        this.f32879g = (TextView) this.f32839a.findViewById(C4662R.id.bnavi_rg_hw_service_panel_top_remain_dist);
        this.f32880h = (TextView) this.f32839a.findViewById(C4662R.id.bnavi_rg_hw_service_panel_top_unit);
        this.f32881i = this.f32839a.findViewById(C4662R.id.nsdk_layout_hw_service_no_charge_station_layout);
        this.f32883k = (BNServiceDynaItemView) this.f32839a.findViewById(C4662R.id.bnavi_rg_hw_service_dyna_view);
        this.f32882j = (ImageView) this.f32839a.findViewById(C4662R.id.bnavi_rg_hw_service_panel_top_status);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: c */
    public String mo35670c() {
        return "BNServiceAreaNormalView";
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: d */
    public void mo35671d(C5249e c5249e) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNServiceAreaNormalView", "updateData-> data = " + c5249e);
        }
        if (c5249e == null) {
            return;
        }
        m35709e(c5249e);
        if (this.f32878f == null || this.f32879g == null || this.f32880h == null) {
            LogUtil.m37974e("BNServiceAreaNormalView", "updateData-> view为null！return");
            return;
        }
        if (m35676a(c5249e)) {
            m35707a(C6885j.m35715a(c5249e));
            mo35678b(c5249e);
        }
        m35708a(c5249e.m24885o(), c5249e.m24886p());
        if (this.f32881i != null) {
            if (!C5369b.m25766i().mo21374g() || c5249e.m24859b(2)) {
                this.f32881i.setVisibility(8);
            } else {
                this.f32881i.setVisibility(0);
            }
        }
        m35711g(c5249e);
        this.f32883k.m35668a(false, c5249e);
        this.f32840b = c5249e;
    }

    /* JADX INFO: renamed from: h */
    public ViewGroup.MarginLayoutParams m35712h() {
        if (this.f32842d) {
            return null;
        }
        return new ViewGroup.MarginLayoutParams(-1, this.f32843e.m26176A().mo26157a("high_way", C4662R.dimen.nsdk_rg_hw_service_area_panel_land_top_normal_height));
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: e */
    public int mo35672e() {
        boolean zM35682g = m35682g();
        this.f32842d = zM35682g;
        if (zM35682g) {
            return C4662R.layout.nsdk_layout_hw_service_normal_view;
        }
        return C4662R.layout.nsdk_layout_hw_service_normal_land_new_view;
    }

    /* JADX INFO: renamed from: a */
    private void m35707a(String str) {
        this.f32878f.setText(str);
    }

    /* JADX INFO: renamed from: a */
    private void m35708a(String str, String str2) {
        this.f32879g.setText(str);
        this.f32880h.setText(str2);
    }
}
