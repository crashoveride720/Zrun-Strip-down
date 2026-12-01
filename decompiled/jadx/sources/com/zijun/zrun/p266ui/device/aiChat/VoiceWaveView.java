package com.zijun.zrun.p266ui.device.aiChat;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.p266ui.device.aiChat.VoiceWaveView;
import kotlin.jvm.internal.C15509j;
import ro.AbstractC18202c;
import to.C18912h;

/* JADX INFO: loaded from: classes5.dex */
public final class VoiceWaveView extends View {

    /* JADX INFO: renamed from: a */
    public final Paint f69823a;

    /* JADX INFO: renamed from: b */
    public final int f69824b;

    /* JADX INFO: renamed from: c */
    public final float[] f69825c;

    /* JADX INFO: renamed from: d */
    public final float[] f69826d;

    /* JADX INFO: renamed from: e */
    public final float[] f69827e;

    /* JADX INFO: renamed from: f */
    public float f69828f;

    /* JADX INFO: renamed from: g */
    public ValueAnimator f69829g;

    /* JADX INFO: renamed from: h */
    public boolean f69830h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceWaveView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStrokeWidth(4.0f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.FILL);
        this.f69823a = paint;
        this.f69824b = 30;
        float[] fArr = new float[30];
        for (int i11 = 0; i11 < 30; i11++) {
            fArr[i11] = (AbstractC18202c.f93315a.mo88497c() * 0.6f) + 0.4f;
        }
        this.f69825c = fArr;
        int i12 = this.f69824b;
        float[] fArr2 = new float[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            fArr2[i13] = AbstractC18202c.f93315a.mo88497c() * 2.0f * 3.1415927f;
        }
        this.f69826d = fArr2;
        int i14 = this.f69824b;
        float[] fArr3 = new float[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            fArr3[i15] = AbstractC18202c.f93315a.mo88504f(1, 4);
        }
        this.f69827e = fArr3;
    }

    /* JADX INFO: renamed from: a */
    public static void m67209a(VoiceWaveView voiceWaveView, ValueAnimator valueAnimator) {
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        voiceWaveView.f69828f = ((Float) animatedValue).floatValue();
        voiceWaveView.invalidate();
    }

    /* JADX INFO: renamed from: b */
    public final void m67210b() {
        m67212d();
        int length = this.f69825c.length;
        for (int i10 = 0; i10 < length; i10++) {
            float[] fArr = this.f69825c;
            AbstractC18202c.a aVar = AbstractC18202c.f93315a;
            fArr[i10] = (aVar.mo88497c() * 0.6f) + 0.4f;
            this.f69826d[i10] = aVar.mo88497c() * 2.0f * 3.1415927f;
            this.f69827e[i10] = aVar.mo88504f(1, 4);
        }
        invalidate();
    }

    /* JADX INFO: renamed from: c */
    public final void m67211c() {
        if (this.f69830h) {
            return;
        }
        this.f69830h = true;
        ValueAnimator valueAnimator = this.f69829g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 6.2831855f);
        valueAnimatorOfFloat.setDuration(2000L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: fm.s
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                VoiceWaveView.m67209a(this.f76667a, valueAnimator2);
            }
        });
        valueAnimatorOfFloat.start();
        this.f69829g = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: d */
    public final void m67212d() {
        this.f69830h = false;
        ValueAnimator valueAnimator = this.f69829g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f69829g = null;
        this.f69828f = LlmConfig.TEMPERATURE_MIN;
        invalidate();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m67212d();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        float height = getHeight() / 2.0f;
        float width = getWidth() / (this.f69824b + 1);
        float height2 = getHeight() * 0.8f;
        float height3 = getHeight() * 0.15f;
        int i10 = this.f69824b;
        int i11 = 0;
        while (i11 < i10) {
            int i12 = i11 + 1;
            float f10 = i12 * width;
            float fSin = (((((float) Math.sin(this.f69826d[i11] + (this.f69828f * this.f69827e[i11]))) + 1.0f) / 2.0f) * (height2 - height3) * this.f69825c[i11]) + height3;
            float f11 = 2;
            float f12 = fSin / f11;
            float f13 = (0.4f * width) / f11;
            canvas.drawRoundRect(f10 - f13, height - f12, f10 + f13, height + f12, f13, f13, this.f69823a);
            i11 = i12;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int iM91896h = (int) (60 * getResources().getDisplayMetrics().density);
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == Integer.MIN_VALUE) {
            iM91896h = C18912h.m91896h(iM91896h, size);
        } else if (mode == 1073741824) {
            iM91896h = size;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i10), iM91896h);
    }

    public /* synthetic */ VoiceWaveView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VoiceWaveView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
