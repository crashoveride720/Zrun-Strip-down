package p016an;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: an.y2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0446y2 implements InterfaceC0380i0 {

    /* JADX INFO: renamed from: a */
    public final int f1648a;

    public /* synthetic */ C0446y2(int i10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0 : i10);
    }

    /* JADX INFO: renamed from: a */
    public final int m1628a() {
        return this.f1648a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0446y2) && this.f1648a == ((C0446y2) obj).f1648a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f1648a);
    }

    public String toString() {
        return "UricAcidCardItem(value=" + this.f1648a + ")";
    }

    public C0446y2(int i10) {
        this.f1648a = i10;
    }

    public C0446y2() {
        this(0, 1, null);
    }
}
