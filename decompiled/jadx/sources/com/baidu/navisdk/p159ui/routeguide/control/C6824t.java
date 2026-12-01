package com.baidu.navisdk.p159ui.routeguide.control;

import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a;
import com.baidu.navisdk.module.pronavi.model.C5252h;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6921v;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6898l;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6909s;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.t */
/* JADX INFO: loaded from: classes3.dex */
public final class C6824t implements InterfaceC5233a {
    /* JADX INFO: renamed from: a */
    public void m34951a() {
        AbstractC6874h c6909s;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RG3DCarLogoPanelControl", "show PlateLimitSetting Panel: ");
        }
        C4338e.m19198E().m19219a(1);
        C4338e.m19198E().m19241d();
        C6823s.m34780f0().m34939s();
        C5252h c5252hM34240q = C6784b.m34169g0().m34240q();
        if (c5252hM34240q != null) {
            c6909s = c5252hM34240q.m24982n() ? new C6909s() : new C6898l();
        } else {
            c6909s = null;
        }
        C6815k.m34664g().m34667a(c6909s);
    }

    /* JADX INFO: renamed from: b */
    public void m34953b() {
        AbstractC6874h abstractC6874hM34665a = C6815k.m34664g().m34665a(1009);
        if (!(abstractC6874hM34665a instanceof AbstractC6921v)) {
            C6815k.m34664g().m34669b(1009);
            return;
        }
        AbstractC6921v abstractC6921v = (AbstractC6921v) abstractC6874hM34665a;
        abstractC6921v.m36327r();
        abstractC6921v.m36329t();
    }

    @Override // com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a
    public void release() {
    }

    /* JADX INFO: renamed from: a */
    public void m34952a(boolean z10) {
        C6815k.m34664g().m34669b(1009);
    }
}
