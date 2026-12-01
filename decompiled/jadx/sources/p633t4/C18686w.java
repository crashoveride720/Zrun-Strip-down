package p633t4;

import java.util.Arrays;
import p631t2.C18598a;

/* JADX INFO: renamed from: t4.w */
/* JADX INFO: loaded from: classes.dex */
public final class C18686w {

    /* JADX INFO: renamed from: a */
    public final int f94974a;

    /* JADX INFO: renamed from: b */
    public boolean f94975b;

    /* JADX INFO: renamed from: c */
    public boolean f94976c;

    /* JADX INFO: renamed from: d */
    public byte[] f94977d;

    /* JADX INFO: renamed from: e */
    public int f94978e;

    public C18686w(int i10, int i11) {
        this.f94974a = i10;
        byte[] bArr = new byte[i11 + 3];
        this.f94977d = bArr;
        bArr[2] = 1;
    }

    /* JADX INFO: renamed from: a */
    public void m90700a(byte[] bArr, int i10, int i11) {
        if (this.f94975b) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f94977d;
            int length = bArr2.length;
            int i13 = this.f94978e;
            if (length < i13 + i12) {
                this.f94977d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
            }
            System.arraycopy(bArr, i10, this.f94977d, this.f94978e, i12);
            this.f94978e += i12;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m90701b(int i10) {
        if (!this.f94975b) {
            return false;
        }
        this.f94978e -= i10;
        this.f94975b = false;
        this.f94976c = true;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m90702c() {
        return this.f94976c;
    }

    /* JADX INFO: renamed from: d */
    public void m90703d() {
        this.f94975b = false;
        this.f94976c = false;
    }

    /* JADX INFO: renamed from: e */
    public void m90704e(int i10) {
        C18598a.m90018g(!this.f94975b);
        boolean z10 = i10 == this.f94974a;
        this.f94975b = z10;
        if (z10) {
            this.f94978e = 3;
            this.f94976c = false;
        }
    }
}
