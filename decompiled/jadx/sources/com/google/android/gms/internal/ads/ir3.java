package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class ir3 implements nr3 {

    /* JADX INFO: renamed from: a */
    public final byte[] f50042a;

    public ir3(byte[] bArr) {
        this.f50042a = bArr;
    }

    @Override // com.google.android.gms.internal.ads.nr3
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void mo50827a(Object obj, OutputStream outputStream) throws IOException {
        outputStream.write((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.ads.nr3
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo50828b(InputStream inputStream) {
        try {
            return oc4.m53798a(inputStream);
        } catch (IOException e10) {
            throw new jr3("Cannot read bytes.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.nr3
    public final /* synthetic */ Object zzc() {
        return this.f50042a;
    }
}
