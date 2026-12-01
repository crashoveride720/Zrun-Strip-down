package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.util.Pair;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.tts.client.SpeechSynthesizer;
import com.jieli.component.utils.SystemUtil;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import com.jieli.jl_rcsp.constant.Command;
import com.qix.library.command.CommandCode;
import com.umeng.analytics.pro.C11874k;
import com.umeng.analytics.pro.C11880q;
import com.umeng.commonsdk.internal.C11934a;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.http2.Http2Connection;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"InlinedApi"})
public final class bs1 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f44668a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b */
    public static final String[] f44669b = {"", "A", "B", "C"};

    /* JADX INFO: renamed from: c */
    public static final Pattern f44670c = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: d */
    public static final byte[] f44671d = {CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, 0, 60, 0, 1, 4};

    /* JADX INFO: renamed from: e */
    public static final byte[] f44672e = {CommandCode.COMMAND_TEST_RESPONSE_GSENSOR, 0, CommandCode.COMMAND_CON_NEW_AI_RECORD, 0, 1};

    /* JADX INFO: renamed from: a */
    public static m94 m47250a(byte b10, byte b11, byte b12, byte b13) {
        return m94.m52736s(new byte[]{1, 1, b10, 2, 1, b11, 3, 1, b12, 4, 1, b13});
    }

    /* JADX INFO: renamed from: b */
    public static String m47251b(int i10, int i11, int i12) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    /* JADX INFO: renamed from: c */
    public static String m47252c(int i10, boolean z10, int i11, int i12, int[] iArr, int i13) {
        int i14;
        Object[] objArr = {f44669b[i10], Integer.valueOf(i11), Integer.valueOf(i12), Character.valueOf(true != z10 ? Matrix.MATRIX_TYPE_RANDOM_LT : 'H'), Integer.valueOf(i13)};
        String str = m93.f52494a;
        StringBuilder sb2 = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int i15 = 6;
        while (true) {
            if (i15 <= 0) {
                break;
            }
            int i16 = i15 - 1;
            if (iArr[i16] != 0) {
                break;
            }
            i15 = i16;
        }
        for (i14 = 0; i14 < i15; i14++) {
            sb2.append(String.format(".%02X", Integer.valueOf(iArr[i14])));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m47253d(byte[] bArr) {
        int length = bArr.length;
        g64.m49633d(length >= 17, "Invalid APV CSD length: %s", length);
        byte b10 = bArr[0];
        g64.m49633d(b10 == 1, "Invalid APV CSD version: %s", b10);
        Object[] objArr = {Integer.valueOf(Byte.toUnsignedInt(bArr[5])), Integer.valueOf(Byte.toUnsignedInt(bArr[6])), Integer.valueOf(Byte.toUnsignedInt(bArr[7]))};
        String str = m93.f52494a;
        return String.format(Locale.US, "apv1.apvf%d.apvl%d.apvb%d", objArr);
    }

    /* JADX INFO: renamed from: e */
    public static Pair m47254e(lv5 lv5Var) {
        ar1 ar1VarM47255f = m47255f(lv5Var);
        if (ar1VarM47255f == null || !ar1VarM47255f.m46495c()) {
            return null;
        }
        return new Pair(Integer.valueOf(ar1VarM47255f.m46493a()), Integer.valueOf(ar1VarM47255f.m46494b()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:111:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:113:0x0207  */
    /* JADX WARN: Code duplicated, block: B:117:0x021b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0225 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0227  */
    /* JADX WARN: Code duplicated, block: B:125:0x022f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0232  */
    /* JADX WARN: Code duplicated, block: B:128:0x0236  */
    /* JADX WARN: Code duplicated, block: B:132:0x0242  */
    /* JADX WARN: Code duplicated, block: B:134:0x024a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0252  */
    /* JADX WARN: Code duplicated, block: B:137:0x025a  */
    /* JADX WARN: Code duplicated, block: B:138:0x0262  */
    /* JADX WARN: Code duplicated, block: B:140:0x026a  */
    /* JADX WARN: Code duplicated, block: B:141:0x0272  */
    /* JADX WARN: Code duplicated, block: B:143:0x027a  */
    /* JADX WARN: Code duplicated, block: B:144:0x0282  */
    /* JADX WARN: Code duplicated, block: B:146:0x028a  */
    /* JADX WARN: Code duplicated, block: B:147:0x0292  */
    /* JADX WARN: Code duplicated, block: B:149:0x029a  */
    /* JADX WARN: Code duplicated, block: B:150:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:152:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:155:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:156:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:159:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:161:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:162:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:164:0x02de  */
    /* JADX WARN: Code duplicated, block: B:165:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:167:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:168:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:170:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:171:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:173:0x0301  */
    /* JADX WARN: Code duplicated, block: B:174:0x0305  */
    /* JADX WARN: Code duplicated, block: B:176:0x030d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0311  */
    /* JADX WARN: Code duplicated, block: B:179:0x0319  */
    /* JADX WARN: Code duplicated, block: B:180:0x031c  */
    /* JADX WARN: Code duplicated, block: B:182:0x0324  */
    /* JADX WARN: Code duplicated, block: B:183:0x0327  */
    /* JADX WARN: Code duplicated, block: B:185:0x032f  */
    /* JADX WARN: Code duplicated, block: B:186:0x0336  */
    /* JADX WARN: Code duplicated, block: B:188:0x033e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0345  */
    /* JADX WARN: Code duplicated, block: B:191:0x034d  */
    /* JADX WARN: Code duplicated, block: B:192:0x034f  */
    /* JADX WARN: Code duplicated, block: B:194:0x0357  */
    /* JADX WARN: Code duplicated, block: B:195:0x0359  */
    /* JADX WARN: Code duplicated, block: B:197:0x0361  */
    /* JADX WARN: Code duplicated, block: B:198:0x0363  */
    /* JADX WARN: Code duplicated, block: B:200:0x036b  */
    /* JADX WARN: Code duplicated, block: B:201:0x036d  */
    /* JADX WARN: Code duplicated, block: B:203:0x0371  */
    /* JADX WARN: Code duplicated, block: B:205:0x037d  */
    /* JADX WARN: Code duplicated, block: B:207:0x0387  */
    /* JADX WARN: Code duplicated, block: B:412:0x070f  */
    /* JADX WARN: Code duplicated, block: B:432:0x0763  */
    /* JADX WARN: Code duplicated, block: B:434:0x076b  */
    /* JADX WARN: Code duplicated, block: B:438:0x0780 A[Catch: NumberFormatException -> 0x0881, TryCatch #2 {NumberFormatException -> 0x0881, blocks: (B:436:0x0777, B:438:0x0780, B:441:0x079e, B:494:0x0864), top: B:626:0x0777 }] */
    /* JADX WARN: Code duplicated, block: B:439:0x079a  */
    /* JADX WARN: Code duplicated, block: B:441:0x079e A[Catch: NumberFormatException -> 0x0881, TRY_LEAVE, TryCatch #2 {NumberFormatException -> 0x0881, blocks: (B:436:0x0777, B:438:0x0780, B:441:0x079e, B:494:0x0864), top: B:626:0x0777 }] */
    /* JADX WARN: Code duplicated, block: B:444:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:446:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:448:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:450:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:452:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:454:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:456:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:457:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:458:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:459:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:460:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:461:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:462:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:463:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:465:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:467:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:468:0x0800  */
    /* JADX WARN: Code duplicated, block: B:469:0x0803  */
    /* JADX WARN: Code duplicated, block: B:470:0x0806  */
    /* JADX WARN: Code duplicated, block: B:471:0x0809  */
    /* JADX WARN: Code duplicated, block: B:472:0x080c  */
    /* JADX WARN: Code duplicated, block: B:473:0x080e  */
    /* JADX WARN: Code duplicated, block: B:474:0x0811  */
    /* JADX WARN: Code duplicated, block: B:475:0x0815  */
    /* JADX WARN: Code duplicated, block: B:476:0x0818  */
    /* JADX WARN: Code duplicated, block: B:477:0x081b  */
    /* JADX WARN: Code duplicated, block: B:478:0x081e  */
    /* JADX WARN: Code duplicated, block: B:479:0x0821  */
    /* JADX WARN: Code duplicated, block: B:480:0x0824  */
    /* JADX WARN: Code duplicated, block: B:481:0x0827  */
    /* JADX WARN: Code duplicated, block: B:482:0x082a  */
    /* JADX WARN: Code duplicated, block: B:483:0x082d  */
    /* JADX WARN: Code duplicated, block: B:484:0x0830  */
    /* JADX WARN: Code duplicated, block: B:485:0x0833  */
    /* JADX WARN: Code duplicated, block: B:486:0x0835  */
    /* JADX WARN: Code duplicated, block: B:487:0x0838  */
    /* JADX WARN: Code duplicated, block: B:488:0x083a  */
    /* JADX WARN: Code duplicated, block: B:490:0x083d  */
    /* JADX WARN: Code duplicated, block: B:492:0x085e  */
    /* JADX WARN: Code duplicated, block: B:494:0x0864 A[Catch: NumberFormatException -> 0x0881, TRY_ENTER, TRY_LEAVE, TryCatch #2 {NumberFormatException -> 0x0881, blocks: (B:436:0x0777, B:438:0x0780, B:441:0x079e, B:494:0x0864), top: B:626:0x0777 }] */
    /* JADX WARN: Code duplicated, block: B:588:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:626:0x0777 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x0213 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:662:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:663:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:664:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:665:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:667:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:668:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:672:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:673:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:674:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:676:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:677:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:678:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:680:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:681:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:683:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:684:? A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x0624, code lost:
    
        if (r2.equals("mp4a") != true) goto L412;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x064b, code lost:
    
        r0 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x0663, code lost:
    
        if (r2.equals("ipcm") != true) goto L412;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x06a0, code lost:
    
        if (r2.equals("fLaC") != true) goto L412;
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x06da, code lost:
    
        if (r2.equals("Opus") != true) goto L412;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x073e, code lost:
    
        if (r3.equals("hvc1") != false) goto L425;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x0747, code lost:
    
        if (r3.equals("hev1") != false) goto L425;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x0751, code lost:
    
        return m47256g(r30.f52276k, r15, r30.f52254G);
     */
    /* JADX WARN: Code restructure failed: missing block: B:653:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:654:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:655:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:656:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:657:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:658:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:659:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:660:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:661:?, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x016a, code lost:
    
        if (r0.equals("09") != true) goto L653;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0174, code lost:
    
        if (r0.equals("08") != true) goto L654;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x017e, code lost:
    
        if (r0.equals("07") != true) goto L655;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0188, code lost:
    
        if (r0.equals("06") != true) goto L656;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0193, code lost:
    
        if (r0.equals("05") != true) goto L657;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x019e, code lost:
    
        if (r0.equals("04") != true) goto L658;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a9, code lost:
    
        if (r0.equals("03") != true) goto L659;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01b4, code lost:
    
        if (r0.equals("02") != true) goto L660;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01bf, code lost:
    
        if (r0.equals("01") != true) goto L661;
     */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v120 int, still in use, count: 1, list:
      (r1v120 int) from 0x009d: IF  (r1v120 int) != (1567 int)  -> B:17:0x009f A[HIDDEN]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
    	at jadx.core.utils.InsnRemover.removeAllMarked(InsnRemover.java:276)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:354)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v120 int, still in use, count: 1, list:
      (r1v120 int) from 0x009d: IF  (r1v120 int) != (1567 int)  -> B:17:0x009f A[HIDDEN]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*  JADX ERROR: UnsupportedOperationException in pass: SwitchBreakVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$BaseSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:210)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$IterativeSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:177)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.runSwitchTraverse(SwitchBreakVisitor.java:52)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.visit(SwitchBreakVisitor.java:45)
        */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static com.google.android.gms.internal.ads.ar1 m47255f(com.google.android.gms.internal.ads.lv5 r30) {
        /*
            Method dump skipped, instruction units count: 3194
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.bs1.m47255f(com.google.android.gms.internal.ads.lv5):com.google.android.gms.internal.ads.ar1");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: g */
    public static ar1 m47256g(String str, String[] strArr, y15 y15Var) {
        int i10;
        Integer numValueOf = null;
        if (strArr.length < 4) {
            t82.m56035c("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        Matcher matcher = f44670c.matcher(strArr[1]);
        if (!matcher.matches()) {
            t82.m56035c("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        String strGroup = matcher.group(1);
        if ("1".equals(strGroup)) {
            i10 = 1;
        } else {
            if (!SpeechSynthesizer.REQUEST_HTTP_DNS_ON.equals(strGroup)) {
                t82.m56035c("CodecSpecificDataUtil", "Unknown HEVC profile string: ".concat(String.valueOf(strGroup)));
                return ar1.f42933d;
            }
            i10 = (y15Var == null || y15Var.f60043c != 6) ? 2 : 4096;
        }
        String str2 = strArr[3];
        switch (str2.hashCode()) {
            case 70821:
                if (str2.equals("H30")) {
                    numValueOf = 2;
                }
                break;
            case 70914:
                if (str2.equals("H60")) {
                    numValueOf = 8;
                }
                break;
            case 70917:
                if (str2.equals("H63")) {
                    numValueOf = 32;
                }
                break;
            case 71007:
                if (str2.equals("H90")) {
                    numValueOf = 128;
                }
                break;
            case 71010:
                if (str2.equals("H93")) {
                    numValueOf = 512;
                }
                break;
            case 74665:
                if (str2.equals("L30")) {
                    numValueOf = 1;
                }
                break;
            case 74758:
                if (str2.equals("L60")) {
                    numValueOf = 4;
                }
                break;
            case 74761:
                if (str2.equals("L63")) {
                    numValueOf = 16;
                }
                break;
            case 74851:
                if (str2.equals("L90")) {
                    numValueOf = 64;
                }
                break;
            case 74854:
                if (str2.equals("L93")) {
                    numValueOf = 256;
                }
                break;
            case 2193639:
                if (str2.equals("H120")) {
                    numValueOf = 2048;
                }
                break;
            case 2193642:
                if (str2.equals("H123")) {
                    numValueOf = 8192;
                }
                break;
            case 2193732:
                if (str2.equals("H150")) {
                    numValueOf = 32768;
                }
                break;
            case 2193735:
                if (str2.equals("H153")) {
                    numValueOf = 131072;
                }
                break;
            case 2193738:
                if (str2.equals("H156")) {
                    numValueOf = 524288;
                }
                break;
            case 2193825:
                if (str2.equals("H180")) {
                    numValueOf = Integer.valueOf(BmLocated.ALIGN_BOTTOM);
                }
                break;
            case 2193828:
                if (str2.equals("H183")) {
                    numValueOf = Integer.valueOf(BmLocated.ALIGN_RIGHT);
                }
                break;
            case 2193831:
                if (str2.equals("H186")) {
                    numValueOf = Integer.valueOf(SystemUtil.FLAG_MUTABLE);
                }
                break;
            case 2312803:
                if (str2.equals("L120")) {
                    numValueOf = 1024;
                }
                break;
            case 2312806:
                if (str2.equals("L123")) {
                    numValueOf = 4096;
                }
                break;
            case 2312896:
                if (str2.equals("L150")) {
                    numValueOf = 16384;
                }
                break;
            case 2312899:
                if (str2.equals("L153")) {
                    numValueOf = 65536;
                }
                break;
            case 2312902:
                if (str2.equals("L156")) {
                    numValueOf = Integer.valueOf(RouteGuideParams.EnlargeMapHideType.HIDE_FRONT);
                }
                break;
            case 2312989:
                if (str2.equals("L180")) {
                    numValueOf = 1048576;
                }
                break;
            case 2312992:
                if (str2.equals("L183")) {
                    numValueOf = Integer.valueOf(BmLocated.ALIGN_LEFT);
                }
                break;
            case 2312995:
                if (str2.equals("L186")) {
                    numValueOf = Integer.valueOf(Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
                }
                break;
        }
        if (numValueOf != null) {
            return new ar1(i10, numValueOf.intValue());
        }
        t82.m56035c("CodecSpecificDataUtil", "Unknown HEVC level string: ".concat(str2));
        return ar1.f42933d;
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m47257h(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11 + 4];
        System.arraycopy(f44668a, 0, bArr2, 0, 4);
        System.arraycopy(bArr, i10, bArr2, 4, i11);
        return bArr2;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m47258i(ByteBuffer byteBuffer, int i10, int i11) {
        byte[] bArr = f44671d;
        int length = bArr.length;
        if (i11 - i10 < 6) {
            return false;
        }
        for (int i12 = 0; i12 < 6; i12++) {
            if (byteBuffer.get(i10 + i12) != bArr[i12]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m47259j(byte[] bArr, int i10) {
        byte[] bArr2 = f44672e;
        int length = bArr2.length;
        if (i10 < 5) {
            return false;
        }
        for (int i11 = 0; i11 < 5; i11++) {
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m47260k(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = f44672e;
        int length = bArr.length;
        if (iRemaining < 5) {
            return false;
        }
        int iPosition = byteBuffer.position();
        for (int i10 = 0; i10 < 5; i10++) {
            if (byteBuffer.get(iPosition + i10) != bArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public static int m47261l(int i10, int i11) {
        switch (i10) {
            case 30:
                if (i11 == 0) {
                    return BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED;
                }
                if (i11 == 1) {
                    return BNMapObserver.EventMapView.EVENT_MAP_NETWORKING_CHANGED;
                }
                if (i11 == 2) {
                    return BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN_BUFFER;
                }
                if (i11 == 3) {
                    return BNMapObserver.EventMapView.EVENT_CLICKED_BASE_POI_LAYER;
                }
                StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 23);
                sb2.append("Unrecognized APV band: ");
                sb2.append(i11);
                t82.m56035c("CodecSpecificDataUtil", sb2.toString());
                return -1;
            case 33:
                if (i11 == 0) {
                    return 513;
                }
                if (i11 == 1) {
                    return 514;
                }
                if (i11 == 2) {
                    return 516;
                }
                if (i11 == 3) {
                    return 520;
                }
                StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 23);
                sb3.append("Unrecognized APV band: ");
                sb3.append(i11);
                t82.m56035c("CodecSpecificDataUtil", sb3.toString());
                return -1;
            case 60:
                if (i11 == 0) {
                    return 1025;
                }
                if (i11 == 1) {
                    return 1026;
                }
                if (i11 == 2) {
                    return 1028;
                }
                if (i11 == 3) {
                    return 1032;
                }
                StringBuilder sb4 = new StringBuilder(String.valueOf(i11).length() + 23);
                sb4.append("Unrecognized APV band: ");
                sb4.append(i11);
                t82.m56035c("CodecSpecificDataUtil", sb4.toString());
                return -1;
            case 63:
                if (i11 == 0) {
                    return C11874k.f67541a;
                }
                if (i11 == 1) {
                    return C11874k.f67542b;
                }
                if (i11 == 2) {
                    return 2052;
                }
                if (i11 == 3) {
                    return 2056;
                }
                StringBuilder sb5 = new StringBuilder(String.valueOf(i11).length() + 23);
                sb5.append("Unrecognized APV band: ");
                sb5.append(i11);
                t82.m56035c("CodecSpecificDataUtil", sb5.toString());
                return -1;
            case 90:
                if (i11 == 0) {
                    return 4097;
                }
                if (i11 == 1) {
                    return 4098;
                }
                if (i11 == 2) {
                    return 4100;
                }
                if (i11 == 3) {
                    return 4104;
                }
                StringBuilder sb6 = new StringBuilder(String.valueOf(i11).length() + 23);
                sb6.append("Unrecognized APV band: ");
                sb6.append(i11);
                t82.m56035c("CodecSpecificDataUtil", sb6.toString());
                return -1;
            case 93:
                if (i11 == 0) {
                    return 8193;
                }
                if (i11 == 1) {
                    return 8194;
                }
                if (i11 == 2) {
                    return C11880q.a.f67711u;
                }
                if (i11 == 3) {
                    return 8200;
                }
                StringBuilder sb7 = new StringBuilder(String.valueOf(i11).length() + 23);
                sb7.append("Unrecognized APV band: ");
                sb7.append(i11);
                t82.m56035c("CodecSpecificDataUtil", sb7.toString());
                return -1;
            case UMErrorCode.E_UM_BE_NOT_MAINPROCESS /* 120 */:
                if (i11 == 0) {
                    return 16385;
                }
                if (i11 == 1) {
                    return 16386;
                }
                if (i11 == 2) {
                    return 16388;
                }
                if (i11 == 3) {
                    return ErrorCode.SUB_ERR_OTA_IN_HANDLE;
                }
                StringBuilder sb8 = new StringBuilder(String.valueOf(i11).length() + 23);
                sb8.append("Unrecognized APV band: ");
                sb8.append(i11);
                t82.m56035c("CodecSpecificDataUtil", sb8.toString());
                return -1;
            case 123:
                if (i11 == 0) {
                    return C11934a.f68104f;
                }
                if (i11 == 1) {
                    return C11934a.f68105g;
                }
                if (i11 == 2) {
                    return C11934a.f68107i;
                }
                if (i11 == 3) {
                    return C11934a.f68111m;
                }
                StringBuilder sb9 = new StringBuilder(String.valueOf(i11).length() + 23);
                sb9.append("Unrecognized APV band: ");
                sb9.append(i11);
                t82.m56035c("CodecSpecificDataUtil", sb9.toString());
                return -1;
            case BNExpandConstraintLayout.MIN_DISTANCE /* 150 */:
                if (i11 == 0) {
                    return 65537;
                }
                if (i11 == 1) {
                    return 65538;
                }
                if (i11 == 2) {
                    return 65540;
                }
                if (i11 == 3) {
                    return 65544;
                }
                StringBuilder sb10 = new StringBuilder(String.valueOf(i11).length() + 23);
                sb10.append("Unrecognized APV band: ");
                sb10.append(i11);
                t82.m56035c("CodecSpecificDataUtil", sb10.toString());
                return -1;
            case 153:
                if (i11 == 0) {
                    return 131073;
                }
                if (i11 == 1) {
                    return 131074;
                }
                if (i11 == 2) {
                    return 131076;
                }
                if (i11 == 3) {
                    return 131080;
                }
                StringBuilder sb11 = new StringBuilder(String.valueOf(i11).length() + 23);
                sb11.append("Unrecognized APV band: ");
                sb11.append(i11);
                t82.m56035c("CodecSpecificDataUtil", sb11.toString());
                return -1;
            case 180:
                if (i11 == 0) {
                    return 262145;
                }
                if (i11 == 1) {
                    return 262146;
                }
                if (i11 == 2) {
                    return 262148;
                }
                if (i11 == 3) {
                    return 262152;
                }
                StringBuilder sb12 = new StringBuilder(String.valueOf(i11).length() + 23);
                sb12.append("Unrecognized APV band: ");
                sb12.append(i11);
                t82.m56035c("CodecSpecificDataUtil", sb12.toString());
                return -1;
            case 183:
                if (i11 == 0) {
                    return 524289;
                }
                if (i11 == 1) {
                    return 524290;
                }
                if (i11 == 2) {
                    return 524292;
                }
                if (i11 == 3) {
                    return 524296;
                }
                StringBuilder sb13 = new StringBuilder(String.valueOf(i11).length() + 23);
                sb13.append("Unrecognized APV band: ");
                sb13.append(i11);
                t82.m56035c("CodecSpecificDataUtil", sb13.toString());
                return -1;
            case 210:
                if (i11 == 0) {
                    return 1048577;
                }
                if (i11 == 1) {
                    return 1048578;
                }
                if (i11 == 2) {
                    return 1048580;
                }
                if (i11 == 3) {
                    return 1048584;
                }
                StringBuilder sb14 = new StringBuilder(String.valueOf(i11).length() + 23);
                sb14.append("Unrecognized APV band: ");
                sb14.append(i11);
                t82.m56035c("CodecSpecificDataUtil", sb14.toString());
                return -1;
            case Command.CMD_GET_LOW_LATENCY_SETTINGS /* 213 */:
                if (i11 == 0) {
                    return 2097153;
                }
                if (i11 == 1) {
                    return 2097154;
                }
                if (i11 == 2) {
                    return 2097156;
                }
                if (i11 == 3) {
                    return 2097160;
                }
                StringBuilder sb15 = new StringBuilder(String.valueOf(i11).length() + 23);
                sb15.append("Unrecognized APV band: ");
                sb15.append(i11);
                t82.m56035c("CodecSpecificDataUtil", sb15.toString());
                return -1;
            default:
                StringBuilder sb16 = new StringBuilder(String.valueOf(i10).length() + 30);
                sb16.append("Unrecognized APV level index: ");
                sb16.append(i10);
                t82.m56035c("CodecSpecificDataUtil", sb16.toString());
                return -1;
        }
    }
}
