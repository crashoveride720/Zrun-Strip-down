package com.efs.sdk.memleaksdk.monitor.internal;

import aq.C1332b;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Logger;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C8447p {

    /* JADX INFO: renamed from: a */
    static final Logger f41139a = Logger.getLogger(C8447p.class.getName());

    private C8447p() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44695a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC8453v m44693a(InputStream inputStream) {
        return m44694a(inputStream, new C8454w());
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC8453v m44694a(final InputStream inputStream, final C8454w c8454w) {
        if (inputStream == null) {
            C16412h0.m82600a("in == null");
            return null;
        }
        if (c8454w != null) {
            return new InterfaceC8453v() { // from class: com.efs.sdk.memleaksdk.monitor.internal.p.1
                @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8453v
                /* JADX INFO: renamed from: b */
                public long mo44668b(C8443l c8443l, long j10) throws IOException {
                    if (j10 < 0) {
                        C1332b.m7157a("byteCount < 0: ", j10);
                        return 0L;
                    }
                    if (j10 == 0) {
                        return 0L;
                    }
                    try {
                        c8454w.mo44709a();
                        C8449r c8449rM44663a = c8443l.m44663a(1);
                        int i10 = inputStream.read(c8449rM44663a.f41145a, c8449rM44663a.f41147c, (int) Math.min(j10, 8192 - c8449rM44663a.f41147c));
                        if (i10 == -1) {
                            return -1L;
                        }
                        c8449rM44663a.f41147c += i10;
                        long j11 = i10;
                        c8443l.f41133b += j11;
                        return j11;
                    } catch (AssertionError e10) {
                        if (C8447p.m44695a(e10)) {
                            throw new IOException(e10);
                        }
                        throw e10;
                    }
                }

                @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8453v, java.lang.AutoCloseable, java.nio.channels.Channel
                public void close() throws IOException {
                    inputStream.close();
                }

                public String toString() {
                    return "source(" + inputStream + ")";
                }
            };
        }
        C16412h0.m82600a("timeout == null");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC8445n m44692a(InterfaceC8453v interfaceC8453v) {
        return new C8448q(interfaceC8453v);
    }
}
