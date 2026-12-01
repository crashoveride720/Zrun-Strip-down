package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.d0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16504d0 {

    /* JADX INFO: renamed from: a */
    public final int f86062a;

    /* JADX INFO: renamed from: b */
    public final String f86063b;

    /* JADX INFO: renamed from: c */
    public final String f86064c;

    /* JADX INFO: renamed from: d */
    public final String f86065d;

    /* JADX INFO: renamed from: e */
    public final long f86066e;

    public C16504d0(int i10, String str, String str2, String str3, long j10) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f86062a = i10;
        this.f86063b = str;
        this.f86064c = str2;
        this.f86065d = str3;
        this.f86066e = j10;
    }

    /* JADX INFO: renamed from: a */
    public final String m82951a() {
        return this.f86064c;
    }

    /* JADX INFO: renamed from: b */
    public final int m82952b() {
        return this.f86062a;
    }

    /* JADX INFO: renamed from: c */
    public final String m82953c() {
        return this.f86063b;
    }

    /* JADX INFO: renamed from: d */
    public final String m82954d() {
        return this.f86065d;
    }

    /* JADX INFO: renamed from: e */
    public final long m82955e() {
        return this.f86066e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16504d0)) {
            return false;
        }
        C16504d0 c16504d0 = (C16504d0) obj;
        return this.f86062a == c16504d0.f86062a && C15526s.m79938b(this.f86063b, c16504d0.f86063b) && C15526s.m79938b(this.f86064c, c16504d0.f86064c) && C15526s.m79938b(this.f86065d, c16504d0.f86065d) && this.f86066e == c16504d0.f86066e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f86062a) * 31) + this.f86063b.hashCode()) * 31) + this.f86064c.hashCode()) * 31) + this.f86065d.hashCode()) * 31) + Long.hashCode(this.f86066e);
    }

    public String toString() {
        return "VideoDialEntity(id=" + this.f86062a + ", mac=" + this.f86063b + ", aviFilePath=" + this.f86064c + ", mp4FilePath=" + this.f86065d + ", time=" + this.f86066e + ")";
    }

    public /* synthetic */ C16504d0(int i10, String str, String str2, String str3, long j10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0 : i10, str, str2, str3, j10);
    }
}
