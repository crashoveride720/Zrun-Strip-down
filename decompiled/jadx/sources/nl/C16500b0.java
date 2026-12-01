package nl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.b0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16500b0 {

    /* JADX INFO: renamed from: a */
    public int f86043a;

    /* JADX INFO: renamed from: b */
    public final int f86044b;

    /* JADX INFO: renamed from: c */
    public final long f86045c;

    /* JADX INFO: renamed from: d */
    public final String f86046d;

    public /* synthetic */ C16500b0(int i10, int i11, long j10, String str, int i12, C15509j c15509j) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, j10, str);
    }

    /* JADX INFO: renamed from: a */
    public final int m82924a() {
        return this.f86043a;
    }

    /* JADX INFO: renamed from: b */
    public final String m82925b() {
        return this.f86046d;
    }

    /* JADX INFO: renamed from: c */
    public final long m82926c() {
        return this.f86045c;
    }

    /* JADX INFO: renamed from: d */
    public final int m82927d() {
        return this.f86044b;
    }

    /* JADX INFO: renamed from: e */
    public final void m82928e(int i10) {
        this.f86043a = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16500b0)) {
            return false;
        }
        C16500b0 c16500b0 = (C16500b0) obj;
        return this.f86043a == c16500b0.f86043a && this.f86044b == c16500b0.f86044b && this.f86045c == c16500b0.f86045c && C15526s.m79938b(this.f86046d, c16500b0.f86046d);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f86043a) * 31) + Integer.hashCode(this.f86044b)) * 31) + Long.hashCode(this.f86045c)) * 31) + this.f86046d.hashCode();
    }

    public String toString() {
        return "UricAcidEntity(id=" + this.f86043a + ", uacValue=" + this.f86044b + ", time=" + this.f86045c + ", mac=" + this.f86046d + ")";
    }

    public C16500b0(int i10, int i11, long j10, String str) {
        str.getClass();
        this.f86043a = i10;
        this.f86044b = i11;
        this.f86045c = j10;
        this.f86046d = str;
    }
}
