package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.google.android.gms.common.x */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC8749x extends AbstractBinderC8747v {

    /* JADX INFO: renamed from: c */
    public static final WeakReference f42393c = new WeakReference(null);

    /* JADX INFO: renamed from: b */
    public WeakReference f42394b;

    public AbstractBinderC8749x(byte[] bArr) {
        super(bArr);
        this.f42394b = f42393c;
    }

    /* JADX INFO: renamed from: R1 */
    public abstract byte[] mo45851R1();

    @Override // com.google.android.gms.common.AbstractBinderC8747v
    /* JADX INFO: renamed from: z0 */
    public final byte[] mo45862z0() {
        byte[] bArrMo45851R1;
        synchronized (this) {
            try {
                bArrMo45851R1 = (byte[]) this.f42394b.get();
                if (bArrMo45851R1 == null) {
                    bArrMo45851R1 = mo45851R1();
                    this.f42394b = new WeakReference(bArrMo45851R1);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrMo45851R1;
    }
}
