package com.baidu.navisdk.speed.speedview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.jar.JarUtils;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class BNRotatingSpeedView extends ConstraintLayout {

    /* JADX INFO: renamed from: a */
    private View f29826a;

    /* JADX INFO: renamed from: b */
    private View f29827b;

    /* JADX INFO: renamed from: c */
    private TextView f29828c;

    /* JADX INFO: renamed from: d */
    private TextView f29829d;

    /* JADX INFO: renamed from: e */
    private boolean f29830e;

    /* JADX INFO: renamed from: f */
    private boolean f29831f;

    /* JADX INFO: renamed from: g */
    private AttributeSet f29832g;

    public /* synthetic */ BNRotatingSpeedView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void setCurSpeedColor(int i10) {
        TextView textView = this.f29828c;
        if (textView != null) {
            if (this.f29831f) {
                C7080b.m37791a(textView, i10);
            } else {
                textView.setTextColor(JarUtils.getResources().getColor(i10));
            }
        }
    }

    private final void setSpeedUnitColor(int i10) {
        TextView textView = this.f29829d;
        if (textView != null) {
            if (this.f29831f) {
                C7080b.m37791a(textView, i10);
            } else {
                textView.setTextColor(JarUtils.getResources().getColor(i10));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m31490a(String str, String str2) {
        str.getClass();
        str2.getClass();
        TextView textView = this.f29828c;
        if (textView != null) {
            textView.setLetterSpacing(C15526s.m79938b(str, HttpClient.ENDFLAG) ? LlmConfig.TEMPERATURE_MIN : -0.05f);
        }
        TextView textView2 = this.f29828c;
        if (textView2 != null) {
            textView2.setText(str);
        }
        TextView textView3 = this.f29829d;
        if (textView3 != null) {
            textView3.setText(str2);
        }
        int iM31489a = m31489a(str);
        TextView textView4 = this.f29828c;
        if (textView4 != null) {
            textView4.setTextSize(0, iM31489a);
        }
    }

    public int getLayoutId() {
        return this.f29830e ? C4662R.layout.nsdk_layout_rg_icar_green_light_top_speed_part : C4662R.layout.nsdk_layout_rg_green_light_top_speed_part;
    }

    public final AttributeSet getMAttrs() {
        return this.f29832g;
    }

    public final View getMCircleBgView() {
        return this.f29826a;
    }

    public final View getMOverSpeedAnimBgView() {
        return this.f29827b;
    }

    public final TextView getMSpeedNumView() {
        return this.f29828c;
    }

    public final TextView getMSpeedUnitView() {
        return this.f29829d;
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final void setBg(int i10) {
        if (i10 == 0) {
            C7080b.m37786a(this);
            setBackgroundResource(i10);
        } else if (this.f29831f) {
            C7080b.m37787a(this, i10);
        } else {
            setBackground(JarUtils.getResources().getDrawable(i10, null));
        }
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final void setCircleBg(int i10) {
        View view = this.f29826a;
        if (view != null) {
            if (i10 == 0) {
                C7080b.m37786a(view);
                view.setBackgroundResource(i10);
            } else if (this.f29831f) {
                C7080b.m37787a(view, i10);
            } else {
                view.setBackground(JarUtils.getResources().getDrawable(i10, null));
            }
        }
    }

    public final void setICar(boolean z10) {
        this.f29830e = z10;
    }

    public final void setMAttrs(AttributeSet attributeSet) {
        this.f29832g = attributeSet;
    }

    public final void setMCircleBgView(View view) {
        this.f29826a = view;
    }

    public final void setMOverSpeedAnimBgView(View view) {
        this.f29827b = view;
    }

    public final void setMSpeedNumView(TextView textView) {
        this.f29828c = textView;
    }

    public final void setMSpeedUnitView(TextView textView) {
        this.f29829d = textView;
    }

    public final void setSpeed(String str) {
        str.getClass();
        m31488a(this, str, null, 2, null);
    }

    public final void setSupportNightMode(boolean z10) {
        this.f29831f = z10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNRotatingSpeedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNRotatingSpeedView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNRotatingSpeedView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f29831f = true;
        this.f29832g = attributeSet;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m31488a(BNRotatingSpeedView bNRotatingSpeedView, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "km/h";
        }
        bNRotatingSpeedView.m31490a(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public int m31489a(String str) {
        str.getClass();
        if (this.f29830e) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_green_text_size);
        }
        if (str.length() > 2) {
            return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_new_speed_text_size);
        }
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_28dp);
    }
}
