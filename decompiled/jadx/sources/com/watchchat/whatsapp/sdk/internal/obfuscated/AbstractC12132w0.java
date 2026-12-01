package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.qix.library.command.CommandCode;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.w0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12132w0 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x018d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0195  */
    /* JADX WARN: Code duplicated, block: B:103:0x0198  */
    /* JADX WARN: Code duplicated, block: B:106:0x019e  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ac A[PHI: r13 r15
      0x01ac: PHI (r13v3 int) = (r13v1 int), (r13v5 int), (r13v1 int), (r13v1 int) binds: [B:62:0x0113, B:201:0x02fd, B:96:0x0180, B:111:0x01ab] A[DONT_GENERATE, DONT_INLINE]
      0x01ac: PHI (r15v3 int) = (r15v1 int), (r15v1 int), (r15v1 int), (r15v5 int) binds: [B:62:0x0113, B:201:0x02fd, B:96:0x0180, B:111:0x01ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:115:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x0304  */
    /* JADX WARN: Code duplicated, block: B:204:0x0306 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:214:0x0326  */
    /* JADX WARN: Code duplicated, block: B:215:0x0328 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:241:0x0162 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x017f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x01b1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x0303 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x0325 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x0348 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0118  */
    /* JADX WARN: Code duplicated, block: B:66:0x011c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x0163  */
    /* JADX WARN: Code duplicated, block: B:87:0x0165 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x0180  */
    /* JADX WARN: Code duplicated, block: B:97:0x0182  */
    /* JADX WARN: Code duplicated, block: B:99:0x018a  */
    /* JADX INFO: renamed from: a */
    public static C12130v0 m66569a(byte[] bArr) {
        byte b10;
        C12128u0 c12128u0;
        byte b11;
        String str;
        char c10;
        if (bArr != null && bArr.length >= 26 && bArr.length <= 512000 && m66570a(bArr, 0).equals("RIFF") && m66570a(bArr, 8).equals("WEBP")) {
            char c11 = 4;
            char c12 = 7;
            char c13 = 24;
            if ((((long) m66573b(bArr, 4)) | (((long) (bArr[7] & 255)) << 24)) + 8 == bArr.length) {
                ArrayList arrayList = new ArrayList();
                boolean z10 = false;
                boolean z11 = false;
                boolean z12 = false;
                int i10 = 0;
                boolean z13 = false;
                int i11 = 0;
                boolean z14 = false;
                int i12 = 12;
                while (true) {
                    char c14 = c11;
                    if (i12 >= bArr.length) {
                        boolean z15 = z11;
                        boolean z16 = z12;
                        if (z10) {
                            if (!z16 || arrayList.isEmpty()) {
                                return null;
                            }
                            return new C12130v0(true, i10, arrayList);
                        }
                        if (!z15 || bArr.length > 102400) {
                            return null;
                        }
                        arrayList.add(new C12128u0(512, 512, 12, bArr.length - 12, z14));
                        return new C12130v0(false, 0, arrayList);
                    }
                    C12126t0 c12126t0M66568a = m66568a(bArr, i12, bArr.length);
                    if (c12126t0M66568a == null) {
                        return null;
                    }
                    char c15 = c12;
                    int i13 = c12126t0M66568a.f69141d;
                    char c16 = c13;
                    String str2 = c12126t0M66568a.f69138a;
                    str2.getClass();
                    String str3 = "VP8X";
                    boolean z17 = z10;
                    boolean z18 = z11;
                    boolean z19 = z12;
                    switch (str2.hashCode()) {
                        case 2012003:
                            z13 = z13;
                            if (str2.equals("ALPH")) {
                                b10 = 0;
                            }
                            switch (b10) {
                                case 0:
                                    if (z13 || z17 || z14 || z18 || !m66571a(bArr, c12126t0M66568a)) {
                                        return null;
                                    }
                                    z14 = true;
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                                case 1:
                                    if (z13 || !z17 || z19 || !arrayList.isEmpty() || z18 || c12126t0M66568a.f69140c - c12126t0M66568a.f69139b != 6) {
                                        return null;
                                    }
                                    z13 = z13;
                                    z12 = true;
                                    z10 = z17;
                                    z11 = z18;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                                case 2:
                                    if (!z19 && !z18) {
                                        int i14 = c12126t0M66568a.f69140c;
                                        int i15 = c12126t0M66568a.f69139b;
                                        if (i14 - i15 >= 16) {
                                            int iM66573b = m66573b(bArr, i15) * 2;
                                            int iM66573b2 = m66573b(bArr, c12126t0M66568a.f69139b + 3) * 2;
                                            int iM66573b3 = m66573b(bArr, c12126t0M66568a.f69139b + 6) + 1;
                                            int iM66573b4 = m66573b(bArr, c12126t0M66568a.f69139b + 9) + 1;
                                            int iM66573b5 = m66573b(bArr, c12126t0M66568a.f69139b + 12);
                                            if (iM66573b + iM66573b3 <= 512 && iM66573b2 + iM66573b4 <= 512 && iM66573b5 >= 8) {
                                                int i16 = c12126t0M66568a.f69139b;
                                                if ((bArr[i16 + 15] & 252) == 0 && iM66573b5 <= 10000 - i10) {
                                                    int i17 = i16 + 16;
                                                    int i18 = c12126t0M66568a.f69140c;
                                                    int i19 = i17;
                                                    boolean z20 = false;
                                                    boolean z21 = false;
                                                    boolean z22 = false;
                                                    while (true) {
                                                        if (i19 < i18) {
                                                            C12126t0 c12126t0M66568a2 = m66568a(bArr, i19, i18);
                                                            if (c12126t0M66568a2 != null) {
                                                                int i20 = i18;
                                                                int i21 = c12126t0M66568a2.f69141d;
                                                                String str4 = c12126t0M66568a2.f69138a;
                                                                str4.getClass();
                                                                switch (str4.hashCode()) {
                                                                    case 2012003:
                                                                        b11 = !str4.equals("ALPH") ? (byte) -1 : (byte) 0;
                                                                        break;
                                                                    case 2013713:
                                                                        b11 = !str4.equals("ANIM") ? (byte) -1 : (byte) 1;
                                                                        break;
                                                                    case 2013830:
                                                                        b11 = !str4.equals("ANMF") ? (byte) -1 : (byte) 2;
                                                                        break;
                                                                    case 2640674:
                                                                        b11 = !str4.equals("VP8 ") ? (byte) -1 : (byte) 3;
                                                                        break;
                                                                    case 2640718:
                                                                        b11 = !str4.equals("VP8L") ? (byte) -1 : c14;
                                                                        break;
                                                                    case 2640730:
                                                                        b11 = !str4.equals(str3) ? (byte) -1 : (byte) 5;
                                                                        break;
                                                                    default:
                                                                        b11 = -1;
                                                                        break;
                                                                }
                                                                switch (b11) {
                                                                    case 0:
                                                                        str = str3;
                                                                        if (!z21 && !z20 && m66571a(bArr, c12126t0M66568a2)) {
                                                                            z21 = true;
                                                                            i18 = i20;
                                                                            i19 = i21;
                                                                            str3 = str;
                                                                        }
                                                                        break;
                                                                    case 1:
                                                                    case 2:
                                                                    case 5:
                                                                        break;
                                                                    case 3:
                                                                    case 4:
                                                                        if (!z20 && ((!c12126t0M66568a2.f69138a.equals("VP8L") || !z21) && m66572a(bArr, c12126t0M66568a2, iM66573b3, iM66573b4))) {
                                                                            if (c12126t0M66568a2.f69138a.equals("VP8L")) {
                                                                                int i22 = c12126t0M66568a2.f69139b;
                                                                                str = str3;
                                                                                z22 = ((((long) m66573b(bArr, i22 + 1)) | (((long) (bArr[i22 + 4] & 255)) << c16)) & 268435456) != 0;
                                                                                z20 = true;
                                                                                i18 = i20;
                                                                                i19 = i21;
                                                                                str3 = str;
                                                                            } else {
                                                                                str = str3;
                                                                            }
                                                                            z20 = true;
                                                                            i18 = i20;
                                                                            i19 = i21;
                                                                            str3 = str;
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        str = str3;
                                                                        i18 = i20;
                                                                        i19 = i21;
                                                                        str3 = str;
                                                                        break;
                                                                }
                                                            }
                                                        } else {
                                                            c12128u0 = z20 ? new C12128u0(iM66573b3, iM66573b4, i17, i18 - i17, z21 || z22) : null;
                                                        }
                                                    }
                                                    if (c12128u0 == null) {
                                                        return null;
                                                    }
                                                    i10 += iM66573b5;
                                                    arrayList.add(c12128u0);
                                                    z10 = z17;
                                                    z11 = z18;
                                                    z12 = z19;
                                                    c11 = c14;
                                                    c12 = c15;
                                                    c13 = c16;
                                                    i12 = i13;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    return null;
                                case 3:
                                case 4:
                                case 8:
                                    if (z13) {
                                        if (c12126t0M66568a.f69138a.equals("ICCP")) {
                                            c10 = 1;
                                        } else if (c12126t0M66568a.f69138a.equals("EXIF")) {
                                            c10 = 2;
                                        } else {
                                            c10 = c14;
                                        }
                                        if ((i11 & c10) == 0 || (c12126t0M66568a.f69138a.equals("ICCP") && (z18 || z19))) {
                                            return null;
                                        }
                                        i11 |= c10;
                                    }
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                                case 5:
                                case 6:
                                    if (!z17 || z18 || ((c12126t0M66568a.f69138a.equals("VP8L") && z14) || !m66572a(bArr, c12126t0M66568a, 512, 512))) {
                                        return null;
                                    }
                                    z13 = z13;
                                    z11 = true;
                                    z10 = z17;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                                case 7:
                                    if (i12 != 12 && !z13) {
                                        int i23 = c12126t0M66568a.f69140c;
                                        int i24 = c12126t0M66568a.f69139b;
                                        if (i23 - i24 == 10 && (bArr[i24] & CommandCode.COMMAND_RET_UPDATE) == 0 && m66573b(bArr, i24 + 1) == 0 && m66573b(bArr, c12126t0M66568a.f69139b + 4) + 1 == 512 && m66573b(bArr, c12126t0M66568a.f69139b + 7) + 1 == 512) {
                                            z10 = (bArr[c12126t0M66568a.f69139b] & 2) != 0;
                                            z13 = true;
                                            z11 = z18;
                                            z12 = z19;
                                            c11 = c14;
                                            c12 = c15;
                                            c13 = c16;
                                            i12 = i13;
                                            break;
                                        }
                                    }
                                    return null;
                                default:
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                            }
                            break;
                        case 2013713:
                            z13 = z13;
                            if (str2.equals("ANIM")) {
                                b10 = 1;
                            }
                            switch (b10) {
                                case 0:
                                    if (z13) {
                                    }
                                    return null;
                                case 1:
                                    if (z13) {
                                    }
                                    return null;
                                case 2:
                                    if (!z19) {
                                    }
                                    return null;
                                case 3:
                                case 4:
                                case 8:
                                    if (z13) {
                                        if (c12126t0M66568a.f69138a.equals("ICCP")) {
                                            c10 = 1;
                                        } else if (c12126t0M66568a.f69138a.equals("EXIF")) {
                                            c10 = 2;
                                        } else {
                                            c10 = c14;
                                        }
                                        if ((i11 & c10) == 0) {
                                        }
                                        return null;
                                    }
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                                case 5:
                                case 6:
                                    if (!z17) {
                                    }
                                    return null;
                                case 7:
                                    if (i12 != 12) {
                                    }
                                    return null;
                                default:
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                            }
                            break;
                        case 2013830:
                            z13 = z13;
                            if (str2.equals("ANMF")) {
                                b10 = 2;
                            }
                            switch (b10) {
                                case 0:
                                    if (z13) {
                                    }
                                    return null;
                                case 1:
                                    if (z13) {
                                    }
                                    return null;
                                case 2:
                                    if (!z19) {
                                    }
                                    return null;
                                case 3:
                                case 4:
                                case 8:
                                    if (z13) {
                                        if (c12126t0M66568a.f69138a.equals("ICCP")) {
                                            c10 = 1;
                                        } else if (c12126t0M66568a.f69138a.equals("EXIF")) {
                                            c10 = 2;
                                        } else {
                                            c10 = c14;
                                        }
                                        if ((i11 & c10) == 0) {
                                        }
                                        return null;
                                    }
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                                case 5:
                                case 6:
                                    if (!z17) {
                                    }
                                    return null;
                                case 7:
                                    if (i12 != 12) {
                                    }
                                    return null;
                                default:
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                            }
                            break;
                        case 2142480:
                            z13 = z13;
                            if (str2.equals("EXIF")) {
                                b10 = 3;
                            }
                            switch (b10) {
                                case 0:
                                    if (z13) {
                                    }
                                    return null;
                                case 1:
                                    if (z13) {
                                    }
                                    return null;
                                case 2:
                                    if (!z19) {
                                    }
                                    return null;
                                case 3:
                                case 4:
                                case 8:
                                    if (z13) {
                                        if (c12126t0M66568a.f69138a.equals("ICCP")) {
                                            c10 = 1;
                                        } else if (c12126t0M66568a.f69138a.equals("EXIF")) {
                                            c10 = 2;
                                        } else {
                                            c10 = c14;
                                        }
                                        if ((i11 & c10) == 0) {
                                        }
                                        return null;
                                    }
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                                case 5:
                                case 6:
                                    if (!z17) {
                                    }
                                    return null;
                                case 7:
                                    if (i12 != 12) {
                                    }
                                    return null;
                                default:
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                            }
                            break;
                        case 2241287:
                            z13 = z13;
                            if (str2.equals("ICCP")) {
                                b10 = c14;
                            }
                            switch (b10) {
                                case 0:
                                    if (z13) {
                                    }
                                    return null;
                                case 1:
                                    if (z13) {
                                    }
                                    return null;
                                case 2:
                                    if (!z19) {
                                    }
                                    return null;
                                case 3:
                                case 4:
                                case 8:
                                    if (z13) {
                                        if (c12126t0M66568a.f69138a.equals("ICCP")) {
                                            c10 = 1;
                                        } else if (c12126t0M66568a.f69138a.equals("EXIF")) {
                                            c10 = 2;
                                        } else {
                                            c10 = c14;
                                        }
                                        if ((i11 & c10) == 0) {
                                        }
                                        return null;
                                    }
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                                case 5:
                                case 6:
                                    if (!z17) {
                                    }
                                    return null;
                                case 7:
                                    if (i12 != 12) {
                                    }
                                    return null;
                                default:
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                            }
                            break;
                        case 2640674:
                            z13 = z13;
                            if (str2.equals("VP8 ")) {
                                b10 = 5;
                            }
                            switch (b10) {
                                case 0:
                                    if (z13) {
                                    }
                                    return null;
                                case 1:
                                    if (z13) {
                                    }
                                    return null;
                                case 2:
                                    if (!z19) {
                                    }
                                    return null;
                                case 3:
                                case 4:
                                case 8:
                                    if (z13) {
                                        if (c12126t0M66568a.f69138a.equals("ICCP")) {
                                            c10 = 1;
                                        } else if (c12126t0M66568a.f69138a.equals("EXIF")) {
                                            c10 = 2;
                                        } else {
                                            c10 = c14;
                                        }
                                        if ((i11 & c10) == 0) {
                                        }
                                        return null;
                                    }
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                                case 5:
                                case 6:
                                    if (!z17) {
                                    }
                                    return null;
                                case 7:
                                    if (i12 != 12) {
                                    }
                                    return null;
                                default:
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                            }
                            break;
                        case 2640718:
                            z13 = z13;
                            if (str2.equals("VP8L")) {
                                b10 = 6;
                            }
                            switch (b10) {
                                case 0:
                                    if (z13) {
                                    }
                                    return null;
                                case 1:
                                    if (z13) {
                                    }
                                    return null;
                                case 2:
                                    if (!z19) {
                                    }
                                    return null;
                                case 3:
                                case 4:
                                case 8:
                                    if (z13) {
                                        if (c12126t0M66568a.f69138a.equals("ICCP")) {
                                            c10 = 1;
                                        } else if (c12126t0M66568a.f69138a.equals("EXIF")) {
                                            c10 = 2;
                                        } else {
                                            c10 = c14;
                                        }
                                        if ((i11 & c10) == 0) {
                                        }
                                        return null;
                                    }
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                                case 5:
                                case 6:
                                    if (!z17) {
                                    }
                                    return null;
                                case 7:
                                    if (i12 != 12) {
                                    }
                                    return null;
                                default:
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                            }
                            break;
                        case 2640730:
                            z13 = z13;
                            if (str2.equals("VP8X")) {
                                b10 = c15;
                            }
                            switch (b10) {
                                case 0:
                                    if (z13) {
                                    }
                                    return null;
                                case 1:
                                    if (z13) {
                                    }
                                    return null;
                                case 2:
                                    if (!z19) {
                                    }
                                    return null;
                                case 3:
                                case 4:
                                case 8:
                                    if (z13) {
                                        if (c12126t0M66568a.f69138a.equals("ICCP")) {
                                            c10 = 1;
                                        } else if (c12126t0M66568a.f69138a.equals("EXIF")) {
                                            c10 = 2;
                                        } else {
                                            c10 = c14;
                                        }
                                        if ((i11 & c10) == 0) {
                                        }
                                        return null;
                                    }
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                                case 5:
                                case 6:
                                    if (!z17) {
                                    }
                                    return null;
                                case 7:
                                    if (i12 != 12) {
                                    }
                                    return null;
                                default:
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                            }
                            break;
                        case 2698117:
                            z13 = z13;
                            if (str2.equals("XMP ")) {
                                b10 = 8;
                            }
                            switch (b10) {
                                case 0:
                                    if (z13) {
                                    }
                                    return null;
                                case 1:
                                    if (z13) {
                                    }
                                    return null;
                                case 2:
                                    if (!z19) {
                                    }
                                    return null;
                                case 3:
                                case 4:
                                case 8:
                                    if (z13) {
                                        if (c12126t0M66568a.f69138a.equals("ICCP")) {
                                            c10 = 1;
                                        } else if (c12126t0M66568a.f69138a.equals("EXIF")) {
                                            c10 = 2;
                                        } else {
                                            c10 = c14;
                                        }
                                        if ((i11 & c10) == 0) {
                                        }
                                        return null;
                                    }
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                                case 5:
                                case 6:
                                    if (!z17) {
                                    }
                                    return null;
                                case 7:
                                    if (i12 != 12) {
                                    }
                                    return null;
                                default:
                                    z10 = z17;
                                    z11 = z18;
                                    z12 = z19;
                                    c11 = c14;
                                    c12 = c15;
                                    c13 = c16;
                                    i12 = i13;
                                    break;
                            }
                            break;
                        default:
                            z13 = z13;
                            break;
                    }
                    b10 = -1;
                    switch (b10) {
                        case 0:
                            if (z13) {
                            }
                            return null;
                        case 1:
                            if (z13) {
                            }
                            return null;
                        case 2:
                            if (!z19) {
                            }
                            return null;
                        case 3:
                        case 4:
                        case 8:
                            if (z13) {
                                if (c12126t0M66568a.f69138a.equals("ICCP")) {
                                    c10 = 1;
                                } else if (c12126t0M66568a.f69138a.equals("EXIF")) {
                                    c10 = 2;
                                } else {
                                    c10 = c14;
                                }
                                if ((i11 & c10) == 0) {
                                }
                                return null;
                            }
                            z10 = z17;
                            z11 = z18;
                            z12 = z19;
                            c11 = c14;
                            c12 = c15;
                            c13 = c16;
                            i12 = i13;
                            break;
                        case 5:
                        case 6:
                            if (!z17) {
                            }
                            return null;
                        case 7:
                            if (i12 != 12) {
                            }
                            return null;
                        default:
                            z10 = z17;
                            z11 = z18;
                            z12 = z19;
                            c11 = c14;
                            c12 = c15;
                            c13 = c16;
                            i12 = i13;
                            break;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static int m66573b(byte[] bArr, int i10) {
        return ((bArr[i10 + 2] & 255) << 16) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66572a(byte[] bArr, C12126t0 c12126t0, int i10, int i11) {
        boolean zEquals = c12126t0.f69138a.equals("VP8L");
        int i12 = c12126t0.f69140c;
        if (zEquals) {
            int i13 = c12126t0.f69139b;
            if (i12 - i13 < 5 || (bArr[i13] & 255) != 47) {
                return false;
            }
            long jM66573b = (((long) (bArr[i13 + 4] & 255)) << 24) | ((long) m66573b(bArr, i13 + 1));
            return (jM66573b >>> 29) == 0 && (jM66573b & 16383) + 1 == ((long) i10) && ((jM66573b >>> 14) & 16383) + 1 == ((long) i11);
        }
        int i14 = c12126t0.f69139b;
        if (i12 - i14 >= 10 && (bArr[i14] & 1) == 0 && (bArr[i14 + 3] & 255) == 157 && bArr[i14 + 4] == 1 && bArr[i14 + 5] == 42 && (((bArr[i14 + 6] & 255) | ((bArr[i14 + 7] & 255) << 8)) & 16383) == i10) {
            if (((((bArr[i14 + 9] & 255) << 8) | (bArr[i14 + 8] & 255)) & 16383) == i11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static C12126t0 m66568a(byte[] bArr, int i10, int i11) {
        if (i11 - i10 < 8) {
            return null;
        }
        long jM66573b = ((long) m66573b(bArr, i10 + 4)) | (((long) (bArr[i10 + 7] & 255)) << 24);
        long j10 = ((long) i10) + 8 + jM66573b;
        long j11 = jM66573b & 1;
        long j12 = j10 + j11;
        if (j12 > i11 || !(j11 == 0 || bArr[(int) j10] == 0)) {
            return null;
        }
        return new C12126t0(m66570a(bArr, i10), i10 + 8, (int) j10, (int) j12);
    }

    /* JADX INFO: renamed from: a */
    public static String m66570a(byte[] bArr, int i10) {
        return new String(new char[]{(char) (bArr[i10] & 255), (char) (bArr[i10 + 1] & 255), (char) (bArr[i10 + 2] & 255), (char) (bArr[i10 + 3] & 255)});
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66571a(byte[] bArr, C12126t0 c12126t0) {
        int i10 = c12126t0.f69140c;
        int i11 = c12126t0.f69139b;
        if (i10 - i11 == 0) {
            return false;
        }
        byte b10 = bArr[i11];
        return (b10 & CommandCode.COMMAND_REQ_UPDATE) == 0 && (b10 & 3) <= 1 && (((b10 & 255) >>> 4) & 3) <= 1;
    }
}
