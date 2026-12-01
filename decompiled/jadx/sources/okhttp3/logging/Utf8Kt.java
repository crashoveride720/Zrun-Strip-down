package okhttp3.logging;

import java.io.EOFException;
import p614rp.C18231j;
import to.C18912h;

/* JADX INFO: loaded from: classes5.dex */
public final class Utf8Kt {
    public static final boolean isProbablyUtf8(C18231j c18231j) {
        c18231j.getClass();
        try {
            C18231j c18231j2 = new C18231j();
            c18231j.m88651m(c18231j2, 0L, C18912h.m91897i(c18231j.size(), 64L));
            for (int i10 = 0; i10 < 16 && !c18231j2.mo88618M0(); i10++) {
                int iM88657q0 = c18231j2.m88657q0();
                if (Character.isISOControl(iM88657q0) && !Character.isWhitespace(iM88657q0)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
