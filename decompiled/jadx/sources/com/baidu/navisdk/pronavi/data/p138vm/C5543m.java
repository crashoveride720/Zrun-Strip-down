package com.baidu.navisdk.pronavi.data.p138vm;

import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.p159ui.routeguide.model.C6946q;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5473n;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5543m extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26996b = C20228j.m95603a(new b());

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26997c = C20228j.m95603a(new f());

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f26998d = C20228j.m95603a(new d());

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f26999e = C20228j.m95603a(new e());

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f27000f = C20228j.m95603a(new c());

    /* JADX INFO: renamed from: g */
    private C4749c<Boolean> f27001g = new C4749c<>();

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.m$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C5473n> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5473n invoke() {
            C5978b c5978bM26994a = C5543m.m26994a(C5543m.this);
            c5978bM26994a.getClass();
            C5403b c5403bM25968b = c5978bM26994a.m25968b((Class<C5403b>) C5473n.class);
            c5403bM25968b.getClass();
            return (C5473n) c5403bM25968b;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.m$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {
        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return C5543m.this.m26999n().m26544b();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.m$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4750d<ArrayList<Integer>>> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<ArrayList<Integer>> invoke() {
            return C5543m.this.m26999n().m26546c();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.m$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C4750d<ArrayList<Integer>>> {
        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<ArrayList<Integer>> invoke() {
            return C5543m.this.m26999n().m26547d();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.m$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<C4750d<C6946q>> {
        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<C6946q> invoke() {
            return C5543m.this.m26999n().m26550g();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26995a(C5543m c5543m, Boolean bool) {
        c5543m.getClass();
        if (C15526s.m79938b(c5543m.f27001g.getValue(), bool)) {
            return;
        }
        c5543m.f27001g.setValue(bool);
    }

    /* JADX INFO: renamed from: m */
    private final void m26998m() {
        this.f27001g.addSource(m26999n().m26549f(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.e1
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5543m.m26995a(this.f26929a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final C5473n m26999n() {
        return (C5473n) this.f26996b.getValue();
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        super.mo25966b();
        C4678c.m21147p().m21161k();
    }

    /* JADX INFO: renamed from: d */
    public final int m27001d() {
        return m26999n().m26548e();
    }

    /* JADX INFO: renamed from: e */
    public final C4750d<Boolean> m27002e() {
        return (C4750d) this.f27000f.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final C4750d<ArrayList<Integer>> m27003f() {
        return (C4750d) this.f26998d.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final C4750d<ArrayList<Integer>> m27004g() {
        return (C4750d) this.f26999e.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final C4749c<Boolean> m27005h() {
        return this.f27001g;
    }

    /* JADX INFO: renamed from: i */
    public final C4750d<C6946q> m27006i() {
        return (C4750d) this.f26997c.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m27007j() {
        return m26999n().m26551h();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m27008k() {
        if (!BNCommSettingManager.getInstance().isShowLaneLine()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (!enumC7268i.m38120d()) {
                return false;
            }
            enumC7268i.m38122e("RGLaneLineViewVM", "isLaneShow2D: not isShowLaneLine");
            return false;
        }
        if (BNSettingManager.isLaneLineEnable()) {
            return m26999n().m26551h();
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (!enumC7268i2.m38120d()) {
            return false;
        }
        enumC7268i2.m38122e("RGLaneLineViewVM", "isLaneShow2D: not isLaneLineEnable");
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m27009l() {
        return m26999n().m26551h();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.m$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo25965a(C5978b c5978b) {
        super.mo25965a(c5978b);
        m26998m();
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C5978b m26994a(C5543m c5543m) {
        return c5543m.m25963a();
    }
}
