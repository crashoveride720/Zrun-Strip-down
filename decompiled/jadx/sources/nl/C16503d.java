package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C16503d {

    /* JADX INFO: renamed from: a */
    public int f86057a;

    /* JADX INFO: renamed from: b */
    public int f86058b;

    /* JADX INFO: renamed from: c */
    public int f86059c;

    /* JADX INFO: renamed from: d */
    public long f86060d;

    /* JADX INFO: renamed from: e */
    public final String f86061e;

    public C16503d(int i10, int i11, int i12, long j10, String str) {
        str.getClass();
        this.f86057a = i10;
        this.f86058b = i11;
        this.f86059c = i12;
        this.f86060d = j10;
        this.f86061e = str;
    }

    /* JADX INFO: renamed from: a */
    public final int m82945a() {
        return this.f86059c;
    }

    /* JADX INFO: renamed from: b */
    public final int m82946b() {
        return this.f86057a;
    }

    /* JADX INFO: renamed from: c */
    public final String m82947c() {
        return this.f86061e;
    }

    /* JADX INFO: renamed from: d */
    public final int m82948d() {
        return this.f86058b;
    }

    /* JADX INFO: renamed from: e */
    public final long m82949e() {
        return this.f86060d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16503d)) {
            return false;
        }
        C16503d c16503d = (C16503d) obj;
        return this.f86057a == c16503d.f86057a && this.f86058b == c16503d.f86058b && this.f86059c == c16503d.f86059c && this.f86060d == c16503d.f86060d && C15526s.m79938b(this.f86061e, c16503d.f86061e);
    }

    /* JADX INFO: renamed from: f */
    public final void m82950f(int i10) {
        this.f86057a = i10;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f86057a) * 31) + Integer.hashCode(this.f86058b)) * 31) + Integer.hashCode(this.f86059c)) * 31) + Long.hashCode(this.f86060d)) * 31) + this.f86061e.hashCode();
    }

    public String toString() {
        return "BPEntity(id=" + this.f86057a + ", systolic=" + this.f86058b + ", diastolic=" + this.f86059c + ", time=" + this.f86060d + ", mac=" + this.f86061e + ")";
    }

    public /* synthetic */ C16503d(int i10, int i11, int i12, long j10, String str, int i13, C15509j c15509j) {
        this((i13 & 1) != 0 ? 0 : i10, i11, i12, j10, str);
    }
}
