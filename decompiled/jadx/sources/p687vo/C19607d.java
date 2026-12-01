package p687vo;

import java.util.Iterator;
import no.InterfaceC16571p;
import p527oo.InterfaceC16999a;
import p666uo.InterfaceC19125i;
import p739xn.C20232n;
import retrofit2.C18109a0;
import to.C18910f;
import to.C18912h;

/* JADX INFO: renamed from: vo.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C19607d implements InterfaceC19125i<C18910f> {

    /* JADX INFO: renamed from: a */
    public final CharSequence f98130a;

    /* JADX INFO: renamed from: b */
    public final int f98131b;

    /* JADX INFO: renamed from: c */
    public final int f98132c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC16571p<CharSequence, Integer, C20232n<Integer, Integer>> f98133d;

    /* JADX INFO: renamed from: vo.d$a */
    public static final class a implements Iterator<C18910f>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public int f98134a = -1;

        /* JADX INFO: renamed from: b */
        public int f98135b;

        /* JADX INFO: renamed from: c */
        public int f98136c;

        /* JADX INFO: renamed from: d */
        public C18910f f98137d;

        /* JADX INFO: renamed from: e */
        public int f98138e;

        public a() {
            int iM91900l = C18912h.m91900l(C19607d.this.f98131b, 0, C19607d.this.f98130a.length());
            this.f98135b = iM91900l;
            this.f98136c = iM91900l;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:12:0x0030 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:18:0x0097  */
        /* JADX INFO: renamed from: a */
        private final void m93834a() {
            C20232n c20232n;
            if (this.f98136c < 0) {
                this.f98134a = 0;
                this.f98137d = null;
                return;
            }
            if (C19607d.this.f98132c > 0) {
                int i10 = this.f98138e + 1;
                this.f98138e = i10;
                if (i10 >= C19607d.this.f98132c) {
                    this.f98137d = new C18910f(this.f98135b, C19614g0.m93907g0(C19607d.this.f98130a));
                    this.f98136c = -1;
                } else if (this.f98136c > C19607d.this.f98130a.length() && (c20232n = (C20232n) C19607d.this.f98133d.invoke(C19607d.this.f98130a, Integer.valueOf(this.f98136c))) != null) {
                    int iIntValue = ((Number) c20232n.m95606a()).intValue();
                    int iIntValue2 = ((Number) c20232n.m95607b()).intValue();
                    this.f98137d = C18912h.m91904p(this.f98135b, iIntValue);
                    int i11 = iIntValue + iIntValue2;
                    this.f98135b = i11;
                    this.f98136c = i11 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.f98137d = new C18910f(this.f98135b, C19614g0.m93907g0(C19607d.this.f98130a));
                    this.f98136c = -1;
                }
            } else if (this.f98136c > C19607d.this.f98130a.length()) {
                this.f98137d = new C18910f(this.f98135b, C19614g0.m93907g0(C19607d.this.f98130a));
                this.f98136c = -1;
            } else {
                int iIntValue3 = ((Number) c20232n.m95606a()).intValue();
                int iIntValue4 = ((Number) c20232n.m95607b()).intValue();
                this.f98137d = C18912h.m91904p(this.f98135b, iIntValue3);
                int i12 = iIntValue3 + iIntValue4;
                this.f98135b = i12;
                this.f98136c = i12 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.f98134a = 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C18910f next() {
            if (this.f98134a == -1) {
                m93834a();
            }
            if (this.f98134a == 0) {
                C18109a0.m88300a();
                return null;
            }
            C18910f c18910f = this.f98137d;
            c18910f.getClass();
            this.f98137d = null;
            this.f98134a = -1;
            return c18910f;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f98134a == -1) {
                m93834a();
            }
            return this.f98134a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19607d(CharSequence charSequence, int i10, int i11, InterfaceC16571p<? super CharSequence, ? super Integer, C20232n<Integer, Integer>> interfaceC16571p) {
        charSequence.getClass();
        interfaceC16571p.getClass();
        this.f98130a = charSequence;
        this.f98131b = i10;
        this.f98132c = i11;
        this.f98133d = interfaceC16571p;
    }

    @Override // p666uo.InterfaceC19125i
    public Iterator<C18910f> iterator() {
        return new a();
    }
}
