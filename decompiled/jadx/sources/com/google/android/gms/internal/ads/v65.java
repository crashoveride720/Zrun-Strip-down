package com.google.android.gms.internal.ads;

import com.umeng.analytics.pro.C11759a0;
import java.util.Iterator;
import java.util.Objects;
import p743y0.C20364b;
import retrofit2.C18109a0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class v65 implements Iterator {

    /* JADX INFO: renamed from: a */
    public w65 f58361a;

    /* JADX INFO: renamed from: b */
    public w65 f58362b;

    /* JADX INFO: renamed from: c */
    public int f58363c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ x65 f58364d;

    public v65(x65 x65Var) {
        Objects.requireNonNull(x65Var);
        this.f58364d = x65Var;
        this.f58361a = x65Var.f59607e.f58943d;
        this.f58362b = null;
        this.f58363c = x65Var.f59606d;
    }

    /* JADX INFO: renamed from: a */
    public final w65 m56859a() {
        x65 x65Var = this.f58364d;
        w65 w65Var = this.f58361a;
        if (w65Var == x65Var.f59607e) {
            C18109a0.m88300a();
            return null;
        }
        if (x65Var.f59606d != this.f58363c) {
            C20364b.m96000a();
            return null;
        }
        this.f58361a = w65Var.f58943d;
        this.f58362b = w65Var;
        return w65Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f58361a != this.f58364d.f59607e;
    }

    @Override // java.util.Iterator
    public final void remove() {
        w65 w65Var = this.f58362b;
        if (w65Var == null) {
            C11759a0.m64510a();
            return;
        }
        x65 x65Var = this.f58364d;
        x65Var.m57739d(w65Var, true);
        this.f58362b = null;
        this.f58363c = x65Var.f59606d;
    }
}
