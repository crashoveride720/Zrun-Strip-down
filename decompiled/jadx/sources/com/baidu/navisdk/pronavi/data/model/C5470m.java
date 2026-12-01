package com.baidu.navisdk.pronavi.data.model;

import androidx.lifecycle.AbstractC1063x;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pronavi.data.C5441c;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5470m extends C5403b {

    /* JADX INFO: renamed from: a */
    private final C5441c f26710a = new C5441c();

    /* JADX INFO: renamed from: b */
    private final C4750d<C5441c> f26711b = new C4750d<>();

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26712c = C20228j.m95603a(b.f26713a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.m$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final b f26713a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return new C4750d<>();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: f */
    private final C4750d<Boolean> m26512f() {
        return (C4750d) this.f26712c.getValue();
    }

    /* JADX INFO: renamed from: g */
    private final void m26513g() {
        boolean zM26256e = this.f26710a.m26256e();
        Boolean value = m26512f().getValue();
        if (value == null) {
            value = Boolean.FALSE;
        }
        boolean zBooleanValue = value.booleanValue();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIntervalSpeedVM", "onChangeIntervalData: " + zBooleanValue + " -> " + zM26256e);
        }
        m26512f().setValue(Boolean.valueOf(zM26256e));
    }

    /* JADX INFO: renamed from: a */
    public final void m26515a(int i10, int i11, int i12) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIntervalSpeedVM", "onShowIntervalSpeed: " + i10 + ',' + i11 + ',' + i12);
        }
        this.f26710a.m26250b(i10);
        this.f26710a.m26254d(i11);
        this.f26710a.m26252c(i11);
        this.f26710a.m26248a(i12);
        this.f26710a.m26255e(i12);
        m26513g();
        m25961a(this.f26711b, this.f26710a);
    }

    /* JADX INFO: renamed from: b */
    public final void m26516b() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIntervalSpeedVM", "clearIntervalSpeed: ");
        }
        if (this.f26710a.m26256e()) {
            this.f26710a.m26247a();
            m26513g();
            m25961a(this.f26711b, this.f26710a);
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC1063x<C5441c> m26517c() {
        return this.f26711b;
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1063x<Boolean> m26518d() {
        return m26512f();
    }

    /* JADX INFO: renamed from: e */
    public final void m26519e() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIntervalSpeedVM", "onHideIntervalSpeed: ");
        }
        this.f26710a.m26247a();
        m26513g();
        m25961a(this.f26711b, this.f26710a);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.m$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26514a(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGIntervalSpeedVM", "onUpdateIntervalSpeed: " + i10 + ", " + i11);
        }
        this.f26710a.m26248a(i10);
        this.f26710a.m26252c(i11);
        m25961a(this.f26711b, this.f26710a);
    }
}
