package com.google.android.material.textfield;

import ag.C0214h;
import ag.C0218l;
import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.google.android.material.textfield.h */
/* JADX INFO: loaded from: classes4.dex */
public class C10503h extends C0214h {

    /* JADX INFO: renamed from: z */
    public b f63743z;

    /* JADX INFO: renamed from: com.google.android.material.textfield.h$c */
    @TargetApi(18)
    public static class c extends C10503h {
        public c(b bVar) {
            super(bVar);
        }

        @Override // ag.C0214h
        /* JADX INFO: renamed from: r */
        public void mo990r(Canvas canvas) {
            if (this.f63743z.f63744w.isEmpty()) {
                super.mo990r(canvas);
                return;
            }
            canvas.save();
            canvas.clipOutRect(this.f63743z.f63744w);
            super.mo990r(canvas);
            canvas.restore();
        }
    }

    public C10503h(b bVar) {
        super(bVar);
        this.f63743z = bVar;
    }

    /* JADX INFO: renamed from: p0 */
    public static C10503h m61310p0(C0218l c0218l) {
        if (c0218l == null) {
            c0218l = new C0218l();
        }
        return m61311q0(new b(c0218l, new RectF()));
    }

    /* JADX INFO: renamed from: q0 */
    public static C10503h m61311q0(b bVar) {
        return new c(bVar);
    }

    @Override // ag.C0214h, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f63743z = new b(this.f63743z);
        return this;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m61312r0() {
        return !this.f63743z.f63744w.isEmpty();
    }

    /* JADX INFO: renamed from: s0 */
    public void m61313s0() {
        m61314t0(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: t0 */
    public void m61314t0(float f10, float f11, float f12, float f13) {
        if (f10 == this.f63743z.f63744w.left && f11 == this.f63743z.f63744w.top && f12 == this.f63743z.f63744w.right && f13 == this.f63743z.f63744w.bottom) {
            return;
        }
        this.f63743z.f63744w.set(f10, f11, f12, f13);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: u0 */
    public void m61315u0(RectF rectF) {
        m61314t0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.h$b */
    public static final class b extends C0214h.c {

        /* JADX INFO: renamed from: w */
        public final RectF f63744w;

        public b(b bVar) {
            super(bVar);
            this.f63744w = bVar.f63744w;
        }

        @Override // ag.C0214h.c, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C10503h c10503hM61311q0 = C10503h.m61311q0(this);
            c10503hM61311q0.invalidateSelf();
            return c10503hM61311q0;
        }

        public b(C0218l c0218l, RectF rectF) {
            super(c0218l, null);
            this.f63744w = rectF;
        }
    }
}
