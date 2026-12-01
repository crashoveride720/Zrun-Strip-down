package com.google.android.gms.internal.consent_sdk;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.sh */
/* JADX INFO: loaded from: classes4.dex */
public final class C10115sh implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f62111a;

    /* JADX INFO: renamed from: b */
    public boolean f62112b;

    /* JADX INFO: renamed from: c */
    public Iterator f62113c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C10175vh f62114d;

    public /* synthetic */ C10115sh(C10175vh c10175vh, C10155uh c10155uh) {
        Objects.requireNonNull(c10175vh);
        this.f62114d = c10175vh;
        this.f62111a = -1;
    }

    /* JADX INFO: renamed from: a */
    public final Iterator m59347a() {
        if (this.f62113c == null) {
            this.f62113c = this.f62114d.f62156c.entrySet().iterator();
        }
        return this.f62113c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f62111a + 1;
        C10175vh c10175vh = this.f62114d;
        if (i10 >= c10175vh.f62155b) {
            return !c10175vh.f62156c.isEmpty() && m59347a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f62112b = true;
        int i10 = this.f62111a + 1;
        this.f62111a = i10;
        C10175vh c10175vh = this.f62114d;
        return i10 < c10175vh.f62155b ? (C10095rh) c10175vh.f62154a[i10] : (Map.Entry) m59347a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f62112b) {
            C18248r0.m88772a("remove() was called before next()");
            return;
        }
        this.f62112b = false;
        C10175vh c10175vh = this.f62114d;
        c10175vh.m59423r();
        int i10 = this.f62111a;
        if (i10 >= c10175vh.f62155b) {
            m59347a().remove();
        } else {
            this.f62111a = i10 - 1;
            c10175vh.m59421p(i10);
        }
    }
}
