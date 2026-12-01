package com.baidu.p057b.p058a;

import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.b.a.a */
/* JADX INFO: loaded from: classes.dex */
public class C3519a {

    /* JADX INFO: renamed from: a */
    AbstractC3525g[] f16265a = {new C3526h(8, 0), new C3528j(0, 1), new C3528j(1, 1), new C3526h(7, 1)};

    /* JADX INFO: renamed from: a */
    public byte[] m15241a(byte[] bArr) {
        C3524f c3524f = new C3524f();
        byte[] bArrM15269a = C3521c.m15269a(bArr, bArr.length + ((this.f16265a.length + 1) * C3524f.f16271a));
        C3521c.m15268a(bArrM15269a, c3524f.m15281a(), bArr.length);
        int i10 = 0;
        while (true) {
            AbstractC3525g[] abstractC3525gArr = this.f16265a;
            if (i10 >= abstractC3525gArr.length) {
                return Arrays.copyOf(c3524f.m15281a(), C3524f.f16271a);
            }
            AbstractC3525g abstractC3525g = abstractC3525gArr[i10];
            i10++;
            int length = bArr.length + (C3524f.f16271a * i10);
            c3524f.m15280a(abstractC3525g.mo15283a(bArrM15269a, 0, length), abstractC3525g.m15282a(), abstractC3525g.m15284b(), abstractC3525g.m15285c());
            C3521c.m15268a(bArrM15269a, c3524f.m15281a(), length);
        }
    }
}
