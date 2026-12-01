package p438kd;

import java.io.FileNotFoundException;
import java.io.IOException;
import p640tb.C18798j2;

/* JADX INFO: renamed from: kd.z */
/* JADX INFO: loaded from: classes3.dex */
public class C15329z implements InterfaceC15299d0 {

    /* JADX INFO: renamed from: a */
    public final int f82889a;

    public C15329z(int i10) {
        this.f82889a = i10;
    }

    @Override // p438kd.InterfaceC15299d0
    /* JADX INFO: renamed from: a */
    public int mo79154a(int i10) {
        int i11 = this.f82889a;
        if (i11 == -1) {
            return i10 == 7 ? 6 : 3;
        }
        return i11;
    }

    @Override // p438kd.InterfaceC15299d0
    /* JADX INFO: renamed from: c */
    public long mo79156c(InterfaceC15299d0.a aVar) {
        IOException iOException = aVar.f82716c;
        if ((iOException instanceof C18798j2) || (iOException instanceof FileNotFoundException) || (iOException instanceof InterfaceC15295b0.a) || (iOException instanceof C15301e0.h) || C15318o.m79221a(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((aVar.f82717d - 1) * 1000, 5000);
    }

    public C15329z() {
        this(-1);
    }
}
