package np;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.internal.C15507i;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p527oo.InterfaceC16999a;
import p765yn.C20771a0;

/* JADX INFO: renamed from: np.c */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j(with = C16587e.class)
public final class C16583c extends AbstractC16597j implements List<AbstractC16597j>, InterfaceC16999a {
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a */
    public final List<AbstractC16597j> f86301a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C16583c(List<? extends AbstractC16597j> list) {
        super(null);
        list.getClass();
        this.f86301a = list;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i10, AbstractC16597j abstractC16597j) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection<? extends AbstractC16597j> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof AbstractC16597j) {
            return m83169e((AbstractC16597j) obj);
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        collection.getClass();
        return this.f86301a.containsAll(collection);
    }

    /* JADX INFO: renamed from: e */
    public boolean m83169e(AbstractC16597j abstractC16597j) {
        abstractC16597j.getClass();
        return this.f86301a.contains(abstractC16597j);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        return C15526s.m79938b(this.f86301a, obj);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.f86301a.hashCode();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public AbstractC16597j get(int i10) {
        return this.f86301a.get(i10);
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof AbstractC16597j) {
            return m83172o((AbstractC16597j) obj);
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f86301a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<AbstractC16597j> iterator() {
        return this.f86301a.iterator();
    }

    /* JADX INFO: renamed from: j */
    public int m83171j() {
        return this.f86301a.size();
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof AbstractC16597j) {
            return m83173q((AbstractC16597j) obj);
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<AbstractC16597j> listIterator() {
        return this.f86301a.listIterator();
    }

    /* JADX INFO: renamed from: o */
    public int m83172o(AbstractC16597j abstractC16597j) {
        abstractC16597j.getClass();
        return this.f86301a.indexOf(abstractC16597j);
    }

    /* JADX INFO: renamed from: q */
    public int m83173q(AbstractC16597j abstractC16597j) {
        abstractC16597j.getClass();
        return this.f86301a.lastIndexOf(abstractC16597j);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ AbstractC16597j remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<AbstractC16597j> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ AbstractC16597j set(int i10, AbstractC16597j abstractC16597j) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return m83171j();
    }

    @Override // java.util.List
    public void sort(Comparator<? super AbstractC16597j> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List<AbstractC16597j> subList(int i10, int i11) {
        return this.f86301a.subList(i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        tArr.getClass();
        return (T[]) C15507i.m79891b(this, tArr);
    }

    public String toString() {
        return C20771a0.m97542h0(this.f86301a, SystemInfoUtil.COMMA, "[", "]", 0, null, null, 56, null);
    }

    /* JADX INFO: renamed from: np.c$a */
    public static final class a {
        public a() {
        }

        public final InterfaceC14675b<C16583c> serializer() {
            return C16587e.f86306a;
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }
    }

    @Override // java.util.List
    public ListIterator<AbstractC16597j> listIterator(int i10) {
        return this.f86301a.listIterator(i10);
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends AbstractC16597j> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return C15507i.m79890a(this);
    }
}
