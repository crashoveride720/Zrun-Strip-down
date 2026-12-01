package com.google.android.gms.internal.ads;

import android.util.LongSparseArray;
import android.util.Pair;
import android.util.SparseArray;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.pa */
/* JADX INFO: loaded from: classes4.dex */
public final class C9333pa {

    /* JADX INFO: renamed from: P */
    public byte[] f54314P;

    /* JADX INFO: renamed from: W */
    public C9330p7 f54321W;

    /* JADX INFO: renamed from: Y */
    public boolean f54323Y;

    /* JADX INFO: renamed from: Z */
    public boolean f54324Z;

    /* JADX INFO: renamed from: a */
    public boolean f54325a;

    /* JADX INFO: renamed from: a0 */
    public boolean f54326a0;

    /* JADX INFO: renamed from: b */
    public String f54327b;

    /* JADX INFO: renamed from: c */
    public String f54329c;

    /* JADX INFO: renamed from: d */
    public int f54331d;

    /* JADX INFO: renamed from: d0 */
    public InterfaceC9293o7 f54332d0;

    /* JADX INFO: renamed from: e */
    public long f54333e;

    /* JADX INFO: renamed from: e0 */
    public lv5 f54334e0;

    /* JADX INFO: renamed from: f */
    public int f54335f;

    /* JADX INFO: renamed from: f0 */
    public int f54336f0;

    /* JADX INFO: renamed from: g */
    public int f54337g;

    /* JADX INFO: renamed from: h */
    public int f54338h;

    /* JADX INFO: renamed from: i */
    public int f54339i;

    /* JADX INFO: renamed from: j */
    public boolean f54340j;

    /* JADX INFO: renamed from: k */
    public byte[] f54341k;

    /* JADX INFO: renamed from: l */
    public C9218m7 f54342l;

    /* JADX INFO: renamed from: m */
    public byte[] f54343m;

    /* JADX INFO: renamed from: n */
    public zzq f54344n;

    /* JADX INFO: renamed from: o */
    public int f54345o = -1;

    /* JADX INFO: renamed from: p */
    public int f54346p = -1;

    /* JADX INFO: renamed from: q */
    public int f54347q = -1;

    /* JADX INFO: renamed from: r */
    public int f54348r = -1;

    /* JADX INFO: renamed from: s */
    public int f54349s = -1;

    /* JADX INFO: renamed from: t */
    public int f54350t = 0;

    /* JADX INFO: renamed from: u */
    public int f54351u = -1;

    /* JADX INFO: renamed from: v */
    public float f54352v = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: w */
    public float f54353w = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: x */
    public float f54354x = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: y */
    public byte[] f54355y = null;

    /* JADX INFO: renamed from: z */
    public int f54356z = -1;

    /* JADX INFO: renamed from: A */
    public int f54299A = -1;

    /* JADX INFO: renamed from: B */
    public int f54300B = -1;

    /* JADX INFO: renamed from: C */
    public int f54301C = -1;

    /* JADX INFO: renamed from: D */
    public int f54302D = 1000;

    /* JADX INFO: renamed from: E */
    public int f54303E = 200;

    /* JADX INFO: renamed from: F */
    public float f54304F = -1.0f;

    /* JADX INFO: renamed from: G */
    public float f54305G = -1.0f;

    /* JADX INFO: renamed from: H */
    public float f54306H = -1.0f;

    /* JADX INFO: renamed from: I */
    public float f54307I = -1.0f;

    /* JADX INFO: renamed from: J */
    public float f54308J = -1.0f;

    /* JADX INFO: renamed from: K */
    public float f54309K = -1.0f;

    /* JADX INFO: renamed from: L */
    public float f54310L = -1.0f;

    /* JADX INFO: renamed from: M */
    public float f54311M = -1.0f;

    /* JADX INFO: renamed from: N */
    public float f54312N = -1.0f;

    /* JADX INFO: renamed from: O */
    public float f54313O = -1.0f;

    /* JADX INFO: renamed from: Q */
    public int f54315Q = 1;

    /* JADX INFO: renamed from: R */
    public int f54316R = -1;

    /* JADX INFO: renamed from: S */
    public int f54317S = -1;

    /* JADX INFO: renamed from: T */
    public int f54318T = 8000;

    /* JADX INFO: renamed from: U */
    public long f54319U = 0;

    /* JADX INFO: renamed from: V */
    public long f54320V = 0;

    /* JADX INFO: renamed from: X */
    public boolean f54322X = false;

    /* JADX INFO: renamed from: b0 */
    public boolean f54328b0 = true;

    /* JADX INFO: renamed from: c0 */
    public String f54330c0 = "eng";

    /* JADX INFO: renamed from: h */
    public static Pair m54189h(rq2 rq2Var) throws C8896dj {
        try {
            rq2Var.m55241J(16);
            long jM55257a = rq2Var.m55257a();
            if (jM55257a == 1482049860) {
                return new Pair("video/divx", null);
            }
            if (jM55257a == 859189832) {
                return new Pair("video/3gpp", null);
            }
            if (jM55257a != 826496599) {
                t82.m56035c("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair("video/x-unknown", null);
            }
            int iM55237F = rq2Var.m55237F() + 20;
            byte[] bArrM55239H = rq2Var.m55239H();
            while (true) {
                int length = bArrM55239H.length;
                if (iM55237F >= length - 4) {
                    throw C8896dj.m48237b("Failed to find FourCC VC1 initialization data", null);
                }
                int i10 = iM55237F + 1;
                if (bArrM55239H[iM55237F] == 0 && bArrM55239H[i10] == 0 && bArrM55239H[iM55237F + 2] == 1 && bArrM55239H[iM55237F + 3] == 15) {
                    return new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrM55239H, iM55237F, length)));
                }
                iM55237F = i10;
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw C8896dj.m48237b("Error parsing FourCC private data", null);
        }
    }

    /* JADX INFO: renamed from: i */
    public static List m54190i(byte[] bArr) throws C8896dj {
        int i10;
        int i11;
        try {
            if (bArr[0] != 2) {
                throw C8896dj.m48237b("Error parsing vorbis codec private", null);
            }
            int i12 = 0;
            int i13 = 1;
            while (true) {
                int i14 = bArr[i13];
                i13++;
                i10 = i14 & 255;
                if (i10 != 255) {
                    break;
                }
                i12 += 255;
            }
            int i15 = i12 + i10;
            int i16 = 0;
            while (true) {
                int i17 = bArr[i13];
                i13++;
                i11 = i17 & 255;
                if (i11 != 255) {
                    break;
                }
                i16 += 255;
            }
            int i18 = i16 + i11;
            if (bArr[i13] != 1) {
                throw C8896dj.m48237b("Error parsing vorbis codec private", null);
            }
            byte[] bArr2 = new byte[i15];
            System.arraycopy(bArr, i13, bArr2, 0, i15);
            int i19 = i13 + i15;
            if (bArr[i19] != 3) {
                throw C8896dj.m48237b("Error parsing vorbis codec private", null);
            }
            int i20 = i19 + i18;
            if (bArr[i20] != 5) {
                throw C8896dj.m48237b("Error parsing vorbis codec private", null);
            }
            int length = bArr.length - i20;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, i20, bArr3, 0, length);
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(bArr2);
            arrayList.add(bArr3);
            return arrayList;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw C8896dj.m48237b("Error parsing vorbis codec private", null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:110:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:195:0x0498  */
    /* JADX WARN: Code duplicated, block: B:198:0x04b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:202:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:203:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:206:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:207:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:209:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:211:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:213:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:216:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:218:0x0503  */
    /* JADX WARN: Code duplicated, block: B:221:0x050a  */
    /* JADX WARN: Code duplicated, block: B:224:0x0518  */
    /* JADX WARN: Code duplicated, block: B:226:0x051b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:227:0x051d  */
    /* JADX WARN: Code duplicated, block: B:228:0x051f  */
    /* JADX WARN: Code duplicated, block: B:229:0x0521  */
    /* JADX WARN: Code duplicated, block: B:232:0x052a  */
    /* JADX WARN: Code duplicated, block: B:234:0x0532  */
    /* JADX WARN: Code duplicated, block: B:238:0x053a  */
    /* JADX WARN: Code duplicated, block: B:240:0x053e  */
    /* JADX WARN: Code duplicated, block: B:241:0x0541  */
    /* JADX WARN: Code duplicated, block: B:244:0x0548  */
    /* JADX WARN: Code duplicated, block: B:264:0x0608  */
    /* JADX WARN: Code duplicated, block: B:267:0x0629  */
    /* JADX WARN: Code duplicated, block: B:270:0x0644  */
    /* JADX WARN: Code duplicated, block: B:273:0x0649  */
    /* JADX WARN: Code duplicated, block: B:291:0x0695  */
    /* JADX WARN: Code duplicated, block: B:293:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:295:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:310:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:315:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:316:0x0701  */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0300, code lost:
    
        if (r2 == 0) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0307, code lost:
    
        r4 = r1;
        r1 = r2;
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x031f, code lost:
    
        if (r2 == 0) goto L146;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v186, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v20, types: [com.google.android.gms.internal.ads.gt5] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m54191a(int i10) throws C8896dj {
        byte b10;
        String str;
        List listM52736s;
        String str2;
        int i11;
        String str3;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int iM52708c;
        int i17;
        int i18;
        int i19;
        int i20;
        String str4;
        String str5;
        int i21;
        String str6;
        String str7;
        int iM52708c2;
        String str8;
        Object obj;
        int i22;
        ?? gt5Var;
        int i23;
        int i24;
        float f10;
        int i25;
        int i26;
        byte[] bArr;
        String str9;
        int iIntValue;
        int i27;
        int i28;
        int i29;
        int i30;
        String str10;
        String str11;
        xj3 xj3VarM57872a;
        String str12 = this.f54329c;
        switch (str12) {
            case "V_MPEG4/ISO/AP":
                b10 = 6;
                break;
            case "V_MPEG4/ISO/SP":
                b10 = 4;
                break;
            case "A_MS/ACM":
                b10 = BTConstants.NOTIFY_TYPE_MEITUAN;
                break;
            case "A_TRUEHD":
                b10 = 18;
                break;
            case "A_VORBIS":
                b10 = 11;
                break;
            case "A_MPEG/L2":
                b10 = 14;
                break;
            case "A_MPEG/L3":
                b10 = 15;
                break;
            case "V_MS/VFW/FOURCC":
                b10 = 9;
                break;
            case "S_DVBSUB":
                b10 = CommandCode.COMMAND_RET_STEP_DATA;
                break;
            case "V_MPEG4/ISO/ASP":
                b10 = 5;
                break;
            case "V_MPEG4/ISO/AVC":
                b10 = 7;
                break;
            case "S_VOBSUB":
                b10 = CommandCode.COMMAND_SET_REAL_SYNCH;
                break;
            case "A_DTS/LOSSLESS":
                b10 = 21;
                break;
            case "A_AAC":
                b10 = 13;
                break;
            case "A_AC3":
                b10 = 16;
                break;
            case "A_DTS":
                b10 = 19;
                break;
            case "V_AV1":
                b10 = 2;
                break;
            case "V_VP8":
                b10 = 0;
                break;
            case "V_VP9":
                b10 = 1;
                break;
            case "S_HDMV/PGS":
                b10 = CommandCode.COMMAND_RET_SYNCH_STATE;
                break;
            case "V_THEORA":
                b10 = 10;
                break;
            case "A_DTS/EXPRESS":
                b10 = 20;
                break;
            case "A_PCM/FLOAT/IEEE":
                b10 = CommandCode.COMMAND_SET_BRIGHT_SCREEN;
                break;
            case "A_PCM/INT/BIG":
                b10 = 26;
                break;
            case "A_PCM/INT/LIT":
                b10 = 25;
                break;
            case "S_TEXT/ASS":
                b10 = CommandCode.COMMAND_SET_TEMP_DETECT;
                break;
            case "S_TEXT/SSA":
                b10 = CommandCode.COMMAND_SET_SPORT_MODE;
                break;
            case "V_MPEGH/ISO/HEVC":
                b10 = 8;
                break;
            case "S_TEXT/WEBVTT":
                b10 = BTConstants.NOTIFY_TYPE_OTHER;
                break;
            case "S_TEXT/UTF8":
                b10 = CommandCode.COMMAND_SET_PUSH_DIAL;
                break;
            case "V_MPEG2":
                b10 = 3;
                break;
            case "A_ALAC":
                b10 = BTConstants.NOTIFY_TYPE_XMLY;
                break;
            case "A_EAC3":
                b10 = 17;
                break;
            case "A_FLAC":
                b10 = 22;
                break;
            case "A_OPUS":
                b10 = 12;
                break;
            default:
                b10 = -1;
                break;
        }
        String str13 = "audio/raw";
        Object obj2 = null;
        switch (b10) {
            case 0:
                str = "video/x-vnd.on2.vp8";
                str3 = str;
                iM52708c = -1;
                obj2 = null;
                obj2 = null;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null || (xj3VarM57872a = xj3.m57872a(new rq2(this.f54314P))) == null) {
                    str8 = str3;
                    obj = obj2;
                } else {
                    str8 = "video/dolby-vision";
                    obj = xj3VarM57872a.f59757a;
                }
                boolean z10 = this.f54328b0;
                ?? r23 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i31 = (z10 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23 || (i28 = this.f54349s) == i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = (this.f54346p * i24) / (this.f54345o * i28);
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23 && this.f54301C == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23 && (i12 = this.f54347q) == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f || this.f54305G == -1.0f || this.f54306H == -1.0f || this.f54307I == -1.0f || this.f54308J == -1.0f || this.f54309K == -1.0f || this.f54310L == -1.0f || this.f54311M == -1.0f || this.f54312N == -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else if (this.f54313O == -1.0f) {
                        bArr = null;
                        i26 = 0;
                    } else {
                        bArr = new byte[25];
                        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                        i26 = 0;
                        byteBufferOrder.put((byte) 0);
                        byteBufferOrder.putShort((short) ((this.f54304F * 50000.0f) + 0.5f));
                        byteBufferOrder.putShort((short) ((this.f54305G * 50000.0f) + 0.5f));
                        byteBufferOrder.putShort((short) ((this.f54306H * 50000.0f) + 0.5f));
                        byteBufferOrder.putShort((short) ((this.f54307I * 50000.0f) + 0.5f));
                        byteBufferOrder.putShort((short) ((this.f54308J * 50000.0f) + 0.5f));
                        byteBufferOrder.putShort((short) ((this.f54309K * 50000.0f) + 0.5f));
                        byteBufferOrder.putShort((short) ((this.f54310L * 50000.0f) + 0.5f));
                        byteBufferOrder.putShort((short) ((this.f54311M * 50000.0f) + 0.5f));
                        byteBufferOrder.putShort((short) (this.f54312N + 0.5f));
                        byteBufferOrder.putShort((short) (this.f54313O + 0.5f));
                        byteBufferOrder.putShort((short) this.f54302D);
                        byteBufferOrder.putShort((short) this.f54303E);
                    }
                    la4 la4Var = new la4();
                    la4Var.m52217a(i16);
                    la4Var.m52218b(i13);
                    la4Var.m52219c(i15);
                    la4Var.m52220d(bArr);
                    la4Var.m52221e(i12);
                    la4Var.m52222f(i25);
                    y15 y15VarM52223g = la4Var.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null && C9408ra.f55416w0.containsKey(str9)) {
                        iIntValue = ((Integer) C9408ra.f55416w0.get(this.f54327b)).intValue();
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0 || Float.compare(this.f54352v, LlmConfig.TEMPERATURE_MIN) != 0 || Float.compare(this.f54353w, LlmConfig.TEMPERATURE_MIN) != 0) {
                        i27 = iIntValue;
                    } else if (Float.compare(this.f54354x, LlmConfig.TEMPERATURE_MIN) == 0) {
                        i27 = i26;
                    } else if (Float.compare(this.f54354x, 90.0f) == 0) {
                        i27 = 90;
                    } else {
                        i27 = 180;
                        if (Float.compare(this.f54354x, -180.0f) != 0 && Float.compare(this.f54354x, 180.0f) != 0) {
                            if (Float.compare(this.f54354x, -90.0f) == 0) {
                                i27 = 270;
                            } else {
                                i27 = iIntValue;
                            }
                        }
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g);
                } else if (!"application/x-subrip".equals(str8) && !"text/x-ssa".equals(str8) && !"text/vtt".equals(str8) && !"application/vobsub".equals(str8) && !"application/pgs".equals(str8) && !"application/dvbsubs".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null && !C9408ra.f55416w0.containsKey(str10)) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i31);
                gt5Var.m50028x0(r23);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 1:
                byte[] bArr2 = this.f54343m;
                listM52736s = bArr2 == null ? null : m94.m52736s(bArr2);
                str2 = "video/x-vnd.on2.vp9";
                obj2 = listM52736s;
                str3 = str2;
                iM52708c = -1;
                obj2 = null;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z11 = this.f54328b0;
                ?? r24 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i32 = (z11 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var2 = new la4();
                    la4Var2.m52217a(i16);
                    la4Var2.m52218b(i13);
                    la4Var2.m52219c(i15);
                    la4Var2.m52220d(bArr);
                    la4Var2.m52221e(i12);
                    la4Var2.m52222f(i25);
                    y15 y15VarM52223g2 = la4Var2.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g2);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i32);
                gt5Var.m50028x0(r24);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 2:
                byte[] bArr3 = this.f54343m;
                str2 = "video/av01";
                if (bArr3 == null) {
                    str3 = "video/av01";
                    iM52708c = -1;
                    obj2 = null;
                    obj2 = null;
                    i12 = -1;
                    i11 = -1;
                    i13 = -1;
                    i16 = -1;
                    i15 = -1;
                    i14 = -1;
                    if (this.f54314P != null) {
                        break;
                    }
                    str8 = str3;
                    obj = obj2;
                    boolean z12 = this.f54328b0;
                    ?? r25 = obj2;
                    if (true != this.f54326a0) {
                        i22 = 0;
                    } else {
                        i22 = 2;
                    }
                    int i33 = (z12 ? 1 : 0) | i22;
                    gt5Var = new gt5();
                    if (C9676yh.m58223a(str8)) {
                        gt5Var.m49995h(this.f54315Q);
                        gt5Var.m49997i(this.f54317S);
                        gt5Var.m49999j(this.f54318T);
                        gt5Var.m50001k(iM52708c);
                    } else if (C9676yh.m58224b(str8)) {
                        if (this.f54350t == 0) {
                            i29 = this.f54348r;
                            i23 = -1;
                            if (i29 == -1) {
                                i29 = this.f54345o;
                            }
                            this.f54348r = i29;
                            i30 = this.f54349s;
                            if (i30 == -1) {
                                i30 = this.f54346p;
                            }
                            this.f54349s = i30;
                        } else {
                            i23 = -1;
                        }
                        i24 = this.f54348r;
                        if (i24 != i23) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (i16 == i23) {
                            if (i15 != i23) {
                                i16 = i23;
                            } else if (i13 == i23) {
                                i16 = this.f54299A;
                                i15 = this.f54300B;
                                i13 = this.f54301C;
                            } else {
                                i16 = this.f54299A;
                                i15 = this.f54300B;
                                i13 = this.f54301C;
                            }
                        }
                        if (i12 == i23) {
                            i12 = 8;
                        }
                        if (i11 == i23) {
                            i25 = this.f54347q;
                            if (i25 == i23) {
                                i25 = 8;
                            }
                        } else {
                            i25 = i11;
                        }
                        if (this.f54304F != -1.0f) {
                            i26 = 0;
                            bArr = null;
                        } else {
                            i26 = 0;
                            bArr = null;
                        }
                        la4 la4Var3 = new la4();
                        la4Var3.m52217a(i16);
                        la4Var3.m52218b(i13);
                        la4Var3.m52219c(i15);
                        la4Var3.m52220d(bArr);
                        la4Var3.m52221e(i12);
                        la4Var3.m52222f(i25);
                        y15 y15VarM52223g3 = la4Var3.m52223g();
                        str9 = this.f54327b;
                        if (str9 == null) {
                            iIntValue = i23;
                        } else {
                            iIntValue = i23;
                        }
                        if (this.f54351u == 0) {
                            i27 = iIntValue;
                        } else {
                            i27 = iIntValue;
                        }
                        gt5Var.m49952B0(this.f54345o);
                        gt5Var.m49954C0(this.f54346p);
                        gt5Var.m49985c(f10);
                        gt5Var.m49981a(i27);
                        gt5Var.m49987d(this.f54355y);
                        gt5Var.m49989e(this.f54356z);
                        gt5Var.m49991f(y15VarM52223g3);
                    } else if (!"application/x-subrip".equals(str8)) {
                        throw C8896dj.m48237b("Unexpected MIME type.", null);
                    }
                    str10 = this.f54327b;
                    if (str10 != null) {
                        gt5Var.m49998i0(this.f54327b);
                    }
                    gt5Var.m49996h0(i10);
                    if (true != this.f54325a) {
                        str11 = "video/x-matroska";
                    } else {
                        str11 = "video/webm";
                    }
                    gt5Var.m50020t0(str11);
                    gt5Var.m50022u0(str8);
                    gt5Var.m50024v0(i14);
                    gt5Var.m50002k0(this.f54330c0);
                    gt5Var.m50004l0(i33);
                    gt5Var.m50028x0(r25);
                    gt5Var.m50014q0(obj);
                    gt5Var.m50030y0(this.f54344n);
                    this.f54334e0 = gt5Var.m50013q();
                    return;
                }
                listM52736s = m94.m52736s(bArr3);
                C8918e5 c8918e5M48525a = C8918e5.m48525a(this.f54343m);
                if (c8918e5M48525a != null) {
                    String str14 = c8918e5M48525a.f46732e;
                    i11 = c8918e5M48525a.f46728a;
                    str3 = "video/av01";
                    obj2 = str14;
                    i12 = i11;
                    i13 = c8918e5M48525a.f46730c;
                    i14 = -1;
                    i15 = c8918e5M48525a.f46731d;
                    i16 = c8918e5M48525a.f46729b;
                    obj2 = listM52736s;
                    iM52708c = -1;
                    if (this.f54314P != null) {
                        break;
                    }
                    str8 = str3;
                    obj = obj2;
                    boolean z13 = this.f54328b0;
                    ?? r26 = obj2;
                    if (true != this.f54326a0) {
                        i22 = 0;
                    } else {
                        i22 = 2;
                    }
                    int i34 = (z13 ? 1 : 0) | i22;
                    gt5Var = new gt5();
                    if (C9676yh.m58223a(str8)) {
                        gt5Var.m49995h(this.f54315Q);
                        gt5Var.m49997i(this.f54317S);
                        gt5Var.m49999j(this.f54318T);
                        gt5Var.m50001k(iM52708c);
                    } else if (C9676yh.m58224b(str8)) {
                        if (this.f54350t == 0) {
                            i29 = this.f54348r;
                            i23 = -1;
                            if (i29 == -1) {
                                i29 = this.f54345o;
                            }
                            this.f54348r = i29;
                            i30 = this.f54349s;
                            if (i30 == -1) {
                                i30 = this.f54346p;
                            }
                            this.f54349s = i30;
                        } else {
                            i23 = -1;
                        }
                        i24 = this.f54348r;
                        if (i24 != i23) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (i16 == i23) {
                            if (i15 != i23) {
                                i16 = i23;
                            } else if (i13 == i23) {
                                i16 = this.f54299A;
                                i15 = this.f54300B;
                                i13 = this.f54301C;
                            } else {
                                i16 = this.f54299A;
                                i15 = this.f54300B;
                                i13 = this.f54301C;
                            }
                        }
                        if (i12 == i23) {
                            i12 = 8;
                        }
                        if (i11 == i23) {
                            i25 = this.f54347q;
                            if (i25 == i23) {
                                i25 = 8;
                            }
                        } else {
                            i25 = i11;
                        }
                        if (this.f54304F != -1.0f) {
                            i26 = 0;
                            bArr = null;
                        } else {
                            i26 = 0;
                            bArr = null;
                        }
                        la4 la4Var4 = new la4();
                        la4Var4.m52217a(i16);
                        la4Var4.m52218b(i13);
                        la4Var4.m52219c(i15);
                        la4Var4.m52220d(bArr);
                        la4Var4.m52221e(i12);
                        la4Var4.m52222f(i25);
                        y15 y15VarM52223g4 = la4Var4.m52223g();
                        str9 = this.f54327b;
                        if (str9 == null) {
                            iIntValue = i23;
                        } else {
                            iIntValue = i23;
                        }
                        if (this.f54351u == 0) {
                            i27 = iIntValue;
                        } else {
                            i27 = iIntValue;
                        }
                        gt5Var.m49952B0(this.f54345o);
                        gt5Var.m49954C0(this.f54346p);
                        gt5Var.m49985c(f10);
                        gt5Var.m49981a(i27);
                        gt5Var.m49987d(this.f54355y);
                        gt5Var.m49989e(this.f54356z);
                        gt5Var.m49991f(y15VarM52223g4);
                    } else if (!"application/x-subrip".equals(str8)) {
                        throw C8896dj.m48237b("Unexpected MIME type.", null);
                    }
                    str10 = this.f54327b;
                    if (str10 != null) {
                        gt5Var.m49998i0(this.f54327b);
                    }
                    gt5Var.m49996h0(i10);
                    if (true != this.f54325a) {
                        str11 = "video/x-matroska";
                    } else {
                        str11 = "video/webm";
                    }
                    gt5Var.m50020t0(str11);
                    gt5Var.m50022u0(str8);
                    gt5Var.m50024v0(i14);
                    gt5Var.m50002k0(this.f54330c0);
                    gt5Var.m50004l0(i34);
                    gt5Var.m50028x0(r26);
                    gt5Var.m50014q0(obj);
                    gt5Var.m50030y0(this.f54344n);
                    this.f54334e0 = gt5Var.m50013q();
                    return;
                }
                obj2 = listM52736s;
                str3 = str2;
                iM52708c = -1;
                obj2 = null;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z14 = this.f54328b0;
                ?? r27 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i35 = (z14 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var5 = new la4();
                    la4Var5.m52217a(i16);
                    la4Var5.m52218b(i13);
                    la4Var5.m52219c(i15);
                    la4Var5.m52220d(bArr);
                    la4Var5.m52221e(i12);
                    la4Var5.m52222f(i25);
                    y15 y15VarM52223g5 = la4Var5.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g5);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i35);
                gt5Var.m50028x0(r27);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 3:
                str = "video/mpeg2";
                str3 = str;
                iM52708c = -1;
                obj2 = null;
                obj2 = null;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z15 = this.f54328b0;
                ?? r28 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i36 = (z15 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var6 = new la4();
                    la4Var6.m52217a(i16);
                    la4Var6.m52218b(i13);
                    la4Var6.m52219c(i15);
                    la4Var6.m52220d(bArr);
                    la4Var6.m52221e(i12);
                    la4Var6.m52222f(i25);
                    y15 y15VarM52223g6 = la4Var6.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g6);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i36);
                gt5Var.m50028x0(r28);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 4:
            case 5:
            case 6:
                byte[] bArr4 = this.f54343m;
                listM52736s = bArr4 == null ? null : Collections.singletonList(bArr4);
                str2 = "video/mp4v-es";
                obj2 = listM52736s;
                str3 = str2;
                iM52708c = -1;
                obj2 = null;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z16 = this.f54328b0;
                ?? r29 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i37 = (z16 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var7 = new la4();
                    la4Var7.m52217a(i16);
                    la4Var7.m52218b(i13);
                    la4Var7.m52219c(i15);
                    la4Var7.m52220d(bArr);
                    la4Var7.m52221e(i12);
                    la4Var7.m52222f(i25);
                    y15 y15VarM52223g7 = la4Var7.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g7);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i37);
                gt5Var.m50028x0(r29);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 7:
                C8956f5 c8956f5M49054a = C8956f5.m49054a(new rq2(m54199k(this.f54329c)));
                List list = c8956f5M49054a.f47337a;
                this.f54336f0 = c8956f5M49054a.f47338b;
                String str15 = c8956f5M49054a.f47348l;
                i17 = c8956f5M49054a.f47343g;
                i18 = c8956f5M49054a.f47345i;
                i19 = c8956f5M49054a.f47344h;
                i12 = c8956f5M49054a.f47341e;
                i20 = c8956f5M49054a.f47342f;
                str4 = "video/avc";
                obj2 = list;
                obj2 = str15;
                i13 = i19;
                str3 = str4;
                i14 = -1;
                i15 = i18;
                i16 = i17;
                i11 = i20;
                iM52708c = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z17 = this.f54328b0;
                ?? r210 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i38 = (z17 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var8 = new la4();
                    la4Var8.m52217a(i16);
                    la4Var8.m52218b(i13);
                    la4Var8.m52219c(i15);
                    la4Var8.m52220d(bArr);
                    la4Var8.m52221e(i12);
                    la4Var8.m52222f(i25);
                    y15 y15VarM52223g8 = la4Var8.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g8);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i38);
                gt5Var.m50028x0(r210);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 8:
                C9553v6 c9553v6M56846a = C9553v6.m56846a(new rq2(m54199k(this.f54329c)));
                List list2 = c9553v6M56846a.f58346a;
                this.f54336f0 = c9553v6M56846a.f58347b;
                String str16 = c9553v6M56846a.f58359n;
                i17 = c9553v6M56846a.f58353h;
                i18 = c9553v6M56846a.f58355j;
                i19 = c9553v6M56846a.f58354i;
                int i39 = c9553v6M56846a.f58351f;
                i20 = c9553v6M56846a.f58352g;
                str4 = "video/hevc";
                obj2 = list2;
                obj2 = str16;
                i12 = i39;
                i13 = i19;
                str3 = str4;
                i14 = -1;
                i15 = i18;
                i16 = i17;
                i11 = i20;
                iM52708c = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z18 = this.f54328b0;
                ?? r211 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i310 = (z18 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var9 = new la4();
                    la4Var9.m52217a(i16);
                    la4Var9.m52218b(i13);
                    la4Var9.m52219c(i15);
                    la4Var9.m52220d(bArr);
                    la4Var9.m52221e(i12);
                    la4Var9.m52222f(i25);
                    y15 y15VarM52223g9 = la4Var9.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g9);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i310);
                gt5Var.m50028x0(r211);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 9:
                Pair pairM54189h = m54189h(new rq2(m54199k(this.f54329c)));
                str13 = (String) pairM54189h.first;
                listM52736s = (List) pairM54189h.second;
                str3 = str13;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                obj2 = listM52736s;
                iM52708c = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z19 = this.f54328b0;
                ?? r212 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i311 = (z19 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var10 = new la4();
                    la4Var10.m52217a(i16);
                    la4Var10.m52218b(i13);
                    la4Var10.m52219c(i15);
                    la4Var10.m52220d(bArr);
                    la4Var10.m52221e(i12);
                    la4Var10.m52222f(i25);
                    y15 y15VarM52223g10 = la4Var10.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g10);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i311);
                gt5Var.m50028x0(r212);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 10:
                str5 = "video/x-unknown";
                obj2 = null;
                str3 = str5;
                iM52708c = -1;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z110 = this.f54328b0;
                ?? r213 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i312 = (z110 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var11 = new la4();
                    la4Var11.m52217a(i16);
                    la4Var11.m52218b(i13);
                    la4Var11.m52219c(i15);
                    la4Var11.m52220d(bArr);
                    la4Var11.m52221e(i12);
                    la4Var11.m52222f(i25);
                    y15 y15VarM52223g11 = la4Var11.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g11);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i312);
                gt5Var.m50028x0(r213);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 11:
                listM52736s = m54190i(m54199k(str12));
                i21 = 8192;
                str6 = "audio/vorbis";
                obj2 = null;
                i14 = i21;
                str3 = str6;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                obj2 = listM52736s;
                iM52708c = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z111 = this.f54328b0;
                ?? r214 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i313 = (z111 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var12 = new la4();
                    la4Var12.m52217a(i16);
                    la4Var12.m52218b(i13);
                    la4Var12.m52219c(i15);
                    la4Var12.m52220d(bArr);
                    la4Var12.m52221e(i12);
                    la4Var12.m52222f(i25);
                    y15 y15VarM52223g12 = la4Var12.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g12);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i313);
                gt5Var.m50028x0(r214);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 12:
                listM52736s = new ArrayList(3);
                listM52736s.add(m54199k(this.f54329c));
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                listM52736s.add(byteBufferAllocate.order(byteOrder).putLong(this.f54319U).array());
                listM52736s.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.f54320V).array());
                i21 = 5760;
                str6 = "audio/opus";
                obj2 = null;
                i14 = i21;
                str3 = str6;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                obj2 = listM52736s;
                iM52708c = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z112 = this.f54328b0;
                ?? r215 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i314 = (z112 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var13 = new la4();
                    la4Var13.m52217a(i16);
                    la4Var13.m52218b(i13);
                    la4Var13.m52219c(i15);
                    la4Var13.m52220d(bArr);
                    la4Var13.m52221e(i12);
                    la4Var13.m52222f(i25);
                    y15 y15VarM52223g13 = la4Var13.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g13);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i314);
                gt5Var.m50028x0(r215);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 13:
                List listSingletonList = Collections.singletonList(m54199k(str12));
                C9626x4 c9626x4M58121a = C9663y4.m58121a(this.f54343m);
                this.f54318T = c9626x4M58121a.f59518a;
                this.f54315Q = c9626x4M58121a.f59519b;
                obj2 = c9626x4M58121a.f59520c;
                str5 = "audio/mp4a-latm";
                obj2 = listSingletonList;
                str3 = str5;
                iM52708c = -1;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z113 = this.f54328b0;
                ?? r216 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i315 = (z113 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var14 = new la4();
                    la4Var14.m52217a(i16);
                    la4Var14.m52218b(i13);
                    la4Var14.m52219c(i15);
                    la4Var14.m52220d(bArr);
                    la4Var14.m52221e(i12);
                    la4Var14.m52222f(i25);
                    y15 y15VarM52223g14 = la4Var14.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g14);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i315);
                gt5Var.m50028x0(r216);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 14:
                str7 = "audio/mpeg-L2";
                obj2 = null;
                str3 = str7;
                iM52708c = -1;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = 4096;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z114 = this.f54328b0;
                ?? r217 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i316 = (z114 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var15 = new la4();
                    la4Var15.m52217a(i16);
                    la4Var15.m52218b(i13);
                    la4Var15.m52219c(i15);
                    la4Var15.m52220d(bArr);
                    la4Var15.m52221e(i12);
                    la4Var15.m52222f(i25);
                    y15 y15VarM52223g15 = la4Var15.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g15);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i316);
                gt5Var.m50028x0(r217);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 15:
                str7 = "audio/mpeg";
                obj2 = null;
                str3 = str7;
                iM52708c = -1;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = 4096;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z115 = this.f54328b0;
                ?? r218 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i317 = (z115 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var16 = new la4();
                    la4Var16.m52217a(i16);
                    la4Var16.m52218b(i13);
                    la4Var16.m52219c(i15);
                    la4Var16.m52220d(bArr);
                    la4Var16.m52221e(i12);
                    la4Var16.m52222f(i25);
                    y15 y15VarM52223g16 = la4Var16.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g16);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i317);
                gt5Var.m50028x0(r218);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 16:
                str5 = "audio/ac3";
                obj2 = null;
                str3 = str5;
                iM52708c = -1;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z116 = this.f54328b0;
                ?? r219 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i318 = (z116 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var17 = new la4();
                    la4Var17.m52217a(i16);
                    la4Var17.m52218b(i13);
                    la4Var17.m52219c(i15);
                    la4Var17.m52220d(bArr);
                    la4Var17.m52221e(i12);
                    la4Var17.m52222f(i25);
                    y15 y15VarM52223g17 = la4Var17.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g17);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i318);
                gt5Var.m50028x0(r219);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 17:
                str5 = "audio/eac3";
                obj2 = null;
                str3 = str5;
                iM52708c = -1;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z117 = this.f54328b0;
                ?? r2110 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i319 = (z117 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var18 = new la4();
                    la4Var18.m52217a(i16);
                    la4Var18.m52218b(i13);
                    la4Var18.m52219c(i15);
                    la4Var18.m52220d(bArr);
                    la4Var18.m52221e(i12);
                    la4Var18.m52222f(i25);
                    y15 y15VarM52223g18 = la4Var18.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g18);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i319);
                gt5Var.m50028x0(r2110);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 18:
                this.f54321W = new C9330p7();
                str5 = "audio/true-hd";
                obj2 = null;
                str3 = str5;
                iM52708c = -1;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z118 = this.f54328b0;
                ?? r2111 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i3110 = (z118 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var19 = new la4();
                    la4Var19.m52217a(i16);
                    la4Var19.m52218b(i13);
                    la4Var19.m52219c(i15);
                    la4Var19.m52220d(bArr);
                    la4Var19.m52221e(i12);
                    la4Var19.m52222f(i25);
                    y15 y15VarM52223g19 = la4Var19.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g19);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i3110);
                gt5Var.m50028x0(r2111);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 19:
                this.f54322X = true;
                str5 = "audio/vnd.dts";
                obj2 = null;
                str3 = str5;
                iM52708c = -1;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z119 = this.f54328b0;
                ?? r2112 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i3111 = (z119 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var110 = new la4();
                    la4Var110.m52217a(i16);
                    la4Var110.m52218b(i13);
                    la4Var110.m52219c(i15);
                    la4Var110.m52220d(bArr);
                    la4Var110.m52221e(i12);
                    la4Var110.m52222f(i25);
                    y15 y15VarM52223g110 = la4Var110.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g110);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i3111);
                gt5Var.m50028x0(r2112);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 20:
                str5 = "audio/vnd.dts.hd;profile=lbr";
                obj2 = null;
                str3 = str5;
                iM52708c = -1;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z1110 = this.f54328b0;
                ?? r2113 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i3112 = (z1110 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var111 = new la4();
                    la4Var111.m52217a(i16);
                    la4Var111.m52218b(i13);
                    la4Var111.m52219c(i15);
                    la4Var111.m52220d(bArr);
                    la4Var111.m52221e(i12);
                    la4Var111.m52222f(i25);
                    y15 y15VarM52223g111 = la4Var111.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g111);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i3112);
                gt5Var.m50028x0(r2113);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 21:
                str5 = "audio/vnd.dts.hd";
                obj2 = null;
                str3 = str5;
                iM52708c = -1;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z1111 = this.f54328b0;
                ?? r2114 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i3113 = (z1111 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var112 = new la4();
                    la4Var112.m52217a(i16);
                    la4Var112.m52218b(i13);
                    la4Var112.m52219c(i15);
                    la4Var112.m52220d(bArr);
                    la4Var112.m52221e(i12);
                    la4Var112.m52222f(i25);
                    y15 y15VarM52223g112 = la4Var112.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g112);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i3113);
                gt5Var.m50028x0(r2114);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 22:
                listM52736s = Collections.singletonList(m54199k(str12));
                iM52708c2 = m93.m52708c(this.f54316R, ByteOrder.LITTLE_ENDIAN);
                str13 = "audio/flac";
                break;
            case 23:
                listM52736s = Collections.singletonList(m54199k(str12));
                iM52708c2 = m93.m52708c(this.f54316R, ByteOrder.LITTLE_ENDIAN);
                str13 = "audio/alac";
                break;
            case 24:
                if (m54198j(new rq2(m54199k(this.f54329c)))) {
                    iM52708c = m93.m52708c(this.f54316R, ByteOrder.LITTLE_ENDIAN);
                    if (iM52708c == 0) {
                        int i40 = this.f54316R;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i40).length() + 64);
                        sb2.append("Unsupported PCM bit depth: ");
                        sb2.append(i40);
                        sb2.append(". Setting mimeType to audio/x-unknown");
                        t82.m56035c("MatroskaExtractor", sb2.toString());
                    }
                    obj2 = null;
                    str3 = str13;
                    i12 = -1;
                    i11 = -1;
                    i13 = -1;
                    i16 = -1;
                    i15 = -1;
                    i14 = -1;
                    if (this.f54314P != null) {
                        break;
                    }
                    str8 = str3;
                    obj = obj2;
                    boolean z1112 = this.f54328b0;
                    ?? r2115 = obj2;
                    if (true != this.f54326a0) {
                        i22 = 0;
                    } else {
                        i22 = 2;
                    }
                    int i3114 = (z1112 ? 1 : 0) | i22;
                    gt5Var = new gt5();
                    if (C9676yh.m58223a(str8)) {
                        gt5Var.m49995h(this.f54315Q);
                        gt5Var.m49997i(this.f54317S);
                        gt5Var.m49999j(this.f54318T);
                        gt5Var.m50001k(iM52708c);
                    } else if (C9676yh.m58224b(str8)) {
                        if (this.f54350t == 0) {
                            i29 = this.f54348r;
                            i23 = -1;
                            if (i29 == -1) {
                                i29 = this.f54345o;
                            }
                            this.f54348r = i29;
                            i30 = this.f54349s;
                            if (i30 == -1) {
                                i30 = this.f54346p;
                            }
                            this.f54349s = i30;
                        } else {
                            i23 = -1;
                        }
                        i24 = this.f54348r;
                        if (i24 != i23) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (i16 == i23) {
                            if (i15 != i23) {
                                i16 = i23;
                            } else if (i13 == i23) {
                                i16 = this.f54299A;
                                i15 = this.f54300B;
                                i13 = this.f54301C;
                            } else {
                                i16 = this.f54299A;
                                i15 = this.f54300B;
                                i13 = this.f54301C;
                            }
                        }
                        if (i12 == i23) {
                            i12 = 8;
                        }
                        if (i11 == i23) {
                            i25 = this.f54347q;
                            if (i25 == i23) {
                                i25 = 8;
                            }
                        } else {
                            i25 = i11;
                        }
                        if (this.f54304F != -1.0f) {
                            i26 = 0;
                            bArr = null;
                        } else {
                            i26 = 0;
                            bArr = null;
                        }
                        la4 la4Var113 = new la4();
                        la4Var113.m52217a(i16);
                        la4Var113.m52218b(i13);
                        la4Var113.m52219c(i15);
                        la4Var113.m52220d(bArr);
                        la4Var113.m52221e(i12);
                        la4Var113.m52222f(i25);
                        y15 y15VarM52223g113 = la4Var113.m52223g();
                        str9 = this.f54327b;
                        if (str9 == null) {
                            iIntValue = i23;
                        } else {
                            iIntValue = i23;
                        }
                        if (this.f54351u == 0) {
                            i27 = iIntValue;
                        } else {
                            i27 = iIntValue;
                        }
                        gt5Var.m49952B0(this.f54345o);
                        gt5Var.m49954C0(this.f54346p);
                        gt5Var.m49985c(f10);
                        gt5Var.m49981a(i27);
                        gt5Var.m49987d(this.f54355y);
                        gt5Var.m49989e(this.f54356z);
                        gt5Var.m49991f(y15VarM52223g113);
                    } else if (!"application/x-subrip".equals(str8)) {
                        throw C8896dj.m48237b("Unexpected MIME type.", null);
                    }
                    str10 = this.f54327b;
                    if (str10 != null) {
                        gt5Var.m49998i0(this.f54327b);
                    }
                    gt5Var.m49996h0(i10);
                    if (true != this.f54325a) {
                        str11 = "video/x-matroska";
                    } else {
                        str11 = "video/webm";
                    }
                    gt5Var.m50020t0(str11);
                    gt5Var.m50022u0(str8);
                    gt5Var.m50024v0(i14);
                    gt5Var.m50002k0(this.f54330c0);
                    gt5Var.m50004l0(i3114);
                    gt5Var.m50028x0(r2115);
                    gt5Var.m50014q0(obj);
                    gt5Var.m50030y0(this.f54344n);
                    this.f54334e0 = gt5Var.m50013q();
                    return;
                }
                t82.m56035c("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                obj2 = null;
                str3 = "audio/x-unknown";
                iM52708c = -1;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z1113 = this.f54328b0;
                ?? r2116 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i3115 = (z1113 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var114 = new la4();
                    la4Var114.m52217a(i16);
                    la4Var114.m52218b(i13);
                    la4Var114.m52219c(i15);
                    la4Var114.m52220d(bArr);
                    la4Var114.m52221e(i12);
                    la4Var114.m52222f(i25);
                    y15 y15VarM52223g114 = la4Var114.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g114);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i3115);
                gt5Var.m50028x0(r2116);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 25:
                iM52708c = m93.m52708c(this.f54316R, ByteOrder.LITTLE_ENDIAN);
                if (iM52708c == 0) {
                    int i41 = this.f54316R;
                    StringBuilder sb3 = new StringBuilder(String.valueOf(i41).length() + 78);
                    sb3.append("Unsupported little endian PCM bit depth: ");
                    sb3.append(i41);
                    sb3.append(". Setting mimeType to audio/x-unknown");
                    t82.m56035c("MatroskaExtractor", sb3.toString());
                    obj2 = null;
                    str3 = "audio/x-unknown";
                    iM52708c = -1;
                    i12 = -1;
                    i11 = -1;
                    i13 = -1;
                    i16 = -1;
                    i15 = -1;
                    i14 = -1;
                    if (this.f54314P != null) {
                        break;
                    }
                    str8 = str3;
                    obj = obj2;
                    boolean z1114 = this.f54328b0;
                    ?? r2117 = obj2;
                    if (true != this.f54326a0) {
                        i22 = 0;
                    } else {
                        i22 = 2;
                    }
                    int i3116 = (z1114 ? 1 : 0) | i22;
                    gt5Var = new gt5();
                    if (C9676yh.m58223a(str8)) {
                        gt5Var.m49995h(this.f54315Q);
                        gt5Var.m49997i(this.f54317S);
                        gt5Var.m49999j(this.f54318T);
                        gt5Var.m50001k(iM52708c);
                    } else if (C9676yh.m58224b(str8)) {
                        if (this.f54350t == 0) {
                            i29 = this.f54348r;
                            i23 = -1;
                            if (i29 == -1) {
                                i29 = this.f54345o;
                            }
                            this.f54348r = i29;
                            i30 = this.f54349s;
                            if (i30 == -1) {
                                i30 = this.f54346p;
                            }
                            this.f54349s = i30;
                        } else {
                            i23 = -1;
                        }
                        i24 = this.f54348r;
                        if (i24 != i23) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (i16 == i23) {
                            if (i15 != i23) {
                                i16 = i23;
                            } else if (i13 == i23) {
                                i16 = this.f54299A;
                                i15 = this.f54300B;
                                i13 = this.f54301C;
                            } else {
                                i16 = this.f54299A;
                                i15 = this.f54300B;
                                i13 = this.f54301C;
                            }
                        }
                        if (i12 == i23) {
                            i12 = 8;
                        }
                        if (i11 == i23) {
                            i25 = this.f54347q;
                            if (i25 == i23) {
                                i25 = 8;
                            }
                        } else {
                            i25 = i11;
                        }
                        if (this.f54304F != -1.0f) {
                            i26 = 0;
                            bArr = null;
                        } else {
                            i26 = 0;
                            bArr = null;
                        }
                        la4 la4Var115 = new la4();
                        la4Var115.m52217a(i16);
                        la4Var115.m52218b(i13);
                        la4Var115.m52219c(i15);
                        la4Var115.m52220d(bArr);
                        la4Var115.m52221e(i12);
                        la4Var115.m52222f(i25);
                        y15 y15VarM52223g115 = la4Var115.m52223g();
                        str9 = this.f54327b;
                        if (str9 == null) {
                            iIntValue = i23;
                        } else {
                            iIntValue = i23;
                        }
                        if (this.f54351u == 0) {
                            i27 = iIntValue;
                        } else {
                            i27 = iIntValue;
                        }
                        gt5Var.m49952B0(this.f54345o);
                        gt5Var.m49954C0(this.f54346p);
                        gt5Var.m49985c(f10);
                        gt5Var.m49981a(i27);
                        gt5Var.m49987d(this.f54355y);
                        gt5Var.m49989e(this.f54356z);
                        gt5Var.m49991f(y15VarM52223g115);
                    } else if (!"application/x-subrip".equals(str8)) {
                        throw C8896dj.m48237b("Unexpected MIME type.", null);
                    }
                    str10 = this.f54327b;
                    if (str10 != null) {
                        gt5Var.m49998i0(this.f54327b);
                    }
                    gt5Var.m49996h0(i10);
                    if (true != this.f54325a) {
                        str11 = "video/x-matroska";
                    } else {
                        str11 = "video/webm";
                    }
                    gt5Var.m50020t0(str11);
                    gt5Var.m50022u0(str8);
                    gt5Var.m50024v0(i14);
                    gt5Var.m50002k0(this.f54330c0);
                    gt5Var.m50004l0(i3116);
                    gt5Var.m50028x0(r2117);
                    gt5Var.m50014q0(obj);
                    gt5Var.m50030y0(this.f54344n);
                    this.f54334e0 = gt5Var.m50013q();
                    return;
                }
                obj2 = null;
                str3 = str13;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z1115 = this.f54328b0;
                ?? r2118 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i3117 = (z1115 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var116 = new la4();
                    la4Var116.m52217a(i16);
                    la4Var116.m52218b(i13);
                    la4Var116.m52219c(i15);
                    la4Var116.m52220d(bArr);
                    la4Var116.m52221e(i12);
                    la4Var116.m52222f(i25);
                    y15 y15VarM52223g116 = la4Var116.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g116);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i3117);
                gt5Var.m50028x0(r2118);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 26:
                iM52708c = m93.m52708c(this.f54316R, ByteOrder.BIG_ENDIAN);
                if (iM52708c == 0) {
                    int i42 = this.f54316R;
                    StringBuilder sb4 = new StringBuilder(String.valueOf(i42).length() + 75);
                    sb4.append("Unsupported big endian PCM bit depth: ");
                    sb4.append(i42);
                    sb4.append(". Setting mimeType to audio/x-unknown");
                    t82.m56035c("MatroskaExtractor", sb4.toString());
                    obj2 = null;
                    str3 = "audio/x-unknown";
                    iM52708c = -1;
                    i12 = -1;
                    i11 = -1;
                    i13 = -1;
                    i16 = -1;
                    i15 = -1;
                    i14 = -1;
                    if (this.f54314P != null) {
                        break;
                    }
                    str8 = str3;
                    obj = obj2;
                    boolean z1116 = this.f54328b0;
                    ?? r2119 = obj2;
                    if (true != this.f54326a0) {
                        i22 = 0;
                    } else {
                        i22 = 2;
                    }
                    int i3118 = (z1116 ? 1 : 0) | i22;
                    gt5Var = new gt5();
                    if (C9676yh.m58223a(str8)) {
                        gt5Var.m49995h(this.f54315Q);
                        gt5Var.m49997i(this.f54317S);
                        gt5Var.m49999j(this.f54318T);
                        gt5Var.m50001k(iM52708c);
                    } else if (C9676yh.m58224b(str8)) {
                        if (this.f54350t == 0) {
                            i29 = this.f54348r;
                            i23 = -1;
                            if (i29 == -1) {
                                i29 = this.f54345o;
                            }
                            this.f54348r = i29;
                            i30 = this.f54349s;
                            if (i30 == -1) {
                                i30 = this.f54346p;
                            }
                            this.f54349s = i30;
                        } else {
                            i23 = -1;
                        }
                        i24 = this.f54348r;
                        if (i24 != i23) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (i16 == i23) {
                            if (i15 != i23) {
                                i16 = i23;
                            } else if (i13 == i23) {
                                i16 = this.f54299A;
                                i15 = this.f54300B;
                                i13 = this.f54301C;
                            } else {
                                i16 = this.f54299A;
                                i15 = this.f54300B;
                                i13 = this.f54301C;
                            }
                        }
                        if (i12 == i23) {
                            i12 = 8;
                        }
                        if (i11 == i23) {
                            i25 = this.f54347q;
                            if (i25 == i23) {
                                i25 = 8;
                            }
                        } else {
                            i25 = i11;
                        }
                        if (this.f54304F != -1.0f) {
                            i26 = 0;
                            bArr = null;
                        } else {
                            i26 = 0;
                            bArr = null;
                        }
                        la4 la4Var117 = new la4();
                        la4Var117.m52217a(i16);
                        la4Var117.m52218b(i13);
                        la4Var117.m52219c(i15);
                        la4Var117.m52220d(bArr);
                        la4Var117.m52221e(i12);
                        la4Var117.m52222f(i25);
                        y15 y15VarM52223g117 = la4Var117.m52223g();
                        str9 = this.f54327b;
                        if (str9 == null) {
                            iIntValue = i23;
                        } else {
                            iIntValue = i23;
                        }
                        if (this.f54351u == 0) {
                            i27 = iIntValue;
                        } else {
                            i27 = iIntValue;
                        }
                        gt5Var.m49952B0(this.f54345o);
                        gt5Var.m49954C0(this.f54346p);
                        gt5Var.m49985c(f10);
                        gt5Var.m49981a(i27);
                        gt5Var.m49987d(this.f54355y);
                        gt5Var.m49989e(this.f54356z);
                        gt5Var.m49991f(y15VarM52223g117);
                    } else if (!"application/x-subrip".equals(str8)) {
                        throw C8896dj.m48237b("Unexpected MIME type.", null);
                    }
                    str10 = this.f54327b;
                    if (str10 != null) {
                        gt5Var.m49998i0(this.f54327b);
                    }
                    gt5Var.m49996h0(i10);
                    if (true != this.f54325a) {
                        str11 = "video/x-matroska";
                    } else {
                        str11 = "video/webm";
                    }
                    gt5Var.m50020t0(str11);
                    gt5Var.m50022u0(str8);
                    gt5Var.m50024v0(i14);
                    gt5Var.m50002k0(this.f54330c0);
                    gt5Var.m50004l0(i3118);
                    gt5Var.m50028x0(r2119);
                    gt5Var.m50014q0(obj);
                    gt5Var.m50030y0(this.f54344n);
                    this.f54334e0 = gt5Var.m50013q();
                    return;
                }
                obj2 = null;
                str3 = str13;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z1117 = this.f54328b0;
                ?? r21110 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i3119 = (z1117 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var118 = new la4();
                    la4Var118.m52217a(i16);
                    la4Var118.m52218b(i13);
                    la4Var118.m52219c(i15);
                    la4Var118.m52220d(bArr);
                    la4Var118.m52221e(i12);
                    la4Var118.m52222f(i25);
                    y15 y15VarM52223g118 = la4Var118.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g118);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i3119);
                gt5Var.m50028x0(r21110);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 27:
                iM52708c = m93.m52709d(this.f54316R, ByteOrder.LITTLE_ENDIAN);
                if (iM52708c == 0) {
                    int i43 = this.f54316R;
                    StringBuilder sb5 = new StringBuilder(String.valueOf(i43).length() + 79);
                    sb5.append("Unsupported floating point PCM bit depth: ");
                    sb5.append(i43);
                    sb5.append(". Setting mimeType to audio/x-unknown");
                    t82.m56035c("MatroskaExtractor", sb5.toString());
                    obj2 = null;
                    str3 = "audio/x-unknown";
                    iM52708c = -1;
                    i12 = -1;
                    i11 = -1;
                    i13 = -1;
                    i16 = -1;
                    i15 = -1;
                    i14 = -1;
                    if (this.f54314P != null) {
                        break;
                    }
                    str8 = str3;
                    obj = obj2;
                    boolean z1118 = this.f54328b0;
                    ?? r21111 = obj2;
                    if (true != this.f54326a0) {
                        i22 = 0;
                    } else {
                        i22 = 2;
                    }
                    int i31110 = (z1118 ? 1 : 0) | i22;
                    gt5Var = new gt5();
                    if (C9676yh.m58223a(str8)) {
                        gt5Var.m49995h(this.f54315Q);
                        gt5Var.m49997i(this.f54317S);
                        gt5Var.m49999j(this.f54318T);
                        gt5Var.m50001k(iM52708c);
                    } else if (C9676yh.m58224b(str8)) {
                        if (this.f54350t == 0) {
                            i29 = this.f54348r;
                            i23 = -1;
                            if (i29 == -1) {
                                i29 = this.f54345o;
                            }
                            this.f54348r = i29;
                            i30 = this.f54349s;
                            if (i30 == -1) {
                                i30 = this.f54346p;
                            }
                            this.f54349s = i30;
                        } else {
                            i23 = -1;
                        }
                        i24 = this.f54348r;
                        if (i24 != i23) {
                            f10 = -1.0f;
                        } else {
                            f10 = -1.0f;
                        }
                        if (i16 == i23) {
                            if (i15 != i23) {
                                i16 = i23;
                            } else if (i13 == i23) {
                                i16 = this.f54299A;
                                i15 = this.f54300B;
                                i13 = this.f54301C;
                            } else {
                                i16 = this.f54299A;
                                i15 = this.f54300B;
                                i13 = this.f54301C;
                            }
                        }
                        if (i12 == i23) {
                            i12 = 8;
                        }
                        if (i11 == i23) {
                            i25 = this.f54347q;
                            if (i25 == i23) {
                                i25 = 8;
                            }
                        } else {
                            i25 = i11;
                        }
                        if (this.f54304F != -1.0f) {
                            i26 = 0;
                            bArr = null;
                        } else {
                            i26 = 0;
                            bArr = null;
                        }
                        la4 la4Var119 = new la4();
                        la4Var119.m52217a(i16);
                        la4Var119.m52218b(i13);
                        la4Var119.m52219c(i15);
                        la4Var119.m52220d(bArr);
                        la4Var119.m52221e(i12);
                        la4Var119.m52222f(i25);
                        y15 y15VarM52223g119 = la4Var119.m52223g();
                        str9 = this.f54327b;
                        if (str9 == null) {
                            iIntValue = i23;
                        } else {
                            iIntValue = i23;
                        }
                        if (this.f54351u == 0) {
                            i27 = iIntValue;
                        } else {
                            i27 = iIntValue;
                        }
                        gt5Var.m49952B0(this.f54345o);
                        gt5Var.m49954C0(this.f54346p);
                        gt5Var.m49985c(f10);
                        gt5Var.m49981a(i27);
                        gt5Var.m49987d(this.f54355y);
                        gt5Var.m49989e(this.f54356z);
                        gt5Var.m49991f(y15VarM52223g119);
                    } else if (!"application/x-subrip".equals(str8)) {
                        throw C8896dj.m48237b("Unexpected MIME type.", null);
                    }
                    str10 = this.f54327b;
                    if (str10 != null) {
                        gt5Var.m49998i0(this.f54327b);
                    }
                    gt5Var.m49996h0(i10);
                    if (true != this.f54325a) {
                        str11 = "video/x-matroska";
                    } else {
                        str11 = "video/webm";
                    }
                    gt5Var.m50020t0(str11);
                    gt5Var.m50022u0(str8);
                    gt5Var.m50024v0(i14);
                    gt5Var.m50002k0(this.f54330c0);
                    gt5Var.m50004l0(i31110);
                    gt5Var.m50028x0(r21111);
                    gt5Var.m50014q0(obj);
                    gt5Var.m50030y0(this.f54344n);
                    this.f54334e0 = gt5Var.m50013q();
                    return;
                }
                obj2 = null;
                str3 = str13;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z1119 = this.f54328b0;
                ?? r21112 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i31111 = (z1119 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var1110 = new la4();
                    la4Var1110.m52217a(i16);
                    la4Var1110.m52218b(i13);
                    la4Var1110.m52219c(i15);
                    la4Var1110.m52220d(bArr);
                    la4Var1110.m52221e(i12);
                    la4Var1110.m52222f(i25);
                    y15 y15VarM52223g1110 = la4Var1110.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g1110);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i31111);
                gt5Var.m50028x0(r21112);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 28:
                obj2 = null;
                str3 = "application/x-subrip";
                iM52708c = -1;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z11110 = this.f54328b0;
                ?? r21113 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i31112 = (z11110 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var1111 = new la4();
                    la4Var1111.m52217a(i16);
                    la4Var1111.m52218b(i13);
                    la4Var1111.m52219c(i15);
                    la4Var1111.m52220d(bArr);
                    la4Var1111.m52221e(i12);
                    la4Var1111.m52222f(i25);
                    y15 y15VarM52223g1111 = la4Var1111.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g1111);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i31112);
                gt5Var.m50028x0(r21113);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 29:
            case 30:
                byte[] bArr5 = C9408ra.f55411r0;
                listM52736s = m94.m52737t(C9408ra.f55412s0, m54199k(this.f54329c));
                str3 = "text/x-ssa";
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                obj2 = listM52736s;
                iM52708c = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z11111 = this.f54328b0;
                ?? r21114 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i31113 = (z11111 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var1112 = new la4();
                    la4Var1112.m52217a(i16);
                    la4Var1112.m52218b(i13);
                    la4Var1112.m52219c(i15);
                    la4Var1112.m52220d(bArr);
                    la4Var1112.m52221e(i12);
                    la4Var1112.m52222f(i25);
                    y15 y15VarM52223g1112 = la4Var1112.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g1112);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i31113);
                gt5Var.m50028x0(r21114);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 31:
                obj2 = null;
                str3 = "text/vtt";
                iM52708c = -1;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z11112 = this.f54328b0;
                ?? r21115 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i31114 = (z11112 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var1113 = new la4();
                    la4Var1113.m52217a(i16);
                    la4Var1113.m52218b(i13);
                    la4Var1113.m52219c(i15);
                    la4Var1113.m52220d(bArr);
                    la4Var1113.m52221e(i12);
                    la4Var1113.m52222f(i25);
                    y15 y15VarM52223g1113 = la4Var1113.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g1113);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i31114);
                gt5Var.m50028x0(r21115);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 32:
                listM52736s = m94.m52736s(m54199k(str12));
                str3 = "application/vobsub";
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                obj2 = listM52736s;
                iM52708c = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z11113 = this.f54328b0;
                ?? r21116 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i31115 = (z11113 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var1114 = new la4();
                    la4Var1114.m52217a(i16);
                    la4Var1114.m52218b(i13);
                    la4Var1114.m52219c(i15);
                    la4Var1114.m52220d(bArr);
                    la4Var1114.m52221e(i12);
                    la4Var1114.m52222f(i25);
                    y15 y15VarM52223g1114 = la4Var1114.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g1114);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i31115);
                gt5Var.m50028x0(r21116);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 33:
                str3 = "application/pgs";
                obj2 = null;
                iM52708c = -1;
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z11114 = this.f54328b0;
                ?? r21117 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i31116 = (z11114 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var1115 = new la4();
                    la4Var1115.m52217a(i16);
                    la4Var1115.m52218b(i13);
                    la4Var1115.m52219c(i15);
                    la4Var1115.m52220d(bArr);
                    la4Var1115.m52221e(i12);
                    la4Var1115.m52222f(i25);
                    y15 y15VarM52223g1115 = la4Var1115.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g1115);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i31116);
                gt5Var.m50028x0(r21117);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            case 34:
                byte[] bArr6 = new byte[4];
                System.arraycopy(m54199k(str12), 0, bArr6, 0, 4);
                listM52736s = m94.m52736s(bArr6);
                str3 = "application/dvbsubs";
                i12 = -1;
                i11 = -1;
                i13 = -1;
                i16 = -1;
                i15 = -1;
                i14 = -1;
                obj2 = listM52736s;
                iM52708c = -1;
                if (this.f54314P != null) {
                    break;
                }
                str8 = str3;
                obj = obj2;
                boolean z11115 = this.f54328b0;
                ?? r21118 = obj2;
                if (true != this.f54326a0) {
                    i22 = 0;
                } else {
                    i22 = 2;
                }
                int i31117 = (z11115 ? 1 : 0) | i22;
                gt5Var = new gt5();
                if (C9676yh.m58223a(str8)) {
                    gt5Var.m49995h(this.f54315Q);
                    gt5Var.m49997i(this.f54317S);
                    gt5Var.m49999j(this.f54318T);
                    gt5Var.m50001k(iM52708c);
                } else if (C9676yh.m58224b(str8)) {
                    if (this.f54350t == 0) {
                        i29 = this.f54348r;
                        i23 = -1;
                        if (i29 == -1) {
                            i29 = this.f54345o;
                        }
                        this.f54348r = i29;
                        i30 = this.f54349s;
                        if (i30 == -1) {
                            i30 = this.f54346p;
                        }
                        this.f54349s = i30;
                    } else {
                        i23 = -1;
                    }
                    i24 = this.f54348r;
                    if (i24 != i23) {
                        f10 = -1.0f;
                    } else {
                        f10 = -1.0f;
                    }
                    if (i16 == i23) {
                        if (i15 != i23) {
                            i16 = i23;
                        } else if (i13 == i23) {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        } else {
                            i16 = this.f54299A;
                            i15 = this.f54300B;
                            i13 = this.f54301C;
                        }
                    }
                    if (i12 == i23) {
                        i12 = 8;
                    }
                    if (i11 == i23) {
                        i25 = this.f54347q;
                        if (i25 == i23) {
                            i25 = 8;
                        }
                    } else {
                        i25 = i11;
                    }
                    if (this.f54304F != -1.0f) {
                        i26 = 0;
                        bArr = null;
                    } else {
                        i26 = 0;
                        bArr = null;
                    }
                    la4 la4Var1116 = new la4();
                    la4Var1116.m52217a(i16);
                    la4Var1116.m52218b(i13);
                    la4Var1116.m52219c(i15);
                    la4Var1116.m52220d(bArr);
                    la4Var1116.m52221e(i12);
                    la4Var1116.m52222f(i25);
                    y15 y15VarM52223g1116 = la4Var1116.m52223g();
                    str9 = this.f54327b;
                    if (str9 == null) {
                        iIntValue = i23;
                    } else {
                        iIntValue = i23;
                    }
                    if (this.f54351u == 0) {
                        i27 = iIntValue;
                    } else {
                        i27 = iIntValue;
                    }
                    gt5Var.m49952B0(this.f54345o);
                    gt5Var.m49954C0(this.f54346p);
                    gt5Var.m49985c(f10);
                    gt5Var.m49981a(i27);
                    gt5Var.m49987d(this.f54355y);
                    gt5Var.m49989e(this.f54356z);
                    gt5Var.m49991f(y15VarM52223g1116);
                } else if (!"application/x-subrip".equals(str8)) {
                    throw C8896dj.m48237b("Unexpected MIME type.", null);
                }
                str10 = this.f54327b;
                if (str10 != null) {
                    gt5Var.m49998i0(this.f54327b);
                }
                gt5Var.m49996h0(i10);
                if (true != this.f54325a) {
                    str11 = "video/x-matroska";
                } else {
                    str11 = "video/webm";
                }
                gt5Var.m50020t0(str11);
                gt5Var.m50022u0(str8);
                gt5Var.m50024v0(i14);
                gt5Var.m50002k0(this.f54330c0);
                gt5Var.m50004l0(i31117);
                gt5Var.m50028x0(r21118);
                gt5Var.m50014q0(obj);
                gt5Var.m50030y0(this.f54344n);
                this.f54334e0 = gt5Var.m50013q();
                return;
            default:
                throw C8896dj.m48237b("Unrecognized codec identifier.", null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m54192b(SparseArray sparseArray, long j10, long j11, long j12) {
        char c10;
        long j13;
        long jM53323a;
        long jM53323a2;
        long j14;
        C9524ue c9524ueM56548g;
        if (this.f54335f != 2) {
            return;
        }
        List list = (List) sparseArray.get(this.f54331d);
        if (this.f54324Z || list == null || list.isEmpty()) {
            return;
        }
        if (list.isEmpty()) {
            c10 = 0;
            jM53323a = -9223372036854775807L;
            j13 = -9223372036854775807L;
        } else {
            int iMin = Math.min(list.size(), 20);
            double d10 = 0.0d;
            int i10 = -1;
            int i11 = 0;
            while (i11 < iMin) {
                C9259na c9259na = (C9259na) list.get(i11);
                if (c9259na.m53323a() > 10000000) {
                    break;
                }
                int i12 = i11 + 1;
                if (i11 < list.size() - 1) {
                    C9259na c9259na2 = (C9259na) list.get(i12);
                    long jM53324b = c9259na2.m53324b() + c9259na2.m53325c();
                    long jM53324b2 = c9259na.m53324b() + c9259na.m53325c();
                    jM53323a2 = c9259na2.m53323a() - c9259na.m53323a();
                    j14 = jM53324b - jM53324b2;
                } else {
                    long jM53324b3 = c9259na.m53324b() + c9259na.m53325c();
                    jM53323a2 = j10 - c9259na.m53323a();
                    j14 = (j11 + j12) - jM53324b3;
                }
                long j15 = jM53323a2;
                if (j15 > 0) {
                    double d11 = j14 / j15;
                    if (d11 > d10) {
                        i10 = i11;
                        d10 = d11;
                    }
                }
                i11 = i12;
            }
            c10 = 0;
            j13 = -9223372036854775807L;
            jM53323a = i10 == -1 ? -9223372036854775807L : ((C9259na) list.get(i10)).m53323a();
        }
        if (jM53323a != j13) {
            lv5 lv5Var = this.f54334e0;
            lv5Var.getClass();
            C9524ue c9524ue = lv5Var.f52277l;
            C8998g9 c8998g9 = new C8998g9(jM53323a);
            if (c9524ue == null) {
                InterfaceC9486td[] interfaceC9486tdArr = new InterfaceC9486td[1];
                interfaceC9486tdArr[c10] = c8998g9;
                c9524ueM56548g = new C9524ue(j13, interfaceC9486tdArr);
            } else {
                InterfaceC9486td[] interfaceC9486tdArr2 = new InterfaceC9486td[1];
                interfaceC9486tdArr2[c10] = c8998g9;
                c9524ueM56548g = c9524ue.m56548g(interfaceC9486tdArr2);
            }
            gt5 gt5VarM52485a = this.f54334e0.m52485a();
            gt5VarM52485a.m50016r0(c9524ueM56548g);
            this.f54334e0 = gt5VarM52485a.m50013q();
            this.f54324Z = true;
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m54193c(LongSparseArray longSparseArray) {
        if (this.f54323Y || longSparseArray.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(longSparseArray.size());
        for (int i10 = 0; i10 < longSparseArray.size(); i10++) {
            C9146ka c9146ka = (C9146ka) longSparseArray.valueAt(i10);
            long j10 = c9146ka.f51263e;
            if (j10 == 0 || j10 == this.f54333e) {
                C8812b9 c8812b9 = new C8812b9();
                c8812b9.m46875a(m93.m52697R(c9146ka.f51260b));
                c8812b9.m46876b(m93.m52697R(c9146ka.f51261c));
                c8812b9.m46877c(c9146ka.f51262d);
                if (c9146ka.f51264f != null) {
                    c8812b9.m46878d(new ox5(c9146ka.f51265g, c9146ka.f51264f));
                }
                arrayList.add(c8812b9.m46879e());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        lv5 lv5Var = this.f54334e0;
        lv5Var.getClass();
        gt5 gt5VarM52485a = lv5Var.m52485a();
        C9524ue c9524ue = lv5Var.f52277l;
        gt5VarM52485a.m50016r0(c9524ue != null ? c9524ue.m56548g((InterfaceC9486td[]) arrayList.toArray(new InterfaceC8848c9[0])) : new C9524ue(arrayList));
        this.f54334e0 = gt5VarM52485a.m50013q();
        this.f54323Y = true;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m54194d() {
        this.f54332d0.getClass();
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int m54195e() {
        return this.f54339i;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m54196f(int i10) {
        this.f54339i = i10;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m54197g(String str) {
        this.f54330c0 = str;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m54198j(rq2 rq2Var) throws C8896dj {
        try {
            int iM55251T = rq2Var.m55251T();
            if (iM55251T == 1) {
                return true;
            }
            if (iM55251T == 65534) {
                rq2Var.m55238G(20);
                int iM55265i = rq2Var.m55265i();
                if (tg3.m56131a(iM55265i, this.f54315Q)) {
                    this.f54317S = tg3.m56132b(iM55265i);
                }
                if (rq2Var.m55260d() == C9408ra.f55415v0.getMostSignificantBits() && rq2Var.m55260d() == C9408ra.f55415v0.getLeastSignificantBits()) {
                    return true;
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw C8896dj.m48237b("Error parsing MS/ACM codec private", null);
        }
    }

    /* JADX INFO: renamed from: k */
    public final byte[] m54199k(String str) throws C8896dj {
        byte[] bArr = this.f54343m;
        if (bArr != null) {
            return bArr;
        }
        throw C8896dj.m48237b("Missing CodecPrivate for codec ".concat(String.valueOf(str)), null);
    }
}
