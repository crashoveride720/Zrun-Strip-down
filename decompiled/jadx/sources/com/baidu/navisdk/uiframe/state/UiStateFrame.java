package com.baidu.navisdk.uiframe.state;

import android.animation.Animator;
import android.os.Looper;
import android.view.View;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.apicenter.InterfaceC4325c;
import com.baidu.navisdk.framework.statemachine.C4777b;
import com.baidu.navisdk.framework.statemachine.C4778c;
import com.baidu.navisdk.framework.statemachine.C4779d;
import com.baidu.navisdk.framework.statemachine.InterfaceC4776a;
import com.baidu.navisdk.uiframe.ModularUiFrame;
import com.baidu.navisdk.uiframe.UiModuleGroup;
import com.baidu.p057b.C3582i;
import java.util.ArrayList;
import java.util.List;
import p743y0.C20363a;

/* JADX INFO: loaded from: classes3.dex */
public class UiStateFrame extends ModularUiFrame {

    /* JADX INFO: renamed from: o */
    protected final C4779d f34662o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC4325c f34663p;

    /* JADX INFO: renamed from: q */
    protected final C20363a<String, C4778c> f34664q;

    /* JADX INFO: renamed from: r */
    protected final C20363a<Class<? extends C4778c>, C4778c> f34665r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UiStateFrame(String str, AbstractC7248b abstractC7248b, View view) {
        super(str, abstractC7248b, view);
        str.getClass();
        abstractC7248b.getClass();
        this.f34664q = new C20363a<>();
        this.f34665r = new C20363a<>();
        this.f34662o = new C4779d(str, Looper.getMainLooper());
        this.f34663p = new InterfaceC4325c() { // from class: com.baidu.navisdk.uiframe.state.c
            @Override // com.baidu.navisdk.apicenter.InterfaceC4325c
            /* JADX INFO: renamed from: a */
            public final C4330h mo19154a(C4323a c4323a) {
                return UiStateFrame.m37926a(this.f34669a, c4323a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final C4330h m37926a(UiStateFrame uiStateFrame, C4323a c4323a) {
        uiStateFrame.getClass();
        c4323a.getClass();
        int iM19143f = c4323a.m19143f();
        if (iM19143f == 1) {
            return C4330h.m19157a().m19159a(uiStateFrame.f34662o.m21436a());
        }
        if (iM19143f == 2) {
            return C4330h.m19157a().m19159a(uiStateFrame.f34662o.m21443b((C4778c) c4323a.m19127a("paramA")));
        }
        if (iM19143f != 3) {
            return null;
        }
        C4779d c4779d = uiStateFrame.f34662o;
        int iM19122a = c4323a.m19122a("paramA", -1);
        Object objM19128a = c4323a.m19128a("paramB", -1);
        objM19128a.getClass();
        int iIntValue = ((Number) objM19128a).intValue();
        Object objM19128a2 = c4323a.m19128a("paramC", -1);
        objM19128a2.getClass();
        c4779d.m21445b(iM19122a, iIntValue, ((Number) objM19128a2).intValue(), c4323a.m19128a("paramD", (Object) null));
        return null;
    }

    /* JADX INFO: renamed from: b */
    public List<Animator> m37932b(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, long j10, C4777b c4777b) {
        c4778c2.getClass();
        c4778c3.getClass();
        List<Animator> listM37939d = m37939d(c4778c, c4778c2, c4778c3, j10, c4777b);
        UiModuleGroup uiModuleGroupM37914e = m37914e();
        if (uiModuleGroupM37914e == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.uiframe.state.UiStateModuleGroup<C of com.baidu.navisdk.uiframe.state.UiStateFrame>");
            return null;
        }
        List<Animator> listM37952b = ((UiStateModuleGroup) uiModuleGroupM37914e).m37952b(c4778c, c4778c2, c4778c3, j10, c4777b);
        if (listM37952b != null) {
            if (listM37939d == null) {
                listM37939d = new ArrayList<>();
            }
            listM37939d.addAll(listM37952b);
        }
        return listM37939d;
    }

    /* JADX INFO: renamed from: c */
    public final <S extends C4778c> S m37935c(String str) {
        str.getClass();
        S s10 = (S) this.f34664q.get(str);
        if (s10 == null) {
            return null;
        }
        return s10;
    }

    /* JADX INFO: renamed from: d */
    public final List<Animator> m37939d(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, long j10, C4777b c4777b) {
        c4778c2.getClass();
        c4778c3.getClass();
        return null;
    }

    @Override // com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: h */
    public void mo26143h() {
        super.mo26143h();
        this.f34662o.m21453e();
        ((AbstractC7248b) this.f34623f).m20779a("StateMachineApi", this.f34663p);
    }

    @Override // com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: i */
    public void mo26144i() {
        super.mo26144i();
        ((AbstractC7248b) this.f34623f).m20780c("StateMachineApi");
        this.f34662o.m21451d();
        this.f34664q.clear();
        this.f34665r.clear();
    }

    /* JADX INFO: renamed from: c */
    public final void m37938c(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, C4777b c4777b) {
        c4778c2.getClass();
        c4778c3.getClass();
    }

    /* JADX INFO: renamed from: c */
    public final void m37937c(C4778c c4778c) {
        this.f34662o.m21439a((InterfaceC4776a) c4778c);
    }

    /* JADX INFO: renamed from: c */
    public final List<Animator> m37936c(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, long j10, C4777b c4777b) {
        c4778c2.getClass();
        c4778c3.getClass();
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m37934b(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, C4777b c4777b) {
        c4778c2.getClass();
        c4778c3.getClass();
        m37938c(c4778c, c4778c2, c4778c3, c4777b);
        UiModuleGroup uiModuleGroupM37914e = m37914e();
        if (uiModuleGroupM37914e != null) {
            ((UiStateModuleGroup) uiModuleGroupM37914e).m37953b(c4778c, c4778c2, c4778c3, c4777b);
        } else {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.uiframe.state.UiStateModuleGroup<C of com.baidu.navisdk.uiframe.state.UiStateFrame>");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m37933b(C4778c c4778c) {
        this.f34662o.m21450c(c4778c);
    }

    /* JADX INFO: renamed from: a */
    public final void m37929a(C4778c c4778c) {
        c4778c.getClass();
        this.f34664q.put(c4778c.mo21420a(), c4778c);
        this.f34665r.put((Class<? extends C4778c>) c4778c.getClass(), c4778c);
        this.f34662o.m21440a(c4778c);
    }

    /* JADX INFO: renamed from: a */
    public final void m37930a(C4778c c4778c, C4778c c4778c2) {
        c4778c.getClass();
        c4778c2.getClass();
        this.f34664q.put(c4778c.mo21420a(), c4778c);
        this.f34665r.put((Class<? extends C4778c>) c4778c.getClass(), c4778c);
        this.f34664q.put(c4778c2.mo21420a(), c4778c2);
        this.f34665r.put((Class<? extends C4778c>) c4778c2.getClass(), c4778c2);
        this.f34662o.m21441a(c4778c, c4778c2);
    }

    /* JADX INFO: renamed from: a */
    public void m37931a(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, C4777b c4777b) {
        c4778c2.getClass();
        c4778c3.getClass();
        m37938c(c4778c, c4778c2, c4778c3, c4777b);
        UiModuleGroup uiModuleGroupM37914e = m37914e();
        if (uiModuleGroupM37914e != null) {
            ((UiStateModuleGroup) uiModuleGroupM37914e).m37951a(c4778c, c4778c2, c4778c3, c4777b);
        } else {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.uiframe.state.UiStateModuleGroup<C of com.baidu.navisdk.uiframe.state.UiStateFrame>");
        }
    }

    /* JADX INFO: renamed from: a */
    public List<Animator> m37928a(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, long j10, C4777b c4777b) {
        c4778c2.getClass();
        c4778c3.getClass();
        List<Animator> listM37936c = m37936c(c4778c, c4778c2, c4778c3, j10, c4777b);
        UiModuleGroup uiModuleGroupM37914e = m37914e();
        if (uiModuleGroupM37914e == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.uiframe.state.UiStateModuleGroup<C of com.baidu.navisdk.uiframe.state.UiStateFrame>");
            return null;
        }
        List<Animator> listM37950a = ((UiStateModuleGroup) uiModuleGroupM37914e).m37950a(c4778c, c4778c2, c4778c3, j10, c4777b);
        if (listM37950a != null) {
            if (listM37936c == null) {
                listM37936c = new ArrayList<>();
            }
            listM37936c.addAll(listM37950a);
        }
        return listM37936c;
    }
}
