package com.baidu.navisdk.pronavi.icar.p140ui.phonebind.model;

import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pronavi.icar.p140ui.phonebind.data.C5672a;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.phonebind.model.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5673a extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f27390a = C20228j.m95603a(a.f27391a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.phonebind.model.a$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C4750d<C5672a>> {

        /* JADX INFO: renamed from: a */
        public static final a f27391a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<C5672a> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<C5672a> m27661b() {
        return (C4750d) this.f27390a.getValue();
    }
}
