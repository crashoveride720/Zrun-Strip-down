package p754yb;

import java.io.EOFException;
import java.io.IOException;
import p640tb.C18798j2;

/* JADX INFO: renamed from: yb.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C20592k {
    /* JADX INFO: renamed from: a */
    public static void m97108a(boolean z10, String str) throws C18798j2 {
        if (!z10) {
            throw C18798j2.m91184a(str, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m97109b(InterfaceC20590i interfaceC20590i, byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        try {
            return interfaceC20590i.mo97089b(bArr, i10, i11, z10);
        } catch (EOFException e10) {
            if (z10) {
                return false;
            }
            throw e10;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m97110c(InterfaceC20590i interfaceC20590i, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        while (i12 < i11) {
            int iMo97093h = interfaceC20590i.mo97093h(bArr, i10 + i12, i11 - i12);
            if (iMo97093h == -1) {
                break;
            }
            i12 += iMo97093h;
        }
        return i12;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m97111d(InterfaceC20590i interfaceC20590i, byte[] bArr, int i10, int i11) throws IOException {
        try {
            interfaceC20590i.readFully(bArr, i10, i11);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m97112e(InterfaceC20590i interfaceC20590i, int i10) throws IOException {
        try {
            interfaceC20590i.mo97094i(i10);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
