package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class o06 extends C8896dj {

    /* JADX INFO: renamed from: c */
    public final m94 f53608c;

    public o06(String str, Uri uri, List list) {
        super(str, null, false, 1);
        this.f53608c = m94.m52742y(list);
    }

    @Override // com.google.android.gms.internal.ads.C8896dj, java.lang.Throwable
    public final String getMessage() {
        m94 m94Var = this.f53608c;
        String message = super.getMessage();
        if (m94Var.isEmpty()) {
            return message;
        }
        int length = message.length();
        String strValueOf = String.valueOf(m94Var);
        StringBuilder sb2 = new StringBuilder(length + 17 + strValueOf.length());
        sb2.append(message);
        sb2.append("\nsniff failures: ");
        sb2.append(strValueOf);
        return sb2.toString();
    }
}
