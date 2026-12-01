package com.bumptech.glide.load.data;

import com.baidu.p055ar.C3091e0;
import com.qix.library.command.CommandCode;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C8220g extends FilterInputStream {

    /* JADX INFO: renamed from: c */
    public static final byte[] f39866c;

    /* JADX INFO: renamed from: d */
    public static final int f39867d;

    /* JADX INFO: renamed from: e */
    public static final int f39868e;

    /* JADX INFO: renamed from: a */
    public final byte f39869a;

    /* JADX INFO: renamed from: b */
    public int f39870b;

    static {
        byte[] bArr = {-1, CommandCode.COMMAND_RET_CHATAI_VSTREAM, 0, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SEND_STOCK_CONTENT, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f39866c = bArr;
        int length = bArr.length;
        f39867d = length;
        f39868e = length + 2;
    }

    public C8220g(InputStream inputStream, int i10) {
        super(inputStream);
        if (i10 < -1 || i10 > 8) {
            C3091e0.m13616a("Cannot add invalid orientation: ", i10);
            throw null;
        }
        this.f39869a = (byte) i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        int i13 = this.f39870b;
        int i14 = f39868e;
        if (i13 > i14) {
            i12 = super.read(bArr, i10, i11);
        } else if (i13 == i14) {
            bArr[i10] = this.f39869a;
            i12 = 1;
        } else if (i13 < 2) {
            i12 = super.read(bArr, i10, 2 - i13);
        } else {
            int iMin = Math.min(i14 - i13, i11);
            System.arraycopy(f39866c, this.f39870b - 2, bArr, i10, iMin);
            i12 = iMin;
        }
        if (i12 > 0) {
            this.f39870b += i12;
        }
        return i12;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j10) throws IOException {
        long jSkip = super.skip(j10);
        if (jSkip > 0) {
            this.f39870b = (int) (((long) this.f39870b) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i10;
        int i11;
        int i12 = this.f39870b;
        if (i12 < 2 || i12 > (i11 = f39868e)) {
            i10 = super.read();
        } else if (i12 == i11) {
            i10 = this.f39869a;
        } else {
            i10 = f39866c[i12 - 2] & 255;
        }
        if (i10 != -1) {
            this.f39870b++;
        }
        return i10;
    }
}
