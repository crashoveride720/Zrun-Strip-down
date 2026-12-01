package com.zijun.zrun.p266ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p739xn.C20221e0;
import p765yn.C20771a0;
import p765yn.C20803r;
import p789zl.C21307o;
import to.C18912h;

/* JADX INFO: loaded from: classes5.dex */
public final class RangeProgressBar extends View {

    /* JADX INFO: renamed from: a */
    public int f72801a;

    /* JADX INFO: renamed from: b */
    public int f72802b;

    /* JADX INFO: renamed from: c */
    public int f72803c;

    /* JADX INFO: renamed from: d */
    public int f72804d;

    /* JADX INFO: renamed from: e */
    public int f72805e;

    /* JADX INFO: renamed from: f */
    public int f72806f;

    /* JADX INFO: renamed from: g */
    public int f72807g;

    /* JADX INFO: renamed from: h */
    public float f72808h;

    /* JADX INFO: renamed from: i */
    public float f72809i;

    /* JADX INFO: renamed from: j */
    public int f72810j;

    /* JADX INFO: renamed from: k */
    public float f72811k;

    /* JADX INFO: renamed from: l */
    public int f72812l;

    /* JADX INFO: renamed from: m */
    public final Paint f72813m;

    /* JADX INFO: renamed from: n */
    public final Paint f72814n;

    /* JADX INFO: renamed from: o */
    public final Paint f72815o;

    /* JADX INFO: renamed from: p */
    public final Paint f72816p;

    /* JADX INFO: renamed from: q */
    public final RectF f72817q;

    /* JADX INFO: renamed from: r */
    public float f72818r;

    /* JADX INFO: renamed from: s */
    public final float f72819s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RangeProgressBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f72801a = 200;
        this.f72805e = -7829368;
        this.f72806f = -16776961;
        this.f72807g = -16777216;
        this.f72808h = m69627e(2.0f);
        this.f72809i = m69627e(8.0f);
        this.f72810j = -16777216;
        this.f72811k = m69627e(12.0f);
        this.f72812l = 50;
        this.f72813m = new Paint(1);
        this.f72814n = new Paint(1);
        this.f72815o = new Paint(1);
        this.f72816p = new Paint(1);
        this.f72817q = new RectF();
        this.f72819s = m69627e(4.0f);
        m69628f(attributeSet);
        m69631i();
    }

    private final float[] getProgressCornerRadii() {
        int i10 = this.f72803c;
        float f10 = LlmConfig.TEMPERATURE_MIN;
        float f11 = i10 == 0 ? this.f72809i : 0.0f;
        float f12 = i10 == 0 ? this.f72809i : 0.0f;
        int i11 = this.f72804d;
        int i12 = this.f72801a;
        float f13 = i11 == i12 ? this.f72809i : 0.0f;
        float f14 = i11 == i12 ? this.f72809i : 0.0f;
        float f15 = i11 == i12 ? this.f72809i : 0.0f;
        float f16 = i11 == i12 ? this.f72809i : 0.0f;
        float f17 = i10 == 0 ? this.f72809i : 0.0f;
        if (i10 == 0) {
            f10 = this.f72809i;
        }
        return new float[]{f11, f12, f13, f14, f15, f16, f17, f10};
    }

    /* JADX INFO: renamed from: a */
    public final Path m69623a(RectF rectF, float[] fArr) {
        Path path = new Path();
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        return path;
    }

    /* JADX INFO: renamed from: b */
    public final void m69624b(Canvas canvas) {
        RectF rectF = this.f72817q;
        float f10 = this.f72809i;
        canvas.drawRoundRect(rectF, f10, f10, this.f72814n);
        RectF rectF2 = this.f72817q;
        float f11 = rectF2.left;
        float f12 = this.f72803c;
        int i10 = this.f72802b;
        float fWidth = f11 + (((f12 - i10) / (this.f72801a - i10)) * rectF2.width());
        RectF rectF3 = this.f72817q;
        float f13 = rectF3.left;
        float f14 = this.f72804d;
        int i11 = this.f72802b;
        float fWidth2 = f13 + (((f14 - i11) / (this.f72801a - i11)) * rectF3.width());
        if (fWidth2 > fWidth) {
            RectF rectF4 = this.f72817q;
            canvas.drawPath(m69623a(new RectF(fWidth, rectF4.top, fWidth2, rectF4.bottom), getProgressCornerRadii()), this.f72815o);
        }
        RectF rectF5 = this.f72817q;
        float f15 = this.f72809i;
        canvas.drawRoundRect(rectF5, f15, f15, this.f72813m);
    }

    /* JADX INFO: renamed from: c */
    public final void m69625c(Canvas canvas) {
        float fMeasureText = this.f72816p.measureText("200");
        int i10 = 0;
        for (Object obj : m69626d()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            int iIntValue = ((Number) obj).intValue();
            float fM99311b = this.f72817q.left + C21307o.m99311b(i10 == 0 ? 5.0f : LlmConfig.TEMPERATURE_MIN);
            int i12 = this.f72802b;
            canvas.drawText(String.valueOf(iIntValue), fM99311b + (((iIntValue - i12) / (this.f72801a - i12)) * (this.f72817q.width() - (fMeasureText / 2))), this.f72818r, this.f72816p);
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: d */
    public final List<Integer> m69626d() {
        ArrayList arrayList = new ArrayList();
        int i10 = this.f72802b;
        while (i10 <= this.f72801a) {
            arrayList.add(Integer.valueOf(i10));
            i10 += this.f72812l;
        }
        Integer num = (Integer) C20771a0.m97545k0(arrayList);
        int i11 = this.f72801a;
        if (num == null || num.intValue() != i11) {
            arrayList.set(arrayList.size() - 1, Integer.valueOf(this.f72801a));
        }
        return C20771a0.m97554t0(C20771a0.m97526R(arrayList));
    }

    /* JADX INFO: renamed from: e */
    public final float m69627e(float f10) {
        return f10 * getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: f */
    public final void m69628f(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.RangeProgressBar);
        typedArrayObtainStyledAttributes.getClass();
        this.f72801a = typedArrayObtainStyledAttributes.getInt(R.styleable.RangeProgressBar_max, 200);
        this.f72803c = typedArrayObtainStyledAttributes.getInt(R.styleable.RangeProgressBar_startProgress, 0);
        this.f72804d = typedArrayObtainStyledAttributes.getInt(R.styleable.RangeProgressBar_endProgress, 0);
        this.f72805e = typedArrayObtainStyledAttributes.getColor(R.styleable.RangeProgressBar_backgroundColor, -7829368);
        this.f72806f = typedArrayObtainStyledAttributes.getColor(R.styleable.RangeProgressBar_progressColor, -16776961);
        this.f72807g = typedArrayObtainStyledAttributes.getColor(R.styleable.RangeProgressBar_borderColor, -16777216);
        this.f72808h = typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeProgressBar_borderWidth, m69627e(2.0f));
        this.f72809i = typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeProgressBar_cornerRadius, m69627e(8.0f));
        this.f72810j = typedArrayObtainStyledAttributes.getColor(R.styleable.RangeProgressBar_textColor, -16777216);
        this.f72811k = typedArrayObtainStyledAttributes.getDimension(R.styleable.RangeProgressBar_textSize, m69627e(12.0f));
        this.f72812l = typedArrayObtainStyledAttributes.getInt(R.styleable.RangeProgressBar_textInterval, 50);
        C20221e0 c20221e0 = C20221e0.f100007a;
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: g */
    public final void m69629g(int i10, int i11) {
        this.f72801a = i10;
        this.f72802b = i11;
        invalidate();
    }

    /* JADX INFO: renamed from: h */
    public final void m69630h(int i10, int i11) {
        int iM91900l = C18912h.m91900l(i10, this.f72802b, this.f72801a);
        this.f72803c = iM91900l;
        this.f72804d = C18912h.m91900l(i11, iM91900l, this.f72801a);
        invalidate();
    }

    /* JADX INFO: renamed from: i */
    public final void m69631i() {
        this.f72813m.setStyle(Paint.Style.STROKE);
        this.f72813m.setColor(this.f72807g);
        this.f72813m.setStrokeWidth(this.f72808h);
        Paint paint = this.f72814n;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f72814n.setColor(this.f72805e);
        this.f72815o.setStyle(style);
        this.f72815o.setColor(this.f72806f);
        this.f72816p.setColor(this.f72810j);
        this.f72816p.setTextSize(this.f72811k);
        this.f72816p.setTextAlign(Paint.Align.CENTER);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        m69624b(canvas);
        m69625c(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(View.getDefaultSize(getSuggestedMinimumWidth(), i10), View.resolveSize((int) ((this.f72811k * 3) + getPaddingTop() + getPaddingBottom()), i11));
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f72817q.set(getPaddingLeft() + this.f72808h, getPaddingTop() + this.f72808h, (i10 - getPaddingRight()) - this.f72808h, (getPaddingTop() + (((i11 - getPaddingTop()) - getPaddingBottom()) * 0.7f)) - this.f72808h);
        float paddingTop = ((i11 - getPaddingTop()) - getPaddingBottom()) * 0.3f;
        Paint.FontMetrics fontMetrics = this.f72816p.getFontMetrics();
        float f10 = this.f72817q.bottom + this.f72819s;
        float f11 = paddingTop - fontMetrics.bottom;
        float f12 = fontMetrics.top;
        this.f72818r = (f10 + ((f11 + f12) / 2)) - f12;
    }

    public final void setColor(int i10) {
        this.f72806f = i10;
        this.f72810j = i10;
        this.f72807g = i10;
        m69631i();
        invalidate();
    }

    public final void setTextInterval(int i10) {
        this.f72812l = i10;
        invalidate();
    }

    public /* synthetic */ RangeProgressBar(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangeProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
