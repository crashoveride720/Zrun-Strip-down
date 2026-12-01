package com.baidu.navisdk.uiframe.state;

import android.animation.Animator;
import android.content.res.Configuration;
import android.view.View;
import androidx.lifecycle.AbstractC1035j;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.statemachine.C4777b;
import com.baidu.navisdk.framework.statemachine.C4778c;
import com.baidu.navisdk.uiframe.UiModule;
import com.baidu.navisdk.uiframe.UiModuleGroup;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/* JADX INFO: loaded from: classes3.dex */
public abstract class UiStateModuleGroup extends UiModuleGroup {
    public UiStateModuleGroup(AbstractC7248b abstractC7248b) {
        super(abstractC7248b);
    }

    /* JADX INFO: renamed from: a */
    public final List<Animator> m37950a(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, long j10, C4777b c4777b) {
        if (Func.C4671a.f22321a && !getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
            return null;
        }
        List<Animator> listM37954c = m37954c(c4778c, c4778c2, c4778c3, j10, c4777b);
        for (UiModule uiModule : this.f34652q.values()) {
            if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                List<Animator> listM37941a = uiModule instanceof UiStateModule ? ((UiStateModule) uiModule).m37941a(c4778c, c4778c2, c4778c3, j10, c4777b) : uiModule instanceof UiStateModuleGroup ? ((UiStateModuleGroup) uiModule).m37950a(c4778c, c4778c2, c4778c3, j10, c4777b) : null;
                if (listM37941a != null) {
                    if (listM37954c == null) {
                        listM37954c = new ArrayList();
                    }
                    listM37954c.addAll(listM37941a);
                }
            }
        }
        return listM37954c;
    }

    /* JADX INFO: renamed from: b */
    public final List<Animator> m37952b(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, long j10, C4777b c4777b) {
        if (Func.C4671a.f22321a && !getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
            return null;
        }
        List<Animator> listM37956d = m37956d(c4778c, c4778c2, c4778c3, j10, c4777b);
        for (UiModule uiModule : this.f34652q.values()) {
            if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                List<Animator> listM37943b = uiModule instanceof UiStateModule ? ((UiStateModule) uiModule).m37943b(c4778c, c4778c2, c4778c3, j10, c4777b) : uiModule instanceof UiStateModuleGroup ? ((UiStateModuleGroup) uiModule).m37952b(c4778c, c4778c2, c4778c3, j10, c4777b) : null;
                if (listM37943b != null) {
                    if (listM37956d == null) {
                        listM37956d = new ArrayList();
                    }
                    listM37956d.addAll(listM37943b);
                }
            }
        }
        return listM37956d;
    }

    /* JADX INFO: renamed from: c */
    public List<Animator> m37954c(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, long j10, C4777b c4777b) {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public List<Animator> m37956d(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, long j10, C4777b c4777b) {
        return null;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: u */
    public void mo37919u() {
        super.mo37919u();
        if (Func.C4671a.f22321a) {
            m37949a(((AbstractC7248b) this.f22320i).m37964k());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m37955c(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, C4777b c4777b) {
    }

    /* JADX INFO: renamed from: d */
    public void m37957d(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, C4777b c4777b) {
    }

    public UiStateModuleGroup(AbstractC7248b abstractC7248b, View view) {
        super(abstractC7248b, view);
    }

    /* JADX INFO: renamed from: a */
    public final void m37951a(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, C4777b c4777b) {
        if (!Func.C4671a.f22321a || getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
            m37955c(c4778c, c4778c2, c4778c3, c4777b);
            for (UiModule uiModule : this.f34652q.values()) {
                if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                    if (uiModule instanceof UiStateModule) {
                        ((UiStateModule) uiModule).m37942a(c4778c, c4778c2, c4778c3, c4777b);
                    } else if (uiModule instanceof UiStateModuleGroup) {
                        ((UiStateModuleGroup) uiModule).m37951a(c4778c, c4778c2, c4778c3, c4777b);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m37953b(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, C4777b c4777b) {
        if (!Func.C4671a.f22321a || getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
            m37957d(c4778c, c4778c2, c4778c3, c4777b);
            for (UiModule uiModule : this.f34652q.values()) {
                if (uiModule != null && uiModule.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                    if (uiModule instanceof UiStateModule) {
                        ((UiStateModule) uiModule).m37944b(c4778c, c4778c2, c4778c3, c4777b);
                    } else if (uiModule instanceof UiStateModuleGroup) {
                        ((UiStateModuleGroup) uiModule).m37953b(c4778c, c4778c2, c4778c3, c4777b);
                    }
                }
            }
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        m37949a(((AbstractC7248b) this.f22320i).m37964k());
    }

    /* JADX INFO: renamed from: a */
    private void m37949a(C4778c c4778c) {
        if (c4778c == null) {
            return;
        }
        Stack stack = new Stack();
        stack.add(c4778c);
        C4778c c4778cM37960a = c4778c;
        while (((AbstractC7248b) this.f22320i).m37960a(c4778cM37960a) != null) {
            c4778cM37960a = ((AbstractC7248b) this.f22320i).m37960a(c4778cM37960a);
            stack.add(c4778cM37960a);
        }
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "reEnterState --> stack = " + stack);
        }
        while (!stack.isEmpty()) {
            m37955c(null, c4778c, (C4778c) stack.pop(), null);
        }
    }
}
