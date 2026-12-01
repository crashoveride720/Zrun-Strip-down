package com.baidu.navisdk.pronavi.data.p138vm.routeguide;

import androidx.lifecycle.AbstractC1063x;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5584c extends C5583b {

    /* JADX INFO: renamed from: g */
    private final InterfaceC20227i f27128g = C20228j.m95603a(d.f27132a);

    /* JADX INFO: renamed from: h */
    private final InterfaceC20227i f27129h;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.c$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final b f27130a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>(Integer.valueOf(JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_land_height) + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_l_shadow_top)));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.c$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4749c<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final c f27131a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Boolean> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.c$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4749c<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final d f27132a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Boolean> invoke() {
            return new C4749c<>();
        }
    }

    static {
        new a(null);
    }

    public C5584c() {
        C20228j.m95603a(c.f27131a);
        this.f27129h = C20228j.m95603a(b.f27130a);
        JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_guide_panel_icar_bottom_container_height);
    }

    /* JADX INFO: renamed from: h */
    private final C4750d<Integer> m27200h() {
        return (C4750d) this.f27129h.getValue();
    }

    /* JADX INFO: renamed from: i */
    private final C4749c<Boolean> m27201i() {
        return (C4749c) this.f27128g.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m27202a(int i10) {
        Integer value = m27200h().getValue();
        if (value != null && i10 == value.intValue()) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelICarViewVM", "updateGuidePanelTotalHeight: " + i10);
        }
        m27200h().setValue(Integer.valueOf(i10));
    }

    @Override // com.baidu.navisdk.pronavi.data.p138vm.routeguide.C5583b
    /* JADX INFO: renamed from: e */
    public int mo27199e() {
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC1063x<Integer> m27204f() {
        return m27200h();
    }

    /* JADX INFO: renamed from: g */
    public final C4749c<Boolean> m27205g() {
        return m27201i();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.routeguide.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27203a(boolean z10) {
        if (C15526s.m79938b(m27201i().getValue(), Boolean.valueOf(z10))) {
            return;
        }
        m27201i().setValue(Boolean.valueOf(z10));
    }
}
