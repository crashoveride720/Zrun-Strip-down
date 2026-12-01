package p024b2;

import p614rp.C18248r0;

/* JADX INFO: renamed from: b2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1459c<T> extends AbstractC1470n<T> {

    /* JADX INFO: renamed from: a */
    public final T f6718a;

    /* JADX INFO: renamed from: b */
    public final int f6719b;

    public C1459c(T t10, int i10) {
        super(null);
        this.f6718a = t10;
        this.f6719b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m7747a() {
        T t10 = this.f6718a;
        if ((t10 != null ? t10.hashCode() : 0) == this.f6719b) {
            return;
        }
        C18248r0.m88772a("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
    }

    /* JADX INFO: renamed from: b */
    public final T m7748b() {
        return this.f6718a;
    }
}
