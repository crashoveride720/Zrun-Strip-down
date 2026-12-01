package com.baidu.navisdk.pronavi.data.model;

import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C5484y extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26811a = C20228j.m95603a(a.f26813a);

    /* JADX INFO: renamed from: b */
    private final C4750d<Integer> f26812b = new C4750d<>(-1);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.y$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final a f26813a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>(Integer.valueOf(BNCommSettingManager.getInstance().getVoiceMode()));
        }
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<Integer> m26680b() {
        return this.f26812b;
    }

    /* JADX INFO: renamed from: c */
    public final C4750d<Integer> m26681c() {
        return (C4750d) this.f26811a.getValue();
    }
}
