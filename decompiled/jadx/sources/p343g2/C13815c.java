package p343g2;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: g2.c */
/* JADX INFO: loaded from: classes.dex */
public class C13815c {

    /* JADX INFO: renamed from: a */
    public int f76780a;

    /* JADX INFO: renamed from: b */
    public ByteBuffer f76781b;

    /* JADX INFO: renamed from: c */
    public int f76782c;

    /* JADX INFO: renamed from: d */
    public int f76783d;

    /* JADX INFO: renamed from: e */
    public AbstractC13816d f76784e = AbstractC13816d.m73313a();

    /* JADX INFO: renamed from: a */
    public int m73308a(int i10) {
        return i10 + this.f76781b.getInt(i10);
    }

    /* JADX INFO: renamed from: b */
    public int m73309b(int i10) {
        if (i10 < this.f76783d) {
            return this.f76781b.getShort(this.f76782c + i10);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public void m73310c(int i10, ByteBuffer byteBuffer) {
        this.f76781b = byteBuffer;
        if (byteBuffer == null) {
            this.f76780a = 0;
            this.f76782c = 0;
            this.f76783d = 0;
        } else {
            this.f76780a = i10;
            int i11 = i10 - byteBuffer.getInt(i10);
            this.f76782c = i11;
            this.f76783d = this.f76781b.getShort(i11);
        }
    }

    /* JADX INFO: renamed from: d */
    public int m73311d(int i10) {
        int i11 = i10 + this.f76780a;
        return i11 + this.f76781b.getInt(i11) + 4;
    }

    /* JADX INFO: renamed from: e */
    public int m73312e(int i10) {
        int i11 = i10 + this.f76780a;
        return this.f76781b.getInt(i11 + this.f76781b.getInt(i11));
    }
}
