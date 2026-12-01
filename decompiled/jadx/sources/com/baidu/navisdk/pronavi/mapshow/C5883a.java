package com.baidu.navisdk.pronavi.mapshow;

import com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7008c;
import com.baidu.navisdk.p159ui.routeguide.p163ar.C6732a;
import com.baidu.navisdk.pronavi.mapshow.p148i.InterfaceC5884a;
import com.baidu.navisdk.pronavi.mapshow.p148i.InterfaceC5885b;
import com.baidu.navisdk.pronavi.mapshow.strategy.C5887b;
import com.baidu.navisdk.pronavi.mapshow.strategy.C5888c;
import com.baidu.navisdk.pronavi.mapshow.strategy.C5889d;
import com.baidu.navisdk.pronavi.mapshow.strategy.C5890e;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.HashMap;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.mapshow.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5883a implements InterfaceC5885b, InterfaceC5233a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f28025a = C20228j.m95604b(EnumC20229k.NONE, b.f28026a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.mapshow.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<HashMap<Integer, InterfaceC5884a>> {

        /* JADX INFO: renamed from: a */
        public static final b f28026a = new b();

        public b() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final HashMap<Integer, InterfaceC5884a> invoke() {
            return new HashMap<>(8, 1.0f);
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: b */
    private final InterfaceC5884a m28619b(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMapShowRectStrategyController", "getARNaviStrategy, " + i10 + ':' + i11);
        }
        InterfaceC5884a interfaceC5884a = m28618a().get(1);
        if (interfaceC5884a != null) {
            interfaceC5884a.mo28626a(i10, i11);
            return interfaceC5884a;
        }
        C5887b c5887b = new C5887b(i10, i11);
        m28618a().put(1, c5887b);
        return c5887b;
    }

    /* JADX INFO: renamed from: c */
    private final InterfaceC5884a m28620c(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMapShowRectStrategyController", "getParkRecListStrategy, " + i10 + ':' + i11);
        }
        InterfaceC5884a interfaceC5884a = m28618a().get(6);
        if (interfaceC5884a != null) {
            interfaceC5884a.mo28626a(i10, i11);
            return interfaceC5884a;
        }
        C5888c c5888c = new C5888c(i10, i11);
        m28618a().put(6, c5888c);
        return c5888c;
    }

    /* JADX INFO: renamed from: d */
    private final InterfaceC5884a m28621d(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMapShowRectStrategyController", "getNewEnergyChargeListStrategy, " + i10 + ':' + i11);
        }
        InterfaceC5884a interfaceC5884a = m28618a().get(2);
        if (interfaceC5884a != null) {
            interfaceC5884a.mo28626a(i10, i11);
            return interfaceC5884a;
        }
        C5889d c5889d = new C5889d(i10, i11);
        m28618a().put(2, c5889d);
        return c5889d;
    }

    /* JADX INFO: renamed from: e */
    private final InterfaceC5884a m28622e(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMapShowRectStrategyController", "getParkRecListStrategy, " + i10 + ':' + i11);
        }
        InterfaceC5884a interfaceC5884a = m28618a().get(5);
        if (interfaceC5884a != null) {
            interfaceC5884a.mo28626a(i10, i11);
            return interfaceC5884a;
        }
        C5890e c5890e = new C5890e(i10, i11);
        m28618a().put(5, c5890e);
        return c5890e;
    }

    @Override // com.baidu.navisdk.pronavi.mapshow.p148i.InterfaceC5885b
    /* JADX INFO: renamed from: a */
    public InterfaceC5884a mo28623a(int i10, int i11) {
        C6732a c6732aM37242a;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMapShowRectStrategyController", "getMapShowScreenRectStrategy" + i10 + ':' + i11);
        }
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        if (c7008cM34236m != null && (c6732aM37242a = c7008cM34236m.m37242a(false)) != null && c6732aM37242a.mo21337c()) {
            return m28619b(i10, i11);
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null && c5978bM34245v.mo28629Y()) {
            return m28621d(i10, i11);
        }
        if (c5978bM34245v != null && c5978bM34245v.m29113d0()) {
            return m28622e(i10, i11);
        }
        if (c5978bM34245v == null || !c5978bM34245v.m29103Z()) {
            return null;
        }
        return m28620c(i10, i11);
    }

    @Override // com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a
    public void release() {
        m28618a().clear();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.mapshow.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    private final HashMap<Integer, InterfaceC5884a> m28618a() {
        return (HashMap) this.f28025a.getValue();
    }
}
