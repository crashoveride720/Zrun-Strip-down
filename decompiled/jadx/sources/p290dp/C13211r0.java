package p290dp;

import bo.InterfaceC2018i;
import p766yo.InterfaceC20927z2;

/* JADX INFO: renamed from: dp.r0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C13211r0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2018i f74330a;

    /* JADX INFO: renamed from: b */
    public final Object[] f74331b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20927z2<Object>[] f74332c;

    /* JADX INFO: renamed from: d */
    public int f74333d;

    public C13211r0(InterfaceC2018i interfaceC2018i, int i10) {
        this.f74330a = interfaceC2018i;
        this.f74331b = new Object[i10];
        this.f74332c = new InterfaceC20927z2[i10];
    }

    /* JADX INFO: renamed from: a */
    public final void m70962a(InterfaceC20927z2<?> interfaceC20927z2, Object obj) {
        Object[] objArr = this.f74331b;
        int i10 = this.f74333d;
        objArr[i10] = obj;
        InterfaceC20927z2<Object>[] interfaceC20927z2Arr = this.f74332c;
        this.f74333d = i10 + 1;
        interfaceC20927z2.getClass();
        interfaceC20927z2Arr[i10] = interfaceC20927z2;
    }

    /* JADX INFO: renamed from: b */
    public final void m70963b(InterfaceC2018i interfaceC2018i) {
        int length = this.f74332c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            InterfaceC20927z2<Object> interfaceC20927z2 = this.f74332c[length];
            interfaceC20927z2.getClass();
            interfaceC20927z2.mo70904m(interfaceC2018i, this.f74331b[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }
}
