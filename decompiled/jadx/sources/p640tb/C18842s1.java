package p640tb;

import android.os.Bundle;
import p416jg.C14888k;
import p456ld.C15678a;

/* JADX INFO: renamed from: tb.s1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18842s1 extends AbstractC18868y2 {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC18790i.a<C18842s1> f95760d = new InterfaceC18790i.a() { // from class: tb.r1
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C18842s1.m91586e(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final boolean f95761b;

    /* JADX INFO: renamed from: c */
    public final boolean f95762c;

    public C18842s1() {
        this.f95761b = false;
        this.f95762c = false;
    }

    /* JADX INFO: renamed from: c */
    private static String m91584c(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: renamed from: e */
    public static C18842s1 m91586e(Bundle bundle) {
        C15678a.m80389a(bundle.getInt(m91584c(0), -1) == 0);
        return bundle.getBoolean(m91584c(1), false) ? new C18842s1(bundle.getBoolean(m91584c(2), false)) : new C18842s1();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C18842s1)) {
            return false;
        }
        C18842s1 c18842s1 = (C18842s1) obj;
        return this.f95762c == c18842s1.f95762c && this.f95761b == c18842s1.f95761b;
    }

    public int hashCode() {
        return C14888k.m77277b(Boolean.valueOf(this.f95761b), Boolean.valueOf(this.f95762c));
    }

    public C18842s1(boolean z10) {
        this.f95761b = true;
        this.f95762c = z10;
    }
}
