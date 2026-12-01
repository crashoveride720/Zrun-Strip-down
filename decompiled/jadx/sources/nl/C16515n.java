package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C16515n {

    /* JADX INFO: renamed from: a */
    public int f86133a;

    /* JADX INFO: renamed from: b */
    public int f86134b;

    /* JADX INFO: renamed from: c */
    public long f86135c;

    /* JADX INFO: renamed from: d */
    public final String f86136d;

    public C16515n(int i10, int i11, long j10, String str) {
        str.getClass();
        this.f86133a = i10;
        this.f86134b = i11;
        this.f86135c = j10;
        this.f86136d = str;
    }

    /* JADX INFO: renamed from: a */
    public final int m83030a() {
        return this.f86134b;
    }

    /* JADX INFO: renamed from: b */
    public final int m83031b() {
        return this.f86133a;
    }

    /* JADX INFO: renamed from: c */
    public final String m83032c() {
        return this.f86136d;
    }

    /* JADX INFO: renamed from: d */
    public final long m83033d() {
        return this.f86135c;
    }

    /* JADX INFO: renamed from: e */
    public final void m83034e(int i10) {
        this.f86133a = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16515n)) {
            return false;
        }
        C16515n c16515n = (C16515n) obj;
        return this.f86133a == c16515n.f86133a && this.f86134b == c16515n.f86134b && this.f86135c == c16515n.f86135c && C15526s.m79938b(this.f86136d, c16515n.f86136d);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f86133a) * 31) + Integer.hashCode(this.f86134b)) * 31) + Long.hashCode(this.f86135c)) * 31) + this.f86136d.hashCode();
    }

    public String toString() {
        return "HeartRateEntity(id=" + this.f86133a + ", hrValue=" + this.f86134b + ", time=" + this.f86135c + ", mac=" + this.f86136d + ")";
    }

    public /* synthetic */ C16515n(int i10, int i11, long j10, String str, int i12, C15509j c15509j) {
        this((i12 & 1) != 0 ? 0 : i10, i11, j10, str);
    }
}
