package com.baidu.navisdk.uiframe.state;

import android.animation.Animator;
import android.content.res.Configuration;
import androidx.lifecycle.AbstractC1035j;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.framework.statemachine.C4777b;
import com.baidu.navisdk.framework.statemachine.C4778c;
import com.baidu.navisdk.uiframe.UiModule;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.List;
import java.util.Stack;

/* JADX INFO: loaded from: classes3.dex */
public abstract class UiStateModule extends UiModule {
    /* JADX INFO: renamed from: a */
    public final List<Animator> m37941a(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, long j10, C4777b c4777b) {
        EnumC7268i enumC7268i = EnumC7268i.NAV_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "enterWithAnim --> cur = " + c4778c3 + ", isModuleCreated = " + getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED));
        }
        if (!Func.C4671a.f22321a || getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
            return m37945c(c4778c, c4778c2, c4778c3, j10, c4777b);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final List<Animator> m37943b(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, long j10, C4777b c4777b) {
        EnumC7268i enumC7268i = EnumC7268i.NAV_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "exitWithAnim --> cur = " + c4778c3 + ", isModuleCreated = " + getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED));
        }
        if (!Func.C4671a.f22321a || getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
            return m37947d(c4778c, c4778c2, c4778c3, j10, c4777b);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public List<Animator> m37945c(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, long j10, C4777b c4777b) {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public List<Animator> m37947d(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, long j10, C4777b c4777b) {
        return null;
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: u */
    public void mo37919u() {
        super.mo37919u();
        if (Func.C4671a.f22321a) {
            m37940a(((AbstractC7248b) this.f22320i).m37964k());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m37946c(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, C4777b c4777b) {
    }

    /* JADX INFO: renamed from: d */
    public void m37948d(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, C4777b c4777b) {
    }

    /* JADX INFO: renamed from: a */
    public final void m37942a(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, C4777b c4777b) {
        EnumC7268i enumC7268i = EnumC7268i.NAV_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "enter --> cur = " + c4778c3 + ", isModuleCreated = " + getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED));
        }
        if (!Func.C4671a.f22321a || getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
            m37946c(c4778c, c4778c2, c4778c3, c4777b);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m37944b(C4778c c4778c, C4778c c4778c2, C4778c c4778c3, C4777b c4777b) {
        EnumC7268i enumC7268i = EnumC7268i.NAV_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "exit --> cur = " + c4778c3 + ", isModuleCreated = " + getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED));
        }
        if (!Func.C4671a.f22321a || getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
            m37948d(c4778c, c4778c2, c4778c3, c4777b);
        }
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
        m37940a(((AbstractC7248b) this.f22320i).m37964k());
    }

    /* JADX INFO: renamed from: a */
    private void m37940a(C4778c c4778c) {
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
            m37942a(null, c4778c, (C4778c) stack.pop(), null);
        }
    }
}
