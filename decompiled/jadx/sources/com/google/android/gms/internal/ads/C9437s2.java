package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.s2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9437s2 {
    /* JADX INFO: renamed from: a */
    public static void m55417a(ByteBuffer byteBuffer) {
        m55419c(byteBuffer, true);
    }

    /* JADX INFO: renamed from: b */
    public static void m55418b(ByteBuffer byteBuffer) {
        m55419c(byteBuffer, false);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:85:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0079 A[SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static void m55419c(ByteBuffer byteBuffer, boolean z10) {
        int iM55420d;
        int i10;
        int i11;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        if (iLimit - iPosition >= 4) {
            while (iPosition < iLimit) {
                int iM55420d2 = m55420d(byteBuffer, iPosition, iLimit);
                if (iM55420d2 == iLimit || (iM55420d = iM55420d2 + 3) >= iLimit || (i10 = (byteBuffer.get(iM55420d) & 126) >> 1) <= 31) {
                    return;
                }
                if (i10 == 39) {
                    int i12 = iM55420d2 + 5;
                    iM55420d = m55420d(byteBuffer, i12, iLimit);
                    int i13 = 0;
                    while (i12 < iM55420d) {
                        int i14 = 0;
                        while (true) {
                            if (i12 >= iM55420d) {
                                i13 = i13;
                                i11 = -1;
                                break;
                            }
                            int i15 = i12 + 1;
                            int i16 = byteBuffer.get(i12) & 255;
                            if (i16 != 3) {
                                if (i16 == 0) {
                                    i13++;
                                } else {
                                    i13 = 0;
                                }
                                i14 += i16;
                                if (i16 != 255) {
                                    if (i14 == 4) {
                                        i11 = i12;
                                    } else {
                                        i11 = -1;
                                    }
                                    i12 = i15;
                                    break;
                                }
                            } else if (i13 >= 2) {
                                i13 = 0;
                            } else {
                                i16 = 3;
                                if (i16 == 0) {
                                    i13++;
                                } else {
                                    i13 = 0;
                                }
                                i14 += i16;
                                if (i16 != 255) {
                                    if (i14 == 4) {
                                        i11 = i12;
                                    } else {
                                        i11 = -1;
                                    }
                                    i12 = i15;
                                    break;
                                }
                            }
                            i12 = i15;
                        }
                        if (i12 >= iM55420d) {
                            if (i11 == -1) {
                                break;
                            }
                            byteBuffer.put(i11, (byte) -2);
                            break;
                        }
                        int i17 = 0;
                        while (i12 < iM55420d) {
                            int i18 = i12 + 1;
                            int i19 = byteBuffer.get(i12) & 255;
                            if (i19 != 3) {
                                if (i19 == 0) {
                                    i13++;
                                } else {
                                    i13 = 0;
                                }
                                i17 += i19;
                                if (i19 != 255) {
                                    i12 = i18;
                                    break;
                                }
                            } else if (i13 >= 2) {
                                i13 = 0;
                            } else {
                                i19 = 3;
                                if (i19 == 0) {
                                    i13++;
                                } else {
                                    i13 = 0;
                                }
                                i17 += i19;
                                if (i19 != 255) {
                                    i12 = i18;
                                    break;
                                }
                            }
                            i12 = i18;
                        }
                        if (i11 != -1 && (!z10 || !bs1.m47258i(byteBuffer, i12, Math.min(i12 + i17, iM55420d)))) {
                            byteBuffer.put(i11, (byte) -2);
                        }
                        i13 = i13;
                        int i20 = 0;
                        while (i20 < i17 && i12 < iM55420d) {
                            int i21 = i12 + 1;
                            int i22 = byteBuffer.get(i12) & 255;
                            if (i22 != 3) {
                                if (i22 == 0) {
                                    i13++;
                                }
                                i20++;
                                i12 = i21;
                            } else if (i13 >= 2) {
                                i20--;
                            }
                            i13 = 0;
                            i20++;
                            i12 = i21;
                        }
                    }
                }
                iPosition = iM55420d;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m55420d(ByteBuffer byteBuffer, int i10, int i11) {
        int i12 = 0;
        while (i10 < i11) {
            int i13 = byteBuffer.get(i10) & 255;
            if (i12 >= 2 && i13 == 1) {
                return i10 - 2;
            }
            i12 = i13 == 0 ? i12 + 1 : 0;
            i10++;
        }
        return i11;
    }
}
