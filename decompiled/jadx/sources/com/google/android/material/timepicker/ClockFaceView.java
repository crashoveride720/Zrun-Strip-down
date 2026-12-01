package com.google.android.material.timepicker;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.core.view.C0750a;
import androidx.core.view.C0762c1;
import com.artillery.ctc.uitls.MemoryConstants;
import com.google.android.material.R$attr;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import p355h.C14083a;
import p646u1.C18939t;
import p731xf.C20156c;

/* JADX INFO: loaded from: classes4.dex */
class ClockFaceView extends C10537d implements ClockHandView.InterfaceC10527b {

    /* JADX INFO: renamed from: A */
    public final RectF f63858A;

    /* JADX INFO: renamed from: B */
    public final Rect f63859B;

    /* JADX INFO: renamed from: C */
    public final SparseArray<TextView> f63860C;

    /* JADX INFO: renamed from: D */
    public final C0750a f63861D;

    /* JADX INFO: renamed from: E */
    public final int[] f63862E;

    /* JADX INFO: renamed from: F */
    public final float[] f63863F;

    /* JADX INFO: renamed from: G */
    public final int f63864G;

    /* JADX INFO: renamed from: H */
    public final int f63865H;

    /* JADX INFO: renamed from: I */
    public final int f63866I;

    /* JADX INFO: renamed from: J */
    public final int f63867J;

    /* JADX INFO: renamed from: K */
    public String[] f63868K;

    /* JADX INFO: renamed from: L */
    public float f63869L;

    /* JADX INFO: renamed from: M */
    public final ColorStateList f63870M;

    /* JADX INFO: renamed from: y */
    public final ClockHandView f63871y;

    /* JADX INFO: renamed from: z */
    public final Rect f63872z;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockFaceView$a */
    public class ViewTreeObserverOnPreDrawListenerC10524a implements ViewTreeObserver.OnPreDrawListener {
        public ViewTreeObserverOnPreDrawListenerC10524a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.mo61511l(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f63871y.m61526i()) - ClockFaceView.this.f63864G);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockFaceView$b */
    public class C10525b extends C0750a {
        public C10525b() {
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: g */
        public void mo3809g(View view, C18939t c18939t) {
            super.mo3809g(view, c18939t);
            int iIntValue = ((Integer) view.getTag(R$id.material_value_index)).intValue();
            if (iIntValue > 0) {
                c18939t.m91954G0((View) ClockFaceView.this.f63860C.get(iIntValue - 1));
            }
            c18939t.m91991j0(C18939t.f.m92037a(0, 1, iIntValue, 1, false, view.isSelected()));
            c18939t.m91987h0(true);
            c18939t.m91975b(C18939t.a.f96177i);
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: j */
        public boolean mo3812j(View view, int i10, Bundle bundle) {
            if (i10 != 16) {
                return super.mo3812j(view, i10, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.f63872z);
            float fCenterX = ClockFaceView.this.f63872z.centerX();
            float fCenterY = ClockFaceView.this.f63872z.centerY();
            ClockFaceView.this.f63871y.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.f63871y.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f63872z = new Rect();
        this.f63858A = new RectF();
        this.f63859B = new Rect();
        this.f63860C = new SparseArray<>();
        this.f63863F = new float[]{LlmConfig.TEMPERATURE_MIN, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClockFaceView, i10, R$style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListM95361a = C20156c.m95361a(context, typedArrayObtainStyledAttributes, R$styleable.ClockFaceView_clockNumberTextColor);
        this.f63870M = colorStateListM95361a;
        LayoutInflater.from(context).inflate(R$layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R$id.material_clock_hand);
        this.f63871y = clockHandView;
        this.f63864G = resources.getDimensionPixelSize(R$dimen.material_clock_hand_padding);
        int colorForState = colorStateListM95361a.getColorForState(new int[]{R.attr.state_selected}, colorStateListM95361a.getDefaultColor());
        this.f63862E = new int[]{colorForState, colorForState, colorStateListM95361a.getDefaultColor()};
        clockHandView.m61519b(this);
        int defaultColor = C14083a.m74068a(context, R$color.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListM95361a2 = C20156c.m95361a(context, typedArrayObtainStyledAttributes, R$styleable.ClockFaceView_clockFaceBackgroundColor);
        setBackgroundColor(colorStateListM95361a2 != null ? colorStateListM95361a2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC10524a());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f63861D = new C10525b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        m61516x(strArr, 0);
        this.f63865H = resources.getDimensionPixelSize(R$dimen.material_time_picker_minimum_screen_height);
        this.f63866I = resources.getDimensionPixelSize(R$dimen.material_time_picker_minimum_screen_width);
        this.f63867J = resources.getDimensionPixelSize(R$dimen.material_clock_size);
    }

    /* JADX INFO: renamed from: w */
    public static float m61509w(float f10, float f11, float f12) {
        return Math.max(Math.max(f10, f11), f12);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.InterfaceC10527b
    /* JADX INFO: renamed from: a */
    public void mo61510a(float f10, boolean z10) {
        if (Math.abs(this.f63869L - f10) > 0.001f) {
            this.f63869L = f10;
            m61513t();
        }
    }

    @Override // com.google.android.material.timepicker.C10537d
    /* JADX INFO: renamed from: l */
    public void mo61511l(int i10) {
        if (i10 != m61548k()) {
            super.mo61511l(i10);
            this.f63871y.m61529l(m61548k());
        }
    }

    @Override // com.google.android.material.timepicker.C10537d
    /* JADX INFO: renamed from: n */
    public void mo61512n() {
        super.mo61512n();
        for (int i10 = 0; i10 < this.f63860C.size(); i10++) {
            this.f63860C.get(i10).setVisibility(0);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C18939t.m91935J0(accessibilityNodeInfo).m91989i0(C18939t.e.m92036b(1, this.f63868K.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        m61513t();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iM61509w = (int) (this.f63867J / m61509w(this.f63865H / displayMetrics.heightPixels, this.f63866I / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iM61509w, MemoryConstants.f12967GB);
        setMeasuredDimension(iM61509w, iM61509w);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    /* JADX INFO: renamed from: t */
    public final void m61513t() {
        RectF rectFM61522e = this.f63871y.m61522e();
        TextView textViewM61515v = m61515v(rectFM61522e);
        for (int i10 = 0; i10 < this.f63860C.size(); i10++) {
            TextView textView = this.f63860C.get(i10);
            if (textView != null) {
                textView.setSelected(textView == textViewM61515v);
                textView.getPaint().setShader(m61514u(rectFM61522e, textView));
                textView.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final RadialGradient m61514u(RectF rectF, TextView textView) {
        textView.getHitRect(this.f63872z);
        this.f63858A.set(this.f63872z);
        textView.getLineBounds(0, this.f63859B);
        RectF rectF2 = this.f63858A;
        Rect rect = this.f63859B;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.f63858A)) {
            return new RadialGradient(rectF.centerX() - this.f63858A.left, rectF.centerY() - this.f63858A.top, rectF.width() * 0.5f, this.f63862E, this.f63863F, Shader.TileMode.CLAMP);
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public final TextView m61515v(RectF rectF) {
        float f10 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i10 = 0; i10 < this.f63860C.size(); i10++) {
            TextView textView2 = this.f63860C.get(i10);
            if (textView2 != null) {
                textView2.getHitRect(this.f63872z);
                this.f63858A.set(this.f63872z);
                this.f63858A.union(rectF);
                float fWidth = this.f63858A.width() * this.f63858A.height();
                if (fWidth < f10) {
                    textView = textView2;
                    f10 = fWidth;
                }
            }
        }
        return textView;
    }

    /* JADX INFO: renamed from: x */
    public void m61516x(String[] strArr, int i10) {
        this.f63868K = strArr;
        m61517y(i10);
    }

    /* JADX INFO: renamed from: y */
    public final void m61517y(int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.f63860C.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < Math.max(this.f63868K.length, size); i11++) {
            TextView textView = this.f63860C.get(i11);
            if (i11 >= this.f63868K.length) {
                removeView(textView);
                this.f63860C.remove(i11);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R$layout.material_clockface_textview, (ViewGroup) this, false);
                    this.f63860C.put(i11, textView);
                    addView(textView);
                }
                textView.setText(this.f63868K[i11]);
                textView.setTag(R$id.material_value_index, Integer.valueOf(i11));
                int i12 = (i11 / 12) + 1;
                textView.setTag(R$id.material_clock_level, Integer.valueOf(i12));
                if (i12 > 1) {
                    z10 = true;
                }
                C0762c1.m4019o0(textView, this.f63861D);
                textView.setTextColor(this.f63870M);
                if (i10 != 0) {
                    textView.setContentDescription(getResources().getString(i10, this.f63868K[i11]));
                }
            }
        }
        this.f63871y.m61533p(z10);
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialClockStyle);
    }
}
