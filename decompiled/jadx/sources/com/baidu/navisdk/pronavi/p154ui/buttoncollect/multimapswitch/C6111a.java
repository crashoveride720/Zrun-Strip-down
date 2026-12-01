package com.baidu.navisdk.pronavi.p154ui.buttoncollect.multimapswitch;

import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.RGMultiMapStateService;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5850a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6067c;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.C20237s;
import p739xn.InterfaceC20227i;
import p765yn.C20796n;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.multimapswitch.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6111a extends C5429d {

    /* JADX INFO: renamed from: b */
    private final ArrayList<C6083a> f28580b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f28581c;

    /* JADX INFO: renamed from: d */
    private EnumC5850a f28582d;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.multimapswitch.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4749c<ArrayList<C6083a>>> {

        /* JADX INFO: renamed from: a */
        public static final b f28583a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<ArrayList<C6083a>> invoke() {
            return new C4749c<>();
        }
    }

    static {
        new a(null);
    }

    public C6111a() {
        ArrayList<C6083a> arrayList = new ArrayList<>(3);
        this.f28580b = arrayList;
        this.f28581c = C20228j.m95603a(b.f28583a);
        this.f28582d = EnumC5850a.INVALID;
        C6083a c6083a = new C6083a("");
        m29815a(c6083a, EnumC5850a.D3, this.f28582d);
        arrayList.add(c6083a);
        C6083a c6083a2 = new C6083a("");
        m29815a(c6083a2, EnumC5850a.D2, this.f28582d);
        arrayList.add(c6083a2);
        RGMultiMapStateService.C5842a c5842a = RGMultiMapStateService.f27926y;
        C5978b c5978bM25963a = m25963a();
        if (c5842a.m28514a(c5978bM25963a != null ? c5978bM25963a.mo20781e() : null)) {
            C6083a c6083a3 = new C6083a("");
            m29815a(c6083a3, EnumC5850a.SPLIT, this.f28582d);
            arrayList.add(c6083a3);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m29815a(C6083a c6083a, EnumC5850a enumC5850a, EnumC5850a enumC5850a2) {
        C20237s<Integer, CharSequence[], Integer> c20237sM29553a = C6067c.f28465b.m29553a(enumC5850a, enumC5850a2);
        c6083a.m29593b(enumC5850a.toString());
        c6083a.m29592b(c20237sM29553a.m95625d().intValue());
        c6083a.m29597c(c20237sM29553a.m95626e()[0].toString());
        c6083a.m29589a(C20796n.m97695k0(c20237sM29553a.m95626e()));
        c6083a.m29601e(c20237sM29553a.m95627f().intValue());
    }

    /* JADX INFO: renamed from: b */
    private final void m29817b(EnumC5850a enumC5850a) {
        for (C6083a c6083a : this.f28580b) {
            m29815a(c6083a, EnumC5850a.valueOf(c6083a.m29605i()), enumC5850a);
        }
        m29819e().setValue(this.f28580b);
    }

    /* JADX INFO: renamed from: e */
    private final C4749c<ArrayList<C6083a>> m29819e() {
        return (C4749c) this.f28581c.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1063x<ArrayList<C6083a>> m29821d() {
        return m29819e();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.multimapswitch.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        C5474o c5474o;
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || (c5474o = (C5474o) c5978bM25963a.m25968b(C5474o.class)) == null) {
            return;
        }
        m29819e().addSource(c5474o.m26559c(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.multimapswitch.d
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6111a.m29816a(this.f28588a, (C5474o.b) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m29820a(EnumC5850a enumC5850a) {
        enumC5850a.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBtnCollectMultiMapSwitchVM", "onChangeCurMultiMapState: " + enumC5850a);
        }
        m29817b(enumC5850a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29816a(C6111a c6111a, C5474o.b bVar) {
        c6111a.getClass();
        c6111a.f28582d = bVar.m26572c();
        c6111a.m29820a(bVar.m26572c());
    }
}
