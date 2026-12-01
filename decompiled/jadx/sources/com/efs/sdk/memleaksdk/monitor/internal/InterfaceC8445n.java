package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.IOException;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.n */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8445n extends InterfaceC8453v, ReadableByteChannel {
    /* JADX INFO: renamed from: a */
    long mo44661a(byte b10) throws IOException;

    /* JADX INFO: renamed from: a */
    String mo44664a(long j10) throws IOException;

    /* JADX INFO: renamed from: a */
    String mo44665a(long j10, Charset charset) throws IOException;

    /* JADX INFO: renamed from: b */
    boolean mo44670b() throws IOException;

    /* JADX INFO: renamed from: b */
    byte[] mo44671b(long j10) throws IOException;

    /* JADX INFO: renamed from: c */
    byte mo44672c() throws IOException;

    /* JADX INFO: renamed from: c */
    void mo44673c(long j10) throws IOException;

    /* JADX INFO: renamed from: d */
    short mo44674d() throws IOException;

    /* JADX INFO: renamed from: e */
    int mo44675e() throws IOException;

    /* JADX INFO: renamed from: f */
    long mo44676f() throws IOException;
}
