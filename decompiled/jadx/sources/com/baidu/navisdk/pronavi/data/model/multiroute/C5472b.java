package com.baidu.navisdk.pronavi.data.model.multiroute;

import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pronavi.data.C5442d;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.multiroute.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5472b extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26724a = C20228j.m95603a(a.f26725a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.multiroute.b$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C4750d<ArrayList<C5442d>>> {

        /* JADX INFO: renamed from: a */
        public static final a f26725a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<ArrayList<C5442d>> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: c */
    private final C4750d<ArrayList<C5442d>> m26535c() {
        return (C4750d) this.f26724a.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m26536a(ArrayList<C5442d> arrayList) {
        arrayList.getClass();
        m26535c().setValue(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<ArrayList<C5442d>> m26537b() {
        return m26535c();
    }
}
