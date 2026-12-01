package p384i3;

import java.io.FileNotFoundException;
import java.io.IOException;
import p567q2.C17555d0;
import p671v2.C19186j;
import p671v2.C19195s;

/* JADX INFO: renamed from: i3.i */
/* JADX INFO: loaded from: classes.dex */
public class C14471i implements InterfaceC14472j {

    /* JADX INFO: renamed from: a */
    public final int f79549a;

    public C14471i(int i10) {
        this.f79549a = i10;
    }

    @Override // p384i3.InterfaceC14472j
    /* JADX INFO: renamed from: a */
    public int mo75733a(int i10) {
        int i11 = this.f79549a;
        if (i11 == -1) {
            return i10 == 7 ? 6 : 3;
        }
        return i11;
    }

    @Override // p384i3.InterfaceC14472j
    /* JADX INFO: renamed from: c */
    public long mo75734c(InterfaceC14472j.a aVar) {
        IOException iOException = aVar.f79552c;
        if ((iOException instanceof C17555d0) || (iOException instanceof FileNotFoundException) || (iOException instanceof C19195s) || (iOException instanceof C14474l.h) || C19186j.m92683a(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((aVar.f79553d - 1) * 1000, 5000);
    }

    public C14471i() {
        this(-1);
    }
}
