package com.baidu.navisdk.pronavi.data.p138vm;

import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5460c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.yellowtipdata.model.data.C7495d;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5494c extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26846b = C20228j.m95603a(c.f26855a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26847c = C20228j.m95603a(h.f26860a);

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f26848d = C20228j.m95603a(f.f26858a);

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f26849e = C20228j.m95603a(new e());

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f26850f = C20228j.m95603a(new d());

    /* JADX INFO: renamed from: g */
    private final InterfaceC20227i f26851g = C20228j.m95603a(new g());

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.c$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C1065y<a>> {

        /* JADX INFO: renamed from: a */
        public static final c f26855a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1065y<a> invoke() {
            return new C1065y<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.c$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            C5460c c5460c;
            C5978b c5978bM26727a = C5494c.m26727a(C5494c.this);
            if (c5978bM26727a == null || (c5460c = (C5460c) c5978bM26727a.m25968b(C5460c.class)) == null) {
                return null;
            }
            return c5460c.m26409g();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.c$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {
        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            C5460c c5460c;
            C5978b c5978bM26727a = C5494c.m26727a(C5494c.this);
            if (c5978bM26727a == null || (c5460c = (C5460c) c5978bM26727a.m25968b(C5460c.class)) == null) {
                return null;
            }
            return c5460c.m26410h();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.c$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<C1065y<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final f f26858a = new f();

        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1065y<Boolean> invoke() {
            return new C1065y<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.c$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {
        public g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            C5460c c5460c;
            C5978b c5978bM26727a = C5494c.m26727a(C5494c.this);
            if (c5978bM26727a == null || (c5460c = (C5460c) c5978bM26727a.m25968b(C5460c.class)) == null) {
                return null;
            }
            return c5460c.m26407e();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.c$h */
    public static final class h extends AbstractC15528u implements InterfaceC16556a<C1065y<C7495d>> {

        /* JADX INFO: renamed from: a */
        public static final h f26860a = new h();

        public h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1065y<C7495d> invoke() {
            return new C1065y<>();
        }
    }

    static {
        new b(null);
    }

    /* JADX INFO: renamed from: a */
    private final void m26728a(C5460c.b bVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCommonVM", "handleBlueToothTip: " + bVar);
        }
        a value = m26735j().getValue();
        if (value == null) {
            value = new a(false, 0, null);
        }
        if (bVar == null) {
            value.m26748a(false);
        } else {
            value.m26748a(bVar.m26415b());
            value.m26746a(bVar.m26412a());
            if (value.m26750c() && value.m26749b() == 1) {
                value.m26747a("途径隧道，建议开启蓝牙体验增强定位");
            }
        }
        m26735j().setValue(value);
    }

    /* JADX INFO: renamed from: j */
    private final C1065y<a> m26735j() {
        return (C1065y) this.f26846b.getValue();
    }

    /* JADX INFO: renamed from: k */
    private final C1065y<Boolean> m26736k() {
        return (C1065y) this.f26848d.getValue();
    }

    /* JADX INFO: renamed from: l */
    private final C1065y<C7495d> m26737l() {
        return (C1065y) this.f26847c.getValue();
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        C5460c c5460c;
        C4750d<C7495d> c4750dM26408f;
        C5460c c5460c2;
        C4750d<C5460c.b> c4750dM26404b;
        super.mo25966b();
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null && (c5460c2 = (C5460c) c5978bM25963a.m25968b(C5460c.class)) != null && (c4750dM26404b = c5460c2.m26404b()) != null) {
            m26735j().addSource(c4750dM26404b, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.h0
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C5494c.m26729a(this.f26947a, (C5460c.b) obj);
                }
            });
        }
        C5978b c5978bM25963a2 = m25963a();
        if (c5978bM25963a2 != null && (c5460c = (C5460c) c5978bM25963a2.m25968b(C5460c.class)) != null && (c4750dM26408f = c5460c.m26408f()) != null) {
            m26737l().addSource(c4750dM26408f, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.i0
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C5494c.m26730a(this.f26967a, (C7495d) obj);
                }
            });
        }
        m26737l().addSource(m26736k(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.j0
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5494c.m26731a(this.f26971a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1063x<a> m26739d() {
        return m26735j();
    }

    /* JADX INFO: renamed from: e */
    public final C4750d<Integer> m26740e() {
        return (C4750d) this.f26851g.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC1063x<C7495d> m26741f() {
        return m26737l();
    }

    /* JADX INFO: renamed from: g */
    public final C4750d<Boolean> m26742g() {
        return (C4750d) this.f26850f.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final C4750d<Boolean> m26743h() {
        return (C4750d) this.f26849e.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final void m26744i() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCommonVM", "resetYellowTipData");
        }
        m26737l().setValue(null);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private boolean f26852a;

        /* JADX INFO: renamed from: b */
        private int f26853b;

        /* JADX INFO: renamed from: c */
        private String f26854c;

        public a(boolean z10, int i10, String str) {
            this.f26852a = z10;
            this.f26853b = i10;
            this.f26854c = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m26745a() {
            return this.f26854c;
        }

        /* JADX INFO: renamed from: b */
        public final int m26749b() {
            return this.f26853b;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m26750c() {
            return this.f26852a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f26852a == aVar.f26852a && this.f26853b == aVar.f26853b && C15526s.m79938b(this.f26854c, aVar.f26854c);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        public int hashCode() {
            boolean z10 = this.f26852a;
            ?? r10 = z10;
            if (z10) {
                r10 = 1;
            }
            int iHashCode = ((r10 * 31) + Integer.hashCode(this.f26853b)) * 31;
            String str = this.f26854c;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "BlueToothTipShowM(isShow=" + this.f26852a + ", type=" + this.f26853b + ", showTip=" + this.f26854c + ')';
        }

        /* JADX INFO: renamed from: a */
        public final void m26748a(boolean z10) {
            this.f26852a = z10;
        }

        /* JADX INFO: renamed from: a */
        public final void m26747a(String str) {
            this.f26854c = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m26746a(int i10) {
            this.f26853b = i10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.c$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26729a(C5494c c5494c, C5460c.b bVar) {
        c5494c.getClass();
        c5494c.m26728a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26730a(C5494c c5494c, C7495d c7495d) {
        c5494c.getClass();
        c5494c.m26737l().setValue(c7495d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26731a(C5494c c5494c, Boolean bool) {
        c5494c.getClass();
        bool.getClass();
        if (bool.booleanValue()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGCommonVM", "手车互联操作型面板隐藏，检查是否需要显示poi状态黄条面板");
            }
            if (c5494c.m26737l().getValue() != null) {
                c5494c.m26737l().postValue(c5494c.m26737l().getValue());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C5978b m26727a(C5494c c5494c) {
        return c5494c.m25963a();
    }

    /* JADX INFO: renamed from: a */
    public final void m26738a(boolean z10) {
        m26736k().setValue(Boolean.valueOf(z10));
    }
}
