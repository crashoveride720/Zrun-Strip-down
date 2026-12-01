package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.C8623a.d;
import com.google.android.gms.common.internal.AbstractC8669c;
import com.google.android.gms.common.internal.C8672d;
import com.google.android.gms.common.internal.C8690k;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Set;
import p306ef.AbstractC13350i;
import p306ef.C13351j;
import p516oe.AbstractC16810n;
import p516oe.BinderC16817q0;
import p516oe.C16774a;
import p516oe.C16775a0;
import p516oe.C16777b;
import p516oe.C16786e;
import p516oe.C16790f0;
import p516oe.C16818r;
import p516oe.InterfaceC16808m;
import p516oe.ServiceConnectionC16801j;
import se.C18476o;

/* JADX INFO: renamed from: com.google.android.gms.common.api.e */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8627e<O extends C8623a.d> {

    /* JADX INFO: renamed from: a */
    public final Context f42210a;

    /* JADX INFO: renamed from: b */
    public final String f42211b;

    /* JADX INFO: renamed from: c */
    public final C8623a<O> f42212c;

    /* JADX INFO: renamed from: d */
    public final O f42213d;

    /* JADX INFO: renamed from: e */
    public final C16777b<O> f42214e;

    /* JADX INFO: renamed from: f */
    public final Looper f42215f;

    /* JADX INFO: renamed from: g */
    public final int f42216g;

    /* JADX INFO: renamed from: h */
    public final AbstractC8628f f42217h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC16808m f42218i;

    /* JADX INFO: renamed from: j */
    public final C16786e f42219j;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.e$a */
    public static class a {

        /* JADX INFO: renamed from: c */
        public static final a f42220c = new C21561a().m45628a();

        /* JADX INFO: renamed from: a */
        public final InterfaceC16808m f42221a;

        /* JADX INFO: renamed from: b */
        public final Looper f42222b;

        /* JADX INFO: renamed from: com.google.android.gms.common.api.e$a$a, reason: collision with other inner class name */
        public static class C21561a {

            /* JADX INFO: renamed from: a */
            public InterfaceC16808m f42223a;

            /* JADX INFO: renamed from: b */
            public Looper f42224b;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: a */
            public a m45628a() {
                if (this.f42223a == null) {
                    this.f42223a = new C16774a();
                }
                if (this.f42224b == null) {
                    this.f42224b = Looper.getMainLooper();
                }
                return new a(this.f42223a, this.f42224b);
            }
        }

        public a(InterfaceC16808m interfaceC16808m, Account account, Looper looper) {
            this.f42221a = interfaceC16808m;
            this.f42222b = looper;
        }
    }

    public AbstractC8627e(Context context, Activity activity, C8623a<O> c8623a, O o10, a aVar) {
        C8690k.m45798j(context, "Null context is not permitted.");
        C8690k.m45798j(c8623a, "Api must not be null.");
        C8690k.m45798j(aVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.f42210a = context.getApplicationContext();
        String str = null;
        if (C18476o.m89661f()) {
            try {
                str = (String) Context.class.getMethod("getAttributionTag", null).invoke(context, null);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        this.f42211b = str;
        this.f42212c = c8623a;
        this.f42213d = o10;
        this.f42215f = aVar.f42222b;
        C16777b<O> c16777bM84004a = C16777b.m84004a(c8623a, o10, str);
        this.f42214e = c16777bM84004a;
        this.f42217h = new C16790f0(this);
        C16786e c16786eM84042x = C16786e.m84042x(this.f42210a);
        this.f42219j = c16786eM84042x;
        this.f42216g = c16786eM84042x.m84058m();
        this.f42218i = aVar.f42221a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            C16818r.m84123u(activity, c16786eM84042x, c16777bM84004a);
        }
        c16786eM84042x.m84049b(this);
    }

    /* JADX INFO: renamed from: c */
    public C8672d.a m45619c() {
        Account account;
        GoogleSignInAccount googleSignInAccountM45605g;
        GoogleSignInAccount googleSignInAccountM45605g2;
        C8672d.a aVar = new C8672d.a();
        O o10 = this.f42213d;
        if (!(o10 instanceof C8623a.d.b) || (googleSignInAccountM45605g2 = ((C8623a.d.b) o10).m45605g()) == null) {
            O o11 = this.f42213d;
            account = o11 instanceof C8623a.d.a ? ((C8623a.d.a) o11).getAccount() : null;
        } else {
            account = googleSignInAccountM45605g2.getAccount();
        }
        aVar.m45762d(account);
        O o12 = this.f42213d;
        Set<Scope> requestedScopes = (!(o12 instanceof C8623a.d.b) || (googleSignInAccountM45605g = ((C8623a.d.b) o12).m45605g()) == null) ? Collections.EMPTY_SET : googleSignInAccountM45605g.getRequestedScopes();
        aVar.m45761c(requestedScopes);
        aVar.m45763e(this.f42210a.getClass().getName());
        aVar.m45760b(this.f42210a.getPackageName());
        return aVar;
    }

    /* JADX INFO: renamed from: d */
    public <TResult, A extends C8623a.b> AbstractC13350i<TResult> m45620d(AbstractC16810n<A, TResult> abstractC16810n) {
        return m45627k(2, abstractC16810n);
    }

    /* JADX INFO: renamed from: e */
    public <TResult, A extends C8623a.b> AbstractC13350i<TResult> m45621e(AbstractC16810n<A, TResult> abstractC16810n) {
        return m45627k(0, abstractC16810n);
    }

    /* JADX INFO: renamed from: f */
    public final C16777b<O> m45622f() {
        return this.f42214e;
    }

    /* JADX INFO: renamed from: g */
    public String m45623g() {
        return this.f42211b;
    }

    /* JADX INFO: renamed from: h */
    public final int m45624h() {
        return this.f42216g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public final C8623a.f m45625i(Looper looper, C16775a0<O> c16775a0) {
        C8623a.f fVarMo45603a = ((C8623a.a) C8690k.m45797i(this.f42212c.m45601a())).mo45603a(this.f42210a, looper, m45619c().m45759a(), this.f42213d, c16775a0, c16775a0);
        String strM45623g = m45623g();
        if (strM45623g != null && (fVarMo45603a instanceof AbstractC8669c)) {
            ((AbstractC8669c) fVarMo45603a).m45701K(strM45623g);
        }
        if (strM45623g != null && (fVarMo45603a instanceof ServiceConnectionC16801j)) {
            ((ServiceConnectionC16801j) fVarMo45603a).m84097l(strM45623g);
        }
        return fVarMo45603a;
    }

    /* JADX INFO: renamed from: j */
    public final BinderC16817q0 m45626j(Context context, Handler handler) {
        return new BinderC16817q0(context, handler, m45619c().m45759a());
    }

    /* JADX INFO: renamed from: k */
    public final <TResult, A extends C8623a.b> AbstractC13350i<TResult> m45627k(int i10, AbstractC16810n<A, TResult> abstractC16810n) {
        C13351j c13351j = new C13351j();
        this.f42219j.m84045D(this, i10, abstractC16810n, c13351j, this.f42218i);
        return c13351j.m71776a();
    }

    public AbstractC8627e(Context context, C8623a<O> c8623a, O o10, a aVar) {
        this(context, null, c8623a, o10, aVar);
    }
}
