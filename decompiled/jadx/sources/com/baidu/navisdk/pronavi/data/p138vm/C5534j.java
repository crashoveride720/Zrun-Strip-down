package com.baidu.navisdk.pronavi.data.p138vm;

import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5466i;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C5534j extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26969b = C20228j.m95603a(a.f26970a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.j$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C4749c<ArrayList<C5249e>>> {

        /* JADX INFO: renamed from: a */
        public static final a f26970a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<ArrayList<C5249e>> invoke() {
            return new C4749c<>();
        }
    }

    public C5534j() {
        new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    private final void m26951a(ArrayList<C5249e> arrayList) {
        ArrayList<C5249e> arrayList2 = new ArrayList<>();
        if (arrayList.size() > 0 && arrayList.get(0) != null) {
            arrayList2.add(arrayList.get(0));
        }
        if (arrayList.size() > 1 && arrayList.get(1) != null) {
            arrayList2.add(arrayList.get(1));
        }
        m26953g().setValue(arrayList2);
    }

    /* JADX INFO: renamed from: g */
    private final C4749c<ArrayList<C5249e>> m26953g() {
        return (C4749c) this.f26969b.getValue();
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        C5466i c5466i;
        super.mo25966b();
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || (c5466i = (C5466i) c5978bM25963a.m25968b(C5466i.class)) == null) {
            return;
        }
        m26953g().addSource(c5466i.m26495o(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.b1
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5534j.m26950a(this.f26845a, (ArrayList) obj);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList<C5249e> m26954d() {
        return m26953g().getValue();
    }

    /* JADX INFO: renamed from: e */
    public final C4749c<ArrayList<C5249e>> m26955e() {
        return m26953g();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m26956f() {
        C5466i c5466i;
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || (c5466i = (C5466i) c5978bM25963a.m25968b(C5466i.class)) == null) {
            return false;
        }
        return c5466i.m26498r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26950a(C5534j c5534j, ArrayList arrayList) {
        c5534j.getClass();
        arrayList.getClass();
        c5534j.m26951a((ArrayList<C5249e>) arrayList);
    }
}
