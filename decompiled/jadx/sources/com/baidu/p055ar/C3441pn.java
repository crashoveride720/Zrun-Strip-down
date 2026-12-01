package com.baidu.p055ar;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: renamed from: com.baidu.ar.pn */
/* JADX INFO: loaded from: classes.dex */
public class C3441pn {

    /* JADX INFO: renamed from: JP */
    private static final CodingErrorAction f15964JP = CodingErrorAction.REPORT;

    /* JADX INFO: renamed from: JQ */
    private static final int[] f15965JQ = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 10, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 3, 3, 11, 6, 6, 6, 5, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 0, 1, 2, 3, 5, 8, 7, 1, 1, 1, 4, 6, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 0, 1, 1, 1, 1, 1, 1, 1, 2, 1, 1, 1, 1, 1, 2, 1, 2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 1, 1, 1, 1, 1, 1, 1, 2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 3, 1, 3, 1, 1, 1, 1, 1, 1, 1, 3, 1, 1, 1, 1, 1, 3, 1, 3, 1, 1, 1, 1, 1, 1, 1, 3, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: b */
    public static String m15015b(byte[] bArr, int i10, int i11) {
        try {
            return new String(bArr, i10, i11, "ASCII");
        } catch (UnsupportedEncodingException e10) {
            throw new C3409oi(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m15016c(ByteBuffer byteBuffer, int i10) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining < i10) {
            return false;
        }
        int i11 = 0;
        while (i10 < iRemaining) {
            int[] iArr = f15965JQ;
            i11 = iArr[(i11 << 4) + 256 + iArr[byteBuffer.get(i10) & 255]];
            if (i11 == 1) {
                return false;
            }
            i10++;
        }
        return true;
    }

    /* JADX INFO: renamed from: cM */
    public static byte[] m15017cM(String str) {
        try {
            return str.getBytes("UTF8");
        } catch (UnsupportedEncodingException e10) {
            throw new C3409oi(e10);
        }
    }

    /* JADX INFO: renamed from: cN */
    public static byte[] m15018cN(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e10) {
            throw new C3409oi(e10);
        }
    }

    /* JADX INFO: renamed from: o */
    public static String m15019o(ByteBuffer byteBuffer) throws C3408oh {
        CharsetDecoder charsetDecoderNewDecoder = Charset.forName("UTF8").newDecoder();
        CodingErrorAction codingErrorAction = f15964JP;
        charsetDecoderNewDecoder.onMalformedInput(codingErrorAction);
        charsetDecoderNewDecoder.onUnmappableCharacter(codingErrorAction);
        try {
            byteBuffer.mark();
            String string = charsetDecoderNewDecoder.decode(byteBuffer).toString();
            byteBuffer.reset();
            return string;
        } catch (CharacterCodingException e10) {
            throw new C3408oh(1007, e10);
        }
    }

    /* JADX INFO: renamed from: p */
    public static boolean m15020p(ByteBuffer byteBuffer) {
        return m15016c(byteBuffer, 0);
    }
}
