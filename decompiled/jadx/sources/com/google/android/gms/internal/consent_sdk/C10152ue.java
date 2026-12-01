package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ue */
/* JADX INFO: loaded from: classes4.dex */
public class C10152ue extends AbstractC10132te {

    /* JADX INFO: renamed from: c */
    public final byte[] f62136c;

    public C10152ue(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f62136c = bArr;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10192we
    /* JADX INFO: renamed from: e */
    public byte mo59321e(int i10) {
        return this.f62136c[i10];
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10192we
    /* JADX INFO: renamed from: g */
    public byte mo59322g(int i10) {
        return this.f62136c[i10];
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10192we
    /* JADX INFO: renamed from: h */
    public int mo59323h() {
        return this.f62136c.length;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10192we
    /* JADX INFO: renamed from: i */
    public final int mo59376i(int i10, int i11, int i12) {
        return C9833eg.m58988b(i10, this.f62136c, 0, i12);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10192we
    /* JADX INFO: renamed from: j */
    public final AbstractC10192we mo59377j(int i10, int i11) {
        AbstractC10192we.m59439q(0, 47, mo59323h());
        return new C10092re(this.f62136c, 0, 47);
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10192we
    /* JADX INFO: renamed from: m */
    public final void mo59378m(AbstractC10032oe abstractC10032oe) throws IOException {
        abstractC10032oe.mo58903a(this.f62136c, 0, mo59323h());
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10192we
    /* JADX INFO: renamed from: o */
    public final boolean mo59379o(AbstractC10192we abstractC10192we) {
        if (!(abstractC10192we instanceof C10152ue)) {
            return abstractC10192we.mo59379o(this);
        }
        int iMo59323h = mo59323h();
        if (iMo59323h > abstractC10192we.mo59323h()) {
            throw new IllegalArgumentException("Length too large: " + iMo59323h + mo59323h());
        }
        if (iMo59323h > abstractC10192we.mo59323h()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + iMo59323h + ", " + abstractC10192we.mo59323h());
        }
        C10152ue c10152ue = (C10152ue) abstractC10192we;
        byte[] bArr = this.f62136c;
        byte[] bArr2 = c10152ue.f62136c;
        c10152ue.mo59324r();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iMo59323h) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public int mo59324r() {
        return 0;
    }
}
