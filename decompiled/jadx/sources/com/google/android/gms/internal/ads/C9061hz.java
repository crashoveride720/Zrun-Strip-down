package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.hz */
/* JADX INFO: loaded from: classes4.dex */
public final class C9061hz extends PushbackInputStream {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9171kz f49538a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9061hz(C9171kz c9171kz, InputStream inputStream, int i10) {
        super(inputStream, 1);
        Objects.requireNonNull(c9171kz);
        this.f49538a = c9171kz;
    }

    @Override // java.io.PushbackInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        this.f49538a.f51729c.m53199b();
        super.close();
    }
}
