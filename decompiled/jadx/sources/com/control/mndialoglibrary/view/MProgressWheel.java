package com.control.mndialoglibrary.view;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import com.control.mndialoglibrary.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class MProgressWheel extends View {

    /* JADX INFO: renamed from: a */
    public final int f39913a;

    /* JADX INFO: renamed from: b */
    public final int f39914b;

    /* JADX INFO: renamed from: c */
    public final long f39915c;

    /* JADX INFO: renamed from: d */
    public int f39916d;

    /* JADX INFO: renamed from: e */
    public int f39917e;

    /* JADX INFO: renamed from: f */
    public int f39918f;

    /* JADX INFO: renamed from: g */
    public boolean f39919g;

    /* JADX INFO: renamed from: h */
    public double f39920h;

    /* JADX INFO: renamed from: i */
    public double f39921i;

    /* JADX INFO: renamed from: j */
    public float f39922j;

    /* JADX INFO: renamed from: k */
    public boolean f39923k;

    /* JADX INFO: renamed from: l */
    public long f39924l;

    /* JADX INFO: renamed from: m */
    public int f39925m;

    /* JADX INFO: renamed from: n */
    public int f39926n;

    /* JADX INFO: renamed from: o */
    public Paint f39927o;

    /* JADX INFO: renamed from: p */
    public Paint f39928p;

    /* JADX INFO: renamed from: q */
    public RectF f39929q;

    /* JADX INFO: renamed from: r */
    public float f39930r;

    /* JADX INFO: renamed from: s */
    public long f39931s;

    /* JADX INFO: renamed from: t */
    public boolean f39932t;

    /* JADX INFO: renamed from: u */
    public float f39933u;

    /* JADX INFO: renamed from: v */
    public float f39934v;

    /* JADX INFO: renamed from: w */
    public boolean f39935w;

    /* JADX INFO: renamed from: x */
    public boolean f39936x;

    /* JADX INFO: renamed from: com.control.mndialoglibrary.view.MProgressWheel$a */
    public interface InterfaceC8242a {
    }

    public MProgressWheel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f39913a = 16;
        this.f39914b = 270;
        this.f39915c = 200L;
        this.f39916d = 28;
        this.f39917e = 4;
        this.f39918f = 4;
        this.f39919g = false;
        this.f39920h = 0.0d;
        this.f39921i = 460.0d;
        this.f39922j = LlmConfig.TEMPERATURE_MIN;
        this.f39923k = true;
        this.f39924l = 0L;
        this.f39925m = -1442840576;
        this.f39926n = 16777215;
        this.f39927o = new Paint();
        this.f39928p = new Paint();
        this.f39929q = new RectF();
        this.f39930r = 230.0f;
        this.f39931s = 0L;
        this.f39933u = LlmConfig.TEMPERATURE_MIN;
        this.f39934v = LlmConfig.TEMPERATURE_MIN;
        this.f39935w = false;
        m43753a(context.obtainStyledAttributes(attributeSet, R$styleable.MNProgressWheel));
        m43756d();
    }

    /* JADX INFO: renamed from: a */
    public final void m43753a(TypedArray typedArray) {
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.f39917e = (int) TypedValue.applyDimension(1, this.f39917e, displayMetrics);
        this.f39918f = (int) TypedValue.applyDimension(1, this.f39918f, displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, this.f39916d, displayMetrics);
        this.f39916d = iApplyDimension;
        this.f39916d = (int) typedArray.getDimension(R$styleable.MNProgressWheel_mn_circleRadius, iApplyDimension);
        this.f39919g = typedArray.getBoolean(R$styleable.MNProgressWheel_mn_fillRadius, false);
        this.f39917e = (int) typedArray.getDimension(R$styleable.MNProgressWheel_mn_barWidth, this.f39917e);
        this.f39918f = (int) typedArray.getDimension(R$styleable.MNProgressWheel_mn_rimWidth, this.f39918f);
        this.f39930r = typedArray.getFloat(R$styleable.MNProgressWheel_mn_spinSpeed, this.f39930r / 360.0f) * 360.0f;
        this.f39921i = typedArray.getInt(R$styleable.MNProgressWheel_mn_barSpinCycleTime, (int) this.f39921i);
        this.f39925m = typedArray.getColor(R$styleable.MNProgressWheel_mn_barColor, this.f39925m);
        this.f39926n = typedArray.getColor(R$styleable.MNProgressWheel_mn_rimColor, this.f39926n);
        this.f39932t = typedArray.getBoolean(R$styleable.MNProgressWheel_mn_linearProgress, false);
        if (typedArray.getBoolean(R$styleable.MNProgressWheel_mn_progressIndeterminate, false)) {
            m43759g();
        }
        typedArray.recycle();
    }

    /* JADX INFO: renamed from: b */
    public final void m43754b() {
    }

    /* JADX INFO: renamed from: c */
    public final void m43755c(float f10) {
    }

    @TargetApi(17)
    /* JADX INFO: renamed from: d */
    public final void m43756d() {
        this.f39936x = Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale", 1.0f) != LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: e */
    public final void m43757e(int i10, int i11) {
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        if (this.f39919g) {
            int i12 = this.f39917e;
            this.f39929q = new RectF(paddingLeft + i12, paddingTop + i12, (i10 - paddingRight) - i12, (i11 - paddingBottom) - i12);
            return;
        }
        int i13 = (i10 - paddingLeft) - paddingRight;
        int iMin = Math.min(Math.min(i13, (i11 - paddingBottom) - paddingTop), (this.f39916d * 2) - (this.f39917e * 2));
        int i14 = ((i13 - iMin) / 2) + paddingLeft;
        int i15 = ((((i11 - paddingTop) - paddingBottom) - iMin) / 2) + paddingTop;
        int i16 = this.f39917e;
        this.f39929q = new RectF(i14 + i16, i15 + i16, (i14 + iMin) - i16, (i15 + iMin) - i16);
    }

    /* JADX INFO: renamed from: f */
    public final void m43758f() {
        this.f39927o.setColor(this.f39925m);
        this.f39927o.setAntiAlias(true);
        Paint paint = this.f39927o;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f39927o.setStrokeWidth(this.f39917e);
        this.f39928p.setColor(this.f39926n);
        this.f39928p.setAntiAlias(true);
        this.f39928p.setStyle(style);
        this.f39928p.setStrokeWidth(this.f39918f);
    }

    /* JADX INFO: renamed from: g */
    public void m43759g() {
        this.f39931s = SystemClock.uptimeMillis();
        this.f39935w = true;
        invalidate();
    }

    public int getBarColor() {
        return this.f39925m;
    }

    public int getBarWidth() {
        return this.f39917e;
    }

    public int getCircleRadius() {
        return this.f39916d;
    }

    public float getProgress() {
        if (this.f39935w) {
            return -1.0f;
        }
        return this.f39933u / 360.0f;
    }

    public int getRimColor() {
        return this.f39926n;
    }

    public int getRimWidth() {
        return this.f39918f;
    }

    public float getSpinSpeed() {
        return this.f39930r / 360.0f;
    }

    /* JADX INFO: renamed from: h */
    public final void m43760h(long j10) {
        long j11 = this.f39924l;
        if (j11 < 200) {
            this.f39924l = j11 + j10;
            return;
        }
        double d10 = this.f39920h + j10;
        this.f39920h = d10;
        double d11 = this.f39921i;
        if (d10 > d11) {
            this.f39920h = d10 - d11;
            this.f39924l = 0L;
            this.f39923k = !this.f39923k;
        }
        float fCos = (((float) Math.cos(((this.f39920h / d11) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f;
        if (this.f39923k) {
            this.f39922j = fCos * 254.0f;
            return;
        }
        float f10 = (1.0f - fCos) * 254.0f;
        this.f39933u += this.f39922j - f10;
        this.f39922j = f10;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f10;
        super.onDraw(canvas);
        canvas.drawArc(this.f39929q, 360.0f, 360.0f, false, this.f39928p);
        if (this.f39936x) {
            boolean z10 = this.f39935w;
            float fPow = LlmConfig.TEMPERATURE_MIN;
            boolean z11 = true;
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.f39931s;
                float f11 = (jUptimeMillis * this.f39930r) / 1000.0f;
                m43760h(jUptimeMillis);
                float f12 = this.f39933u + f11;
                this.f39933u = f12;
                if (f12 > 360.0f) {
                    this.f39933u = f12 - 360.0f;
                    m43755c(-1.0f);
                }
                this.f39931s = SystemClock.uptimeMillis();
                float f13 = this.f39933u - 90.0f;
                float f14 = this.f39922j + 16.0f;
                if (isInEditMode()) {
                    f14 = 135.0f;
                    f10 = 0.0f;
                } else {
                    f10 = f13;
                }
                canvas.drawArc(this.f39929q, f10, f14, false, this.f39927o);
            } else {
                float f15 = this.f39933u;
                if (f15 != this.f39934v) {
                    this.f39933u = Math.min(this.f39933u + (((SystemClock.uptimeMillis() - this.f39931s) / 1000.0f) * this.f39930r), this.f39934v);
                    this.f39931s = SystemClock.uptimeMillis();
                } else {
                    z11 = false;
                }
                if (f15 != this.f39933u) {
                    m43754b();
                }
                float fPow2 = this.f39933u;
                if (!this.f39932t) {
                    fPow = ((float) (1.0d - Math.pow(1.0f - (fPow2 / 360.0f), 4.0f))) * 360.0f;
                    fPow2 = ((float) (1.0d - Math.pow(1.0f - (this.f39933u / 360.0f), 2.0f))) * 360.0f;
                }
                canvas.drawArc(this.f39929q, fPow - 90.0f, isInEditMode() ? 360.0f : fPow2, false, this.f39927o);
            }
            if (z11) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int paddingLeft = this.f39916d + getPaddingLeft() + getPaddingRight();
        int paddingTop = this.f39916d + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode == 1073741824) {
            paddingLeft = size;
        } else if (mode == Integer.MIN_VALUE) {
            paddingLeft = Math.min(paddingLeft, size);
        }
        if (mode2 == 1073741824 || mode == 1073741824) {
            paddingTop = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            paddingTop = Math.min(paddingTop, size2);
        }
        setMeasuredDimension(paddingLeft, paddingTop);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof WheelSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        WheelSavedState wheelSavedState = (WheelSavedState) parcelable;
        super.onRestoreInstanceState(wheelSavedState.getSuperState());
        this.f39933u = wheelSavedState.f39937a;
        this.f39934v = wheelSavedState.f39938b;
        this.f39935w = wheelSavedState.f39939c;
        this.f39930r = wheelSavedState.f39940d;
        this.f39917e = wheelSavedState.f39941e;
        this.f39925m = wheelSavedState.f39942f;
        this.f39918f = wheelSavedState.f39943g;
        this.f39926n = wheelSavedState.f39944h;
        this.f39916d = wheelSavedState.f39945i;
        this.f39932t = wheelSavedState.f39946j;
        this.f39919g = wheelSavedState.f39947k;
        this.f39931s = SystemClock.uptimeMillis();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        WheelSavedState wheelSavedState = new WheelSavedState(super.onSaveInstanceState());
        wheelSavedState.f39937a = this.f39933u;
        wheelSavedState.f39938b = this.f39934v;
        wheelSavedState.f39939c = this.f39935w;
        wheelSavedState.f39940d = this.f39930r;
        wheelSavedState.f39941e = this.f39917e;
        wheelSavedState.f39942f = this.f39925m;
        wheelSavedState.f39943g = this.f39918f;
        wheelSavedState.f39944h = this.f39926n;
        wheelSavedState.f39945i = this.f39916d;
        wheelSavedState.f39946j = this.f39932t;
        wheelSavedState.f39947k = this.f39919g;
        return wheelSavedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        m43757e(i10, i11);
        m43758f();
        invalidate();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (i10 == 0) {
            this.f39931s = SystemClock.uptimeMillis();
        }
    }

    public void setBarColor(int i10) {
        this.f39925m = i10;
        m43758f();
        if (this.f39935w) {
            return;
        }
        invalidate();
    }

    public void setBarWidth(int i10) {
        this.f39917e = i10;
        if (this.f39935w) {
            return;
        }
        invalidate();
    }

    public void setCallback(InterfaceC8242a interfaceC8242a) {
        if (this.f39935w) {
            return;
        }
        m43754b();
    }

    public void setCircleRadius(int i10) {
        this.f39916d = i10;
        if (this.f39935w) {
            return;
        }
        invalidate();
    }

    public void setInstantProgress(float f10) {
        if (this.f39935w) {
            this.f39933u = LlmConfig.TEMPERATURE_MIN;
            this.f39935w = false;
        }
        if (f10 > 1.0f) {
            f10 -= 1.0f;
        } else if (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 = 0.0f;
        }
        if (f10 == this.f39934v) {
            return;
        }
        float fMin = Math.min(f10 * 360.0f, 360.0f);
        this.f39934v = fMin;
        this.f39933u = fMin;
        this.f39931s = SystemClock.uptimeMillis();
        invalidate();
    }

    public void setLinearProgress(boolean z10) {
        this.f39932t = z10;
        if (this.f39935w) {
            return;
        }
        invalidate();
    }

    public void setProgress(float f10) {
        if (this.f39935w) {
            this.f39933u = LlmConfig.TEMPERATURE_MIN;
            this.f39935w = false;
            m43754b();
        }
        if (f10 > 1.0f) {
            f10 -= 1.0f;
        } else if (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 = 0.0f;
        }
        float f11 = this.f39934v;
        if (f10 == f11) {
            return;
        }
        if (this.f39933u == f11) {
            this.f39931s = SystemClock.uptimeMillis();
        }
        this.f39934v = Math.min(f10 * 360.0f, 360.0f);
        invalidate();
    }

    public void setRimColor(int i10) {
        this.f39926n = i10;
        m43758f();
        if (this.f39935w) {
            return;
        }
        invalidate();
    }

    public void setRimWidth(int i10) {
        this.f39918f = i10;
        if (this.f39935w) {
            return;
        }
        invalidate();
    }

    public void setSpinSpeed(float f10) {
        this.f39930r = f10 * 360.0f;
    }

    public static class WheelSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<WheelSavedState> CREATOR = new C8241a();

        /* JADX INFO: renamed from: a */
        public float f39937a;

        /* JADX INFO: renamed from: b */
        public float f39938b;

        /* JADX INFO: renamed from: c */
        public boolean f39939c;

        /* JADX INFO: renamed from: d */
        public float f39940d;

        /* JADX INFO: renamed from: e */
        public int f39941e;

        /* JADX INFO: renamed from: f */
        public int f39942f;

        /* JADX INFO: renamed from: g */
        public int f39943g;

        /* JADX INFO: renamed from: h */
        public int f39944h;

        /* JADX INFO: renamed from: i */
        public int f39945i;

        /* JADX INFO: renamed from: j */
        public boolean f39946j;

        /* JADX INFO: renamed from: k */
        public boolean f39947k;

        /* JADX INFO: renamed from: com.control.mndialoglibrary.view.MProgressWheel$WheelSavedState$a */
        public class C8241a implements Parcelable.Creator<WheelSavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public WheelSavedState createFromParcel(Parcel parcel) {
                return new WheelSavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public WheelSavedState[] newArray(int i10) {
                return new WheelSavedState[i10];
            }
        }

        public WheelSavedState(Parcel parcel) {
            super(parcel);
            this.f39937a = parcel.readFloat();
            this.f39938b = parcel.readFloat();
            this.f39939c = parcel.readByte() != 0;
            this.f39940d = parcel.readFloat();
            this.f39941e = parcel.readInt();
            this.f39942f = parcel.readInt();
            this.f39943g = parcel.readInt();
            this.f39944h = parcel.readInt();
            this.f39945i = parcel.readInt();
            this.f39946j = parcel.readByte() != 0;
            this.f39947k = parcel.readByte() != 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeFloat(this.f39937a);
            parcel.writeFloat(this.f39938b);
            parcel.writeByte(this.f39939c ? (byte) 1 : (byte) 0);
            parcel.writeFloat(this.f39940d);
            parcel.writeInt(this.f39941e);
            parcel.writeInt(this.f39942f);
            parcel.writeInt(this.f39943g);
            parcel.writeInt(this.f39944h);
            parcel.writeInt(this.f39945i);
            parcel.writeByte(this.f39946j ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f39947k ? (byte) 1 : (byte) 0);
        }

        public WheelSavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
