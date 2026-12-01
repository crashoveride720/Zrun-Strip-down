package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.e */
/* JADX INFO: loaded from: classes3.dex */
public class C6880e extends AbstractC6877b {

    /* JADX INFO: renamed from: f */
    private TextView f32862f;

    /* JADX INFO: renamed from: g */
    private TextView f32863g;

    /* JADX INFO: renamed from: h */
    private TextView f32864h;

    /* JADX INFO: renamed from: i */
    private TextView f32865i;

    public C6880e(C5978b c5978b, int i10, ViewGroup viewGroup) {
        super(c5978b, i10, viewGroup);
    }

    /* JADX INFO: renamed from: e */
    private void m35693e(C5249e c5249e) {
        TextView textView;
        String str;
        C5249e c5249e2 = this.f32840b;
        C4878b c4878b = c5249e2 != null ? (C4878b) c5249e2.m24849a("charge_station_info", null) : null;
        C4878b c4878b2 = c5249e != null ? (C4878b) c5249e.m24849a("charge_station_info", null) : null;
        int iM22120c = c4878b == null ? 0 : c4878b.m22088e().m22120c() + c4878b.m22088e().m22129g();
        int iM22120c2 = c4878b2 == null ? 0 : c4878b2.m22088e().m22120c() + c4878b2.m22088e().m22129g();
        int iM22123d = c4878b2 == null ? 0 : c4878b2.m22088e().m22123d() + c4878b2.m22088e().m22131h();
        if ((iM22120c != iM22120c2 || c4878b == null) && (textView = this.f32865i) != null) {
            textView.setVisibility(0);
            if (iM22120c2 <= 0) {
                str = "充电桩 共" + iM22123d + "个";
            } else {
                str = "充电桩 空" + iM22120c2 + "个";
            }
            this.f32865i.setText(str);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m35694f(C5249e c5249e) {
        C5249e c5249e2 = this.f32840b;
        C4878b c4878b = c5249e2 != null ? (C4878b) c5249e2.m24849a("charge_station_info", null) : null;
        C4878b c4878b2 = c5249e != null ? (C4878b) c5249e.m24849a("charge_station_info", null) : null;
        String strM22127f = c4878b == null ? "" : c4878b.m22088e().m22127f();
        String strM22127f2 = c4878b2 == null ? "" : c4878b2.m22088e().m22127f();
        String strM22098l = c4878b == null ? "" : c4878b.m22098l();
        String strM22098l2 = c4878b2 != null ? c4878b2.m22098l() : "";
        if (!TextUtils.isEmpty(strM22127f)) {
            strM22098l = strM22127f + " · " + strM22098l;
        }
        if (!TextUtils.isEmpty(strM22127f2)) {
            strM22098l2 = strM22127f2 + " · " + strM22098l2;
        }
        if (c4878b == null || !TextUtils.equals(strM22098l, strM22098l2)) {
            this.f32862f.setText(strM22098l2);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: a */
    public void mo35669a(View view) {
        this.f32862f = (TextView) this.f32839a.findViewById(C4662R.id.bnavi_rg_hw_service_panel_name);
        this.f32863g = (TextView) this.f32839a.findViewById(C4662R.id.bnavi_rg_hw_service_panel_top_remain_dist);
        this.f32864h = (TextView) this.f32839a.findViewById(C4662R.id.bnavi_rg_hw_service_panel_top_unit);
        this.f32865i = (TextView) this.f32839a.findViewById(C4662R.id.bnavi_rg_hw_service_panel_change_station_count);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: c */
    public String mo35670c() {
        return "BNServiceAreaChargeView";
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: d */
    public void mo35671d(C5249e c5249e) {
        if (c5249e == null) {
            return;
        }
        if (this.f32863g == null || this.f32864h == null) {
            LogUtil.m37974e("BNServiceAreaChargeView", "pullAllServiceAreaDatas-> view为null！return");
            return;
        }
        m35694f(c5249e);
        m35692a(c5249e.m24885o(), c5249e.m24886p());
        m35693e(c5249e);
        this.f32840b = c5249e;
    }

    /* JADX INFO: renamed from: h */
    public ViewGroup.MarginLayoutParams m35695h() {
        if (this.f32842d) {
            return null;
        }
        return new ViewGroup.MarginLayoutParams(-1, this.f32843e.m26176A().mo26157a("high_way", C4662R.dimen.nsdk_rg_hw_service_area_panel_land_top_normal_height));
    }

    /* JADX INFO: renamed from: a */
    private void m35692a(String str, String str2) {
        this.f32863g.setText(str);
        this.f32864h.setText(str2);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: e */
    public int mo35672e() {
        boolean zM35682g = m35682g();
        this.f32842d = zM35682g;
        if (zM35682g) {
            return C4662R.layout.nsdk_layout_hw_service_charge_view;
        }
        return C4662R.layout.nsdk_layout_hw_service_charge_land_view;
    }
}
