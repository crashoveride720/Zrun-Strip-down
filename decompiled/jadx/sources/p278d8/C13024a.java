package p278d8;

import com.artillery.ctc.C2717r;
import com.artillery.ctc.base.FunctionType;
import com.artillery.ctc.base.KeyResult;
import com.jieli.watchtool.util.WatchTestConstant;
import java.util.UUID;
import p301e8.C13294a;
import p687vo.C19606c0;

/* JADX INFO: renamed from: d8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C13024a {

    /* JADX INFO: renamed from: a */
    public static final C13024a f73492a = new C13024a();

    /* JADX INFO: renamed from: a */
    public final String m70173a(String str, String str2, KeyResult keyResult, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        keyResult.getClass();
        str5.getClass();
        String string = UUID.randomUUID().toString();
        string.getClass();
        String strM93824Q = C19606c0.m93824Q(string, "-", "", false, 4, null);
        Integer functionType = keyResult.getFunctionType();
        FunctionType.AI.ordinal();
        if (functionType != null) {
            functionType.intValue();
        }
        C2717r c2717r = C2717r.f12925a;
        String deviceId = keyResult.getDeviceId();
        String mac = keyResult.getMac();
        String deviceId2 = keyResult.getDeviceId();
        String channel = keyResult.getChannel();
        String str6 = str3 == null ? "" : str3;
        String str7 = str4 == null ? "" : str4;
        String strM70176b = AbstractC13025b.m70176b();
        strM70176b.getClass();
        String extHmData = keyResult.getExtHmData();
        c2717r.m11702j(strM93824Q, new C13294a(deviceId, mac, deviceId2, str, WatchTestConstant.DIR_WATCH, channel, str2, str5, str6, str7, 0, 0, 0, 0, 0L, 0L, "overseas_2.0.015_my_6", strM70176b, extHmData == null ? "" : extHmData));
        return strM93824Q;
    }

    /* JADX INFO: renamed from: b */
    public final void m70174b(String str, Integer num, Integer num2, Integer num3, Integer num4) {
        str.getClass();
        C2717r.f12925a.m11703k(str, num, num2, num3, num4);
    }
}
