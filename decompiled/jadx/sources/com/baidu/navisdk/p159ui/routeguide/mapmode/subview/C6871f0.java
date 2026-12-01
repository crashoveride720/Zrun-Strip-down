package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.p138vm.C5565n;
import com.baidu.navisdk.pronavi.p154ui.base.C5977a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.f0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6871f0 extends C5977a {

    /* JADX INFO: renamed from: j */
    private TextView f32809j;

    /* JADX INFO: renamed from: k */
    private View f32810k;

    /* JADX INFO: renamed from: l */
    private View f32811l;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.f0$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5565n c5565n = (C5565n) ((C5977a) C6871f0.this).f28207i.mo25969c(C5565n.class);
            if (c5565n == null) {
                return;
            }
            int iM27103d = c5565n.m27103d();
            if (iM27103d == 2) {
                iM27103d = 1;
            } else if (iM27103d == 1) {
                iM27103d = 0;
            } else if (iM27103d == 0) {
                iM27103d = 2;
            }
            c5565n.m27101a(iM27103d);
            C6871f0.this.m35639e(iM27103d);
        }
    }

    public C6871f0(C5978b c5978b, ViewGroup viewGroup, boolean z10) {
        super(c5978b, viewGroup, null);
        this.f32810k = null;
        this.f32811l = null;
        this.f34380g = z10;
        m35633S();
    }

    /* JADX INFO: renamed from: R */
    private Drawable m35632R() {
        return m37700N() ? m37704c(C4662R.drawable.nsdk_rg_selector_common_control_btn_bg) : m37704c(C4662R.drawable.bnav_rg_setting_page_bg);
    }

    /* JADX INFO: renamed from: S */
    private void m35633S() {
        if (this.f32809j != null) {
            return;
        }
        boolean zM37700N = m37700N();
        ViewGroup viewGroup = this.f34375b;
        if (zM37700N) {
            this.f32809j = (TextView) viewGroup.findViewById(C4662R.id.bnav_rg_cp_anolog_change_speed);
        } else {
            this.f32809j = (TextView) viewGroup.findViewById(C4662R.id.bnav_rg_cp_anolog_change_speed_land);
        }
        this.f32810k = this.f34375b.findViewById(C4662R.id.nsdk_rg_left_bucket);
        this.f32811l = this.f34375b.findViewById(C4662R.id.nsdk_rg_right_bucket);
        mo23857a(C7080b.m37800b());
        m35634T();
    }

    /* JADX INFO: renamed from: T */
    private void m35634T() {
        TextView textView = this.f32809j;
        if (textView != null) {
            textView.setOnClickListener(new a());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m35636a(View view) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_anolog_navi_bottom_margin);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams.bottomMargin != dimensionPixelOffset) {
                    marginLayoutParams.bottomMargin = dimensionPixelOffset;
                    view.setLayoutParams(layoutParams);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m35638d(boolean z10) {
        TextView textView = this.f32809j;
        if (textView != null) {
            textView.setVisibility((z10 && BNSettingManager.isAnalogSpeedButtonVisible()) ? 0 : 8);
            if (z10) {
                C5565n c5565n = (C5565n) this.f28207i.mo25969c(C5565n.class);
                m35639e(c5565n != null ? c5565n.m27103d() : 1);
            }
        }
        if (z10) {
            m35636a(this.f32810k);
            m35636a(this.f32811l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m35639e(int i10) {
        TextView textView = this.f32809j;
        if (textView == null) {
            return;
        }
        if (i10 == 0) {
            textView.setText("高速");
        } else if (i10 == 1) {
            textView.setText("中速");
        } else {
            if (i10 != 2) {
                return;
            }
            textView.setText("低速");
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        if (this.f34380g) {
            return false;
        }
        m35638d(true);
        return super.mo23955g();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        m35638d(false);
        super.mo23851a();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        super.mo23854a(viewGroup, i10);
        this.f32809j = null;
        if (C7255b0.m38005s()) {
            m35633S();
            mo23955g();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        TextView textView = this.f32809j;
        if (textView != null) {
            textView.setBackground(m35632R());
        }
    }
}
