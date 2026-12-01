package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class mr3 implements nr3 {

    /* JADX INFO: renamed from: a */
    public final ra5 f52805a;

    public mr3(ra5 ra5Var) {
        this.f52805a = ra5Var;
    }

    @Override // com.google.android.gms.internal.ads.nr3
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void mo50827a(Object obj, OutputStream outputStream) throws IOException {
        ((ra5) obj).mo51685c(outputStream);
    }

    @Override // com.google.android.gms.internal.ads.nr3
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo50828b(InputStream inputStream) {
        try {
            return (ra5) this.f52805a.mo52209i().mo52673a(inputStream, t85.m56047b());
        } catch (ca5 e10) {
            throw new jr3("Cannot read proto.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.nr3
    public final /* synthetic */ Object zzc() {
        return this.f52805a;
    }
}
