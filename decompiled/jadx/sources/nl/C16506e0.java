package nl;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.e0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16506e0 {

    /* JADX INFO: renamed from: a */
    public final int f86074a;

    /* JADX INFO: renamed from: b */
    public final String f86075b;

    /* JADX INFO: renamed from: c */
    public final String f86076c;

    /* JADX INFO: renamed from: d */
    public final long f86077d;

    /* JADX INFO: renamed from: e */
    public final String f86078e;

    /* JADX INFO: renamed from: f */
    public final long f86079f;

    public C16506e0(int i10, String str, String str2, long j10, String str3, long j11) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f86074a = i10;
        this.f86075b = str;
        this.f86076c = str2;
        this.f86077d = j10;
        this.f86078e = str3;
        this.f86079f = j11;
    }

    /* JADX INFO: renamed from: a */
    public final String m82962a() {
        return this.f86076c;
    }

    /* JADX INFO: renamed from: b */
    public final String m82963b() {
        return this.f86075b;
    }

    /* JADX INFO: renamed from: c */
    public final int m82964c() {
        return this.f86074a;
    }

    /* JADX INFO: renamed from: d */
    public final String m82965d() {
        return this.f86078e;
    }

    /* JADX INFO: renamed from: e */
    public final long m82966e() {
        return this.f86077d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16506e0)) {
            return false;
        }
        C16506e0 c16506e0 = (C16506e0) obj;
        return this.f86074a == c16506e0.f86074a && C15526s.m79938b(this.f86075b, c16506e0.f86075b) && C15526s.m79938b(this.f86076c, c16506e0.f86076c) && this.f86077d == c16506e0.f86077d && C15526s.m79938b(this.f86078e, c16506e0.f86078e) && this.f86079f == c16506e0.f86079f;
    }

    /* JADX INFO: renamed from: f */
    public final long m82967f() {
        return this.f86079f;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f86074a) * 31) + this.f86075b.hashCode()) * 31) + this.f86076c.hashCode()) * 31) + Long.hashCode(this.f86077d)) * 31) + this.f86078e.hashCode()) * 31) + Long.hashCode(this.f86079f);
    }

    public String toString() {
        return "WeChatVoiceEntity(id=" + this.f86074a + ", fromUserName=" + this.f86075b + ", friendNickName=" + this.f86076c + ", msgSeq=" + this.f86077d + ", mp3FilePath=" + this.f86078e + ", time=" + this.f86079f + ")";
    }
}
