package com.github.gzuliyujiang.imagepicker;

import android.graphics.RectF;

/* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C8515e {

    /* JADX INFO: renamed from: c */
    public float f41521c;

    /* JADX INFO: renamed from: d */
    public float f41522d;

    /* JADX INFO: renamed from: e */
    public float f41523e;

    /* JADX INFO: renamed from: f */
    public float f41524f;

    /* JADX INFO: renamed from: g */
    public float f41525g;

    /* JADX INFO: renamed from: h */
    public float f41526h;

    /* JADX INFO: renamed from: i */
    public float f41527i;

    /* JADX INFO: renamed from: j */
    public float f41528j;

    /* JADX INFO: renamed from: a */
    public final RectF f41519a = new RectF();

    /* JADX INFO: renamed from: b */
    public final RectF f41520b = new RectF();

    /* JADX INFO: renamed from: k */
    public float f41529k = 1.0f;

    /* JADX INFO: renamed from: l */
    public float f41530l = 1.0f;

    /* JADX INFO: renamed from: l */
    public static boolean m44901l(float f10, float f11, float f12, float f13, float f14, float f15) {
        return f10 > f12 && f10 < f14 && f11 > f13 && f11 < f15;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m44902m(float f10, float f11, float f12, float f13, float f14) {
        return Math.abs(f10 - f12) <= f14 && Math.abs(f11 - f13) <= f14;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m44903n(float f10, float f11, float f12, float f13, float f14, float f15) {
        return f10 > f12 && f10 < f13 && Math.abs(f11 - f14) <= f15;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m44904o(float f10, float f11, float f12, float f13, float f14, float f15) {
        return Math.abs(f10 - f12) <= f15 && f11 > f13 && f11 < f14;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m44905a() {
        return !m44919s();
    }

    /* JADX INFO: renamed from: b */
    public float m44906b() {
        return Math.min(this.f41524f, this.f41528j / this.f41530l);
    }

    /* JADX INFO: renamed from: c */
    public float m44907c() {
        return Math.min(this.f41523e, this.f41527i / this.f41529k);
    }

    /* JADX INFO: renamed from: d */
    public float m44908d() {
        return Math.max(this.f41522d, this.f41526h / this.f41530l);
    }

    /* JADX INFO: renamed from: e */
    public float m44909e() {
        return Math.max(this.f41521c, this.f41525g / this.f41529k);
    }

    /* JADX INFO: renamed from: f */
    public C8516f m44910f(float f10, float f11, float f12, CropImageView.EnumC8502c enumC8502c) {
        C8516f.b bVarM44911g = enumC8502c == CropImageView.EnumC8502c.OVAL ? m44911g(f10, f11) : m44913i(f10, f11, f12);
        if (bVarM44911g != null) {
            return new C8516f(bVarM44911g, this, f10, f11);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final C8516f.b m44911g(float f10, float f11) {
        float fWidth = this.f41519a.width() / 6.0f;
        RectF rectF = this.f41519a;
        float f12 = rectF.left;
        float f13 = f12 + fWidth;
        float f14 = f12 + (fWidth * 5.0f);
        float fHeight = rectF.height() / 6.0f;
        float f15 = this.f41519a.top;
        float f16 = f15 + fHeight;
        float f17 = f15 + (fHeight * 5.0f);
        if (f10 < f13) {
            if (f11 < f16) {
                return C8516f.b.TOP_LEFT;
            }
            return f11 < f17 ? C8516f.b.LEFT : C8516f.b.BOTTOM_LEFT;
        }
        if (f10 < f14) {
            if (f11 < f16) {
                return C8516f.b.TOP;
            }
            return f11 < f17 ? C8516f.b.CENTER : C8516f.b.BOTTOM;
        }
        if (f11 < f16) {
            return C8516f.b.TOP_RIGHT;
        }
        return f11 < f17 ? C8516f.b.RIGHT : C8516f.b.BOTTOM_RIGHT;
    }

    /* JADX INFO: renamed from: h */
    public RectF m44912h() {
        this.f41520b.set(this.f41519a);
        return this.f41520b;
    }

    /* JADX INFO: renamed from: i */
    public final C8516f.b m44913i(float f10, float f11, float f12) {
        RectF rectF = this.f41519a;
        if (m44902m(f10, f11, rectF.left, rectF.top, f12)) {
            return C8516f.b.TOP_LEFT;
        }
        RectF rectF2 = this.f41519a;
        if (m44902m(f10, f11, rectF2.right, rectF2.top, f12)) {
            return C8516f.b.TOP_RIGHT;
        }
        RectF rectF3 = this.f41519a;
        if (m44902m(f10, f11, rectF3.left, rectF3.bottom, f12)) {
            return C8516f.b.BOTTOM_LEFT;
        }
        RectF rectF4 = this.f41519a;
        if (m44902m(f10, f11, rectF4.right, rectF4.bottom, f12)) {
            return C8516f.b.BOTTOM_RIGHT;
        }
        RectF rectF5 = this.f41519a;
        if (m44901l(f10, f11, rectF5.left, rectF5.top, rectF5.right, rectF5.bottom) && m44905a()) {
            return C8516f.b.CENTER;
        }
        RectF rectF6 = this.f41519a;
        if (m44903n(f10, f11, rectF6.left, rectF6.right, rectF6.top, f12)) {
            return C8516f.b.TOP;
        }
        RectF rectF7 = this.f41519a;
        if (m44903n(f10, f11, rectF7.left, rectF7.right, rectF7.bottom, f12)) {
            return C8516f.b.BOTTOM;
        }
        RectF rectF8 = this.f41519a;
        if (m44904o(f10, f11, rectF8.left, rectF8.top, rectF8.bottom, f12)) {
            return C8516f.b.LEFT;
        }
        RectF rectF9 = this.f41519a;
        if (m44904o(f10, f11, rectF9.right, rectF9.top, rectF9.bottom, f12)) {
            return C8516f.b.RIGHT;
        }
        RectF rectF10 = this.f41519a;
        if (!m44901l(f10, f11, rectF10.left, rectF10.top, rectF10.right, rectF10.bottom) || m44905a()) {
            return null;
        }
        return C8516f.b.CENTER;
    }

    /* JADX INFO: renamed from: j */
    public float m44914j() {
        return this.f41530l;
    }

    /* JADX INFO: renamed from: k */
    public float m44915k() {
        return this.f41529k;
    }

    /* JADX INFO: renamed from: p */
    public void m44916p(float f10, float f11, float f12, float f13) {
        this.f41523e = f10;
        this.f41524f = f11;
        this.f41529k = f12;
        this.f41530l = f13;
    }

    /* JADX INFO: renamed from: q */
    public void m44917q(CropImageOptions cropImageOptions) {
        this.f41521c = cropImageOptions.minCropWindowWidth;
        this.f41522d = cropImageOptions.minCropWindowHeight;
        this.f41525g = cropImageOptions.minCropResultWidth;
        this.f41526h = cropImageOptions.minCropResultHeight;
        this.f41527i = cropImageOptions.maxCropResultWidth;
        this.f41528j = cropImageOptions.maxCropResultHeight;
    }

    /* JADX INFO: renamed from: r */
    public void m44918r(RectF rectF) {
        this.f41519a.set(rectF);
    }

    /* JADX INFO: renamed from: s */
    public boolean m44919s() {
        return this.f41519a.width() >= 100.0f && this.f41519a.height() >= 100.0f;
    }
}
