package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.lh */
/* JADX INFO: loaded from: classes4.dex */
public final class C9975lh implements InterfaceC10254zg {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9792ch f61920a;

    /* JADX INFO: renamed from: b */
    public final String f61921b;

    /* JADX INFO: renamed from: c */
    public final Object[] f61922c;

    /* JADX INFO: renamed from: d */
    public final int f61923d;

    public C9975lh(InterfaceC9792ch interfaceC9792ch, String str, Object[] objArr) {
        this.f61920a = interfaceC9792ch;
        this.f61921b = str;
        this.f61922c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f61923d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f61923d = i10 | (cCharAt2 << i12);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m59188a() {
        return this.f61921b;
    }

    /* JADX INFO: renamed from: b */
    public final Object[] m59189b() {
        return this.f61922c;
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10254zg
    /* JADX INFO: renamed from: k */
    public final InterfaceC9792ch mo59190k() {
        return this.f61920a;
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10254zg
    /* JADX INFO: renamed from: p */
    public final boolean mo59191p() {
        return (this.f61923d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10254zg
    public final int zzc() {
        int i10 = this.f61923d;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }
}
