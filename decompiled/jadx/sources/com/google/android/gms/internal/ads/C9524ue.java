package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ue */
/* JADX INFO: loaded from: classes4.dex */
public final class C9524ue {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9486td[] f57902a;

    public C9524ue(List list) {
        this.f57902a = (InterfaceC9486td[]) list.toArray(new InterfaceC9486td[0]);
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC9486td m56541h(InterfaceC9486td interfaceC9486td, Class cls, i64 i64Var) {
        if (!cls.isAssignableFrom(interfaceC9486td.getClass())) {
            return null;
        }
        InterfaceC9486td interfaceC9486td2 = (InterfaceC9486td) cls.cast(interfaceC9486td);
        if (i64Var.mo48098a(interfaceC9486td2)) {
            return interfaceC9486td2;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final int m56542a() {
        return this.f57902a.length;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC9486td m56543b(int i10) {
        return this.f57902a[i10];
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC9486td m56544c(Class cls, i64 i64Var) {
        for (InterfaceC9486td interfaceC9486td : this.f57902a) {
            InterfaceC9486td interfaceC9486tdM56541h = m56541h(interfaceC9486td, cls, i64Var);
            if (interfaceC9486tdM56541h != null) {
                return interfaceC9486tdM56541h;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final m94 m56545d(Class cls) {
        dc4 dc4Var = m94.f52503b;
        i94 i94Var = new i94();
        for (InterfaceC9486td interfaceC9486td : this.f57902a) {
            if (cls.isAssignableFrom(interfaceC9486td.getClass())) {
                i94Var.m50653g((InterfaceC9486td) cls.cast(interfaceC9486td));
            }
        }
        return i94Var.m50656j();
    }

    /* JADX INFO: renamed from: e */
    public final m94 m56546e(Class cls, i64 i64Var) {
        dc4 dc4Var = m94.f52503b;
        i94 i94Var = new i94();
        for (InterfaceC9486td interfaceC9486td : this.f57902a) {
            InterfaceC9486td interfaceC9486tdM56541h = m56541h(interfaceC9486td, cls, i64Var);
            if (interfaceC9486tdM56541h != null) {
                i94Var.m50653g(interfaceC9486tdM56541h);
            }
        }
        return i94Var.m50656j();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C9524ue.class == obj.getClass() && Arrays.equals(this.f57902a, ((C9524ue) obj).f57902a);
    }

    /* JADX INFO: renamed from: f */
    public final C9524ue m56547f(C9524ue c9524ue) {
        return c9524ue == null ? this : m56548g(c9524ue.f57902a);
    }

    /* JADX INFO: renamed from: g */
    public final C9524ue m56548g(InterfaceC9486td... interfaceC9486tdArr) {
        int length = interfaceC9486tdArr.length;
        if (length == 0) {
            return this;
        }
        InterfaceC9486td[] interfaceC9486tdArr2 = this.f57902a;
        String str = m93.f52494a;
        int length2 = interfaceC9486tdArr2.length;
        Object[] objArrCopyOf = Arrays.copyOf(interfaceC9486tdArr2, length2 + length);
        System.arraycopy(interfaceC9486tdArr, 0, objArrCopyOf, length2, length);
        return new C9524ue(-9223372036854775807L, (InterfaceC9486td[]) objArrCopyOf);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.f57902a) * 31) + Long.hashCode(-9223372036854775807L);
    }

    public final String toString() {
        String string = Arrays.toString(this.f57902a);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 8);
        sb2.append("entries=");
        sb2.append(string);
        sb2.append("");
        return sb2.toString();
    }

    public C9524ue(long j10, InterfaceC9486td... interfaceC9486tdArr) {
        this.f57902a = interfaceC9486tdArr;
    }
}
