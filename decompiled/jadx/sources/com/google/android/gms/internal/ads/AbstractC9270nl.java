package com.google.android.gms.internal.ads;

import com.baidu.p057b.p065d.C3573d;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.bouncycastle.i18n.LocalizedMessage;
import p614rp.C18221f;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.nl */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC9270nl implements InterfaceC9307ol {

    /* JADX INFO: renamed from: b */
    public static final Logger f53386b = Logger.getLogger(AbstractC9270nl.class.getName());

    /* JADX INFO: renamed from: a */
    public final ThreadLocal f53387a = new C9232ml(this);

    @Override // com.google.android.gms.internal.ads.InterfaceC9307ol
    /* JADX INFO: renamed from: a */
    public final InterfaceC9419rl mo53505a(dh5 dh5Var, InterfaceC9456sl interfaceC9456sl) throws IOException {
        int iMo48229q1;
        long jMo48228p;
        long jZzc = dh5Var.zzc();
        ThreadLocal threadLocal = this.f53387a;
        ((ByteBuffer) threadLocal.get()).rewind().limit(8);
        do {
            iMo48229q1 = dh5Var.mo48229q1((ByteBuffer) threadLocal.get());
            if (iMo48229q1 == 8) {
                ((ByteBuffer) threadLocal.get()).rewind();
                long jM54728a = C9382ql.m54728a((ByteBuffer) threadLocal.get());
                byte[] bArr = null;
                if (jM54728a < 8 && jM54728a > 1) {
                    Logger logger = f53386b;
                    Level level = Level.SEVERE;
                    StringBuilder sb2 = new StringBuilder(80);
                    sb2.append("Plausibility check failed: size < 8 (size = ");
                    sb2.append(jM54728a);
                    sb2.append("). Stop parsing!");
                    logger.logp(level, "com.coremedia.iso.AbstractBoxParser", "parseBox", sb2.toString());
                    return null;
                }
                byte[] bArr2 = new byte[4];
                ((ByteBuffer) threadLocal.get()).get(bArr2);
                try {
                    String str = new String(bArr2, LocalizedMessage.DEFAULT_ENCODING);
                    if (jM54728a == 1) {
                        ThreadLocal threadLocal2 = this.f53387a;
                        ((ByteBuffer) threadLocal2.get()).limit(16);
                        dh5Var.mo48229q1((ByteBuffer) threadLocal2.get());
                        ((ByteBuffer) threadLocal2.get()).position(8);
                        jMo48228p = C9382ql.m54731d((ByteBuffer) threadLocal2.get()) - 16;
                    } else {
                        jMo48228p = jM54728a == 0 ? dh5Var.mo48228p() - dh5Var.zzc() : jM54728a - 8;
                    }
                    if ("uuid".equals(str)) {
                        ThreadLocal threadLocal3 = this.f53387a;
                        ((ByteBuffer) threadLocal3.get()).limit(((ByteBuffer) threadLocal3.get()).limit() + 16);
                        dh5Var.mo48229q1((ByteBuffer) threadLocal3.get());
                        bArr = new byte[16];
                        for (int iPosition = ((ByteBuffer) threadLocal3.get()).position() - 16; iPosition < ((ByteBuffer) threadLocal3.get()).position(); iPosition++) {
                            bArr[iPosition - (((ByteBuffer) threadLocal3.get()).position() - 16)] = ((ByteBuffer) threadLocal3.get()).get(iPosition);
                        }
                        jMo48228p -= 16;
                    }
                    long j10 = jMo48228p;
                    InterfaceC9419rl interfaceC9419rlMo51475b = mo51475b(str, bArr, interfaceC9456sl instanceof InterfaceC9419rl ? ((InterfaceC9419rl) interfaceC9456sl).mo55144k() : "");
                    ThreadLocal threadLocal4 = this.f53387a;
                    ((ByteBuffer) threadLocal4.get()).rewind();
                    interfaceC9419rlMo51475b.mo55143c(dh5Var, (ByteBuffer) threadLocal4.get(), j10, this);
                    return interfaceC9419rlMo51475b;
                } catch (UnsupportedEncodingException e10) {
                    C3573d.m15456a(e10);
                    return null;
                }
            }
        } while (iMo48229q1 >= 0);
        dh5Var.mo48227f(jZzc);
        C18221f.m88573a();
        return null;
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceC9419rl mo51475b(String str, byte[] bArr, String str2);
}
