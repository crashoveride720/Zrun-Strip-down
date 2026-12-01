package p472m3;

import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.platform.comapi.map.NodeType;
import java.io.EOFException;
import java.io.IOException;
import p567q2.C17555d0;

/* JADX INFO: renamed from: m3.s */
/* JADX INFO: loaded from: classes.dex */
public final class C15895s {
    /* JADX INFO: renamed from: a */
    public static void m81294a(boolean z10, String str) throws C17555d0 {
        if (!z10) {
            throw C17555d0.m85644a(str, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m81295b(int i10) {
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

    /* JADX INFO: renamed from: c */
    public static boolean m81296c(InterfaceC15891q interfaceC15891q, byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        try {
            return interfaceC15891q.mo81218b(bArr, i10, i11, z10);
        } catch (EOFException e10) {
            if (z10) {
                return false;
            }
            throw e10;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m81297d(InterfaceC15891q interfaceC15891q, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        while (i12 < i11) {
            int iMo81223h = interfaceC15891q.mo81223h(bArr, i10 + i12, i11 - i12);
            if (iMo81223h == -1) {
                break;
            }
            i12 += iMo81223h;
        }
        return i12;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m81298e(InterfaceC15891q interfaceC15891q, byte[] bArr, int i10, int i11) throws IOException {
        try {
            interfaceC15891q.readFully(bArr, i10, i11);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m81299f(InterfaceC15891q interfaceC15891q, int i10) throws IOException {
        try {
            interfaceC15891q.mo81224i(i10);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
