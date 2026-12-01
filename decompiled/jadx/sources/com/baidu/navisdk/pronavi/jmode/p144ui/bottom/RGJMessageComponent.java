package com.baidu.navisdk.pronavi.jmode.p144ui.bottom;

import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.tts.C4619a;
import com.baidu.navisdk.module.routeresultbase.view.support.module.msg.C5314b;
import com.baidu.navisdk.module.routeresultbase.view.support.module.msg.bean.C5317c;
import com.baidu.navisdk.module.routeresultbase.view.support.module.msg.view.C5320b;
import com.baidu.navisdk.module.routeresultbase.view.support.module.msg.view.C5321c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import p687vo.C19614g0;

/* JADX INFO: loaded from: classes2.dex */
public class RGJMessageComponent extends RGUiComponent<C5978b> implements C4619a.d {

    /* JADX INFO: renamed from: s */
    private C5314b f27571s;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.ui.bottom.RGJMessageComponent$a */
    public static final class C5719a extends AbstractRunnableC7425b {
        public C5719a() {
            super("JMessage");
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            RGJMessageComponent.this.m27911K();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.ui.bottom.RGJMessageComponent$b */
    public static final class C5720b extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4619a.a f27574b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5720b(C4619a.a aVar) {
            super("JMessage");
            this.f27574b = aVar;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            RGJMessageComponent.this.m27916d(this.f27574b.m20700a());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGJMessageComponent(C5978b c5978b) {
        super(c5978b);
        c5978b.getClass();
        this.f27571s = new C5314b();
        new C5321c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final void m27911K() {
        this.f27571s.m25387b("tts_text");
    }

    /* JADX INFO: renamed from: a */
    private final void m27914a(String str, String str2) {
        if (str == null || C19614g0.m93923o0(str)) {
            return;
        }
        ViewGroup viewGroup = this.f34645j;
        if (viewGroup == null) {
            EnumC7268i enumC7268i = EnumC7268i.JARVIS;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38127g("showOneShotMsg container is null");
                return;
            }
            return;
        }
        Activity activityMo20781e = ((C5978b) this.f22320i).mo20781e();
        if (activityMo20781e == null) {
            return;
        }
        this.f27571s.m25385a(new C5320b().m25398a(activityMo20781e, viewGroup, new C5317c(1000, str2, str, null, false, 24, null)));
    }

    /* JADX INFO: renamed from: c */
    private final void m27915c(String str) {
        this.f27571s.m25387b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final void m27916d(String str) {
        C5758a c5758aM34233j;
        if (str == null || C19614g0.m93923o0(str) || (c5758aM34233j = C6784b.m34169g0().m34233j()) == null) {
            return;
        }
        C5758a.m28072a(c5758aM34233j, "RGVirtualHumanService", 1, str, null, null, 24, null);
    }

    @Override // com.baidu.navisdk.comapi.tts.C4619a.d
    /* JADX INFO: renamed from: b */
    public void mo20705b(C4619a.a aVar) {
        aVar.getClass();
        C7424a.m39137c(new C5719a());
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        this.f27571s.m25384a();
        C4619a.f22059d.m20702a().m20699a((C4619a.d) null);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGJMessageComponent";
    }

    @Override // com.baidu.navisdk.uiframe.UiModule
    /* JADX INFO: renamed from: o */
    public int mo27551o() {
        return -1;
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        super.mo26216c(str, str2, bundle);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.RGUiComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule, com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        C4619a.f22059d.m20702a().m20699a(this);
    }

    @Override // com.baidu.navisdk.uiframe.UiModule, com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        int iM19143f = c4323a.m19143f();
        if (iM19143f != 1) {
            if (iM19143f != 2) {
                return super.mo19154a(c4323a);
            }
            String strM19140d = c4323a.m19140d("paramA");
            strM19140d.getClass();
            m27915c(strM19140d);
            return null;
        }
        String strM19140d2 = c4323a.m19140d("paramA");
        String strM19140d3 = c4323a.m19140d("paramB");
        strM19140d3.getClass();
        strM19140d2.getClass();
        m27914a(strM19140d3, strM19140d2);
        return null;
    }

    @Override // com.baidu.navisdk.comapi.tts.C4619a.d
    /* JADX INFO: renamed from: a */
    public void mo20704a(C4619a.a aVar) {
        aVar.getClass();
        C7424a.m39137c(new C5720b(aVar));
    }
}
