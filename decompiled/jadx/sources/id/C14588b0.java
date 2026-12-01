package id;

import p456ld.C15703m0;
import p640tb.C18759b3;
import p640tb.C18834q3;

/* JADX INFO: renamed from: id.b0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14588b0 {

    /* JADX INFO: renamed from: a */
    public final int f79856a;

    /* JADX INFO: renamed from: b */
    public final C18759b3[] f79857b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC14603q[] f79858c;

    /* JADX INFO: renamed from: d */
    public final C18834q3 f79859d;

    /* JADX INFO: renamed from: e */
    public final Object f79860e;

    public C14588b0(C18759b3[] c18759b3Arr, InterfaceC14603q[] interfaceC14603qArr, C18834q3 c18834q3, Object obj) {
        this.f79857b = c18759b3Arr;
        this.f79858c = (InterfaceC14603q[]) interfaceC14603qArr.clone();
        this.f79859d = c18834q3;
        this.f79860e = obj;
        this.f79856a = c18759b3Arr.length;
    }

    /* JADX INFO: renamed from: a */
    public boolean m75939a(C14588b0 c14588b0) {
        if (c14588b0 == null || c14588b0.f79858c.length != this.f79858c.length) {
            return false;
        }
        for (int i10 = 0; i10 < this.f79858c.length; i10++) {
            if (!m75940b(c14588b0, i10)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m75940b(C14588b0 c14588b0, int i10) {
        return c14588b0 != null && C15703m0.m80620c(this.f79857b[i10], c14588b0.f79857b[i10]) && C15703m0.m80620c(this.f79858c[i10], c14588b0.f79858c[i10]);
    }

    /* JADX INFO: renamed from: c */
    public boolean m75941c(int i10) {
        return this.f79857b[i10] != null;
    }
}
