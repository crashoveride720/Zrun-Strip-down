package p320f2;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import p630t1.C18595i;

/* JADX INFO: renamed from: f2.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13491f extends ReplacementSpan {

    /* JADX INFO: renamed from: b */
    public final C13495j f75536b;

    /* JADX INFO: renamed from: a */
    public final Paint.FontMetricsInt f75535a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c */
    public short f75537c = -1;

    /* JADX INFO: renamed from: d */
    public short f75538d = -1;

    /* JADX INFO: renamed from: e */
    public float f75539e = 1.0f;

    public AbstractC13491f(C13495j c13495j) {
        C18595i.m90008h(c13495j, "rasterizer cannot be null");
        this.f75536b = c13495j;
    }

    /* JADX INFO: renamed from: a */
    public final C13495j m72188a() {
        return this.f75536b;
    }

    /* JADX INFO: renamed from: b */
    public final int m72189b() {
        return this.f75537c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f75535a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f75535a;
        this.f75539e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f75536b.m72214e();
        this.f75538d = (short) (this.f75536b.m72214e() * this.f75539e);
        short sM72218i = (short) (this.f75536b.m72218i() * this.f75539e);
        this.f75537c = sM72218i;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f75535a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sM72218i;
    }
}
