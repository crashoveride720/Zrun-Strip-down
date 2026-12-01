package com.baidu.navisdk.pronavi.logic.base;

import android.os.Message;
import com.baidu.navisdk.comapi.routeguide.AbstractC4563b;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.base.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5760c extends AbstractC4563b {

    /* JADX INFO: renamed from: a */
    private final AbstractC5759b f27688a;

    /* JADX INFO: renamed from: b */
    private final String f27689b;

    public C5760c(AbstractC5759b abstractC5759b, String str) {
        str.getClass();
        this.f27688a = abstractC5759b;
        this.f27689b = str;
    }

    @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: a */
    public void mo20179a(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f27689b;
            StringBuilder sb2 = new StringBuilder("onArriveDest: ");
            sb2.append(message != null ? Integer.valueOf(message.arg1) : null);
            sb2.append(", ");
            sb2.append(message != null ? Integer.valueOf(message.arg2) : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
        AbstractC5759b abstractC5759b = this.f27688a;
        if (abstractC5759b != null) {
            abstractC5759b.mo20179a(message);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: b */
    public void mo20180b(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f27689b;
            StringBuilder sb2 = new StringBuilder("onReRouteComplete: ");
            sb2.append(message != null ? Integer.valueOf(message.arg1) : null);
            sb2.append(", ");
            sb2.append(message != null ? Integer.valueOf(message.arg2) : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
        AbstractC5759b abstractC5759b = this.f27688a;
        if (abstractC5759b != null) {
            abstractC5759b.mo20180b(message);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: c */
    public void mo20181c(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f27689b;
            StringBuilder sb2 = new StringBuilder("onArriveDestNear: ");
            sb2.append(message != null ? Integer.valueOf(message.arg1) : null);
            sb2.append(", ");
            sb2.append(message != null ? Integer.valueOf(message.arg2) : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
        AbstractC5759b abstractC5759b = this.f27688a;
        if (abstractC5759b != null) {
            abstractC5759b.mo20181c(message);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: d */
    public void mo20182d(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f27689b;
            StringBuilder sb2 = new StringBuilder("onRoutePlanBegin: ");
            sb2.append(message != null ? Integer.valueOf(message.arg1) : null);
            sb2.append(", ");
            sb2.append(message != null ? Integer.valueOf(message.arg2) : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
        AbstractC5759b abstractC5759b = this.f27688a;
        if (abstractC5759b != null) {
            abstractC5759b.mo20182d(message);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: e */
    public void mo20183e(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f27689b;
            StringBuilder sb2 = new StringBuilder("onReRouteCarFree: ");
            sb2.append(message != null ? Integer.valueOf(message.arg1) : null);
            sb2.append(", ");
            sb2.append(message != null ? Integer.valueOf(message.arg2) : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
        AbstractC5759b abstractC5759b = this.f27688a;
        if (abstractC5759b != null) {
            abstractC5759b.mo20183e(message);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: f */
    public void mo20184f(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f27689b;
            StringBuilder sb2 = new StringBuilder("onRoutePlanFakeYawing: ");
            sb2.append(message != null ? Integer.valueOf(message.arg1) : null);
            sb2.append(", ");
            sb2.append(message != null ? Integer.valueOf(message.arg2) : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
        boolean z10 = C5044f.m23195c().f24119c.f24300k0;
        AbstractC5759b abstractC5759b = this.f27688a;
        if (z10) {
            if (abstractC5759b != null) {
                abstractC5759b.mo28086j(message);
            }
        } else if (abstractC5759b != null) {
            abstractC5759b.mo20184f(message);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: g */
    public void mo20185g(Message message) {
        AbstractC5759b abstractC5759b;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f27689b;
            StringBuilder sb2 = new StringBuilder("onYawLoading: ");
            sb2.append(message != null ? Integer.valueOf(message.arg1) : null);
            sb2.append(", ");
            sb2.append(message != null ? Integer.valueOf(message.arg2) : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
        if (!C5044f.m23195c().f24119c.f24300k0 || (abstractC5759b = this.f27688a) == null) {
            return;
        }
        abstractC5759b.mo20185g(message);
    }

    @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: h */
    public void mo20186h(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f27689b;
            StringBuilder sb2 = new StringBuilder("onRoutePlanYawing: ");
            sb2.append(message != null ? Integer.valueOf(message.arg1) : null);
            sb2.append(", ");
            sb2.append(message != null ? Integer.valueOf(message.arg2) : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
        boolean z10 = C5044f.m23195c().f24119c.f24300k0;
        AbstractC5759b abstractC5759b = this.f27688a;
        if (z10) {
            if (abstractC5759b != null) {
                abstractC5759b.mo28087k(message);
            }
        } else if (abstractC5759b != null) {
            abstractC5759b.mo20186h(message);
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.AbstractC4563b, com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: i */
    public void mo20187i(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f27689b;
            StringBuilder sb2 = new StringBuilder("onNaviSightChanged: ");
            sb2.append(message != null ? Integer.valueOf(message.arg1) : null);
            sb2.append(", ");
            sb2.append(message != null ? Integer.valueOf(message.arg2) : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
        AbstractC5759b abstractC5759b = this.f27688a;
        if (abstractC5759b != null) {
            abstractC5759b.mo20187i(message);
        }
    }
}
