package com.google.android.gms.internal.ads;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class qc4 extends kc4 {

    /* JADX INFO: renamed from: a */
    public final File f54907a;

    /* JADX INFO: renamed from: b */
    public final w94 f54908b;

    public /* synthetic */ qc4(File file, pc4[] pc4VarArr, byte[] bArr) {
        file.getClass();
        this.f54907a = file;
        this.f54908b = w94.m57308z(pc4VarArr);
    }

    @Override // com.google.android.gms.internal.ads.kc4
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ OutputStream mo51772a() throws IOException {
        return new FileOutputStream(this.f54907a, this.f54908b.contains(pc4.APPEND));
    }

    public final String toString() {
        String string = this.f54907a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.f54908b);
        StringBuilder sb2 = new StringBuilder(length + 19 + strValueOf.length() + 1);
        sb2.append("Files.asByteSink(");
        sb2.append(string);
        sb2.append(", ");
        sb2.append(strValueOf);
        sb2.append(")");
        return sb2.toString();
    }
}
