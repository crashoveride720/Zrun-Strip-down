package com.bumptech.glide.load.data;

import java.util.HashMap;
import java.util.Map;
import p365h9.C14196k;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.f */
/* JADX INFO: loaded from: classes3.dex */
public class C8219f {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC8218e.a<?> f39863b = new a();

    /* JADX INFO: renamed from: a */
    public final Map<Class<?>, InterfaceC8218e.a<?>> f39864a = new HashMap();

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.f$a */
    public class a implements InterfaceC8218e.a<Object> {
        @Override // com.bumptech.glide.load.data.InterfaceC8218e.a
        /* JADX INFO: renamed from: a */
        public Class<Object> mo43680a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8218e.a
        /* JADX INFO: renamed from: b */
        public InterfaceC8218e<Object> mo43681b(Object obj) {
            return new b(obj);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.f$b */
    public static final class b implements InterfaceC8218e<Object> {

        /* JADX INFO: renamed from: a */
        public final Object f39865a;

        public b(Object obj) {
            this.f39865a = obj;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8218e
        /* JADX INFO: renamed from: a */
        public Object mo43677a() {
            return this.f39865a;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8218e
        /* JADX INFO: renamed from: b */
        public void mo43678b() {
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized <T> InterfaceC8218e<T> m43698a(T t10) {
        InterfaceC8218e.a<?> aVar;
        try {
            C14196k.m74656d(t10);
            aVar = this.f39864a.get(t10.getClass());
            if (aVar == null) {
                for (InterfaceC8218e.a<?> aVar2 : this.f39864a.values()) {
                    if (aVar2.mo43680a().isAssignableFrom(t10.getClass())) {
                        aVar = aVar2;
                        break;
                    }
                }
            }
            if (aVar == null) {
                aVar = f39863b;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (InterfaceC8218e<T>) aVar.mo43681b(t10);
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m43699b(InterfaceC8218e.a<?> aVar) {
        this.f39864a.put(aVar.mo43680a(), aVar);
    }
}
