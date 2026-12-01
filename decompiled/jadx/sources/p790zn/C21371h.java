package p790zn;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.C15509j;
import p527oo.InterfaceC17000b;
import p765yn.AbstractC20782g;

/* JADX INFO: renamed from: zn.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C21371h<E> extends AbstractC20782g<E> implements Set<E>, Serializable, InterfaceC17000b {

    /* JADX INFO: renamed from: b */
    public static final a f103399b = new a(null);

    /* JADX INFO: renamed from: c */
    public static final C21371h f103400c = new C21371h(C21367d.f103374n.m99571e());

    /* JADX INFO: renamed from: a */
    public final C21367d<E, ?> f103401a;

    public C21371h(C21367d<E, ?> c21367d) {
        c21367d.getClass();
        this.f103401a = c21367d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e10) {
        return this.f103401a.m99554k(e10) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        collection.getClass();
        this.f103401a.m99557o();
        return super.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f103401a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f103401a.containsKey(obj);
    }

    @Override // p765yn.AbstractC20782g
    /* JADX INFO: renamed from: e */
    public int mo97595e() {
        return this.f103401a.size();
    }

    /* JADX INFO: renamed from: g */
    public final Set<E> m99584g() {
        this.f103401a.m99556n();
        return size() > 0 ? this : f103400c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f103401a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return this.f103401a.m99542F();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return this.f103401a.m99550O(obj);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        collection.getClass();
        this.f103401a.m99557o();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        collection.getClass();
        this.f103401a.m99557o();
        return super.retainAll(collection);
    }

    /* JADX INFO: renamed from: zn.h$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    public C21371h() {
        this(new C21367d());
    }
}
