package com.bumptech.glide;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p031b9.C1555e;
import p031b9.C1565o;
import p031b9.InterfaceC1553c;
import p047c9.AbstractC2154a;
import p047c9.InterfaceC2155b;
import p302e9.C13318i;
import p302e9.InterfaceC13317h;
import p510o8.C16712k;
import p555p8.C17420e;
import p555p8.C17424i;
import p555p8.C17425j;
import p555p8.InterfaceC17417b;
import p555p8.InterfaceC17419d;
import p573q8.C17642f;
import p573q8.C17643g;
import p573q8.C17645i;
import p573q8.InterfaceC17637a;
import p573q8.InterfaceC17644h;
import p599r8.ExecutorServiceC18022a;
import p743y0.C20363a;

/* JADX INFO: renamed from: com.bumptech.glide.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C8201c {

    /* JADX INFO: renamed from: c */
    public C16712k f39753c;

    /* JADX INFO: renamed from: d */
    public InterfaceC17419d f39754d;

    /* JADX INFO: renamed from: e */
    public InterfaceC17417b f39755e;

    /* JADX INFO: renamed from: f */
    public InterfaceC17644h f39756f;

    /* JADX INFO: renamed from: g */
    public ExecutorServiceC18022a f39757g;

    /* JADX INFO: renamed from: h */
    public ExecutorServiceC18022a f39758h;

    /* JADX INFO: renamed from: i */
    public InterfaceC17637a.a f39759i;

    /* JADX INFO: renamed from: j */
    public C17645i f39760j;

    /* JADX INFO: renamed from: k */
    public InterfaceC1553c f39761k;

    /* JADX INFO: renamed from: n */
    public C1565o.b f39764n;

    /* JADX INFO: renamed from: o */
    public ExecutorServiceC18022a f39765o;

    /* JADX INFO: renamed from: p */
    public boolean f39766p;

    /* JADX INFO: renamed from: q */
    public List<InterfaceC13317h<Object>> f39767q;

    /* JADX INFO: renamed from: a */
    public final Map<Class<?>, AbstractC8210l<?, ?>> f39751a = new C20363a();

    /* JADX INFO: renamed from: b */
    public final C8203e.a f39752b = new C8203e.a();

    /* JADX INFO: renamed from: l */
    public int f39762l = 4;

    /* JADX INFO: renamed from: m */
    public ComponentCallbacks2C8200b.a f39763m = new a();

    /* JADX INFO: renamed from: com.bumptech.glide.c$a */
    public class a implements ComponentCallbacks2C8200b.a {
        public a() {
        }

        @Override // com.bumptech.glide.ComponentCallbacks2C8200b.a
        public C13318i build() {
            return new C13318i();
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.c$b */
    public static final class b {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.c$c */
    public static final class c {
    }

    /* JADX INFO: renamed from: a */
    public ComponentCallbacks2C8200b m43564a(Context context, List<InterfaceC2155b> list, AbstractC2154a abstractC2154a) {
        if (this.f39757g == null) {
            this.f39757g = ExecutorServiceC18022a.m87883W();
        }
        if (this.f39758h == null) {
            this.f39758h = ExecutorServiceC18022a.m87881F();
        }
        if (this.f39765o == null) {
            this.f39765o = ExecutorServiceC18022a.m87888n();
        }
        if (this.f39760j == null) {
            this.f39760j = new C17645i.a(context).m86161a();
        }
        if (this.f39761k == null) {
            this.f39761k = new C1555e();
        }
        if (this.f39754d == null) {
            int iM86158b = this.f39760j.m86158b();
            if (iM86158b > 0) {
                this.f39754d = new C17425j(iM86158b);
            } else {
                this.f39754d = new C17420e();
            }
        }
        if (this.f39755e == null) {
            this.f39755e = new C17424i(this.f39760j.m86157a());
        }
        if (this.f39756f == null) {
            this.f39756f = new C17643g(this.f39760j.m86159d());
        }
        if (this.f39759i == null) {
            this.f39759i = new C17642f(context);
        }
        if (this.f39753c == null) {
            this.f39753c = new C16712k(this.f39756f, this.f39759i, this.f39758h, this.f39757g, ExecutorServiceC18022a.m87884a0(), this.f39765o, this.f39766p);
        }
        List<InterfaceC13317h<Object>> list2 = this.f39767q;
        if (list2 == null) {
            this.f39767q = Collections.EMPTY_LIST;
        } else {
            this.f39767q = Collections.unmodifiableList(list2);
        }
        return new ComponentCallbacks2C8200b(context, this.f39753c, this.f39756f, this.f39754d, this.f39755e, new C1565o(this.f39764n), this.f39761k, this.f39762l, this.f39763m, this.f39751a, this.f39767q, list, abstractC2154a, this.f39752b.m43577b());
    }

    /* JADX INFO: renamed from: b */
    public void m43565b(C1565o.b bVar) {
        this.f39764n = bVar;
    }
}
