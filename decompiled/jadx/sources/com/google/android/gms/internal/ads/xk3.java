package com.google.android.gms.internal.ads;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class xk3 implements InterfaceC9486td {

    /* JADX INFO: renamed from: a */
    public final String f59785a;

    /* JADX INFO: renamed from: b */
    public final byte[] f59786b;

    /* JADX INFO: renamed from: c */
    public final int f59787c;

    /* JADX INFO: renamed from: d */
    public final int f59788d;

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    /* JADX WARN: Code duplicated, block: B:22:0x003c A[PHI: r8
      0x003c: PHI (r8v13 int) = (r8v0 int), (r8v16 int) binds: [B:17:0x0032, B:21:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public xk3(String str, byte[] bArr, int i10, int i11) {
        byte b10;
        boolean z10 = true;
        switch (str.hashCode()) {
            case -1949883051:
                if (str.equals(MdtaMetadataEntry.KEY_ANDROID_CAPTURE_FPS)) {
                    if (i11 != 23) {
                        z10 = false;
                    } else if (bArr.length == 4) {
                        i11 = 23;
                    } else {
                        i11 = 23;
                        z10 = false;
                    }
                    g64.m49630a(z10);
                }
                break;
            case -269399509:
                if (str.equals("auxiliary.tracks.interleaved")) {
                    if (i11 != 75) {
                        z10 = false;
                    } else if (bArr.length == 1 && ((b10 = bArr[0]) == 0 || b10 == 1)) {
                        i11 = 75;
                    } else {
                        i11 = 75;
                        z10 = false;
                    }
                    g64.m49630a(z10);
                }
                break;
            case 1011693540:
                if (str.equals("auxiliary.tracks.length")) {
                    if (i11 != 78) {
                        z10 = false;
                    } else if (bArr.length == 8) {
                        i11 = 78;
                    } else {
                        i11 = 78;
                        z10 = false;
                    }
                    g64.m49630a(z10);
                }
                break;
            case 1098277265:
                if (str.equals("auxiliary.tracks.offset")) {
                    if (i11 != 78) {
                        z10 = false;
                    } else if (bArr.length == 8) {
                        i11 = 78;
                    } else {
                        i11 = 78;
                        z10 = false;
                    }
                    g64.m49630a(z10);
                }
                break;
            case 2002123038:
                if (str.equals("auxiliary.tracks.map")) {
                    g64.m49630a(i11 == 0);
                }
                break;
        }
        this.f59785a = str;
        this.f59786b = bArr;
        this.f59787c = i10;
        this.f59788d = i11;
    }

    /* JADX INFO: renamed from: b */
    public final List m57892b() {
        g64.m49638i(this.f59785a.equals("auxiliary.tracks.map"), "Metadata is not an auxiliary tracks map");
        byte[] bArr = this.f59786b;
        byte b10 = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < b10; i10++) {
            arrayList.add(Integer.valueOf(bArr[i10 + 2] & 255));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xk3.class == obj.getClass()) {
            xk3 xk3Var = (xk3) obj;
            if (this.f59785a.equals(xk3Var.f59785a) && Arrays.equals(this.f59786b, xk3Var.f59786b) && this.f59787c == xk3Var.f59787c && this.f59788d == xk3Var.f59788d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f59785a.hashCode() + 527) * 31) + Arrays.hashCode(this.f59786b)) * 31) + this.f59787c) * 31) + this.f59788d;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0079  */
    public final String toString() {
        String string;
        int i10 = this.f59788d;
        if (i10 != 0) {
            if (i10 == 1) {
                string = m93.m52689J(this.f59786b);
            } else if (i10 == 23) {
                string = String.valueOf(Float.intBitsToFloat(fd4.m49198d(this.f59786b)));
            } else if (i10 == 67) {
                string = String.valueOf(fd4.m49198d(this.f59786b));
            } else if (i10 == 75) {
                string = String.valueOf(Byte.toUnsignedInt(this.f59786b[0]));
            } else if (i10 != 78) {
                byte[] bArr = this.f59786b;
                String str = m93.f52494a;
                string = jc4.m51257l().mo50673g().m51258h(bArr, 0, bArr.length);
            } else {
                string = String.valueOf(new rq2(this.f59786b).m55266j());
            }
        } else if (this.f59785a.equals("auxiliary.tracks.map")) {
            List listM57892b = m57892b();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("track types = ");
            a64.m46044b(sb2, listM57892b, SystemInfoUtil.COMMA);
            string = sb2.toString();
        } else {
            byte[] bArr2 = this.f59786b;
            String str2 = m93.f52494a;
            string = jc4.m51257l().mo50673g().m51258h(bArr2, 0, bArr2.length);
        }
        String str3 = this.f59785a;
        StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 18 + String.valueOf(string).length());
        sb3.append("mdta: key=");
        sb3.append(str3);
        sb3.append(", value=");
        sb3.append(string);
        return sb3.toString();
    }
}
