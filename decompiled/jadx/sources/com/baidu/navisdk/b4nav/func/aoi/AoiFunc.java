package com.baidu.navisdk.b4nav.func.aoi;

import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.framework.repository.C4370a;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a;
import com.baidu.navisdk.framework.func.Func;

/* JADX INFO: loaded from: classes2.dex */
public class AoiFunc extends CoreFunc<C4370a> {
    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m19480a(1000, new C4372a());
        m19480a(4001, new C4373b());
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: h */
    public void mo19428h() {
        super.mo19428h();
        this.f21398l.m19453m();
        throw null;
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: i */
    public void mo19429i() {
        super.mo19429i();
        this.f21398l.m19459s();
        throw null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "AoiFunc";
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.aoi.AoiFunc$a */
    public class C4372a extends AbstractC4454a {
        public C4372a() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) AoiFunc.this).f22318g;
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public int mo19490a(int i10) {
            return Integer.MAX_VALUE;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.aoi.AoiFunc$b */
    public class C4373b extends AbstractC4454a {
        public C4373b() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            return ((Func) AoiFunc.this).f22318g;
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public int mo19490a(int i10) {
            return Integer.MAX_VALUE;
        }
    }
}
