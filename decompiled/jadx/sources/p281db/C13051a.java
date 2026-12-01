package p281db;

import bb.InterfaceC1572a;

/* JADX INFO: renamed from: db.a */
/* JADX INFO: loaded from: classes3.dex */
public class C13051a implements InterfaceC1572a {
    @Override // bb.InterfaceC1572a
    /* JADX INFO: renamed from: a */
    public String mo8233a(int i10) {
        StringBuilder sb2 = i10 < 10 ? new StringBuilder("0") : new StringBuilder("");
        sb2.append(i10);
        return sb2.toString();
    }

    @Override // bb.InterfaceC1572a
    /* JADX INFO: renamed from: b */
    public String mo8234b(int i10) {
        StringBuilder sb2 = i10 < 10 ? new StringBuilder("0") : new StringBuilder("");
        sb2.append(i10);
        return sb2.toString();
    }

    @Override // bb.InterfaceC1572a
    /* JADX INFO: renamed from: c */
    public String mo8235c(int i10) {
        if (i10 < 1000) {
            i10 += 1000;
        }
        return "" + i10;
    }
}
