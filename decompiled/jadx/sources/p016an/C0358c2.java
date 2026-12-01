package p016an;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: an.c2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0358c2 implements InterfaceC0380i0 {

    /* JADX INFO: renamed from: a */
    public final int f1167a;

    /* JADX INFO: renamed from: b */
    public final int f1168b;

    public /* synthetic */ C0358c2(int i10, int i11, int i12, C15509j c15509j) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11);
    }

    /* JADX INFO: renamed from: a */
    public final int m1283a() {
        return this.f1168b;
    }

    /* JADX INFO: renamed from: b */
    public final int m1284b() {
        return this.f1167a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0358c2)) {
            return false;
        }
        C0358c2 c0358c2 = (C0358c2) obj;
        return this.f1167a == c0358c2.f1167a && this.f1168b == c0358c2.f1168b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f1167a) * 31) + Integer.hashCode(this.f1168b);
    }

    public String toString() {
        return "SleepHeartCardItem(sleepMinutes=" + this.f1167a + ", heartRate=" + this.f1168b + ")";
    }

    public C0358c2(int i10, int i11) {
        this.f1167a = i10;
        this.f1168b = i11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0358c2() {
        int i10 = 0;
        this(i10, i10, 3, null);
    }
}
