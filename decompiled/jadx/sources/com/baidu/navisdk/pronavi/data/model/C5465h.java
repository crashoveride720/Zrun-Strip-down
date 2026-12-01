package com.baidu.navisdk.pronavi.data.model;

import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5465h extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26670a = C20228j.m95603a(c.f26673a);

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26671b = C20228j.m95603a(b.f26672a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.h$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final b f26672a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>(Integer.valueOf(BNCommSettingManager.getInstance().getSimpleGuideMode()));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.h$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final c f26673a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>(Integer.valueOf(BNCommSettingManager.getInstance().getSimpleGuideMode()));
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m26458a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelModelM", "updateCurUiModel:" + m26459b().getValue() + " -> " + i10);
        }
        Integer value = m26459b().getValue();
        if (value != null && value.intValue() == i10) {
            return;
        }
        m26459b().setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: b */
    public final void m26460b(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelModelM", "updateUserSettingModel:" + m26461c().getValue() + " -> " + i10);
        }
        Integer value = m26461c().getValue();
        if (value != null && value.intValue() == i10) {
            return;
        }
        m26461c().setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: c */
    public final C4750d<Integer> m26461c() {
        return (C4750d) this.f26670a.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.h$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<Integer> m26459b() {
        return (C4750d) this.f26671b.getValue();
    }
}
