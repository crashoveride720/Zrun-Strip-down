package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.speed.helper.C6363b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.jar.JarUtils;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p614rp.C18237m;

/* JADX INFO: loaded from: classes3.dex */
public class RGMMRotatingSpeedView extends ConstraintLayout {

    /* JADX INFO: renamed from: a */
    private C5978b f32618a;

    /* JADX INFO: renamed from: b */
    private View f32619b;

    /* JADX INFO: renamed from: c */
    private View f32620c;

    /* JADX INFO: renamed from: d */
    private TextView f32621d;

    /* JADX INFO: renamed from: e */
    private TextView f32622e;

    /* JADX INFO: renamed from: f */
    private final C6363b f32623f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGMMRotatingSpeedView(Context context, AttributeSet attributeSet, int i10, C5978b c5978b) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f32618a = c5978b;
        mo28869a(context, c5978b);
        View viewFindViewById = findViewById(C4662R.id.anim_base);
        viewFindViewById.getClass();
        this.f32620c = viewFindViewById;
        View viewFindViewById2 = findViewById(C4662R.id.circle_bg);
        viewFindViewById2.getClass();
        this.f32619b = viewFindViewById2;
        View viewFindViewById3 = findViewById(C4662R.id.speed_num);
        viewFindViewById3.getClass();
        this.f32621d = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(C4662R.id.speed_unit);
        viewFindViewById4.getClass();
        this.f32622e = (TextView) viewFindViewById4;
        this.f32623f = new C6363b(this, this.f32619b);
        if (attributeSet != null) {
            m35410a(attributeSet);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m35412a(int i10) {
        if (i10 == 1) {
            this.f32620c.setVisibility(8);
            this.f32623f.m30999a();
            this.f32623f.m31000b();
            mo28870a(this.f32619b, C4662R.drawable.bn_rg_ic_3d_speed_normal_inner);
            mo28871a(this.f32621d, C4662R.color.bnav_speed_view_normal_speed_text_color);
            mo28871a(this.f32622e, C4662R.color.bnav_speed_view_normal_speed_text_color);
            return;
        }
        if (i10 == 2) {
            this.f32620c.setVisibility(8);
            this.f32623f.m31000b();
            mo28870a(this.f32619b, C4662R.drawable.bn_rg_ic_3d_speed_green_inner);
            mo28871a(this.f32621d, C4662R.color.bnav_speed_view_ace_perfect_color);
            mo28871a(this.f32622e, C4662R.color.bnav_speed_view_ace_perfect_color);
            this.f32623f.m31001c();
            return;
        }
        if (i10 != 3) {
            return;
        }
        this.f32623f.m30999a();
        mo28870a(this.f32619b, C4662R.drawable.bn_rg_ic_2d_speed_over_inner);
        mo28871a(this.f32621d, C4662R.color.bnav_speed_view_over_speed_text_color);
        mo28871a(this.f32622e, C4662R.color.bnav_speed_view_over_speed_text_color);
        this.f32620c.setVisibility(0);
        this.f32623f.m31002d();
    }

    public int getLayoutId() {
        return C6378a.f29433a.m31110k() ? C4662R.layout.nsdk_layout_rg_icar_green_light_top_speed_part : C4662R.layout.nsdk_layout_rg_green_light_top_speed_part;
    }

    public final View getMCircleBgView() {
        return this.f32619b;
    }

    public final View getMOverSpeedAnimBgView() {
        return this.f32620c;
    }

    public final TextView getMSpeedNumView() {
        return this.f32621d;
    }

    public final TextView getMSpeedUnitView() {
        return this.f32622e;
    }

    public final C5978b getUiContext() {
        return this.f32618a;
    }

    public final void setMCircleBgView(View view) {
        view.getClass();
        this.f32619b = view;
    }

    public final void setMOverSpeedAnimBgView(View view) {
        view.getClass();
        this.f32620c = view;
    }

    public final void setMSpeedNumView(TextView textView) {
        textView.getClass();
        this.f32621d = textView;
    }

    public final void setMSpeedUnitView(TextView textView) {
        textView.getClass();
        this.f32622e = textView;
    }

    public final void setSpeed(String str) {
        str.getClass();
        m35411a(this, str, null, 2, null);
    }

    public final void setUiContext(C5978b c5978b) {
        this.f32618a = c5978b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGMMRotatingSpeedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ RGMMRotatingSpeedView(Context context, AttributeSet attributeSet, int i10, C5978b c5978b, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10, c5978b);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGMMRotatingSpeedView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ RGMMRotatingSpeedView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGMMRotatingSpeedView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, null);
        context.getClass();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RGMMRotatingSpeedView(C5978b c5978b, AttributeSet attributeSet) {
        c5978b.getClass();
        Context contextMo20774a = c5978b.mo20774a();
        contextMo20774a.getClass();
        this(contextMo20774a, attributeSet, 0, c5978b);
    }

    /* JADX INFO: renamed from: a */
    private final void m35410a(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4662R.styleable.RGMMGreenLightSpeedView);
        typedArrayObtainStyledAttributes.getClass();
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.RGMMGreenLightSpeedView_green_light_speed_circle_bg)) {
            mo28870a(this.f32619b, typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.RGMMGreenLightSpeedView_green_light_speed_circle_bg, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    public void mo28869a(Context context, C5978b c5978b) {
        context.getClass();
        C7080b.m37783a(context, getLayoutId(), this, true);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m35411a(RGMMRotatingSpeedView rGMMRotatingSpeedView, String str, String str2, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: setSpeed");
            return;
        }
        if ((i10 & 2) != 0) {
            str2 = "km/h";
        }
        rGMMRotatingSpeedView.m35413a(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m35413a(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f32621d.setLetterSpacing(C15526s.m79938b(str, HttpClient.ENDFLAG) ? LlmConfig.TEMPERATURE_MIN : -0.05f);
        this.f32621d.setText(str);
        this.f32622e.setText(str2);
        this.f32621d.setTextSize(0, mo28868a(str));
    }

    /* JADX INFO: renamed from: a */
    public int mo28868a(String str) {
        str.getClass();
        if (C6378a.f29433a.m31110k()) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_green_text_size);
        }
        if (str.length() > 2) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_new_speed_text_size);
        }
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_28dp);
    }

    /* JADX INFO: renamed from: a */
    public void mo28871a(TextView textView, int i10) {
        textView.getClass();
        C7080b.m37791a(textView, i10);
    }

    /* JADX INFO: renamed from: a */
    public void mo28870a(View view, int i10) {
        view.getClass();
        C7080b.m37787a(view, i10);
    }
}
