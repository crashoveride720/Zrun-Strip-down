package id;

import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kg.AbstractC15348b0;
import kg.AbstractC15407z;
import ng.C16475f;
import p456ld.C15678a;
import p456ld.C15682c;
import p456ld.C15714w;
import p603rc.C18077o0;
import p640tb.InterfaceC18790i;

/* JADX INFO: renamed from: id.w */
/* JADX INFO: loaded from: classes3.dex */
public final class C14609w implements InterfaceC18790i {

    /* JADX INFO: renamed from: b */
    public static final C14609w f79979b = new C14609w(AbstractC15348b0.m79337p());

    /* JADX INFO: renamed from: c */
    public static final InterfaceC18790i.a<C14609w> f79980c = new InterfaceC18790i.a() { // from class: id.v
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C14609w.m76082a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final AbstractC15348b0<C18077o0, c> f79981a;

    /* JADX INFO: renamed from: id.w$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final HashMap<C18077o0, c> f79982a;

        public b(Map<C18077o0, c> map) {
            this.f79982a = new HashMap<>(map);
        }

        /* JADX INFO: renamed from: a */
        public C14609w m76086a() {
            return new C14609w(this.f79982a);
        }

        /* JADX INFO: renamed from: b */
        public b m76087b(int i10) {
            Iterator<c> it = this.f79982a.values().iterator();
            while (it.hasNext()) {
                if (it.next().m76091b() == i10) {
                    it.remove();
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m76088c(c cVar) {
            m76087b(cVar.m76091b());
            this.f79982a.put(cVar.f79984a, cVar);
            return this;
        }
    }

    public C14609w(Map<C18077o0, c> map) {
        this.f79981a = AbstractC15348b0.m79336e(map);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C14609w m76082a(Bundle bundle) {
        List listM80464c = C15682c.m80464c(c.f79983c, bundle.getParcelableArrayList(m76083d(0)), AbstractC15407z.m79719C());
        AbstractC15348b0.a aVar = new AbstractC15348b0.a();
        for (int i10 = 0; i10 < listM80464c.size(); i10++) {
            c cVar = (c) listM80464c.get(i10);
            aVar.mo79352f(cVar.f79984a, cVar);
        }
        return new C14609w(aVar.mo79349c());
    }

    /* JADX INFO: renamed from: d */
    private static String m76083d(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: renamed from: b */
    public b m76084b() {
        return new b(this.f79981a);
    }

    /* JADX INFO: renamed from: c */
    public c m76085c(C18077o0 c18077o0) {
        return this.f79981a.get(c18077o0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C14609w.class != obj.getClass()) {
            return false;
        }
        return this.f79981a.equals(((C14609w) obj).f79981a);
    }

    public int hashCode() {
        return this.f79981a.hashCode();
    }

    /* JADX INFO: renamed from: id.w$c */
    public static final class c implements InterfaceC18790i {

        /* JADX INFO: renamed from: c */
        public static final InterfaceC18790i.a<c> f79983c = new InterfaceC18790i.a() { // from class: id.x
            @Override // p640tb.InterfaceC18790i.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC18790i mo76066a(Bundle bundle) {
                return C14609w.c.m76089a(bundle);
            }
        };

        /* JADX INFO: renamed from: a */
        public final C18077o0 f79984a;

        /* JADX INFO: renamed from: b */
        public final AbstractC15407z<Integer> f79985b;

        public c(C18077o0 c18077o0, List<Integer> list) {
            if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= c18077o0.f92957a)) {
                throw new IndexOutOfBoundsException();
            }
            this.f79984a = c18077o0;
            this.f79985b = AbstractC15407z.m79735w(list);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ c m76089a(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(m76090c(0));
            C15678a.m80393e(bundle2);
            C18077o0 c18077o0 = (C18077o0) C18077o0.f92956e.mo76066a(bundle2);
            int[] intArray = bundle.getIntArray(m76090c(1));
            return intArray == null ? new c(c18077o0) : new c(c18077o0, C16475f.m82780c(intArray));
        }

        /* JADX INFO: renamed from: c */
        private static String m76090c(int i10) {
            return Integer.toString(i10, 36);
        }

        /* JADX INFO: renamed from: b */
        public int m76091b() {
            return C15714w.m80736i(this.f79984a.m88217b(0).f95614l);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class == obj.getClass()) {
                c cVar = (c) obj;
                if (this.f79984a.equals(cVar.f79984a) && this.f79985b.equals(cVar.f79985b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f79984a.hashCode() + (this.f79985b.hashCode() * 31);
        }

        public c(C18077o0 c18077o0) {
            this.f79984a = c18077o0;
            AbstractC15407z.a aVar = new AbstractC15407z.a();
            for (int i10 = 0; i10 < c18077o0.f92957a; i10++) {
                aVar.mo79454a(Integer.valueOf(i10));
            }
            this.f79985b = aVar.m79747m();
        }
    }
}
