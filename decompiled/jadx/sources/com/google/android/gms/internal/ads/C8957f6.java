package com.google.android.gms.internal.ads;

import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.platform.comapi.map.NodeType;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.f6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8957f6 {
    /* JADX INFO: renamed from: a */
    public static void m49062a(boolean z10, String str) throws C8896dj {
        if (!z10) {
            throw C8896dj.m48237b(str, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m49063b(InterfaceC8845c6 interfaceC8845c6, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        while (i12 < i11) {
            int iMo47653a1 = interfaceC8845c6.mo47653a1(bArr, i10 + i12, i11 - i12);
            if (iMo47653a1 == -1) {
                break;
            }
            i12 += iMo47653a1;
        }
        return i12;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m49064c(InterfaceC8845c6 interfaceC8845c6, byte[] bArr, int i10, int i11) throws IOException {
        try {
            interfaceC8845c6.mo47650X0(bArr, i10, i11);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m49065d(InterfaceC8845c6 interfaceC8845c6, int i10) throws IOException {
        try {
            interfaceC8845c6.mo47654c(i10);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m49066e(InterfaceC8845c6 interfaceC8845c6, byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        try {
            return interfaceC8845c6.mo47649W0(bArr, 0, i11, z10);
        } catch (EOFException e10) {
            if (z10) {
                return false;
            }
            throw e10;
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m49067f(int i10) {
        if (i10 == 20) {
            return 63750;
        }
        if (i10 == 30) {
            return 2250000;
        }
        switch (i10) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return ComplexPt.TEN_THOUSAND;
            case 11:
                return 16000;
            case 12:
                return NodeType.E_PARTICLE;
            default:
                switch (i10) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }
}
