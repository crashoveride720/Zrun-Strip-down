package com.baidu.navisdk.comapi.routeguide;

import android.os.Message;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeguide.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4563b implements BNRouteGuider.InterfaceC4561c {
    /* JADX INFO: renamed from: j */
    private String m20191j(Message message) {
        StringBuilder sb2 = new StringBuilder(" what=");
        sb2.append(message.what);
        sb2.append(" arg1=");
        sb2.append(message.arg1);
        sb2.append(" arg2=");
        sb2.append(message.arg2);
        if (message.obj != null) {
            sb2.append(" obj=");
            sb2.append(message.obj);
        }
        sb2.append(" }");
        return sb2.toString();
    }

    @Override // com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: a */
    public void mo20179a(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("AbsOnRGSubStatusListener", "onArriveDest: " + m20191j(message));
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: b */
    public void mo20180b(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("AbsOnRGSubStatusListener", "onReRouteComplete: " + m20191j(message));
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: c */
    public void mo20181c(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("AbsOnRGSubStatusListener", "onArriveDestNear: " + m20191j(message));
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: d */
    public void mo20182d(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("AbsOnRGSubStatusListener", "onRoutePlanBegin: " + m20191j(message));
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: e */
    public void mo20183e(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("AbsOnRGSubStatusListener", "onReRouteCarFree: " + m20191j(message));
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: f */
    public void mo20184f(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("AbsOnRGSubStatusListener", "onRoutePlanFakeYawing: " + m20191j(message));
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: g */
    public void mo20185g(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("AbsOnRGSubStatusListener", "onYawLoading: " + m20191j(message));
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: h */
    public void mo20186h(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("AbsOnRGSubStatusListener", "onRoutePlanYawing: " + m20191j(message));
        }
    }

    @Override // com.baidu.navisdk.comapi.routeguide.BNRouteGuider.InterfaceC4561c
    /* JADX INFO: renamed from: i */
    public void mo20187i(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("AbsOnRGSubStatusListener", "onNaviSightChanged: " + m20191j(message));
        }
    }
}
