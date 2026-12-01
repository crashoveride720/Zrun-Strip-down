package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class c64 {

    /* JADX INFO: renamed from: a */
    public final String f45157a;

    /* JADX INFO: renamed from: b */
    public final b64 f45158b;

    /* JADX INFO: renamed from: c */
    public b64 f45159c;

    public /* synthetic */ c64(String str, byte[] bArr) {
        b64 b64Var = new b64();
        this.f45158b = b64Var;
        this.f45159c = b64Var;
        str.getClass();
        this.f45157a = str;
    }

    /* JADX INFO: renamed from: a */
    public final c64 m47657a(Object obj) {
        b64 b64Var = new b64();
        this.f45159c.f44325b = b64Var;
        this.f45159c = b64Var;
        b64Var.f44324a = obj;
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f45157a);
        sb2.append('{');
        b64 b64Var = this.f45158b.f44325b;
        String str = "";
        while (b64Var != null) {
            Object obj = b64Var.f44324a;
            sb2.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            b64Var = b64Var.f44325b;
            str = ", ";
        }
        sb2.append('}');
        return sb2.toString();
    }
}
