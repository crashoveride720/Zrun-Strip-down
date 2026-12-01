package com.baidu.navisdk.pronavi.data.p138vm;

import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.entity.p068pb.TransCloudExplainInfo;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.C5457m;
import com.baidu.navisdk.pronavi.data.model.C5485z;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5487a0 extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26829b = C20228j.m95603a(b.f26832a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26830c = C20228j.m95603a(a.f26831a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.a0$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C1065y<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final a f26831a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1065y<Integer> invoke() {
            return new C1065y<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.a0$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C1065y<C5457m.c>> {

        /* JADX INFO: renamed from: a */
        public static final b f26832a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1065y<C5457m.c> invoke() {
            return new C1065y<>();
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m26708a(TransCloudExplainInfo transCloudExplainInfo) {
        m26714e().setValue(C5457m.f26595a.m26387a(transCloudExplainInfo));
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        C5485z c5485z;
        super.mo25966b();
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || (c5485z = (C5485z) c5978bM25963a.m25968b(C5485z.class)) == null) {
            return;
        }
        m26714e().addSource(c5485z.m26682b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.f0
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5487a0.m26709a(this.f26932a, (TransCloudExplainInfo) obj);
            }
        });
        m26713d().addSource(c5485z.m26683c(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.g0
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5487a0.m26710a(this.f26937a, (Integer) obj);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final C1065y<Integer> m26713d() {
        return (C1065y) this.f26830c.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final C1065y<C5457m.c> m26714e() {
        return (C1065y) this.f26829b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26710a(C5487a0 c5487a0, Integer num) {
        c5487a0.getClass();
        c5487a0.m26713d().setValue(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26709a(C5487a0 c5487a0, TransCloudExplainInfo transCloudExplainInfo) {
        c5487a0.getClass();
        if (transCloudExplainInfo != null) {
            c5487a0.m26708a(transCloudExplainInfo);
        }
    }
}
