package com.google.android.gms.internal.consent_sdk;

import retrofit2.C18109a0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.p2 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10040p2 extends AbstractC9778c3 {

    /* JADX INFO: renamed from: a */
    public final int f62011a;

    /* JADX INFO: renamed from: b */
    public int f62012b;

    public AbstractC10040p2(int i10, int i11) {
        C9901i2.m59117b(i11, i10, "index");
        this.f62011a = i10;
        this.f62012b = i11;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo59246a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f62012b < this.f62011a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f62012b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            C18109a0.m88300a();
            return null;
        }
        int i10 = this.f62012b;
        this.f62012b = i10 + 1;
        return mo59246a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f62012b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            C18109a0.m88300a();
            return null;
        }
        int i10 = this.f62012b - 1;
        this.f62012b = i10;
        return mo59246a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f62012b - 1;
    }
}
