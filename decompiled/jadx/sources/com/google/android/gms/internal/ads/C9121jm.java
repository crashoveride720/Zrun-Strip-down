package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.jm */
/* JADX INFO: loaded from: classes4.dex */
public final class C9121jm implements InterfaceC9085im {
    @Override // com.google.android.gms.internal.ads.InterfaceC9085im
    /* JADX INFO: renamed from: a */
    public final C9532um mo50759a(C9532um c9532um, int i10, int i11) {
        byte[] bArr;
        int length;
        if (i10 < 0 || i10 > i11 || i11 > (length = (bArr = c9532um.f58012a).length) || i10 > i11 || i11 > length) {
            throw new IndexOutOfBoundsException();
        }
        return new C9532um(C9532um.m56630h(bArr, i10, i11 - i10));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9085im
    /* JADX INFO: renamed from: b */
    public final byte mo50760b(C9532um c9532um, int i10) {
        return c9532um.m56632b(i10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9085im
    public final InterfaceC9085im zzc() {
        return new C9121jm();
    }
}
