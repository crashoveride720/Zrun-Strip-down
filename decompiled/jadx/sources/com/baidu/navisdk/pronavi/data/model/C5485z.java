package com.baidu.navisdk.pronavi.data.model;

import androidx.lifecycle.C1065y;
import com.baidu.entity.p068pb.TransCloudExplainInfo;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C5485z extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26814a = C20228j.m95603a(a.f26816a);

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26815b = C20228j.m95603a(b.f26817a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.z$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C4750d<TransCloudExplainInfo>> {

        /* JADX INFO: renamed from: a */
        public static final a f26816a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<TransCloudExplainInfo> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.z$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C1065y<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final b f26817a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1065y<Integer> invoke() {
            return new C1065y<>();
        }
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<TransCloudExplainInfo> m26682b() {
        return (C4750d) this.f26814a.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final C1065y<Integer> m26683c() {
        return (C1065y) this.f26815b.getValue();
    }
}
