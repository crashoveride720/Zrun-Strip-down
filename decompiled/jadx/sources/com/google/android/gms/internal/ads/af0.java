package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.C8690k;
import p781zd.C21183m1;
import p781zd.InterfaceC21146d0;

/* JADX INFO: loaded from: classes4.dex */
public final class af0 extends xq0 {

    /* JADX INFO: renamed from: d */
    public final InterfaceC21146d0 f42727d;

    /* JADX INFO: renamed from: c */
    public final Object f42726c = new Object();

    /* JADX INFO: renamed from: e */
    public boolean f42728e = false;

    /* JADX INFO: renamed from: f */
    public int f42729f = 0;

    public af0(InterfaceC21146d0 interfaceC21146d0) {
        this.f42727d = interfaceC21146d0;
    }

    /* JADX INFO: renamed from: g */
    public final ve0 m46212g() {
        ve0 ve0Var = new ve0(this);
        C21183m1.m98902k("createNewReference: Trying to acquire lock");
        synchronized (this.f42726c) {
            C21183m1.m98902k("createNewReference: Lock acquired");
            m57934a(new we0(this, ve0Var), new xe0(this, ve0Var));
            C8690k.m45799k(this.f42729f >= 0);
            this.f42729f++;
        }
        C21183m1.m98902k("createNewReference: Lock released");
        return ve0Var;
    }

    /* JADX INFO: renamed from: h */
    public final void m46213h() {
        C21183m1.m98902k("releaseOneReference: Trying to acquire lock");
        synchronized (this.f42726c) {
            C21183m1.m98902k("releaseOneReference: Lock acquired");
            C8690k.m45799k(this.f42729f > 0);
            C21183m1.m98902k("Releasing 1 reference for JS Engine");
            this.f42729f--;
            m46215j();
        }
        C21183m1.m98902k("releaseOneReference: Lock released");
    }

    /* JADX INFO: renamed from: i */
    public final void m46214i() {
        C21183m1.m98902k("markAsDestroyable: Trying to acquire lock");
        synchronized (this.f42726c) {
            C21183m1.m98902k("markAsDestroyable: Lock acquired");
            C8690k.m45799k(this.f42729f >= 0);
            C21183m1.m98902k("Releasing root reference. JS Engine will be destroyed once other references are released.");
            this.f42728e = true;
            m46215j();
        }
        C21183m1.m98902k("markAsDestroyable: Lock released");
    }

    /* JADX INFO: renamed from: j */
    public final void m46215j() {
        C21183m1.m98902k("maybeDestroy: Trying to acquire lock");
        synchronized (this.f42726c) {
            try {
                C21183m1.m98902k("maybeDestroy: Lock acquired");
                C8690k.m45799k(this.f42729f >= 0);
                if (this.f42728e && this.f42729f == 0) {
                    C21183m1.m98902k("No reference is left (including root). Cleaning up engine.");
                    m57934a(new ze0(this), new tq0());
                } else {
                    C21183m1.m98902k("There are still references to the engine. Not destroying.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C21183m1.m98902k("maybeDestroy: Lock released");
    }
}
