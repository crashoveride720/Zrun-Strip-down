package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.p055ar.base.MsgField;
import com.baidu.p055ar.camera.CameraManager;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import p022b0.InterfaceC1356d2;

/* JADX INFO: loaded from: classes.dex */
public class SmallDisplaySizeQuirk implements InterfaceC1356d2 {

    /* JADX INFO: renamed from: a */
    public static final Map<String, Size> f2829a;

    static {
        HashMap map = new HashMap();
        f2829a = map;
        map.put("REDMI NOTE 8", new Size(ScreenUtil.DEFAULT_WIDTH, 2340));
        map.put("REDMI NOTE 7", new Size(ScreenUtil.DEFAULT_WIDTH, 2340));
        map.put("SM-A207M", new Size(CameraManager.DEFAULTHEIGHT, 1560));
        map.put("REDMI NOTE 7S", new Size(ScreenUtil.DEFAULT_WIDTH, 2340));
        map.put("SM-A127F", new Size(CameraManager.DEFAULTHEIGHT, FeatureCodes.ADVANCE_BEAUTY));
        map.put("SM-A536E", new Size(ScreenUtil.DEFAULT_WIDTH, MsgField.MSG_PADDLE_INIT));
        map.put("220233L2I", new Size(CameraManager.DEFAULTHEIGHT, FeatureCodes.ADVANCE_BEAUTY));
        map.put("V2149", new Size(CameraManager.DEFAULTHEIGHT, FeatureCodes.ADVANCE_BEAUTY));
        map.put("VIVO 1920", new Size(ScreenUtil.DEFAULT_WIDTH, 2340));
        map.put("CPH2223", new Size(ScreenUtil.DEFAULT_WIDTH, MsgField.MSG_PADDLE_INIT));
        map.put("V2029", new Size(CameraManager.DEFAULTHEIGHT, FeatureCodes.ADVANCE_BEAUTY));
        map.put("CPH1901", new Size(CameraManager.DEFAULTHEIGHT, 1520));
        map.put("REDMI Y3", new Size(CameraManager.DEFAULTHEIGHT, 1520));
        map.put("SM-A045M", new Size(CameraManager.DEFAULTHEIGHT, FeatureCodes.ADVANCE_BEAUTY));
        map.put("SM-A146U", new Size(ScreenUtil.DEFAULT_WIDTH, 2408));
        map.put("CPH1909", new Size(CameraManager.DEFAULTHEIGHT, 1520));
        map.put("NOKIA 4.2", new Size(CameraManager.DEFAULTHEIGHT, 1520));
        map.put("SM-G960U1", new Size(1440, 2960));
        map.put("SM-A137F", new Size(ScreenUtil.DEFAULT_WIDTH, 2408));
        map.put("VIVO 1816", new Size(CameraManager.DEFAULTHEIGHT, 1520));
        map.put("INFINIX X6817", new Size(CameraManager.DEFAULTHEIGHT, 1612));
        map.put("SM-A037F", new Size(CameraManager.DEFAULTHEIGHT, FeatureCodes.ADVANCE_BEAUTY));
        map.put("NOKIA 2.4", new Size(CameraManager.DEFAULTHEIGHT, FeatureCodes.ADVANCE_BEAUTY));
        map.put("SM-A125M", new Size(CameraManager.DEFAULTHEIGHT, FeatureCodes.ADVANCE_BEAUTY));
        map.put("INFINIX X670", new Size(ScreenUtil.DEFAULT_WIDTH, MsgField.MSG_PADDLE_INIT));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m2973d() {
        return f2829a.containsKey(Build.MODEL.toUpperCase(Locale.US));
    }

    /* JADX INFO: renamed from: c */
    public Size m2974c() {
        return f2829a.get(Build.MODEL.toUpperCase(Locale.US));
    }
}
