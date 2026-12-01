package sb;

import android.graphics.Color;
import com.baidu.location.BDLocation;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.p055ar.face.algo.FAUEnum;
import com.jieli.jl_rcsp.constant.Command;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: sb.a */
/* JADX INFO: loaded from: classes3.dex */
public class C18445a {

    /* JADX INFO: renamed from: a */
    public static final int[] f94064a = {Color.rgb(FAUEnum.PR_TRACK_NO_RESULT, 248, 246), Color.rgb(148, 212, 212), Color.rgb(136, 180, 187), Color.rgb(118, 174, 175), Color.rgb(42, 109, 130)};

    /* JADX INFO: renamed from: b */
    public static final int[] f94065b = {Color.rgb(Command.CMD_GET_DEVICE_CONFIG_INFO, 80, 138), Color.rgb(254, 149, 7), Color.rgb(254, 247, UMErrorCode.E_UM_BE_NOT_MAINPROCESS), Color.rgb(106, BDLocation.TypeServerError, 134), Color.rgb(53, 194, 209)};

    /* JADX INFO: renamed from: c */
    public static final int[] f94066c = {Color.rgb(64, 89, 128), Color.rgb(149, Command.CMD_HEALTH_SETTING, 124), Color.rgb(Command.CMD_GET_DEVICE_CONFIG_INFO, 184, 162), Color.rgb(191, 134, 134), Color.rgb(179, 48, 80)};

    /* JADX INFO: renamed from: d */
    public static final int[] f94067d = {Color.rgb(Command.CMD_ADV_GET_INFO, 37, 82), Color.rgb(255, 102, 0), Color.rgb(245, 199, 0), Color.rgb(106, BNExpandConstraintLayout.MIN_DISTANCE, 31), Color.rgb(179, 100, 53)};

    /* JADX INFO: renamed from: e */
    public static final int[] f94068e = {Color.rgb(192, 255, 140), Color.rgb(255, 247, 140), Color.rgb(255, 208, 140), Color.rgb(140, 234, 255), Color.rgb(255, 140, 157)};

    /* JADX INFO: renamed from: f */
    public static final int[] f94069f = {m89483c("#2ecc71"), m89483c("#f1c40f"), m89483c("#e74c3c"), m89483c("#3498db")};

    /* JADX INFO: renamed from: a */
    public static int m89481a(int i10, int i11) {
        return (i10 & 16777215) | ((i11 & 255) << 24);
    }

    /* JADX INFO: renamed from: b */
    public static List<Integer> m89482b(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static int m89483c(String str) {
        int i10 = (int) Long.parseLong(str.replace("#", ""), 16);
        return Color.rgb((i10 >> 16) & 255, (i10 >> 8) & 255, i10 & 255);
    }
}
