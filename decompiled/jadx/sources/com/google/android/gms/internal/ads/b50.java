package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import com.umeng.ccg.C11902a;
import java.util.concurrent.atomic.AtomicBoolean;
import p501o.AbstractServiceConnectionC16620e;
import p501o.C16618c;
import p501o.C16621f;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class b50 extends AbstractServiceConnectionC16620e {

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f44282b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public Context f44283c;

    /* JADX INFO: renamed from: d */
    public j22 f44284d;

    /* JADX INFO: renamed from: e */
    public C16621f f44285e;

    /* JADX INFO: renamed from: f */
    public C16618c f44286f;

    @Override // p501o.AbstractServiceConnectionC16620e
    /* JADX INFO: renamed from: a */
    public final void mo46827a(ComponentName componentName, C16618c c16618c) {
        this.f44286f = c16618c;
        c16618c.m83281g(0L);
        this.f44285e = c16618c.m83279e(new y40(this));
    }

    /* JADX INFO: renamed from: c */
    public final void m46828c(Context context, j22 j22Var) {
        if (this.f44282b.getAndSet(true)) {
            return;
        }
        this.f44283c = context;
        this.f44284d = j22Var;
        m46833h(context);
    }

    /* JADX INFO: renamed from: d */
    public final C16621f m46829d() {
        if (this.f44285e == null) {
            kq0.f51517a.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.a50
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f42581a.m46831f();
                }
            });
        }
        return this.f44285e;
    }

    /* JADX INFO: renamed from: e */
    public final void m46830e(final int i10) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43594O5)).booleanValue() || this.f44284d == null) {
            return;
        }
        kq0.f51517a.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.z40
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f60697a.m46832g(i10);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m46831f() {
        m46833h(this.f44283c);
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m46832g(int i10) {
        j22 j22Var = this.f44284d;
        if (j22Var != null) {
            i22 i22VarM51083a = j22Var.m51083a();
            i22VarM51083a.m50570c(C11902a.f67838w, "cct_nav");
            i22VarM51083a.m50570c("cct_navs", String.valueOf(i10));
            i22VarM51083a.m50571d();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m46833h(Context context) {
        String strM83276c;
        if (this.f44286f != null || context == null || (strM83276c = C16618c.m83276c(context, null)) == null || strM83276c.equals(context.getPackageName())) {
            return;
        }
        C16618c.m83275a(context, strM83276c, this);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f44286f = null;
        this.f44285e = null;
    }
}
