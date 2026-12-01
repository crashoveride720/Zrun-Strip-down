package com.baidu.navisdk.pronavi.newenergy.logic.data.p150vm;

import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.model.datastruct.destrec.C4887c;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.model.datastruct.destrec.C4890f;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.p138vm.C5609v;
import com.baidu.navisdk.pronavi.newenergy.logic.data.C5893a;
import com.baidu.navisdk.pronavi.newenergy.logic.data.model.C5894a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;
import p765yn.C20802q;
import p765yn.C20803r;
import p765yn.C20804s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.logic.data.vm.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5895a extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f28040b = C20228j.m95603a(c.f28048a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f28041c = C20228j.m95603a(d.f28049a);

    /* JADX INFO: renamed from: d */
    private boolean f28042d;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.logic.data.vm.a$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4749c<b>> {

        /* JADX INFO: renamed from: a */
        public static final c f28048a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<b> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.logic.data.vm.a$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final d f28049a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final List<C4887c> m28650a(b bVar, String str, String str2) {
        String str3;
        String str4;
        int size;
        List<C4887c> listM28667b = bVar.m28667b();
        ArrayList arrayList = new ArrayList(C20804s.m97735v(listM28667b, 10));
        int i10 = 0;
        for (Object obj : listM28667b) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            C4887c c4887c = (C4887c) obj;
            if (i10 != 0 || 1 > (size = c4887c.m22268c().size()) || size >= 3) {
                str3 = str;
                str4 = str2;
            } else {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGChargeStationViewVM", "[appendGetOffTheHighwayTips] append data");
                }
                str3 = str;
                str4 = str2;
                c4887c.m22268c().add(new C4889e(27, str4, str3, null, 8, null));
            }
            arrayList.add(c4887c);
            i10 = i11;
            str2 = str4;
            str = str3;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private final void m28656b(C5893a c5893a) {
        C20221e0 c20221e0;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGChargeStationViewVM", "handleChargeStation: " + c5893a);
        }
        if (c5893a != null) {
            b value = m28660d().getValue();
            if (value == null) {
                value = new b();
            }
            value.m28663a(c5893a.m28643e());
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGChargeStationViewVM", "handleChargeStation panelType: " + value.m28669c() + ", isShowTeslaPanel:" + this.f28042d);
            }
            value.m28666a((value.m28669c() == -1 || this.f28042d) ? false : true);
            if (value.m28671e()) {
                value.m28664a(c5893a.m28644f());
                value.m28668b(m28649a(c5893a));
                value.m28665a(c5893a.m28630a());
                m28651a(c5893a, value);
                m28652a(value, c5893a.m28642d());
            }
            m28660d().setValue(value);
            c20221e0 = C20221e0.f100007a;
        } else {
            c20221e0 = null;
        }
        if (c20221e0 == null && m28660d().getValue() != null) {
            m28660d().setValue(null);
        }
        m28657c(c5893a != null ? c5893a.m28643e() : 0);
    }

    /* JADX INFO: renamed from: c */
    private final void m28657c(int i10) {
        Integer value = m28661e().getValue();
        if (value == null) {
            value = 0;
        }
        if (i10 != value.intValue()) {
            m28661e().setValue(Integer.valueOf(i10));
        }
    }

    /* JADX INFO: renamed from: d */
    public final C4749c<b> m28660d() {
        return (C4749c) this.f28040b.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final C4750d<Integer> m28661e() {
        return (C4750d) this.f28041c.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.logic.data.vm.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.logic.data.vm.a$b */
    public static final class b {

        /* JADX INFO: renamed from: b */
        private String f28044b;

        /* JADX INFO: renamed from: c */
        private int f28045c;

        /* JADX INFO: renamed from: a */
        private boolean f28043a = true;

        /* JADX INFO: renamed from: d */
        private List<C4887c> f28046d = C20803r.m97725l();

        /* JADX INFO: renamed from: e */
        private List<C4878b> f28047e = C20803r.m97725l();

        /* JADX INFO: renamed from: a */
        public final void m28665a(List<C4878b> list) {
            list.getClass();
            this.f28047e = list;
        }

        /* JADX INFO: renamed from: b */
        public final void m28668b(List<C4887c> list) {
            list.getClass();
            this.f28046d = list;
        }

        /* JADX INFO: renamed from: c */
        public final int m28669c() {
            return this.f28045c;
        }

        /* JADX INFO: renamed from: d */
        public final String m28670d() {
            return this.f28044b;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m28671e() {
            return this.f28043a;
        }

        public String toString() {
            return "RGChargeStationShowModel(boardDataList=" + this.f28046d + ", isShowPanel=" + this.f28043a + ", uid=" + this.f28044b + ", panelType=" + this.f28045c + ')';
        }

        /* JADX INFO: renamed from: a */
        public final void m28664a(String str) {
            this.f28044b = str;
        }

        /* JADX INFO: renamed from: b */
        public final List<C4887c> m28667b() {
            return this.f28046d;
        }

        /* JADX INFO: renamed from: a */
        public final void m28663a(int i10) {
            this.f28045c = i10;
        }

        /* JADX INFO: renamed from: a */
        public final List<C4878b> m28662a() {
            return this.f28047e;
        }

        /* JADX INFO: renamed from: a */
        public final void m28666a(boolean z10) {
            this.f28043a = z10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28654a(C5895a c5895a, C5978b c5978b, Boolean bool) {
        AbstractC1063x<C5893a> abstractC1063xM28647b;
        c5895a.getClass();
        c5978b.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGChargeStationViewVM", "isShowTeslaPanel: " + c5895a.f28042d + " -> " + bool);
        }
        if (C15526s.m79938b(bool, Boolean.valueOf(c5895a.f28042d))) {
            return;
        }
        bool.getClass();
        c5895a.f28042d = bool.booleanValue();
        C5894a c5894a = (C5894a) c5978b.m25968b(C5894a.class);
        c5895a.m28656b((c5894a == null || (abstractC1063xM28647b = c5894a.m28647b()) == null) ? null : abstractC1063xM28647b.getValue());
    }

    /* JADX INFO: renamed from: a */
    private final List<C4887c> m28649a(C5893a c5893a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGChargeStationViewVM", "[filterValidRectBoardData] origin rectBoardDataList = " + c5893a.m28636b());
        }
        List<C4887c> listM28636b = c5893a.m28636b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM28636b) {
            if (!((C4887c) obj).m22268c().isEmpty()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private final void m28652a(b bVar, int i10) {
        if (bVar.m28667b().isEmpty()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGChargeStationViewVM", "[handleDestRecBoardInfo] destRecBoardDataList is empty.");
            }
            bVar.m28668b(m28655b(i10));
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m28651a(C5893a c5893a, b bVar) {
        if (bVar.m28669c() != 1 || c5893a.m28640c() <= 0) {
            return;
        }
        String strM28648a = m28648a(c5893a.m28640c());
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGChargeStationViewVM", "handleDistanceInfo: " + c5893a.m28640c() + ", " + strM28648a);
        }
        String str = c5893a.m28645g() ? "出高速" : "后到达";
        if (strM28648a == null) {
            strM28648a = "";
        }
        bVar.m28668b(m28650a(bVar, strM28648a, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28653a(C5895a c5895a, C5893a c5893a) {
        c5895a.getClass();
        c5895a.m28656b(c5893a);
    }

    /* JADX INFO: renamed from: a */
    private final String m28648a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGChargeStationViewVM", "calcDistanceContent: " + i10);
        }
        if (i10 <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        C7283p0.m38218a(i10, C7283p0.a.EN, stringBuffer);
        return stringBuffer.toString();
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        super.mo25966b();
        final C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null) {
            C5894a c5894a = (C5894a) c5978bM25963a.m25968b(C5894a.class);
            if (c5894a != null) {
                m28660d().addSource(c5894a.m28647b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.newenergy.logic.data.vm.b
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5895a.m28653a(this.f28050a, (C5893a) obj);
                    }
                });
            }
            C5609v c5609v = (C5609v) c5978bM25963a.mo25969c(C5609v.class);
            if (c5609v != null) {
                m28660d().addSource(c5609v.m27347i(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.newenergy.logic.data.vm.c
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5895a.m28654a(this.f28051a, c5978bM25963a, (Boolean) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private final List<C4887c> m28655b(int i10) {
        String str = IBNRouteResultManager.NearbySearchKeyword.Charging_Station;
        if (i10 > 0) {
            if (i10 <= 99) {
                str = IBNRouteResultManager.NearbySearchKeyword.Charging_Station + i10;
            } else {
                str = "充电站99+";
            }
        }
        C4887c c4887c = new C4887c();
        c4887c.m22263a(2);
        c4887c.m22268c().add(new C4889e(101, str, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, new C4890f(3, "jump_dest_rec_list")));
        return C20802q.m97718e(c4887c);
    }
}
