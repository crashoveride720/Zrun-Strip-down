package com.baidu.navisdk.module.brule.business;

import com.baidu.navisdk.C4824l;
import com.baidu.navisdk.EnumC4863m;
import com.baidu.navisdk.InterfaceC5386n;
import com.baidu.navisdk.behavrules.C4465b;
import com.baidu.navisdk.behavrules.scene.C4500b;
import com.baidu.navisdk.module.brule.C4988b;
import com.baidu.navisdk.module.brule.business.util.C4992b;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.module.brule.business.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4989a {

    /* JADX INFO: renamed from: com.baidu.navisdk.module.brule.business.a$a */
    public class a implements InterfaceC5386n {
        public a(C4989a c4989a) {
        }

        @Override // com.baidu.navisdk.InterfaceC5386n
        /* JADX INFO: renamed from: a */
        public void mo21728a(boolean z10, String str) {
            C4500b c4500bM19766a;
            EnumC7268i enumC7268i = EnumC7268i.DYNA_DATA;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNBRuleDynaUIInit", "onResult(), isSuccess = " + z10 + " data = " + str);
            }
            if (C4992b.f23862a || !z10 || (c4500bM19766a = new C4465b().m19766a(str, C4988b.m22834a())) == null) {
                return;
            }
            c4500bM19766a.mo19789c();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22837a() {
        C4824l.m21715a().m21727b(EnumC4863m.BRULE, new a(this));
    }
}
