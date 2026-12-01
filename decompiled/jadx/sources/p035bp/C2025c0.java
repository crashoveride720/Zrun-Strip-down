package p035bp;

import bo.InterfaceC2018i;
import p020ap.EnumC1304a;
import p267cp.C12888h;
import p290dp.C13185e0;
import p614rp.C18211b1;
import p614rp.C18230i0;

/* JADX INFO: renamed from: bp.c0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2025c0 {

    /* JADX INFO: renamed from: a */
    public static final C13185e0 f9314a = new C13185e0("NO_VALUE");

    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC2057v<T> m8675a(int i10, int i11, EnumC1304a enumC1304a) {
        if (i10 < 0) {
            C18211b1.m88531a("replay cannot be negative, but was ", i10);
            return null;
        }
        if (i11 < 0) {
            C18211b1.m88531a("extraBufferCapacity cannot be negative, but was ", i11);
            return null;
        }
        if (i10 <= 0 && i11 <= 0 && enumC1304a != EnumC1304a.SUSPEND) {
            C18230i0.m88597a("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ", enumC1304a);
            return null;
        }
        int i12 = i11 + i10;
        if (i12 < 0) {
            i12 = Integer.MAX_VALUE;
        }
        return new C2023b0(i10, i12, enumC1304a);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC2057v m8676b(int i10, int i11, EnumC1304a enumC1304a, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            enumC1304a = EnumC1304a.SUSPEND;
        }
        return m8675a(i10, i11, enumC1304a);
    }

    /* JADX INFO: renamed from: e */
    public static final <T> InterfaceC2026d<T> m8679e(InterfaceC2021a0<? extends T> interfaceC2021a0, InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a) {
        return ((i10 == 0 || i10 == -3) && enumC1304a == EnumC1304a.SUSPEND) ? interfaceC2021a0 : new C12888h(interfaceC2021a0, interfaceC2018i, i10, enumC1304a);
    }

    /* JADX INFO: renamed from: f */
    public static final Object m8680f(Object[] objArr, long j10) {
        return objArr[((int) j10) & (objArr.length - 1)];
    }

    /* JADX INFO: renamed from: g */
    public static final void m8681g(Object[] objArr, long j10, Object obj) {
        objArr[((int) j10) & (objArr.length - 1)] = obj;
    }
}
