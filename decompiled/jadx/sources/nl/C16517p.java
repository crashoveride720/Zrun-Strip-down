package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C16517p {

    /* JADX INFO: renamed from: a */
    public final long f86143a;

    /* JADX INFO: renamed from: b */
    public final String f86144b;

    /* JADX INFO: renamed from: c */
    public final long f86145c;

    /* JADX INFO: renamed from: d */
    public final long f86146d;

    /* JADX INFO: renamed from: e */
    public final String f86147e;

    /* JADX INFO: renamed from: f */
    public final String f86148f;

    /* JADX INFO: renamed from: g */
    public final String f86149g;

    public C16517p(long j10, String str, long j11, long j12, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f86143a = j10;
        this.f86144b = str;
        this.f86145c = j11;
        this.f86146d = j12;
        this.f86147e = str2;
        this.f86148f = str3;
        this.f86149g = str4;
    }

    /* JADX INFO: renamed from: a */
    public final String m83041a() {
        return this.f86147e;
    }

    /* JADX INFO: renamed from: b */
    public final long m83042b() {
        return this.f86145c;
    }

    /* JADX INFO: renamed from: c */
    public final long m83043c() {
        return this.f86146d;
    }

    /* JADX INFO: renamed from: d */
    public final long m83044d() {
        return this.f86143a;
    }

    /* JADX INFO: renamed from: e */
    public final String m83045e() {
        return this.f86148f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16517p)) {
            return false;
        }
        C16517p c16517p = (C16517p) obj;
        return this.f86143a == c16517p.f86143a && C15526s.m79938b(this.f86144b, c16517p.f86144b) && this.f86145c == c16517p.f86145c && this.f86146d == c16517p.f86146d && C15526s.m79938b(this.f86147e, c16517p.f86147e) && C15526s.m79938b(this.f86148f, c16517p.f86148f) && C15526s.m79938b(this.f86149g, c16517p.f86149g);
    }

    /* JADX INFO: renamed from: f */
    public final String m83046f() {
        return this.f86149g;
    }

    /* JADX INFO: renamed from: g */
    public final String m83047g() {
        return this.f86144b;
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(this.f86143a) * 31) + this.f86144b.hashCode()) * 31) + Long.hashCode(this.f86145c)) * 31) + Long.hashCode(this.f86146d)) * 31) + this.f86147e.hashCode()) * 31) + this.f86148f.hashCode()) * 31) + this.f86149g.hashCode();
    }

    public String toString() {
        return "InterpretationHistoryEntity(id=" + this.f86143a + ", title=" + this.f86144b + ", createTime=" + this.f86145c + ", duration=" + this.f86146d + ", audioFilePath=" + this.f86147e + ", sourceLanguage=" + this.f86148f + ", targetLanguage=" + this.f86149g + ")";
    }

    public /* synthetic */ C16517p(long j10, String str, long j11, long j12, String str2, String str3, String str4, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? 0L : j10, str, j11, j12, str2, str3, str4);
    }
}
