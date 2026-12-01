package cm;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: cm.g1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2259g1 {

    /* JADX INFO: renamed from: a */
    public int f10130a;

    /* JADX INFO: renamed from: b */
    public int f10131b;

    /* JADX INFO: renamed from: c */
    public int f10132c;

    /* JADX INFO: renamed from: d */
    public int f10133d;

    public /* synthetic */ C2259g1(int i10, int i11, int i12, int i13, int i14, C15509j c15509j) {
        this((i14 & 1) != 0 ? 0 : i10, (i14 & 2) != 0 ? 0 : i11, (i14 & 4) != 0 ? 0 : i12, (i14 & 8) != 0 ? 0 : i13);
    }

    /* JADX INFO: renamed from: a */
    public final int m9440a() {
        return this.f10133d;
    }

    /* JADX INFO: renamed from: b */
    public final int m9441b() {
        return this.f10131b;
    }

    /* JADX INFO: renamed from: c */
    public final int m9442c() {
        return this.f10132c;
    }

    /* JADX INFO: renamed from: d */
    public final int m9443d() {
        return this.f10130a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2259g1)) {
            return false;
        }
        C2259g1 c2259g1 = (C2259g1) obj;
        return this.f10130a == c2259g1.f10130a && this.f10131b == c2259g1.f10131b && this.f10132c == c2259g1.f10132c && this.f10133d == c2259g1.f10133d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f10130a) * 31) + Integer.hashCode(this.f10131b)) * 31) + Integer.hashCode(this.f10132c)) * 31) + Integer.hashCode(this.f10133d);
    }

    public String toString() {
        return "SleepModel(totalSleep=" + this.f10130a + ", deepSleep=" + this.f10131b + ", lightSleep=" + this.f10132c + ", awake=" + this.f10133d + ")";
    }

    public C2259g1(int i10, int i11, int i12, int i13) {
        this.f10130a = i10;
        this.f10131b = i11;
        this.f10132c = i12;
        this.f10133d = i13;
    }

    public C2259g1() {
        this(0, 0, 0, 0, 15, null);
    }
}
