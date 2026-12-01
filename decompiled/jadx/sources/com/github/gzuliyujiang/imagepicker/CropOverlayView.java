package com.github.gzuliyujiang.imagepicker;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes3.dex */
public class CropOverlayView extends View {

    /* JADX INFO: renamed from: A */
    public final Rect f41446A;

    /* JADX INFO: renamed from: B */
    public boolean f41447B;

    /* JADX INFO: renamed from: a */
    public ScaleGestureDetector f41448a;

    /* JADX INFO: renamed from: b */
    public boolean f41449b;

    /* JADX INFO: renamed from: c */
    public final C8515e f41450c;

    /* JADX INFO: renamed from: d */
    public InterfaceC8509b f41451d;

    /* JADX INFO: renamed from: e */
    public final RectF f41452e;

    /* JADX INFO: renamed from: f */
    public Paint f41453f;

    /* JADX INFO: renamed from: g */
    public Paint f41454g;

    /* JADX INFO: renamed from: h */
    public Paint f41455h;

    /* JADX INFO: renamed from: i */
    public Paint f41456i;

    /* JADX INFO: renamed from: j */
    public final Path f41457j;

    /* JADX INFO: renamed from: k */
    public final float[] f41458k;

    /* JADX INFO: renamed from: l */
    public final RectF f41459l;

    /* JADX INFO: renamed from: m */
    public int f41460m;

    /* JADX INFO: renamed from: n */
    public int f41461n;

    /* JADX INFO: renamed from: o */
    public float f41462o;

    /* JADX INFO: renamed from: p */
    public float f41463p;

    /* JADX INFO: renamed from: q */
    public float f41464q;

    /* JADX INFO: renamed from: r */
    public float f41465r;

    /* JADX INFO: renamed from: s */
    public float f41466s;

    /* JADX INFO: renamed from: t */
    public C8516f f41467t;

    /* JADX INFO: renamed from: u */
    public boolean f41468u;

    /* JADX INFO: renamed from: v */
    public int f41469v;

    /* JADX INFO: renamed from: w */
    public int f41470w;

    /* JADX INFO: renamed from: x */
    public float f41471x;

    /* JADX INFO: renamed from: y */
    public CropImageView.EnumC8503d f41472y;

    /* JADX INFO: renamed from: z */
    public CropImageView.EnumC8502c f41473z;

    /* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.CropOverlayView$b */
    public interface InterfaceC8509b {
        /* JADX INFO: renamed from: a */
        void mo44827a(boolean z10);
    }

    /* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.CropOverlayView$c */
    public class C8510c extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public C8510c() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        @TargetApi(11)
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            RectF rectFM44912h = CropOverlayView.this.f41450c.m44912h();
            float focusX = scaleGestureDetector.getFocusX();
            float focusY = scaleGestureDetector.getFocusY();
            float currentSpanY = scaleGestureDetector.getCurrentSpanY() / 2.0f;
            float currentSpanX = scaleGestureDetector.getCurrentSpanX() / 2.0f;
            float f10 = focusY - currentSpanY;
            float f11 = focusX - currentSpanX;
            float f12 = focusX + currentSpanX;
            float f13 = focusY + currentSpanY;
            if (f11 >= f12 || f10 > f13 || f11 < LlmConfig.TEMPERATURE_MIN || f12 > CropOverlayView.this.f41450c.m44907c() || f10 < LlmConfig.TEMPERATURE_MIN || f13 > CropOverlayView.this.f41450c.m44906b()) {
                return true;
            }
            rectFM44912h.set(f11, f10, f12, f13);
            CropOverlayView.this.f41450c.m44918r(rectFM44912h);
            CropOverlayView.this.invalidate();
            return true;
        }
    }

    public CropOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41450c = new C8515e();
        this.f41452e = new RectF();
        this.f41457j = new Path();
        this.f41458k = new float[8];
        this.f41459l = new RectF();
        this.f41471x = this.f41469v / this.f41470w;
        this.f41446A = new Rect();
    }

    /* JADX INFO: renamed from: j */
    public static Paint m44829j(int i10) {
        Paint paint = new Paint();
        paint.setColor(i10);
        return paint;
    }

    /* JADX INFO: renamed from: k */
    public static Paint m44830k(float f10, int i10) {
        if (f10 <= LlmConfig.TEMPERATURE_MIN) {
            return null;
        }
        Paint paint = new Paint();
        paint.setColor(i10);
        paint.setStrokeWidth(f10);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        return paint;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m44831b(RectF rectF) {
        float f10;
        float f11;
        float fM44896v = C8514d.m44896v(this.f41458k);
        float fM44898x = C8514d.m44898x(this.f41458k);
        float fM44897w = C8514d.m44897w(this.f41458k);
        float fM44891q = C8514d.m44891q(this.f41458k);
        if (!m44841n()) {
            this.f41459l.set(fM44896v, fM44898x, fM44897w, fM44891q);
            return false;
        }
        float[] fArr = this.f41458k;
        float f12 = fArr[0];
        float f13 = fArr[1];
        float f14 = fArr[4];
        float f15 = fArr[5];
        float f16 = fArr[6];
        float f17 = fArr[7];
        if (f17 < f13) {
            float f18 = fArr[3];
            if (f13 < f18) {
                f14 = fArr[2];
                f12 = f14;
                f13 = f15;
                f11 = f16;
                f15 = f18;
                f10 = f17;
            } else {
                f12 = fArr[2];
                f11 = f14;
                f14 = f12;
                f15 = f13;
                f13 = f18;
                f10 = f15;
            }
        } else {
            f10 = fArr[3];
            if (f13 > f10) {
                f11 = fArr[2];
                f14 = f16;
                f15 = f17;
            } else {
                f11 = f12;
                f10 = f13;
                f12 = f16;
                f13 = f17;
            }
        }
        float f19 = (f13 - f10) / (f12 - f11);
        float f20 = (-1.0f) / f19;
        float f21 = f10 - (f19 * f11);
        float f22 = f10 - (f11 * f20);
        float f23 = f15 - (f19 * f14);
        float f24 = f15 - (f14 * f20);
        float fCenterY = rectF.centerY() - rectF.top;
        float fCenterX = rectF.centerX();
        float f25 = rectF.left;
        float f26 = fCenterY / (fCenterX - f25);
        float f27 = -f26;
        float f28 = rectF.top;
        float f29 = f28 - (f25 * f26);
        float f30 = rectF.right;
        float f31 = f28 - (f27 * f30);
        float f32 = f19 - f26;
        float f33 = (f29 - f21) / f32;
        float fMax = Math.max(fM44896v, f33 < f30 ? f33 : fM44896v);
        float f34 = (f29 - f22) / (f20 - f26);
        if (f34 >= rectF.right) {
            f34 = fMax;
        }
        float fMax2 = Math.max(fMax, f34);
        float f35 = f20 - f27;
        float f36 = (f31 - f24) / f35;
        float fMax3 = Math.max(fMax2, f36 < rectF.right ? f36 : fMax2);
        float f37 = (f31 - f22) / f35;
        if (f37 <= rectF.left) {
            f37 = fM44897w;
        }
        float fMin = Math.min(fM44897w, f37);
        float f38 = (f31 - f23) / (f19 - f27);
        if (f38 <= rectF.left) {
            f38 = fMin;
        }
        float fMin2 = Math.min(fMin, f38);
        float f39 = (f29 - f23) / f32;
        if (f39 <= rectF.left) {
            f39 = fMin2;
        }
        float fMin3 = Math.min(fMin2, f39);
        float fMax4 = Math.max(fM44898x, Math.max((f19 * fMax3) + f21, (f20 * fMin3) + f22));
        float fMin4 = Math.min(fM44891q, Math.min((f20 * fMax3) + f24, (f19 * fMin3) + f23));
        RectF rectF2 = this.f41459l;
        rectF2.left = fMax3;
        rectF2.top = fMax4;
        rectF2.right = fMin3;
        rectF2.bottom = fMin4;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m44832c(boolean z10) {
        try {
            InterfaceC8509b interfaceC8509b = this.f41451d;
            if (interfaceC8509b != null) {
                interfaceC8509b.mo44827a(z10);
            }
        } catch (Exception e10) {
            Log.e("AIC", "Exception in crop window changed", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m44833d(Canvas canvas) {
        RectF rectFM44912h = this.f41450c.m44912h();
        float fMax = Math.max(C8514d.m44896v(this.f41458k), LlmConfig.TEMPERATURE_MIN);
        float fMax2 = Math.max(C8514d.m44898x(this.f41458k), LlmConfig.TEMPERATURE_MIN);
        float fMin = Math.min(C8514d.m44897w(this.f41458k), getWidth());
        float fMin2 = Math.min(C8514d.m44891q(this.f41458k), getHeight());
        if (this.f41473z != CropImageView.EnumC8502c.RECTANGLE) {
            this.f41457j.reset();
            this.f41452e.set(rectFM44912h.left, rectFM44912h.top, rectFM44912h.right, rectFM44912h.bottom);
            this.f41457j.addOval(this.f41452e, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.f41457j, Region.Op.DIFFERENCE);
            canvas.drawRect(fMax, fMax2, fMin, fMin2, this.f41456i);
            canvas.restore();
            return;
        }
        if (!m44841n()) {
            canvas.drawRect(fMax, fMax2, fMin, rectFM44912h.top, this.f41456i);
            canvas.drawRect(fMax, rectFM44912h.bottom, fMin, fMin2, this.f41456i);
            canvas.drawRect(fMax, rectFM44912h.top, rectFM44912h.left, rectFM44912h.bottom, this.f41456i);
            canvas.drawRect(rectFM44912h.right, rectFM44912h.top, fMin, rectFM44912h.bottom, this.f41456i);
            return;
        }
        this.f41457j.reset();
        Path path = this.f41457j;
        float[] fArr = this.f41458k;
        path.moveTo(fArr[0], fArr[1]);
        Path path2 = this.f41457j;
        float[] fArr2 = this.f41458k;
        path2.lineTo(fArr2[2], fArr2[3]);
        Path path3 = this.f41457j;
        float[] fArr3 = this.f41458k;
        path3.lineTo(fArr3[4], fArr3[5]);
        Path path4 = this.f41457j;
        float[] fArr4 = this.f41458k;
        path4.lineTo(fArr4[6], fArr4[7]);
        this.f41457j.close();
        canvas.save();
        canvas.clipPath(this.f41457j, Region.Op.INTERSECT);
        canvas.clipRect(rectFM44912h, Region.Op.DIFFERENCE);
        canvas.drawRect(fMax, fMax2, fMin, fMin2, this.f41456i);
        canvas.restore();
    }

    /* JADX INFO: renamed from: e */
    public final void m44834e(Canvas canvas) {
        Paint paint = this.f41453f;
        if (paint != null) {
            float strokeWidth = paint.getStrokeWidth();
            RectF rectFM44912h = this.f41450c.m44912h();
            float f10 = strokeWidth / 2.0f;
            rectFM44912h.inset(f10, f10);
            CropImageView.EnumC8502c enumC8502c = this.f41473z;
            CropImageView.EnumC8502c enumC8502c2 = CropImageView.EnumC8502c.RECTANGLE;
            Paint paint2 = this.f41453f;
            if (enumC8502c == enumC8502c2) {
                canvas.drawRect(rectFM44912h, paint2);
            } else {
                canvas.drawOval(rectFM44912h, paint2);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m44835f(Canvas canvas) {
        if (this.f41454g != null) {
            Paint paint = this.f41453f;
            float strokeWidth = paint != null ? paint.getStrokeWidth() : LlmConfig.TEMPERATURE_MIN;
            float strokeWidth2 = this.f41454g.getStrokeWidth();
            float f10 = strokeWidth2 / 2.0f;
            float f11 = this.f41462o + f10;
            RectF rectFM44912h = this.f41450c.m44912h();
            rectFM44912h.inset(f11, f11);
            float f12 = (strokeWidth2 - strokeWidth) / 2.0f;
            float f13 = f10 + f12;
            float f14 = rectFM44912h.left;
            float f15 = rectFM44912h.top;
            canvas.drawLine(f14 - f12, f15 - f13, f14 - f12, f15 + this.f41463p, this.f41454g);
            float f16 = rectFM44912h.left;
            float f17 = rectFM44912h.top;
            canvas.drawLine(f16 - f13, f17 - f12, f16 + this.f41463p, f17 - f12, this.f41454g);
            float f18 = rectFM44912h.right;
            float f19 = rectFM44912h.top;
            canvas.drawLine(f18 + f12, f19 - f13, f18 + f12, f19 + this.f41463p, this.f41454g);
            float f20 = rectFM44912h.right;
            float f21 = rectFM44912h.top;
            canvas.drawLine(f20 + f13, f21 - f12, f20 - this.f41463p, f21 - f12, this.f41454g);
            float f22 = rectFM44912h.left;
            float f23 = rectFM44912h.bottom;
            canvas.drawLine(f22 - f12, f23 + f13, f22 - f12, f23 - this.f41463p, this.f41454g);
            float f24 = rectFM44912h.left;
            float f25 = rectFM44912h.bottom;
            canvas.drawLine(f24 - f13, f25 + f12, f24 + this.f41463p, f25 + f12, this.f41454g);
            float f26 = rectFM44912h.right;
            float f27 = rectFM44912h.bottom;
            canvas.drawLine(f26 + f12, f27 + f13, f26 + f12, f27 - this.f41463p, this.f41454g);
            float f28 = rectFM44912h.right;
            float f29 = rectFM44912h.bottom;
            canvas.drawLine(f28 + f13, f29 + f12, f28 - this.f41463p, f29 + f12, this.f41454g);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m44836g(Canvas canvas) {
        if (this.f41455h != null) {
            Paint paint = this.f41453f;
            float strokeWidth = paint != null ? paint.getStrokeWidth() : LlmConfig.TEMPERATURE_MIN;
            RectF rectFM44912h = this.f41450c.m44912h();
            rectFM44912h.inset(strokeWidth, strokeWidth);
            float fWidth = rectFM44912h.width() / 3.0f;
            float fHeight = rectFM44912h.height() / 3.0f;
            if (this.f41473z != CropImageView.EnumC8502c.OVAL) {
                float f10 = rectFM44912h.left + fWidth;
                float f11 = rectFM44912h.right - fWidth;
                canvas.drawLine(f10, rectFM44912h.top, f10, rectFM44912h.bottom, this.f41455h);
                canvas.drawLine(f11, rectFM44912h.top, f11, rectFM44912h.bottom, this.f41455h);
                float f12 = rectFM44912h.top + fHeight;
                float f13 = rectFM44912h.bottom - fHeight;
                canvas.drawLine(rectFM44912h.left, f12, rectFM44912h.right, f12, this.f41455h);
                canvas.drawLine(rectFM44912h.left, f13, rectFM44912h.right, f13, this.f41455h);
                return;
            }
            float fWidth2 = (rectFM44912h.width() / 2.0f) - strokeWidth;
            float fHeight2 = (rectFM44912h.height() / 2.0f) - strokeWidth;
            float f14 = rectFM44912h.left + fWidth;
            float f15 = rectFM44912h.right - fWidth;
            float fSin = (float) (((double) fHeight2) * Math.sin(Math.acos((fWidth2 - fWidth) / fWidth2)));
            canvas.drawLine(f14, (rectFM44912h.top + fHeight2) - fSin, f14, (rectFM44912h.bottom - fHeight2) + fSin, this.f41455h);
            canvas.drawLine(f15, (rectFM44912h.top + fHeight2) - fSin, f15, (rectFM44912h.bottom - fHeight2) + fSin, this.f41455h);
            float f16 = rectFM44912h.top + fHeight;
            float f17 = rectFM44912h.bottom - fHeight;
            float fCos = (float) (((double) fWidth2) * Math.cos(Math.asin((fHeight2 - fHeight) / fHeight2)));
            canvas.drawLine((rectFM44912h.left + fWidth2) - fCos, f16, (rectFM44912h.right - fWidth2) + fCos, f16, this.f41455h);
            canvas.drawLine((rectFM44912h.left + fWidth2) - fCos, f17, (rectFM44912h.right - fWidth2) + fCos, f17, this.f41455h);
        }
    }

    public int getAspectRatioX() {
        return this.f41469v;
    }

    public int getAspectRatioY() {
        return this.f41470w;
    }

    public CropImageView.EnumC8502c getCropShape() {
        return this.f41473z;
    }

    public RectF getCropWindowRect() {
        return this.f41450c.m44912h();
    }

    public CropImageView.EnumC8503d getGuidelines() {
        return this.f41472y;
    }

    public Rect getInitialCropWindowRect() {
        return this.f41446A;
    }

    /* JADX INFO: renamed from: h */
    public final void m44837h(RectF rectF) {
        if (rectF.width() < this.f41450c.m44909e()) {
            float fM44909e = (this.f41450c.m44909e() - rectF.width()) / 2.0f;
            rectF.left -= fM44909e;
            rectF.right += fM44909e;
        }
        if (rectF.height() < this.f41450c.m44908d()) {
            float fM44908d = (this.f41450c.m44908d() - rectF.height()) / 2.0f;
            rectF.top -= fM44908d;
            rectF.bottom += fM44908d;
        }
        if (rectF.width() > this.f41450c.m44907c()) {
            float fWidth = (rectF.width() - this.f41450c.m44907c()) / 2.0f;
            rectF.left += fWidth;
            rectF.right -= fWidth;
        }
        if (rectF.height() > this.f41450c.m44906b()) {
            float fHeight = (rectF.height() - this.f41450c.m44906b()) / 2.0f;
            rectF.top += fHeight;
            rectF.bottom -= fHeight;
        }
        m44831b(rectF);
        if (this.f41459l.width() > LlmConfig.TEMPERATURE_MIN && this.f41459l.height() > LlmConfig.TEMPERATURE_MIN) {
            float fMax = Math.max(this.f41459l.left, LlmConfig.TEMPERATURE_MIN);
            float fMax2 = Math.max(this.f41459l.top, LlmConfig.TEMPERATURE_MIN);
            float fMin = Math.min(this.f41459l.right, getWidth());
            float fMin2 = Math.min(this.f41459l.bottom, getHeight());
            if (rectF.left < fMax) {
                rectF.left = fMax;
            }
            if (rectF.top < fMax2) {
                rectF.top = fMax2;
            }
            if (rectF.right > fMin) {
                rectF.right = fMin;
            }
            if (rectF.bottom > fMin2) {
                rectF.bottom = fMin2;
            }
        }
        if (!this.f41468u || Math.abs(rectF.width() - (rectF.height() * this.f41471x)) <= 0.1d) {
            return;
        }
        if (rectF.width() > rectF.height() * this.f41471x) {
            float fAbs = Math.abs((rectF.height() * this.f41471x) - rectF.width()) / 2.0f;
            rectF.left += fAbs;
            rectF.right -= fAbs;
        } else {
            float fAbs2 = Math.abs((rectF.width() / this.f41471x) - rectF.height()) / 2.0f;
            rectF.top += fAbs2;
            rectF.bottom -= fAbs2;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m44838i() {
        RectF cropWindowRect = getCropWindowRect();
        m44837h(cropWindowRect);
        this.f41450c.m44918r(cropWindowRect);
    }

    /* JADX INFO: renamed from: l */
    public final void m44839l() {
        float fMax = Math.max(C8514d.m44896v(this.f41458k), LlmConfig.TEMPERATURE_MIN);
        float fMax2 = Math.max(C8514d.m44898x(this.f41458k), LlmConfig.TEMPERATURE_MIN);
        float fMin = Math.min(C8514d.m44897w(this.f41458k), getWidth());
        float fMin2 = Math.min(C8514d.m44891q(this.f41458k), getHeight());
        if (fMin <= fMax || fMin2 <= fMax2) {
            return;
        }
        RectF rectF = new RectF();
        this.f41447B = true;
        float f10 = this.f41464q;
        float f11 = fMin - fMax;
        float f12 = f10 * f11;
        float f13 = fMin2 - fMax2;
        float f14 = f10 * f13;
        if (this.f41446A.width() > 0 && this.f41446A.height() > 0) {
            rectF.left = (this.f41446A.left / this.f41450c.m44915k()) + fMax;
            rectF.top = (this.f41446A.top / this.f41450c.m44914j()) + fMax2;
            rectF.right = rectF.left + (this.f41446A.width() / this.f41450c.m44915k());
            rectF.bottom = rectF.top + (this.f41446A.height() / this.f41450c.m44914j());
            rectF.left = Math.max(fMax, rectF.left);
            rectF.top = Math.max(fMax2, rectF.top);
            rectF.right = Math.min(fMin, rectF.right);
            rectF.bottom = Math.min(fMin2, rectF.bottom);
        } else if (!this.f41468u) {
            rectF.left = fMax + f12;
            rectF.top = fMax2 + f14;
            rectF.right = fMin - f12;
            rectF.bottom = fMin2 - f14;
        } else if (f11 / f13 > this.f41471x) {
            rectF.top = fMax2 + f14;
            rectF.bottom = fMin2 - f14;
            float width = getWidth() / 2.0f;
            this.f41471x = this.f41469v / this.f41470w;
            float fMax3 = Math.max(this.f41450c.m44909e(), rectF.height() * this.f41471x) / 2.0f;
            rectF.left = width - fMax3;
            rectF.right = width + fMax3;
        } else {
            rectF.left = fMax + f12;
            rectF.right = fMin - f12;
            float height = getHeight() / 2.0f;
            float fMax4 = Math.max(this.f41450c.m44908d(), rectF.width() / this.f41471x) / 2.0f;
            rectF.top = height - fMax4;
            rectF.bottom = height + fMax4;
        }
        m44837h(rectF);
        this.f41450c.m44918r(rectF);
    }

    /* JADX INFO: renamed from: m */
    public boolean m44840m() {
        return this.f41468u;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m44841n() {
        float[] fArr = this.f41458k;
        return (fArr[0] == fArr[6] || fArr[1] == fArr[7]) ? false : true;
    }

    /* JADX INFO: renamed from: o */
    public final void m44842o(float f10, float f11) {
        C8516f c8516fM44910f = this.f41450c.m44910f(f10, f11, this.f41465r, this.f41473z);
        this.f41467t = c8516fM44910f;
        if (c8516fM44910f != null) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m44833d(canvas);
        if (this.f41450c.m44919s()) {
            CropImageView.EnumC8503d enumC8503d = this.f41472y;
            if (enumC8503d == CropImageView.EnumC8503d.ON) {
                m44836g(canvas);
            } else if (enumC8503d == CropImageView.EnumC8503d.ON_TOUCH && this.f41467t != null) {
                m44836g(canvas);
            }
        }
        m44834e(canvas);
        m44835f(canvas);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        if (this.f41449b) {
            this.f41448a.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            m44842o(motionEvent.getX(), motionEvent.getY());
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                m44843p(motionEvent.getX(), motionEvent.getY());
                getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        getParent().requestDisallowInterceptTouchEvent(false);
        m44844q();
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m44843p(float f10, float f11) {
        if (this.f41467t != null) {
            float f12 = this.f41466s;
            RectF rectFM44912h = this.f41450c.m44912h();
            if (m44831b(rectFM44912h)) {
                f12 = LlmConfig.TEMPERATURE_MIN;
            }
            this.f41467t.m44932m(rectFM44912h, f10, f11, this.f41459l, this.f41460m, this.f41461n, f12, this.f41468u, this.f41471x);
            this.f41450c.m44918r(rectFM44912h);
            m44832c(true);
            invalidate();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m44844q() {
        if (this.f41467t != null) {
            this.f41467t = null;
            m44832c(false);
            invalidate();
        }
    }

    /* JADX INFO: renamed from: r */
    public void m44845r() {
        if (this.f41447B) {
            setCropWindowRect(C8514d.f41509b);
            m44839l();
            invalidate();
        }
    }

    /* JADX INFO: renamed from: s */
    public void m44846s(float[] fArr, int i10, int i11) {
        if (fArr == null || !Arrays.equals(this.f41458k, fArr)) {
            float[] fArr2 = this.f41458k;
            if (fArr == null) {
                Arrays.fill(fArr2, LlmConfig.TEMPERATURE_MIN);
            } else {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            }
            this.f41460m = i10;
            this.f41461n = i11;
            RectF rectFM44912h = this.f41450c.m44912h();
            if (rectFM44912h.width() == LlmConfig.TEMPERATURE_MIN || rectFM44912h.height() == LlmConfig.TEMPERATURE_MIN) {
                m44839l();
            }
        }
    }

    public void setAspectRatioX(int i10) {
        if (i10 <= 0) {
            C16412h0.m82600a("Cannot set aspect ratio value to a number less than or equal to 0.");
            return;
        }
        if (this.f41469v != i10) {
            this.f41469v = i10;
            this.f41471x = i10 / this.f41470w;
            if (this.f41447B) {
                m44839l();
                invalidate();
            }
        }
    }

    public void setAspectRatioY(int i10) {
        if (i10 <= 0) {
            C16412h0.m82600a("Cannot set aspect ratio value to a number less than or equal to 0.");
            return;
        }
        if (this.f41470w != i10) {
            this.f41470w = i10;
            this.f41471x = this.f41469v / i10;
            if (this.f41447B) {
                m44839l();
                invalidate();
            }
        }
    }

    public void setCropShape(CropImageView.EnumC8502c enumC8502c) {
        if (this.f41473z != enumC8502c) {
            this.f41473z = enumC8502c;
            invalidate();
        }
    }

    public void setCropWindowChangeListener(InterfaceC8509b interfaceC8509b) {
        this.f41451d = interfaceC8509b;
    }

    public void setCropWindowRect(RectF rectF) {
        this.f41450c.m44918r(rectF);
    }

    public void setFixedAspectRatio(boolean z10) {
        if (this.f41468u != z10) {
            this.f41468u = z10;
            if (this.f41447B) {
                m44839l();
                invalidate();
            }
        }
    }

    public void setGuidelines(CropImageView.EnumC8503d enumC8503d) {
        if (this.f41472y != enumC8503d) {
            this.f41472y = enumC8503d;
            if (this.f41447B) {
                invalidate();
            }
        }
    }

    public void setInitialAttributeValues(CropImageOptions cropImageOptions) {
        this.f41450c.m44917q(cropImageOptions);
        setCropShape(cropImageOptions.cropShape);
        setSnapRadius(cropImageOptions.snapRadius);
        setGuidelines(cropImageOptions.guidelines);
        setFixedAspectRatio(cropImageOptions.fixAspectRatio);
        setAspectRatioX(cropImageOptions.aspectRatioX);
        setAspectRatioY(cropImageOptions.aspectRatioY);
        m44848u(cropImageOptions.multiTouchEnabled);
        this.f41465r = cropImageOptions.touchRadius;
        this.f41464q = cropImageOptions.initialCropWindowPaddingRatio;
        this.f41453f = m44830k(cropImageOptions.borderLineThickness, cropImageOptions.borderLineColor);
        this.f41462o = cropImageOptions.borderCornerOffset;
        this.f41463p = cropImageOptions.borderCornerLength;
        this.f41454g = m44830k(cropImageOptions.borderCornerThickness, cropImageOptions.borderCornerColor);
        this.f41455h = m44830k(cropImageOptions.guidelinesThickness, cropImageOptions.guidelinesColor);
        this.f41456i = m44829j(cropImageOptions.backgroundColor);
    }

    public void setInitialCropWindowRect(Rect rect) {
        Rect rect2 = this.f41446A;
        if (rect == null) {
            rect = C8514d.f41508a;
        }
        rect2.set(rect);
        if (this.f41447B) {
            m44839l();
            invalidate();
            m44832c(false);
        }
    }

    public void setSnapRadius(float f10) {
        this.f41466s = f10;
    }

    /* JADX INFO: renamed from: t */
    public void m44847t(float f10, float f11, float f12, float f13) {
        this.f41450c.m44916p(f10, f11, f12, f13);
    }

    /* JADX INFO: renamed from: u */
    public boolean m44848u(boolean z10) {
        if (this.f41449b == z10) {
            return false;
        }
        this.f41449b = z10;
        if (!z10 || this.f41448a != null) {
            return true;
        }
        this.f41448a = new ScaleGestureDetector(getContext(), new C8510c());
        return true;
    }
}
