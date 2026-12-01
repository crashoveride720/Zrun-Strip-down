package id;

import java.util.Arrays;

/* JADX INFO: renamed from: id.u */
/* JADX INFO: loaded from: classes3.dex */
public final class C14607u {

    /* JADX INFO: renamed from: a */
    public final int f79976a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC14606t[] f79977b;

    /* JADX INFO: renamed from: c */
    public int f79978c;

    public C14607u(InterfaceC14606t... interfaceC14606tArr) {
        this.f79977b = interfaceC14606tArr;
        this.f79976a = interfaceC14606tArr.length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C14607u.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f79977b, ((C14607u) obj).f79977b);
    }

    public int hashCode() {
        if (this.f79978c == 0) {
            this.f79978c = 527 + Arrays.hashCode(this.f79977b);
        }
        return this.f79978c;
    }
}
