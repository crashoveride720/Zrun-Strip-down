package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.p057b.p060c.p062b.C3558d;
import com.qix.library.command.CommandCode;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class kp4 {

    /* JADX INFO: renamed from: a */
    public static final fp4 f51510a = new fp4(new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0});

    /* JADX INFO: renamed from: b */
    public static final hp4 f51511b = new hp4(new ip4(new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}), new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0});

    /* JADX INFO: renamed from: c */
    public static final byte[] f51512c = {CommandCode.COMMAND_RET_AI_DIAL_MAKEST, -45, -11, 92, 26, 99, 18, 88, CommandCode.COMMAND_REQ_ALARM_RING, -100, -9, CommandCode.COMMAND_TEST_LOED, -34, -7, -34, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16};

    /* JADX INFO: renamed from: a */
    public static byte[] m51874a(byte[] bArr) {
        int i10;
        byte[] bArr2 = new byte[64];
        int i11 = 0;
        while (true) {
            if (i11 >= 32) {
                break;
            }
            int i12 = i11 + i11;
            bArr2[i12] = (byte) (bArr[i11] & 15);
            bArr2[i12 + 1] = (byte) ((bArr[i11] & 255) >> 4);
            i11++;
        }
        int i13 = 0;
        int i14 = 0;
        while (i13 < 63) {
            byte b10 = (byte) (bArr2[i13] + i14);
            bArr2[i13] = b10;
            int i15 = (b10 + 8) >> 4;
            bArr2[i13] = (byte) (b10 - (i15 << 4));
            i13++;
            i14 = i15;
        }
        bArr2[63] = (byte) (bArr2[63] + i14);
        hp4 hp4Var = new hp4(f51511b);
        jp4 jp4Var = new jp4();
        for (i10 = 1; i10 < 64; i10 += 2) {
            fp4 fp4Var = new fp4(f51510a);
            m51883j(fp4Var, i10 / 2, bArr2[i10]);
            jp4.m51450a(jp4Var, hp4Var);
            m51880g(hp4Var, jp4Var, fp4Var);
        }
        ip4 ip4Var = new ip4();
        ip4.m50811a(ip4Var, hp4Var);
        m51882i(hp4Var, ip4Var);
        ip4.m50811a(ip4Var, hp4Var);
        m51882i(hp4Var, ip4Var);
        ip4.m50811a(ip4Var, hp4Var);
        m51882i(hp4Var, ip4Var);
        ip4.m50811a(ip4Var, hp4Var);
        m51882i(hp4Var, ip4Var);
        for (int i16 = 0; i16 < 64; i16 += 2) {
            fp4 fp4Var2 = new fp4(f51510a);
            m51883j(fp4Var2, i16 / 2, bArr2[i16]);
            jp4.m51450a(jp4Var, hp4Var);
            m51880g(hp4Var, jp4Var, fp4Var2);
        }
        ip4 ip4Var2 = new ip4(hp4Var);
        long[] jArr = new long[10];
        sp4.m55795f(jArr, ip4Var2.f50025a);
        long[] jArr2 = new long[10];
        sp4.m55795f(jArr2, ip4Var2.f50026b);
        long[] jArr3 = new long[10];
        sp4.m55795f(jArr3, ip4Var2.f50027c);
        long[] jArr4 = new long[10];
        sp4.m55795f(jArr4, jArr3);
        long[] jArr5 = new long[10];
        sp4.m55791b(jArr5, jArr2, jArr);
        sp4.m55794e(jArr5, jArr5, jArr3);
        long[] jArr6 = new long[10];
        sp4.m55794e(jArr6, jArr, jArr2);
        sp4.m55794e(jArr6, jArr6, np4.f53458a);
        sp4.m55790a(jArr6, jArr6, jArr4);
        sp4.m55792c(jArr6, jArr6);
        if (MessageDigest.isEqual(sp4.m55797h(jArr5), sp4.m55797h(jArr6))) {
            return ip4Var2.m50812b();
        }
        C18248r0.m88772a("arithmetic error in scalar multiplication");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m51875b(byte[] bArr) throws GeneralSecurityException {
        MessageDigest messageDigest = (MessageDigest) z45.f60798e.m58517b("SHA-512");
        messageDigest.update(bArr, 0, 32);
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest[0] = (byte) (bArrDigest[0] & 248);
        int i10 = bArrDigest[31] & 127;
        bArrDigest[31] = (byte) i10;
        bArrDigest[31] = (byte) (i10 | 64);
        return bArrDigest;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m51876c(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        byte b10;
        byte[] bArr4 = bArr2;
        if (bArr4.length != 64) {
            return false;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr4, 32, 64);
        int i10 = 31;
        while (i10 >= 0) {
            int i11 = bArrCopyOfRange[i10] & 255;
            int i12 = f51512c[i10] & 255;
            if (i11 != i12) {
                if (i11 >= i12) {
                    break;
                }
                MessageDigest messageDigest = (MessageDigest) z45.f60798e.m58517b("SHA-512");
                messageDigest.update(bArr4, 0, 32);
                messageDigest.update(bArr3);
                messageDigest.update(bArr);
                byte[] bArrDigest = messageDigest.digest();
                long jM51886m = m51886m(bArrDigest, 0) & 2097151;
                long jM51887n = m51887n(bArrDigest, 2) >> 5;
                long jM51886m2 = m51886m(bArrDigest, 5) >> 2;
                long jM51887n2 = m51887n(bArrDigest, 7) >> 7;
                long jM51887n3 = m51887n(bArrDigest, 10) >> 4;
                long jM51886m3 = m51886m(bArrDigest, 13) >> 1;
                long jM51887n4 = m51887n(bArrDigest, 15) >> 6;
                long jM51886m4 = m51886m(bArrDigest, 18) >> 3;
                long jM51886m5 = m51886m(bArrDigest, 21) & 2097151;
                long jM51887n5 = m51887n(bArrDigest, 23) >> 5;
                long jM51886m6 = m51886m(bArrDigest, 26) >> 2;
                long jM51887n6 = m51887n(bArrDigest, 28) >> 7;
                long jM51887n7 = m51887n(bArrDigest, 31) >> 4;
                long jM51886m7 = m51886m(bArrDigest, 34) >> 1;
                long jM51887n8 = m51887n(bArrDigest, 36) >> 6;
                long jM51886m8 = m51886m(bArrDigest, 39) >> 3;
                long jM51886m9 = m51886m(bArrDigest, 42) & 2097151;
                long jM51887n9 = m51887n(bArrDigest, 44) >> 5;
                long jM51886m10 = (m51886m(bArrDigest, 47) >> 2) & 2097151;
                long jM51887n10 = (m51887n(bArrDigest, 49) >> 7) & 2097151;
                long jM51887n11 = (m51887n(bArrDigest, 52) >> 4) & 2097151;
                long jM51886m11 = (m51886m(bArrDigest, 55) >> 1) & 2097151;
                long jM51887n12 = (m51887n(bArrDigest, 57) >> 6) & 2097151;
                long jM51887n13 = m51887n(bArrDigest, 60) >> 3;
                long j10 = (jM51887n4 & 2097151) + (jM51886m10 * 666643);
                long j11 = (j10 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j12 = j11 << 21;
                long j13 = jM51886m5 + (jM51887n11 * 666643) + (jM51887n10 * 470296) + (jM51886m10 * 654183);
                long j14 = (j13 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j15 = j14 << 21;
                long j16 = (((((jM51886m6 & 2097151) + (jM51887n12 * 666643)) + (jM51886m11 * 470296)) + (jM51887n11 * 654183)) - (jM51887n10 * 997805)) + (jM51886m10 * 136657);
                long j17 = (j16 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j18 = j17 << 21;
                long j19 = (((((jM51887n7 & 2097151) + (jM51887n13 * 470296)) + (jM51887n12 * 654183)) - (jM51886m11 * 997805)) + (jM51887n11 * 136657)) - (jM51887n10 * 683901);
                long j20 = (j19 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j21 = (((jM51887n8 & 2097151) - (jM51887n13 * 997805)) + (jM51887n12 * 136657)) - (jM51886m11 * 683901);
                long j22 = (j21 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j23 = jM51886m9 - (jM51887n13 * 683901);
                long j24 = (j23 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j25 = jM51886m4 + (jM51887n10 * 666643) + (jM51886m10 * 470296) + j11;
                long j26 = (j25 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j27 = j26 << 21;
                long j28 = (((((jM51887n5 & 2097151) + (jM51886m11 * 666643)) + (jM51887n11 * 470296)) + (jM51887n10 * 654183)) - (jM51886m10 * 997805)) + j14;
                long j29 = (j28 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j30 = j29 << 21;
                long j31 = (((((((jM51887n6 & 2097151) + (jM51887n13 * 666643)) + (jM51887n12 * 470296)) + (jM51886m11 * 654183)) - (jM51887n11 * 997805)) + (jM51887n10 * 136657)) - (jM51886m10 * 683901)) + j17;
                long j32 = (j31 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j33 = j32 << 21;
                long j34 = (((((jM51886m7 & 2097151) + (jM51887n13 * 654183)) - (jM51887n12 * 997805)) + (jM51886m11 * 136657)) - (jM51887n11 * 683901)) + j20;
                long j35 = (j34 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j36 = ((jM51886m8 + (jM51887n13 * 136657)) - (jM51887n12 * 683901)) + j22;
                long j37 = (j36 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j38 = (j19 - (j20 << 21)) + j32;
                long j39 = jM51886m + (j38 * 666643);
                long j40 = (j39 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j41 = j40 << 21;
                long j42 = (j21 - (j22 << 21)) + j35;
                long j43 = j34 - (j35 << 21);
                long j44 = (jM51886m2 & 2097151) + (j42 * 666643) + (j43 * 470296) + (j38 * 654183);
                long j45 = (j44 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j46 = j45 << 21;
                long j47 = (j23 - (j24 << 21)) + j37;
                long j48 = j36 - (j37 << 21);
                long j49 = (((((jM51887n3 & 2097151) + (j47 * 666643)) + (j48 * 470296)) + (j42 * 654183)) - (j43 * 997805)) + (j38 * 136657);
                long j50 = (j49 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j51 = j50 << 21;
                long j52 = (jM51887n9 & 2097151) + j24;
                long j53 = (((((j10 - j12) + (j52 * 470296)) + (j47 * 654183)) - (j48 * 997805)) + (j42 * 136657)) - (j43 * 683901);
                long j54 = (j53 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j55 = j54 << 21;
                long j56 = ((((j13 - j15) + j26) - (j52 * 997805)) + (j47 * 136657)) - (j48 * 683901);
                long j57 = (j56 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j58 = j57 << 21;
                long j59 = ((j16 - j18) + j29) - (j52 * 683901);
                long j60 = (j59 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j61 = (jM51887n & 2097151) + (j43 * 666643) + (j38 * 470296) + j40;
                long j62 = (j61 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j63 = (((((jM51887n2 & 2097151) + (j48 * 666643)) + (j42 * 470296)) + (j43 * 654183)) - (j38 * 997805)) + j45;
                long j64 = (j63 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j65 = (((((((jM51886m3 & 2097151) + (j52 * 666643)) + (j47 * 470296)) + (j48 * 654183)) - (j42 * 997805)) + (j43 * 136657)) - (j38 * 683901)) + j50;
                long j66 = (j65 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j67 = (((((j25 - j27) + (j52 * 654183)) - (j47 * 997805)) + (j48 * 136657)) - (j42 * 683901)) + j54;
                long j68 = (j67 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j69 = (((j28 - j30) + (j52 * 136657)) - (j47 * 683901)) + j57;
                long j70 = (j69 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j71 = (j31 - j33) + j60;
                long j72 = (j71 + PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) >> 21;
                long j73 = j72 << 21;
                long j74 = (j39 - j41) + (j72 * 666643);
                long j75 = j74 >> 21;
                long j76 = j75 << 21;
                long j77 = (j61 - (j62 << 21)) + (j72 * 470296) + j75;
                long j78 = j77 >> 21;
                long j79 = j78 << 21;
                long j80 = (j44 - j46) + j62 + (j72 * 654183) + j78;
                long j81 = j80 >> 21;
                long j82 = j81 << 21;
                long j83 = ((j63 - (j64 << 21)) - (j72 * 997805)) + j81;
                long j84 = j83 >> 21;
                long j85 = j84 << 21;
                long j86 = (j49 - j51) + j64 + (j72 * 136657) + j84;
                long j87 = j86 >> 21;
                long j88 = j87 << 21;
                long j89 = ((j65 - (j66 << 21)) - (j72 * 683901)) + j87;
                long j90 = j89 >> 21;
                long j91 = j90 << 21;
                long j92 = (j53 - j55) + j66 + j90;
                long j93 = j92 >> 21;
                long j94 = j93 << 21;
                long j95 = (j67 - (j68 << 21)) + j93;
                long j96 = j95 >> 21;
                long j97 = j96 << 21;
                long j98 = (j56 - j58) + j68 + j96;
                long j99 = j98 >> 21;
                long j100 = j99 << 21;
                long j101 = (j69 - (j70 << 21)) + j99;
                long j102 = j101 >> 21;
                long j103 = j102 << 21;
                long j104 = (j59 - (j60 << 21)) + j70 + j102;
                long j105 = j104 >> 21;
                long j106 = j105 << 21;
                long j107 = (j71 - j73) + j105;
                long j108 = j107 >> 21;
                long j109 = j108 << 21;
                long j110 = (j74 - j76) + (666643 * j108);
                long j111 = j110 >> 21;
                long j112 = j111 << 21;
                long j113 = (j77 - j79) + (470296 * j108) + j111;
                long j114 = j113 >> 21;
                long j115 = j114 << 21;
                long j116 = (j80 - j82) + (654183 * j108) + j114;
                long j117 = j116 >> 21;
                long j118 = j117 << 21;
                long j119 = ((j83 - j85) - (997805 * j108)) + j117;
                long j120 = j119 >> 21;
                long j121 = j120 << 21;
                long j122 = (j86 - j88) + (136657 * j108) + j120;
                long j123 = j122 >> 21;
                long j124 = ((j89 - j91) - (j108 * 683901)) + j123;
                long j125 = j124 >> 21;
                long j126 = j125 << 21;
                long j127 = (j92 - j94) + j125;
                long j128 = j127 >> 21;
                long j129 = j128 << 21;
                long j130 = (j95 - j97) + j128;
                long j131 = j130 >> 21;
                long j132 = j131 << 21;
                long j133 = (j98 - j100) + j131;
                long j134 = j133 >> 21;
                long j135 = j134 << 21;
                long j136 = (j101 - j103) + j134;
                long j137 = j136 >> 21;
                long j138 = j137 << 21;
                long j139 = (j104 - j106) + j137;
                long j140 = j139 >> 21;
                long j141 = j110 - j112;
                bArrDigest[0] = (byte) j141;
                long j142 = j130 - j132;
                long j143 = j127 - j129;
                long j144 = j124 - j126;
                long j145 = j122 - (j123 << 21);
                long j146 = j119 - j121;
                long j147 = j116 - j118;
                long j148 = j113 - j115;
                bArrDigest[1] = (byte) (j141 >> 8);
                bArrDigest[2] = (byte) ((j141 >> 16) | (j148 << 5));
                bArrDigest[3] = (byte) (j148 >> 3);
                bArrDigest[4] = (byte) (j148 >> 11);
                bArrDigest[5] = (byte) ((j148 >> 19) | (j147 << 2));
                bArrDigest[6] = (byte) (j147 >> 6);
                bArrDigest[7] = (byte) ((j147 >> 14) | (j146 << 7));
                bArrDigest[8] = (byte) (j146 >> 1);
                bArrDigest[9] = (byte) (j146 >> 9);
                bArrDigest[10] = (byte) ((j146 >> 17) | (j145 << 4));
                bArrDigest[11] = (byte) (j145 >> 4);
                bArrDigest[12] = (byte) (j145 >> 12);
                bArrDigest[13] = (byte) ((j145 >> 20) | (j144 + j144));
                bArrDigest[14] = (byte) (j144 >> 7);
                bArrDigest[15] = (byte) ((j144 >> 15) | (j143 << 6));
                bArrDigest[16] = (byte) (j143 >> 2);
                bArrDigest[17] = (byte) (j143 >> 10);
                bArrDigest[18] = (byte) ((j143 >> 18) | (j142 << 3));
                long j149 = j139 - (j140 << 21);
                long j150 = (j107 - j109) + j140;
                long j151 = j136 - j138;
                long j152 = j133 - j135;
                bArrDigest[19] = (byte) (j142 >> 5);
                bArrDigest[20] = (byte) (j142 >> 13);
                bArrDigest[21] = (byte) j152;
                bArrDigest[22] = (byte) (j152 >> 8);
                bArrDigest[23] = (byte) ((j152 >> 16) | (j151 << 5));
                bArrDigest[24] = (byte) (j151 >> 3);
                bArrDigest[25] = (byte) (j151 >> 11);
                bArrDigest[26] = (byte) ((j151 >> 19) | (j149 << 2));
                bArrDigest[27] = (byte) (j149 >> 6);
                bArrDigest[28] = (byte) ((j149 >> 14) | (j150 << 7));
                bArrDigest[29] = (byte) (j150 >> 1);
                bArrDigest[30] = (byte) (j150 >> 9);
                bArrDigest[31] = (byte) (j150 >> 17);
                long[] jArr = new long[10];
                long[] jArrM55796g = sp4.m55796g(bArr3);
                long[] jArr2 = new long[10];
                jArr2[0] = 1;
                long[] jArr3 = new long[10];
                long[] jArr4 = new long[10];
                long[] jArr5 = new long[10];
                long[] jArr6 = new long[10];
                long[] jArr7 = new long[10];
                sp4.m55795f(jArr4, jArrM55796g);
                sp4.m55794e(jArr5, jArr4, np4.f53458a);
                sp4.m55791b(jArr4, jArr4, jArr2);
                sp4.m55790a(jArr5, jArr5, jArr2);
                long[] jArr8 = new long[10];
                sp4.m55795f(jArr8, jArr5);
                sp4.m55794e(jArr8, jArr8, jArr5);
                sp4.m55795f(jArr, jArr8);
                sp4.m55794e(jArr, jArr, jArr5);
                sp4.m55794e(jArr, jArr, jArr4);
                long[] jArr9 = new long[10];
                long[] jArr10 = new long[10];
                long[] jArr11 = new long[10];
                sp4.m55795f(jArr9, jArr);
                sp4.m55795f(jArr10, jArr9);
                sp4.m55795f(jArr10, jArr10);
                sp4.m55794e(jArr10, jArr, jArr10);
                sp4.m55794e(jArr9, jArr9, jArr10);
                sp4.m55795f(jArr9, jArr9);
                sp4.m55794e(jArr9, jArr10, jArr9);
                sp4.m55795f(jArr10, jArr9);
                for (int i13 = 1; i13 < 5; i13++) {
                    sp4.m55795f(jArr10, jArr10);
                }
                sp4.m55794e(jArr9, jArr10, jArr9);
                sp4.m55795f(jArr10, jArr9);
                for (int i14 = 1; i14 < 10; i14++) {
                    sp4.m55795f(jArr10, jArr10);
                }
                sp4.m55794e(jArr10, jArr10, jArr9);
                sp4.m55795f(jArr11, jArr10);
                for (int i15 = 1; i15 < 20; i15++) {
                    sp4.m55795f(jArr11, jArr11);
                }
                sp4.m55794e(jArr10, jArr11, jArr10);
                sp4.m55795f(jArr10, jArr10);
                for (int i16 = 1; i16 < 10; i16++) {
                    sp4.m55795f(jArr10, jArr10);
                }
                sp4.m55794e(jArr9, jArr10, jArr9);
                sp4.m55795f(jArr10, jArr9);
                for (int i17 = 1; i17 < 50; i17++) {
                    sp4.m55795f(jArr10, jArr10);
                }
                sp4.m55794e(jArr10, jArr10, jArr9);
                sp4.m55795f(jArr11, jArr10);
                for (int i18 = 1; i18 < 100; i18++) {
                    sp4.m55795f(jArr11, jArr11);
                }
                sp4.m55794e(jArr10, jArr11, jArr10);
                sp4.m55795f(jArr10, jArr10);
                for (int i19 = 1; i19 < 50; i19++) {
                    sp4.m55795f(jArr10, jArr10);
                }
                sp4.m55794e(jArr9, jArr10, jArr9);
                sp4.m55795f(jArr9, jArr9);
                sp4.m55795f(jArr9, jArr9);
                sp4.m55794e(jArr, jArr9, jArr);
                sp4.m55794e(jArr, jArr, jArr8);
                sp4.m55794e(jArr, jArr, jArr4);
                sp4.m55795f(jArr6, jArr);
                sp4.m55794e(jArr6, jArr6, jArr5);
                sp4.m55791b(jArr7, jArr6, jArr4);
                if (m51878e(jArr7)) {
                    sp4.m55790a(jArr7, jArr6, jArr4);
                    if (m51878e(jArr7)) {
                        C3558d.m15416a("Cannot convert given bytes to extended projective coordinates. No square root exists for modulo 2^255-19");
                        return false;
                    }
                    sp4.m55794e(jArr, jArr, np4.f53460c);
                }
                if (m51878e(jArr)) {
                    b10 = 255;
                } else {
                    b10 = 255;
                    if (((bArr3[31] & 255) >> 7) != 0) {
                        C3558d.m15416a("Cannot convert given bytes to extended projective coordinates. Computed x is zero and encoded x's least significant bit is not zero");
                        return false;
                    }
                }
                if (m51879f(jArr) == ((bArr3[31] & b10) >> 7)) {
                    m51885l(jArr, jArr);
                }
                sp4.m55794e(jArr3, jArr, jArrM55796g);
                jp4 jp4Var = new jp4(new ip4(jArr, jArrM55796g, jArr2), jArr3);
                gp4[] gp4VarArr = new gp4[8];
                gp4VarArr[0] = new gp4(jp4Var);
                hp4 hp4Var = new hp4(new ip4(), new long[10]);
                m51882i(hp4Var, jp4Var.f50933a);
                jp4 jp4Var2 = new jp4(hp4Var);
                for (int i20 = 1; i20 < 8; i20++) {
                    m51880g(hp4Var, jp4Var2, gp4VarArr[i20 - 1]);
                    gp4VarArr[i20] = new gp4(new jp4(hp4Var));
                }
                byte[] bArrM51884k = m51884k(bArrDigest);
                byte[] bArrM51884k2 = m51884k(bArrCopyOfRange);
                hp4 hp4Var2 = new hp4(f51511b);
                jp4 jp4Var3 = new jp4();
                int i21 = b10;
                while (i21 >= 0 && bArrM51884k[i21] == 0 && bArrM51884k2[i21] == 0) {
                    i21--;
                }
                while (i21 >= 0) {
                    m51882i(hp4Var2, new ip4(hp4Var2));
                    byte b11 = bArrM51884k[i21];
                    if (b11 > 0) {
                        jp4.m51450a(jp4Var3, hp4Var2);
                        m51880g(hp4Var2, jp4Var3, gp4VarArr[bArrM51884k[i21] / 2]);
                    } else if (b11 < 0) {
                        jp4.m51450a(jp4Var3, hp4Var2);
                        m51881h(hp4Var2, jp4Var3, gp4VarArr[(-bArrM51884k[i21]) / 2]);
                    }
                    byte b12 = bArrM51884k2[i21];
                    if (b12 > 0) {
                        jp4.m51450a(jp4Var3, hp4Var2);
                        m51880g(hp4Var2, jp4Var3, np4.f53462e[bArrM51884k2[i21] / 2]);
                    } else if (b12 < 0) {
                        jp4.m51450a(jp4Var3, hp4Var2);
                        m51881h(hp4Var2, jp4Var3, np4.f53462e[(-bArrM51884k2[i21]) / 2]);
                    }
                    i21--;
                }
                byte[] bArrM50812b = new ip4(hp4Var2).m50812b();
                for (int i22 = 0; i22 < 32; i22++) {
                    if (bArrM50812b[i22] != bArr2[i22]) {
                        return false;
                    }
                }
                return true;
            }
            i10--;
            bArr4 = bArr2;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static void m51877d() {
        if (np4.f53458a != null) {
            return;
        }
        C18248r0.m88772a("Could not initialize Ed25519.");
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ boolean m51878e(long[] jArr) {
        long[] jArr2 = new long[11];
        System.arraycopy(jArr, 0, jArr2, 0, 10);
        sp4.m55793d(jArr2);
        byte[] bArrM55797h = sp4.m55797h(jArr2);
        for (int i10 = 0; i10 < 32; i10++) {
            if (bArrM55797h[i10] != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ int m51879f(long[] jArr) {
        return sp4.m55797h(jArr)[0] & 1;
    }

    /* JADX INFO: renamed from: g */
    public static void m51880g(hp4 hp4Var, jp4 jp4Var, fp4 fp4Var) {
        ip4 ip4Var = jp4Var.f50933a;
        ip4 ip4Var2 = hp4Var.f49390a;
        long[] jArr = new long[10];
        long[] jArr2 = ip4Var2.f50025a;
        long[] jArr3 = ip4Var.f50026b;
        long[] jArr4 = ip4Var.f50025a;
        sp4.m55790a(jArr2, jArr3, jArr4);
        long[] jArr5 = ip4Var2.f50026b;
        sp4.m55791b(jArr5, jArr3, jArr4);
        sp4.m55794e(jArr5, jArr5, fp4Var.f47680b);
        long[] jArr6 = fp4Var.f47679a;
        long[] jArr7 = ip4Var2.f50027c;
        sp4.m55794e(jArr7, jArr2, jArr6);
        long[] jArr8 = hp4Var.f49391b;
        sp4.m55794e(jArr8, jp4Var.f50934b, fp4Var.f47681c);
        fp4Var.mo49412a(jArr2, ip4Var.f50027c);
        sp4.m55790a(jArr, jArr2, jArr2);
        sp4.m55791b(jArr2, jArr7, jArr5);
        sp4.m55790a(jArr5, jArr7, jArr5);
        sp4.m55790a(jArr7, jArr, jArr8);
        sp4.m55791b(jArr8, jArr, jArr8);
    }

    /* JADX INFO: renamed from: h */
    public static void m51881h(hp4 hp4Var, jp4 jp4Var, fp4 fp4Var) {
        ip4 ip4Var = jp4Var.f50933a;
        ip4 ip4Var2 = hp4Var.f49390a;
        long[] jArr = new long[10];
        long[] jArr2 = ip4Var2.f50025a;
        long[] jArr3 = ip4Var.f50026b;
        long[] jArr4 = ip4Var.f50025a;
        sp4.m55790a(jArr2, jArr3, jArr4);
        long[] jArr5 = ip4Var2.f50026b;
        sp4.m55791b(jArr5, jArr3, jArr4);
        sp4.m55794e(jArr5, jArr5, fp4Var.f47679a);
        long[] jArr6 = fp4Var.f47680b;
        long[] jArr7 = ip4Var2.f50027c;
        sp4.m55794e(jArr7, jArr2, jArr6);
        long[] jArr8 = hp4Var.f49391b;
        sp4.m55794e(jArr8, jp4Var.f50934b, fp4Var.f47681c);
        fp4Var.mo49412a(jArr2, ip4Var.f50027c);
        sp4.m55790a(jArr, jArr2, jArr2);
        sp4.m55791b(jArr2, jArr7, jArr5);
        sp4.m55790a(jArr5, jArr7, jArr5);
        sp4.m55791b(jArr7, jArr, jArr8);
        sp4.m55790a(jArr8, jArr, jArr8);
    }

    /* JADX INFO: renamed from: i */
    public static void m51882i(hp4 hp4Var, ip4 ip4Var) {
        ip4 ip4Var2 = hp4Var.f49390a;
        long[] jArr = ip4Var2.f50025a;
        long[] jArr2 = ip4Var.f50025a;
        long[] jArr3 = new long[10];
        sp4.m55795f(jArr, jArr2);
        long[] jArr4 = ip4Var2.f50027c;
        long[] jArr5 = ip4Var.f50026b;
        sp4.m55795f(jArr4, jArr5);
        long[] jArr6 = hp4Var.f49391b;
        sp4.m55795f(jArr6, ip4Var.f50027c);
        sp4.m55790a(jArr6, jArr6, jArr6);
        long[] jArr7 = ip4Var2.f50026b;
        sp4.m55790a(jArr7, jArr2, jArr5);
        sp4.m55795f(jArr3, jArr7);
        sp4.m55790a(jArr7, jArr4, jArr);
        sp4.m55791b(jArr4, jArr4, jArr);
        sp4.m55791b(jArr, jArr3, jArr7);
        sp4.m55791b(jArr6, jArr6, jArr4);
    }

    /* JADX INFO: renamed from: j */
    public static void m51883j(fp4 fp4Var, int i10, byte b10) {
        fp4[][] fp4VarArr = np4.f53461d;
        int i11 = (b10 & 255) >> 7;
        int i12 = (-i11) & b10;
        int i13 = b10 - (i12 + i12);
        int i14 = (i13 ^ (-2)) & 255;
        int i15 = i14 & (i14 << 4);
        int i16 = i15 & (i15 << 2);
        fp4Var.m49413b(fp4VarArr[i10][0], (i16 & (i16 + i16)) >> 7);
        int i17 = (i13 ^ (-3)) & 255;
        int i18 = i17 & (i17 << 4);
        int i19 = i18 & (i18 << 2);
        fp4Var.m49413b(fp4VarArr[i10][1], (i19 & (i19 + i19)) >> 7);
        int i20 = (i13 ^ (-4)) & 255;
        int i21 = i20 & (i20 << 4);
        int i22 = i21 & (i21 << 2);
        fp4Var.m49413b(fp4VarArr[i10][2], (i22 & (i22 + i22)) >> 7);
        int i23 = (i13 ^ (-5)) & 255;
        int i24 = i23 & (i23 << 4);
        int i25 = i24 & (i24 << 2);
        fp4Var.m49413b(fp4VarArr[i10][3], (i25 & (i25 + i25)) >> 7);
        int i26 = (i13 ^ (-6)) & 255;
        int i27 = i26 & (i26 << 4);
        int i28 = i27 & (i27 << 2);
        fp4Var.m49413b(fp4VarArr[i10][4], (i28 & (i28 + i28)) >> 7);
        int i29 = (i13 ^ (-7)) & 255;
        int i30 = i29 & (i29 << 4);
        int i31 = i30 & (i30 << 2);
        fp4Var.m49413b(fp4VarArr[i10][5], (i31 & (i31 + i31)) >> 7);
        int i32 = (i13 ^ (-8)) & 255;
        int i33 = i32 & (i32 << 4);
        int i34 = i33 & (i33 << 2);
        fp4Var.m49413b(fp4VarArr[i10][6], (i34 & (i34 + i34)) >> 7);
        int i35 = (i13 ^ (-9)) & 255;
        int i36 = i35 & (i35 << 4);
        int i37 = i36 & (i36 << 2);
        fp4Var.m49413b(fp4VarArr[i10][7], (i37 & (i37 + i37)) >> 7);
        long[] jArr = fp4Var.f47680b;
        long[] jArr2 = fp4Var.f47679a;
        long[] jArr3 = fp4Var.f47681c;
        long[] jArrCopyOf = Arrays.copyOf(jArr, 10);
        long[] jArrCopyOf2 = Arrays.copyOf(jArr2, 10);
        long[] jArrCopyOf3 = Arrays.copyOf(jArr3, 10);
        m51885l(jArrCopyOf3, jArrCopyOf3);
        fp4Var.m49413b(new fp4(jArrCopyOf, jArrCopyOf2, jArrCopyOf3), i11);
    }

    /* JADX INFO: renamed from: k */
    public static byte[] m51884k(byte[] bArr) {
        int i10;
        byte[] bArr2 = new byte[256];
        for (int i11 = 0; i11 < 256; i11++) {
            bArr2[i11] = (byte) (1 & ((bArr[i11 >> 3] & 255) >> (i11 & 7)));
        }
        for (int i12 = 0; i12 < 256; i12++) {
            if (bArr2[i12] != 0) {
                for (int i13 = 1; i13 <= 6 && (i10 = i12 + i13) < 256; i13++) {
                    byte b10 = bArr2[i10];
                    if (b10 != 0) {
                        byte b11 = bArr2[i12];
                        int i14 = b10 << i13;
                        int i15 = b11 + i14;
                        if (i15 > 15) {
                            int i16 = b11 - i14;
                            if (i16 < -15) {
                                break;
                            }
                            bArr2[i12] = (byte) i16;
                            while (i10 < 256) {
                                if (bArr2[i10] == 0) {
                                    bArr2[i10] = 1;
                                    break;
                                }
                                bArr2[i10] = 0;
                                i10++;
                            }
                        } else {
                            bArr2[i12] = (byte) i15;
                            bArr2[i10] = 0;
                        }
                    }
                }
            }
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: l */
    public static void m51885l(long[] jArr, long[] jArr2) {
        for (int i10 = 0; i10 < jArr2.length; i10++) {
            jArr[i10] = -jArr2[i10];
        }
    }

    /* JADX INFO: renamed from: m */
    public static long m51886m(byte[] bArr, int i10) {
        return (((long) (bArr[i10 + 2] & 255)) << 16) | (bArr[i10] & 255) | (((long) (bArr[i10 + 1] & 255)) << 8);
    }

    /* JADX INFO: renamed from: n */
    public static long m51887n(byte[] bArr, int i10) {
        return (((long) (bArr[i10 + 3] & 255)) << 24) | m51886m(bArr, i10);
    }
}
