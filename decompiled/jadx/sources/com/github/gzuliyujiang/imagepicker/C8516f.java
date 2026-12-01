package com.github.gzuliyujiang.imagepicker;

import android.graphics.PointF;
import android.graphics.RectF;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C8516f {

    /* JADX INFO: renamed from: a */
    public final float f41531a;

    /* JADX INFO: renamed from: b */
    public final float f41532b;

    /* JADX INFO: renamed from: c */
    public final float f41533c;

    /* JADX INFO: renamed from: d */
    public final float f41534d;

    /* JADX INFO: renamed from: e */
    public final b f41535e;

    /* JADX INFO: renamed from: f */
    public final PointF f41536f = new PointF();

    /* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.f$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41537a;

        static {
            int[] iArr = new int[b.values().length];
            f41537a = iArr;
            try {
                iArr[b.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41537a[b.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41537a[b.BOTTOM_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41537a[b.BOTTOM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f41537a[b.LEFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f41537a[b.TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f41537a[b.RIGHT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f41537a[b.BOTTOM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f41537a[b.CENTER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.f$b */
    public enum b {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        CENTER
    }

    public C8516f(b bVar, C8515e c8515e, float f10, float f11) {
        this.f41535e = bVar;
        this.f41531a = c8515e.m44909e();
        this.f41532b = c8515e.m44908d();
        this.f41533c = c8515e.m44907c();
        this.f41534d = c8515e.m44906b();
        m44931l(c8515e.m44912h(), f10, f11);
    }

    /* JADX INFO: renamed from: k */
    public static float m44920k(float f10, float f11, float f12, float f13) {
        return (f12 - f10) / (f13 - f11);
    }

    /* JADX INFO: renamed from: a */
    public final void m44921a(RectF rectF, float f10, RectF rectF2, int i10, float f11, float f12, boolean z10, boolean z11) {
        float f13 = i10;
        if (f10 > f13) {
            f10 = ((f10 - f13) / 1.05f) + f13;
            this.f41536f.y -= (f10 - f13) / 1.1f;
        }
        float f14 = rectF2.bottom;
        if (f10 > f14) {
            this.f41536f.y -= (f10 - f14) / 2.0f;
        }
        if (f14 - f10 < f11) {
            f10 = f14;
        }
        float f15 = rectF.top;
        float f16 = f10 - f15;
        float f17 = this.f41532b;
        if (f16 < f17) {
            f10 = f15 + f17;
        }
        float f18 = f10 - f15;
        float f19 = this.f41534d;
        if (f18 > f19) {
            f10 = f15 + f19;
        }
        if (f14 - f10 < f11) {
            f10 = f14;
        }
        if (f12 > LlmConfig.TEMPERATURE_MIN) {
            float f20 = (f10 - f15) * f12;
            float f21 = this.f41531a;
            if (f20 < f21) {
                f10 = Math.min(f14, f15 + (f21 / f12));
                f20 = (f10 - rectF.top) * f12;
            }
            float f22 = this.f41533c;
            if (f20 > f22) {
                f10 = Math.min(rectF2.bottom, rectF.top + (f22 / f12));
                f20 = (f10 - rectF.top) * f12;
            }
            if (z10 && z11) {
                f10 = Math.min(f10, Math.min(rectF2.bottom, rectF.top + (rectF2.width() / f12)));
            } else {
                if (z10) {
                    float f23 = rectF.right;
                    float f24 = f23 - f20;
                    float f25 = rectF2.left;
                    if (f24 < f25) {
                        f10 = Math.min(rectF2.bottom, rectF.top + ((f23 - f25) / f12));
                        f20 = (f10 - rectF.top) * f12;
                    }
                }
                if (z11) {
                    float f26 = rectF.left;
                    float f27 = f20 + f26;
                    float f28 = rectF2.right;
                    if (f27 > f28) {
                        f10 = Math.min(f10, Math.min(rectF2.bottom, rectF.top + ((f28 - f26) / f12)));
                    }
                }
            }
        }
        rectF.bottom = f10;
    }

    /* JADX INFO: renamed from: b */
    public final void m44922b(RectF rectF, float f10) {
        rectF.bottom = rectF.top + (rectF.width() / f10);
    }

    /* JADX INFO: renamed from: c */
    public final void m44923c(RectF rectF, float f10, RectF rectF2, float f11, float f12, boolean z10, boolean z11) {
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 /= 1.05f;
            this.f41536f.x -= f10 / 1.1f;
        }
        float f13 = rectF2.left;
        if (f10 < f13) {
            this.f41536f.x -= (f10 - f13) / 2.0f;
        }
        if (f10 - f13 < f11) {
            f10 = f13;
        }
        float f14 = rectF.right;
        float f15 = f14 - f10;
        float f16 = this.f41531a;
        if (f15 < f16) {
            f10 = f14 - f16;
        }
        float f17 = f14 - f10;
        float f18 = this.f41533c;
        if (f17 > f18) {
            f10 = f14 - f18;
        }
        if (f10 - f13 < f11) {
            f10 = f13;
        }
        if (f12 > LlmConfig.TEMPERATURE_MIN) {
            float f19 = (f14 - f10) / f12;
            float f20 = this.f41532b;
            if (f19 < f20) {
                f10 = Math.max(f13, f14 - (f20 * f12));
                f19 = (rectF.right - f10) / f12;
            }
            float f21 = this.f41534d;
            if (f19 > f21) {
                f10 = Math.max(rectF2.left, rectF.right - (f21 * f12));
                f19 = (rectF.right - f10) / f12;
            }
            if (z10 && z11) {
                f10 = Math.max(f10, Math.max(rectF2.left, rectF.right - (rectF2.height() * f12)));
            } else {
                if (z10) {
                    float f22 = rectF.bottom;
                    float f23 = f22 - f19;
                    float f24 = rectF2.top;
                    if (f23 < f24) {
                        f10 = Math.max(rectF2.left, rectF.right - ((f22 - f24) * f12));
                        f19 = (rectF.right - f10) / f12;
                    }
                }
                if (z11) {
                    float f25 = rectF.top;
                    float f26 = f19 + f25;
                    float f27 = rectF2.bottom;
                    if (f26 > f27) {
                        f10 = Math.max(f10, Math.max(rectF2.left, rectF.right - ((f27 - f25) * f12)));
                    }
                }
            }
        }
        rectF.left = f10;
    }

    /* JADX INFO: renamed from: d */
    public final void m44924d(RectF rectF, float f10) {
        rectF.left = rectF.right - (rectF.height() * f10);
    }

    /* JADX INFO: renamed from: e */
    public final void m44925e(RectF rectF, RectF rectF2, float f10) {
        rectF.inset((rectF.width() - (rectF.height() * f10)) / 2.0f, LlmConfig.TEMPERATURE_MIN);
        float f11 = rectF.left;
        float f12 = rectF2.left;
        if (f11 < f12) {
            rectF.offset(f12 - f11, LlmConfig.TEMPERATURE_MIN);
        }
        float f13 = rectF.right;
        float f14 = rectF2.right;
        if (f13 > f14) {
            rectF.offset(f14 - f13, LlmConfig.TEMPERATURE_MIN);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m44926f(RectF rectF, float f10, RectF rectF2, int i10, float f11, float f12, boolean z10, boolean z11) {
        float f13 = i10;
        if (f10 > f13) {
            f10 = ((f10 - f13) / 1.05f) + f13;
            this.f41536f.x -= (f10 - f13) / 1.1f;
        }
        float f14 = rectF2.right;
        if (f10 > f14) {
            this.f41536f.x -= (f10 - f14) / 2.0f;
        }
        if (f14 - f10 < f11) {
            f10 = f14;
        }
        float f15 = rectF.left;
        float f16 = f10 - f15;
        float f17 = this.f41531a;
        if (f16 < f17) {
            f10 = f15 + f17;
        }
        float f18 = f10 - f15;
        float f19 = this.f41533c;
        if (f18 > f19) {
            f10 = f15 + f19;
        }
        if (f14 - f10 < f11) {
            f10 = f14;
        }
        if (f12 > LlmConfig.TEMPERATURE_MIN) {
            float f20 = (f10 - f15) / f12;
            float f21 = this.f41532b;
            if (f20 < f21) {
                f10 = Math.min(f14, f15 + (f21 * f12));
                f20 = (f10 - rectF.left) / f12;
            }
            float f22 = this.f41534d;
            if (f20 > f22) {
                f10 = Math.min(rectF2.right, rectF.left + (f22 * f12));
                f20 = (f10 - rectF.left) / f12;
            }
            if (z10 && z11) {
                f10 = Math.min(f10, Math.min(rectF2.right, rectF.left + (rectF2.height() * f12)));
            } else {
                if (z10) {
                    float f23 = rectF.bottom;
                    float f24 = f23 - f20;
                    float f25 = rectF2.top;
                    if (f24 < f25) {
                        f10 = Math.min(rectF2.right, rectF.left + ((f23 - f25) * f12));
                        f20 = (f10 - rectF.left) / f12;
                    }
                }
                if (z11) {
                    float f26 = rectF.top;
                    float f27 = f20 + f26;
                    float f28 = rectF2.bottom;
                    if (f27 > f28) {
                        f10 = Math.min(f10, Math.min(rectF2.right, rectF.left + ((f28 - f26) * f12)));
                    }
                }
            }
        }
        rectF.right = f10;
    }

    /* JADX INFO: renamed from: g */
    public final void m44927g(RectF rectF, float f10) {
        rectF.right = rectF.left + (rectF.height() * f10);
    }

    /* JADX INFO: renamed from: h */
    public final void m44928h(RectF rectF, float f10, RectF rectF2, float f11, float f12, boolean z10, boolean z11) {
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 /= 1.05f;
            this.f41536f.y -= f10 / 1.1f;
        }
        float f13 = rectF2.top;
        if (f10 < f13) {
            this.f41536f.y -= (f10 - f13) / 2.0f;
        }
        if (f10 - f13 < f11) {
            f10 = f13;
        }
        float f14 = rectF.bottom;
        float f15 = f14 - f10;
        float f16 = this.f41532b;
        if (f15 < f16) {
            f10 = f14 - f16;
        }
        float f17 = f14 - f10;
        float f18 = this.f41534d;
        if (f17 > f18) {
            f10 = f14 - f18;
        }
        if (f10 - f13 < f11) {
            f10 = f13;
        }
        if (f12 > LlmConfig.TEMPERATURE_MIN) {
            float f19 = (f14 - f10) * f12;
            float f20 = this.f41531a;
            if (f19 < f20) {
                f10 = Math.max(f13, f14 - (f20 / f12));
                f19 = (rectF.bottom - f10) * f12;
            }
            float f21 = this.f41533c;
            if (f19 > f21) {
                f10 = Math.max(rectF2.top, rectF.bottom - (f21 / f12));
                f19 = (rectF.bottom - f10) * f12;
            }
            if (z10 && z11) {
                f10 = Math.max(f10, Math.max(rectF2.top, rectF.bottom - (rectF2.width() / f12)));
            } else {
                if (z10) {
                    float f22 = rectF.right;
                    float f23 = f22 - f19;
                    float f24 = rectF2.left;
                    if (f23 < f24) {
                        f10 = Math.max(rectF2.top, rectF.bottom - ((f22 - f24) / f12));
                        f19 = (rectF.bottom - f10) * f12;
                    }
                }
                if (z11) {
                    float f25 = rectF.left;
                    float f26 = f19 + f25;
                    float f27 = rectF2.right;
                    if (f26 > f27) {
                        f10 = Math.max(f10, Math.max(rectF2.top, rectF.bottom - ((f27 - f25) / f12)));
                    }
                }
            }
        }
        rectF.top = f10;
    }

    /* JADX INFO: renamed from: i */
    public final void m44929i(RectF rectF, RectF rectF2, float f10) {
        rectF.inset(LlmConfig.TEMPERATURE_MIN, (rectF.height() - (rectF.width() / f10)) / 2.0f);
        float f11 = rectF.top;
        float f12 = rectF2.top;
        if (f11 < f12) {
            rectF.offset(LlmConfig.TEMPERATURE_MIN, f12 - f11);
        }
        float f13 = rectF.bottom;
        float f14 = rectF2.bottom;
        if (f13 > f14) {
            rectF.offset(LlmConfig.TEMPERATURE_MIN, f14 - f13);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m44930j(RectF rectF, float f10) {
        rectF.top = rectF.bottom - (rectF.width() / f10);
    }

    /* JADX INFO: renamed from: l */
    public final void m44931l(RectF rectF, float f10, float f11) {
        float fCenterY;
        float f12;
        float f13;
        int i10 = a.f41537a[this.f41535e.ordinal()];
        float fCenterX = LlmConfig.TEMPERATURE_MIN;
        switch (i10) {
            case 1:
                fCenterX = rectF.left - f10;
                fCenterY = rectF.top;
                f13 = fCenterY - f11;
                break;
            case 2:
                fCenterX = rectF.right - f10;
                fCenterY = rectF.top;
                f13 = fCenterY - f11;
                break;
            case 3:
                fCenterX = rectF.left - f10;
                fCenterY = rectF.bottom;
                f13 = fCenterY - f11;
                break;
            case 4:
                fCenterX = rectF.right - f10;
                fCenterY = rectF.bottom;
                f13 = fCenterY - f11;
                break;
            case 5:
                f12 = rectF.left;
                fCenterX = f12 - f10;
                f13 = 0.0f;
                break;
            case 6:
                fCenterY = rectF.top;
                f13 = fCenterY - f11;
                break;
            case 7:
                f12 = rectF.right;
                fCenterX = f12 - f10;
                f13 = 0.0f;
                break;
            case 8:
                fCenterY = rectF.bottom;
                f13 = fCenterY - f11;
                break;
            case 9:
                fCenterX = rectF.centerX() - f10;
                fCenterY = rectF.centerY();
                f13 = fCenterY - f11;
                break;
            default:
                f13 = 0.0f;
                break;
        }
        PointF pointF = this.f41536f;
        pointF.x = fCenterX;
        pointF.y = f13;
    }

    /* JADX INFO: renamed from: m */
    public void m44932m(RectF rectF, float f10, float f11, RectF rectF2, int i10, int i11, float f12, boolean z10, float f13) {
        PointF pointF = this.f41536f;
        float f14 = pointF.x + f10;
        float f15 = f11 + pointF.y;
        if (this.f41535e == b.CENTER) {
            m44933n(rectF, f14, f15, rectF2, i10, i11, f12);
        } else if (z10) {
            m44934o(rectF, f14, f15, rectF2, i10, i11, f12, f13);
        } else {
            m44935p(rectF, f14, f15, rectF2, i10, i11, f12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    /* JADX INFO: renamed from: n */
    public final void m44933n(RectF rectF, float f10, float f11, RectF rectF2, int i10, int i11, float f12) {
        float fCenterX = f10 - rectF.centerX();
        float fCenterY = f11 - rectF.centerY();
        float f13 = rectF.left;
        if (f13 + fCenterX >= LlmConfig.TEMPERATURE_MIN) {
            float f14 = rectF.right;
            if (f14 + fCenterX > i10 || f13 + fCenterX < rectF2.left || f14 + fCenterX > rectF2.right) {
                fCenterX /= 1.05f;
                this.f41536f.x -= fCenterX / 2.0f;
            }
        } else {
            fCenterX /= 1.05f;
            this.f41536f.x -= fCenterX / 2.0f;
        }
        float f15 = rectF.top;
        if (f15 + fCenterY >= LlmConfig.TEMPERATURE_MIN) {
            float f16 = rectF.bottom;
            if (f16 + fCenterY > i11 || f15 + fCenterY < rectF2.top || f16 + fCenterY > rectF2.bottom) {
                fCenterY /= 1.05f;
                this.f41536f.y -= fCenterY / 2.0f;
            }
        } else {
            fCenterY /= 1.05f;
            this.f41536f.y -= fCenterY / 2.0f;
        }
        rectF.offset(fCenterX, fCenterY);
        m44936q(rectF, rectF2, f12);
    }

    /* JADX INFO: renamed from: o */
    public final void m44934o(RectF rectF, float f10, float f11, RectF rectF2, int i10, int i11, float f12, float f13) {
        switch (a.f41537a[this.f41535e.ordinal()]) {
            case 1:
                if (m44920k(f10, f11, rectF.right, rectF.bottom) >= f13) {
                    m44923c(rectF, f10, rectF2, f12, f13, true, false);
                    m44930j(rectF, f13);
                } else {
                    m44928h(rectF, f11, rectF2, f12, f13, true, false);
                    m44924d(rectF, f13);
                }
                break;
            case 2:
                if (m44920k(rectF.left, f11, f10, rectF.bottom) >= f13) {
                    m44926f(rectF, f10, rectF2, i10, f12, f13, true, false);
                    m44930j(rectF, f13);
                } else {
                    m44928h(rectF, f11, rectF2, f12, f13, false, true);
                    m44927g(rectF, f13);
                }
                break;
            case 3:
                if (m44920k(f10, rectF.top, rectF.right, f11) >= f13) {
                    m44923c(rectF, f10, rectF2, f12, f13, false, true);
                    m44922b(rectF, f13);
                } else {
                    m44921a(rectF, f11, rectF2, i11, f12, f13, true, false);
                    m44924d(rectF, f13);
                }
                break;
            case 4:
                if (m44920k(rectF.left, rectF.top, f10, f11) >= f13) {
                    m44926f(rectF, f10, rectF2, i10, f12, f13, false, true);
                    m44922b(rectF, f13);
                } else {
                    m44921a(rectF, f11, rectF2, i11, f12, f13, false, true);
                    m44927g(rectF, f13);
                }
                break;
            case 5:
                m44923c(rectF, f10, rectF2, f12, f13, true, true);
                m44929i(rectF, rectF2, f13);
                break;
            case 6:
                m44928h(rectF, f11, rectF2, f12, f13, true, true);
                m44925e(rectF, rectF2, f13);
                break;
            case 7:
                m44926f(rectF, f10, rectF2, i10, f12, f13, true, true);
                m44929i(rectF, rectF2, f13);
                break;
            case 8:
                m44921a(rectF, f11, rectF2, i11, f12, f13, true, true);
                m44925e(rectF, rectF2, f13);
                break;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m44935p(RectF rectF, float f10, float f11, RectF rectF2, int i10, int i11, float f12) {
        switch (a.f41537a[this.f41535e.ordinal()]) {
            case 1:
                m44928h(rectF, f11, rectF2, f12, LlmConfig.TEMPERATURE_MIN, false, false);
                m44923c(rectF, f10, rectF2, f12, LlmConfig.TEMPERATURE_MIN, false, false);
                break;
            case 2:
                m44928h(rectF, f11, rectF2, f12, LlmConfig.TEMPERATURE_MIN, false, false);
                m44926f(rectF, f10, rectF2, i10, f12, LlmConfig.TEMPERATURE_MIN, false, false);
                break;
            case 3:
                m44921a(rectF, f11, rectF2, i11, f12, LlmConfig.TEMPERATURE_MIN, false, false);
                m44923c(rectF, f10, rectF2, f12, LlmConfig.TEMPERATURE_MIN, false, false);
                break;
            case 4:
                m44921a(rectF, f11, rectF2, i11, f12, LlmConfig.TEMPERATURE_MIN, false, false);
                m44926f(rectF, f10, rectF2, i10, f12, LlmConfig.TEMPERATURE_MIN, false, false);
                break;
            case 5:
                m44923c(rectF, f10, rectF2, f12, LlmConfig.TEMPERATURE_MIN, false, false);
                break;
            case 6:
                m44928h(rectF, f11, rectF2, f12, LlmConfig.TEMPERATURE_MIN, false, false);
                break;
            case 7:
                m44926f(rectF, f10, rectF2, i10, f12, LlmConfig.TEMPERATURE_MIN, false, false);
                break;
            case 8:
                m44921a(rectF, f11, rectF2, i11, f12, LlmConfig.TEMPERATURE_MIN, false, false);
                break;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m44936q(RectF rectF, RectF rectF2, float f10) {
        float f11 = rectF.left;
        float f12 = rectF2.left;
        if (f11 < f12 + f10) {
            rectF.offset(f12 - f11, LlmConfig.TEMPERATURE_MIN);
        }
        float f13 = rectF.top;
        float f14 = rectF2.top;
        if (f13 < f14 + f10) {
            rectF.offset(LlmConfig.TEMPERATURE_MIN, f14 - f13);
        }
        float f15 = rectF.right;
        float f16 = rectF2.right;
        if (f15 > f16 - f10) {
            rectF.offset(f16 - f15, LlmConfig.TEMPERATURE_MIN);
        }
        float f17 = rectF.bottom;
        float f18 = rectF2.bottom;
        if (f17 > f18 - f10) {
            rectF.offset(LlmConfig.TEMPERATURE_MIN, f18 - f17);
        }
    }
}
