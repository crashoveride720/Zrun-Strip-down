package nl;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: nl.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C16499b {

    /* JADX INFO: renamed from: a */
    public final int f86035a;

    /* JADX INFO: renamed from: b */
    public final int f86036b;

    /* JADX INFO: renamed from: c */
    public int f86037c;

    /* JADX INFO: renamed from: d */
    public int f86038d;

    /* JADX INFO: renamed from: e */
    public int f86039e;

    /* JADX INFO: renamed from: f */
    public boolean f86040f;

    /* JADX INFO: renamed from: g */
    public boolean f86041g;

    /* JADX INFO: renamed from: h */
    public int f86042h;

    public /* synthetic */ C16499b(int i10, int i11, int i12, int i13, int i14, boolean z10, boolean z11, int i15, int i16, C15509j c15509j) {
        this((i16 & 1) != 0 ? 0 : i10, i11, i12, i13, i14, z10, (i16 & 64) != 0 ? false : z11, (i16 & 128) != 0 ? 0 : i15);
    }

    /* JADX INFO: renamed from: a */
    public final int m82910a() {
        return this.f86037c;
    }

    /* JADX INFO: renamed from: b */
    public final int m82911b() {
        return this.f86035a;
    }

    /* JADX INFO: renamed from: c */
    public final int m82912c() {
        return this.f86038d;
    }

    /* JADX INFO: renamed from: d */
    public final int m82913d() {
        return this.f86039e;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m82914e() {
        return this.f86041g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16499b)) {
            return false;
        }
        C16499b c16499b = (C16499b) obj;
        return this.f86035a == c16499b.f86035a && this.f86036b == c16499b.f86036b && this.f86037c == c16499b.f86037c && this.f86038d == c16499b.f86038d && this.f86039e == c16499b.f86039e && this.f86040f == c16499b.f86040f && this.f86041g == c16499b.f86041g && this.f86042h == c16499b.f86042h;
    }

    /* JADX INFO: renamed from: f */
    public final int m82915f() {
        return this.f86042h;
    }

    /* JADX INFO: renamed from: g */
    public final int m82916g() {
        return this.f86036b;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m82917h() {
        return this.f86040f;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.f86035a) * 31) + Integer.hashCode(this.f86036b)) * 31) + Integer.hashCode(this.f86037c)) * 31) + Integer.hashCode(this.f86038d)) * 31) + Integer.hashCode(this.f86039e)) * 31) + Boolean.hashCode(this.f86040f)) * 31) + Boolean.hashCode(this.f86041g)) * 31) + Integer.hashCode(this.f86042h);
    }

    /* JADX INFO: renamed from: i */
    public final void m82918i(int i10) {
        this.f86037c = i10;
    }

    /* JADX INFO: renamed from: j */
    public final void m82919j(int i10) {
        this.f86038d = i10;
    }

    /* JADX INFO: renamed from: k */
    public final void m82920k(boolean z10) {
        this.f86040f = z10;
    }

    /* JADX INFO: renamed from: l */
    public final void m82921l(int i10) {
        this.f86039e = i10;
    }

    /* JADX INFO: renamed from: m */
    public final void m82922m(boolean z10) {
        this.f86041g = z10;
    }

    /* JADX INFO: renamed from: n */
    public final void m82923n(int i10) {
        this.f86042h = i10;
    }

    public String toString() {
        return "AlarmClockEntity(id=" + this.f86035a + ", type=" + this.f86036b + ", hour=" + this.f86037c + ", minute=" + this.f86038d + ", repeat=" + this.f86039e + ", isOpen=" + this.f86040f + ", ringSwitch=" + this.f86041g + ", ringTone=" + this.f86042h + ")";
    }

    public C16499b(int i10, int i11, int i12, int i13, int i14, boolean z10, boolean z11, int i15) {
        this.f86035a = i10;
        this.f86036b = i11;
        this.f86037c = i12;
        this.f86038d = i13;
        this.f86039e = i14;
        this.f86040f = z10;
        this.f86041g = z11;
        this.f86042h = i15;
    }
}
