package com.baidu.navisdk;

import android.os.Bundle;
import android.os.Message;
import androidx.recyclerview.widget.C1167l;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.abtest.model.C4941j;
import com.baidu.navisdk.module.abtest.model.C4943l;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.util.common.C7282p;
import com.baidu.navisdk.util.statistic.C7386b;
import com.baidu.navisdk.util.statistic.C7387c;
import com.baidu.navisdk.util.statistic.C7392e;
import com.baidu.navisdk.util.statistic.C7401n;
import com.baidu.navisdk.util.statistic.LightNaviStatItem;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;

/* JADX INFO: renamed from: com.baidu.navisdk.t */
/* JADX INFO: loaded from: classes2.dex */
public class C6458t extends C7282p.b {

    /* JADX INFO: renamed from: b */
    private static C6458t f29833b;

    private C6458t() {
    }

    /* JADX INFO: renamed from: c */
    public static void m31491c() {
        if (f29833b == null) {
            synchronized (C6458t.class) {
                try {
                    if (f29833b == null) {
                        f29833b = new C6458t();
                    }
                    C7282p.m38198d().m38201a(f29833b);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // com.baidu.navisdk.util.common.C7282p.b
    /* JADX INFO: renamed from: a */
    public void mo20556a(Message message) {
        int i10 = message.what;
        if (i10 == 30) {
            C7387c.m38937d().m38940c();
            return;
        }
        if (i10 == 31) {
            C7387c.m38937d().m38938a();
            return;
        }
        if (i10 == 100) {
            ProNaviStatItem.m38884L().m38899H();
            C4943l.m22634x().m22639d(C5369b.m25766i().mo21370c());
            C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
            if (c4927f != null) {
                C4943l.m22634x().m22637a(c4927f.m22508g());
            }
            Bundle bundleM20969G = C4666b.m20969G();
            if (bundleM20969G != null) {
                ProNaviStatItem.m38884L().m38904b(bundleM20969G.getString("hp_mode", null));
                return;
            }
            return;
        }
        if (i10 == 101) {
            C7401n.m39009d().m39011a(C4665a.m20958c().m20959a());
            C7392e.m38973n().mo20600b(1);
            C4943l.m22634x().mo20600b(1);
            C4941j.m22615w().mo20600b(1);
            return;
        }
        if (i10 == 250) {
            ProNaviStatItem.m38884L().m20614k();
            return;
        }
        switch (i10) {
            case 200:
                LightNaviStatItem.m38873s().m38880p();
                Bundle bundleM20969G2 = C4666b.m20969G();
                if (bundleM20969G2 != null) {
                    LightNaviStatItem.m38873s().m38876b(bundleM20969G2.getString("hp_mode", null));
                }
                break;
            case 201:
                LightNaviStatItem.m38873s().m20614k();
                break;
            case 202:
                C7386b.m38934o().m38935n();
                break;
            case 203:
                C7386b.m38934o().m20614k();
                break;
        }
    }

    @Override // com.baidu.navisdk.util.common.C7282p.b
    /* JADX INFO: renamed from: b */
    public String mo22646b() {
        return "RouteGuideAsyncEventManager";
    }

    @Override // com.baidu.navisdk.util.common.C7282p.b
    /* JADX INFO: renamed from: a */
    public void mo20555a() {
        m38206a(100);
        m38206a(101);
        m38206a(200);
        m38206a(201);
        m38206a(30);
        m38206a(31);
        m38206a(C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION);
        m38206a(203);
        m38206a(202);
    }
}
