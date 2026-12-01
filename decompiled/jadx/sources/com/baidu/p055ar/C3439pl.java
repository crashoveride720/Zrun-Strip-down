package com.baidu.p055ar;

import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.zip.GZIPOutputStream;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.ar.pl */
/* JADX INFO: loaded from: classes.dex */
public class C3439pl {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* JADX INFO: renamed from: JB */
    private static final byte[] f15950JB = {CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_GET_NOTIFY_STATE, 68, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_QUERY_QR_CODE, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 77, 78, 79, CommandCode.COMMAND_SEND_CONTACTS, 81, CommandCode.COMMAND_GET_CONTACTS, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 87, 88, 89, 90, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_REQ_UNBIND, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, 117, 118, 119, 120, 121, 122, 48, 49, 50, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_BF_DATA, 57, CommandCode.COMMAND_SEND_WEATHER, 47};

    /* JADX INFO: renamed from: JC */
    private static final byte[] f15951JC = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_BF_DATA, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_MEITUAN, 25, -9, -9, -9, -9, -9, -9, 26, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_SET_SPORT_MODE, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_RET_HR_DATA, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_SEND_WEATHER, 44, CommandCode.COMMAND_REQ_SPORT_DATA, 46, 47, 48, 49, 50, CommandCode.COMMAND_REQ_TEMP_TEST, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: JD */
    private static final byte[] f15952JD = {CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_GET_NOTIFY_STATE, 68, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_QUERY_QR_CODE, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 77, 78, 79, CommandCode.COMMAND_SEND_CONTACTS, 81, CommandCode.COMMAND_GET_CONTACTS, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 87, 88, 89, 90, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_REQ_UNBIND, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, 117, 118, 119, 120, 121, 122, 48, 49, 50, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_BF_DATA, 57, CommandCode.COMMAND_REQ_SPORT_DATA, 95};

    /* JADX INFO: renamed from: JE */
    private static final byte[] f15953JE = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_BF_DATA, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_MEITUAN, 25, -9, -9, -9, -9, 63, -9, 26, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_SET_SPORT_MODE, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_RET_HR_DATA, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_SEND_WEATHER, 44, CommandCode.COMMAND_REQ_SPORT_DATA, 46, 47, 48, 49, 50, CommandCode.COMMAND_REQ_TEMP_TEST, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: JF */
    private static final byte[] f15954JF = {CommandCode.COMMAND_REQ_SPORT_DATA, 48, 49, 50, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_BF_DATA, 57, CommandCode.COMMAND_SEND_NOTIFY, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_GET_NOTIFY_STATE, 68, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_SEND_NEWS_CONTENT, CommandCode.COMMAND_QUERY_QR_CODE, CommandCode.COMMAND_BIND_QR_CODE, CommandCode.COMMAND_GET_VIDEO_DIAL_INFO, CommandCode.COMMAND_GET_VIDEO_ALTITUDE, CommandCode.COMMAND_MASSIVE_DIAL_INFO, CommandCode.COMMAND_OPERATE_MASSIVE_DIAL, 77, 78, 79, CommandCode.COMMAND_SEND_CONTACTS, 81, CommandCode.COMMAND_GET_CONTACTS, CommandCode.COMMAND_SHAVE_SWITCH, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_GET_SOS_MAX_COUNT, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, 87, 88, 89, 90, 95, CommandCode.COMMAND_RET_BIND, CommandCode.COMMAND_REQ_UNBIND, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO, CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE, 117, 118, 119, 120, 121, 122};

    /* JADX INFO: renamed from: JG */
    private static final byte[] f15955JG = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 0, -9, -9, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, -9, -9, -9, -1, -9, -9, -9, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_MEITUAN, 25, 26, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_SET_SPORT_MODE, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_RET_HR_DATA, -9, -9, -9, -9, CommandCode.COMMAND_RET_PRESSURE_DATA, -9, CommandCode.COMMAND_RET_OXYGEN_DATA, CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_SEND_WEATHER, 44, CommandCode.COMMAND_REQ_SPORT_DATA, 46, 47, 48, 49, 50, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_BF_DATA, 57, 58, 59, 60, 61, 62, 63, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    private C3439pl() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static int m15002a(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        int i13;
        int i14;
        if (bArr == null) {
            C16412h0.m82600a("Source array was null.");
            return 0;
        }
        if (bArr2 == null) {
            C16412h0.m82600a("Destination array was null.");
            return 0;
        }
        if (i10 < 0 || (i13 = i10 + 3) >= bArr.length) {
            C3050d0.m13405a("Source array with length %d cannot have offset of %d and still process four bytes.", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i10)});
            return 0;
        }
        if (i11 < 0 || (i14 = i11 + 2) >= bArr2.length) {
            C3050d0.m13405a("Destination array with length %d cannot have offset of %d and still store three bytes.", new Object[]{Integer.valueOf(bArr2.length), Integer.valueOf(i11)});
            return 0;
        }
        byte[] bArrM15007ai = m15007ai(i12);
        byte b10 = bArr[i10 + 2];
        if (b10 == 61) {
            bArr2[i11] = (byte) ((((bArrM15007ai[bArr[i10 + 1]] & 255) << 12) | ((bArrM15007ai[bArr[i10]] & 255) << 18)) >>> 16);
            return 1;
        }
        byte b11 = bArr[i13];
        if (b11 == 61) {
            int i15 = ((bArrM15007ai[bArr[i10 + 1]] & 255) << 12) | ((bArrM15007ai[bArr[i10]] & 255) << 18) | ((bArrM15007ai[b10] & 255) << 6);
            bArr2[i11] = (byte) (i15 >>> 16);
            bArr2[i11 + 1] = (byte) (i15 >>> 8);
            return 2;
        }
        int i16 = ((bArrM15007ai[bArr[i10 + 1]] & 255) << 12) | ((bArrM15007ai[bArr[i10]] & 255) << 18) | ((bArrM15007ai[b10] & 255) << 6) | (bArrM15007ai[b11] & 255);
        bArr2[i11] = (byte) (i16 >> 16);
        bArr2[i11 + 1] = (byte) (i16 >> 8);
        bArr2[i14] = (byte) i16;
        return 3;
    }

    /* JADX INFO: renamed from: ah */
    private static final byte[] m15006ah(int i10) {
        if ((i10 & 16) == 16) {
            return f15952JD;
        }
        return (i10 & 32) == 32 ? f15954JF : f15950JB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ai */
    public static final byte[] m15007ai(int i10) {
        if ((i10 & 16) == 16) {
            return f15953JE;
        }
        return (i10 & 32) == 32 ? f15955JG : f15951JC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX INFO: renamed from: b */
    public static byte[] m15010b(byte[] bArr, int i10, int i11, int i12) throws Throwable {
        a aVar;
        byte[] bArr2 = bArr;
        if (bArr2 == null) {
            C16412h0.m82600a("Cannot serialize a null array.");
            return null;
        }
        if (i10 < 0) {
            C3091e0.m13616a("Cannot have negative offset: ", i10);
            return null;
        }
        if (i11 < 0) {
            C3091e0.m13616a("Cannot have length offset: ", i11);
            return null;
        }
        int i13 = i10 + i11;
        ByteArrayOutputStream length = bArr2.length;
        if (i13 > length) {
            C3050d0.m13405a("Cannot have offset of %d and length of %d with array of length %d", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(bArr2.length)});
            return null;
        }
        if ((i12 & 2) == 0) {
            boolean z10 = (i12 & 8) != 0;
            int i14 = ((i11 / 3) * 4) + (i11 % 3 > 0 ? 4 : 0);
            if (z10) {
                i14 += i14 / 76;
            }
            int i15 = i14;
            byte[] bArr3 = new byte[i15];
            int i16 = i11 - 2;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            while (i18 < i16) {
                m15004a(bArr2, i18 + i10, 3, bArr3, i17, i12);
                i19 += 4;
                if (z10 && i19 >= 76) {
                    bArr3[i17 + 4] = 10;
                    i17++;
                    i19 = 0;
                }
                i18 += 3;
                i17 += 4;
                bArr2 = bArr;
            }
            if (i18 < i11) {
                m15004a(bArr, i18 + i10, i11 - i18, bArr3, i17, i12);
                i17 += 4;
            }
            if (i17 > i15 - 1) {
                return bArr3;
            }
            byte[] bArr4 = new byte[i17];
            System.arraycopy(bArr3, 0, bArr4, 0, i17);
            return bArr4;
        }
        GZIPOutputStream gZIPOutputStream = null;
        try {
            try {
                length = new ByteArrayOutputStream();
                try {
                    aVar = new a(length, i12 | 1);
                    try {
                        GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(aVar);
                        try {
                            gZIPOutputStream2.write(bArr2, i10, i11);
                            gZIPOutputStream2.close();
                            try {
                                gZIPOutputStream2.close();
                            } catch (Exception unused) {
                            }
                            try {
                                aVar.close();
                            } catch (Exception unused2) {
                            }
                            try {
                                length.close();
                            } catch (Exception unused3) {
                            }
                            return length.toByteArray();
                        } catch (IOException e10) {
                            throw e10;
                        } catch (Throwable th2) {
                            th = th2;
                            gZIPOutputStream = gZIPOutputStream2;
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (Exception unused4) {
                                }
                            }
                            if (aVar != null) {
                                try {
                                    aVar.close();
                                } catch (Exception unused5) {
                                }
                            }
                            if (length == 0) {
                                throw th;
                            }
                            try {
                                length.close();
                                throw th;
                            } catch (Exception unused6) {
                                throw th;
                            }
                        }
                    } catch (IOException e11) {
                        throw e11;
                    }
                } catch (IOException e12) {
                    throw e12;
                } catch (Throwable th3) {
                    th = th3;
                    aVar = null;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (IOException e13) {
            length = 0;
            aVar = null;
            throw e13;
        } catch (Throwable th5) {
            th = th5;
            length = 0;
            aVar = null;
        }
    }

    /* JADX INFO: renamed from: u */
    public static String m15012u(byte[] bArr) {
        try {
            return m15003a(bArr, 0, bArr.length, 0);
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.pl$a */
    public static class a extends FilterOutputStream {

        /* JADX INFO: renamed from: JH */
        private boolean f15956JH;

        /* JADX INFO: renamed from: JI */
        private int f15957JI;

        /* JADX INFO: renamed from: JJ */
        private int f15958JJ;

        /* JADX INFO: renamed from: JK */
        private boolean f15959JK;

        /* JADX INFO: renamed from: JL */
        private byte[] f15960JL;

        /* JADX INFO: renamed from: JM */
        private boolean f15961JM;

        /* JADX INFO: renamed from: JN */
        private int f15962JN;

        /* JADX INFO: renamed from: JO */
        private byte[] f15963JO;
        private byte[] buffer;
        private int position;

        public a(OutputStream outputStream, int i10) {
            super(outputStream);
            this.f15959JK = (i10 & 8) != 0;
            boolean z10 = (i10 & 1) != 0;
            this.f15956JH = z10;
            int i11 = z10 ? 3 : 4;
            this.f15957JI = i11;
            this.buffer = new byte[i11];
            this.position = 0;
            this.f15958JJ = 0;
            this.f15961JM = false;
            this.f15960JL = new byte[4];
            this.f15962JN = i10;
            this.f15963JO = C3439pl.m15007ai(i10);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            m15013jQ();
            super.close();
            this.buffer = null;
            ((FilterOutputStream) this).out = null;
        }

        /* JADX INFO: renamed from: jQ */
        public void m15013jQ() throws IOException {
            int i10 = this.position;
            if (i10 > 0) {
                if (!this.f15956JH) {
                    C2923a0.m12816a("Base64 input not properly padded.");
                } else {
                    ((FilterOutputStream) this).out.write(C3439pl.m15005a(this.f15960JL, this.buffer, i10, this.f15962JN));
                    this.position = 0;
                }
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i10) throws IOException {
            if (this.f15961JM) {
                ((FilterOutputStream) this).out.write(i10);
                return;
            }
            if (this.f15956JH) {
                byte[] bArr = this.buffer;
                int i11 = this.position;
                int i12 = i11 + 1;
                this.position = i12;
                bArr[i11] = (byte) i10;
                int i13 = this.f15957JI;
                if (i12 >= i13) {
                    ((FilterOutputStream) this).out.write(C3439pl.m15005a(this.f15960JL, bArr, i13, this.f15962JN));
                    int i14 = this.f15958JJ + 4;
                    this.f15958JJ = i14;
                    if (this.f15959JK && i14 >= 76) {
                        ((FilterOutputStream) this).out.write(10);
                        this.f15958JJ = 0;
                    }
                    this.position = 0;
                    return;
                }
                return;
            }
            byte b10 = this.f15963JO[i10 & 127];
            if (b10 <= -5) {
                if (b10 == -5) {
                    return;
                }
                C2923a0.m12816a("Invalid character in Base64 data.");
                return;
            }
            byte[] bArr2 = this.buffer;
            int i15 = this.position;
            int i16 = i15 + 1;
            this.position = i16;
            bArr2[i15] = (byte) i10;
            if (i16 >= this.f15957JI) {
                ((FilterOutputStream) this).out.write(this.f15960JL, 0, C3439pl.m15002a(bArr2, 0, this.f15960JL, 0, this.f15962JN));
                this.position = 0;
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            if (this.f15961JM) {
                ((FilterOutputStream) this).out.write(bArr, i10, i11);
                return;
            }
            for (int i12 = 0; i12 < i11; i12++) {
                write(bArr[i10 + i12]);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m15003a(byte[] bArr, int i10, int i11, int i12) throws Throwable {
        byte[] bArrM15010b = m15010b(bArr, i10, i11, i12);
        try {
            return new String(bArrM15010b, "US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArrM15010b);
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m15004a(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13) {
        byte[] bArrM15006ah = m15006ah(i13);
        int i14 = (i11 > 0 ? (bArr[i10] << BTConstants.NOTIFY_TYPE_MEITUAN) >>> 8 : 0) | (i11 > 1 ? (bArr[i10 + 1] << BTConstants.NOTIFY_TYPE_MEITUAN) >>> 16 : 0) | (i11 > 2 ? (bArr[i10 + 2] << BTConstants.NOTIFY_TYPE_MEITUAN) >>> 24 : 0);
        if (i11 == 1) {
            bArr2[i12] = bArrM15006ah[i14 >>> 18];
            bArr2[i12 + 1] = bArrM15006ah[(i14 >>> 12) & 63];
            bArr2[i12 + 2] = 61;
            bArr2[i12 + 3] = 61;
            return bArr2;
        }
        if (i11 == 2) {
            bArr2[i12] = bArrM15006ah[i14 >>> 18];
            bArr2[i12 + 1] = bArrM15006ah[(i14 >>> 12) & 63];
            bArr2[i12 + 2] = bArrM15006ah[(i14 >>> 6) & 63];
            bArr2[i12 + 3] = 61;
            return bArr2;
        }
        if (i11 != 3) {
            return bArr2;
        }
        bArr2[i12] = bArrM15006ah[i14 >>> 18];
        bArr2[i12 + 1] = bArrM15006ah[(i14 >>> 12) & 63];
        bArr2[i12 + 2] = bArrM15006ah[(i14 >>> 6) & 63];
        bArr2[i12 + 3] = bArrM15006ah[i14 & 63];
        return bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static byte[] m15005a(byte[] bArr, byte[] bArr2, int i10, int i11) {
        m15004a(bArr2, 0, i10, bArr, 0, i11);
        return bArr;
    }
}
