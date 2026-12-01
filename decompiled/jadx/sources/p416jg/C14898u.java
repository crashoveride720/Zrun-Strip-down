package p416jg;

import java.io.Serializable;

/* JADX INFO: renamed from: jg.u */
/* JADX INFO: loaded from: classes4.dex */
public final class C14898u {

    /* JADX INFO: renamed from: jg.u$a */
    public static class a<T> implements InterfaceC14897t<T>, Serializable {

        /* JADX INFO: renamed from: a */
        public transient Object f81078a = new Object();

        /* JADX INFO: renamed from: b */
        public final InterfaceC14897t<T> f81079b;

        /* JADX INFO: renamed from: c */
        public volatile transient boolean f81080c;

        /* JADX INFO: renamed from: d */
        public transient T f81081d;

        public a(InterfaceC14897t<T> interfaceC14897t) {
            this.f81079b = (InterfaceC14897t) C14892o.m77294l(interfaceC14897t);
        }

        @Override // p416jg.InterfaceC14897t
        public T get() {
            if (!this.f81080c) {
                synchronized (this.f81078a) {
                    try {
                        if (!this.f81080c) {
                            T t10 = this.f81079b.get();
                            this.f81081d = t10;
                            this.f81080c = true;
                            return t10;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return (T) C14887j.m77275a(this.f81081d);
        }

        public String toString() {
            Object obj;
            StringBuilder sb2 = new StringBuilder("Suppliers.memoize(");
            if (this.f81080c) {
                obj = "<supplier that returned " + this.f81081d + ">";
            } else {
                obj = this.f81079b;
            }
            sb2.append(obj);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: jg.u$b */
    public static class b<T> implements InterfaceC14897t<T> {

        /* JADX INFO: renamed from: d */
        public static final InterfaceC14897t<Void> f81082d = new InterfaceC14897t() { // from class: jg.v
            @Override // p416jg.InterfaceC14897t
            public final Object get() {
                return C14898u.b.m77323a();
            }
        };

        /* JADX INFO: renamed from: a */
        public final Object f81083a = new Object();

        /* JADX INFO: renamed from: b */
        public volatile InterfaceC14897t<T> f81084b;

        /* JADX INFO: renamed from: c */
        public T f81085c;

        public b(InterfaceC14897t<T> interfaceC14897t) {
            this.f81084b = (InterfaceC14897t) C14892o.m77294l(interfaceC14897t);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Void m77323a() {
            throw new IllegalStateException();
        }

        @Override // p416jg.InterfaceC14897t
        public T get() {
            InterfaceC14897t<T> interfaceC14897t = this.f81084b;
            InterfaceC14897t<T> interfaceC14897t2 = (InterfaceC14897t<T>) f81082d;
            if (interfaceC14897t != interfaceC14897t2) {
                synchronized (this.f81083a) {
                    try {
                        if (this.f81084b != interfaceC14897t2) {
                            T t10 = this.f81084b.get();
                            this.f81085c = t10;
                            this.f81084b = interfaceC14897t2;
                            return t10;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return (T) C14887j.m77275a(this.f81085c);
        }

        public String toString() {
            Object obj = this.f81084b;
            StringBuilder sb2 = new StringBuilder("Suppliers.memoize(");
            if (obj == f81082d) {
                obj = "<supplier that returned " + this.f81085c + ">";
            }
            sb2.append(obj);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> InterfaceC14897t<T> m77322a(InterfaceC14897t<T> interfaceC14897t) {
        if ((interfaceC14897t instanceof b) || (interfaceC14897t instanceof a)) {
            return interfaceC14897t;
        }
        return interfaceC14897t instanceof Serializable ? new a(interfaceC14897t) : new b(interfaceC14897t);
    }
}
