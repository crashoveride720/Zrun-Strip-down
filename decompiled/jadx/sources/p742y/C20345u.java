package p742y;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import p022b0.C1397n1;
import p022b0.InterfaceC1368g0;
import p490n6.C16412h0;
import p614rp.C18248r0;
import p630t1.C18595i;

/* JADX INFO: renamed from: y.u */
/* JADX INFO: loaded from: classes.dex */
public final class C20345u {

    /* JADX INFO: renamed from: c */
    public static final C20345u f100322c = new a().m95984b(0).m95983a();

    /* JADX INFO: renamed from: d */
    public static final C20345u f100323d = new a().m95984b(1).m95983a();

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet<InterfaceC20333q> f100324a;

    /* JADX INFO: renamed from: b */
    public final String f100325b;

    /* JADX INFO: renamed from: y.u$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final LinkedHashSet<InterfaceC20333q> f100326a = new LinkedHashSet<>();

        /* JADX INFO: renamed from: b */
        public String f100327b;

        /* JADX INFO: renamed from: a */
        public C20345u m95983a() {
            return new C20345u(this.f100326a, this.f100327b);
        }

        /* JADX INFO: renamed from: b */
        public a m95984b(int i10) {
            C18595i.m90010j(i10 != -1, "The specified lens facing is invalid.");
            this.f100326a.add(new C1397n1(i10));
            return this;
        }
    }

    public C20345u(LinkedHashSet<InterfaceC20333q> linkedHashSet, String str) {
        this.f100324a = linkedHashSet;
        this.f100325b = str;
    }

    /* JADX INFO: renamed from: a */
    public LinkedHashSet<InterfaceC1368g0> m95978a(LinkedHashSet<InterfaceC1368g0> linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC1368g0> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().mo7292b());
        }
        List<InterfaceC20336r> listM95979b = m95979b(arrayList);
        LinkedHashSet<InterfaceC1368g0> linkedHashSet2 = new LinkedHashSet<>();
        for (InterfaceC1368g0 interfaceC1368g0 : linkedHashSet) {
            if (listM95979b.contains(interfaceC1368g0.mo7292b())) {
                linkedHashSet2.add(interfaceC1368g0);
            }
        }
        return linkedHashSet2;
    }

    /* JADX INFO: renamed from: b */
    public List<InterfaceC20336r> m95979b(List<InterfaceC20336r> list) {
        List<InterfaceC20336r> arrayList = new ArrayList<>(list);
        Iterator<InterfaceC20333q> it = this.f100324a.iterator();
        while (it.hasNext()) {
            arrayList = it.next().mo7429b(Collections.unmodifiableList(arrayList));
        }
        arrayList.retainAll(list);
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public LinkedHashSet<InterfaceC20333q> m95980c() {
        return this.f100324a;
    }

    /* JADX INFO: renamed from: d */
    public Integer m95981d() {
        Integer num = null;
        for (InterfaceC20333q interfaceC20333q : this.f100324a) {
            if (interfaceC20333q instanceof C1397n1) {
                Integer numValueOf = Integer.valueOf(((C1397n1) interfaceC20333q).m7430c());
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    C18248r0.m88772a("Multiple conflicting lens facing requirements exist.");
                    return null;
                }
            }
        }
        return num;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC1368g0 m95982e(LinkedHashSet<InterfaceC1368g0> linkedHashSet) {
        Iterator<InterfaceC1368g0> it = m95978a(linkedHashSet).iterator();
        if (it.hasNext()) {
            return it.next();
        }
        C16412h0.m82600a("No available camera can be found");
        return null;
    }
}
