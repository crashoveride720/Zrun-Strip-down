package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.du */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC11864du {
    /* JADX INFO: renamed from: a */
    public abstract int mo65029a(byte[] bArr, int i10, int i11) throws C11865dv;

    /* JADX INFO: renamed from: a */
    public void mo65035a(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo65030a();

    /* JADX INFO: renamed from: b */
    public abstract void mo65031b() throws C11865dv;

    /* JADX INFO: renamed from: b */
    public void m65042b(byte[] bArr) throws C11865dv {
        mo65032b(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo65032b(byte[] bArr, int i10, int i11) throws C11865dv;

    /* JADX INFO: renamed from: c */
    public abstract void mo65033c();

    /* JADX INFO: renamed from: d */
    public int m65043d(byte[] bArr, int i10, int i11) throws C11865dv {
        int i12 = 0;
        while (i12 < i11) {
            int iMo65029a = mo65029a(bArr, i10 + i12, i11 - i12);
            if (iMo65029a <= 0) {
                throw new C11865dv("Cannot read. Remote side has closed. Tried to read " + i11 + " bytes, but only got " + i12 + " bytes. (This is often indicative of an internal error on the server side. Please check your server logs.)");
            }
            i12 += iMo65029a;
        }
        return i12;
    }

    /* JADX INFO: renamed from: f */
    public byte[] mo65039f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public int mo65040g() {
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public int mo65041h() {
        return -1;
    }

    /* JADX INFO: renamed from: i */
    public boolean m65044i() {
        return mo65030a();
    }

    /* JADX INFO: renamed from: d */
    public void mo65034d() throws C11865dv {
    }
}
