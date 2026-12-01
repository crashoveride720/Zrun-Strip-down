package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.ace.EnumC4949c;
import com.baidu.navisdk.p159ui.routeguide.ace.C6727e;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.d */
/* JADX INFO: loaded from: classes3.dex */
public class C6860d extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private C5978b f32717a;

    /* JADX INFO: renamed from: b */
    private String f32718b;

    /* JADX INFO: renamed from: c */
    private RGMMRotatingSpeedView f32719c;

    /* JADX INFO: renamed from: d */
    private TextView f32720d;

    /* JADX INFO: renamed from: e */
    private TextView f32721e;

    /* JADX INFO: renamed from: f */
    private TextView f32722f;

    /* JADX INFO: renamed from: g */
    private TextView f32723g;

    /* JADX INFO: renamed from: h */
    private boolean f32724h;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.d$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32725a;

        static {
            int[] iArr = new int[EnumC4949c.values().length];
            iArr[EnumC4949c.LIGHT_SHOW_REMAIN.ordinal()] = 1;
            iArr[EnumC4949c.LIGHT_PASS.ordinal()] = 2;
            iArr[EnumC4949c.LIGHT_SHOW_PASS_COUNT.ordinal()] = 3;
            iArr[EnumC4949c.LIGHT_SHOW_PASS_COUNT_LABEL.ordinal()] = 4;
            f32725a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6860d(C5978b c5978b, AttributeSet attributeSet, int i10) {
        super(c5978b.mo20774a(), attributeSet, i10);
        c5978b.getClass();
        this.f32717a = c5978b;
        this.f32718b = getClass().getSimpleName();
        mo28874a(this.f32717a);
        View viewFindViewById = findViewById(C4662R.id.speed_view);
        viewFindViewById.getClass();
        this.f32719c = (RGMMRotatingSpeedView) viewFindViewById;
        View viewFindViewById2 = findViewById(C4662R.id.green_light_speed_range);
        viewFindViewById2.getClass();
        this.f32720d = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(C4662R.id.green_light_speed_label);
        viewFindViewById3.getClass();
        this.f32721e = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(C4662R.id.traffic_num);
        viewFindViewById4.getClass();
        this.f32722f = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(C4662R.id.light_num_tip);
        viewFindViewById5.getClass();
        this.f32723g = (TextView) viewFindViewById5;
    }

    /* JADX INFO: renamed from: b */
    private final void m35524b(int i10) {
        if (i10 == 1) {
            this.f32719c.m35412a(i10);
        } else if (i10 == 2) {
            this.f32719c.m35412a(i10);
        } else {
            if (i10 != 3) {
                return;
            }
            this.f32719c.m35412a(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo28873a(int i10, int i11) {
        TextView textView = this.f32720d;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append('~');
        sb2.append(i11);
        textView.setText(sb2.toString());
        if (this.f32720d.getText().length() > 5) {
            boolean zM31110k = C6378a.f29433a.m31110k();
            TextView textView2 = this.f32720d;
            if (zM31110k) {
                textView2.setTextSize(0, mo28872a(C4662R.dimen.nsdk_rg_icar_green_num_small_size));
                return;
            } else {
                textView2.setTextSize(1, 18.0f);
                return;
            }
        }
        boolean zM31110k2 = C6378a.f29433a.m31110k();
        TextView textView3 = this.f32720d;
        if (zM31110k2) {
            textView3.setTextSize(0, mo28872a(C4662R.dimen.nsdk_rg_icar_green_num_big_size));
        } else {
            textView3.setTextSize(1, 20.0f);
        }
    }

    public final boolean getCanAnim() {
        return this.f32724h;
    }

    public int getLayoutId() {
        return C6378a.f29433a.m31110k() ? C4662R.layout.nsdk_layout_rg_icar_smart_traffic_green_light_speed_view : C4662R.layout.nsdk_layout_rg_smart_traffic_green_light_speed_view;
    }

    public final TextView getMGreenLightLabel() {
        return this.f32721e;
    }

    public final TextView getMLightNumTip() {
        return this.f32723g;
    }

    public final TextView getMRangeView() {
        return this.f32720d;
    }

    public final RGMMRotatingSpeedView getMSpeedView() {
        return this.f32719c;
    }

    public final TextView getMTrafficNumView() {
        return this.f32722f;
    }

    public final String getTAG() {
        return this.f32718b;
    }

    public final C5978b getUiContext() {
        return this.f32717a;
    }

    public final void setCanAnim(boolean z10) {
        this.f32724h = z10;
    }

    public final void setMGreenLightLabel(TextView textView) {
        textView.getClass();
        this.f32721e = textView;
    }

    public final void setMLightNumTip(TextView textView) {
        textView.getClass();
        this.f32723g = textView;
    }

    public final void setMRangeView(TextView textView) {
        textView.getClass();
        this.f32720d = textView;
    }

    public final void setMSpeedView(RGMMRotatingSpeedView rGMMRotatingSpeedView) {
        rGMMRotatingSpeedView.getClass();
        this.f32719c = rGMMRotatingSpeedView;
    }

    public final void setMTrafficNumView(TextView textView) {
        textView.getClass();
        this.f32722f = textView;
    }

    public final void setTAG(String str) {
        str.getClass();
        this.f32718b = str;
    }

    public final void setUiContext(C5978b c5978b) {
        c5978b.getClass();
        this.f32717a = c5978b;
    }

    public /* synthetic */ C6860d(C5978b c5978b, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(c5978b, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m35525a(String str, int i10, int i11, int i12) {
        str.getClass();
        int iM33842a = C6727e.f31810a.m33842a(str, i10, i11, i12);
        RGMMRotatingSpeedView.m35411a(this.f32719c, str, null, 2, null);
        m35524b(iM33842a);
    }

    /* JADX INFO: renamed from: a */
    public final void m35526a(String str, EnumC4949c enumC4949c) {
        str.getClass();
        this.f32722f.setText(str);
        int i10 = enumC4949c == null ? -1 : a.f32725a[enumC4949c.ordinal()];
        if (i10 == 1 || i10 == 2) {
            this.f32723g.setText("剩余绿灯");
        } else if (i10 == 3 || i10 == 4) {
            this.f32723g.setText("通过绿灯");
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo28874a(C5978b c5978b) {
        c5978b.getClass();
        C7080b.m37783a(c5978b.mo20774a(), getLayoutId(), this, true);
    }

    /* JADX INFO: renamed from: a */
    public int mo28872a(int i10) {
        return JarUtils.getResources().getDimensionPixelSize(i10);
    }
}
