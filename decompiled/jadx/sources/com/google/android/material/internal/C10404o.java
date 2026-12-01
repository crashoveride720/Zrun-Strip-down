package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.google.android.material.internal.o */
/* JADX INFO: loaded from: classes4.dex */
public final class C10404o {

    /* JADX INFO: renamed from: n */
    public static final int f63199n = 1;

    /* JADX INFO: renamed from: a */
    public CharSequence f63200a;

    /* JADX INFO: renamed from: b */
    public final TextPaint f63201b;

    /* JADX INFO: renamed from: c */
    public final int f63202c;

    /* JADX INFO: renamed from: e */
    public int f63204e;

    /* JADX INFO: renamed from: l */
    public boolean f63211l;

    /* JADX INFO: renamed from: d */
    public int f63203d = 0;

    /* JADX INFO: renamed from: f */
    public Layout.Alignment f63205f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g */
    public int f63206g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h */
    public float f63207h = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: i */
    public float f63208i = 1.0f;

    /* JADX INFO: renamed from: j */
    public int f63209j = f63199n;

    /* JADX INFO: renamed from: k */
    public boolean f63210k = true;

    /* JADX INFO: renamed from: m */
    public TextUtils.TruncateAt f63212m = null;

    /* JADX INFO: renamed from: com.google.android.material.internal.o$a */
    public static class a extends Exception {
    }

    public C10404o(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f63200a = charSequence;
        this.f63201b = textPaint;
        this.f63202c = i10;
        this.f63204e = charSequence.length();
    }

    /* JADX INFO: renamed from: b */
    public static C10404o m60736b(CharSequence charSequence, TextPaint textPaint, int i10) {
        return new C10404o(charSequence, textPaint, i10);
    }

    /* JADX INFO: renamed from: a */
    public StaticLayout m60737a() throws a {
        if (this.f63200a == null) {
            this.f63200a = "";
        }
        int iMax = Math.max(0, this.f63202c);
        CharSequence charSequenceEllipsize = this.f63200a;
        if (this.f63206g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f63201b, iMax, this.f63212m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f63204e);
        this.f63204e = iMin;
        if (this.f63211l && this.f63206g == 1) {
            this.f63205f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f63203d, iMin, this.f63201b, iMax);
        builderObtain.setAlignment(this.f63205f);
        builderObtain.setIncludePad(this.f63210k);
        builderObtain.setTextDirection(this.f63211l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f63212m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f63206g);
        float f10 = this.f63207h;
        if (f10 != LlmConfig.TEMPERATURE_MIN || this.f63208i != 1.0f) {
            builderObtain.setLineSpacing(f10, this.f63208i);
        }
        if (this.f63206g > 1) {
            builderObtain.setHyphenationFrequency(this.f63209j);
        }
        return builderObtain.build();
    }

    /* JADX INFO: renamed from: c */
    public C10404o m60738c(Layout.Alignment alignment) {
        this.f63205f = alignment;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C10404o m60739d(TextUtils.TruncateAt truncateAt) {
        this.f63212m = truncateAt;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C10404o m60740e(int i10) {
        this.f63209j = i10;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C10404o m60741f(boolean z10) {
        this.f63210k = z10;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C10404o m60742g(boolean z10) {
        this.f63211l = z10;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public C10404o m60743h(float f10, float f11) {
        this.f63207h = f10;
        this.f63208i = f11;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C10404o m60744i(int i10) {
        this.f63206g = i10;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public C10404o m60745j(InterfaceC10405p interfaceC10405p) {
        return this;
    }
}
