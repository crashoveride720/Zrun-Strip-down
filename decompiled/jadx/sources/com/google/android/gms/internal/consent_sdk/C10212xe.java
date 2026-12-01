package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.xe */
/* JADX INFO: loaded from: classes4.dex */
public final class C10212xe extends C10252ze {

    /* JADX INFO: renamed from: b */
    public int f62183b;

    /* JADX INFO: renamed from: c */
    public int f62184c;

    /* JADX INFO: renamed from: d */
    public int f62185d;

    public /* synthetic */ C10212xe(byte[] bArr, int i10, int i11, boolean z10, C10232ye c10232ye) {
        super(null);
        this.f62185d = Integer.MAX_VALUE;
        this.f62183b = 0;
    }

    /* JADX INFO: renamed from: a */
    public final int m59454a(int i10) throws C9854fg {
        int i11 = this.f62185d;
        this.f62185d = 0;
        int i12 = this.f62183b + this.f62184c;
        this.f62183b = i12;
        if (i12 <= 0) {
            this.f62184c = 0;
            return i11;
        }
        this.f62184c = i12;
        this.f62183b = 0;
        return i11;
    }
}
