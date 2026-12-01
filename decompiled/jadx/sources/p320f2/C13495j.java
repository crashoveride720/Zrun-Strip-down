package p320f2;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.emoji2.text.C0921f;
import p343g2.C13813a;

/* JADX INFO: renamed from: f2.j */
/* JADX INFO: loaded from: classes.dex */
public class C13495j {

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal<C13813a> f75548d = new ThreadLocal<>();

    /* JADX INFO: renamed from: a */
    public final int f75549a;

    /* JADX INFO: renamed from: b */
    public final C0921f f75550b;

    /* JADX INFO: renamed from: c */
    public volatile int f75551c = 0;

    public C13495j(C0921f c0921f, int i10) {
        this.f75550b = c0921f;
        this.f75549a = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m72210a(Canvas canvas, float f10, float f11, Paint paint) {
        Typeface typefaceM4739g = this.f75550b.m4739g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(typefaceM4739g);
        canvas.drawText(this.f75550b.m4735c(), this.f75549a * 2, 2, f10, f11, paint);
        paint.setTypeface(typeface);
    }

    /* JADX INFO: renamed from: b */
    public int m72211b(int i10) {
        return m72216g().m73294h(i10);
    }

    /* JADX INFO: renamed from: c */
    public int m72212c() {
        return m72216g().m73295i();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    /* JADX INFO: renamed from: d */
    public int m72213d() {
        return this.f75551c & 3;
    }

    /* JADX INFO: renamed from: e */
    public int m72214e() {
        return m72216g().m73297k();
    }

    /* JADX INFO: renamed from: f */
    public int m72215f() {
        return m72216g().m73298l();
    }

    /* JADX INFO: renamed from: g */
    public final C13813a m72216g() {
        ThreadLocal<C13813a> threadLocal = f75548d;
        C13813a c13813a = threadLocal.get();
        if (c13813a == null) {
            c13813a = new C13813a();
            threadLocal.set(c13813a);
        }
        this.f75550b.m4736d().m73305j(c13813a, this.f75549a);
        return c13813a;
    }

    /* JADX INFO: renamed from: h */
    public short m72217h() {
        return m72216g().m73299m();
    }

    /* JADX INFO: renamed from: i */
    public int m72218i() {
        return m72216g().m73300n();
    }

    /* JADX INFO: renamed from: j */
    public boolean m72219j() {
        return m72216g().m73296j();
    }

    /* JADX INFO: renamed from: k */
    public boolean m72220k() {
        return (this.f75551c & 4) > 0;
    }

    /* JADX INFO: renamed from: l */
    public void m72221l(boolean z10) {
        int iM72213d = m72213d();
        if (z10) {
            this.f75551c = iM72213d | 4;
        } else {
            this.f75551c = iM72213d;
        }
    }

    @SuppressLint({"KotlinPropertyAccess"})
    /* JADX INFO: renamed from: m */
    public void m72222m(boolean z10) {
        int i10 = this.f75551c & 4;
        this.f75551c = z10 ? i10 | 2 : i10 | 1;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        sb2.append(Integer.toHexString(m72215f()));
        sb2.append(", codepoints:");
        int iM72212c = m72212c();
        for (int i10 = 0; i10 < iM72212c; i10++) {
            sb2.append(Integer.toHexString(m72211b(i10)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
