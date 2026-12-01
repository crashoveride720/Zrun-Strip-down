package p640tb;

import android.os.Bundle;

/* JADX INFO: renamed from: tb.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C18825p implements InterfaceC18790i {

    /* JADX INFO: renamed from: d */
    public static final C18825p f95679d = new C18825p(0, 0, 0);

    /* JADX INFO: renamed from: e */
    public static final InterfaceC18790i.a<C18825p> f95680e = new InterfaceC18790i.a() { // from class: tb.o
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C18825p.m91492a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f95681a;

    /* JADX INFO: renamed from: b */
    public final int f95682b;

    /* JADX INFO: renamed from: c */
    public final int f95683c;

    public C18825p(int i10, int i11, int i12) {
        this.f95681a = i10;
        this.f95682b = i11;
        this.f95683c = i12;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C18825p m91492a(Bundle bundle) {
        return new C18825p(bundle.getInt(m91493b(0), 0), bundle.getInt(m91493b(1), 0), bundle.getInt(m91493b(2), 0));
    }

    /* JADX INFO: renamed from: b */
    private static String m91493b(int i10) {
        return Integer.toString(i10, 36);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18825p)) {
            return false;
        }
        C18825p c18825p = (C18825p) obj;
        return this.f95681a == c18825p.f95681a && this.f95682b == c18825p.f95682b && this.f95683c == c18825p.f95683c;
    }

    public int hashCode() {
        return ((((527 + this.f95681a) * 31) + this.f95682b) * 31) + this.f95683c;
    }
}
