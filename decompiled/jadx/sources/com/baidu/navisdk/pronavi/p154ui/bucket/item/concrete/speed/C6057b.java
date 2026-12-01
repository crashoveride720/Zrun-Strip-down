package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete.speed;

import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5469l;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.speed.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6057b extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f28448b = C20228j.m95603a(b.f28452a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.speed.b$a */
    public enum a {
        COMMON,
        I_HIGH_SPEED
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.speed.b$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4749c<a>> {

        /* JADX INFO: renamed from: a */
        public static final b f28452a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<a> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m29516a(C5469l.a aVar) {
        a aVar2 = aVar == C5469l.a.ENTER ? a.I_HIGH_SPEED : a.COMMON;
        if (m29519f().getValue() == null || m29519f().getValue() != aVar2) {
            m29519f().setValue(aVar2);
        }
    }

    /* JADX INFO: renamed from: f */
    private final C4749c<a> m29519f() {
        return (C4749c) this.f28448b.getValue();
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        C5469l c5469l;
        super.mo25966b();
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || (c5469l = (C5469l) c5978bM25963a.m25968b(C5469l.class)) == null) {
            return;
        }
        m29519f().addSource(c5469l.m26510b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.speed.f
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6057b.m29517a(this.f28456a, (C5469l.a) obj);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final a m29520d() {
        if (m29519f().getValue() == null) {
            return a.COMMON;
        }
        a value = m29519f().getValue();
        value.getClass();
        value.getClass();
        return value;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC1063x<a> m29521e() {
        return m29519f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29517a(C6057b c6057b, C5469l.a aVar) {
        c6057b.getClass();
        aVar.getClass();
        c6057b.m29516a(aVar);
    }
}
