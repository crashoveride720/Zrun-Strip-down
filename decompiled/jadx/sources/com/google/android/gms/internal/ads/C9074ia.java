package com.google.android.gms.internal.ads;

import com.jieli.jl_rcsp.constant.Command;
import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ia */
/* JADX INFO: loaded from: classes4.dex */
public final class C9074ia {

    /* JADX INFO: renamed from: a */
    public final byte[] f49810a = new byte[8];

    /* JADX INFO: renamed from: b */
    public final ArrayDeque f49811b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    public final C9483ta f49812c = new C9483ta();

    /* JADX INFO: renamed from: d */
    public InterfaceC9109ja f49813d;

    /* JADX INFO: renamed from: e */
    public int f49814e;

    /* JADX INFO: renamed from: f */
    public int f49815f;

    /* JADX INFO: renamed from: g */
    public long f49816g;

    /* JADX INFO: renamed from: a */
    public final void m50660a(InterfaceC9109ja interfaceC9109ja) {
        this.f49813d = interfaceC9109ja;
    }

    /* JADX INFO: renamed from: b */
    public final void m50661b() {
        this.f49814e = 0;
        this.f49811b.clear();
        this.f49812c.m56057a();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ad A[LOOP:0: B:3:0x0005->B:38:0x00ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:56:0x010e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0111  */
    /* JADX WARN: Code duplicated, block: B:59:0x0114  */
    /* JADX WARN: Code duplicated, block: B:61:0x011b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0121 A[LOOP:2: B:60:0x0119->B:63:0x0121, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x012e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0154  */
    /* JADX WARN: Code duplicated, block: B:73:0x015f  */
    /* JADX WARN: Code duplicated, block: B:79:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0123 A[SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public final boolean m50662c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        int i10;
        C9408ra c9408ra;
        long j10;
        long j11;
        int i11;
        byte[] bArr;
        String str;
        int i12;
        long j12;
        int i13;
        long jM50663d;
        double dLongBitsToDouble;
        int iM56055d;
        int iM56056e;
        this.f49813d.getClass();
        while (true) {
            ArrayDeque arrayDeque = this.f49811b;
            C9036ha c9036ha = (C9036ha) arrayDeque.peek();
            if (c9036ha != null && interfaceC8845c6.mo47644O0() >= c9036ha.m50279b()) {
                ((C9184la) this.f49813d).f51901a.m55019k(((C9036ha) arrayDeque.pop()).m50278a());
                return true;
            }
            int i14 = this.f49814e;
            if (i14 != 0) {
                if (i14 == 1) {
                }
                InterfaceC9109ja interfaceC9109ja = this.f49813d;
                i10 = this.f49815f;
                c9408ra = ((C9184la) interfaceC9109ja).f51901a;
                switch (i10) {
                    case 128:
                    case 143:
                    case 160:
                    case Command.CMD_SPORTS_INFO_STATUS_SYNC /* 166 */:
                    case 174:
                    case 182:
                    case 183:
                    case 187:
                    case 224:
                    case 225:
                    case 16868:
                    case 17849:
                    case 18407:
                    case 19899:
                    case 20532:
                    case 20533:
                    case 21936:
                    case 21968:
                    case 25152:
                    case 28032:
                    case 30113:
                    case 30320:
                    case 272869232:
                    case 290298740:
                    case 357149030:
                    case 374648427:
                    case 408125543:
                    case 440786851:
                    case 475249515:
                    case 524531317:
                        long jMo47644O0 = interfaceC8845c6.mo47644O0();
                        arrayDeque.push(new C9036ha(i10, this.f49816g + jMo47644O0, null));
                        ((C9184la) this.f49813d).f51901a.m55018j(this.f49815f, jMo47644O0, this.f49816g);
                        this.f49814e = 0;
                        return true;
                    case 131:
                    case 136:
                    case 137:
                    case 145:
                    case 146:
                    case 152:
                    case 155:
                    case 159:
                    case 176:
                    case 179:
                    case 186:
                    case 215:
                    case 231:
                    case 238:
                    case 240:
                    case Command.CMD_PHONE_NUMBER_PLAY_MODE /* 241 */:
                    case 247:
                    case 251:
                    case 16871:
                    case 16980:
                    case 17029:
                    case 17143:
                    case 18401:
                    case 18408:
                    case 20529:
                    case 20530:
                    case 21420:
                    case 21432:
                    case 21680:
                    case 21682:
                    case 21690:
                    case 21930:
                    case 21938:
                    case 21945:
                    case 21946:
                    case 21947:
                    case 21948:
                    case 21949:
                    case 21998:
                    case 22186:
                    case 22203:
                    case 25188:
                    case 29636:
                    case 29637:
                    case 30114:
                    case 30321:
                    case 2352003:
                    case 2807729:
                        j10 = this.f49816g;
                        if (j10 <= 8) {
                            c9408ra.m55020l(i10, m50663d(interfaceC8845c6, (int) j10));
                            this.f49814e = 0;
                            return true;
                        }
                        StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 22);
                        sb2.append("Invalid integer size: ");
                        sb2.append(j10);
                        throw C8896dj.m48237b(sb2.toString(), null);
                    case 133:
                    case 134:
                    case 17026:
                    case 17276:
                    case 21358:
                    case 2274716:
                        j11 = this.f49816g;
                        if (j11 <= 2147483647L) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(j11).length() + 21);
                            sb3.append("String element size: ");
                            sb3.append(j11);
                            throw C8896dj.m48237b(sb3.toString(), null);
                        }
                        i11 = (int) j11;
                        if (i11 == 0) {
                            str = "";
                        } else {
                            bArr = new byte[i11];
                            interfaceC8845c6.mo47650X0(bArr, 0, i11);
                            while (i11 > 0) {
                                i12 = i11 - 1;
                                if (bArr[i12] == 0) {
                                    i11 = i12;
                                } else {
                                    str = new String(bArr, 0, i11);
                                }
                            }
                            str = new String(bArr, 0, i11);
                        }
                        c9408ra.m55022n(i10, str);
                        this.f49814e = 0;
                        return true;
                    case 161:
                    case Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP /* 163 */:
                    case Command.CMD_HEALTH_SETTING /* 165 */:
                    case 16877:
                    case 16981:
                    case 18402:
                    case 21419:
                    case 25506:
                    case 30322:
                        c9408ra.m55023o(i10, (int) this.f49816g, interfaceC8845c6);
                        this.f49814e = 0;
                        return true;
                    case 181:
                    case 17545:
                    case 21969:
                    case 21970:
                    case 21971:
                    case 21972:
                    case 21973:
                    case 21974:
                    case 21975:
                    case 21976:
                    case 21977:
                    case 21978:
                    case 30323:
                    case 30324:
                    case 30325:
                        j12 = this.f49816g;
                        if (j12 == 4 && j12 != 8) {
                            StringBuilder sb4 = new StringBuilder(String.valueOf(j12).length() + 20);
                            sb4.append("Invalid float size: ");
                            sb4.append(j12);
                            throw C8896dj.m48237b(sb4.toString(), null);
                        }
                        i13 = (int) j12;
                        jM50663d = m50663d(interfaceC8845c6, i13);
                        if (i13 == 4) {
                            dLongBitsToDouble = Float.intBitsToFloat((int) jM50663d);
                        } else {
                            dLongBitsToDouble = Double.longBitsToDouble(jM50663d);
                        }
                        c9408ra.m55021m(i10, dLongBitsToDouble);
                        this.f49814e = 0;
                        return true;
                    default:
                        interfaceC8845c6.mo47654c((int) this.f49816g);
                        this.f49814e = 0;
                        break;
                }
            } else {
                long jM56058b = this.f49812c.m56058b(interfaceC8845c6, true, false, 4);
                if (jM56058b == -2) {
                    interfaceC8845c6.mo47642K0();
                    while (true) {
                        byte[] bArr2 = this.f49810a;
                        interfaceC8845c6.mo47651Y0(bArr2, 0, 4);
                        iM56055d = C9483ta.m56055d(bArr2[0]);
                        if (iM56055d != -1 && iM56055d <= 4) {
                            iM56056e = (int) C9483ta.m56056e(bArr2, iM56055d, false);
                            C9408ra c9408ra2 = ((C9184la) this.f49813d).f51901a;
                            if (iM56056e != 357149030 && iM56056e != 272869232 && iM56056e != 524531317 && iM56056e != 475249515) {
                                if (iM56056e == 374648427) {
                                    iM56056e = 374648427;
                                }
                            }
                        }
                        interfaceC8845c6.mo47654c(1);
                    }
                    interfaceC8845c6.mo47654c(iM56055d);
                    jM56058b = iM56056e;
                }
                if (jM56058b == -1) {
                    return false;
                }
                this.f49815f = (int) jM56058b;
                this.f49814e = 1;
            }
            this.f49816g = this.f49812c.m56058b(interfaceC8845c6, false, true, 8);
            this.f49814e = 2;
            InterfaceC9109ja interfaceC9109ja2 = this.f49813d;
            i10 = this.f49815f;
            c9408ra = ((C9184la) interfaceC9109ja2).f51901a;
            switch (i10) {
                case 128:
                case 143:
                case 160:
                case Command.CMD_SPORTS_INFO_STATUS_SYNC /* 166 */:
                case 174:
                case 182:
                case 183:
                case 187:
                case 224:
                case 225:
                case 16868:
                case 17849:
                case 18407:
                case 19899:
                case 20532:
                case 20533:
                case 21936:
                case 21968:
                case 25152:
                case 28032:
                case 30113:
                case 30320:
                case 272869232:
                case 290298740:
                case 357149030:
                case 374648427:
                case 408125543:
                case 440786851:
                case 475249515:
                case 524531317:
                    long jMo47644O1 = interfaceC8845c6.mo47644O0();
                    arrayDeque.push(new C9036ha(i10, this.f49816g + jMo47644O1, null));
                    ((C9184la) this.f49813d).f51901a.m55018j(this.f49815f, jMo47644O1, this.f49816g);
                    this.f49814e = 0;
                    return true;
                case 131:
                case 136:
                case 137:
                case 145:
                case 146:
                case 152:
                case 155:
                case 159:
                case 176:
                case 179:
                case 186:
                case 215:
                case 231:
                case 238:
                case 240:
                case Command.CMD_PHONE_NUMBER_PLAY_MODE /* 241 */:
                case 247:
                case 251:
                case 16871:
                case 16980:
                case 17029:
                case 17143:
                case 18401:
                case 18408:
                case 20529:
                case 20530:
                case 21420:
                case 21432:
                case 21680:
                case 21682:
                case 21690:
                case 21930:
                case 21938:
                case 21945:
                case 21946:
                case 21947:
                case 21948:
                case 21949:
                case 21998:
                case 22186:
                case 22203:
                case 25188:
                case 29636:
                case 29637:
                case 30114:
                case 30321:
                case 2352003:
                case 2807729:
                    j10 = this.f49816g;
                    if (j10 <= 8) {
                        c9408ra.m55020l(i10, m50663d(interfaceC8845c6, (int) j10));
                        this.f49814e = 0;
                        return true;
                    }
                    StringBuilder sb5 = new StringBuilder(String.valueOf(j10).length() + 22);
                    sb5.append("Invalid integer size: ");
                    sb5.append(j10);
                    throw C8896dj.m48237b(sb5.toString(), null);
                case 133:
                case 134:
                case 17026:
                case 17276:
                case 21358:
                case 2274716:
                    j11 = this.f49816g;
                    if (j11 <= 2147483647L) {
                        StringBuilder sb6 = new StringBuilder(String.valueOf(j11).length() + 21);
                        sb6.append("String element size: ");
                        sb6.append(j11);
                        throw C8896dj.m48237b(sb6.toString(), null);
                    }
                    i11 = (int) j11;
                    if (i11 == 0) {
                        str = "";
                    } else {
                        bArr = new byte[i11];
                        interfaceC8845c6.mo47650X0(bArr, 0, i11);
                        while (i11 > 0) {
                            i12 = i11 - 1;
                            if (bArr[i12] == 0) {
                                i11 = i12;
                            } else {
                                str = new String(bArr, 0, i11);
                            }
                        }
                        str = new String(bArr, 0, i11);
                    }
                    c9408ra.m55022n(i10, str);
                    this.f49814e = 0;
                    return true;
                case 161:
                case Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP /* 163 */:
                case Command.CMD_HEALTH_SETTING /* 165 */:
                case 16877:
                case 16981:
                case 18402:
                case 21419:
                case 25506:
                case 30322:
                    c9408ra.m55023o(i10, (int) this.f49816g, interfaceC8845c6);
                    this.f49814e = 0;
                    return true;
                case 181:
                case 17545:
                case 21969:
                case 21970:
                case 21971:
                case 21972:
                case 21973:
                case 21974:
                case 21975:
                case 21976:
                case 21977:
                case 21978:
                case 30323:
                case 30324:
                case 30325:
                    j12 = this.f49816g;
                    if (j12 == 4) {
                        break;
                    }
                    i13 = (int) j12;
                    jM50663d = m50663d(interfaceC8845c6, i13);
                    if (i13 == 4) {
                        dLongBitsToDouble = Float.intBitsToFloat((int) jM50663d);
                    } else {
                        dLongBitsToDouble = Double.longBitsToDouble(jM50663d);
                    }
                    c9408ra.m55021m(i10, dLongBitsToDouble);
                    this.f49814e = 0;
                    return true;
                default:
                    interfaceC8845c6.mo47654c((int) this.f49816g);
                    this.f49814e = 0;
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final long m50663d(InterfaceC8845c6 interfaceC8845c6, int i10) throws IOException {
        byte[] bArr = this.f49810a;
        interfaceC8845c6.mo47650X0(bArr, 0, i10);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = (j10 << 8) | ((long) (bArr[i11] & 255));
        }
        return j10;
    }
}
