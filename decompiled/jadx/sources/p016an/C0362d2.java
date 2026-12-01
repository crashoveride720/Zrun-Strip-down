package p016an;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: an.d2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0362d2 implements InterfaceC0380i0 {

    /* JADX INFO: renamed from: a */
    public final int f1178a;

    /* JADX INFO: renamed from: b */
    public final long f1179b;

    /* JADX INFO: renamed from: c */
    public final int f1180c;

    /* JADX INFO: renamed from: d */
    public final int f1181d;

    /* JADX INFO: renamed from: e */
    public final int f1182e;

    /* JADX INFO: renamed from: f */
    public final int f1183f;

    public /* synthetic */ C0362d2(int i10, long j10, int i11, int i12, int i13, int i14, int i15, C15509j c15509j) {
        this((i15 & 1) != 0 ? -1 : i10, (i15 & 2) != 0 ? 0L : j10, (i15 & 4) != 0 ? 0 : i11, (i15 & 8) != 0 ? 0 : i12, (i15 & 16) != 0 ? 0 : i13, (i15 & 32) != 0 ? 0 : i14);
    }

    /* JADX INFO: renamed from: a */
    public final int m1290a() {
        return this.f1183f;
    }

    /* JADX INFO: renamed from: b */
    public final int m1291b() {
        return this.f1181d;
    }

    /* JADX INFO: renamed from: c */
    public final int m1292c() {
        return this.f1178a;
    }

    /* JADX INFO: renamed from: d */
    public final int m1293d() {
        return this.f1182e;
    }

    /* JADX INFO: renamed from: e */
    public final int m1294e() {
        return this.f1180c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0362d2)) {
            return false;
        }
        C0362d2 c0362d2 = (C0362d2) obj;
        return this.f1178a == c0362d2.f1178a && this.f1179b == c0362d2.f1179b && this.f1180c == c0362d2.f1180c && this.f1181d == c0362d2.f1181d && this.f1182e == c0362d2.f1182e && this.f1183f == c0362d2.f1183f;
    }

    /* JADX INFO: renamed from: f */
    public final long m1295f() {
        return this.f1179b;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f1178a) * 31) + Long.hashCode(this.f1179b)) * 31) + Integer.hashCode(this.f1180c)) * 31) + Integer.hashCode(this.f1181d)) * 31) + Integer.hashCode(this.f1182e)) * 31) + Integer.hashCode(this.f1183f);
    }

    public String toString() {
        return "SportCardItem(mode=" + this.f1178a + ", time=" + this.f1179b + ", sportTime=" + this.f1180c + ", distance=" + this.f1181d + ", speed=" + this.f1182e + ", calories=" + this.f1183f + ")";
    }

    public C0362d2(int i10, long j10, int i11, int i12, int i13, int i14) {
        this.f1178a = i10;
        this.f1179b = j10;
        this.f1180c = i11;
        this.f1181d = i12;
        this.f1182e = i13;
        this.f1183f = i14;
    }

    public C0362d2() {
        this(0, 0L, 0, 0, 0, 0, 63, null);
    }
}
