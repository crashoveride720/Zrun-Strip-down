package com.baidu.navisdk.speed.model;

import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.speed.data.C6452b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.speed.model.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6456b extends C5403b {

    /* JADX INFO: renamed from: a */
    private final C6452b f29817a = new C6452b();

    /* JADX INFO: renamed from: b */
    private final C4750d<C6452b> f29818b = new C4750d<>();

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f29819c = C20228j.m95603a(b.f29820a);

    /* JADX INFO: renamed from: com.baidu.navisdk.speed.model.b$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final b f29820a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return new C4750d<>(Boolean.FALSE);
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: d */
    private final C4750d<Boolean> m31470d() {
        return (C4750d) this.f29819c.getValue();
    }

    /* JADX INFO: renamed from: e */
    private final void m31471e() {
        boolean zM31456b = this.f29817a.m31456b();
        Boolean value = m31470d().getValue();
        if (value == null) {
            value = Boolean.FALSE;
        }
        boolean zBooleanValue = value.booleanValue();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNBaseIntervalSpeedM", "onChangeIntervalData: " + zBooleanValue + " -> " + zM31456b);
        }
        if (zBooleanValue != zM31456b) {
            m31470d().setValue(Boolean.valueOf(zM31456b));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m31473a(int i10, int i11, int i12) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNBaseIntervalSpeedM", "onShowIntervalSpeed: " + i10 + ',' + i11 + ',' + i12);
        }
        this.f29817a.m31455b(i10);
        this.f29817a.m31458d(i11);
        this.f29817a.m31457c(i11);
        this.f29817a.m31454a(i12);
        this.f29817a.m31459e(i12);
        m31471e();
        m25961a(this.f29818b, this.f29817a);
    }

    /* JADX INFO: renamed from: b */
    public final void m31474b() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNBaseIntervalSpeedM", "clearIntervalSpeed: ");
        }
        if (this.f29817a.m31456b()) {
            this.f29817a.m31453a();
            m31471e();
            m25961a(this.f29818b, this.f29817a);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m31475c() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNBaseIntervalSpeedM", "onHideIntervalSpeed: ");
        }
        this.f29817a.m31453a();
        m31471e();
        m25961a(this.f29818b, this.f29817a);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.speed.model.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m31472a(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNBaseIntervalSpeedM", "onUpdateIntervalSpeed: " + i10 + ", " + i11);
        }
        this.f29817a.m31454a(i10);
        this.f29817a.m31457c(i11);
        m25961a(this.f29818b, this.f29817a);
    }
}
