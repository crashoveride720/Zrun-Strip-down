package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.C0762c1;
import bg.InterfaceC1600a;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.zijun.voicelib.llm.LlmConfig;
import p333ff.C13670a;
import p681vf.C19501i;

/* JADX INFO: loaded from: classes4.dex */
public class SnackbarContentLayout extends LinearLayout implements InterfaceC1600a {

    /* JADX INFO: renamed from: a */
    public TextView f63507a;

    /* JADX INFO: renamed from: b */
    public Button f63508b;

    /* JADX INFO: renamed from: c */
    public final TimeInterpolator f63509c;

    /* JADX INFO: renamed from: d */
    public int f63510d;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63509c = C19501i.m93684g(context, R$attr.motionEasingEmphasizedInterpolator, C13670a.f76474b);
    }

    /* JADX INFO: renamed from: c */
    public static void m61041c(View view, int i10, int i11) {
        if (C0762c1.m3985V(view)) {
            C0762c1.m3957C0(view, C0762c1.m3962F(view), i10, C0762c1.m3960E(view), i11);
        } else {
            view.setPadding(view.getPaddingLeft(), i10, view.getPaddingRight(), i11);
        }
    }

    @Override // bg.InterfaceC1600a
    /* JADX INFO: renamed from: a */
    public void mo8290a(int i10, int i11) {
        this.f63507a.setAlpha(LlmConfig.TEMPERATURE_MIN);
        long j10 = i11;
        long j11 = i10;
        this.f63507a.animate().alpha(1.0f).setDuration(j10).setInterpolator(this.f63509c).setStartDelay(j11).start();
        if (this.f63508b.getVisibility() == 0) {
            this.f63508b.setAlpha(LlmConfig.TEMPERATURE_MIN);
            this.f63508b.animate().alpha(1.0f).setDuration(j10).setInterpolator(this.f63509c).setStartDelay(j11).start();
        }
    }

    @Override // bg.InterfaceC1600a
    /* JADX INFO: renamed from: b */
    public void mo8291b(int i10, int i11) {
        this.f63507a.setAlpha(1.0f);
        long j10 = i11;
        long j11 = i10;
        this.f63507a.animate().alpha(LlmConfig.TEMPERATURE_MIN).setDuration(j10).setInterpolator(this.f63509c).setStartDelay(j11).start();
        if (this.f63508b.getVisibility() == 0) {
            this.f63508b.setAlpha(1.0f);
            this.f63508b.animate().alpha(LlmConfig.TEMPERATURE_MIN).setDuration(j10).setInterpolator(this.f63509c).setStartDelay(j11).start();
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m61042d(int i10, int i11, int i12) {
        boolean z10;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f63507a.getPaddingTop() == i11 && this.f63507a.getPaddingBottom() == i12) {
            return z10;
        }
        m61041c(this.f63507a, i11, i12);
        return true;
    }

    public Button getActionView() {
        return this.f63508b;
    }

    public TextView getMessageView() {
        return this.f63507a;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f63507a = (TextView) findViewById(R$id.snackbar_text);
        this.f63508b = (Button) findViewById(R$id.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.design_snackbar_padding_vertical);
        Layout layout = this.f63507a.getLayout();
        boolean z10 = layout != null && layout.getLineCount() > 1;
        if (!z10 || this.f63510d <= 0 || this.f63508b.getMeasuredWidth() <= this.f63510d) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!m61042d(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!m61042d(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i10, i11);
    }

    public void setMaxInlineActionWidth(int i10) {
        this.f63510d = i10;
    }
}
