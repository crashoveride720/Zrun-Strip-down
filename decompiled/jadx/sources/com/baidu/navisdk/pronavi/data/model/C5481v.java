package com.baidu.navisdk.pronavi.data.model;

import android.os.Bundle;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C5481v extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26790a = C20228j.m95603a(a.f26791a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.v$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C4750d<Bundle>> {

        /* JADX INFO: renamed from: a */
        public static final a f26791a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Bundle> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<Bundle> m26658b() {
        return (C4750d) this.f26790a.getValue();
    }
}
