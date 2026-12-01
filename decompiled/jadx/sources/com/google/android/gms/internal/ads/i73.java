package com.google.android.gms.internal.ads;

import java.util.LinkedList;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class i73 {

    /* JADX INFO: renamed from: b */
    public final int f49776b;

    /* JADX INFO: renamed from: c */
    public final int f49777c;

    /* JADX INFO: renamed from: a */
    public final LinkedList f49775a = new LinkedList();

    /* JADX INFO: renamed from: d */
    public final h83 f49778d = new h83();

    public i73(int i10, int i11) {
        this.f49776b = i10;
        this.f49777c = i11;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m50631a(s73 s73Var) {
        this.f49778d.m50231a();
        m50639i();
        LinkedList linkedList = this.f49775a;
        if (linkedList.size() == this.f49776b) {
            return false;
        }
        linkedList.add(s73Var);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final s73 m50632b() {
        h83 h83Var = this.f49778d;
        h83Var.m50231a();
        m50639i();
        LinkedList linkedList = this.f49775a;
        if (linkedList.isEmpty()) {
            return null;
        }
        s73 s73Var = (s73) linkedList.remove();
        if (s73Var != null) {
            h83Var.m50232b();
        }
        return s73Var;
    }

    /* JADX INFO: renamed from: c */
    public final int m50633c() {
        m50639i();
        return this.f49775a.size();
    }

    /* JADX INFO: renamed from: d */
    public final long m50634d() {
        return this.f49778d.m50234d();
    }

    /* JADX INFO: renamed from: e */
    public final long m50635e() {
        return this.f49778d.m50235e();
    }

    /* JADX INFO: renamed from: f */
    public final int m50636f() {
        return this.f49778d.m50236f();
    }

    /* JADX INFO: renamed from: g */
    public final String m50637g() {
        return this.f49778d.m50238h();
    }

    /* JADX INFO: renamed from: h */
    public final g83 m50638h() {
        return this.f49778d.m50237g();
    }

    /* JADX INFO: renamed from: i */
    public final void m50639i() {
        while (true) {
            LinkedList linkedList = this.f49775a;
            if (linkedList.isEmpty()) {
                return;
            }
            if (C19070s.m92449o().mo89628b() - ((s73) linkedList.getFirst()).f56280d < this.f49777c) {
                return;
            }
            this.f49778d.m50233c();
            linkedList.remove();
        }
    }
}
