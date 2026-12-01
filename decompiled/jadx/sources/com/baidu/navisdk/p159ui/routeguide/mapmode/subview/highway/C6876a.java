package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6876a extends AbstractC6877b {

    /* JADX INFO: renamed from: f */
    private TextView f32835f;

    /* JADX INFO: renamed from: g */
    private TextView f32836g;

    /* JADX INFO: renamed from: h */
    private int f32837h;

    /* JADX INFO: renamed from: i */
    private int f32838i;

    public C6876a(C5978b c5978b, int i10, int i11, ViewGroup viewGroup, ViewOnClickListenerC6887l.f fVar) {
        super(c5978b, i11, viewGroup);
        this.f32838i = i10;
        this.f32837h = c5978b.m26176A().mo26157a("high_way", C4662R.dimen.nsdk_rg_hw_service_area_bottom_panel_height);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: a */
    public void mo35669a(View view) {
        this.f32835f = (TextView) view.findViewById(C4662R.id.bnavi_rg_direction_name);
        this.f32836g = (TextView) view.findViewById(C4662R.id.bnavi_rg_direction_code);
        this.f32836g.setTextColor(this.f32838i == 0 ? JarUtils.getResources().getColor(C4662R.color.nsdk_rg_hw_service_exit_code_top) : JarUtils.getResources().getColor(C4662R.color.nsdk_rg_hw_service_exit_code_bottom));
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: c */
    public String mo35670c() {
        return "BNDirectionBoardView";
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: d */
    public void mo35671d(C5249e c5249e) {
        if (c5249e == null) {
            this.f32840b = null;
            return;
        }
        if (this.f32835f == null || this.f32836g == null) {
            return;
        }
        if (m35676a(c5249e)) {
            int i10 = 2;
            if (this.f32836g != null) {
                boolean zM38228d = C7283p0.m38228d(c5249e.m24870f());
                TextView textView = this.f32836g;
                if (zM38228d) {
                    textView.setVisibility(8);
                    i10 = 3;
                } else {
                    textView.setVisibility(0);
                    this.f32836g.setText("出口 " + c5249e.m24870f());
                }
                if (this.f32838i == 1) {
                    i10--;
                }
            }
            TextView textView2 = this.f32835f;
            if (textView2 != null) {
                textView2.setMaxLines(i10);
                this.f32835f.setText(String.format("%s 方向", c5249e.m24880j()));
            }
        }
        this.f32840b = c5249e;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: e */
    public int mo35672e() {
        return C4662R.layout.nsdk_layout_direction_area_view;
    }

    /* JADX INFO: renamed from: h */
    public ViewGroup.MarginLayoutParams m35673h() {
        return this.f32838i == 1 ? new ViewGroup.MarginLayoutParams(-2, this.f32837h) : new ViewGroup.MarginLayoutParams(-2, -2);
    }
}
