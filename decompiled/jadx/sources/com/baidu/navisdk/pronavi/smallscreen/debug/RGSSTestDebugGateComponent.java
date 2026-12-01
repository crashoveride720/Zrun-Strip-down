package com.baidu.navisdk.pronavi.smallscreen.debug;

import android.content.res.Configuration;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGSSTestDebugGateComponent extends RGUiComponent<C5978b> {

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.smallscreen.debug.RGSSTestDebugGateComponent$a */
    public static final class C5928a extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f28118b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5928a(View view) {
            super("RGSSDebugGate");
            this.f28118b = view;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C5929a.m28840a(((C5978b) ((Func) RGSSTestDebugGateComponent.this).f22320i).mo20781e(), (ViewGroup) this.f28118b, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGSSTestDebugGateComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: a */
    public void mo27504a(Configuration configuration) {
        super.mo27504a(configuration);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: b */
    public View mo27505b(int i10, View view) {
        super.mo27505b(i10, view);
        if (!EnumC7268i.PRO_NAV.m38120d()) {
            return null;
        }
        if (C15526s.m79938b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            C5929a.m28840a(((C5978b) this.f22320i).mo20781e(), (ViewGroup) view, 0);
            return null;
        }
        C7424a.m39137c(new C5928a(view));
        return null;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGSSTestDebugGateComponent";
    }
}
