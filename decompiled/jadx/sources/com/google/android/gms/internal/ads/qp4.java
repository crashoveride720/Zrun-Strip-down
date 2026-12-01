package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class qp4 {

    /* JADX INFO: renamed from: a */
    public final Map f55103a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final Map f55104b = new HashMap();

    public /* synthetic */ qp4(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final qp4 m54784a(Enum r10, Object obj) {
        this.f55103a.put(r10, obj);
        this.f55104b.put(obj, r10);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final rp4 m54785b() {
        return new rp4(Collections.unmodifiableMap(this.f55103a), Collections.unmodifiableMap(this.f55104b), null);
    }
}
