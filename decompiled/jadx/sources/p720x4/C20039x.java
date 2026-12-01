package p720x4;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Size;
import androidx.media3.common.C1072a;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.umeng.analytics.pro.C11807bt;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kg.AbstractC15407z;
import p567q2.C17549a0;
import p567q2.C17564i;
import p631t2.C18598a;
import p631t2.C18647z;

/* JADX INFO: renamed from: x4.x */
/* JADX INFO: loaded from: classes.dex */
public final class C20039x implements InterfaceC19977i.b {

    /* JADX INFO: renamed from: a */
    public final Context f99492a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC19984j1 f99493b;

    /* JADX INFO: renamed from: c */
    public final C19971g3 f99494c;

    /* JADX INFO: renamed from: d */
    public final C19942b f99495d;

    /* JADX INFO: renamed from: e */
    public final boolean f99496e;

    /* JADX INFO: renamed from: f */
    public final boolean f99497f;

    /* JADX INFO: renamed from: g */
    public final int f99498g;

    /* JADX INFO: renamed from: x4.x$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Context f99499a;

        /* JADX INFO: renamed from: b */
        public InterfaceC19984j1 f99500b = InterfaceC19984j1.f99137a;

        /* JADX INFO: renamed from: c */
        public C19971g3 f99501c = C19971g3.f99046l;

        /* JADX INFO: renamed from: d */
        public C19942b f99502d = C19942b.f98924c;

        /* JADX INFO: renamed from: e */
        public boolean f99503e = true;

        /* JADX INFO: renamed from: f */
        public boolean f99504f = false;

        /* JADX INFO: renamed from: g */
        public int f99505g = ErrorCode.ERR_IO_EXCEPTION;

        public b(Context context) {
            this.f99499a = context.getApplicationContext();
        }

        /* JADX INFO: renamed from: h */
        public C20039x m95144h() {
            return new C20039x(this);
        }

        /* JADX INFO: renamed from: i */
        public b m95145i(C19971g3 c19971g3) {
            this.f99501c = c19971g3;
            return this;
        }
    }

    /* JADX INFO: renamed from: x4.x$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        int mo95036a(MediaCodecInfo mediaCodecInfo);
    }

    /* JADX INFO: renamed from: x4.x$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final MediaCodecInfo f99506a;

        /* JADX INFO: renamed from: b */
        public final C1072a f99507b;

        public d(MediaCodecInfo mediaCodecInfo, C1072a c1072a) {
            this.f99506a = mediaCodecInfo;
            this.f99507b = c1072a;
        }
    }

    /* JADX INFO: renamed from: x4.x$e */
    public static final class e extends d {

        /* JADX INFO: renamed from: c */
        public final C19971g3 f99508c;

        public e(MediaCodecInfo mediaCodecInfo, C1072a c1072a, C19971g3 c19971g3) {
            super(mediaCodecInfo, c1072a);
            this.f99508c = c19971g3;
        }
    }

    public C20039x(b bVar) {
        this.f99492a = bVar.f99499a;
        this.f99493b = bVar.f99500b;
        this.f99494c = bVar.f99501c;
        this.f99495d = bVar.f99502d;
        this.f99496e = bVar.f99503e;
        this.f99497f = bVar.f99504f;
        this.f99498g = bVar.f99505g;
    }

    /* JADX INFO: renamed from: A */
    public static int m95114A(int i10, int i11, float f10) {
        return (int) (((double) (i10 * i11 * f10)) * 0.07d * 2.0d);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m95115e(String str, int i10, MediaCodecInfo mediaCodecInfo) {
        return C19989k1.m94867k(mediaCodecInfo, str, i10) ? 0 : Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ int m95116f(String str, C17564i c17564i, MediaCodecInfo mediaCodecInfo) {
        return C19989k1.m94870n(mediaCodecInfo, str, (C17564i) C18598a.m90016e(c17564i)) ? 0 : Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ int m95117g(String str, int i10, int i11, MediaCodecInfo mediaCodecInfo) {
        Size sizeM94866j = C19989k1.m94866j(mediaCodecInfo, str, i10, i11);
        if (sizeM94866j == null) {
            return Integer.MAX_VALUE;
        }
        return Math.abs((i10 * i11) - (sizeM94866j.getWidth() * sizeM94866j.getHeight()));
    }

    /* JADX INFO: renamed from: j */
    public static void m95120j(MediaFormat mediaFormat) {
        mediaFormat.setInteger("priority", 1);
        if (Build.VERSION.SDK_INT == 26) {
            mediaFormat.setInteger("operating-rate", 30);
        } else if (m95125q()) {
            mediaFormat.setInteger("operating-rate", 1000);
        } else {
            mediaFormat.setInteger("operating-rate", Integer.MAX_VALUE);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m95121k(C17564i c17564i, MediaCodecInfo mediaCodecInfo, MediaFormat mediaFormat) {
        int iIntValue = 8;
        if (Build.VERSION.SDK_INT >= 29) {
            if (c17564i != null) {
                AbstractC15407z<Integer> abstractC15407zM94861e = C19989k1.m94861e("video/avc", c17564i.f89489c);
                if (!abstractC15407zM94861e.isEmpty()) {
                    iIntValue = abstractC15407zM94861e.get(0).intValue();
                }
            }
            int iM94858b = C19989k1.m94858b(mediaCodecInfo, "video/avc", iIntValue);
            if (iM94858b != -1) {
                mediaFormat.setInteger("profile", iIntValue);
                if (mediaFormat.containsKey(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                    return;
                }
                mediaFormat.setInteger(MapBundleKey.MapObjKey.OBJ_LEVEL, iM94858b);
                return;
            }
            return;
        }
        if (m95126r()) {
            int iM94858b2 = C19989k1.m94858b(mediaCodecInfo, "video/avc", 1);
            C18598a.m90018g(iM94858b2 != -1);
            mediaFormat.setInteger("profile", 1);
            if (mediaFormat.containsKey(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                return;
            }
            mediaFormat.setInteger(MapBundleKey.MapObjKey.OBJ_LEVEL, iM94858b2);
            return;
        }
        int iM94858b3 = C19989k1.m94858b(mediaCodecInfo, "video/avc", 8);
        if (iM94858b3 != -1) {
            mediaFormat.setInteger("profile", 8);
            if (!mediaFormat.containsKey(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                mediaFormat.setInteger(MapBundleKey.MapObjKey.OBJ_LEVEL, iM94858b3);
            }
            mediaFormat.setInteger(C11807bt.f67042aZ, 1);
        }
    }

    /* JADX INFO: renamed from: l */
    public static C20013q1 m95122l(C1072a c1072a, String str) {
        return C20013q1.m95011c(new IllegalArgumentException(str), 4003, new C20013q1.a(c1072a.toString(), C17549a0.m85626o(c1072a.f4704o), false, null));
    }

    /* JADX INFO: renamed from: o */
    public static C20013q1 m95123o(C1072a c1072a, boolean z10) {
        String str;
        if (z10 && C17564i.m85714i(c1072a.f4677E)) {
            str = "No MIME type is supported by both encoder and muxer. Requested HDR colorInfo: " + c1072a.f4677E;
        } else {
            str = "No MIME type is supported by both encoder and muxer.";
        }
        return C20013q1.m95011c(new IllegalArgumentException(str), 4003, new C20013q1.a(c1072a.toString(), z10, false, null));
    }

    /* JADX INFO: renamed from: p */
    public static boolean m95124p() {
        return Build.VERSION.SDK_INT < 30 && Build.DEVICE.equals("joyeuse");
    }

    /* JADX INFO: renamed from: q */
    public static boolean m95125q() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 31 || i10 > 34) {
            return false;
        }
        return Build.SOC_MODEL.equals("SM8550") || Build.SOC_MODEL.equals("SM7450") || Build.SOC_MODEL.equals("SM6450") || Build.SOC_MODEL.equals("SC9863A") || Build.SOC_MODEL.equals("T612") || Build.SOC_MODEL.equals("T606") || Build.SOC_MODEL.equals("T603");
    }

    /* JADX INFO: renamed from: r */
    public static boolean m95126r() {
        if (Build.VERSION.SDK_INT != 27) {
            return false;
        }
        String str = Build.DEVICE;
        return str.equals("ASUS_X00T_3") || str.equals("TC77");
    }

    /* JADX INFO: renamed from: s */
    public static AbstractC15407z<MediaCodecInfo> m95127s(List<MediaCodecInfo> list, c cVar) {
        ArrayList arrayList = new ArrayList(list.size());
        int i10 = Integer.MAX_VALUE;
        for (int i11 = 0; i11 < list.size(); i11++) {
            MediaCodecInfo mediaCodecInfo = list.get(i11);
            int iMo95036a = cVar.mo95036a(mediaCodecInfo);
            if (iMo95036a != Integer.MAX_VALUE) {
                if (iMo95036a < i10) {
                    arrayList.clear();
                    arrayList.add(mediaCodecInfo);
                    i10 = iMo95036a;
                } else if (iMo95036a == i10) {
                    arrayList.add(mediaCodecInfo);
                }
            }
        }
        return AbstractC15407z.m79735w(arrayList);
    }

    /* JADX INFO: renamed from: t */
    public static AbstractC15407z<MediaCodecInfo> m95128t(List<MediaCodecInfo> list, final String str, final int i10) {
        return m95127s(list, new c() { // from class: x4.s
            @Override // p720x4.C20039x.c
            /* JADX INFO: renamed from: a */
            public final int mo95036a(MediaCodecInfo mediaCodecInfo) {
                String str2 = str;
                int i11 = i10;
                return Math.abs(((Integer) C19989k1.m94862f(mediaCodecInfo, str2).clamp(Integer.valueOf(i11))).intValue() - i11);
            }
        });
    }

    /* JADX INFO: renamed from: u */
    public static AbstractC15407z<MediaCodecInfo> m95129u(List<MediaCodecInfo> list, final String str, final int i10) {
        return m95127s(list, new c() { // from class: x4.t
            @Override // p720x4.C20039x.c
            /* JADX INFO: renamed from: a */
            public final int mo95036a(MediaCodecInfo mediaCodecInfo) {
                return C20039x.m95115e(str, i10, mediaCodecInfo);
            }
        });
    }

    /* JADX INFO: renamed from: v */
    public static AbstractC15407z<MediaCodecInfo> m95130v(List<MediaCodecInfo> list, final String str, final C17564i c17564i) {
        return (Build.VERSION.SDK_INT < 33 || !C17564i.m85714i(c17564i)) ? AbstractC15407z.m79735w(list) : m95127s(list, new c() { // from class: x4.u
            @Override // p720x4.C20039x.c
            /* JADX INFO: renamed from: a */
            public final int mo95036a(MediaCodecInfo mediaCodecInfo) {
                return C20039x.m95116f(str, c17564i, mediaCodecInfo);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public static AbstractC15407z<MediaCodecInfo> m95131w(List<MediaCodecInfo> list, final String str, final int i10, final int i11) {
        return m95127s(list, new c() { // from class: x4.v
            @Override // p720x4.C20039x.c
            /* JADX INFO: renamed from: a */
            public final int mo95036a(MediaCodecInfo mediaCodecInfo) {
                return C20039x.m95117g(str, i10, i11, mediaCodecInfo);
            }
        });
    }

    /* JADX INFO: renamed from: x */
    public static AbstractC15407z<MediaCodecInfo> m95132x(List<MediaCodecInfo> list, final String str, final int i10) {
        return m95127s(list, new c() { // from class: x4.w
            @Override // p720x4.C20039x.c
            /* JADX INFO: renamed from: a */
            public final int mo95036a(MediaCodecInfo mediaCodecInfo) {
                String str2 = str;
                int i11 = i10;
                return Math.abs(C19989k1.m94860d(mediaCodecInfo, str2, i11) - i11);
            }
        });
    }

    /* JADX INFO: renamed from: y */
    public static d m95133y(C1072a c1072a, AbstractC15407z<MediaCodecInfo> abstractC15407z) {
        String str = (String) C18598a.m90016e(c1072a.f4704o);
        if (abstractC15407z.isEmpty()) {
            return null;
        }
        MediaCodecInfo mediaCodecInfo = m95132x(abstractC15407z, str, c1072a.f4680H).get(0);
        return new d(mediaCodecInfo, c1072a.m5405b().m5490z0(C19989k1.m94860d(mediaCodecInfo, str, c1072a.f4680H)).m5454P());
    }

    /* JADX INFO: renamed from: z */
    public static e m95134z(C1072a c1072a, C19971g3 c19971g3, InterfaceC19984j1 interfaceC19984j1, boolean z10) {
        int i10;
        String str = (String) C18598a.m90016e(c1072a.f4704o);
        AbstractC15407z<MediaCodecInfo> abstractC15407zMo94788b = interfaceC19984j1.mo94788b(str);
        if (abstractC15407zMo94788b.isEmpty()) {
            return null;
        }
        if (!z10) {
            return new e(abstractC15407zMo94788b.get(0), c1072a, c19971g3);
        }
        AbstractC15407z<MediaCodecInfo> abstractC15407zM95130v = m95130v(abstractC15407zMo94788b, str, c1072a.f4677E);
        if (abstractC15407zM95130v.isEmpty()) {
            return null;
        }
        AbstractC15407z<MediaCodecInfo> abstractC15407zM95131w = m95131w(abstractC15407zM95130v, str, c1072a.f4711v, c1072a.f4712w);
        if (abstractC15407zM95131w.isEmpty()) {
            return null;
        }
        Size size = (Size) C18598a.m90016e(C19989k1.m94866j(abstractC15407zM95131w.get(0), str, c1072a.f4711v, c1072a.f4712w));
        int iM95114A = c19971g3.f99047a;
        if (iM95114A == -1 && (iM95114A = c1072a.f4697h) == -1) {
            iM95114A = m95114A(size.getWidth(), size.getHeight(), c1072a.f4715z);
        }
        AbstractC15407z<MediaCodecInfo> abstractC15407zM95128t = m95128t(abstractC15407zM95131w, str, iM95114A);
        if (abstractC15407zM95128t.isEmpty()) {
            return null;
        }
        AbstractC15407z<MediaCodecInfo> abstractC15407zM95129u = m95129u(abstractC15407zM95128t, str, c19971g3.f99048b);
        if (abstractC15407zM95129u.isEmpty()) {
            return null;
        }
        C19971g3.b bVarM94775a = c19971g3.m94775a();
        C1072a.b bVarM5472h0 = c1072a.m5405b().m5489y0(str).m5453D0(size.getWidth()).m5472h0(size.getHeight());
        MediaCodecInfo mediaCodecInfo = abstractC15407zM95129u.get(0);
        int iIntValue = ((Integer) C19989k1.m94862f(mediaCodecInfo, str).clamp(Integer.valueOf(iM95114A))).intValue();
        bVarM94775a.m94777b(iIntValue);
        bVarM5472h0.m5457S(iIntValue);
        int i11 = c19971g3.f99049c;
        if (i11 == -1 || (i10 = c19971g3.f99050d) == -1 || i10 > C19989k1.m94858b(mediaCodecInfo, str, i11)) {
            bVarM94775a.m94778c(-1, -1);
        }
        return new e(mediaCodecInfo, bVarM5472h0.m5454P(), bVarM94775a.m94776a());
    }

    @Override // p720x4.InterfaceC19977i.b
    /* JADX INFO: renamed from: a */
    public boolean mo94781a() {
        return !this.f99494c.equals(C19971g3.f99046l);
    }

    @Override // p720x4.InterfaceC19977i.b
    /* JADX INFO: renamed from: c */
    public boolean mo94783c() {
        return !this.f99495d.equals(C19942b.f98924c);
    }

    @Override // p720x4.InterfaceC19977i.b
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C20007p mo94784d(C1072a c1072a, LogSessionId logSessionId) throws C20013q1 {
        d dVarM95133y;
        if (c1072a.f4699j == -1) {
            c1072a = c1072a.m5405b().m5457S(131072).m5454P();
        }
        boolean z10 = false;
        if (c1072a.f4704o == null) {
            throw m95123o(c1072a, false);
        }
        MediaFormat mediaFormatM90478b = C18647z.m90478b(c1072a);
        AbstractC15407z<MediaCodecInfo> abstractC15407zM94864h = C19989k1.m94864h(c1072a.f4704o);
        if (abstractC15407zM94864h.isEmpty()) {
            throw m95122l(c1072a, "No audio media codec found");
        }
        MediaCodecInfo mediaCodecInfo = abstractC15407zM94864h.get(0);
        if (this.f99495d.f98925a != -1) {
            for (int i10 = 0; i10 < abstractC15407zM94864h.size(); i10++) {
                MediaCodecInfo mediaCodecInfo2 = abstractC15407zM94864h.get(i10);
                if (C19989k1.m94859c(mediaCodecInfo2, c1072a.f4704o).contains(Integer.valueOf(this.f99495d.f98925a))) {
                    if (c1072a.f4704o.equals("audio/mp4a-latm")) {
                        mediaFormatM90478b.setInteger("aac-profile", this.f99495d.f98925a);
                    }
                    mediaFormatM90478b.setInteger("profile", this.f99495d.f98925a);
                    z10 = true;
                    mediaCodecInfo = mediaCodecInfo2;
                    break;
                }
            }
        }
        if (!z10 && this.f99496e && (dVarM95133y = m95133y(c1072a, abstractC15407zM94864h)) != null) {
            mediaCodecInfo = dVarM95133y.f99506a;
            c1072a = dVarM95133y.f99507b;
            mediaFormatM90478b = C18647z.m90478b(c1072a);
        }
        C1072a c1072a2 = c1072a;
        MediaFormat mediaFormat = mediaFormatM90478b;
        int i11 = this.f99495d.f98926b;
        if (i11 != -1) {
            mediaFormat.setInteger("bitrate", i11);
        }
        if (Build.VERSION.SDK_INT >= 35 && logSessionId != null) {
            C19961e3.a.m94743a(mediaFormat, logSessionId);
        }
        return new C20007p(this.f99492a, c1072a2, mediaFormat, mediaCodecInfo.getName(), false, null);
    }

    @Override // p720x4.InterfaceC19977i.b
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C20007p mo94782b(C1072a c1072a, LogSessionId logSessionId) throws C20013q1 {
        int iM95114A;
        String str;
        if (c1072a.f4715z == -1.0f || m95124p()) {
            c1072a = c1072a.m5405b().m5470f0(30.0f).m5454P();
        }
        if (c1072a.f4704o == null) {
            throw m95123o(c1072a, true);
        }
        C18598a.m90012a(c1072a.f4711v != -1);
        C18598a.m90012a(c1072a.f4712w != -1);
        C18598a.m90012a(c1072a.f4673A == 0);
        C18598a.m90020i(this.f99493b);
        e eVarM95134z = m95134z(c1072a, this.f99494c, this.f99493b, this.f99496e);
        if (eVarM95134z == null) {
            throw m95122l(c1072a, "The requested video encoding format is not supported.");
        }
        MediaCodecInfo mediaCodecInfo = eVarM95134z.f99506a;
        C1072a c1072a2 = eVarM95134z.f99507b;
        C19971g3 c19971g3M94776a = eVarM95134z.f99508c;
        String str2 = (String) C18598a.m90016e(c1072a2.f4704o);
        if (this.f99497f) {
            C19971g3 c19971g3M94840a = C19982j.m94840a(c1072a);
            C19971g3.b bVarM94775a = c19971g3M94776a.m94775a();
            if (c19971g3M94776a.f99055i == -1) {
                bVarM94775a.m94779d(c19971g3M94840a.f99055i);
            }
            if (c19971g3M94776a.f99056j == -1 && c19971g3M94776a.f99057k == -1) {
                bVarM94775a.m94780e(c19971g3M94840a.f99056j, c19971g3M94840a.f99057k);
            }
            c19971g3M94776a = bVarM94775a.m94776a();
        }
        if (this.f99496e) {
            iM95114A = c19971g3M94776a.f99047a;
        } else {
            iM95114A = c19971g3M94776a.f99047a;
            if (iM95114A == -1 && (iM95114A = c1072a2.f4697h) == -1) {
                iM95114A = m95114A(c1072a2.f4711v, c1072a2.f4712w, c1072a2.f4715z);
            }
        }
        C1072a c1072aM5454P = c1072a2.m5405b().m5457S(iM95114A).m5454P();
        MediaFormat mediaFormatM90478b = C18647z.m90478b(c1072aM5454P);
        mediaFormatM90478b.setInteger("bitrate-mode", c19971g3M94776a.f99048b);
        mediaFormatM90478b.setInteger("frame-rate", Math.round(c1072aM5454P.f4715z));
        int i10 = c19971g3M94776a.f99049c;
        if (i10 != -1 && c19971g3M94776a.f99050d != -1) {
            mediaFormatM90478b.setInteger("profile", i10);
            mediaFormatM90478b.setInteger(MapBundleKey.MapObjKey.OBJ_LEVEL, c19971g3M94776a.f99050d);
        } else if (C17564i.m85714i(c1072a.f4677E)) {
            mediaFormatM90478b.setInteger("profile", C19989k1.m94861e(str2, ((C17564i) C18598a.m90016e(c1072a.f4677E)).f89489c).get(0).intValue());
        }
        if (str2.equals("video/avc")) {
            m95121k(c1072a.f4677E, mediaCodecInfo, mediaFormatM90478b);
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 31 || !C17564i.m85714i(c1072a.f4677E)) {
            mediaFormatM90478b.setInteger("color-format", 2130708361);
        } else {
            if (!C19989k1.m94863g(mediaCodecInfo, str2).contains(2130750114)) {
                throw m95122l(c1072a, "Encoding HDR is not supported on this device.");
            }
            mediaFormatM90478b.setInteger("color-format", 2130750114);
        }
        mediaFormatM90478b.setFloat("i-frame-interval", c19971g3M94776a.f99051e);
        int i12 = c19971g3M94776a.f99052f;
        int i13 = c19971g3M94776a.f99053g;
        if (i12 == -1 && i13 == -1) {
            m95120j(mediaFormatM90478b);
        } else {
            if (i12 != -2) {
                mediaFormatM90478b.setInteger("operating-rate", i12);
            }
            if (i13 != -2) {
                mediaFormatM90478b.setInteger("priority", i13);
            }
        }
        long j10 = c19971g3M94776a.f99054h;
        if (j10 != -1) {
            mediaFormatM90478b.setLong("repeat-previous-frame-after", j10);
        }
        if (i11 >= 35) {
            mediaFormatM90478b.setInteger("importance", Math.max(0, -this.f99498g));
            if (logSessionId != null) {
                C19961e3.a.m94743a(mediaFormatM90478b, logSessionId);
            }
        }
        int i14 = c19971g3M94776a.f99055i;
        if (i11 >= 29 && i14 != -1) {
            mediaFormatM90478b.setInteger("max-bframes", i14);
        }
        int i15 = c19971g3M94776a.f99056j;
        int i16 = c19971g3M94776a.f99057k;
        if (i11 >= 29 && i15 >= 0) {
            if (i15 == 0) {
                str = "none";
            } else {
                str = i16 > 0 ? String.format(Locale.ROOT, "android.generic.%d+%d", Integer.valueOf(i15), Integer.valueOf(i16)) : String.format(Locale.ROOT, "android.generic.%d", Integer.valueOf(i15));
            }
            mediaFormatM90478b.setString("ts-schema", str);
        }
        return new C20007p(this.f99492a, c1072aM5454P, mediaFormatM90478b, mediaCodecInfo.getName(), false, null);
    }
}
