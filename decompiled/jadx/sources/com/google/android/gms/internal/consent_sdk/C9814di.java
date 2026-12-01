package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.di */
/* JADX INFO: loaded from: classes4.dex */
public final class C9814di {

    /* JADX INFO: renamed from: f */
    public static final C9814di f61714f = new C9814di(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f61715a;

    /* JADX INFO: renamed from: b */
    public int[] f61716b;

    /* JADX INFO: renamed from: c */
    public Object[] f61717c;

    /* JADX INFO: renamed from: d */
    public int f61718d;

    /* JADX INFO: renamed from: e */
    public boolean f61719e;

    public C9814di(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f61718d = -1;
        this.f61715a = 0;
        this.f61716b = iArr;
        this.f61717c = objArr;
        this.f61719e = z10;
    }

    /* JADX INFO: renamed from: c */
    public static C9814di m58960c() {
        return f61714f;
    }

    /* JADX INFO: renamed from: e */
    public static C9814di m58961e(C9814di c9814di, C9814di c9814di2) {
        int i10 = c9814di.f61715a;
        int i11 = c9814di2.f61715a;
        int[] iArrCopyOf = Arrays.copyOf(c9814di.f61716b, 0);
        System.arraycopy(c9814di2.f61716b, 0, iArrCopyOf, 0, 0);
        Object[] objArrCopyOf = Arrays.copyOf(c9814di.f61717c, 0);
        System.arraycopy(c9814di2.f61717c, 0, objArrCopyOf, 0, 0);
        return new C9814di(0, iArrCopyOf, objArrCopyOf, true);
    }

    /* JADX INFO: renamed from: a */
    public final int m58962a() {
        int i10 = this.f61718d;
        if (i10 != -1) {
            return i10;
        }
        this.f61718d = 0;
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final int m58963b() {
        int i10 = this.f61718d;
        if (i10 != -1) {
            return i10;
        }
        this.f61718d = 0;
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final C9814di m58964d(C9814di c9814di) {
        if (c9814di.equals(f61714f)) {
            return this;
        }
        if (!this.f61719e) {
            throw new UnsupportedOperationException();
        }
        int[] iArr = this.f61716b;
        int length = iArr.length;
        System.arraycopy(c9814di.f61716b, 0, iArr, 0, 0);
        System.arraycopy(c9814di.f61717c, 0, this.f61717c, 0, 0);
        this.f61715a = 0;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C9814di)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m58965f() {
        if (this.f61719e) {
            this.f61719e = false;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m58966g(StringBuilder sb2, int i10) {
    }

    /* JADX INFO: renamed from: h */
    public final void m58967h(InterfaceC10056pi interfaceC10056pi) throws IOException {
    }

    public final int hashCode() {
        return 506991;
    }

    public C9814di() {
        this(0, new int[8], new Object[8], true);
    }
}
