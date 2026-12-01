package org.bouncycastle.asn1;

import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
abstract class LimitedInputStream extends InputStream {
    protected final InputStream _in;
    private int _limit;

    public LimitedInputStream(InputStream inputStream, int i10) {
        this._in = inputStream;
        this._limit = i10;
    }

    public int getLimit() {
        return this._limit;
    }

    public void setParentEofDetect(boolean z10) {
        InputStream inputStream = this._in;
        if (inputStream instanceof IndefiniteLengthInputStream) {
            ((IndefiniteLengthInputStream) inputStream).setEofOn00(z10);
        }
    }
}
