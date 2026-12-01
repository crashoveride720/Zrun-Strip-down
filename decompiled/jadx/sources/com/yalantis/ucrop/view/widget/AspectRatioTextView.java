package com.yalantis.ucrop.view.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.yalantis.ucrop.R$color;
import com.yalantis.ucrop.R$dimen;
import com.yalantis.ucrop.R$styleable;
import com.yalantis.ucrop.model.AspectRatio;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Locale;
import p402j1.C14715a;

/* JADX INFO: loaded from: classes5.dex */
public class AspectRatioTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: k */
    public final float f69374k;

    /* JADX INFO: renamed from: l */
    public final Rect f69375l;

    /* JADX INFO: renamed from: m */
    public Paint f69376m;

    /* JADX INFO: renamed from: n */
    public int f69377n;

    /* JADX INFO: renamed from: o */
    public float f69378o;

    /* JADX INFO: renamed from: p */
    public String f69379p;

    /* JADX INFO: renamed from: q */
    public float f69380q;

    /* JADX INFO: renamed from: r */
    public float f69381r;

    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f69374k = 1.5f;
        this.f69375l = new Rect();
        m66751g(context.obtainStyledAttributes(attributeSet, R$styleable.ucrop_AspectRatioTextView));
    }

    /* JADX INFO: renamed from: a */
    public final void m66749a(int i10) {
        Paint paint = this.f69376m;
        if (paint != null) {
            paint.setColor(i10);
        }
        setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_selected}, new int[]{0}}, new int[]{i10, C14715a.m76421b(getContext(), R$color.ucrop_color_widget)}));
    }

    /* JADX INFO: renamed from: f */
    public float m66750f(boolean z10) {
        if (z10) {
            m66753i();
            m66752h();
        }
        return this.f69378o;
    }

    /* JADX INFO: renamed from: g */
    public final void m66751g(TypedArray typedArray) {
        setGravity(1);
        this.f69379p = typedArray.getString(R$styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_title);
        this.f69380q = typedArray.getFloat(R$styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_x, LlmConfig.TEMPERATURE_MIN);
        float f10 = typedArray.getFloat(R$styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_y, LlmConfig.TEMPERATURE_MIN);
        this.f69381r = f10;
        float f11 = this.f69380q;
        if (f11 == LlmConfig.TEMPERATURE_MIN || f10 == LlmConfig.TEMPERATURE_MIN) {
            this.f69378o = LlmConfig.TEMPERATURE_MIN;
        } else {
            this.f69378o = f11 / f10;
        }
        this.f69377n = getContext().getResources().getDimensionPixelSize(R$dimen.ucrop_size_dot_scale_text_view);
        Paint paint = new Paint(1);
        this.f69376m = paint;
        paint.setStyle(Paint.Style.FILL);
        m66752h();
        m66749a(getResources().getColor(R$color.ucrop_color_widget_active));
        typedArray.recycle();
    }

    /* JADX INFO: renamed from: h */
    public final void m66752h() {
        if (TextUtils.isEmpty(this.f69379p)) {
            setText(String.format(Locale.US, "%d:%d", Integer.valueOf((int) this.f69380q), Integer.valueOf((int) this.f69381r)));
        } else {
            setText(this.f69379p);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m66753i() {
        if (this.f69378o != LlmConfig.TEMPERATURE_MIN) {
            float f10 = this.f69380q;
            float f11 = this.f69381r;
            this.f69380q = f11;
            this.f69381r = f10;
            this.f69378o = f11 / f10;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isSelected()) {
            canvas.getClipBounds(this.f69375l);
            Rect rect = this.f69375l;
            float f10 = (rect.right - rect.left) / 2.0f;
            float f11 = rect.bottom - (rect.top / 2.0f);
            int i10 = this.f69377n;
            canvas.drawCircle(f10, f11 - (i10 * 1.5f), i10 / 2.0f, this.f69376m);
        }
    }

    public void setActiveColor(int i10) {
        m66749a(i10);
        invalidate();
    }

    public void setAspectRatio(AspectRatio aspectRatio) {
        this.f69379p = aspectRatio.getAspectRatioTitle();
        this.f69380q = aspectRatio.getAspectRatioX();
        float aspectRatioY = aspectRatio.getAspectRatioY();
        this.f69381r = aspectRatioY;
        float f10 = this.f69380q;
        if (f10 == LlmConfig.TEMPERATURE_MIN || aspectRatioY == LlmConfig.TEMPERATURE_MIN) {
            this.f69378o = LlmConfig.TEMPERATURE_MIN;
        } else {
            this.f69378o = f10 / aspectRatioY;
        }
        m66752h();
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
