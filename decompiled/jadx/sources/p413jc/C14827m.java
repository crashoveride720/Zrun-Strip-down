package p413jc;

import android.media.MediaCodec;
import p456ld.C15703m0;
import p701wb.C19691f;

/* JADX INFO: renamed from: jc.m */
/* JADX INFO: loaded from: classes3.dex */
public class C14827m extends C19691f {

    /* JADX INFO: renamed from: a */
    public final C14828n f80786a;

    /* JADX INFO: renamed from: b */
    public final String f80787b;

    /* JADX WARN: Illegal instructions before constructor call */
    public C14827m(Throwable th2, C14828n c14828n) {
        String strValueOf = String.valueOf(c14828n == null ? null : c14828n.f80788a);
        super(strValueOf.length() != 0 ? "Decoder failed: ".concat(strValueOf) : new String("Decoder failed: "), th2);
        this.f80786a = c14828n;
        this.f80787b = C15703m0.f83822a >= 21 ? m76927a(th2) : null;
    }

    /* JADX INFO: renamed from: a */
    public static String m76927a(Throwable th2) {
        if (th2 instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th2).getDiagnosticInfo();
        }
        return null;
    }
}
