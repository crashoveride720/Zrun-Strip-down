package com.google.android.gms.internal.ads;

import java.io.File;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class pr3 {

    /* JADX INFO: renamed from: a */
    public final ExecutorService f54618a;

    public pr3(ExecutorService executorService) {
        this.f54618a = executorService;
    }

    /* JADX INFO: renamed from: a */
    public final gr3 m54368a(File file, ra5 ra5Var, x54 x54Var) {
        return new or3(file, this.f54618a, new mr3(ra5Var), x54Var);
    }

    /* JADX INFO: renamed from: b */
    public final gr3 m54369b(File file, byte[] bArr, x54 x54Var) {
        return new or3(file, this.f54618a, new ir3(bArr), x54Var);
    }
}
