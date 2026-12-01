package com.baidu.navisdk.p159ui.routeguide.asr.viewmodel;

import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.framework.lifecycle.C4747a;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.model.asr.C4865a;
import com.baidu.navisdk.pronavi.data.model.C5459b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import java.util.List;
import java.util.Random;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.viewmodel.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C6758e {

    /* JADX INFO: renamed from: a */
    private final C5978b f32010a;

    /* JADX INFO: renamed from: b */
    private final C4749c<C4865a> f32011b;

    /* JADX INFO: renamed from: c */
    private List<? extends C4865a> f32012c;

    /* JADX INFO: renamed from: d */
    private final C6755b f32013d;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.viewmodel.e$a */
    public static final class a extends AbstractRunnableC7425b {
        public a() {
            super(AbstractCallableC7422g.TAG);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C5459b c5459b;
            C4747a<C6759f> c4747aM26402c;
            List<C4865a> listM34050d = C6758e.this.m34050d();
            if (listM34050d != null) {
                C6758e c6758e = C6758e.this;
                if (listM34050d.size() > 0) {
                    C5978b c5978bM34047a = c6758e.m34047a();
                    if (c6758e.m34042a((c5978bM34047a == null || (c5459b = (C5459b) c5978bM34047a.m25968b(C5459b.class)) == null || (c4747aM26402c = c5459b.m26402c()) == null) ? null : c4747aM26402c.getValue())) {
                        c6758e.m34049c().setValue(listM34050d.get(new Random().nextInt(listM34050d.size())));
                    }
                }
            }
        }
    }

    static {
        new b(null);
    }

    public C6758e(C5978b c5978b) {
        c5978b.getClass();
        this.f32010a = c5978b;
        this.f32011b = new C4749c<>();
        this.f32013d = new C6755b(new a(), 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final boolean m34042a(C6759f c6759f) {
        return (c6759f != null ? c6759f.m34055d() : null) == EnumC6760g.START;
    }

    /* JADX INFO: renamed from: b */
    private final void m34044b(C6759f c6759f) {
        boolean zM34042a = m34042a(c6759f);
        C6755b c6755b = this.f32013d;
        if (zM34042a) {
            c6755b.m33990b();
        } else {
            c6755b.m33991c();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m34051e() {
        C5459b c5459b;
        C4747a<C6759f> c4747aM26402c;
        C5459b c5459b2;
        final C4749c<List<C4865a>> c4749cM26403d;
        C5978b c5978b = this.f32010a;
        if (c5978b == null || (c5459b = (C5459b) c5978b.m25968b(C5459b.class)) == null || (c4747aM26402c = c5459b.m26402c()) == null) {
            return;
        }
        this.f32011b.addSource(c4747aM26402c, new InterfaceC1017b0() { // from class: com.baidu.navisdk.ui.routeguide.asr.viewmodel.m
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6758e.m34043b(this.f32041a, (C6759f) obj);
            }
        });
        C5978b c5978b2 = this.f32010a;
        if (c5978b2 == null || (c5459b2 = (C5459b) c5978b2.m25968b(C5459b.class)) == null || (c4749cM26403d = c5459b2.m26403d()) == null) {
            return;
        }
        this.f32011b.addSource(c4749cM26403d, new InterfaceC1017b0() { // from class: com.baidu.navisdk.ui.routeguide.asr.viewmodel.n
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6758e.m34040a(this.f32042a, c4749cM26403d, (List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.viewmodel.e$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: c */
    public final C4749c<C4865a> m34049c() {
        return this.f32011b;
    }

    /* JADX INFO: renamed from: d */
    public final List<C4865a> m34050d() {
        return this.f32012c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m34043b(C6758e c6758e, C6759f c6759f) {
        c6758e.getClass();
        c6758e.m34044b(c6759f);
    }

    /* JADX INFO: renamed from: a */
    public final C5978b m34047a() {
        return this.f32010a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m34040a(C6758e c6758e, C4749c c4749c, List list) {
        c6758e.getClass();
        c4749c.getClass();
        c6758e.f32012c = (List) c4749c.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final C4749c<C4865a> m34048b() {
        return this.f32011b;
    }
}
