package com.baidu.navisdk.pronavi.data.p138vm;

import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C5603t extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f27188b = C20228j.m95603a(a.f27189a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.t$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C4749c<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final a f27189a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Integer> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: e */
    private final C4749c<Integer> m27295e() {
        return (C4749c) this.f27188b.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final C4749c<Integer> m27297d() {
        return m27295e();
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo25965a(C5978b c5978b) {
        super.mo25965a(c5978b);
    }
}
