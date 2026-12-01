package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.m2 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC9980m2 extends AbstractC9756b2 {

    /* JADX INFO: renamed from: c */
    public final CharSequence f61930c;

    /* JADX INFO: renamed from: d */
    public int f61931d = 0;

    /* JADX INFO: renamed from: e */
    public int f61932e = Integer.MAX_VALUE;

    public AbstractC9980m2(C10000n2 c10000n2, CharSequence charSequence) {
        this.f61930c = charSequence;
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9756b2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo58890a() {
        int iMo59169c;
        int i10 = this.f61931d;
        while (true) {
            int i11 = this.f61931d;
            if (i11 == -1) {
                m58891b();
                return null;
            }
            int iMo59170d = mo59170d(i11);
            if (iMo59170d == -1) {
                iMo59170d = this.f61930c.length();
                this.f61931d = -1;
                iMo59169c = -1;
            } else {
                iMo59169c = mo59169c(iMo59170d);
                this.f61931d = iMo59169c;
            }
            if (iMo59169c != i10) {
                if (i10 < iMo59170d) {
                    this.f61930c.charAt(i10);
                }
                if (i10 < iMo59170d) {
                    this.f61930c.charAt(iMo59170d - 1);
                }
                int i12 = this.f61932e;
                if (i12 == 1) {
                    CharSequence charSequence = this.f61930c;
                    int length = charSequence.length();
                    this.f61931d = -1;
                    if (length > i10) {
                        charSequence.charAt(length - 1);
                    }
                    iMo59170d = length;
                } else {
                    this.f61932e = i12 - 1;
                }
                return this.f61930c.subSequence(i10, iMo59170d).toString();
            }
            int i13 = iMo59169c + 1;
            this.f61931d = i13;
            if (i13 > this.f61930c.length()) {
                this.f61931d = -1;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo59169c(int i10);

    /* JADX INFO: renamed from: d */
    public abstract int mo59170d(int i10);
}
