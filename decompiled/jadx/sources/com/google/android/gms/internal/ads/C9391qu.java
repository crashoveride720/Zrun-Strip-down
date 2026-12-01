package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.qu */
/* JADX INFO: loaded from: classes4.dex */
public final class C9391qu extends AbstractCallableC8834bv {

    /* JADX INFO: renamed from: h */
    public List f55164h;

    /* JADX INFO: renamed from: i */
    public final Context f55165i;

    public C9391qu(C9203lt c9203lt, String str, String str2, C9497to c9497to, int i10, int i11, Context context) {
        super(c9203lt, "OMIkKkze+2oS5rKE0AgnXxEyEgkFs1kR2zAHokfUBSjbvOKi2WmToSQD7cE9iakR", "JlWZq3R71evFvCoApPRiHmYv3OARdN7jQdew17n0tIs=", c9497to, i10, 31);
        this.f55164h = null;
        this.f55165i = context;
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC8834bv
    /* JADX INFO: renamed from: a */
    public final void mo46576a() throws IllegalAccessException, InvocationTargetException {
        C9497to c9497to = this.f44743d;
        c9497to.m56223D0(-1L);
        c9497to.m56225E0(-1L);
        Context contextM52443b = this.f55165i;
        if (contextM52443b == null) {
            contextM52443b = this.f44740a.m52443b();
        }
        if (this.f55164h == null) {
            this.f55164h = (List) this.f44744e.invoke(null, contextM52443b);
        }
        List list = this.f55164h;
        if (list == null || list.size() != 2) {
            return;
        }
        synchronized (c9497to) {
            c9497to.m56223D0(((Long) this.f55164h.get(0)).longValue());
            c9497to.m56225E0(((Long) this.f55164h.get(1)).longValue());
        }
    }
}
