package com.baidu.p055ar;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.ar.dy */
/* JADX INFO: loaded from: classes.dex */
public class C3088dy {
    /* JADX WARN: Code duplicated, block: B:45:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0162 A[Catch: IOException -> 0x015e, TRY_LEAVE, TryCatch #8 {IOException -> 0x015e, blocks: (B:42:0x015a, B:46:0x0162), top: B:58:0x015a }] */
    /* JADX WARN: Code duplicated, block: B:58:0x015a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public static C3093eb m13605i(byte[] bArr) throws Throwable {
        C3093eb c3093eb;
        DataInputStream dataInputStream;
        Exception e10;
        DataInputStream dataInputStream2;
        Throwable th2;
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[2];
        ByteArrayInputStream byteArrayInputStream = null;
        DataInputStream dataInputStream3 = null;
        byteArrayInputStream = null;
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            try {
                try {
                    c3093eb = new C3093eb();
                    try {
                        ByteArrayInputStream byteArrayInputStream3 = new ByteArrayInputStream(bArr);
                        try {
                            dataInputStream2 = new DataInputStream(byteArrayInputStream3);
                            try {
                                c3093eb.f14749qi = "" + ((char) dataInputStream2.readByte()) + ((char) dataInputStream2.readByte()) + ((char) dataInputStream2.readByte()) + ((char) dataInputStream2.readByte());
                                dataInputStream2.read(bArr2);
                                c3093eb.f14750qj = m13608l(bArr2);
                                c3093eb.f14751qk = "" + ((char) dataInputStream2.readByte()) + ((char) dataInputStream2.readByte()) + ((char) dataInputStream2.readByte()) + ((char) dataInputStream2.readByte());
                                c3093eb.f14752ql = "" + ((char) dataInputStream2.readByte()) + ((char) dataInputStream2.readByte()) + ((char) dataInputStream2.readByte()) + ((char) dataInputStream2.readByte());
                                dataInputStream2.read(bArr2);
                                c3093eb.f14753qm = m13608l(bArr2);
                                dataInputStream2.read(bArr3);
                                c3093eb.f14754qn = m13607k(bArr3);
                                dataInputStream2.read(bArr3);
                                c3093eb.f14755qo = m13607k(bArr3);
                                dataInputStream2.read(bArr2);
                                c3093eb.mSampleRate = m13608l(bArr2);
                                dataInputStream2.read(bArr2);
                                c3093eb.f14756qp = m13608l(bArr2);
                                dataInputStream2.read(bArr3);
                                c3093eb.f14757qq = m13607k(bArr3);
                                dataInputStream2.read(bArr3);
                                c3093eb.f14758qr = m13607k(bArr3);
                                c3093eb.f14759qs = "" + ((char) dataInputStream2.readByte()) + ((char) dataInputStream2.readByte()) + ((char) dataInputStream2.readByte()) + ((char) dataInputStream2.readByte());
                                dataInputStream2.read(bArr2);
                                c3093eb.f14760qt = m13608l(bArr2);
                                C3264kf.m14459c("AudioUtil", c3093eb.toString());
                                byteArrayInputStream3.close();
                            } catch (Exception e11) {
                                e10 = e11;
                                byteArrayInputStream2 = byteArrayInputStream3;
                                try {
                                    e10.printStackTrace();
                                    if (byteArrayInputStream2 != null) {
                                        byteArrayInputStream2.close();
                                    }
                                    if (dataInputStream2 != null) {
                                    }
                                    return c3093eb;
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    byteArrayInputStream3 = byteArrayInputStream2;
                                    dataInputStream3 = dataInputStream2;
                                    th = th2;
                                    dataInputStream = dataInputStream3;
                                    byteArrayInputStream = byteArrayInputStream3;
                                    if (byteArrayInputStream != null) {
                                        try {
                                            byteArrayInputStream.close();
                                            if (dataInputStream != null) {
                                                dataInputStream.close();
                                            }
                                        } catch (IOException e12) {
                                            e12.printStackTrace();
                                            throw th;
                                        }
                                    } else if (dataInputStream != null) {
                                        dataInputStream.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th2 = th4;
                                dataInputStream3 = dataInputStream2;
                                th = th2;
                                dataInputStream = dataInputStream3;
                                byteArrayInputStream = byteArrayInputStream3;
                                if (byteArrayInputStream != null) {
                                    byteArrayInputStream.close();
                                    if (dataInputStream != null) {
                                        dataInputStream.close();
                                    }
                                } else if (dataInputStream != null) {
                                    dataInputStream.close();
                                }
                                throw th;
                            }
                        } catch (Exception e13) {
                            e10 = e13;
                            dataInputStream2 = null;
                        } catch (Throwable th5) {
                            th = th5;
                            dataInputStream = dataInputStream3;
                            byteArrayInputStream = byteArrayInputStream3;
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                                if (dataInputStream != null) {
                                    dataInputStream.close();
                                }
                            } else if (dataInputStream != null) {
                                dataInputStream.close();
                            }
                            throw th;
                        }
                    } catch (Exception e14) {
                        e10 = e14;
                        dataInputStream2 = null;
                    }
                } catch (Exception e15) {
                    e10 = e15;
                    dataInputStream2 = null;
                    c3093eb = null;
                }
                dataInputStream2.close();
                return c3093eb;
            } catch (Throwable th6) {
                th = th6;
                dataInputStream = null;
                if (byteArrayInputStream != null) {
                    byteArrayInputStream.close();
                    if (dataInputStream != null) {
                        dataInputStream.close();
                    }
                } else if (dataInputStream != null) {
                    dataInputStream.close();
                }
                throw th;
            }
        } catch (IOException e16) {
            e16.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: j */
    public static byte[] m13606j(byte[] bArr) {
        return bArr != null ? Arrays.copyOfRange(bArr, 44, bArr.length) : new byte[0];
    }

    /* JADX INFO: renamed from: k */
    private static short m13607k(byte[] bArr) {
        return ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).getShort();
    }

    /* JADX INFO: renamed from: l */
    private static int m13608l(byte[] bArr) {
        return ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).getInt();
    }
}
