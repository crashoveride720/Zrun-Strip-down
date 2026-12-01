package com.google.android.gms.internal.ads;

import android.util.Base64;
import com.umeng.analytics.pro.C11759a0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class kt3 {

    /* JADX INFO: renamed from: a */
    public final tf4 f51606a;

    /* JADX INFO: renamed from: b */
    public final pt3 f51607b;

    /* JADX INFO: renamed from: c */
    public final Set f51608c;

    /* JADX INFO: renamed from: d */
    public final String f51609d;

    /* JADX INFO: renamed from: e */
    public final C9497to f51610e;

    /* JADX INFO: renamed from: f */
    public final ju3 f51611f;

    /* JADX INFO: renamed from: g */
    public final a34 f51612g;

    public kt3(tf4 tf4Var, pt3 pt3Var, ju3 ju3Var, oq3 oq3Var, String str, C9497to c9497to, gi5 gi5Var, gi5 gi5Var2, gi5 gi5Var3, a34 a34Var) {
        this.f51606a = tf4Var;
        this.f51607b = pt3Var;
        this.f51609d = str;
        this.f51611f = ju3Var;
        this.f51610e = c9497to;
        this.f51612g = a34Var;
        int iOrdinal = oq3Var.ordinal();
        if (iOrdinal == 0) {
            this.f51608c = ((ei5) gi5Var).mo45900p();
            return;
        }
        if (iOrdinal == 1) {
            this.f51608c = ((ei5) gi5Var2).mo45900p();
        } else if (iOrdinal == 2) {
            this.f51608c = ((ei5) gi5Var3).mo45900p();
        } else {
            C11759a0.m64510a();
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m51953a() {
        if (!this.f51607b.m54385c()) {
            return jf4.m51318a(Integer.toString(7));
        }
        if (!this.f51611f.mo51487p()) {
            return jf4.m51321d(new Callable() { // from class: com.google.android.gms.internal.ads.jt3
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.f50983a.m51954b();
                }
            }, this.f51606a);
        }
        Set set = this.f51608c;
        ArrayList arrayList = new ArrayList(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f51606a.submit((rv3) it.next()));
        }
        return jf4.m51331n(arrayList).m50329a(new Callable() { // from class: com.google.android.gms.internal.ads.ht3
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f49481a.m51955c();
            }
        }, ag4.m46226a());
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String m51954b() {
        return this.f51607b.m54389g(16384, this.f51609d);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String m51955c() {
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.it3
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f50057a.m51956d();
            }
        };
        y24 y24VarM46005a = this.f51612g.m46005a(101);
        try {
            y24VarM46005a.m58087a();
            Object objCall = callable.call();
            y24VarM46005a.m58089c();
            return (String) objCall;
        } catch (Throwable th2) {
            try {
                y24VarM46005a.m58088b(th2);
                throw th2;
            } catch (Throwable th3) {
                y24VarM46005a.m58089c();
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String m51956d() {
        C9572vp c9572vp = (C9572vp) this.f51610e.m48133v();
        String str = this.f51609d;
        pt3 pt3Var = this.f51607b;
        try {
            return Base64.encodeToString(((C9424rq) pt3Var.m54388f(c9572vp.m51687e(), str).m48133v()).m51687e(), 11);
        } catch (IllegalArgumentException unused) {
            return pt3Var.m54389g(4096, str);
        }
    }
}
