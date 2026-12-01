package com.baidu.navisdk.b4nav.func.trajectory;

import com.baidu.navisdk.b4nav.C4366c;
import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.framework.repository.C4370a;
import com.baidu.navisdk.comapi.trajectory.C4600d;
import com.baidu.navisdk.comapi.trajectory.EnumC4608l;

/* JADX INFO: loaded from: classes2.dex */
public class TrajectoryFunc extends CoreFunc<C4370a> {
    /* JADX INFO: renamed from: v */
    private EnumC4608l m19703v() {
        int iM19478o = ((C4366c) this.f22320i).m19478o();
        if (iM19478o == 1) {
            return EnumC4608l.TRAJECTORY_FROM_ROUTE_CAR;
        }
        if (iM19478o != 2) {
            return iM19478o != 3 ? EnumC4608l.TRAJECTORY_FROM_ROUTE_CAR : EnumC4608l.TRAJECTORY_FROM_TRUCK_ROUTE;
        }
        return EnumC4608l.TRAJECTORY_FROM_MOTOR_ROUTE;
    }

    @Override // com.baidu.navisdk.b4nav.framework.func.CoreFunc, com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C4600d.m20641c().m20644b().m20672a(m19703v());
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: f */
    public void mo19494f() {
        super.mo19494f();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: g */
    public void mo19495g() {
        super.mo19495g();
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: i */
    public void mo19429i() {
        super.mo19429i();
        C4600d.m20641c().m20644b().m20676e().m20645a(true);
        C4600d.m20641c().m20644b().m20676e().m20647b(false);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "TrajectoryFunc";
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc
    /* JADX INFO: renamed from: n */
    public void mo19501n() {
        super.mo19501n();
        C4600d.m20641c().m20644b().m20676e().m20645a(false);
        C4600d.m20641c().m20644b().m20676e().m20647b(true);
        C4600d.m20641c().m20644b().m20675b(m19703v());
    }
}
