package com.google.android.gms.internal.consent_sdk;

import com.umeng.analytics.pro.C11759a0;
import java.util.Iterator;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.b2 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC9756b2 implements Iterator {

    /* JADX INFO: renamed from: a */
    public Object f61654a;

    /* JADX INFO: renamed from: b */
    public int f61655b = 2;

    /* JADX INFO: renamed from: a */
    public abstract Object mo58890a();

    /* JADX INFO: renamed from: b */
    public final Object m58891b() {
        this.f61655b = 3;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f61655b;
        if (i10 == 4) {
            C11759a0.m64510a();
            return false;
        }
        int i11 = i10 - 1;
        if (i10 == 0) {
            throw null;
        }
        if (i11 == 0) {
            return true;
        }
        if (i11 != 2) {
            this.f61655b = 4;
            this.f61654a = mo58890a();
            if (this.f61655b != 3) {
                this.f61655b = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            C18109a0.m88300a();
            return null;
        }
        this.f61655b = 2;
        Object obj = this.f61654a;
        this.f61654a = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
