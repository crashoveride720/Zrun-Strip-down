package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.uu */
/* JADX INFO: loaded from: classes4.dex */
public final class C9540uu extends AbstractCallableC8834bv {

    /* JADX INFO: renamed from: h */
    public final ViewOnAttachStateChangeListenerC9464st f58109h;

    /* JADX INFO: renamed from: i */
    public long f58110i;

    public C9540uu(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11, ViewOnAttachStateChangeListenerC9464st viewOnAttachStateChangeListenerC9464st) {
        super(c9203lt, "uSD+CiV7I7tsadG9ogkeFViGtrSRVJxupLuHakWX5hwAfRBTyhysGKuyr4wnj+1s", "ixbxgJnXLn8A0/JkQkN6ZoXaTnLM2gufE7Jz4GvMA7k=", c9497to, i10, 53);
        this.f58109h = viewOnAttachStateChangeListenerC9464st;
        if (viewOnAttachStateChangeListenerC9464st != null) {
            this.f58110i = viewOnAttachStateChangeListenerC9464st.m55819c();
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        if (this.f58109h != null) {
            this.f44743d.m56234J(((Long) this.f44744e.invoke(null, Long.valueOf(this.f58110i))).longValue());
        }
    }
}
