package com.google.android.gms.internal.ads;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class bh4 implements uh4 {

    /* JADX INFO: renamed from: a */
    public final InputStream f44475a;

    public bh4(InputStream inputStream) {
        this.f44475a = inputStream;
    }

    /* JADX INFO: renamed from: a */
    public static uh4 m46994a(byte[] bArr) {
        return new bh4(new ByteArrayInputStream(bArr));
    }

    @Override // com.google.android.gms.internal.ads.uh4
    /* JADX INFO: renamed from: p */
    public final jx4 mo46995p() throws IOException {
        try {
            return jx4.m51524j0(this.f44475a, t85.m56047b());
        } finally {
            this.f44475a.close();
        }
    }
}
