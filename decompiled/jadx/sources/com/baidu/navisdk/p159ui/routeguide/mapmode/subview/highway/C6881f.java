package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.f */
/* JADX INFO: loaded from: classes3.dex */
public class C6881f extends AbstractC6877b {

    /* JADX INFO: renamed from: f */
    private TextView f32866f;

    /* JADX INFO: renamed from: g */
    private TextView f32867g;

    /* JADX INFO: renamed from: h */
    private TextView f32868h;

    /* JADX INFO: renamed from: i */
    private int f32869i;

    /* JADX INFO: renamed from: j */
    private int f32870j;

    public C6881f(int i10, C5978b c5978b, int i11, ViewGroup viewGroup) {
        super(c5978b, i10, viewGroup);
        this.f32869i = i11;
        this.f32870j = this.f32843e.m26176A().mo26157a("high_way", C4662R.dimen.nsdk_rg_hw_service_area_bottom_panel_height);
        m35696i();
    }

    /* JADX INFO: renamed from: i */
    private void m35696i() {
        this.f32866f = (TextView) this.f32839a.findViewById(C4662R.id.bnavi_rg_hw_service_panel_exit_or_enter);
        this.f32867g = (TextView) this.f32839a.findViewById(C4662R.id.bnavi_rg_hw_service_panel_exit_code);
        this.f32868h = (TextView) this.f32839a.findViewById(C4662R.id.bnavi_hw_exit_panel_name);
        int color = this.f32869i == 0 ? JarUtils.getResources().getColor(C4662R.color.nsdk_rg_hw_service_exit_code_top) : JarUtils.getResources().getColor(C4662R.color.nsdk_rg_hw_service_exit_code_bottom);
        this.f32866f.setTextColor(color);
        this.f32867g.setTextColor(color);
    }

    /* JADX INFO: renamed from: a */
    public void m35697a(String str) {
        if (this.f32867g != null) {
            boolean zM38228d = C7283p0.m38228d(str);
            TextView textView = this.f32867g;
            if (zM38228d) {
                textView.setVisibility(8);
            } else {
                textView.setText(str);
                this.f32867g.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m35698b(String str) {
        TextView textView = this.f32866f;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m35699c(String str) {
        TextView textView = this.f32868h;
        if (textView != null) {
            if (this.f32869i == 0) {
                textView.setMaxLines(2);
            } else {
                textView.setMaxLines(1);
            }
            this.f32868h.setText(str + " 方向");
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: d */
    public void mo35671d(C5249e c5249e) {
        if (c5249e == null) {
            this.f32840b = null;
            return;
        }
        if (m35676a(c5249e)) {
            if (c5249e.m24889s() == 2) {
                m35698b("入口");
            } else if (c5249e.m24889s() == 3 || c5249e.m24889s() == 5) {
                m35698b("出口");
            }
            boolean z10 = LogUtil.LOGGABLE;
            m35699c(c5249e.m24880j());
            m35697a(c5249e.m24870f());
        }
        this.f32840b = c5249e;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: e */
    public int mo35672e() {
        return C4662R.layout.nsdk_layout_hw_service_exit_view;
    }

    /* JADX INFO: renamed from: h */
    public ViewGroup.MarginLayoutParams m35700h() {
        return this.f32869i == 1 ? new ViewGroup.MarginLayoutParams(-2, this.f32870j) : new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: a */
    public void mo35669a(View view) {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.AbstractC6877b
    /* JADX INFO: renamed from: c */
    public String mo35670c() {
        return "BNServiceAreaExitView";
    }
}
