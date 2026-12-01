package com.baidu.navisdk.pronavi.data.model;

import androidx.lifecycle.AbstractC1063x;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.p159ui.routeguide.model.C6931c0;
import com.baidu.navisdk.p159ui.routeguide.model.C6937h;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5464g extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26664a = C20228j.m95603a(b.f26668a);

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26665b = C20228j.m95603a(c.f26669a);

    /* JADX INFO: renamed from: c */
    private final C6937h f26666c = new C6937h();

    /* JADX INFO: renamed from: d */
    private final C6931c0 f26667d = new C6931c0();

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.g$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<C6937h>> {

        /* JADX INFO: renamed from: a */
        public static final b f26668a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<C6937h> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.g$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4750d<C6931c0>> {

        /* JADX INFO: renamed from: a */
        public static final c f26669a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<C6931c0> invoke() {
            return new C4750d<>();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: i */
    private final C4750d<C6937h> m26445i() {
        return (C4750d) this.f26664a.getValue();
    }

    /* JADX INFO: renamed from: j */
    private final C4750d<C6931c0> m26446j() {
        return (C4750d) this.f26665b.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m26447a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEtaM", "updateClosetViaRemainTrafficLights viaCount: " + i10 + ",old: " + this.f26667d.f33570c);
        }
        C6931c0 c6931c0 = this.f26667d;
        if (i10 != c6931c0.f33570c) {
            c6931c0.f33570c = i10;
            m25961a(m26446j(), this.f26667d);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m26450b(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEtaM", "updateDestinationRemainLights desCount: " + i10 + ",old: " + this.f26666c.f33643c);
        }
        C6937h c6937h = this.f26666c;
        if (i10 != c6937h.f33643c) {
            c6937h.f33643c = i10;
            m25961a(m26445i(), this.f26666c);
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC1063x<C6937h> m26452c() {
        return m26445i();
    }

    /* JADX INFO: renamed from: d */
    public final C6937h m26453d() {
        return this.f26666c;
    }

    /* JADX INFO: renamed from: e */
    public final void m26454e() {
        m26456g();
        m26455f();
    }

    /* JADX INFO: renamed from: f */
    public final void m26455f() {
        boolean zM36461a = this.f26667d.m36461a();
        C6931c0 c6931c0 = this.f26667d;
        if (!zM36461a) {
            c6931c0.m36462b();
        } else {
            c6931c0.m36462b();
            m25961a(m26446j(), this.f26667d);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m26456g() {
        this.f26666c.m36539b();
        m25961a(m26445i(), this.f26666c);
    }

    /* JADX INFO: renamed from: h */
    public final void m26457h() {
        m26450b(0);
        m26447a(0);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.g$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26448a(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEtaM", "updateClosetViaRemainDistTime remainDistance: " + i10 + ", remainTime: " + i11);
        }
        C6931c0 c6931c0 = this.f26667d;
        c6931c0.f33568a = i10;
        c6931c0.f33569b = i11;
        m25961a(m26446j(), this.f26667d);
    }

    /* JADX INFO: renamed from: b */
    public final void m26451b(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEtaM", "updateDestinationRemainDistTime remainDistance: " + i10 + ", remainTime: " + i11);
        }
        this.f26666c.m36538a(i10, i11);
        m25961a(m26445i(), this.f26666c);
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC1063x<C6931c0> m26449b() {
        return m26446j();
    }
}
