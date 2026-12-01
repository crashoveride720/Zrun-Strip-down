package kg;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import ng.C16475f;
import p416jg.C14888k;
import p416jg.C14892o;
import p416jg.InterfaceC14884g;
import p416jg.InterfaceC14893p;
import p614rp.C18248r0;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: kg.j0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C15372j0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: kg.j0$a */
    public class a<T> extends AbstractC15347b<T> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Iterator f83028c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC14893p f83029d;

        public a(Iterator it, InterfaceC14893p interfaceC14893p) {
            this.f83028c = it;
            this.f83029d = interfaceC14893p;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kg.AbstractC15347b
        /* JADX INFO: renamed from: a */
        public T mo79328a() {
            while (this.f83028c.hasNext()) {
                T t10 = (T) this.f83028c.next();
                if (this.f83029d.apply(t10)) {
                    return t10;
                }
            }
            return m79329b();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, F] */
    /* JADX INFO: renamed from: kg.j0$b */
    public class b<F, T> extends AbstractC15373j1<F, T> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC14884g f83030b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Iterator it, InterfaceC14884g interfaceC14884g) {
            super(it);
            this.f83030b = interfaceC14884g;
        }

        @Override // kg.AbstractC15373j1
        /* JADX INFO: renamed from: a */
        public T mo79548a(F f10) {
            return (T) this.f83030b.apply(f10);
        }
    }

    /* JADX INFO: renamed from: kg.j0$c */
    public static final class c<T> extends AbstractC15344a<T> {

        /* JADX INFO: renamed from: d */
        public static final AbstractC15382m1<Object> f83031d = new c(new Object[0], 0);

        /* JADX INFO: renamed from: c */
        public final T[] f83032c;

        public c(T[] tArr, int i10) {
            super(tArr.length, i10);
            this.f83032c = tArr;
        }

        @Override // kg.AbstractC15344a
        /* JADX INFO: renamed from: a */
        public T mo79313a(int i10) {
            return this.f83032c[i10];
        }
    }

    /* JADX INFO: renamed from: kg.j0$d */
    public static class d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a */
        public Iterator<? extends T> f83033a;

        /* JADX INFO: renamed from: b */
        public Iterator<? extends T> f83034b = C15372j0.m79532g();

        /* JADX INFO: renamed from: c */
        public Iterator<? extends Iterator<? extends T>> f83035c;

        /* JADX INFO: renamed from: d */
        public Deque<Iterator<? extends Iterator<? extends T>>> f83036d;

        public d(Iterator<? extends Iterator<? extends T>> it) {
            this.f83035c = (Iterator) C14892o.m77294l(it);
        }

        /* JADX INFO: renamed from: a */
        public final Iterator<? extends Iterator<? extends T>> m79549a() {
            while (true) {
                Iterator<? extends Iterator<? extends T>> it = this.f83035c;
                if (it != null && it.hasNext()) {
                    return this.f83035c;
                }
                Deque<Iterator<? extends Iterator<? extends T>>> deque = this.f83036d;
                if (deque == null || deque.isEmpty()) {
                    return null;
                }
                this.f83035c = this.f83036d.removeFirst();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!((Iterator) C14892o.m77294l(this.f83034b)).hasNext()) {
                Iterator<? extends Iterator<? extends T>> itM79549a = m79549a();
                this.f83035c = itM79549a;
                if (itM79549a == null) {
                    return false;
                }
                Iterator<? extends T> next = itM79549a.next();
                this.f83034b = next;
                if (next instanceof d) {
                    d dVar = (d) next;
                    this.f83034b = dVar.f83034b;
                    if (this.f83036d == null) {
                        this.f83036d = new ArrayDeque();
                    }
                    this.f83036d.addFirst(this.f83035c);
                    if (dVar.f83036d != null) {
                        while (!dVar.f83036d.isEmpty()) {
                            this.f83036d.addFirst(dVar.f83036d.removeLast());
                        }
                    }
                    this.f83035c = dVar.f83035c;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                C18109a0.m88300a();
                return null;
            }
            Iterator<? extends T> it = this.f83034b;
            this.f83033a = it;
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            Iterator<? extends T> it = this.f83033a;
            if (it == null) {
                C18248r0.m88772a("no calls to next() since the last call to remove()");
            } else {
                it.remove();
                this.f83033a = null;
            }
        }
    }

    /* JADX INFO: renamed from: kg.j0$e */
    public enum e implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            C15374k.m79553c(false);
        }
    }

    /* JADX INFO: renamed from: kg.j0$f */
    public static final class f<T> extends AbstractC15379l1<T> {

        /* JADX INFO: renamed from: a */
        public final T f83039a;

        /* JADX INFO: renamed from: b */
        public boolean f83040b;

        public f(T t10) {
            this.f83039a = t10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f83040b;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f83040b) {
                C18109a0.m88300a();
                return null;
            }
            this.f83040b = true;
            return this.f83039a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> boolean m79526a(Collection<T> collection, Iterator<? extends T> it) {
        C14892o.m77294l(collection);
        C14892o.m77294l(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    /* JADX INFO: renamed from: b */
    public static <T> boolean m79527b(Iterator<T> it, InterfaceC14893p<? super T> interfaceC14893p) {
        return m79540o(it, interfaceC14893p) != -1;
    }

    /* JADX INFO: renamed from: c */
    public static void m79528c(Iterator<?> it) {
        C14892o.m77294l(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    /* JADX INFO: renamed from: d */
    public static <T> Iterator<T> m79529d(Iterator<? extends Iterator<? extends T>> it) {
        return new d(it);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m79530e(Iterator<?> it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m79531f(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !C14888k.m77276a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    /* JADX INFO: renamed from: g */
    public static <T> AbstractC15379l1<T> m79532g() {
        return m79533h();
    }

    /* JADX INFO: renamed from: h */
    public static <T> AbstractC15382m1<T> m79533h() {
        return (AbstractC15382m1<T>) c.f83031d;
    }

    /* JADX INFO: renamed from: i */
    public static <T> Iterator<T> m79534i() {
        return e.INSTANCE;
    }

    /* JADX INFO: renamed from: j */
    public static <T> AbstractC15379l1<T> m79535j(Iterator<T> it, InterfaceC14893p<? super T> interfaceC14893p) {
        C14892o.m77294l(it);
        C14892o.m77294l(interfaceC14893p);
        return new a(it, interfaceC14893p);
    }

    /* JADX INFO: renamed from: k */
    public static <T> T m79536k(Iterator<T> it, InterfaceC14893p<? super T> interfaceC14893p) {
        C14892o.m77294l(it);
        C14892o.m77294l(interfaceC14893p);
        while (it.hasNext()) {
            T next = it.next();
            if (interfaceC14893p.apply(next)) {
                return next;
            }
        }
        C18109a0.m88300a();
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static <T> T m79537l(Iterator<T> it) {
        T next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* JADX INFO: renamed from: m */
    public static <T> T m79538m(Iterator<? extends T> it, T t10) {
        return it.hasNext() ? it.next() : t10;
    }

    /* JADX INFO: renamed from: n */
    public static <T> T m79539n(Iterator<T> it) {
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb2 = new StringBuilder("expected one element but was: <");
        sb2.append(next);
        for (int i10 = 0; i10 < 4 && it.hasNext(); i10++) {
            sb2.append(", ");
            sb2.append(it.next());
        }
        if (it.hasNext()) {
            sb2.append(", ...");
        }
        sb2.append('>');
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: o */
    public static <T> int m79540o(Iterator<T> it, InterfaceC14893p<? super T> interfaceC14893p) {
        C14892o.m77295m(interfaceC14893p, "predicate");
        int i10 = 0;
        while (it.hasNext()) {
            if (interfaceC14893p.apply(it.next())) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: p */
    public static <T> T m79541p(Iterator<T> it) {
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        it.remove();
        return next;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m79542q(Iterator<?> it, Collection<?> collection) {
        C14892o.m77294l(collection);
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: r */
    public static <T> boolean m79543r(Iterator<T> it, InterfaceC14893p<? super T> interfaceC14893p) {
        C14892o.m77294l(interfaceC14893p);
        boolean z10 = false;
        while (it.hasNext()) {
            if (interfaceC14893p.apply(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: s */
    public static <T> AbstractC15379l1<T> m79544s(T t10) {
        return new f(t10);
    }

    /* JADX INFO: renamed from: t */
    public static int m79545t(Iterator<?> it) {
        long j10 = 0;
        while (it.hasNext()) {
            it.next();
            j10++;
        }
        return C16475f.m82790m(j10);
    }

    /* JADX INFO: renamed from: u */
    public static String m79546u(Iterator<?> it) {
        StringBuilder sb2 = new StringBuilder("[");
        boolean z10 = true;
        while (it.hasNext()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(it.next());
            z10 = false;
        }
        sb2.append(']');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: v */
    public static <F, T> Iterator<T> m79547v(Iterator<F> it, InterfaceC14884g<? super F, ? extends T> interfaceC14884g) {
        C14892o.m77294l(interfaceC14884g);
        return new b(it, interfaceC14884g);
    }
}
