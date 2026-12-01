package p662uj;

import android.util.LruCache;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16572q;
import p739xn.C20221e0;

/* JADX INFO: renamed from: uj.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C19092f<K, V> extends LruCache<K, V> {

    /* JADX INFO: renamed from: a */
    public InterfaceC16572q<? super K, ? super V, ? super V, C20221e0> f96774a;

    /* JADX INFO: renamed from: uj.f$a */
    public static final class a extends AbstractC15528u implements InterfaceC16572q<K, V, V, C20221e0> {

        /* JADX INFO: renamed from: f */
        public static final a f96775f = new a();

        public a() {
            super(3);
        }

        /* JADX INFO: renamed from: b */
        public final void m92526b(K k10, V v10, V v11) {
        }

        @Override // no.InterfaceC16572q
        public /* bridge */ /* synthetic */ C20221e0 invoke(Object obj, Object obj2, Object obj3) {
            m92526b(obj, obj2, obj3);
            return C20221e0.f100007a;
        }
    }

    public C19092f(int i10) {
        super(i10);
        this.f96774a = a.f96775f;
    }

    /* JADX INFO: renamed from: a */
    public final void m92525a(InterfaceC16572q<? super K, ? super V, ? super V, C20221e0> interfaceC16572q) {
        interfaceC16572q.getClass();
        this.f96774a = interfaceC16572q;
    }

    @Override // android.util.LruCache
    public void entryRemoved(boolean z10, K k10, V v10, V v11) {
        super.entryRemoved(z10, k10, v10, v11);
        this.f96774a.invoke(k10, v10, v11);
    }
}
