package com.baidu.navisdk.pronavi.data.model;

import com.baidu.navisdk.framework.lifecycle.C4747a;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.model.asr.C4865a;
import com.baidu.navisdk.model.asr.C4866b;
import com.baidu.navisdk.p159ui.routeguide.asr.viewmodel.C6759f;
import com.baidu.navisdk.p159ui.routeguide.asr.viewmodel.EnumC6760g;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5459b extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f26611a = C20228j.m95603a(c.f26615a);

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26612b = C20228j.m95603a(b.f26614a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26613c = C20228j.m95603a(d.f26616a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.b$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<C4866b>> {

        /* JADX INFO: renamed from: a */
        public static final b f26614a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<C4866b> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.b$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4747a<C6759f>> {

        /* JADX INFO: renamed from: a */
        public static final c f26615a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4747a<C6759f> invoke() {
            return new C4747a<>(new C6759f(EnumC6760g.INVALID, null, null, null, 0, null, 62, null));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.b$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4749c<List<? extends C4865a>>> {

        /* JADX INFO: renamed from: a */
        public static final d f26616a = new d();

        public d() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        public final C4749c<List<? extends C4865a>> invoke() {
            return new C4749c<>();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<C4866b> m26401b() {
        return (C4750d) this.f26612b.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final C4747a<C6759f> m26402c() {
        return (C4747a) this.f26611a.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final C4749c<List<C4865a>> m26403d() {
        return (C4749c) this.f26613c.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.model.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
