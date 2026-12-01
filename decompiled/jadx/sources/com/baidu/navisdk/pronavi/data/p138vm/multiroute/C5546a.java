package com.baidu.navisdk.pronavi.data.p138vm.multiroute;

import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5475p;
import com.baidu.navisdk.pronavi.data.model.multiroute.C5471a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5546a extends C5429d {

    /* JADX INFO: renamed from: h */
    private int f27014h;

    /* JADX INFO: renamed from: i */
    private boolean f27015i;

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f27008b = C20228j.m95603a(d.f27021a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f27009c = C20228j.m95603a(c.f27020a);

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f27010d = C20228j.m95603a(f.f27023a);

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f27011e = C20228j.m95603a(e.f27022a);

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f27012f = C20228j.m95603a(b.f27019a);

    /* JADX INFO: renamed from: g */
    private String f27013g = "";

    /* JADX INFO: renamed from: j */
    private final i f27016j = new i("BNWorkerCentershowPreferContent");

    /* JADX INFO: renamed from: k */
    private final g f27017k = new g("BNWorkerCentershowNormalContent");

    /* JADX INFO: renamed from: l */
    private final h f27018l = new h("BNWorkerCentershowNumRunnable");

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4749c<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final b f27019a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Boolean> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.a$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4749c<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final c f27020a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Boolean> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.a$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4749c<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final d f27021a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Integer> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.a$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C4749c<String>> {

        /* JADX INFO: renamed from: a */
        public static final e f27022a = new e();

        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<String> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.a$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<C4749c<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final f f27023a = new f();

        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<Integer> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.a$g */
    public static final class g extends AbstractRunnableC7425b {
        public g(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C5546a.m27014a(C5546a.this, "", 0, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.a$h */
    public static final class h extends AbstractRunnableC7425b {
        public h(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C5546a.this.f27015i = true;
            C5546a c5546a = C5546a.this;
            c5546a.m27033a(c5546a.f27013g, C5546a.this.f27014h);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.a$i */
    public static final class i extends AbstractRunnableC7425b {
        public i(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            if (C5546a.this.f27013g == null || C5546a.this.f27013g.length() <= 0) {
                return;
            }
            C5546a c5546a = C5546a.this;
            c5546a.m27033a(c5546a.f27013g, C5546a.this.f27014h);
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m27019c(C5546a c5546a, Integer num) {
        c5546a.getClass();
        num.getClass();
        c5546a.f27014h = num.intValue();
        if (num.intValue() > 0) {
            c5546a.f27015i = true;
        }
        c5546a.m27033a(c5546a.f27013g, c5546a.f27014h);
    }

    /* JADX INFO: renamed from: j */
    private final void m27026j() {
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null) {
            C5471a c5471a = (C5471a) c5978bM25963a.m25968b(C5471a.class);
            if (c5471a != null) {
                m27029m().addSource(c5471a.m26533f(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.multiroute.d
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5546a.m27012a(this.f27057a, (Integer) obj);
                    }
                });
                m27028l().addSource(c5471a.m26528b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.multiroute.e
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5546a.m27011a(this.f27058a, (Boolean) obj);
                    }
                });
                m27031o().addSource(c5471a.m26531d(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.multiroute.f
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5546a.m27018b(this.f27059a, (Integer) obj);
                    }
                });
                m27030n().addSource(c5471a.m26530c(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.multiroute.g
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5546a.m27013a(this.f27060a, (String) obj);
                    }
                });
                m27030n().addSource(c5471a.m26532e(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.multiroute.h
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5546a.m27019c(this.f27061a, (Integer) obj);
                    }
                });
            }
            C5475p c5475p = (C5475p) c5978bM25963a.m25968b(C5475p.class);
            if (c5475p != null) {
                m27027k().addSource(c5475p.m26575b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.multiroute.i
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5546a.m27017b(this.f27062a, (Boolean) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private final C4749c<Boolean> m27027k() {
        return (C4749c) this.f27012f.getValue();
    }

    /* JADX INFO: renamed from: l */
    private final C4749c<Boolean> m27028l() {
        return (C4749c) this.f27009c.getValue();
    }

    /* JADX INFO: renamed from: m */
    private final C4749c<Integer> m27029m() {
        return (C4749c) this.f27008b.getValue();
    }

    /* JADX INFO: renamed from: n */
    private final C4749c<String> m27030n() {
        return (C4749c) this.f27011e.getValue();
    }

    /* JADX INFO: renamed from: o */
    private final C4749c<Integer> m27031o() {
        return (C4749c) this.f27010d.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m27033a(String str, int i10) {
        str.getClass();
        if (this.f27015i) {
            m27030n().setValue(String.valueOf(i10));
            this.f27015i = false;
        } else if (!C15526s.m79938b(m27030n().getValue(), str)) {
            m27030n().setValue(str);
        }
        if (m27042i()) {
            return;
        }
        C7424a.m39130a(this.f27017k);
        C7424a.m39130a(this.f27016j);
        C7424a.m39130a(this.f27018l);
        Boolean value = m27028l().getValue();
        Boolean bool = Boolean.TRUE;
        if (!C15526s.m79938b(value, bool)) {
            if (C15526s.m79938b(m27030n().getValue(), "")) {
                return;
            }
            C7424a.m39133a((AbstractRunnableC7425b) this.f27017k, 10001, 5000L);
        } else if (C15526s.m79938b(m27028l().getValue(), bool)) {
            if (C15526s.m79938b(m27030n().getValue(), String.valueOf(i10))) {
                C7424a.m39133a((AbstractRunnableC7425b) this.f27016j, 10001, 10000L);
            } else {
                C7424a.m39133a((AbstractRunnableC7425b) this.f27018l, 10001, 10000L);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m27035b(int i10) {
        Integer value = m27031o().getValue();
        if (value != null && value.intValue() == i10) {
            return;
        }
        m27031o().setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: d */
    public final C4749c<Boolean> m27037d() {
        return m27027k();
    }

    /* JADX INFO: renamed from: e */
    public final C4749c<Boolean> m27038e() {
        return m27028l();
    }

    /* JADX INFO: renamed from: f */
    public final String m27039f() {
        String value = m27030n().getValue();
        return value == null ? "" : value;
    }

    /* JADX INFO: renamed from: g */
    public final C4749c<String> m27040g() {
        return m27030n();
    }

    /* JADX INFO: renamed from: h */
    public final C4749c<Integer> m27041h() {
        return m27029m();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m27042i() {
        Integer value = m27029m().getValue();
        boolean z10 = value != null && value.intValue() == 1;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGICarMultiRouteStateVM", "isSearchState = " + z10);
        }
        Integer value2 = m27029m().getValue();
        return value2 != null && value2.intValue() == 1;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.multiroute.a$a */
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
        super.mo25966b();
        m27026j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m27018b(C5546a c5546a, Integer num) {
        c5546a.getClass();
        num.getClass();
        c5546a.m27035b(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m27017b(C5546a c5546a, Boolean bool) {
        c5546a.getClass();
        bool.getClass();
        c5546a.m27034a(bool.booleanValue());
    }

    /* JADX INFO: renamed from: b */
    public final void m27036b(boolean z10) {
        if (C15526s.m79938b(Boolean.valueOf(z10), m27028l().getValue())) {
            return;
        }
        m27028l().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27012a(C5546a c5546a, Integer num) {
        c5546a.getClass();
        num.getClass();
        c5546a.m27032a(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27011a(C5546a c5546a, Boolean bool) {
        c5546a.getClass();
        bool.getClass();
        c5546a.m27036b(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27013a(C5546a c5546a, String str) {
        c5546a.getClass();
        if (!C15526s.m79938b(str, "全览") && !C15526s.m79938b(str, "探测路线")) {
            str.getClass();
            c5546a.f27013g = str;
        } else {
            c5546a.f27013g = "";
            c5546a.m27033a("", 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m27032a(int i10) {
        Integer value = m27029m().getValue();
        if (value != null && value.intValue() == i10) {
            return;
        }
        m27029m().setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m27014a(C5546a c5546a, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        c5546a.m27033a(str, i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m27034a(boolean z10) {
        if (C15526s.m79938b(Boolean.valueOf(z10), m27027k().getValue())) {
            return;
        }
        m27027k().setValue(Boolean.valueOf(z10));
    }
}
