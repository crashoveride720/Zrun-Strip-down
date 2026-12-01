package p720x4;

import android.content.Context;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.util.Pair;
import androidx.media3.common.C1072a;
import androidx.media3.effect.C1089n;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Objects;
import kg.AbstractC15407z;
import p026b4.C1516c;
import p273d3.C12980o0;
import p416jg.C14880c;
import p567q2.C17549a0;
import p567q2.C17564i;
import p567q2.C17590w;
import p567q2.C17593z;
import p567q2.InterfaceC17574n;
import p718x2.InterfaceC19920w1;

/* JADX INFO: renamed from: x4.e3 */
/* JADX INFO: loaded from: classes.dex */
public final class C19961e3 {

    /* JADX INFO: renamed from: x4.e3$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m94743a(MediaFormat mediaFormat, LogSessionId logSessionId) {
            if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            mediaFormat.setString("log-session-id", logSessionId.getStringId());
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m94730a(C1072a c1072a) {
        C17593z c17593z = c1072a.f4701l;
        if (c17593z == null) {
            return false;
        }
        for (int i10 = 0; i10 < c17593z.m85987e(); i10++) {
            if (c17593z.m85986d(i10) instanceof C1516c) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static String m94731b(String str) {
        str.getClass();
        switch (str) {
            case "arw":
            case "cr2":
            case "k25":
            case "raw":
                return "image/raw";
            case "bmp":
            case "dib":
                return "image/bmp";
            case "gif":
                return "image/gif";
            case "ico":
                return "image/x-icon";
            case "jfi":
            case "jif":
            case "jpe":
            case "jpg":
            case "jfif":
            case "jpeg":
                return "image/jpeg";
            case "png":
                return "image/png";
            case "svg":
            case "svgz":
                return "image/svg+xml";
            case "tif":
            case "tiff":
                return "image/tiff";
            case "avif":
                return "image/avif";
            case "heic":
                return "image/heic";
            case "heif":
                return "image/heif";
            case "webp":
                return "image/webp";
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C17564i m94732c(C17564i c17564i, boolean z10) {
        return (z10 && C17564i.m85714i(c17564i)) ? C17564i.f89479h : c17564i;
    }

    /* JADX INFO: renamed from: d */
    public static String m94733d(Context context, C17590w c17590w) {
        C17590w.h hVar = c17590w.f89736b;
        if (hVar == null) {
            return null;
        }
        String str = hVar.f89832b;
        if (str == null) {
            if (Objects.equals(hVar.f89831a.getScheme(), "content")) {
                return context.getContentResolver().getType(hVar.f89831a);
            }
            String path = hVar.f89831a.getPath();
            if (path == null) {
                return null;
            }
            int iLastIndexOf = path.lastIndexOf(".");
            if (iLastIndexOf >= 0 && iLastIndexOf < path.length() - 1) {
                return m94731b(C14880c.m77251e(path.substring(iLastIndexOf + 1)));
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: e */
    public static int m94734e(int i10) {
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        return (i10 & 4) == 4 ? i11 | 4 : i11;
    }

    /* JADX INFO: renamed from: f */
    public static Pair<String, Integer> m94735f(int i10, String str, C17564i c17564i) {
        if (i10 == 0 && C17564i.m85714i(c17564i) && C19989k1.m94865i(str, c17564i).isEmpty()) {
            if (C19989k1.m94865i("video/hevc", c17564i).isEmpty()) {
                i10 = 2;
            } else {
                str = "video/hevc";
            }
        }
        return Pair.create(str, Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: g */
    public static int m94736g(String str) {
        int iM85621j = C17549a0.m85621j(str);
        if (iM85621j == 4) {
            return 2;
        }
        return iM85621j;
    }

    /* JADX INFO: renamed from: h */
    public static C17564i m94737h(C17564i c17564i) {
        return (c17564i == null || !c17564i.m85720g()) ? C17564i.f89479h : c17564i;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m94738i(Context context, C17590w c17590w) {
        String strM94733d = m94733d(context, c17590w);
        return strM94733d != null && C17549a0.m85624m(strM94733d);
    }

    /* JADX INFO: renamed from: j */
    public static float m94739j(AbstractC15407z<InterfaceC17574n> abstractC15407z, C1072a c1072a) {
        int i10 = c1072a.f4673A;
        int i11 = i10 % 180 == 0 ? c1072a.f4711v : c1072a.f4712w;
        int i12 = i10 % 180 == 0 ? c1072a.f4712w : c1072a.f4711v;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < abstractC15407z.size(); i13++) {
            InterfaceC17574n interfaceC17574n = abstractC15407z.get(i13);
            if (!(interfaceC17574n instanceof InterfaceC19920w1)) {
                return -1.0f;
            }
            InterfaceC19920w1 interfaceC19920w1 = (InterfaceC19920w1) interfaceC17574n;
            if (interfaceC17574n instanceof C1089n) {
                C1089n c1089n = (C1089n) interfaceC17574n;
                if (c1089n.f4998a != 1.0f || c1089n.f4999b != 1.0f) {
                    return -1.0f;
                }
                float f11 = c1089n.f5000c;
                if (f11 % 90.0f != LlmConfig.TEMPERATURE_MIN) {
                    return -1.0f;
                }
                f10 += f11;
                float f12 = f10 % 180.0f;
                i11 = f12 == LlmConfig.TEMPERATURE_MIN ? c1072a.f4711v : c1072a.f4712w;
                i12 = f12 == LlmConfig.TEMPERATURE_MIN ? c1072a.f4712w : c1072a.f4711v;
            } else if (!interfaceC19920w1.mo5745g(i11, i12)) {
                return -1.0f;
            }
        }
        float f13 = f10 % 360.0f;
        if (f13 % 90.0f == LlmConfig.TEMPERATURE_MIN) {
            return f13;
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: k */
    public static void m94740k(C19950c2 c19950c2, AbstractC15407z<InterfaceC17574n> abstractC15407z, C1072a c1072a) {
        float fM94739j = m94739j(abstractC15407z, c1072a);
        if (fM94739j == 90.0f || fM94739j == 180.0f || fM94739j == 270.0f) {
            c19950c2.m94693l(360 - Math.round(fM94739j));
        }
    }

    /* JADX INFO: renamed from: l */
    public static boolean m94741l(C1072a c1072a, C19991l c19991l, int i10, C20010p2 c20010p2, InterfaceC19977i.b bVar, C19950c2 c19950c2) {
        if (c19991l.f99146a.size() > 1 || c19991l.f99146a.get(i10).f98846a.size() > 1) {
            return !c19991l.f99150e;
        }
        if (c19991l.m94878b() || bVar.mo94783c()) {
            return true;
        }
        String str = c20010p2.f99311b;
        if (str != null && !str.equals(c1072a.f4704o)) {
            return true;
        }
        if (c20010p2.f99311b == null && !c19950c2.m94695n(c1072a.f4704o)) {
            return true;
        }
        C20047z c20047z = c19991l.f99146a.get(i10).f98846a.get(0);
        return ((!c20047z.f99525d || !m94730a(c1072a)) && c20047z.f99528g.f99017a.isEmpty() && c19991l.f99148c.f99017a.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m94742m(C1072a c1072a, C19991l c19991l, int i10, C20010p2 c20010p2, InterfaceC19977i.b bVar, C19950c2 c19950c2) {
        if (c19991l.f99146a.size() > 1 || c19991l.f99146a.get(i10).f98846a.size() > 1) {
            return !c19991l.f99151f;
        }
        if (bVar.mo94781a() || c20010p2.f99313d != 0) {
            return true;
        }
        String str = c20010p2.f99312c;
        if (str != null && !str.equals(c1072a.f4704o) && !str.equals(C12980o0.m70050g(c1072a))) {
            return true;
        }
        if ((str == null && !c19950c2.m94695n(c1072a.f4704o) && !c19950c2.m94695n(C12980o0.m70050g(c1072a))) || c1072a.f4674B != 1.0f) {
            return true;
        }
        AbstractC15407z abstractC15407zM79747m = new AbstractC15407z.a().m79745k(c19991l.f99146a.get(i10).f98846a.get(0).f99528g.f99018b).m79745k(c19991l.f99148c.f99018b).m79747m();
        return !abstractC15407zM79747m.isEmpty() && m94739j(abstractC15407zM79747m, c1072a) == -1.0f;
    }
}
