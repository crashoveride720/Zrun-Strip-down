package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.qix.library.command.CommandCode;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.oi */
/* JADX INFO: loaded from: classes4.dex */
public final class C9304oi {

    /* JADX INFO: renamed from: a */
    public static final byte[] f53902a = {0, 0, 0, 0, 16, 0, -128, 0, 0, CommandCode.COMMAND_TEST_GET_FLASH, 0, CommandCode.COMMAND_RET_BF_DATA, -101, CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO};

    /* JADX INFO: renamed from: b */
    public static final byte[] f53903b = {0, 0, CommandCode.COMMAND_RET_SYNCH_STATE, 7, -45, 17, CommandCode.COMMAND_CONRQ_GeoInfo, 68, -56, CommandCode.COMMAND_RET_UPDATE, -54, 0, 0, 0};

    /* JADX INFO: renamed from: a */
    public static boolean m53887a(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        rq2 rq2Var = new rq2(8);
        int i10 = C9267ni.m53484a(interfaceC8845c6, rq2Var).f53347a;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 4);
        rq2Var.m55238G(0);
        int iM55258b = rq2Var.m55258b();
        if (iM55258b == 1463899717) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iM55258b).length() + 23);
        sb2.append("Unsupported form type: ");
        sb2.append(iM55258b);
        t82.m56037e("WavHeaderReader", sb2.toString());
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static C9229mi m53888b(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        byte[] bArr;
        int i10;
        byte[] bArr2;
        int i11;
        rq2 rq2Var = new rq2(16);
        long j10 = m53890d(1718449184, interfaceC8845c6, rq2Var).f53348b;
        g64.m49637h(j10 >= 16);
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 16);
        rq2Var.m55238G(0);
        int iM55251T = rq2Var.m55251T();
        int iM55251T2 = rq2Var.m55251T();
        int iM55265i = rq2Var.m55265i();
        int iM55265i2 = rq2Var.m55265i();
        int iM55251T3 = rq2Var.m55251T();
        int iM55251T4 = rq2Var.m55251T();
        int i12 = ((int) j10) - 16;
        if (i12 > 0) {
            bArr = new byte[i12];
            interfaceC8845c6.mo47651Y0(bArr, 0, i12);
            if (iM55251T == 65534) {
                if (i12 == 24) {
                    rq2 rq2Var2 = new rq2(bArr);
                    rq2Var2.m55251T();
                    int iM55251T5 = rq2Var2.m55251T();
                    if (iM55251T5 != 0 && iM55251T5 != iM55251T4) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iM55251T5).length() + 33 + String.valueOf(iM55251T4).length() + 19);
                        sb2.append("validBits ( ");
                        sb2.append(iM55251T5);
                        sb2.append(")  != bitsPerSample( ");
                        sb2.append(iM55251T4);
                        sb2.append(") are not supported");
                        throw C8896dj.m48238c(sb2.toString());
                    }
                    int iM55265i3 = rq2Var2.m55265i();
                    if (!tg3.m56131a(iM55265i3, iM55251T2)) {
                        StringBuilder sb3 = new StringBuilder(String.valueOf(iM55265i3).length() + 57 + String.valueOf(iM55251T2).length());
                        sb3.append("Channel mask ");
                        sb3.append(iM55265i3);
                        sb3.append(" is invalid or does not match channel count ");
                        sb3.append(iM55251T2);
                        throw C8896dj.m48238c(sb3.toString());
                    }
                    int iM55251T6 = rq2Var2.m55251T();
                    byte[] bArr3 = new byte[14];
                    rq2Var2.m55243L(bArr3, 0, 14);
                    if (!Arrays.equals(bArr3, f53902a) && !Arrays.equals(bArr3, f53903b)) {
                        throw C8896dj.m48238c("invalid wav format extension guid");
                    }
                    i11 = iM55265i3;
                    bArr2 = bArr;
                    i10 = iM55251T6;
                } else {
                    bArr2 = bArr;
                    i10 = 65534;
                }
                interfaceC8845c6.mo47654c((int) (interfaceC8845c6.mo47643M0() - interfaceC8845c6.mo47644O0()));
                return new C9229mi(i10, iM55251T2, iM55265i, iM55265i2, iM55251T3, iM55251T4, bArr2, i11);
            }
            i11 = 0;
            interfaceC8845c6.mo47654c((int) (interfaceC8845c6.mo47643M0() - interfaceC8845c6.mo47644O0()));
            return new C9229mi(i10, iM55251T2, iM55265i, iM55265i2, iM55251T3, iM55251T4, bArr2, i11);
        }
        bArr = m93.f52495b;
        i10 = iM55251T;
        bArr2 = bArr;
        i11 = 0;
        interfaceC8845c6.mo47654c((int) (interfaceC8845c6.mo47643M0() - interfaceC8845c6.mo47644O0()));
        return new C9229mi(i10, iM55251T2, iM55265i, iM55265i2, iM55251T3, iM55251T4, bArr2, i11);
    }

    /* JADX INFO: renamed from: c */
    public static Pair m53889c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        interfaceC8845c6.mo47642K0();
        C9267ni c9267niM53890d = m53890d(1684108385, interfaceC8845c6, new rq2(8));
        interfaceC8845c6.mo47654c(8);
        return Pair.create(Long.valueOf(interfaceC8845c6.mo47644O0()), Long.valueOf(c9267niM53890d.f53348b));
    }

    /* JADX INFO: renamed from: d */
    public static C9267ni m53890d(int i10, InterfaceC8845c6 interfaceC8845c6, rq2 rq2Var) throws IOException {
        C9267ni c9267niM53484a = C9267ni.m53484a(interfaceC8845c6, rq2Var);
        while (true) {
            int i11 = c9267niM53484a.f53347a;
            if (i11 == i10) {
                return c9267niM53484a;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 28);
            sb2.append("Ignoring unknown WAV chunk: ");
            sb2.append(i11);
            t82.m56035c("WavHeaderReader", sb2.toString());
            long j10 = c9267niM53484a.f53348b;
            long j11 = 8 + j10;
            if ((1 & j10) != 0) {
                j11 = 9 + j10;
            }
            if (j11 > 2147483647L) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 40);
                sb3.append("Chunk is too large (~2GB+) to skip; id: ");
                sb3.append(i11);
                throw C8896dj.m48238c(sb3.toString());
            }
            interfaceC8845c6.mo47654c((int) j11);
            c9267niM53484a = C9267ni.m53484a(interfaceC8845c6, rq2Var);
        }
    }
}
