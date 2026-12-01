package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.i */
/* JADX INFO: loaded from: classes3.dex */
public class C6884i extends AbstractC6877b {

    /* JADX INFO: renamed from: f */
    private ImageView f32885f;

    /* JADX INFO: renamed from: g */
    private TextView f32886g;

    /* JADX INFO: renamed from: h */
    private TextView f32887h;

    /* JADX INFO: renamed from: i */
    private TextView f32888i;

    public C6884i(C5978b c5978b, int i10, ViewGroup viewGroup) {
        super(c5978b, i10, viewGroup);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: a */
    public void mo35669a(View view) {
        this.f32885f = (ImageView) this.f32839a.findViewById(C4662R.id.bnavi_hw_service_panel_top_icon);
        this.f32886g = (TextView) this.f32839a.findViewById(C4662R.id.bnavi_hw_service_panel_top_remain_dist);
        this.f32887h = (TextView) this.f32839a.findViewById(C4662R.id.bnavi_hw_service_panel_exit_name);
        this.f32888i = (TextView) this.f32839a.findViewById(C4662R.id.bnavi_hw_service_panel_top_unit);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: c */
    public String mo35670c() {
        return "BNServiceAreaSingleTypeView";
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: d */
    public void mo35671d(C5249e c5249e) {
        if (c5249e == null) {
            return;
        }
        if (this.f32885f == null || this.f32886g == null || this.f32887h == null || this.f32888i == null) {
            LogUtil.m37974e("BNServiceAreaSingleTypeView", "pullAllServiceAreaDatas-> mServiceIconView == null || mDistView == null || mServiceNameView == null");
            return;
        }
        if (m35676a(c5249e)) {
            this.f32887h.setText(C6885j.m35715a(c5249e));
            this.f32885f.setImageResource(m35679c(c5249e));
        }
        this.f32886g.setText(c5249e.m24885o());
        this.f32888i.setText(c5249e.m24886p());
        this.f32840b = c5249e;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: e */
    public int mo35672e() {
        boolean zM35682g = m35682g();
        this.f32842d = zM35682g;
        return zM35682g ? C4662R.layout.nsdk_layout_hw_service_single_type_view : C4662R.layout.nsdk_layout_hw_service_single_type_land_new_view;
    }

    /* JADX INFO: renamed from: h */
    public ViewGroup.MarginLayoutParams m35713h() {
        return this.f32842d ? new ViewGroup.MarginLayoutParams(-2, -2) : new ViewGroup.MarginLayoutParams(-1, this.f32843e.m26176A().mo26157a("high_way", C4662R.dimen.nsdk_rg_hw_service_area_panel_land_top_single_height));
    }
}
