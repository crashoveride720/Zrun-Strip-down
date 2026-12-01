package com.baidu.navisdk.pronavi.data.p138vm;

import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.data.model.C5479t;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C5615x extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f27229b = C20228j.m95603a(new b());

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.x$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            C5479t c5479t;
            C4750d<Integer> c4750dM26645c;
            C5978b c5978bM27372a = C5615x.m27372a(C5615x.this);
            return (c5978bM27372a == null || (c5479t = (C5479t) c5978bM27372a.m25968b(C5479t.class)) == null || (c4750dM26645c = c5479t.m26645c()) == null) ? new C4750d<>() : c4750dM26645c;
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C5978b m27372a(C5615x c5615x) {
        return c5615x.m25963a();
    }

    /* JADX INFO: renamed from: d */
    public final C4750d<Integer> m27373d() {
        return (C4750d) this.f27229b.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final int m27374e() {
        C5474o c5474o;
        int mapMode = BNCommSettingManager.getInstance().getMapMode();
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null && (c5474o = (C5474o) c5978bM25963a.m25968b(C5474o.class)) != null && c5474o.m26561e()) {
            mapMode = 1;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsVM:", "getUserSettingMapModel: mapUserMode = " + mapMode);
        }
        return mapMode;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.x$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
