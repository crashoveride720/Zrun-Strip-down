package com.baidu.navisdk.pronavi.data.model;

import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pronavi.data.C5445g;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C5467j extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26694a = C20228j.m95603a(b.f26699a);

    /* JADX INFO: renamed from: b */
    private C5445g f26695b;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.j$a */
    public enum a {
        ENTER,
        EXIT
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.j$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<a>> {

        /* JADX INFO: renamed from: a */
        public static final b f26699a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<a> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26500a(a aVar) {
        aVar.getClass();
        m26501b().setValue(aVar);
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<a> m26501b() {
        return (C4750d) this.f26694a.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final C5445g m26502c() {
        return this.f26695b;
    }

    /* JADX INFO: renamed from: a */
    public final void m26499a(C5445g c5445g) {
        this.f26695b = c5445g;
    }
}
