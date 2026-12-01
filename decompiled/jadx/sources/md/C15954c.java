package md;

import android.os.Bundle;
import java.util.Arrays;
import p640tb.InterfaceC18790i;

/* JADX INFO: renamed from: md.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C15954c implements InterfaceC18790i {

    /* JADX INFO: renamed from: f */
    public static final InterfaceC18790i.a<C15954c> f84493f = new InterfaceC18790i.a() { // from class: md.b
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C15954c.m81465a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f84494a;

    /* JADX INFO: renamed from: b */
    public final int f84495b;

    /* JADX INFO: renamed from: c */
    public final int f84496c;

    /* JADX INFO: renamed from: d */
    public final byte[] f84497d;

    /* JADX INFO: renamed from: e */
    public int f84498e;

    public C15954c(int i10, int i11, int i12, byte[] bArr) {
        this.f84494a = i10;
        this.f84495b = i11;
        this.f84496c = i12;
        this.f84497d = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C15954c m81465a(Bundle bundle) {
        return new C15954c(bundle.getInt(m81468d(0), -1), bundle.getInt(m81468d(1), -1), bundle.getInt(m81468d(2), -1), bundle.getByteArray(m81468d(3)));
    }

    /* JADX INFO: renamed from: b */
    public static int m81466b(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 9) {
            return (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : -1;
        }
        return 6;
    }

    /* JADX INFO: renamed from: c */
    public static int m81467c(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 16) {
            return 6;
        }
        if (i10 != 18) {
            return (i10 == 6 || i10 == 7) ? 3 : -1;
        }
        return 7;
    }

    /* JADX INFO: renamed from: d */
    private static String m81468d(int i10) {
        return Integer.toString(i10, 36);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C15954c.class == obj.getClass()) {
            C15954c c15954c = (C15954c) obj;
            if (this.f84494a == c15954c.f84494a && this.f84495b == c15954c.f84495b && this.f84496c == c15954c.f84496c && Arrays.equals(this.f84497d, c15954c.f84497d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f84498e == 0) {
            this.f84498e = ((((((527 + this.f84494a) * 31) + this.f84495b) * 31) + this.f84496c) * 31) + Arrays.hashCode(this.f84497d);
        }
        return this.f84498e;
    }

    public String toString() {
        int i10 = this.f84494a;
        int i11 = this.f84495b;
        int i12 = this.f84496c;
        boolean z10 = this.f84497d != null;
        StringBuilder sb2 = new StringBuilder(55);
        sb2.append("ColorInfo(");
        sb2.append(i10);
        sb2.append(", ");
        sb2.append(i11);
        sb2.append(", ");
        sb2.append(i12);
        sb2.append(", ");
        sb2.append(z10);
        sb2.append(")");
        return sb2.toString();
    }
}
