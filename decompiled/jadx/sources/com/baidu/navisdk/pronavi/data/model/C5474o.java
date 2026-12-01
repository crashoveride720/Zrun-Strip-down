package com.baidu.navisdk.pronavi.data.model;

import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5850a;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5851b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C5474o extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26736a = C20228j.m95603a(d.f26744a);

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26737b = C20228j.m95603a(c.f26743a);

    /* JADX INFO: renamed from: c */
    private int f26738c;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.o$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4750d<Boolean>> {

        /* JADX INFO: renamed from: a */
        public static final c f26743a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Boolean> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.o$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4750d<b>> {

        /* JADX INFO: renamed from: a */
        public static final d f26744a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<b> invoke() {
            return new C4750d<>();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m26555a(EnumC5851b enumC5851b, EnumC5850a enumC5850a) {
        enumC5851b.getClass();
        enumC5850a.getClass();
        b value = m26559c().getValue();
        if (value == null) {
            value = new b();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMultiMapStateM", "updateCurrentTypeState: " + value + ", " + enumC5851b + " && " + enumC5850a);
        }
        if (enumC5851b == value.m26573d() && enumC5850a == value.m26572c()) {
            return;
        }
        if (enumC5851b != value.m26573d()) {
            value.m26566a(EnumC5850a.INVALID);
        } else {
            value.m26566a(value.m26572c());
        }
        value.m26567a(enumC5851b);
        value.m26571b(enumC5850a);
        m26559c().setValue(value);
    }

    /* JADX INFO: renamed from: b */
    public final EnumC5850a m26558b() {
        EnumC5850a enumC5850aM26570b;
        b value = m26559c().getValue();
        return (value == null || (enumC5850aM26570b = value.m26570b()) == null) ? EnumC5850a.INVALID : enumC5850aM26570b;
    }

    /* JADX INFO: renamed from: c */
    public final C4750d<b> m26559c() {
        return (C4750d) this.f26736a.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m26560d() {
        EnumC5850a enumC5850aM26572c;
        b value = m26559c().getValue();
        if (value == null || (enumC5850aM26572c = value.m26572c()) == null) {
            enumC5850aM26572c = EnumC5850a.INVALID;
        }
        return enumC5850aM26572c == EnumC5850a.D2 || enumC5850aM26572c == EnumC5850a.INVALID;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m26561e() {
        EnumC5850a enumC5850aM26572c;
        b value = m26559c().getValue();
        if (value == null || (enumC5850aM26572c = value.m26572c()) == null) {
            enumC5850aM26572c = EnumC5850a.INVALID;
        }
        return enumC5850aM26572c == EnumC5850a.D3 || enumC5850aM26572c == EnumC5850a.SPLIT;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m26562f() {
        EnumC5850a enumC5850aM26572c;
        b value = m26559c().getValue();
        if (value == null || (enumC5850aM26572c = value.m26572c()) == null) {
            enumC5850aM26572c = EnumC5850a.INVALID;
        }
        return enumC5850aM26572c == EnumC5850a.D3;
    }

    /* JADX INFO: renamed from: g */
    public final C4750d<Boolean> m26563g() {
        return (C4750d) this.f26737b.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m26564h() {
        int i10 = this.f26738c;
        return i10 == 2 || i10 == 3;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m26565i() {
        EnumC5850a enumC5850aM26572c;
        b value = m26559c().getValue();
        if (value == null || (enumC5850aM26572c = value.m26572c()) == null) {
            enumC5850aM26572c = EnumC5850a.INVALID;
        }
        return enumC5850aM26572c == EnumC5850a.SPLIT;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.o$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.o$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private EnumC5851b f26739a = EnumC5851b.INVALID;

        /* JADX INFO: renamed from: b */
        private EnumC5850a f26740b;

        /* JADX INFO: renamed from: c */
        private EnumC5850a f26741c;

        /* JADX INFO: renamed from: d */
        private boolean f26742d;

        public b() {
            EnumC5850a enumC5850a = EnumC5850a.INVALID;
            this.f26740b = enumC5850a;
            this.f26741c = enumC5850a;
            this.f26742d = true;
        }

        /* JADX INFO: renamed from: a */
        public final void m26567a(EnumC5851b enumC5851b) {
            enumC5851b.getClass();
            this.f26739a = enumC5851b;
        }

        /* JADX INFO: renamed from: b */
        public final void m26571b(EnumC5850a enumC5850a) {
            enumC5850a.getClass();
            this.f26740b = enumC5850a;
        }

        /* JADX INFO: renamed from: c */
        public final EnumC5850a m26572c() {
            return this.f26740b;
        }

        /* JADX INFO: renamed from: d */
        public final EnumC5851b m26573d() {
            return this.f26739a;
        }

        public String toString() {
            return "MultiMapTypeState(type=" + this.f26739a + ", state=" + this.f26740b + ", lastState=" + this.f26741c + ')';
        }

        /* JADX INFO: renamed from: a */
        public final void m26566a(EnumC5850a enumC5850a) {
            enumC5850a.getClass();
            this.f26741c = enumC5850a;
        }

        /* JADX INFO: renamed from: b */
        public final EnumC5850a m26570b() {
            return this.f26741c;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m26569a() {
            return this.f26742d;
        }

        /* JADX INFO: renamed from: a */
        public final void m26568a(boolean z10) {
            this.f26742d = z10;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26556a(boolean z10) {
        Boolean value = m26563g().getValue();
        if (value == null) {
            value = Boolean.FALSE;
        }
        if (z10 != value.booleanValue()) {
            m26563g().setValue(Boolean.valueOf(z10));
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m26552a(C5474o c5474o, EnumC5850a enumC5850a, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        c5474o.m26554a(enumC5850a, z10);
    }

    /* JADX INFO: renamed from: a */
    public final void m26554a(EnumC5850a enumC5850a, boolean z10) {
        enumC5850a.getClass();
        b value = m26559c().getValue();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMultiMapStateM", "updateCurrentState: " + value + ", " + enumC5850a);
        }
        if (value == null || value.m26572c() == enumC5850a) {
            return;
        }
        value.m26566a(value.m26572c());
        value.m26571b(enumC5850a);
        value.m26568a(z10);
        m26559c().setValue(value);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m26557a(EnumC5851b enumC5851b) {
        enumC5851b.getClass();
        b value = m26559c().getValue();
        return (value != null ? value.m26573d() : null) == enumC5851b;
    }

    /* JADX INFO: renamed from: a */
    public final void m26553a(int i10) {
        this.f26738c = i10;
    }
}
