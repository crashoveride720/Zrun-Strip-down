package com.baidu.navisdk.p159ui.routeguide.asr.viewmodel;

import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.mapframework.voice.sdk.model.VoiceResult;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.framework.lifecycle.C4747a;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.model.asr.C4865a;
import com.baidu.navisdk.model.asr.C4866b;
import com.baidu.navisdk.pronavi.data.model.C5459b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.viewmodel.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C6754a {

    /* JADX INFO: renamed from: e */
    public static final b f31969e = new b(null);

    /* JADX INFO: renamed from: f */
    private static final String f31970f = "BNVoiceOrderRecommend";

    /* JADX INFO: renamed from: a */
    private final C5978b f31971a;

    /* JADX INFO: renamed from: b */
    private final C4749c<C4865a> f31972b;

    /* JADX INFO: renamed from: c */
    private ArrayList<C4865a> f31973c;

    /* JADX INFO: renamed from: d */
    private C6755b f31974d;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.viewmodel.a$a */
    public static final class a extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        private int f31975a;

        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            this.f31975a++;
            C6754a.this.m33983c().setValue(C6754a.this.f31973c.get(this.f31975a % C6754a.this.f31973c.size()));
        }
    }

    public C6754a(C5978b c5978b) {
        c5978b.getClass();
        this.f31971a = c5978b;
        this.f31972b = new C4749c<>();
        ArrayList<C4865a> arrayList = new ArrayList<>();
        this.f31973c = arrayList;
        arrayList.addAll(m33979f());
        this.f31974d = new C6755b(new a(f31969e.m33985a()), 5000L);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX INFO: renamed from: b */
    private final void m33977b(C6759f c6759f) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f31970f, "onOrder, event = " + c6759f + ", isDuplex = " + C4338e.m19198E().m19255p());
        }
        if (!C4338e.m19198E().m19255p()) {
            EnumC6760g enumC6760gM34055d = c6759f != null ? c6759f.m34055d() : null;
            EnumC6760g enumC6760g = EnumC6760g.RELISTEN;
            C6755b c6755b = this.f31974d;
            if (enumC6760gM34055d == enumC6760g) {
                c6755b.m33990b();
                return;
            } else {
                c6755b.m33991c();
                return;
            }
        }
        if ((c6759f != null ? c6759f.m34055d() : null) == EnumC6760g.MUTIPLY_PLAY_END) {
            return;
        }
        if ((c6759f != null ? c6759f.m34055d() : null) != EnumC6760g.PLAY) {
            if ((c6759f != null ? c6759f.m34055d() : null) != EnumC6760g.MUTIPLY_PLAY) {
                if ((c6759f != null ? c6759f.m34055d() : null) != EnumC6760g.RELISTEN) {
                    this.f31974d.m33991c();
                    return;
                }
            } else {
                String strM34054c = c6759f != null ? c6759f.m34054c() : null;
                if (strM34054c != null && !C19614g0.m93923o0(strM34054c)) {
                    if ((c6759f != null ? c6759f.m34055d() : null) != EnumC6760g.RELISTEN) {
                        this.f31974d.m33991c();
                        return;
                    }
                }
            }
        }
        this.f31974d.m33990b();
    }

    /* JADX INFO: renamed from: f */
    private final List<C4865a> m33979f() {
        ArrayList arrayList = new ArrayList();
        C4865a c4865a = new C4865a();
        c4865a.f22930b = "你可以继续说";
        arrayList.add(c4865a);
        C4865a c4865a2 = new C4865a();
        c4865a2.f22930b = "或者说\"退出\"";
        arrayList.add(c4865a2);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final void m33981a(C6759f c6759f) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f31970f, "orderRecommend, " + c6759f);
        }
        if (!C4338e.m19198E().m19255p()) {
            if ((c6759f != null ? c6759f.m34055d() : null) == EnumC6760g.RELISTEN) {
                m33974a(C4866b.m22020a(VoiceResult.getInstance().resultsJson));
                return;
            }
            return;
        }
        if ((c6759f != null ? c6759f.m34055d() : null) == EnumC6760g.MUTIPLY_PLAY_END) {
            return;
        }
        if ((c6759f != null ? c6759f.m34055d() : null) != EnumC6760g.PLAY) {
            if ((c6759f != null ? c6759f.m34055d() : null) != EnumC6760g.MUTIPLY_PLAY) {
                if ((c6759f != null ? c6759f.m34055d() : null) != EnumC6760g.RELISTEN) {
                    return;
                }
            } else {
                String strM34054c = c6759f != null ? c6759f.m34054c() : null;
                if (strM34054c != null && !C19614g0.m93923o0(strM34054c)) {
                    if ((c6759f != null ? c6759f.m34055d() : null) != EnumC6760g.RELISTEN) {
                        return;
                    }
                }
            }
        }
        m33974a(C4866b.m22020a(VoiceResult.getInstance().resultsJson));
    }

    /* JADX INFO: renamed from: c */
    public final C4749c<C4865a> m33983c() {
        return this.f31972b;
    }

    /* JADX INFO: renamed from: d */
    public final void m33984d() {
        C5459b c5459b;
        C4747a<C6759f> c4747aM26402c;
        C5978b c5978b = this.f31971a;
        if (c5978b == null || (c5459b = (C5459b) c5978b.m25968b(C5459b.class)) == null || (c4747aM26402c = c5459b.m26402c()) == null) {
            return;
        }
        this.f31972b.addSource(c4747aM26402c, new InterfaceC1017b0() { // from class: com.baidu.navisdk.ui.routeguide.asr.viewmodel.h
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6754a.m33975a(this.f32036a, (C6759f) obj);
            }
        });
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.viewmodel.a$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m33985a() {
            return C6754a.f31970f;
        }

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m33975a(C6754a c6754a, C6759f c6759f) {
        c6754a.getClass();
        c6754a.m33981a(c6759f);
        c6754a.m33977b(c6759f);
    }

    /* JADX INFO: renamed from: a */
    private final void m33974a(C4866b c4866b) {
        if (c4866b != null) {
            List<C4865a> list = c4866b.f22953I0;
            if (list != null && !list.isEmpty()) {
                this.f31973c.clear();
                this.f31973c.addAll(c4866b.f22953I0);
            } else {
                this.f31973c.clear();
                this.f31973c.addAll(m33979f());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final C4865a m33980a() {
        if (this.f31973c.size() > 1) {
            return this.f31973c.get(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final C4749c<C4865a> m33982b() {
        return this.f31972b;
    }
}
