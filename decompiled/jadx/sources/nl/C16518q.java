package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C16518q {

    /* JADX INFO: renamed from: a */
    public final long f86150a;

    /* JADX INFO: renamed from: b */
    public final long f86151b;

    /* JADX INFO: renamed from: c */
    public final long f86152c;

    /* JADX INFO: renamed from: d */
    public final String f86153d;

    /* JADX INFO: renamed from: e */
    public final String f86154e;

    /* JADX INFO: renamed from: f */
    public final int f86155f;

    public C16518q(long j10, long j11, long j12, String str, String str2, int i10) {
        str.getClass();
        str2.getClass();
        this.f86150a = j10;
        this.f86151b = j11;
        this.f86152c = j12;
        this.f86153d = str;
        this.f86154e = str2;
        this.f86155f = i10;
    }

    /* JADX INFO: renamed from: a */
    public final long m83048a() {
        return this.f86151b;
    }

    /* JADX INFO: renamed from: b */
    public final long m83049b() {
        return this.f86150a;
    }

    /* JADX INFO: renamed from: c */
    public final int m83050c() {
        return this.f86155f;
    }

    /* JADX INFO: renamed from: d */
    public final String m83051d() {
        return this.f86153d;
    }

    /* JADX INFO: renamed from: e */
    public final long m83052e() {
        return this.f86152c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16518q)) {
            return false;
        }
        C16518q c16518q = (C16518q) obj;
        return this.f86150a == c16518q.f86150a && this.f86151b == c16518q.f86151b && this.f86152c == c16518q.f86152c && C15526s.m79938b(this.f86153d, c16518q.f86153d) && C15526s.m79938b(this.f86154e, c16518q.f86154e) && this.f86155f == c16518q.f86155f;
    }

    /* JADX INFO: renamed from: f */
    public final String m83053f() {
        return this.f86154e;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.f86150a) * 31) + Long.hashCode(this.f86151b)) * 31) + Long.hashCode(this.f86152c)) * 31) + this.f86153d.hashCode()) * 31) + this.f86154e.hashCode()) * 31) + Integer.hashCode(this.f86155f);
    }

    public String toString() {
        return "InterpretationSubtitleEntity(id=" + this.f86150a + ", historyId=" + this.f86151b + ", timestamp=" + this.f86152c + ", sourceText=" + this.f86153d + ", translationText=" + this.f86154e + ", sequenceNumber=" + this.f86155f + ")";
    }

    public /* synthetic */ C16518q(long j10, long j11, long j12, String str, String str2, int i10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0L : j10, j11, j12, str, str2, i10);
    }
}
