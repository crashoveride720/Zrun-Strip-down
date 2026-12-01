package com.baidu.navisdk.pronavi.carlogooffset;

import com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.carlogooffset.p137i.InterfaceC5433a;
import com.baidu.navisdk.pronavi.carlogooffset.p137i.InterfaceC5434b;
import com.baidu.navisdk.pronavi.carlogooffset.strategy.C5436b;
import com.baidu.navisdk.pronavi.carlogooffset.strategy.C5437c;
import com.baidu.navisdk.pronavi.carlogooffset.strategy.C5438d;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.HashMap;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.carlogooffset.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5432a implements InterfaceC5434b, InterfaceC5233a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26492a = C20228j.m95604b(EnumC20229k.NONE, b.f26493a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.carlogooffset.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<HashMap<Integer, InterfaceC5433a>> {

        /* JADX INFO: renamed from: a */
        public static final b f26493a = new b();

        public b() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final HashMap<Integer, InterfaceC5433a> invoke() {
            return new HashMap<>(8, 1.0f);
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: b */
    private final InterfaceC5433a m26222b() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCarLogoOffsetStrategyController", "getARNaviStrategy");
        }
        InterfaceC5433a interfaceC5433a = m26224d().get(1);
        if (interfaceC5433a != null) {
            return interfaceC5433a;
        }
        C5436b c5436b = new C5436b();
        m26224d().put(1, c5436b);
        return c5436b;
    }

    /* JADX INFO: renamed from: c */
    private final InterfaceC5433a m26223c() {
        InterfaceC5433a interfaceC5433a = m26224d().get(3);
        if (interfaceC5433a != null) {
            return interfaceC5433a;
        }
        C5437c c5437c = new C5437c();
        m26224d().put(3, c5437c);
        return c5437c;
    }

    /* JADX INFO: renamed from: d */
    private final HashMap<Integer, InterfaceC5433a> m26224d() {
        return (HashMap) this.f26492a.getValue();
    }

    /* JADX INFO: renamed from: e */
    private final InterfaceC5433a m26225e() {
        InterfaceC5433a interfaceC5433a = m26224d().get(4);
        if (interfaceC5433a != null) {
            return interfaceC5433a;
        }
        C5438d c5438d = new C5438d();
        m26224d().put(4, c5438d);
        return c5438d;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC5433a m26227a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCarLogoOffsetStrategyController", "getCarLogoOffsetStrategy:" + i10);
        }
        if (i10 == 1) {
            return m26222b();
        }
        if (i10 == 3) {
            return m26223c();
        }
        if (i10 != 4) {
            return null;
        }
        return m26225e();
    }

    @Override // com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a
    public void release() {
        m26224d().clear();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.carlogooffset.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pronavi.carlogooffset.p137i.InterfaceC5434b
    /* JADX INFO: renamed from: a */
    public InterfaceC5433a mo26226a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCarLogoOffsetStrategyController", "getCarLogoOffsetStrategy");
        }
        return m26227a(C7050b.m37609q() ? 1 : 0);
    }
}
