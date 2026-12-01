package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.d */
/* JADX INFO: loaded from: classes3.dex */
public class C6879d extends AbstractC6877b {

    /* JADX INFO: renamed from: f */
    private TextView f32855f;

    /* JADX INFO: renamed from: g */
    private TextView f32856g;

    /* JADX INFO: renamed from: h */
    private TextView f32857h;

    /* JADX INFO: renamed from: i */
    private TextView f32858i;

    /* JADX INFO: renamed from: j */
    private ImageView f32859j;

    /* JADX INFO: renamed from: k */
    private C5978b f32860k;

    /* JADX INFO: renamed from: l */
    private ViewOnClickListenerC6887l.f f32861l;

    public C6879d(C5978b c5978b, int i10, ViewGroup viewGroup, ViewOnClickListenerC6887l.f fVar) {
        super(c5978b, i10, viewGroup);
        this.f32860k = c5978b;
        this.f32861l = fVar;
    }

    /* JADX INFO: renamed from: e */
    private void m35690e(C5249e c5249e) {
        TextView textView;
        String str;
        TextView textView2;
        C5249e c5249e2 = this.f32840b;
        C4878b c4878b = c5249e2 != null ? (C4878b) c5249e2.m24849a("charge_station_info", null) : null;
        C4878b c4878b2 = c5249e != null ? (C4878b) c5249e.m24849a("charge_station_info", null) : null;
        int dimensionPixelSize = 0;
        int iM22120c = c4878b == null ? 0 : c4878b.m22088e().m22120c() + c4878b.m22088e().m22129g();
        int iM22120c2 = c4878b2 == null ? 0 : c4878b2.m22088e().m22120c() + c4878b2.m22088e().m22129g();
        int iM22123d = c4878b2 == null ? 0 : c4878b2.m22088e().m22123d() + c4878b2.m22088e().m22131h();
        if ((iM22120c != iM22120c2 || c4878b == null) && (textView = this.f32858i) != null) {
            textView.setVisibility(0);
            if (iM22120c2 <= 0) {
                str = "充电桩·" + iM22123d + "个";
            } else {
                str = "充电桩·空" + iM22120c2;
            }
            this.f32858i.setText(str);
            int iM35812b = (((this.f32861l.m35812b(this.f32860k.m26176A(), this.f32842d) - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_hw_service_area_port_left_margin)) - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_hw_service_area_panel_cs_label_icon_size)) - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_hw_service_area_panel_cs_icon_padding_left)) - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_6dp);
            if (this.f32859j != null) {
                if (!this.f32842d || C7089k.m37847a(this.f32858i, iM35812b, str)) {
                    this.f32859j.setVisibility(0);
                } else {
                    this.f32859j.setVisibility(8);
                    dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_hw_service_area_panel_cs_label_padding_h);
                }
            }
            TextView textView3 = this.f32858i;
            ViewGroup.MarginLayoutParams marginLayoutParams = textView3 != null ? (ViewGroup.MarginLayoutParams) textView3.getLayoutParams() : null;
            if (marginLayoutParams != null && marginLayoutParams.leftMargin != dimensionPixelSize && dimensionPixelSize != 0 && (textView2 = this.f32858i) != null) {
                marginLayoutParams.leftMargin = dimensionPixelSize;
                textView2.requestLayout();
            }
        }
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (this.f32858i == null || interfaceC4704lM21161k == null || interfaceC4704lM21161k.mo20017m()) {
            return;
        }
        this.f32858i.setVisibility(8);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: a */
    public void mo35669a(View view) {
        m35681f();
        this.f32855f = (TextView) this.f32839a.findViewById(C4662R.id.bnavi_rg_hw_service_panel_top_name);
        this.f32856g = (TextView) this.f32839a.findViewById(C4662R.id.bnavi_rg_hw_service_panel_top_remain_dist);
        this.f32857h = (TextView) this.f32839a.findViewById(C4662R.id.bnavi_rg_hw_service_panel_top_unit);
        this.f32858i = (TextView) this.f32839a.findViewById(C4662R.id.bnavi_rg_hw_service_panel_change_station_count);
        this.f32859j = (ImageView) this.f32839a.findViewById(C4662R.id.service_charge_icon);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: b */
    public void mo35678b(C5249e c5249e) {
        int iM24889s = c5249e.m24889s();
        ArrayList arrayList = new ArrayList(c5249e.m24887q());
        C6885j.d dVar = C6784b.m34169g0().m34181K() ? C6885j.f32890b : C6885j.f32889a;
        if (iM24889s == 7) {
            arrayList.remove((Object) 2);
        }
        C6885j.m35716a(arrayList, this.f32841c, dVar);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: c */
    public String mo35670c() {
        return "BNServiceAreaChargeServiceView";
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: d */
    public void mo35671d(C5249e c5249e) {
        if (c5249e == null) {
            return;
        }
        if (this.f32855f == null || this.f32856g == null || this.f32857h == null) {
            LogUtil.m37974e("BNServiceAreaChargeServiceView", "pullAllServiceAreaDatas-> view为null！return");
            return;
        }
        if (m35676a(c5249e)) {
            m35688a(C6885j.m35715a(c5249e));
            mo35678b(c5249e);
        }
        m35689a(c5249e.m24885o(), c5249e.m24886p());
        m35690e(c5249e);
        this.f32840b = c5249e;
    }

    /* JADX INFO: renamed from: h */
    public ViewGroup.MarginLayoutParams m35691h() {
        if (this.f32842d) {
            return null;
        }
        return new ViewGroup.MarginLayoutParams(-1, this.f32843e.m26176A().mo26157a("high_way", C4662R.dimen.nsdk_rg_hw_service_area_panel_land_top_normal_height));
    }

    /* JADX INFO: renamed from: a */
    private void m35688a(String str) {
        this.f32855f.setText(str);
    }

    /* JADX INFO: renamed from: a */
    private void m35689a(String str, String str2) {
        this.f32856g.setText(str);
        this.f32857h.setText(str2);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: e */
    public int mo35672e() {
        boolean zM35682g = m35682g();
        this.f32842d = zM35682g;
        if (zM35682g) {
            return C4662R.layout.nsdk_layout_hw_service_charge_service_view;
        }
        return C4662R.layout.nsdk_layout_hw_service_charge_service_land_view;
    }
}
