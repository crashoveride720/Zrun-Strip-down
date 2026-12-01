package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C16521t {

    /* JADX INFO: renamed from: a */
    public final long f86167a;

    /* JADX INFO: renamed from: b */
    public String f86168b;

    /* JADX INFO: renamed from: c */
    public final long f86169c;

    /* JADX INFO: renamed from: d */
    public final long f86170d;

    /* JADX INFO: renamed from: e */
    public final String f86171e;

    /* JADX INFO: renamed from: f */
    public final int f86172f;

    /* JADX INFO: renamed from: g */
    public final String f86173g;

    /* JADX INFO: renamed from: h */
    public final String f86174h;

    public /* synthetic */ C16521t(long j10, String str, long j11, long j12, String str2, int i10, String str3, String str4, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0L : j10, str, j11, (i11 & 8) != 0 ? 0L : j12, str2, (i11 & 32) != 0 ? 1 : i10, (i11 & 64) != 0 ? null : str3, (i11 & 128) != 0 ? null : str4);
    }

    /* JADX INFO: renamed from: a */
    public final String m83065a() {
        return this.f86173g;
    }

    /* JADX INFO: renamed from: b */
    public final long m83066b() {
        return this.f86169c;
    }

    /* JADX INFO: renamed from: c */
    public final long m83067c() {
        return this.f86170d;
    }

    /* JADX INFO: renamed from: d */
    public final String m83068d() {
        return this.f86171e;
    }

    /* JADX INFO: renamed from: e */
    public final long m83069e() {
        return this.f86167a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16521t)) {
            return false;
        }
        C16521t c16521t = (C16521t) obj;
        return this.f86167a == c16521t.f86167a && C15526s.m79938b(this.f86168b, c16521t.f86168b) && this.f86169c == c16521t.f86169c && this.f86170d == c16521t.f86170d && C15526s.m79938b(this.f86171e, c16521t.f86171e) && this.f86172f == c16521t.f86172f && C15526s.m79938b(this.f86173g, c16521t.f86173g) && C15526s.m79938b(this.f86174h, c16521t.f86174h);
    }

    /* JADX INFO: renamed from: f */
    public final int m83070f() {
        return this.f86172f;
    }

    /* JADX INFO: renamed from: g */
    public final String m83071g() {
        return this.f86174h;
    }

    /* JADX INFO: renamed from: h */
    public final String m83072h() {
        return this.f86168b;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Long.hashCode(this.f86167a) * 31) + this.f86168b.hashCode()) * 31) + Long.hashCode(this.f86169c)) * 31) + Long.hashCode(this.f86170d)) * 31) + this.f86171e.hashCode()) * 31) + Integer.hashCode(this.f86172f)) * 31;
        String str = this.f86173g;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f86174h;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "RecordEntity(id=" + this.f86167a + ", title=" + this.f86168b + ", dateTime=" + this.f86169c + ", duration=" + this.f86170d + ", filePath=" + this.f86171e + ", recordType=" + this.f86172f + ", audioTranscriptionJson=" + this.f86173g + ", summarizationJson=" + this.f86174h + ")";
    }

    public C16521t(long j10, String str, long j11, long j12, String str2, int i10, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.f86167a = j10;
        this.f86168b = str;
        this.f86169c = j11;
        this.f86170d = j12;
        this.f86171e = str2;
        this.f86172f = i10;
        this.f86173g = str3;
        this.f86174h = str4;
    }
}
