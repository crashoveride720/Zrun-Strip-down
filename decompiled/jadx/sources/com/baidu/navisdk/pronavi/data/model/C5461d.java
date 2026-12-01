package com.baidu.navisdk.pronavi.data.model;

import androidx.lifecycle.AbstractC1063x;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pronavi.data.p138vm.roadname.C5580a;
import com.baidu.navisdk.pronavi.data.p138vm.roadname.C5581b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5461d extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26633a = C20228j.m95603a(c.f26640a);

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26634b = C20228j.m95603a(d.f26641a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26635c = C20228j.m95603a(e.f26642a);

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f26636d = C20228j.m95603a(g.f26644a);

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f26637e = C20228j.m95603a(f.f26643a);

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f26638f = C20228j.m95603a(b.f26639a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.d$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final b f26639a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>(100);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.d$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4750d<String>> {

        /* JADX INFO: renamed from: a */
        public static final c f26640a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<String> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.d$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final d f26641a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.d$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final e f26642a = new e();

        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.d$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<C4750d<C5580a>> {

        /* JADX INFO: renamed from: a */
        public static final f f26643a = new f();

        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<C5580a> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.d$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<C4750d<C5581b>> {

        /* JADX INFO: renamed from: a */
        public static final g f26644a = new g();

        public g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<C5581b> invoke() {
            return new C4750d<>();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: h */
    private final C4750d<Integer> m26416h() {
        return (C4750d) this.f26638f.getValue();
    }

    /* JADX INFO: renamed from: i */
    private final C4750d<String> m26417i() {
        return (C4750d) this.f26633a.getValue();
    }

    /* JADX INFO: renamed from: j */
    private final C4750d<Integer> m26418j() {
        return (C4750d) this.f26634b.getValue();
    }

    /* JADX INFO: renamed from: k */
    private final C4750d<C5580a> m26419k() {
        return (C4750d) this.f26637e.getValue();
    }

    /* JADX INFO: renamed from: l */
    private final C4750d<C5581b> m26420l() {
        return (C4750d) this.f26636d.getValue();
    }

    /* JADX INFO: renamed from: m */
    private final C4750d<Boolean> m26421m() {
        return (C4750d) this.f26635c.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m26424a(String str) {
        str.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurRoadNameM", "updateCurRoadName: " + str);
        }
        if (C15526s.m79938b(m26417i().getValue(), str)) {
            return;
        }
        m26417i().setValue(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m26428b(int i10) {
        Integer value = m26418j().getValue();
        if (value != null && value.intValue() == i10) {
            return;
        }
        m26418j().setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: c */
    public final C4750d<String> m26429c() {
        return m26417i();
    }

    /* JADX INFO: renamed from: d */
    public final C4750d<C5580a> m26430d() {
        return m26419k();
    }

    /* JADX INFO: renamed from: e */
    public final C4750d<C5581b> m26431e() {
        return m26420l();
    }

    /* JADX INFO: renamed from: f */
    public final C4750d<Integer> m26432f() {
        return m26418j();
    }

    /* JADX INFO: renamed from: g */
    public final C4750d<Boolean> m26433g() {
        return m26421m();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC1063x<Integer> m26427b() {
        return m26416h();
    }

    /* JADX INFO: renamed from: a */
    public final void m26423a(int i10, int i11) {
        m26420l().setValue(new C5581b(i10, i11));
    }

    /* JADX INFO: renamed from: a */
    public final void m26426a(boolean z10, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurRoadNameM", "updateCurRoadTunnel: " + z10);
        }
        m26419k().setValue(new C5580a(z10, i10));
    }

    /* JADX INFO: renamed from: a */
    public final void m26425a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurRoadNameM", "updateIsShowRoadName: " + z10);
        }
        m26421m().setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: a */
    public final void m26422a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurRoadNameM", "updateCurRoadGrade: " + i10);
        }
        m26416h().setValue(Integer.valueOf(i10));
    }
}
