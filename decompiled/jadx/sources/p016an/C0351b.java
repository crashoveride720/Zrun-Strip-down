package p016an;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: an.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C0351b implements InterfaceC0380i0 {

    /* JADX INFO: renamed from: a */
    public final int f1164a;

    public /* synthetic */ C0351b(int i10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0 : i10);
    }

    /* JADX INFO: renamed from: a */
    public final int m1269a() {
        return this.f1164a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0351b) && this.f1164a == ((C0351b) obj).f1164a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f1164a);
    }

    public String toString() {
        return "BloodOxygenCardItem(value=" + this.f1164a + ")";
    }

    public C0351b(int i10) {
        this.f1164a = i10;
    }

    public C0351b() {
        this(0, 1, null);
    }
}
