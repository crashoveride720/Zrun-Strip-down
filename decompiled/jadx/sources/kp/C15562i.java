package kp;

import java.util.Iterator;
import p527oo.InterfaceC16999a;

/* JADX INFO: renamed from: kp.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C15562i {

    /* JADX INFO: renamed from: kp.i$a */
    public static final class a implements Iterator<InterfaceC15559f>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public int f83410a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC15559f f83411b;

        public a(InterfaceC15559f interfaceC15559f) {
            this.f83411b = interfaceC15559f;
            this.f83410a = interfaceC15559f.mo79986e();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC15559f next() {
            InterfaceC15559f interfaceC15559f = this.f83411b;
            int iMo79986e = interfaceC15559f.mo79986e();
            int i10 = this.f83410a;
            this.f83410a = i10 - 1;
            return interfaceC15559f.mo79989h(iMo79986e - i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83410a > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: kp.i$b */
    public static final class b implements Iterator<String>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public int f83412a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC15559f f83413b;

        public b(InterfaceC15559f interfaceC15559f) {
            this.f83413b = interfaceC15559f;
            this.f83412a = interfaceC15559f.mo79986e();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            InterfaceC15559f interfaceC15559f = this.f83413b;
            int iMo79986e = interfaceC15559f.mo79986e();
            int i10 = this.f83412a;
            this.f83412a = i10 - 1;
            return interfaceC15559f.mo79987f(iMo79986e - i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83412a > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: kp.i$c */
    public static final class c implements Iterable<InterfaceC15559f>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC15559f f83414a;

        public c(InterfaceC15559f interfaceC15559f) {
            this.f83414a = interfaceC15559f;
        }

        @Override // java.lang.Iterable
        public Iterator<InterfaceC15559f> iterator() {
            return new a(this.f83414a);
        }
    }

    /* JADX INFO: renamed from: kp.i$d */
    public static final class d implements Iterable<String>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC15559f f83415a;

        public d(InterfaceC15559f interfaceC15559f) {
            this.f83415a = interfaceC15559f;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return new b(this.f83415a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Iterable<InterfaceC15559f> m79995a(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        return new c(interfaceC15559f);
    }

    /* JADX INFO: renamed from: b */
    public static final Iterable<String> m79996b(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        return new d(interfaceC15559f);
    }
}
