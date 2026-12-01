package com.baidu.navisdk.pronavi.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.p138vm.C5486a;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6397a extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private final int f29515a;

    /* JADX INFO: renamed from: b */
    private TextView f29516b;

    /* JADX INFO: renamed from: c */
    private TextView f29517c;

    /* JADX INFO: renamed from: d */
    private TextView f29518d;

    /* JADX INFO: renamed from: e */
    private TextView f29519e;

    /* JADX INFO: renamed from: f */
    private boolean f29520f;

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6397a(Context context, int i10, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        context.getClass();
        this.f29515a = i10;
        if (i10 == 2) {
            C7080b.m37783a(context, C4662R.layout.nsdk_layout_rg_3d_green_light_speed_view_land, this, true);
        } else {
            C7080b.m37783a(context, C4662R.layout.nsdk_layout_rg_3d_green_light_speed_view, this, true);
        }
        C7080b.m37787a(this, C4662R.drawable.bnav_green_light_speed_bg);
        setOrientation(1);
        setGravity(17);
        View viewFindViewById = findViewById(C4662R.id.green_light_speed_range);
        viewFindViewById.getClass();
        this.f29516b = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(C4662R.id.green_light_speed_label);
        viewFindViewById2.getClass();
        this.f29517c = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(C4662R.id.traffic_num);
        viewFindViewById3.getClass();
        this.f29518d = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(C4662R.id.light_num_tip);
        viewFindViewById4.getClass();
        this.f29519e = (TextView) viewFindViewById4;
    }

    /* JADX INFO: renamed from: a */
    public final void m31201a(int i10, int i11) {
        TextView textView = this.f29516b;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append('~');
        sb2.append(i11);
        textView.setText(sb2.toString());
        int i12 = this.f29515a;
        TextView textView2 = this.f29516b;
        if (i12 == 2) {
            int length = textView2.getText().length();
            TextView textView3 = this.f29516b;
            if (length > 5) {
                textView3.setTextSize(1, 15.0f);
                return;
            } else {
                textView3.setTextSize(1, 18.0f);
                return;
            }
        }
        int length2 = textView2.getText().length();
        TextView textView4 = this.f29516b;
        if (length2 > 5) {
            textView4.setTextSize(1, 17.0f);
        } else {
            textView4.setTextSize(1, 20.0f);
        }
    }

    public final boolean getCanAnim() {
        return this.f29520f;
    }

    public final TextView getMGreenLightLabel() {
        return this.f29517c;
    }

    public final TextView getMLightNumTip() {
        return this.f29519e;
    }

    public final TextView getMRangeView() {
        return this.f29516b;
    }

    public final void setCanAnim(boolean z10) {
        this.f29520f = z10;
    }

    public final void setMGreenLightLabel(TextView textView) {
        textView.getClass();
        this.f29517c = textView;
    }

    public final void setMLightNumTip(TextView textView) {
        textView.getClass();
        this.f29519e = textView;
    }

    public final void setMRangeView(TextView textView) {
        textView.getClass();
        this.f29516b = textView;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.widget.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m31202a(C5486a.a aVar) {
        aVar.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGACE3DGreenLightSpeedView", "updateTrafficStatus: " + aVar);
        }
        this.f29518d.setText(aVar.m26699a());
        this.f29519e.setText(aVar.m26703b());
    }

    public /* synthetic */ C6397a(Context context, int i10, AttributeSet attributeSet, int i11, int i12, C15509j c15509j) {
        this(context, i10, (i12 & 4) != 0 ? null : attributeSet, (i12 & 8) != 0 ? 0 : i11);
    }
}
