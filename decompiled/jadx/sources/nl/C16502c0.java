package nl;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.c0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16502c0 {

    /* JADX INFO: renamed from: a */
    public final int f86051a;

    /* JADX INFO: renamed from: b */
    public int f86052b;

    /* JADX INFO: renamed from: c */
    public int f86053c;

    /* JADX INFO: renamed from: d */
    public int f86054d;

    /* JADX INFO: renamed from: e */
    public int f86055e;

    /* JADX INFO: renamed from: f */
    public String f86056f;

    public C16502c0(int i10, int i11, int i12, int i13, int i14, String str) {
        str.getClass();
        this.f86051a = i10;
        this.f86052b = i11;
        this.f86053c = i12;
        this.f86054d = i13;
        this.f86055e = i14;
        this.f86056f = str;
    }

    /* JADX INFO: renamed from: a */
    public final int m82934a() {
        return this.f86053c;
    }

    /* JADX INFO: renamed from: b */
    public final String m82935b() {
        return this.f86056f;
    }

    /* JADX INFO: renamed from: c */
    public final int m82936c() {
        return this.f86054d;
    }

    /* JADX INFO: renamed from: d */
    public final int m82937d() {
        return this.f86051a;
    }

    /* JADX INFO: renamed from: e */
    public final int m82938e() {
        return this.f86052b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16502c0)) {
            return false;
        }
        C16502c0 c16502c0 = (C16502c0) obj;
        return this.f86051a == c16502c0.f86051a && this.f86052b == c16502c0.f86052b && this.f86053c == c16502c0.f86053c && this.f86054d == c16502c0.f86054d && this.f86055e == c16502c0.f86055e && C15526s.m79938b(this.f86056f, c16502c0.f86056f);
    }

    /* JADX INFO: renamed from: f */
    public final int m82939f() {
        return this.f86055e;
    }

    /* JADX INFO: renamed from: g */
    public final void m82940g(int i10) {
        this.f86053c = i10;
    }

    /* JADX INFO: renamed from: h */
    public final void m82941h(String str) {
        str.getClass();
        this.f86056f = str;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f86051a) * 31) + Integer.hashCode(this.f86052b)) * 31) + Integer.hashCode(this.f86053c)) * 31) + Integer.hashCode(this.f86054d)) * 31) + Integer.hashCode(this.f86055e)) * 31) + this.f86056f.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final void m82942i(int i10) {
        this.f86054d = i10;
    }

    /* JADX INFO: renamed from: j */
    public final void m82943j(int i10) {
        this.f86052b = i10;
    }

    /* JADX INFO: renamed from: k */
    public final void m82944k(int i10) {
        this.f86055e = i10;
    }

    public String toString() {
        return "UserInfoEntity(id=" + this.f86051a + ", sex=" + this.f86052b + ", age=" + this.f86053c + ", height=" + this.f86054d + ", weight=" + this.f86055e + ", birthDay=" + this.f86056f + ")";
    }
}
