package com.baidu.navisdk.module.abtest;

import com.baidu.navisdk.module.abtest.model.AbstractC4942k;
import com.baidu.navisdk.module.abtest.model.C4932a;
import com.baidu.navisdk.module.abtest.model.C4933b;
import com.baidu.navisdk.module.abtest.model.C4934c;
import com.baidu.navisdk.module.abtest.model.C4935d;
import com.baidu.navisdk.module.abtest.model.C4936e;
import com.baidu.navisdk.module.abtest.model.C4937f;
import com.baidu.navisdk.module.abtest.model.C4938g;
import com.baidu.navisdk.module.abtest.model.C4939h;
import com.baidu.navisdk.module.abtest.model.C4940i;
import com.baidu.navisdk.module.abtest.model.C4941j;
import com.baidu.navisdk.module.abtest.model.C4943l;
import com.baidu.navisdk.module.statistics.abtest.AbstractC5337a;

/* JADX INFO: renamed from: com.baidu.navisdk.module.abtest.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4930a {
    /* JADX INFO: renamed from: a */
    public static AbstractC4942k m22582a(int i10, AbstractC5337a abstractC5337a) {
        if (i10 == 2) {
            return new C4937f(abstractC5337a);
        }
        if (i10 == 3) {
            return new C4941j(abstractC5337a);
        }
        if (i10 == 4) {
            return new C4943l(abstractC5337a);
        }
        if (i10 == 5) {
            return new C4935d(abstractC5337a);
        }
        if (i10 == 7) {
            return new C4936e(abstractC5337a);
        }
        if (i10 == 9) {
            return new C4933b(abstractC5337a);
        }
        if (i10 == 13) {
            return new C4938g(abstractC5337a);
        }
        if (i10 == 14) {
            return new C4932a(abstractC5337a);
        }
        if (i10 != 16) {
            return i10 != 17 ? new C4934c(i10, abstractC5337a) : new C4939h(abstractC5337a);
        }
        return new C4940i(abstractC5337a);
    }
}
