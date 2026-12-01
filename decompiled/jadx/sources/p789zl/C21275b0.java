package p789zl;

import android.content.SharedPreferences;
import android.os.Parcelable;
import com.tencent.mmkv.MMKV;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: zl.b0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21275b0 {

    /* JADX INFO: renamed from: a */
    public static final C21275b0 f103086a = new C21275b0();

    /* JADX INFO: renamed from: b */
    public static MMKV f103087b;

    static {
        MMKV mmkvM63901y = MMKV.m63901y("ZRunApp", 2);
        mmkvM63901y.getClass();
        f103087b = mmkvM63901y;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m99160b(C21275b0 c21275b0, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return c21275b0.m99167a(str, z10);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ byte[] m99161d(C21275b0 c21275b0, String str, byte[] bArr, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bArr = null;
        }
        return c21275b0.m99168c(str, bArr);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ double m99162f(C21275b0 c21275b0, String str, double d10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            d10 = 0.0d;
        }
        return c21275b0.m99169e(str, d10);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ float m99163h(C21275b0 c21275b0, String str, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = LlmConfig.TEMPERATURE_MIN;
        }
        return c21275b0.m99170g(str, f10);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ int m99164j(C21275b0 c21275b0, String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return c21275b0.m99171i(str, i10);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ long m99165m(C21275b0 c21275b0, String str, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        return c21275b0.m99173l(str, j10);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ String m99166o(C21275b0 c21275b0, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return c21275b0.m99174n(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m99167a(String str, boolean z10) {
        str.getClass();
        return f103087b.getBoolean(str, z10);
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m99168c(String str, byte[] bArr) {
        str.getClass();
        return f103087b.m63916s(str, bArr);
    }

    /* JADX INFO: renamed from: e */
    public final double m99169e(String str, double d10) {
        str.getClass();
        return !f103087b.m63903b(str) ? d10 : Double.longBitsToDouble(f103087b.getLong(str, 0L));
    }

    /* JADX INFO: renamed from: g */
    public final float m99170g(String str, float f10) {
        str.getClass();
        return f103087b.getFloat(str, f10);
    }

    /* JADX INFO: renamed from: i */
    public final int m99171i(String str, int i10) {
        str.getClass();
        return f103087b.getInt(str, i10);
    }

    /* JADX INFO: renamed from: k */
    public final MMKV m99172k() {
        return f103087b;
    }

    /* JADX INFO: renamed from: l */
    public final long m99173l(String str, long j10) {
        str.getClass();
        return f103087b.getLong(str, j10);
    }

    /* JADX INFO: renamed from: n */
    public final String m99174n(String str, String str2) {
        str.getClass();
        return f103087b.getString(str, str2);
    }

    /* JADX INFO: renamed from: p */
    public final void m99175p(String str, Object obj) {
        str.getClass();
        if (obj instanceof Boolean) {
            f103087b.putBoolean(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof byte[]) {
            f103087b.m63918z(str, (byte[]) obj);
            return;
        }
        if (obj instanceof Float) {
            f103087b.putFloat(str, ((Number) obj).floatValue());
            return;
        }
        if (obj instanceof Integer) {
            f103087b.putInt(str, ((Number) obj).intValue());
        } else if (obj instanceof Long) {
            f103087b.putLong(str, ((Number) obj).longValue());
        } else if (obj instanceof String) {
            f103087b.putString(str, (String) obj);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m99176q(String str, double d10) {
        str.getClass();
        f103087b.putLong(str, Double.doubleToRawLongBits(d10));
    }

    /* JADX INFO: renamed from: r */
    public final <T extends Parcelable> boolean m99177r(String str, T t10) {
        str.getClass();
        t10.getClass();
        return f103087b.m63912o(str, t10);
    }

    /* JADX INFO: renamed from: s */
    public final SharedPreferences.Editor m99178s(String str) {
        str.getClass();
        return f103087b.remove(str);
    }
}
