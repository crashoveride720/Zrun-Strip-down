package p614rp;

import java.io.RandomAccessFile;

/* JADX INFO: renamed from: rp.a0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C18207a0 extends AbstractC18245q {

    /* JADX INFO: renamed from: e */
    public final RandomAccessFile f93319e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18207a0(boolean z10, RandomAccessFile randomAccessFile) {
        super(z10);
        randomAccessFile.getClass();
        this.f93319e = randomAccessFile;
    }

    @Override // p614rp.AbstractC18245q
    /* JADX INFO: renamed from: k */
    public synchronized void mo88514k() {
        this.f93319e.close();
    }

    @Override // p614rp.AbstractC18245q
    /* JADX INFO: renamed from: l */
    public synchronized int mo88515l(long j10, byte[] bArr, int i10, int i11) {
        bArr.getClass();
        this.f93319e.seek(j10);
        int i12 = 0;
        while (i12 < i11) {
            int i13 = this.f93319e.read(bArr, i10, i11 - i12);
            if (i13 == -1) {
                if (i12 != 0) {
                    break;
                }
                return -1;
            }
            i12 += i13;
        }
        return i12;
    }

    @Override // p614rp.AbstractC18245q
    /* JADX INFO: renamed from: m */
    public synchronized long mo88516m() {
        return this.f93319e.length();
    }
}
