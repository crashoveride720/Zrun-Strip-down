package com.baidu.navisdk.pronavi.p154ui.buttoncollect.naviplay;

import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5484y;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6068d;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.pronavi.style.AbstractC5950c;
import com.baidu.navisdk.pronavi.style.AbstractC5951d;
import com.baidu.navisdk.pronavi.style.C5952e;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.C20237s;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.naviplay.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6117a extends C5429d {

    /* JADX INFO: renamed from: b */
    private final ArrayList<C6083a> f28595b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f28596c;

    /* JADX INFO: renamed from: d */
    private int f28597d;

    /* JADX INFO: renamed from: e */
    private InterfaceC5953a f28598e;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.naviplay.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4749c<ArrayList<C6083a>>> {

        /* JADX INFO: renamed from: a */
        public static final b f28599a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<ArrayList<C6083a>> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.naviplay.a$c */
    public static final class c extends AbstractC5950c {
        public c(Integer[] numArr) {
            super(numArr);
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: a */
        public String mo24560a() {
            return "FixedBtnCollectNaviPlayKey";
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: b */
        public void mo24561b(String str) {
            C6117a c6117a = C6117a.this;
            c6117a.m29841b(c6117a.f28597d);
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: c */
        public void mo24562c() {
        }

        @Override // com.baidu.navisdk.pronavi.style.AbstractC5950c
        /* JADX INFO: renamed from: f */
        public boolean mo29001f(String str, HashMap<String, ? super AbstractC5951d> map) {
            map.getClass();
            C6117a c6117a = C6117a.this;
            c6117a.m29840a(map, c6117a.f28597d, this);
            return true;
        }
    }

    static {
        new a(null);
    }

    public C6117a() {
        ArrayList<C6083a> arrayList = new ArrayList<>(3);
        this.f28595b = arrayList;
        this.f28596c = C20228j.m95603a(b.f28599a);
        this.f28597d = -1;
        C6083a c6083a = new C6083a("");
        m29836a(c6083a, 0, this.f28597d);
        arrayList.add(c6083a);
        C6083a c6083a2 = new C6083a("");
        m29836a(c6083a2, 3, this.f28597d);
        arrayList.add(c6083a2);
        C6083a c6083a3 = new C6083a("");
        m29836a(c6083a3, 2, this.f28597d);
        arrayList.add(c6083a3);
        m29844f();
    }

    /* JADX INFO: renamed from: a */
    private final void m29836a(C6083a c6083a, int i10, int i11) {
        C20237s c20237sM29554a = C6068d.a.m29554a(C6068d.f28467b, i10, i11, false, 4, null);
        c6083a.m29593b(String.valueOf(i10));
        c6083a.m29592b(((Number) c20237sM29554a.m95625d()).intValue());
        String string = JarUtils.getResources().getString(((Number) c20237sM29554a.m95626e()).intValue());
        string.getClass();
        c6083a.m29597c(string);
        c6083a.m29601e(((Number) c20237sM29554a.m95627f()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m29841b(int i10) {
        for (C6083a c6083a : this.f28595b) {
            m29836a(c6083a, Integer.parseInt(c6083a.m29605i()), i10);
        }
        m29843e().setValue(this.f28595b);
    }

    /* JADX INFO: renamed from: e */
    private final C4749c<ArrayList<C6083a>> m29843e() {
        return (C4749c) this.f28596c.getValue();
    }

    /* JADX INFO: renamed from: f */
    private final void m29844f() {
        if (this.f28598e == null) {
            c cVar = new c(new Integer[0]);
            this.f28598e = cVar;
            C5952e.f28160a.m29024a("FixedBtnCollectNaviPlayKey", cVar);
        }
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1063x<ArrayList<C6083a>> m29845d() {
        return m29843e();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.naviplay.a$a */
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
        C5484y c5484y;
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || (c5484y = (C5484y) c5978bM25963a.m25968b(C5484y.class)) == null) {
            return;
        }
        m29843e().addSource(c5484y.m26681c(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.buttoncollect.naviplay.d
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6117a.m29838a(this.f28605a, (Integer) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29838a(C6117a c6117a, Integer num) {
        c6117a.getClass();
        num.getClass();
        c6117a.f28597d = num.intValue();
        c6117a.m29835a(num.intValue());
    }

    /* JADX INFO: renamed from: a */
    private final void m29835a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGBtnCollectNaviPlayVM", "onChangeCurVoiceMode: " + i10);
        }
        InterfaceC5953a interfaceC5953a = this.f28598e;
        if (interfaceC5953a != null) {
            interfaceC5953a.mo28984a("FixedBtnCollectNaviPlayKey");
        } else {
            m29841b(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    private final String m29834a(int i10, int i11) {
        if (i11 == 2) {
            return i10 == i11 ? "VoiceModePanelQuietOn" : "VoiceModePanelQuietOff";
        }
        if (i11 != 3) {
            return i10 == i11 ? "VoiceModePanelPlayOn" : "VoiceModePanelPlayOff";
        }
        return i10 == i11 ? "VoiceModePanelWarnOn" : "VoiceModePanelWarnOff";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m29840a(HashMap<String, ? super AbstractC5951d> map, int i10, AbstractC5950c abstractC5950c) {
        for (C6083a c6083a : this.f28595b) {
            AbstractC5951d.a aVarM28999e = abstractC5950c.m28999e(m29834a(i10, Integer.parseInt(c6083a.m29605i())), map);
            if (aVarM28999e != null) {
                c6083a.m29592b(aVarM28999e.m29004c());
                c6083a.m29601e(aVarM28999e.m29005d());
            }
        }
        m29843e().setValue(this.f28595b);
    }
}
