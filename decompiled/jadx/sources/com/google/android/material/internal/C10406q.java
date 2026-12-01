package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import p731xf.AbstractC20159f;
import p731xf.C20157d;

/* JADX INFO: renamed from: com.google.android.material.internal.q */
/* JADX INFO: loaded from: classes4.dex */
public class C10406q {

    /* JADX INFO: renamed from: c */
    public float f63215c;

    /* JADX INFO: renamed from: d */
    public float f63216d;

    /* JADX INFO: renamed from: g */
    public C20157d f63219g;

    /* JADX INFO: renamed from: a */
    public final TextPaint f63213a = new TextPaint(1);

    /* JADX INFO: renamed from: b */
    public final AbstractC20159f f63214b = new a();

    /* JADX INFO: renamed from: e */
    public boolean f63217e = true;

    /* JADX INFO: renamed from: f */
    public WeakReference<b> f63218f = new WeakReference<>(null);

    /* JADX INFO: renamed from: com.google.android.material.internal.q$a */
    public class a extends AbstractC20159f {
        public a() {
        }

        @Override // p731xf.AbstractC20159f
        /* JADX INFO: renamed from: a */
        public void mo60142a(int i10) {
            C10406q.this.f63217e = true;
            b bVar = (b) C10406q.this.f63218f.get();
            if (bVar != null) {
                bVar.mo59677a();
            }
        }

        @Override // p731xf.AbstractC20159f
        /* JADX INFO: renamed from: b */
        public void mo60143b(Typeface typeface, boolean z10) {
            if (z10) {
                return;
            }
            C10406q.this.f63217e = true;
            b bVar = (b) C10406q.this.f63218f.get();
            if (bVar != null) {
                bVar.mo59677a();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.q$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo59677a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public C10406q(b bVar) {
        m60755j(bVar);
    }

    /* JADX INFO: renamed from: c */
    public final float m60748c(String str) {
        return str == null ? LlmConfig.TEMPERATURE_MIN : Math.abs(this.f63213a.getFontMetrics().ascent);
    }

    /* JADX INFO: renamed from: d */
    public final float m60749d(CharSequence charSequence) {
        return charSequence == null ? LlmConfig.TEMPERATURE_MIN : this.f63213a.measureText(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: e */
    public C20157d m60750e() {
        return this.f63219g;
    }

    /* JADX INFO: renamed from: f */
    public float m60751f(String str) {
        if (!this.f63217e) {
            return this.f63216d;
        }
        m60754i(str);
        return this.f63216d;
    }

    /* JADX INFO: renamed from: g */
    public TextPaint m60752g() {
        return this.f63213a;
    }

    /* JADX INFO: renamed from: h */
    public float m60753h(String str) {
        if (!this.f63217e) {
            return this.f63215c;
        }
        m60754i(str);
        return this.f63215c;
    }

    /* JADX INFO: renamed from: i */
    public final void m60754i(String str) {
        this.f63215c = m60749d(str);
        this.f63216d = m60748c(str);
        this.f63217e = false;
    }

    /* JADX INFO: renamed from: j */
    public void m60755j(b bVar) {
        this.f63218f = new WeakReference<>(bVar);
    }

    /* JADX INFO: renamed from: k */
    public void m60756k(C20157d c20157d, Context context) {
        if (this.f63219g != c20157d) {
            this.f63219g = c20157d;
            if (c20157d != null) {
                c20157d.m95386o(context, this.f63213a, this.f63214b);
                b bVar = this.f63218f.get();
                if (bVar != null) {
                    this.f63213a.drawableState = bVar.getState();
                }
                c20157d.m95385n(context, this.f63213a, this.f63214b);
                this.f63217e = true;
            }
            b bVar2 = this.f63218f.get();
            if (bVar2 != null) {
                bVar2.mo59677a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m60757l(boolean z10) {
        this.f63217e = z10;
    }

    /* JADX INFO: renamed from: m */
    public void m60758m(boolean z10) {
        this.f63217e = z10;
    }

    /* JADX INFO: renamed from: n */
    public void m60759n(Context context) {
        this.f63219g.m95385n(context, this.f63213a, this.f63214b);
    }
}
