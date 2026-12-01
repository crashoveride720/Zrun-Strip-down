package com.baidu.navisdk.pronavi.data.p138vm;

import androidx.lifecycle.C1014a0;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.model.datastruct.EnumC4915u;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C5600s extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f27180b = C20228j.m95603a(new a());

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f27181c = C20228j.m95603a(new c());

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f27182d = C20228j.m95603a(b.f27184a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.s$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C5574q> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5574q invoke() {
            C5978b c5978bM27289b = C5600s.m27289b(C5600s.this);
            C5574q c5574q = c5978bM27289b != null ? (C5574q) c5978bM27289b.mo25969c(C5574q.class) : null;
            c5574q.getClass();
            return c5574q;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.s$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C1014a0<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final b f27184a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1014a0<Integer> invoke() {
            return new C1014a0<>(0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.s$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4750d<EnumC4915u>> {
        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<EnumC4915u> invoke() {
            return C5600s.this.m27290f().m27146e();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C5978b m27289b(C5600s c5600s) {
        return c5600s.m25963a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final C5574q m27290f() {
        return (C5574q) this.f27180b.getValue();
    }

    /* JADX INFO: renamed from: g */
    private final C1014a0<Integer> m27291g() {
        return (C1014a0) this.f27182d.getValue();
    }

    /* JADX INFO: renamed from: h */
    private final C4750d<EnumC4915u> m27292h() {
        return (C4750d) this.f27181c.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final C1014a0<Integer> m27293d() {
        return m27291g();
    }

    /* JADX INFO: renamed from: e */
    public final C4750d<EnumC4915u> m27294e() {
        return m27292h();
    }
}
