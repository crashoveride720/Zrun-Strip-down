package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.request.target.AbstractC8238k;
import com.bumptech.glide.request.target.C8234g;
import java.util.List;
import java.util.Map;
import p302e9.C13318i;
import p302e9.InterfaceC13317h;
import p365h9.C14191f;
import p510o8.C16712k;
import p555p8.InterfaceC17417b;

/* JADX INFO: renamed from: com.bumptech.glide.d */
/* JADX INFO: loaded from: classes3.dex */
public class C8202d extends ContextWrapper {

    /* JADX INFO: renamed from: k */
    public static final AbstractC8210l<?, ?> f39769k = new C8199a();

    /* JADX INFO: renamed from: a */
    public final InterfaceC17417b f39770a;

    /* JADX INFO: renamed from: b */
    public final C14191f.b<C8206h> f39771b;

    /* JADX INFO: renamed from: c */
    public final C8234g f39772c;

    /* JADX INFO: renamed from: d */
    public final ComponentCallbacks2C8200b.a f39773d;

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC13317h<Object>> f39774e;

    /* JADX INFO: renamed from: f */
    public final Map<Class<?>, AbstractC8210l<?, ?>> f39775f;

    /* JADX INFO: renamed from: g */
    public final C16712k f39776g;

    /* JADX INFO: renamed from: h */
    public final C8203e f39777h;

    /* JADX INFO: renamed from: i */
    public final int f39778i;

    /* JADX INFO: renamed from: j */
    public C13318i f39779j;

    public C8202d(Context context, InterfaceC17417b interfaceC17417b, C14191f.b<C8206h> bVar, C8234g c8234g, ComponentCallbacks2C8200b.a aVar, Map<Class<?>, AbstractC8210l<?, ?>> map, List<InterfaceC13317h<Object>> list, C16712k c16712k, C8203e c8203e, int i10) {
        super(context.getApplicationContext());
        this.f39770a = interfaceC17417b;
        this.f39772c = c8234g;
        this.f39773d = aVar;
        this.f39774e = list;
        this.f39775f = map;
        this.f39776g = c16712k;
        this.f39777h = c8203e;
        this.f39778i = i10;
        this.f39771b = C14191f.m74638a(bVar);
    }

    /* JADX INFO: renamed from: a */
    public <X> AbstractC8238k<ImageView, X> m43566a(ImageView imageView, Class<X> cls) {
        return this.f39772c.m43731a(imageView, cls);
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC17417b m43567b() {
        return this.f39770a;
    }

    /* JADX INFO: renamed from: c */
    public List<InterfaceC13317h<Object>> m43568c() {
        return this.f39774e;
    }

    /* JADX INFO: renamed from: d */
    public synchronized C13318i m43569d() {
        try {
            if (this.f39779j == null) {
                this.f39779j = this.f39773d.build().m71596R();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f39779j;
    }

    /* JADX INFO: renamed from: e */
    public <T> AbstractC8210l<?, T> m43570e(Class<T> cls) {
        AbstractC8210l<?, T> abstractC8210l = (AbstractC8210l) this.f39775f.get(cls);
        if (abstractC8210l == null) {
            for (Map.Entry<Class<?>, AbstractC8210l<?, ?>> entry : this.f39775f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    abstractC8210l = (AbstractC8210l) entry.getValue();
                }
            }
        }
        return abstractC8210l == null ? (AbstractC8210l<?, T>) f39769k : abstractC8210l;
    }

    /* JADX INFO: renamed from: f */
    public C16712k m43571f() {
        return this.f39776g;
    }

    /* JADX INFO: renamed from: g */
    public C8203e m43572g() {
        return this.f39777h;
    }

    /* JADX INFO: renamed from: h */
    public int m43573h() {
        return this.f39778i;
    }

    /* JADX INFO: renamed from: i */
    public C8206h m43574i() {
        return this.f39771b.get();
    }
}
