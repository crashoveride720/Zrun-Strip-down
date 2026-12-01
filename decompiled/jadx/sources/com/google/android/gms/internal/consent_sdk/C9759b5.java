package com.google.android.gms.internal.consent_sdk;

import android.util.Log;
import p394ig.C14622e;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.b5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9759b5 extends Exception {

    /* JADX INFO: renamed from: a */
    public final int f61656a;

    public C9759b5(int i10, String str) {
        super(str);
        this.f61656a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final C14622e m58893a() {
        if (getCause() == null) {
            Log.w("UserMessagingPlatform", super.getMessage());
        } else {
            Log.w("UserMessagingPlatform", super.getMessage(), getCause());
        }
        return new C14622e(this.f61656a, super.getMessage());
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return super.getMessage();
    }

    public C9759b5(int i10, String str, Throwable th2) {
        super(str, th2);
        this.f61656a = i10;
    }
}
