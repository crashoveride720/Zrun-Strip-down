package p671v2;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: v2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C19188l {
    /* JADX INFO: renamed from: a */
    public static void m92685a(InterfaceC19182f interfaceC19182f) {
        if (interfaceC19182f != null) {
            try {
                interfaceC19182f.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m92686b(InterfaceC19182f interfaceC19182f) throws IOException {
        byte[] bArrCopyOf = new byte[1024];
        int i10 = 0;
        int i11 = 0;
        while (i10 != -1) {
            if (i11 == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
            }
            i10 = interfaceC19182f.read(bArrCopyOf, i11, bArrCopyOf.length - i11);
            if (i10 != -1) {
                i11 += i10;
            }
        }
        return Arrays.copyOf(bArrCopyOf, i11);
    }
}
