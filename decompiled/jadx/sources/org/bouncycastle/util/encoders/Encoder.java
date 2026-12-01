package org.bouncycastle.util.encoders;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public interface Encoder {
    int decode(String str, OutputStream outputStream) throws IOException;

    int decode(byte[] bArr, int i10, int i11, OutputStream outputStream) throws IOException;

    int encode(byte[] bArr, int i10, int i11, OutputStream outputStream) throws IOException;

    int getEncodedLength(int i10);

    int getMaxDecodedLength(int i10);
}
