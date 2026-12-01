package com.baidu.navisdk.b4nav.func.yellowtip;

import com.android.mltcode.paycertification.utils.Constant;
import com.baidu.navisdk.b4nav.framework.func.CoreFunc;
import com.baidu.navisdk.b4nav.framework.repository.C4370a;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a;
import com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4456c;
import com.baidu.navisdk.framework.func.Func;

/* JADX INFO: loaded from: classes2.dex */
public final class YellowTipFunc extends CoreFunc<C4370a> {

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.yellowtip.YellowTipFunc$a */
    public static final class C4448a extends AbstractC4456c {
        public C4448a() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4456c
        /* JADX INFO: renamed from: a */
        public String mo19616a() {
            String str = ((Func) YellowTipFunc.this).f22318g;
            str.getClass();
            return str;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.yellowtip.YellowTipFunc$b */
    public static final class C4449b extends AbstractC4454a {
        public C4449b() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            String str = ((Func) YellowTipFunc.this).f22318g;
            str.getClass();
            return str;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.yellowtip.YellowTipFunc$c */
    public static final class C4450c extends AbstractC4454a {
        public C4450c() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            String str = ((Func) YellowTipFunc.this).f22318g;
            str.getClass();
            return str;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.yellowtip.YellowTipFunc$d */
    public static final class C4451d extends AbstractC4454a {
        public C4451d() {
        }

        @Override // com.baidu.navisdk.b4nav.service.rpmsg.AbstractC4454a
        /* JADX INFO: renamed from: a */
        public String mo19491a() {
            String str = ((Func) YellowTipFunc.this).f22318g;
            str.getClass();
            return str;
        }
    }

    /* JADX INFO: renamed from: v */
    private final void m19707v() {
        m19482a(1000, new C4448a());
        m19480a(4001, new C4449b());
        m19480a(Constant.RESULT_CODE_4007, new C4450c());
        m19480a(1054, new C4451d());
    }

    @Override // com.baidu.navisdk.logicframe.LogicFunc, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        m19707v();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "YellowTipFunc";
    }
}
