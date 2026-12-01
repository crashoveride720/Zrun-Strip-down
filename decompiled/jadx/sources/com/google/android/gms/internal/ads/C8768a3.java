package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.platform.comapi.map.NodeType;
import com.p259uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C11759a0;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.a3 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8768a3 extends uw5 implements InterfaceC9326p3 {

    /* JADX INFO: renamed from: L1 */
    public static final int[] f42506L1 = {ScreenUtil.DEFAULT_HEIGHT, FeatureCodes.ADVANCE_BEAUTY, 1440, 1280, 960, 854, ScreenUtil.SCREEN_SIZE_Y_LARGE, UIMsg.MsgDefine.MSG_NETWORK_CHANNEL, 480};

    /* JADX INFO: renamed from: M1 */
    public static boolean f42507M1;

    /* JADX INFO: renamed from: N1 */
    public static boolean f42508N1;

    /* JADX INFO: renamed from: A1 */
    public boolean f42509A1;

    /* JADX INFO: renamed from: B1 */
    public long f42510B1;

    /* JADX INFO: renamed from: C1 */
    public int f42511C1;

    /* JADX INFO: renamed from: D1 */
    public df0 f42512D1;

    /* JADX INFO: renamed from: E1 */
    public df0 f42513E1;

    /* JADX INFO: renamed from: F1 */
    public int f42514F1;

    /* JADX INFO: renamed from: G1 */
    public int f42515G1;

    /* JADX INFO: renamed from: H0 */
    public final Context f42516H0;

    /* JADX INFO: renamed from: H1 */
    public InterfaceC9252n3 f42517H1;

    /* JADX INFO: renamed from: I0 */
    public final boolean f42518I0;

    /* JADX INFO: renamed from: I1 */
    public long f42519I1;

    /* JADX INFO: renamed from: J0 */
    public final C9365q4 f42520J0;

    /* JADX INFO: renamed from: J1 */
    public boolean f42521J1;

    /* JADX INFO: renamed from: K0 */
    public final boolean f42522K0;

    /* JADX INFO: renamed from: K1 */
    public int f42523K1;

    /* JADX INFO: renamed from: L0 */
    public final C9364q3 f42524L0;

    /* JADX INFO: renamed from: M0 */
    public final C9289o3 f42525M0;

    /* JADX INFO: renamed from: N0 */
    public final C9400r2 f42526N0;

    /* JADX INFO: renamed from: O0 */
    public final C8915e2 f42527O0;

    /* JADX INFO: renamed from: P0 */
    public final long f42528P0;

    /* JADX INFO: renamed from: Q0 */
    public final C9401r3 f42529Q0;

    /* JADX INFO: renamed from: R0 */
    public final PriorityQueue f42530R0;

    /* JADX INFO: renamed from: S0 */
    public C9661y2 f42531S0;

    /* JADX INFO: renamed from: T0 */
    public boolean f42532T0;

    /* JADX INFO: renamed from: U0 */
    public boolean f42533U0;

    /* JADX INFO: renamed from: V0 */
    public boolean f42534V0;

    /* JADX INFO: renamed from: W0 */
    public boolean f42535W0;

    /* JADX INFO: renamed from: X0 */
    public InterfaceC9589w4 f42536X0;

    /* JADX INFO: renamed from: Y0 */
    public boolean f42537Y0;

    /* JADX INFO: renamed from: Z0 */
    public int f42538Z0;

    /* JADX INFO: renamed from: a1 */
    public List f42539a1;

    /* JADX INFO: renamed from: b1 */
    public Surface f42540b1;

    /* JADX INFO: renamed from: g1 */
    public zzadw f42541g1;

    /* JADX INFO: renamed from: p1 */
    public sr2 f42542p1;

    /* JADX INFO: renamed from: r1 */
    public boolean f42543r1;

    /* JADX INFO: renamed from: s1 */
    public int f42544s1;

    /* JADX INFO: renamed from: t1 */
    public int f42545t1;

    /* JADX INFO: renamed from: u1 */
    public long f42546u1;

    /* JADX INFO: renamed from: v1 */
    public int f42547v1;

    /* JADX INFO: renamed from: w1 */
    public int f42548w1;

    /* JADX INFO: renamed from: x1 */
    public int f42549x1;

    /* JADX INFO: renamed from: y1 */
    public pn5 f42550y1;

    /* JADX INFO: renamed from: z1 */
    public long f42551z1;

    public C8768a3(C9624x2 c9624x2) {
        super(c9624x2.m57683e().getApplicationContext(), 2, c9624x2.m57685g(), c9624x2.m57684f(), false, LlmConfig.TEMPERATURE_MIN);
        Context applicationContext = c9624x2.m57683e().getApplicationContext();
        this.f42516H0 = applicationContext;
        this.f42536X0 = null;
        this.f42520J0 = new C9365q4(c9624x2.m57686h(), c9624x2.m57687i());
        this.f42518I0 = this.f42536X0 == null;
        C9364q3 c9364q3 = new C9364q3(applicationContext, this, 0L, true);
        this.f42524L0 = c9364q3;
        c9364q3.m54538a(50000L);
        this.f42525M0 = new C9289o3();
        this.f42526N0 = new C9400r2(new InterfaceC9325p2() { // from class: com.google.android.gms.internal.ads.z2
            @Override // com.google.android.gms.internal.ads.InterfaceC9325p2
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo51081a(float f10) {
                this.f60669a.m45963U1(f10);
            }
        });
        HashSet hashSet = C9371qa.f54885a;
        this.f42522K0 = "NVIDIA".equals(Build.MANUFACTURER);
        this.f42542p1 = sr2.f56557c;
        this.f42544s1 = 1;
        this.f42545t1 = 0;
        this.f42512D1 = df0.f45924d;
        this.f42515G1 = 0;
        this.f42513E1 = null;
        this.f42514F1 = -1000;
        this.f42519I1 = -9223372036854775807L;
        this.f42527O0 = new C8915e2();
        this.f42530R0 = new PriorityQueue();
        this.f42528P0 = -15000L;
        this.f42529Q0 = new C9401r3(1.0f);
        this.f42550y1 = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005c, code lost:
    
        if (r3.equals("video/x-vnd.on2.vp8") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a4, code lost:
    
        if (r3.equals("video/mp4v-es") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00bc, code lost:
    
        if (r3.equals("video/av01") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c5, code lost:
    
        if (r3.equals("video/3gpp") != false) goto L57;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: L1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m45928L1(lw5 lw5Var, lv5 lv5Var) {
        int i10 = lv5Var.f52288w;
        int i11 = lv5Var.f52289x;
        if (i10 != -1 && i11 != -1) {
            String str = lv5Var.f52281p;
            str.getClass();
            if ("video/dolby-vision".equals(str)) {
                Pair pairM47254e = bs1.m47254e(lv5Var);
                if (pairM47254e == null) {
                    str = "video/hevc";
                } else {
                    int iIntValue = ((Integer) pairM47254e.first).intValue();
                    if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                        str = "video/avc";
                    } else if (iIntValue == 1024) {
                        str = "video/av01";
                    } else {
                        str = "video/hevc";
                    }
                }
            }
            int i12 = 4;
            switch (str.hashCode()) {
                case -1664118616:
                    break;
                case -1662735862:
                    break;
                case -1662541442:
                    if (str.equals("video/hevc")) {
                        return Math.max(BmLocated.ALIGN_BOTTOM, ((i10 * i11) * 3) / 4);
                    }
                    break;
                case 1187890754:
                    break;
                case 1331836730:
                    if (str.equals("video/avc")) {
                        HashSet hashSet = C9371qa.f54885a;
                        String str2 = Build.MODEL;
                        if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !lw5Var.f52314f)))) {
                            String str3 = m93.f52494a;
                            return ((((i10 + 15) / 16) * ((i11 + 15) / 16)) * LogType.UNEXP_OTHER) / 4;
                        }
                    }
                    break;
                case 1599127256:
                    break;
                case 1599127257:
                    if (str.equals("video/x-vnd.on2.vp9")) {
                        i12 = 8;
                        return ((i10 * i11) * 3) / i12;
                    }
                    break;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: S1 */
    public static int m45929S1(lw5 lw5Var, lv5 lv5Var) {
        int i10 = lv5Var.f52282q;
        if (i10 == -1) {
            return m45928L1(lw5Var, lv5Var);
        }
        List list = lv5Var.f52284s;
        int size = list.size();
        int length = 0;
        for (int i11 = 0; i11 < size; i11++) {
            length += ((byte[]) list.get(i11)).length;
        }
        return i10 + length;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x0132  */
    /* JADX WARN: Code duplicated, block: B:105:0x013c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0146  */
    /* JADX WARN: Code duplicated, block: B:111:0x0150  */
    /* JADX WARN: Code duplicated, block: B:114:0x015a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0164  */
    /* JADX WARN: Code duplicated, block: B:120:0x016e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0178  */
    /* JADX WARN: Code duplicated, block: B:126:0x0182  */
    /* JADX WARN: Code duplicated, block: B:129:0x018c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0196  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:138:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:144:0x01be  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:153:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:159:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:162:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:165:0x0204  */
    /* JADX WARN: Code duplicated, block: B:168:0x020e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0218  */
    /* JADX WARN: Code duplicated, block: B:174:0x0222  */
    /* JADX WARN: Code duplicated, block: B:177:0x022c  */
    /* JADX WARN: Code duplicated, block: B:180:0x0236  */
    /* JADX WARN: Code duplicated, block: B:183:0x0240  */
    /* JADX WARN: Code duplicated, block: B:186:0x024a  */
    /* JADX WARN: Code duplicated, block: B:189:0x0254  */
    /* JADX WARN: Code duplicated, block: B:192:0x025e  */
    /* JADX WARN: Code duplicated, block: B:195:0x0268  */
    /* JADX WARN: Code duplicated, block: B:198:0x0272  */
    /* JADX WARN: Code duplicated, block: B:201:0x027c  */
    /* JADX WARN: Code duplicated, block: B:204:0x0286  */
    /* JADX WARN: Code duplicated, block: B:207:0x0290  */
    /* JADX WARN: Code duplicated, block: B:210:0x029a  */
    /* JADX WARN: Code duplicated, block: B:213:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:216:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:219:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:222:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:225:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:228:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:231:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:234:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:237:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:240:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:243:0x0308  */
    /* JADX WARN: Code duplicated, block: B:246:0x0312  */
    /* JADX WARN: Code duplicated, block: B:249:0x031c  */
    /* JADX WARN: Code duplicated, block: B:252:0x0326  */
    /* JADX WARN: Code duplicated, block: B:255:0x0330  */
    /* JADX WARN: Code duplicated, block: B:258:0x033a  */
    /* JADX WARN: Code duplicated, block: B:261:0x0344  */
    /* JADX WARN: Code duplicated, block: B:264:0x034e  */
    /* JADX WARN: Code duplicated, block: B:267:0x0358  */
    /* JADX WARN: Code duplicated, block: B:270:0x0362  */
    /* JADX WARN: Code duplicated, block: B:273:0x036c  */
    /* JADX WARN: Code duplicated, block: B:276:0x0376  */
    /* JADX WARN: Code duplicated, block: B:279:0x0380  */
    /* JADX WARN: Code duplicated, block: B:282:0x038a  */
    /* JADX WARN: Code duplicated, block: B:285:0x0394  */
    /* JADX WARN: Code duplicated, block: B:288:0x039e  */
    /* JADX WARN: Code duplicated, block: B:291:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:294:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:297:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:300:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:303:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:306:0x03da  */
    /* JADX WARN: Code duplicated, block: B:309:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:312:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:315:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:318:0x0402  */
    /* JADX WARN: Code duplicated, block: B:321:0x040c  */
    /* JADX WARN: Code duplicated, block: B:324:0x0416  */
    /* JADX WARN: Code duplicated, block: B:327:0x0420  */
    /* JADX WARN: Code duplicated, block: B:330:0x042a  */
    /* JADX WARN: Code duplicated, block: B:333:0x0434  */
    /* JADX WARN: Code duplicated, block: B:336:0x043e  */
    /* JADX WARN: Code duplicated, block: B:339:0x0448  */
    /* JADX WARN: Code duplicated, block: B:342:0x0452  */
    /* JADX WARN: Code duplicated, block: B:345:0x045c  */
    /* JADX WARN: Code duplicated, block: B:348:0x0466  */
    /* JADX WARN: Code duplicated, block: B:351:0x0470  */
    /* JADX WARN: Code duplicated, block: B:354:0x047a  */
    /* JADX WARN: Code duplicated, block: B:357:0x0484  */
    /* JADX WARN: Code duplicated, block: B:360:0x048e  */
    /* JADX WARN: Code duplicated, block: B:363:0x0498  */
    /* JADX WARN: Code duplicated, block: B:366:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:369:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:372:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:375:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:378:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:381:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:384:0x04de  */
    /* JADX WARN: Code duplicated, block: B:387:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:390:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:393:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:396:0x0506  */
    /* JADX WARN: Code duplicated, block: B:399:0x0510  */
    /* JADX WARN: Code duplicated, block: B:402:0x051a  */
    /* JADX WARN: Code duplicated, block: B:405:0x0524  */
    /* JADX WARN: Code duplicated, block: B:408:0x052e  */
    /* JADX WARN: Code duplicated, block: B:411:0x0538  */
    /* JADX WARN: Code duplicated, block: B:414:0x0542  */
    /* JADX WARN: Code duplicated, block: B:417:0x054c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:420:0x0556  */
    /* JADX WARN: Code duplicated, block: B:423:0x0560  */
    /* JADX WARN: Code duplicated, block: B:426:0x056a  */
    /* JADX WARN: Code duplicated, block: B:429:0x0574  */
    /* JADX WARN: Code duplicated, block: B:432:0x057e  */
    /* JADX WARN: Code duplicated, block: B:435:0x0588  */
    /* JADX WARN: Code duplicated, block: B:438:0x0592  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077 A[Catch: all -> 0x0070, TRY_ENTER, TryCatch #0 {, blocks: (B:7:0x000d, B:509:0x0672, B:10:0x0013, B:12:0x001c, B:508:0x066e, B:43:0x0077, B:46:0x0082, B:78:0x00e1, B:501:0x065a), top: B:514:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:441:0x059c  */
    /* JADX WARN: Code duplicated, block: B:444:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:447:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:450:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:453:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:456:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:459:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:462:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:465:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:468:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082 A[Catch: all -> 0x0070, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000d, B:509:0x0672, B:10:0x0013, B:12:0x001c, B:508:0x066e, B:43:0x0077, B:46:0x0082, B:78:0x00e1, B:501:0x065a), top: B:514:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:471:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:474:0x0608  */
    /* JADX WARN: Code duplicated, block: B:477:0x0611  */
    /* JADX WARN: Code duplicated, block: B:480:0x061a  */
    /* JADX WARN: Code duplicated, block: B:483:0x0623  */
    /* JADX WARN: Code duplicated, block: B:486:0x062c  */
    /* JADX WARN: Code duplicated, block: B:489:0x0635  */
    /* JADX WARN: Code duplicated, block: B:492:0x063e  */
    /* JADX WARN: Code duplicated, block: B:495:0x0647  */
    /* JADX WARN: Code duplicated, block: B:498:0x0650  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:501:0x065a A[Catch: all -> 0x0070, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000d, B:509:0x0672, B:10:0x0013, B:12:0x001c, B:508:0x066e, B:43:0x0077, B:46:0x0082, B:78:0x00e1, B:501:0x065a), top: B:514:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:505:0x0664  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1 A[Catch: all -> 0x0070, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000d, B:509:0x0672, B:10:0x0013, B:12:0x001c, B:508:0x066e, B:43:0x0077, B:46:0x0082, B:78:0x00e1, B:501:0x065a), top: B:514:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:81:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:87:0x0100  */
    /* JADX WARN: Code duplicated, block: B:90:0x010a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0114  */
    /* JADX WARN: Code duplicated, block: B:96:0x011e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0128  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:327:0x0420
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: X1 */
    public static final boolean m45931X1(java.lang.String r5) {
        /*
            Method dump skipped, instruction units count: 2290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C8768a3.m45931X1(java.lang.String):boolean");
    }

    /* JADX INFO: renamed from: Y1 */
    public static final boolean m45932Y1(lw5 lw5Var) {
        return Build.VERSION.SDK_INT >= 35 && lw5Var.f52316h;
    }

    /* JADX INFO: renamed from: Z1 */
    public static List m45933Z1(Context context, ww5 ww5Var, lv5 lv5Var, boolean z10, boolean z11) throws yw5 {
        String str = lv5Var.f52281p;
        if (str == null) {
            return m94.m52735r();
        }
        if ("video/dolby-vision".equals(str) && !C9586w2.m57231a(context)) {
            List listM48954d = ex5.m48954d(ww5Var, lv5Var, z10, z11);
            if (!listM48954d.isEmpty()) {
                return listM48954d;
            }
        }
        return ex5.m48953c(ww5Var, lv5Var, z10, z11);
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: A0 */
    public final boolean mo45934A0(lv5 lv5Var) throws lj5 {
        InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
        if (interfaceC9589w4 == null || interfaceC9589w4.mo49581i()) {
            return true;
        }
        try {
            interfaceC9589w4.mo49570W0(lv5Var);
            return true;
        } catch (C9551v4 e10) {
            throw m58251U(e10, lv5Var, false, NodeType.E_PARTICLE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: B0 */
    public final void mo45935B0(wi5 wi5Var) throws lj5 {
        C8915e2 c8915e2;
        y15 y15Var;
        lw5 lw5VarM56783r0 = m56783r0();
        lw5VarM56783r0.getClass();
        String str = lw5VarM56783r0.f52310b;
        ByteBuffer byteBuffer = wi5Var.f59110d;
        if (byteBuffer != null) {
            boolean zEquals = str.equals("video/av01");
            if (!byteBuffer.isReadOnly()) {
                lv5 lv5VarM56779p0 = m56779p0();
                boolean z10 = (lv5VarM56779p0 == null || (y15Var = lv5VarM56779p0.f52254G) == null || y15Var.f60045e <= 8) ? false : true;
                boolean zEquals2 = str.equals("video/hevc");
                if (this.f42535W0) {
                    if (zEquals) {
                        C8879d2.m48012a(byteBuffer);
                        c8915e2 = this.f42527O0;
                        if (c8915e2 != null) {
                            c8915e2.m48490b(byteBuffer);
                        }
                    } else if (zEquals2) {
                        C9437s2.m55418b(byteBuffer);
                    }
                } else if (z10 && this.f42533U0) {
                    if (zEquals) {
                        C8879d2.m48013b(byteBuffer);
                        c8915e2 = this.f42527O0;
                        if (c8915e2 != null) {
                            c8915e2.m48490b(byteBuffer);
                        }
                    } else if (zEquals2) {
                        C9437s2.m55417a(byteBuffer);
                    }
                } else if (zEquals) {
                    c8915e2 = this.f42527O0;
                    if (c8915e2 != null) {
                        c8915e2.m48490b(byteBuffer);
                    }
                }
            } else if (zEquals) {
                c8915e2 = this.f42527O0;
                if (c8915e2 != null && wi5Var.m54707c()) {
                    c8915e2.m48490b(byteBuffer);
                }
            }
        }
        this.f42523K1 = 0;
        int iMo45937C0 = mo45937C0(wi5Var);
        if (Build.VERSION.SDK_INT < 34 || (iMo45937C0 & 32) == 0) {
            this.f42549x1++;
        }
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: C */
    public final boolean mo45936C() {
        boolean zM56769j1 = m56769j1();
        InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
        if (interfaceC9589w4 != null) {
            return interfaceC9589w4.mo49567T0(zM56769j1);
        }
        if (zM56769j1 && m56777o0() == null) {
            return true;
        }
        return this.f42524L0.m54547j(zM56769j1);
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: C0 */
    public final int mo45937C0(wi5 wi5Var) {
        return (Build.VERSION.SDK_INT < 34 || this.f42550y1 == null || !m45979c2(wi5Var) || m45975b2(wi5Var)) ? 0 : 32;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: D0 */
    public final boolean mo45938D0(wi5 wi5Var) {
        boolean z10;
        ByteBuffer byteBuffer;
        boolean z11 = false;
        if (m45975b2(wi5Var)) {
            return false;
        }
        boolean zM45979c2 = m45979c2(wi5Var);
        C9401r3 c9401r3 = this.f42529Q0;
        if (c9401r3 != null) {
            long jM54940b = c9401r3.m54940b(wi5Var.f59111e);
            if (jM54940b == -9223372036854775807L || jM54940b >= this.f42528P0) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        if ((!zM45979c2 && !z10) || wi5Var.m54709e()) {
            return false;
        }
        if (!wi5Var.m54710f()) {
            C8915e2 c8915e2 = this.f42527O0;
            if (c8915e2 != null) {
                lw5 lw5VarM56783r0 = m56783r0();
                lw5VarM56783r0.getClass();
                if (lw5VarM56783r0.f52310b.equals("video/av01") && (byteBuffer = wi5Var.f59110d) != null) {
                    boolean z12 = zM45979c2 || this.f42523K1 <= 0;
                    ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                    byteBufferAsReadOnlyBuffer.flip();
                    int iM48489a = c8915e2.m48489a(byteBufferAsReadOnlyBuffer, z12);
                    if (iM48489a == 0) {
                        wi5Var.mo54705a();
                    } else if (iM48489a != byteBufferAsReadOnlyBuffer.limit()) {
                        C9661y2 c9661y2 = this.f42531S0;
                        c9661y2.getClass();
                        if (c9661y2.f60050c + iM48489a < byteBufferAsReadOnlyBuffer.capacity() && !wi5Var.m57433l()) {
                            ByteBuffer byteBuffer2 = wi5Var.f59110d;
                            byteBuffer2.getClass();
                            byteBuffer2.position(iM48489a);
                        }
                    }
                }
            }
            if (z11) {
                if (!zM45979c2) {
                    this.f42523K1++;
                }
                this.f42530R0.add(Long.valueOf(wi5Var.f59111e));
            }
            return z11;
        }
        wi5Var.mo54705a();
        z11 = true;
        if (z11) {
            if (!zM45979c2) {
                this.f42523K1++;
            }
            this.f42530R0.add(Long.valueOf(wi5Var.f59111e));
        }
        return z11;
    }

    @Override // com.google.android.gms.internal.ads.uw5, com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: E */
    public final void mo45939E(long j10, boolean z10, boolean z11) throws lj5 {
        InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
        if (interfaceC9589w4 != null && !z10) {
            interfaceC9589w4.mo49568U0(true);
        }
        if (z11) {
            this.f42551z1 = j10;
        }
        super.mo45939E(j10, z10, z11);
        if (this.f42536X0 == null) {
            this.f42524L0.m54551n();
        }
        C9401r3 c9401r3 = this.f42529Q0;
        if (c9401r3 != null) {
            c9401r3.m54942d();
        }
        if (z10) {
            InterfaceC9589w4 interfaceC9589w5 = this.f42536X0;
            if (interfaceC9589w5 != null) {
                interfaceC9589w5.mo49569V0(false);
            } else {
                this.f42524L0.m54548k(false);
            }
        }
        this.f42548w1 = 0;
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: E0 */
    public final int mo45940E0(ww5 ww5Var, lv5 lv5Var) throws yw5 {
        boolean z10;
        String str = lv5Var.f52281p;
        if (!C9676yh.m58224b(str)) {
            return 128;
        }
        Context context = this.f42516H0;
        int i10 = 0;
        boolean z11 = lv5Var.f52285t != null;
        List listM45933Z1 = m45933Z1(context, ww5Var, lv5Var, z11, false);
        if (z11 && listM45933Z1.isEmpty()) {
            listM45933Z1 = m45933Z1(context, ww5Var, lv5Var, false, false);
        }
        if (listM45933Z1.isEmpty()) {
            return 129;
        }
        if (!uw5.m56752s1(lv5Var)) {
            return 130;
        }
        lw5 lw5Var = (lw5) listM45933Z1.get(0);
        boolean zM52505c = lw5Var.m52505c(context, lv5Var);
        if (!zM52505c) {
            int i11 = 1;
            while (true) {
                if (i11 >= listM45933Z1.size()) {
                    z10 = true;
                    break;
                }
                lw5 lw5Var2 = (lw5) listM45933Z1.get(i11);
                if (lw5Var2.m52505c(context, lv5Var)) {
                    zM52505c = true;
                    z10 = false;
                    lw5Var = lw5Var2;
                    break;
                }
                i11++;
            }
        } else {
            z10 = true;
            break;
        }
        int i12 = true != zM52505c ? 3 : 4;
        int i13 = true != lw5Var.m52507e(lv5Var) ? 8 : 16;
        int i14 = true != lw5Var.f52315g ? 0 : 64;
        int i15 = true != z10 ? 0 : 128;
        if ("video/dolby-vision".equals(str) && !C9586w2.m57231a(context)) {
            i15 = 256;
        }
        if (zM52505c) {
            List listM45933Z2 = m45933Z1(context, ww5Var, lv5Var, z11, true);
            if (!listM45933Z2.isEmpty()) {
                lw5 lw5Var3 = (lw5) ex5.m48955e(context, listM45933Z2, lv5Var).get(0);
                if (lw5Var3.m52505c(context, lv5Var) && lw5Var3.m52507e(lv5Var)) {
                    i10 = 32;
                }
            }
        }
        return i12 | i13 | i10 | i14 | i15;
    }

    @Override // com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: F */
    public final void mo45941F() {
        this.f42547v1 = 0;
        this.f42546u1 = m58247Q().mo49557p();
        this.f42510B1 = 0L;
        this.f42511C1 = 0;
        InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
        if (interfaceC9589w4 != null) {
            interfaceC9589w4.mo49582k();
        } else {
            this.f42524L0.m54540c();
        }
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: F0 */
    public final List mo45942F0(ww5 ww5Var, lv5 lv5Var, boolean z10) throws yw5 {
        Context context = this.f42516H0;
        return ex5.m48955e(context, m45933Z1(context, ww5Var, lv5Var, false, false), lv5Var);
    }

    @Override // com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: G */
    public final void mo45943G() {
        if (this.f42547v1 > 0) {
            long jMo49557p = m58247Q().mo49557p();
            this.f42520J0.m54562d(this.f42547v1, jMo49557p - this.f42546u1);
            this.f42547v1 = 0;
            this.f42546u1 = jMo49557p;
        }
        int i10 = this.f42511C1;
        if (i10 != 0) {
            this.f42520J0.m54563e(this.f42510B1, i10);
            this.f42510B1 = 0L;
            this.f42511C1 = 0;
        }
        InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
        if (interfaceC9589w4 != null) {
            interfaceC9589w4.mo49583p();
        } else {
            this.f42524L0.m54541d();
        }
        C9401r3 c9401r3 = this.f42529Q0;
        if (c9401r3 != null) {
            c9401r3.m54942d();
        }
    }

    /* JADX INFO: renamed from: G1 */
    public final void m45944G1(hw5 hw5Var, int i10, long j10) {
        Trace.beginSection("dropVideoBuffer");
        hw5Var.mo49491g(i10, false);
        Trace.endSection();
        m45946H1(0, 1);
    }

    @Override // com.google.android.gms.internal.ads.uw5, com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: H */
    public final void mo45945H() {
        this.f42513E1 = null;
        this.f42543r1 = false;
        this.f42509A1 = mo45989v0();
        try {
            super.mo45945H();
        } finally {
            C9365q4 c9365q4 = this.f42520J0;
            c9365q4.m54567i(this.f58209w0);
            c9365q4.m54564f(df0.f45924d);
        }
    }

    /* JADX INFO: renamed from: H1 */
    public final void m45946H1(int i10, int i11) {
        cj5 cj5Var = this.f58209w0;
        cj5Var.f45379h += i10;
        int i12 = i10 + i11;
        cj5Var.f45378g += i12;
        this.f42547v1 += i12;
        int i13 = this.f42548w1 + i12;
        this.f42548w1 = i13;
        cj5Var.f45380i = Math.max(i13, cj5Var.f45380i);
    }

    @Override // com.google.android.gms.internal.ads.uw5, com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: I */
    public final void mo45947I() {
        try {
            super.mo45947I();
        } finally {
            this.f42537Y0 = false;
            this.f42519I1 = -9223372036854775807L;
            this.f42535W0 = false;
            m45957P1();
        }
    }

    /* JADX INFO: renamed from: I1 */
    public final void m45948I1(long j10) {
        cj5 cj5Var = this.f58209w0;
        cj5Var.f45382k += j10;
        cj5Var.f45383l++;
        this.f42510B1 += j10;
        this.f42511C1++;
    }

    @Override // com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: J */
    public final void mo45949J() {
        InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
        if (interfaceC9589w4 == null || !this.f42518I0) {
            return;
        }
        interfaceC9589w4.mo49566R0();
    }

    /* JADX INFO: renamed from: J1 */
    public final void m45950J1(hw5 hw5Var, int i10, long j10, long j11) {
        Trace.beginSection("releaseOutputBuffer");
        hw5Var.mo49492h(i10, j11);
        Trace.endSection();
        this.f58209w0.f45376e++;
        this.f42548w1 = 0;
        if (this.f42536X0 == null) {
            df0 df0Var = this.f42512D1;
            if (!df0Var.equals(df0.f45924d) && !df0Var.equals(this.f42513E1)) {
                this.f42513E1 = df0Var;
                this.f42520J0.m54564f(df0Var);
            }
            if (!this.f42524L0.m54544g() || this.f42540b1 == null) {
                return;
            }
            m45965V1();
        }
    }

    /* JADX INFO: renamed from: K1 */
    public final boolean m45951K1(lw5 lw5Var) {
        if (m45931X1(lw5Var.f52309a)) {
            return false;
        }
        return !lw5Var.f52314f || zzadw.zza(this.f42516H0);
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: L0 */
    public final ew5 mo45952L0(lw5 lw5Var, lv5 lv5Var, MediaCrypto mediaCrypto, float f10) {
        int i10;
        C9661y2 c9661y2;
        Point pointM52511i;
        int i11;
        lv5[] lv5VarArr;
        byte b10;
        boolean z10;
        Pair pairM47254e;
        int iM45928L1;
        lv5[] lv5VarArrM58244N = m58244N();
        int length = lv5VarArrM58244N.length;
        int iM45929S1 = m45929S1(lw5Var, lv5Var);
        int i12 = lv5Var.f52289x;
        int i13 = lv5Var.f52288w;
        if (length == 1) {
            if (iM45929S1 != -1 && (iM45928L1 = m45928L1(lw5Var, lv5Var)) != -1) {
                iM45929S1 = Math.min((int) (iM45929S1 * 1.5f), iM45928L1);
            }
            c9661y2 = new C9661y2(i13, i12, iM45929S1);
            i10 = 35;
        } else {
            int iMax = i12;
            int iMax2 = i13;
            int i14 = 0;
            boolean z11 = false;
            i10 = 35;
            while (i14 < length) {
                lv5 lv5VarM50013q = lv5VarArrM58244N[i14];
                y15 y15Var = lv5Var.f52254G;
                if (y15Var != null && lv5VarM50013q.f52254G == null) {
                    gt5 gt5VarM52485a = lv5VarM50013q.m52485a();
                    gt5VarM52485a.m49991f(y15Var);
                    lv5VarM50013q = gt5VarM52485a.m50013q();
                }
                if (lw5Var.m52508f(lv5Var, lv5VarM50013q).f45999d != 0) {
                    int i15 = lv5VarM50013q.f52288w;
                    b10 = -1;
                    if (i15 != -1) {
                        lv5VarArr = lv5VarArrM58244N;
                        if (lv5VarM50013q.f52289x != -1) {
                            z10 = false;
                        }
                        z11 |= z10;
                        iMax2 = Math.max(iMax2, i15);
                        iMax = Math.max(iMax, lv5VarM50013q.f52289x);
                        iM45929S1 = Math.max(iM45929S1, m45929S1(lw5Var, lv5VarM50013q));
                    } else {
                        lv5VarArr = lv5VarArrM58244N;
                    }
                    z10 = true;
                    z11 |= z10;
                    iMax2 = Math.max(iMax2, i15);
                    iMax = Math.max(iMax, lv5VarM50013q.f52289x);
                    iM45929S1 = Math.max(iM45929S1, m45929S1(lw5Var, lv5VarM50013q));
                } else {
                    lv5VarArr = lv5VarArrM58244N;
                    b10 = -1;
                }
                i14++;
                lv5VarArrM58244N = lv5VarArr;
            }
            if (z11) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(iMax2).length() + 44 + String.valueOf(iMax).length());
                sb2.append("Resolutions unknown. Codec max resolution: ");
                sb2.append(iMax2);
                sb2.append("x");
                sb2.append(iMax);
                t82.m56035c("MediaCodecVideoRenderer", sb2.toString());
                boolean z12 = i12 > i13;
                int i16 = z12 ? i12 : i13;
                int i17 = true != z12 ? i12 : i13;
                int[] iArr = f42506L1;
                int i18 = 0;
                while (true) {
                    if (i18 < 9) {
                        float f11 = i17;
                        float f12 = i16;
                        int i19 = iArr[i18];
                        int i20 = i18;
                        float f13 = i19;
                        if (i19 > i16 && (i11 = (int) (f13 * (f11 / f12))) > i17) {
                            int i21 = i16;
                            int i22 = true != z12 ? i19 : i11;
                            if (true != z12) {
                                i19 = i11;
                            }
                            pointM52511i = lw5Var.m52511i(i22, i19);
                            float f14 = lv5Var.f52248A;
                            if (pointM52511i != null) {
                                if (lw5Var.m52509g(pointM52511i.x, pointM52511i.y, f14)) {
                                    break;
                                }
                            }
                            i18 = i20 + 1;
                            i16 = i21;
                            i17 = i17;
                            z12 = z12;
                        }
                    }
                    pointM52511i = null;
                    break;
                }
                if (pointM52511i != null) {
                    iMax2 = Math.max(iMax2, pointM52511i.x);
                    iMax = Math.max(iMax, pointM52511i.y);
                    gt5 gt5VarM52485a2 = lv5Var.m52485a();
                    gt5VarM52485a2.m49952B0(iMax2);
                    gt5VarM52485a2.m49954C0(iMax);
                    iM45929S1 = Math.max(iM45929S1, m45928L1(lw5Var, gt5VarM52485a2.m50013q()));
                    StringBuilder sb3 = new StringBuilder(String.valueOf(iMax2).length() + 35 + String.valueOf(iMax).length());
                    sb3.append("Codec max resolution adjusted to: ");
                    sb3.append(iMax2);
                    sb3.append("x");
                    sb3.append(iMax);
                    t82.m56035c("MediaCodecVideoRenderer", sb3.toString());
                }
            }
            c9661y2 = new C9661y2(iMax2, iMax, iM45929S1);
        }
        String str = lw5Var.f52311c;
        this.f42531S0 = c9661y2;
        boolean z13 = this.f42522K0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i13);
        mediaFormat.setInteger("height", i12);
        xb2.m57784a(mediaFormat, lv5Var.f52284s);
        float f15 = lv5Var.f52248A;
        if (f15 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f15);
        }
        xb2.m57785b(mediaFormat, "rotation-degrees", lv5Var.f52249B);
        y15 y15Var2 = lv5Var.f52254G;
        if (y15Var2 != null) {
            xb2.m57785b(mediaFormat, "color-transfer", y15Var2.f60043c);
            xb2.m57785b(mediaFormat, "color-standard", y15Var2.f60041a);
            xb2.m57785b(mediaFormat, "color-range", y15Var2.f60042b);
            byte[] bArr = y15Var2.f60044d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(lv5Var.f52281p) && (pairM47254e = bs1.m47254e(lv5Var)) != null) {
            xb2.m57785b(mediaFormat, "profile", ((Integer) pairM47254e.first).intValue());
        }
        mediaFormat.setInteger("max-width", c9661y2.f60048a);
        mediaFormat.setInteger("max-height", c9661y2.f60049b);
        xb2.m57785b(mediaFormat, "max-input-size", c9661y2.f60050c);
        mediaFormat.setInteger("priority", 0);
        if (f10 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f10);
        }
        if (z13) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (Build.VERSION.SDK_INT >= i10) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f42514F1));
        }
        m56784r1(mediaFormat);
        Surface surfaceM45955O1 = m45955O1(lw5Var);
        if (this.f42536X0 != null && !m93.m52727v(this.f42516H0)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return ew5.m48948b(lw5Var, mediaFormat, lv5Var, surfaceM45955O1, null);
    }

    /* JADX INFO: renamed from: M1 */
    public final void m45953M1(hw5 hw5Var, int i10, long j10) {
        Trace.beginSection("skipVideoBuffer");
        hw5Var.mo49491g(i10, false);
        Trace.endSection();
        this.f58209w0.f45377f++;
    }

    /* JADX INFO: renamed from: N1 */
    public final boolean m45954N1(lw5 lw5Var) {
        if (this.f42536X0 != null) {
            return true;
        }
        Surface surface = this.f42540b1;
        return (surface != null && surface.isValid()) || m45932Y1(lw5Var) || m45951K1(lw5Var);
    }

    /* JADX INFO: renamed from: O1 */
    public final Surface m45955O1(lw5 lw5Var) {
        InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
        if (interfaceC9589w4 != null) {
            return interfaceC9589w4.mo49562J0();
        }
        Surface surface = this.f42540b1;
        if (surface != null) {
            return surface;
        }
        if (m45932Y1(lw5Var)) {
            return null;
        }
        g64.m49637h(m45951K1(lw5Var));
        zzadw zzadwVar = this.f42541g1;
        if (zzadwVar != null) {
            if (zzadwVar.zza != lw5Var.f52314f) {
                m45957P1();
            }
        }
        if (this.f42541g1 == null) {
            this.f42541g1 = zzadw.zzb(this.f42516H0, lw5Var.f52314f);
        }
        return this.f42541g1;
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: P0 */
    public final dj5 mo45956P0(lw5 lw5Var, lv5 lv5Var, lv5 lv5Var2, boolean z10) {
        int i10;
        int i11;
        int i12;
        dj5 dj5VarM52508f = lw5Var.m52508f(lv5Var, lv5Var2);
        int i13 = dj5VarM52508f.f46000e;
        C9661y2 c9661y2 = this.f42531S0;
        c9661y2.getClass();
        if (lv5Var2.f52288w > c9661y2.f60048a || lv5Var2.f52289x > c9661y2.f60049b) {
            i13 |= 256;
        }
        if (m45929S1(lw5Var, lv5Var2) > c9661y2.f60050c) {
            i13 |= 64;
        }
        if (this.f42545t1 != Integer.MIN_VALUE && (i12 = Build.VERSION.SDK_INT) < 31 && (i12 != 30 || Build.MODEL.startsWith("MiTV"))) {
            float f10 = lv5Var.f52248A;
            if (f10 != -1.0f) {
                float f11 = lv5Var2.f52248A;
                if (f11 != -1.0f && (!lw5Var.f52314f || !z10)) {
                    float fMax = Math.max(f11, f10) / Math.min(f11, f10);
                    if (Math.abs(fMax - Math.round(fMax)) > 0.01f) {
                        i13 |= 65536;
                    }
                }
            }
        }
        String str = lw5Var.f52309a;
        if (i13 != 0) {
            i11 = 0;
            i10 = i13;
        } else {
            i10 = 0;
            i11 = dj5VarM52508f.f45999d;
        }
        return new dj5(str, lv5Var, lv5Var2, i11, i10);
    }

    /* JADX INFO: renamed from: P1 */
    public final void m45957P1() {
        zzadw zzadwVar = this.f42541g1;
        if (zzadwVar != null) {
            zzadwVar.release();
            this.f42541g1 = null;
        }
    }

    /* JADX INFO: renamed from: Q1, reason: merged with bridge method [inline-methods] */
    public final void m45965V1() {
        this.f42520J0.m54565g(this.f42540b1);
        this.f42543r1 = true;
    }

    /* JADX INFO: renamed from: R1 */
    public final void m45959R1() {
        df0 df0Var = this.f42513E1;
        if (df0Var != null) {
            this.f42520J0.m54564f(df0Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: S0 */
    public final float mo45960S0(float f10, lv5 lv5Var, lv5[] lv5VarArr) {
        lw5 lw5VarM56783r0;
        float fM54926c = -1.0f;
        for (lv5 lv5Var2 : lv5VarArr) {
            float f11 = lv5Var2.f52248A;
            if (f11 != -1.0f) {
                fM54926c = Math.max(fM54926c, f11);
            }
        }
        if (fM54926c == -1.0f && m56777o0() != null) {
            C9400r2 c9400r2 = this.f42526N0;
            if (c9400r2.m54926c() != -9223372036854775807L) {
                fM54926c = 1.0E9f / c9400r2.m54926c();
            }
        }
        float f12 = fM54926c == -1.0f ? -1.0f : fM54926c * f10;
        if (this.f42550y1 == null || (lw5VarM56783r0 = m56783r0()) == null) {
            return f12;
        }
        float fM52510h = lw5VarM56783r0.m52510h(lv5Var.f52288w, lv5Var.f52289x);
        return f12 != -1.0f ? Math.max(f12, fM52510h) : fM52510h;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: T0 */
    public final void mo45961T0(String str, ew5 ew5Var, long j10, long j11) {
        boolean z10;
        this.f42520J0.m54560b(str, j10, j11);
        this.f42532T0 = m45931X1(str);
        lw5 lw5VarM56783r0 = m56783r0();
        lw5VarM56783r0.getClass();
        boolean z11 = true;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(lw5VarM56783r0.f52310b)) {
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM52504b = lw5VarM56783r0.m52504b();
            int length = codecProfileLevelArrM52504b.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    z10 = false;
                    break;
                } else {
                    if (codecProfileLevelArrM52504b[i10].profile == 16384) {
                        z10 = true;
                        break;
                    }
                    i10++;
                }
            }
        } else {
            z10 = false;
            break;
        }
        this.f42534V0 = z10;
        if (Build.VERSION.SDK_INT < 37) {
            lw5 lw5VarM56783r1 = m56783r0();
            lw5VarM56783r1.getClass();
            if (!lw5VarM56783r1.f52310b.equals("video/av01")) {
                lw5 lw5VarM56783r2 = m56783r0();
                lw5VarM56783r2.getClass();
                if (!lw5VarM56783r2.f52310b.equals("video/hevc")) {
                    z11 = false;
                }
            }
        } else {
            z11 = false;
        }
        this.f42533U0 = z11;
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: U0 */
    public final void mo45962U0(String str) {
        this.f42520J0.m54566h(str);
    }

    /* JADX INFO: renamed from: U1 */
    public final /* synthetic */ void m45963U1(float f10) {
        this.f42524L0.m54543f(f10);
        m56774m1();
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: V0 */
    public final void mo45964V0(Exception exc) {
        t82.m56038f("MediaCodecVideoRenderer", "Video codec error", exc);
        this.f42520J0.m54568j(exc);
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: W0 */
    public final dj5 mo45966W0(dm5 dm5Var) throws lj5 {
        dj5 dj5VarMo45966W0 = super.mo45966W0(dm5Var);
        this.f42535W0 = false;
        lv5 lv5Var = dm5Var.f46060b;
        lv5Var.getClass();
        this.f42520J0.m54561c(lv5Var, dj5VarMo45966W0);
        C9401r3 c9401r3 = this.f42529Q0;
        if (c9401r3 != null) {
            c9401r3.m54942d();
        }
        return dj5VarMo45966W0;
    }

    /* JADX INFO: renamed from: W1 */
    public final /* synthetic */ Surface m45967W1() {
        return this.f42540b1;
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: X0 */
    public final void mo45968X0(lv5 lv5Var, MediaFormat mediaFormat) {
        hw5 hw5VarM56777o0 = m56777o0();
        if (hw5VarM56777o0 != null) {
            hw5VarM56777o0.mo49480D(this.f42544s1);
        }
        mediaFormat.getClass();
        boolean z10 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        int integer = z10 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
        int integer2 = z10 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        float f10 = lv5Var.f52251D;
        int i10 = lv5Var.f52249B;
        if (i10 == 90 || i10 == 270) {
            f10 = 1.0f / f10;
            int i11 = integer2;
            integer2 = integer;
            integer = i11;
        }
        this.f42512D1 = new df0(integer, integer2, f10);
        InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
        if (interfaceC9589w4 == null || !this.f42521J1) {
            this.f42526N0.m54924a(lv5Var.f52248A);
        } else {
            if (integer <= 0 || integer2 <= 0) {
                return;
            }
            gt5 gt5VarM52485a = lv5Var.m52485a();
            gt5VarM52485a.m49952B0(integer);
            gt5VarM52485a.m49954C0(integer2);
            gt5VarM52485a.m49985c(f10);
            lv5 lv5VarM50013q = gt5VarM52485a.m50013q();
            int i12 = this.f42538Z0;
            List listM52735r = this.f42539a1;
            if (listM52735r == null) {
                listM52735r = m94.m52735r();
            }
            interfaceC9589w4.mo49575b1(1, lv5VarM50013q, m56782q1(), i12, listM52735r);
            this.f42538Z0 = 2;
        }
        this.f42521J1 = false;
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: Z0 */
    public final void mo45969Z0() {
        InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
        if (interfaceC9589w4 != null) {
            interfaceC9589w4.mo49563L0();
            long jM56782q1 = this.f42519I1;
            if (jM56782q1 == -9223372036854775807L) {
                jM56782q1 = m56782q1();
                this.f42519I1 = jM56782q1;
            }
            this.f42536X0.mo49571X0(-jM56782q1);
        } else {
            this.f42524L0.m54539b(2);
        }
        this.f42521J1 = true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9326p3
    /* JADX INFO: renamed from: a */
    public final boolean mo45970a(long j10, long j11, long j12, boolean z10, boolean z11) throws lj5 {
        int iM58253W;
        if (this.f42536X0 != null && this.f42518I0) {
            j11 -= -this.f42519I1;
        }
        if (j10 >= -500000 || z10 || (iM58253W = m58253W(j11)) == 0) {
            return false;
        }
        this.f42551z1 = j11;
        C9364q3 c9364q3 = this.f42524L0;
        PriorityQueue priorityQueue = this.f42530R0;
        boolean zM54549l = c9364q3.m54549l();
        Iterator it = priorityQueue.iterator();
        int i10 = 0;
        int i11 = 0;
        while (it.hasNext()) {
            if (((Long) it.next()).longValue() < m58242L() || zM54549l) {
                i11++;
            } else {
                i10++;
            }
        }
        priorityQueue.clear();
        cj5 cj5Var = this.f58209w0;
        if (z11) {
            int i12 = cj5Var.f45375d + iM58253W;
            cj5Var.f45377f += this.f42549x1;
            cj5Var.f45375d = i12 + i10 + i11;
        } else {
            cj5Var.f45381j++;
            m45946H1(iM58253W + i10, this.f42549x1);
            this.f58209w0.f45375d += i11;
        }
        m56786t0();
        InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
        if (interfaceC9589w4 != null) {
            interfaceC9589w4.mo49568U0(false);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:41:0x0107  */
    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: a1 */
    public final boolean mo45971a1(long j10, long j11, hw5 hw5Var, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, lv5 lv5Var) throws lj5 {
        hw5Var.getClass();
        long jM56780p1 = j12 - m56780p1();
        C9364q3 c9364q3 = this.f42524L0;
        boolean zM54549l = c9364q3.m54549l();
        int i13 = 0;
        int i14 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.f42530R0;
            Long l10 = (Long) priorityQueue.peek();
            if (l10 == null || l10.longValue() >= j12) {
                break;
            }
            priorityQueue.poll();
            this.f42526N0.m54925b(1000 * l10.longValue());
            if (l10.longValue() < m58242L() || zM54549l) {
                i14++;
            } else {
                i13++;
            }
        }
        m45946H1(i13, 0);
        this.f58209w0.f45375d += i14;
        C9400r2 c9400r2 = this.f42526N0;
        c9400r2.m54925b(j12 * 1000);
        InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
        if (interfaceC9589w4 != null) {
            if (!z10 || z11) {
                return interfaceC9589w4.mo49577d1(j12, new C9549v2(this, hw5Var, i10, jM56780p1));
            }
            m45953M1(hw5Var, i10, jM56780p1);
            return true;
        }
        long jM56782q1 = m56782q1();
        long jM54926c = c9400r2.m54926c();
        long jM54927d = c9400r2.m54927d();
        C9289o3 c9289o3 = this.f42525M0;
        int iM54550m = c9364q3.m54550m(j12, j10, j11, jM56782q1, z10, z11, jM54926c, jM54927d, c9289o3);
        C9401r3 c9401r3 = this.f42529Q0;
        if (c9401r3 == null) {
            if (iM54550m != 0) {
                long jZzc = m58247Q().zzc();
                m45980d2(jM56780p1, jZzc, lv5Var);
                m45950J1(hw5Var, i10, jM56780p1, jZzc);
                m45948I1(c9289o3.m53715a());
                return true;
            }
            if (iM54550m != 1) {
                long jM53716b = c9289o3.m53716b();
                long jM53715a = c9289o3.m53715a();
                m45980d2(jM56780p1, jM53716b, lv5Var);
                m45950J1(hw5Var, i10, jM56780p1, jM53716b);
                m45948I1(jM53715a);
                return true;
            }
            if (iM54550m != 2) {
                m45944G1(hw5Var, i10, jM56780p1);
                m45948I1(c9289o3.m53715a());
                return true;
            }
            if (iM54550m == 3) {
                m45953M1(hw5Var, i10, jM56780p1);
                m45948I1(c9289o3.m53715a());
                return true;
            }
        } else if (iM54550m != 5 && iM54550m != 4) {
            c9401r3.m54939a(j12, c9289o3.m53715a());
            if (iM54550m != 0) {
                long jZzc2 = m58247Q().zzc();
                m45980d2(jM56780p1, jZzc2, lv5Var);
                m45950J1(hw5Var, i10, jM56780p1, jZzc2);
                m45948I1(c9289o3.m53715a());
                return true;
            }
            if (iM54550m != 1) {
                long jM53716b2 = c9289o3.m53716b();
                long jM53715a2 = c9289o3.m53715a();
                m45980d2(jM56780p1, jM53716b2, lv5Var);
                m45950J1(hw5Var, i10, jM56780p1, jM53716b2);
                m45948I1(jM53715a2);
                return true;
            }
            if (iM54550m != 2) {
                m45944G1(hw5Var, i10, jM56780p1);
                m45948I1(c9289o3.m53715a());
                return true;
            }
            if (iM54550m == 3) {
                m45953M1(hw5Var, i10, jM56780p1);
                m45948I1(c9289o3.m53715a());
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a2 */
    public final void m45972a2(Object obj) throws lj5 {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.f42540b1 == surface) {
            if (surface != null) {
                m45959R1();
                Surface surface2 = this.f42540b1;
                if (surface2 == null || !this.f42543r1) {
                    return;
                }
                this.f42520J0.m54565g(surface2);
                return;
            }
            return;
        }
        this.f42540b1 = surface;
        if (this.f42536X0 == null) {
            this.f42524L0.m54542e(surface);
        }
        boolean z10 = false;
        this.f42543r1 = false;
        int iMo50786i = mo50786i();
        hw5 hw5VarM56777o0 = m56777o0();
        if (hw5VarM56777o0 != null) {
            if (this.f42536X0 == null) {
                lw5 lw5VarM56783r0 = m56783r0();
                lw5VarM56783r0.getClass();
                if (!m45954N1(lw5VarM56783r0) || this.f42532T0) {
                    m56785s0();
                    m56770k0();
                } else {
                    Surface surfaceM45955O1 = m45955O1(lw5VarM56783r0);
                    if (surfaceM45955O1 != null) {
                        hw5VarM56777o0.mo49486b(surfaceM45955O1);
                    } else {
                        if (Build.VERSION.SDK_INT < 35) {
                            C11759a0.m64510a();
                            return;
                        }
                        hw5VarM56777o0.mo49484P0();
                    }
                    z10 = true;
                }
            } else {
                z10 = true;
            }
        }
        if (surface != null) {
            m45959R1();
        } else {
            this.f42513E1 = null;
            InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
            if (interfaceC9589w4 != null) {
                interfaceC9589w4.mo49564N0();
            }
        }
        if (iMo50786i == 2) {
            InterfaceC9589w4 interfaceC9589w5 = this.f42536X0;
            if (interfaceC9589w5 != null) {
                interfaceC9589w5.mo49569V0(z10);
            } else {
                this.f42524L0.m54548k(z10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.uw5, com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: b0 */
    public final void mo45973b0(boolean z10, boolean z11) throws lj5 {
        super.mo45973b0(z10, z11);
        m58245O();
        this.f42520J0.m54559a(this.f58209w0);
        if (!this.f42537Y0) {
            if (this.f42539a1 != null && this.f42536X0 == null) {
                C8880d3 c8880d3 = new C8880d3(this.f42516H0, this.f42524L0);
                c8880d3.m48021a(true);
                c8880d3.m48023c(-this.f42528P0);
                c8880d3.m48022b(m58247Q());
                C9214m3 c9214m3M48024d = c8880d3.m48024d();
                c9214m3M48024d.m52581d(1);
                this.f42536X0 = c9214m3M48024d.m52582e(0);
            }
            this.f42537Y0 = true;
        }
        int i10 = !z11 ? 1 : 0;
        InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
        if (interfaceC9589w4 == null) {
            C9364q3 c9364q3 = this.f42524L0;
            c9364q3.m54545h(m58247Q());
            c9364q3.m54539b(i10);
            return;
        }
        interfaceC9589w4.mo49572Y0(new C9512u2(this), ag4.m46226a());
        InterfaceC9252n3 interfaceC9252n3 = this.f42517H1;
        if (interfaceC9252n3 != null) {
            this.f42536X0.mo49574a1(interfaceC9252n3);
        }
        if (this.f42540b1 != null && !this.f42542p1.equals(sr2.f56557c)) {
            this.f42536X0.mo49580g1(this.f42540b1, this.f42542p1);
        }
        this.f42536X0.mo49578e1(this.f42545t1);
        this.f42536X0.mo49576c1(m56771k1());
        List list = this.f42539a1;
        if (list != null) {
            this.f42536X0.mo49579f1(list);
        }
        this.f42538Z0 = i10;
        m56768j0();
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: b1 */
    public final void mo45974b1(aj5 aj5Var) {
        this.f42520J0.m54569k(aj5Var);
    }

    /* JADX INFO: renamed from: b2 */
    public final boolean m45975b2(wi5 wi5Var) {
        if (mo50774A() || wi5Var.m54708d() || m58250T() == -9223372036854775807L) {
            return true;
        }
        return m58250T() - (wi5Var.f59111e - m56780p1()) <= 100000;
    }

    @Override // com.google.android.gms.internal.ads.in5, com.google.android.gms.internal.ads.kn5
    /* JADX INFO: renamed from: c */
    public final String mo45976c() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.gms.internal.ads.uw5, com.google.android.gms.internal.ads.yi5
    /* JADX INFO: renamed from: c0 */
    public final void mo45977c0(lv5[] lv5VarArr, long j10, long j11, iy5 iy5Var) throws lj5 {
        super.mo45977c0(lv5VarArr, j10, j11, iy5Var);
        C9401r3 c9401r3 = this.f42529Q0;
        if (c9401r3 != null) {
            c9401r3.m54942d();
        }
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: c1 */
    public final void mo45978c1() {
        InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
        if (interfaceC9589w4 != null) {
            interfaceC9589w4.mo49563L0();
        } else if (m56776n1() != -9223372036854775807L) {
            m56776n1();
        }
    }

    /* JADX INFO: renamed from: c2 */
    public final boolean m45979c2(wi5 wi5Var) {
        return wi5Var.f59111e < m58242L();
    }

    /* JADX INFO: renamed from: d2 */
    public final void m45980d2(long j10, long j11, lv5 lv5Var) {
        InterfaceC9252n3 interfaceC9252n3 = this.f42517H1;
        if (interfaceC9252n3 != null) {
            interfaceC9252n3.mo47119e(j10, j11, lv5Var, m56781q0());
        }
    }

    @Override // com.google.android.gms.internal.ads.uw5
    @TargetApi(29)
    /* JADX INFO: renamed from: e1 */
    public final void mo45981e1(wi5 wi5Var) throws lj5 {
        ByteBuffer byteBuffer = wi5Var.f59112f;
        if (byteBuffer != null && byteBuffer.remaining() >= 7) {
            byte b10 = byteBuffer.get();
            short s10 = byteBuffer.getShort();
            short s11 = byteBuffer.getShort();
            byte b11 = byteBuffer.get();
            byte b12 = byteBuffer.get();
            byteBuffer.position(0);
            if (b10 == -75 && s10 == 60 && s11 == 1 && b11 == 4 && (b12 == 0 || b12 == 1)) {
                if (this.f42534V0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    hw5 hw5VarM56777o0 = m56777o0();
                    hw5VarM56777o0.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    hw5VarM56777o0.mo49485a(bundle);
                    return;
                }
                return;
            }
            if (Build.VERSION.SDK_INT < 37 || !bs1.m47260k(byteBuffer)) {
                return;
            }
            byteBuffer.position(5);
            int iRemaining = byteBuffer.remaining();
            byte[] bArr2 = new byte[iRemaining];
            byteBuffer.get(bArr2);
            byteBuffer.position(0);
            boolean z10 = iRemaining > 0;
            this.f42535W0 = z10;
            if (z10) {
                Bundle bundle2 = new Bundle();
                bundle2.putByteArray("hdr-st2094-50-info", bArr2);
                hw5 hw5VarM56777o1 = m56777o0();
                hw5VarM56777o1.getClass();
                hw5VarM56777o1.mo49485a(bundle2);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: g0 */
    public final void mo45982g0() {
        InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
        if (interfaceC9589w4 == null) {
            this.f42524L0.m54546i();
            return;
        }
        int i10 = this.f42538Z0;
        if (i10 == 0 || i10 == 1) {
            this.f42538Z0 = 0;
        } else {
            interfaceC9589w4.mo49565Q0();
        }
    }

    @Override // com.google.android.gms.internal.ads.uw5, com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: h */
    public final void mo45983h(long j10, long j11) throws Throwable {
        InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
        if (interfaceC9589w4 != null) {
            try {
                interfaceC9589w4.mo49573Z0(j10, j11);
            } catch (C9551v4 e10) {
                throw m58251U(e10, e10.f58320a, false, ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE);
            }
        }
        super.mo45983h(j10, j11);
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: i1 */
    public final void mo45984i1(long j10) {
        super.mo45984i1(j10);
        this.f42549x1--;
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: m0 */
    public final boolean mo45985m0(lw5 lw5Var) {
        return m45954N1(lw5Var);
    }

    @Override // com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: o */
    public final boolean mo45986o(long j10) {
        if (m56778o1() == -9223372036854775807L || j10 < this.f42551z1) {
            return false;
        }
        long jM56766h1 = m56766h1();
        return jM56766h1 == -9223372036854775807L || j10 > jM56766h1;
    }

    @Override // com.google.android.gms.internal.ads.uw5, com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: q */
    public final void mo45987q(float f10, float f11) throws lj5 {
        super.mo45987q(f10, f11);
        InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
        if (interfaceC9589w4 != null) {
            interfaceC9589w4.mo49576c1(f10);
        } else {
            this.f42524L0.m54553p(f10);
        }
        C9401r3 c9401r3 = this.f42529Q0;
        if (c9401r3 != null) {
            c9401r3.m54941c(f10);
        }
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: u0 */
    public final boolean mo45988u0() {
        lw5 lw5VarM56783r0 = m56783r0();
        if (this.f42536X0 != null && lw5VarM56783r0 != null) {
            String str = lw5VarM56783r0.f52309a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.mo45988u0();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0031  */
    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: v0 */
    public final boolean mo45989v0() {
        boolean z10;
        if (!super.mo45989v0()) {
            return false;
        }
        lv5 lv5VarM56779p0 = m56779p0();
        long jM58250T = m58250T();
        if (jM58250T != -9223372036854775807L) {
            if (m56790w0() + 1 + jM58250T > Long.MAX_VALUE - (m56780p1() + jM58250T)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = true;
        }
        return this.f42550y1 == null || this.f42509A1 || (lv5VarM56779p0 != null && lv5VarM56779p0.f52283r > 0) || z10 || m56776n1() != -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: x0 */
    public final void mo45990x0() {
        super.mo45990x0();
        this.f42530R0.clear();
        this.f42549x1 = 0;
        this.f42523K1 = 0;
        this.f42509A1 = false;
        C8915e2 c8915e2 = this.f42527O0;
        if (c8915e2 != null) {
            c8915e2.m48491c();
        }
    }

    @Override // com.google.android.gms.internal.ads.uw5, com.google.android.gms.internal.ads.yi5, com.google.android.gms.internal.ads.dn5
    /* JADX INFO: renamed from: y */
    public final void mo45991y(int i10, Object obj) throws lj5 {
        if (i10 == 1) {
            m45972a2(obj);
            return;
        }
        if (i10 == 7) {
            obj.getClass();
            InterfaceC9252n3 interfaceC9252n3 = (InterfaceC9252n3) obj;
            this.f42517H1 = interfaceC9252n3;
            InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
            if (interfaceC9589w4 != null) {
                interfaceC9589w4.mo49574a1(interfaceC9252n3);
                return;
            }
            return;
        }
        if (i10 == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.f42515G1 != iIntValue) {
                this.f42515G1 = iIntValue;
                return;
            }
            return;
        }
        if (i10 == 4) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.f42544s1 = iIntValue2;
            hw5 hw5VarM56777o0 = m56777o0();
            if (hw5VarM56777o0 != null) {
                hw5VarM56777o0.mo49480D(iIntValue2);
                return;
            }
            return;
        }
        if (i10 == 5) {
            obj.getClass();
            int iIntValue3 = ((Integer) obj).intValue();
            this.f42545t1 = iIntValue3;
            InterfaceC9589w4 interfaceC9589w5 = this.f42536X0;
            if (interfaceC9589w5 != null) {
                interfaceC9589w5.mo49578e1(iIntValue3);
                return;
            } else {
                this.f42524L0.m54552o(iIntValue3);
                return;
            }
        }
        if (i10 == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(mb0.f52527a)) {
                InterfaceC9589w4 interfaceC9589w6 = this.f42536X0;
                if (interfaceC9589w6 == null || !interfaceC9589w6.mo49581i()) {
                    return;
                }
                interfaceC9589w6.mo49560G0();
                return;
            }
            this.f42539a1 = list;
            InterfaceC9589w4 interfaceC9589w7 = this.f42536X0;
            if (interfaceC9589w7 != null) {
                interfaceC9589w7.mo49579f1(list);
                return;
            }
            return;
        }
        if (i10 == 14) {
            obj.getClass();
            sr2 sr2Var = (sr2) obj;
            if (sr2Var.m55804a() == 0 || sr2Var.m55805b() == 0) {
                return;
            }
            this.f42542p1 = sr2Var;
            InterfaceC9589w4 interfaceC9589w8 = this.f42536X0;
            if (interfaceC9589w8 != null) {
                Surface surface = this.f42540b1;
                surface.getClass();
                interfaceC9589w8.mo49580g1(surface, sr2Var);
                return;
            }
            return;
        }
        switch (i10) {
            case 16:
                obj.getClass();
                this.f42514F1 = ((Integer) obj).intValue();
                hw5 hw5VarM56777o1 = m56777o0();
                if (hw5VarM56777o1 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.f42514F1));
                    hw5VarM56777o1.mo49485a(bundle);
                    break;
                }
                break;
            case 17:
                Surface surface2 = this.f42540b1;
                m45972a2(null);
                obj.getClass();
                ((C8768a3) obj).mo45991y(1, surface2);
                break;
            case 18:
                boolean z10 = this.f42550y1 != null;
                pn5 pn5Var = (pn5) obj;
                this.f42550y1 = pn5Var;
                if (z10 != (pn5Var != null)) {
                    m56774m1();
                }
                break;
            default:
                super.mo45991y(i10, obj);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.uw5, com.google.android.gms.internal.ads.in5
    /* JADX INFO: renamed from: z */
    public final boolean mo45992z() {
        if (!super.mo45992z()) {
            return false;
        }
        InterfaceC9589w4 interfaceC9589w4 = this.f42536X0;
        return interfaceC9589w4 == null || interfaceC9589w4.mo49561I0();
    }

    @Override // com.google.android.gms.internal.ads.uw5
    /* JADX INFO: renamed from: z0 */
    public final jw5 mo45993z0(Throwable th2, lw5 lw5Var) {
        return new C9474t2(th2, lw5Var, this.f42540b1);
    }
}
