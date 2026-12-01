package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class wx0 extends Exception {
    public wx0(String str, tu0 tu0Var) {
        String strValueOf = String.valueOf(tu0Var);
        StringBuilder sb2 = new StringBuilder(str.length() + 1 + strValueOf.length());
        sb2.append(str);
        sb2.append(" ");
        sb2.append(strValueOf);
        super(sb2.toString());
    }
}
