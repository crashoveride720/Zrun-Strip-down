package com.baidu.navisdk;

import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.function.C4801a;
import com.baidu.navisdk.function.C4804d;
import com.baidu.navisdk.function.C4805e;
import com.baidu.navisdk.function.C4806f;
import com.baidu.navisdk.function.C4807g;
import com.baidu.navisdk.function.C4808h;
import com.baidu.navisdk.function.C4810j;
import com.baidu.navisdk.function.C4811k;
import com.baidu.navisdk.function.C4812l;
import com.baidu.navisdk.function.InterfaceC4809i;

/* JADX INFO: renamed from: com.baidu.navisdk.q */
/* JADX INFO: loaded from: classes2.dex */
public class C6409q {
    /* JADX INFO: renamed from: a */
    public static InterfaceC4809i m31235a(int i10, int i11) {
        if (C4666b.m21047e(i10) instanceof InterfaceC4809i) {
            return (InterfaceC4809i) C4666b.m21047e(i10);
        }
        if (C4627a.m20760i().m20768c()) {
            if (i11 == 2 && i10 == 1) {
                return new C4806f();
            }
            return i10 == 2 ? new C4807g() : new C4805e();
        }
        if (i11 == 7 && i10 == 1) {
            return new C4811k();
        }
        if (i11 == 2 && i10 == 1) {
            return new C4808h();
        }
        if (i11 == 6) {
            return new C4804d();
        }
        if (i10 == 2) {
            return new C4810j();
        }
        return i10 == 3 ? new C4812l() : new C4801a();
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC4809i m31234a(int i10) {
        return m31235a(i10, 1);
    }
}
