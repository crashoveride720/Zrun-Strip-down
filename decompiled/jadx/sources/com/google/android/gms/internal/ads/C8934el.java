package com.google.android.gms.internal.ads;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.el */
/* JADX INFO: loaded from: classes4.dex */
public final class C8934el extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public final HttpURLConnection f47000a;

    /* JADX WARN: Illegal instructions before constructor call */
    public C8934el(HttpURLConnection httpURLConnection) {
        InputStream errorStream;
        try {
            errorStream = httpURLConnection.getInputStream();
        } catch (IOException unused) {
            errorStream = httpURLConnection.getErrorStream();
        }
        super(errorStream);
        this.f47000a = httpURLConnection;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        this.f47000a.disconnect();
    }
}
