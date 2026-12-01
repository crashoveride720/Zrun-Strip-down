package com.baidu.navisdk.b4nav.func.trajectoryrestore;

import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.framework.repository.C4370a;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a;
import com.baidu.navisdk.framework.func.Func;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TrajectoryRestoreFunc<R extends C4370a> extends CoreFunc<R> {

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.trajectoryrestore.TrajectoryRestoreFunc$a */
    public class C4445a extends AbstractC4454a {
        public C4445a() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) TrajectoryRestoreFunc.this).f22318g;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.trajectoryrestore.TrajectoryRestoreFunc$b */
    public class C4446b extends AbstractC4454a {
        public C4446b() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) TrajectoryRestoreFunc.this).f22318g;
        }
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m19480a(1002, new C4445a());
        m19480a(1003, new C4446b());
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "TrajectoryRestoreFunc";
    }
}
