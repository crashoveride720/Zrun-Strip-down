package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class os5 extends Exception {

    /* JADX INFO: renamed from: a */
    public final boolean f54042a;

    public os5(int i10, int i11, int i12, int i13, int i14, lv5 lv5Var, boolean z10, Exception exc) {
        String strValueOf = String.valueOf(lv5Var);
        int length = String.valueOf(i11).length();
        int length2 = String.valueOf(i12).length();
        int length3 = String.valueOf(i13).length();
        StringBuilder sb2 = new StringBuilder(length + 34 + length2 + 2 + length3 + 2 + String.valueOf(i14).length() + 2 + strValueOf.length());
        sb2.append("AudioTrack init failed 0 Config(");
        sb2.append(i11);
        sb2.append(", ");
        sb2.append(i12);
        sb2.append(", ");
        sb2.append(i13);
        sb2.append(", ");
        sb2.append(i14);
        sb2.append(") ");
        sb2.append(strValueOf);
        sb2.append("");
        super(sb2.toString(), exc);
        this.f54042a = false;
    }
}
