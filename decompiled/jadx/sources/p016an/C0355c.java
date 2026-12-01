package p016an;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: an.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C0355c implements InterfaceC0380i0 {

    /* JADX INFO: renamed from: a */
    public final int f1165a;

    /* JADX INFO: renamed from: b */
    public final int f1166b;

    public /* synthetic */ C0355c(int i10, int i11, int i12, C15509j c15509j) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11);
    }

    /* JADX INFO: renamed from: a */
    public final int m1281a() {
        return this.f1166b;
    }

    /* JADX INFO: renamed from: b */
    public final int m1282b() {
        return this.f1165a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0355c)) {
            return false;
        }
        C0355c c0355c = (C0355c) obj;
        return this.f1165a == c0355c.f1165a && this.f1166b == c0355c.f1166b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f1165a) * 31) + Integer.hashCode(this.f1166b);
    }

    public String toString() {
        return "BloodPressureCardItem(systolic=" + this.f1165a + ", diastolic=" + this.f1166b + ")";
    }

    public C0355c(int i10, int i11) {
        this.f1165a = i10;
        this.f1166b = i11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0355c() {
        int i10 = 0;
        this(i10, i10, 3, null);
    }
}
