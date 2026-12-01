package p273d3;

import android.media.MediaCodec;
import p692w2.C19651e;

/* JADX INFO: renamed from: d3.s */
/* JADX INFO: loaded from: classes.dex */
public class C12987s extends C19651e {

    /* JADX INFO: renamed from: a */
    public final C12988t f73449a;

    /* JADX INFO: renamed from: b */
    public final String f73450b;

    /* JADX INFO: renamed from: c */
    public final int f73451c;

    public C12987s(Throwable th2, C12988t c12988t) {
        StringBuilder sb2 = new StringBuilder("Decoder failed: ");
        sb2.append(c12988t == null ? null : c12988t.f73452a);
        super(sb2.toString(), th2);
        this.f73449a = c12988t;
        this.f73450b = th2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th2).getDiagnosticInfo() : null;
        this.f73451c = m70082a(th2);
    }

    /* JADX INFO: renamed from: a */
    public static int m70082a(Throwable th2) {
        if (th2 instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th2).getErrorCode();
        }
        return 0;
    }
}
