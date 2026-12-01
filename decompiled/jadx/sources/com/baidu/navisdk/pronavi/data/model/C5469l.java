package com.baidu.navisdk.pronavi.data.model;

import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C5469l extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26705a = C20228j.m95603a(b.f26709a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.l$a */
    public enum a {
        ENTER,
        EXIT
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.l$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<a>> {

        /* JADX INFO: renamed from: a */
        public static final b f26709a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<a> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<a> m26510b() {
        return (C4750d) this.f26705a.getValue();
    }
}
