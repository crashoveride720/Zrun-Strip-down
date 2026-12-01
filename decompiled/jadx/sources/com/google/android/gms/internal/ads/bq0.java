package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzm;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.InterfaceC21190o1;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class bq0 implements InterfaceC9169kx {

    /* JADX INFO: renamed from: b */
    public final InterfaceC21190o1 f44621b;

    /* JADX INFO: renamed from: d */
    public final yp0 f44623d;

    /* JADX INFO: renamed from: a */
    public final Object f44620a = new Object();

    /* JADX INFO: renamed from: e */
    public final HashSet f44624e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final HashSet f44625f = new HashSet();

    /* JADX INFO: renamed from: g */
    public boolean f44626g = false;

    /* JADX INFO: renamed from: c */
    public final zp0 f44622c = new zp0();

    public bq0(String str, InterfaceC21190o1 interfaceC21190o1) {
        this.f44623d = new yp0(str, interfaceC21190o1);
        this.f44621b = interfaceC21190o1;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9169kx
    /* JADX INFO: renamed from: X */
    public final void mo46843X(boolean z10) {
        long jMo89628b = C19070s.m92449o().mo89628b();
        InterfaceC21190o1 interfaceC21190o1 = this.f44621b;
        if (!z10) {
            interfaceC21190o1.mo98947w0(jMo89628b);
            interfaceC21190o1.mo98949y(this.f44623d.f60392d);
            return;
        }
        long jMo98912M0 = jMo89628b - interfaceC21190o1.mo98912M0();
        long jLongValue = ((Long) C19327a0.m93451c().m58502d(b40.f43590O1)).longValue();
        yp0 yp0Var = this.f44623d;
        if (jMo98912M0 > jLongValue) {
            yp0Var.f60392d = -1;
        } else {
            yp0Var.f60392d = interfaceC21190o1.mo98915P0();
        }
        this.f44626g = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m47200a(qp0 qp0Var) {
        synchronized (this.f44620a) {
            this.f44624e.add(qp0Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m47201b(HashSet hashSet) {
        synchronized (this.f44620a) {
            this.f44624e.addAll(hashSet);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m47202c() {
        synchronized (this.f44620a) {
            this.f44623d.m58321a();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m47203d() {
        synchronized (this.f44620a) {
            this.f44623d.m58322b();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m47204e(zzm zzmVar, long j10) {
        synchronized (this.f44620a) {
            this.f44623d.m58325e(zzmVar, j10);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m47205f() {
        synchronized (this.f44620a) {
            this.f44623d.m58326f();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m47206g() {
        synchronized (this.f44620a) {
            this.f44623d.m58327g();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m47207h() {
        synchronized (this.f44620a) {
            this.f44623d.m58323c();
        }
    }

    /* JADX INFO: renamed from: i */
    public final int m47208i() {
        int iM58324d;
        synchronized (this.f44620a) {
            iM58324d = this.f44623d.m58324d();
        }
        return iM58324d;
    }

    /* JADX INFO: renamed from: j */
    public final qp0 m47209j(InterfaceC18466e interfaceC18466e, String str) {
        return new qp0(interfaceC18466e, this, this.f44622c.m58763a(), str);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m47210k() {
        return this.f44626g;
    }

    /* JADX INFO: renamed from: l */
    public final xp0 m47211l(Set set, String str) {
        return this.f44623d.m58329i(set, str);
    }

    /* JADX INFO: renamed from: m */
    public final Bundle m47212m(Context context, c73 c73Var) {
        HashSet hashSet = new HashSet();
        synchronized (this.f44620a) {
            HashSet hashSet2 = this.f44624e;
            hashSet.addAll(hashSet2);
            hashSet2.clear();
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("app", this.f44623d.m58328h(context, this.f44622c.m58764b()));
        Bundle bundle2 = new Bundle();
        Iterator it = this.f44625f.iterator();
        if (it.hasNext()) {
            throw null;
        }
        bundle.putBundle("slots", bundle2);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            arrayList.add(((qp0) it2.next()).m54776i());
        }
        bundle.putParcelableArrayList("ads", arrayList);
        c73Var.m47668a(hashSet);
        return bundle;
    }
}
