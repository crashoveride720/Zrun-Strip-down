package p016an;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: an.w2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0438w2 implements InterfaceC0380i0 {

    /* JADX INFO: renamed from: a */
    public final int f1644a;

    public /* synthetic */ C0438w2(int i10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0 : i10);
    }

    /* JADX INFO: renamed from: a */
    public final int m1626a() {
        return this.f1644a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0438w2) && this.f1644a == ((C0438w2) obj).f1644a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f1644a);
    }

    public String toString() {
        return "StressCardItem(value=" + this.f1644a + ")";
    }

    public C0438w2(int i10) {
        this.f1644a = i10;
    }

    public C0438w2() {
        this(0, 1, null);
    }
}
