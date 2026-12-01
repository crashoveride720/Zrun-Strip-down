package p681vf;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import com.baidu.p055ar.C2968b0;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.p057b.p058a.C3533o;
import com.google.gson.stream.C10685a;
import com.zijun.voicelib.llm.LlmConfig;
import p447l1.C15615j;
import p490n6.C16412h0;
import p670v1.C19174a;
import p731xf.C20155b;

/* JADX INFO: renamed from: vf.i */
/* JADX INFO: loaded from: classes4.dex */
public class C19501i {
    /* JADX INFO: renamed from: a */
    public static float m93678a(String[] strArr, int i10) {
        float f10 = Float.parseFloat(strArr[i10]);
        if (f10 >= LlmConfig.TEMPERATURE_MIN && f10 <= 1.0f) {
            return f10;
        }
        C10685a.m61658a("Motion easing control point value must be between 0 and 1; instead got: ", f10);
        return LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: b */
    public static String m93679b(String str, String str2) {
        return str.substring(str2.length() + 1, str.length() - 1);
    }

    /* JADX INFO: renamed from: c */
    public static TimeInterpolator m93680c(String str) {
        if (!m93682e(str, "cubic-bezier")) {
            if (m93682e(str, "path")) {
                return C19174a.m92671b(C15615j.m80149e(m93679b(str, "path")));
            }
            C2968b0.m13077a("Invalid motion easing type: ", str);
            return null;
        }
        String[] strArrSplit = m93679b(str, "cubic-bezier").split(SystemInfoUtil.COMMA);
        if (strArrSplit.length == 4) {
            return C19174a.m92670a(m93678a(strArrSplit, 0), m93678a(strArrSplit, 1), m93678a(strArrSplit, 2), m93678a(strArrSplit, 3));
        }
        C3533o.m15302a("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: ", strArrSplit.length);
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m93681d(String str) {
        return m93682e(str, "cubic-bezier") || m93682e(str, "path");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m93682e(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append("(");
        return str.startsWith(sb2.toString()) && str.endsWith(")");
    }

    /* JADX INFO: renamed from: f */
    public static int m93683f(Context context, int i10, int i11) {
        return C20155b.m95357c(context, i10, i11);
    }

    /* JADX INFO: renamed from: g */
    public static TimeInterpolator m93684g(Context context, int i10, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type == 3) {
            String strValueOf = String.valueOf(typedValue.string);
            return m93681d(strValueOf) ? m93680c(strValueOf) : AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        C16412h0.m82600a("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        return null;
    }
}
