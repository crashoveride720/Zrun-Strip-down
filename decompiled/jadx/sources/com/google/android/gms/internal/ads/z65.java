package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class z65 implements CharSequence {

    /* JADX INFO: renamed from: a */
    public char[] f60843a;

    /* JADX INFO: renamed from: b */
    public String f60844b;

    public /* synthetic */ z65(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final void m58549a(char[] cArr) {
        this.f60843a = cArr;
        this.f60844b = null;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f60843a[i10];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f60843a.length;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i10, int i11) {
        return new String(this.f60843a, i10, i11 - i10);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        if (this.f60844b == null) {
            this.f60844b = new String(this.f60843a);
        }
        return this.f60844b;
    }
}
