package com.baidu.navisdk.pronavi.smallscreen.state;

import android.os.Message;
import com.baidu.navisdk.framework.statemachine.C4777b;
import com.baidu.navisdk.framework.statemachine.C4778c;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame;
import com.baidu.navisdk.pronavi.smallscreen.uiframe.C5942a;
import com.baidu.navisdk.uiframe.state.AbstractC7247a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.state.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5940c extends AbstractC5938a<C5942a> {

    /* JADX INFO: renamed from: d */
    private final a f28126d;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.state.c$a */
    public static final class a extends AbstractRunnableC7425b {
        public a() {
            super("ssExitBrowseRunnable");
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractCallableC7422g.TAG, "exitBrowseRunnable: ");
            }
            ((C5942a) ((AbstractC7247a) C5940c.this).f34667b).m37961a(4098);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5940c(RGUiFrame<C5942a> rGUiFrame) {
        super(rGUiFrame);
        rGUiFrame.getClass();
        this.f28126d = new a();
    }

    /* JADX INFO: renamed from: e */
    private final void m28883e() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo28881d(), "cancelCountDown: ");
        }
        C7424a.m39130a(this.f28126d);
    }

    /* JADX INFO: renamed from: f */
    private final void m28884f() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo28881d(), "startCountDown: ");
        }
        m28883e();
        C7424a.m39134a((AbstractRunnableC7425b) this.f28126d, 10000L);
    }

    @Override // com.baidu.navisdk.uiframe.state.AbstractC7247a, com.baidu.navisdk.framework.statemachine.C4778c
    /* JADX INFO: renamed from: a */
    public boolean mo21424a(Message message) {
        if ((message != null ? message.what : 0) != 4096) {
            return super.mo21424a(message);
        }
        m28884f();
        return true;
    }

    @Override // com.baidu.navisdk.pronavi.smallscreen.state.AbstractC5938a, com.baidu.navisdk.uiframe.state.AbstractC7247a
    /* JADX INFO: renamed from: c */
    public void mo28879c(C4778c c4778c, C4778c c4778c2, C4777b c4777b) {
        super.mo28879c(c4778c, c4778c2, c4777b);
        m28884f();
    }

    @Override // com.baidu.navisdk.pronavi.smallscreen.state.AbstractC5938a, com.baidu.navisdk.uiframe.state.AbstractC7247a
    /* JADX INFO: renamed from: d */
    public void mo28880d(C4778c c4778c, C4778c c4778c2, C4777b c4777b) {
        super.mo28880d(c4778c, c4778c2, c4777b);
        m28883e();
    }

    @Override // com.baidu.navisdk.uiframe.state.AbstractC7247a
    /* JADX INFO: renamed from: d */
    public String mo28881d() {
        return "Browse";
    }
}
