package com.baidu.navisdk.model;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import p739xn.C20221e0;

/* JADX INFO: renamed from: com.baidu.navisdk.model.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4921e<K, V> {

    /* JADX INFO: renamed from: a */
    private final ConcurrentHashMap<C4921e<K, V>.a<K>, V> f23532a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    private final ReferenceQueue<K> f23533b = new ReferenceQueue<>();

    /* JADX INFO: renamed from: c */
    private final List<InterfaceC4870d<K, V>> f23534c = new ArrayList();

    /* JADX INFO: renamed from: com.baidu.navisdk.model.e$a */
    public final class a<K> extends WeakReference<K> {

        /* JADX INFO: renamed from: a */
        private final int f23535a;

        public a(C4921e c4921e, K k10, ReferenceQueue<K> referenceQueue) {
            super(k10, referenceQueue);
            this.f23535a = k10 != null ? k10.hashCode() : 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WeakReference)) {
                return false;
            }
            K k10 = get();
            Object obj2 = ((WeakReference) obj).get();
            if (k10 == null || obj2 == null) {
                return false;
            }
            return C15526s.m79938b(k10, obj2);
        }

        public int hashCode() {
            return this.f23535a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private final void m22449a() {
        a aVar = null;
        while (true) {
            Reference<? extends K> referencePoll = this.f23533b.poll();
            if (referencePoll != null) {
                try {
                    aVar = (a) referencePoll;
                } catch (Exception unused) {
                }
            } else {
                referencePoll = null;
            }
            if (referencePoll == null) {
                return;
            }
            Object objRemove = C15520o0.m79915d(this.f23532a).remove(aVar);
            synchronized (this.f23534c) {
                try {
                    Iterator<T> it = this.f23534c.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC4870d) it.next()).mo22032a(aVar != null ? aVar.get() : null, objRemove);
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final V m22453b(K k10) {
        m22449a();
        return this.f23532a.remove(new a(this, k10, null));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m22452a(K k10) {
        m22449a();
        return this.f23532a.containsKey(new a(this, k10, null));
    }

    /* JADX INFO: renamed from: a */
    public final void m22450a(InterfaceC4870d<K, V> interfaceC4870d) {
        interfaceC4870d.getClass();
        synchronized (this.f23534c) {
            this.f23534c.add(interfaceC4870d);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m22451a(K k10, V v10) {
        m22449a();
        this.f23532a.put(new a<>(this, k10, this.f23533b), v10);
    }
}
