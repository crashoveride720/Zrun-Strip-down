package com.google.android.gms.internal.ads;

import java.util.Iterator;
import retrofit2.C18109a0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class n54 implements Iterator {

    /* JADX INFO: renamed from: a */
    public Object f53137a;

    /* JADX INFO: renamed from: b */
    public int f53138b = 2;

    /* JADX INFO: renamed from: a */
    public abstract Object mo53285a();

    /* JADX INFO: renamed from: b */
    public final Object m53286b() {
        this.f53138b = 3;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        g64.m49637h(this.f53138b != 4);
        int i10 = this.f53138b;
        int i11 = i10 - 1;
        if (i10 == 0) {
            throw null;
        }
        if (i11 == 0) {
            return true;
        }
        if (i11 != 2) {
            this.f53138b = 4;
            this.f53137a = mo53285a();
            if (this.f53138b != 3) {
                this.f53138b = 1;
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
        this.f53138b = 2;
        Object obj = this.f53137a;
        this.f53137a = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
