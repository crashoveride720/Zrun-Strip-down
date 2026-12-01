package com.baidu.navisdk.speed.service;

import android.os.Message;
import com.baidu.navisdk.base.service.BNModuleBaseService;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.pageframe.logic.C5397a;
import com.baidu.navisdk.speed.constant.EnumC6449b;
import com.baidu.navisdk.speed.constant.EnumC6450c;
import com.baidu.navisdk.speed.data.C6451a;
import com.baidu.navisdk.speed.data.C6454d;
import com.baidu.navisdk.speed.model.C6455a;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes2.dex */
public final class BNBaseAceService<C extends C5397a> extends BNModuleBaseService<C> {

    /* JADX INFO: renamed from: m */
    private final C6455a f29823m;

    /* JADX INFO: renamed from: b */
    private final void m31482b(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22319h, "onLightStatusChange(), lightStatus = " + i10 + " lightNum =" + i11);
        }
        new C6454d(EnumC6449b.values()[i10], i11);
        this.f29823m.m31467b();
        throw null;
    }

    /* JADX INFO: renamed from: v */
    private final boolean m31485v() {
        int iMo21370c = C5369b.m25766i().mo21370c();
        return iMo21370c == 2 || iMo21370c == 3 || BNRouteGuider.getInstance().getACEABTag() == 1;
    }

    @Override // com.baidu.navisdk.base.service.BNModuleBaseService
    /* JADX INFO: renamed from: c */
    public void mo19738c(Message message) {
        message.getClass();
        super.mo19738c(message);
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "receiveMsg(), message = " + message.what + " arg1 = " + message.arg1 + " arg2 = " + message.arg2);
        }
        if (m31485v()) {
            return;
        }
        switch (message.what) {
            case 4500:
                int i10 = message.arg2;
                if (i10 == 2251 || i10 == 0) {
                    m31483c(message.arg1);
                    throw null;
                }
                return;
            case 4501:
                m31482b(message.arg1, message.arg2);
                throw null;
            case 4502:
                m31484c(message.arg1, message.arg2);
                throw null;
            default:
                return;
        }
    }

    @Override // com.baidu.navisdk.base.service.BNModuleBaseService, com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "BNAceService";
    }

    @Override // com.baidu.navisdk.base.service.BNModuleBaseService
    /* JADX INFO: renamed from: t */
    public int[] mo19739t() {
        return new int[]{4500, 4501, 4502};
    }

    /* JADX INFO: renamed from: c */
    private final void m31484c(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo19430m(), "onSpeedChange(), minSpeed = " + i10 + " maxSpeed = " + i11);
        }
        new C6451a(i10, i11);
        this.f29823m.m31468c();
        throw null;
    }

    /* JADX INFO: renamed from: c */
    private final void m31483c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo19430m(), "onStatusChange(), status = " + i10);
        }
        EnumC6450c enumC6450c = EnumC6450c.values()[i10];
        this.f29823m.m31469d();
        throw null;
    }
}
