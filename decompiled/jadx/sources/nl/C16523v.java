package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.v */
/* JADX INFO: loaded from: classes5.dex */
public final class C16523v {

    /* JADX INFO: renamed from: a */
    public int f86179a;

    /* JADX INFO: renamed from: b */
    public final int f86180b;

    /* JADX INFO: renamed from: c */
    public final int f86181c;

    /* JADX INFO: renamed from: d */
    public final long f86182d;

    /* JADX INFO: renamed from: e */
    public final String f86183e;

    public C16523v(int i10, int i11, int i12, long j10, String str) {
        str.getClass();
        this.f86179a = i10;
        this.f86180b = i11;
        this.f86181c = i12;
        this.f86182d = j10;
        this.f86183e = str;
    }

    /* JADX INFO: renamed from: a */
    public final int m83077a() {
        return this.f86181c;
    }

    /* JADX INFO: renamed from: b */
    public final int m83078b() {
        return this.f86179a;
    }

    /* JADX INFO: renamed from: c */
    public final String m83079c() {
        return this.f86183e;
    }

    /* JADX INFO: renamed from: d */
    public final long m83080d() {
        return this.f86182d;
    }

    /* JADX INFO: renamed from: e */
    public final int m83081e() {
        return this.f86180b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16523v)) {
            return false;
        }
        C16523v c16523v = (C16523v) obj;
        return this.f86179a == c16523v.f86179a && this.f86180b == c16523v.f86180b && this.f86181c == c16523v.f86181c && this.f86182d == c16523v.f86182d && C15526s.m79938b(this.f86183e, c16523v.f86183e);
    }

    /* JADX INFO: renamed from: f */
    public final void m83082f(int i10) {
        this.f86179a = i10;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f86179a) * 31) + Integer.hashCode(this.f86180b)) * 31) + Integer.hashCode(this.f86181c)) * 31) + Long.hashCode(this.f86182d)) * 31) + this.f86183e.hashCode();
    }

    public String toString() {
        return "SleepEntity(id=" + this.f86179a + ", type=" + this.f86180b + ", duration=" + this.f86181c + ", time=" + this.f86182d + ", mac=" + this.f86183e + ")";
    }

    public /* synthetic */ C16523v(int i10, int i11, int i12, long j10, String str, int i13, C15509j c15509j) {
        this((i13 & 1) != 0 ? 0 : i10, i11, i12, j10, str);
    }
}
