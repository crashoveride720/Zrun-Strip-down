package p640tb;

import android.os.Bundle;
import p416jg.C14888k;
import p456ld.C15678a;

/* JADX INFO: renamed from: tb.j3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18799j3 extends AbstractC18868y2 {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC18790i.a<C18799j3> f95419d = new InterfaceC18790i.a() { // from class: tb.i3
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C18799j3.m91189e(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final boolean f95420b;

    /* JADX INFO: renamed from: c */
    public final boolean f95421c;

    public C18799j3() {
        this.f95420b = false;
        this.f95421c = false;
    }

    /* JADX INFO: renamed from: c */
    private static String m91187c(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: renamed from: e */
    public static C18799j3 m91189e(Bundle bundle) {
        C15678a.m80389a(bundle.getInt(m91187c(0), -1) == 3);
        return bundle.getBoolean(m91187c(1), false) ? new C18799j3(bundle.getBoolean(m91187c(2), false)) : new C18799j3();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C18799j3)) {
            return false;
        }
        C18799j3 c18799j3 = (C18799j3) obj;
        return this.f95421c == c18799j3.f95421c && this.f95420b == c18799j3.f95420b;
    }

    public int hashCode() {
        return C14888k.m77277b(Boolean.valueOf(this.f95420b), Boolean.valueOf(this.f95421c));
    }

    public C18799j3(boolean z10) {
        this.f95420b = true;
        this.f95421c = z10;
    }
}
