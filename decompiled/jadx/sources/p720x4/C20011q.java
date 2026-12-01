package p720x4;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.C1072a;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import java.util.ArrayList;
import java.util.List;
import kg.AbstractC15407z;
import p273d3.C12980o0;
import p273d3.C12988t;
import p273d3.InterfaceC12960e0;
import p416jg.C14880c;
import p567q2.C17549a0;
import p567q2.C17564i;
import p631t2.C18598a;
import p631t2.C18642w;
import p631t2.C18647z;

/* JADX INFO: renamed from: x4.q */
/* JADX INFO: loaded from: classes.dex */
public final class C20011q implements InterfaceC19977i.a {

    /* JADX INFO: renamed from: a */
    public final Context f99318a;

    /* JADX INFO: renamed from: b */
    public final boolean f99319b;

    /* JADX INFO: renamed from: c */
    public final c f99320c;

    /* JADX INFO: renamed from: d */
    public final int f99321d;

    /* JADX INFO: renamed from: e */
    public final boolean f99322e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC12960e0 f99323f;

    /* JADX INFO: renamed from: g */
    public final boolean f99324g;

    /* JADX INFO: renamed from: x4.q$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Context f99325a;

        /* JADX INFO: renamed from: c */
        public boolean f99327c;

        /* JADX INFO: renamed from: g */
        public boolean f99331g;

        /* JADX INFO: renamed from: b */
        public c f99326b = new c() { // from class: x4.r
            @Override // p720x4.C20011q.c
            /* JADX INFO: renamed from: a */
            public final void mo95007a(String str, List list) {
                C20011q.b.m94998a(str, list);
            }
        };

        /* JADX INFO: renamed from: d */
        public int f99328d = ErrorCode.ERR_IO_EXCEPTION;

        /* JADX INFO: renamed from: e */
        public boolean f99329e = false;

        /* JADX INFO: renamed from: f */
        public InterfaceC12960e0 f99330f = InterfaceC12960e0.f73381a;

        public b(Context context) {
            this.f99325a = context.getApplicationContext();
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m94998a(String str, List list) {
        }

        /* JADX INFO: renamed from: i */
        public C20011q m95006i() {
            return new C20011q(this);
        }
    }

    /* JADX INFO: renamed from: x4.q$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo95007a(String str, List<C20013q1> list);
    }

    public C20011q(b bVar) {
        this.f99318a = bVar.f99325a;
        this.f99319b = bVar.f99327c;
        this.f99320c = bVar.f99326b;
        this.f99321d = bVar.f99328d;
        this.f99322e = bVar.f99329e;
        this.f99323f = bVar.f99330f;
        this.f99324g = bVar.f99331g;
    }

    /* JADX INFO: renamed from: c */
    public static void m94985c(MediaFormat mediaFormat) {
        if (m94992m()) {
            mediaFormat.setInteger("priority", 1);
        }
        mediaFormat.setInteger("operating-rate", 10000);
    }

    /* JADX INFO: renamed from: e */
    public static C20007p m94986e(Context context, List<C12988t> list, C1072a c1072a, MediaFormat mediaFormat, Surface surface, List<C20013q1> list2) throws C20013q1 {
        Context context2;
        C1072a c1072a2;
        MediaFormat mediaFormat2;
        Surface surface2;
        for (C12988t c12988t : list) {
            mediaFormat.setString("mime", c12988t.f73454c);
            try {
                context2 = context;
                c1072a2 = c1072a;
                mediaFormat2 = mediaFormat;
                surface2 = surface;
                try {
                    return new C20007p(context2, c1072a2, mediaFormat2, c12988t.f73452a, true, surface2);
                } catch (C20013q1 e10) {
                    e = e10;
                    list2.add(e);
                    context = context2;
                    c1072a = c1072a2;
                    mediaFormat = mediaFormat2;
                    surface = surface2;
                }
            } catch (C20013q1 e11) {
                e = e11;
                context2 = context;
                c1072a2 = c1072a;
                mediaFormat2 = mediaFormat;
                surface2 = surface;
            }
        }
        throw list2.get(0);
    }

    /* JADX INFO: renamed from: f */
    public static C20013q1 m94987f(C1072a c1072a, String str) {
        return C20013q1.m95011c(new IllegalArgumentException(str), 3003, new C20013q1.a(c1072a.toString(), C17549a0.m85626o((String) C18598a.m90016e(c1072a.f4704o)), true, null));
    }

    /* JADX INFO: renamed from: i */
    public static boolean m94988i(Context context) {
        return Build.VERSION.SDK_INT >= 29 && context.getApplicationInfo().targetSdkVersion >= 29;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m94989j(C1072a c1072a) {
        String str;
        if (Build.VERSION.SDK_INT >= 31 || c1072a.f4711v < 7680 || c1072a.f4712w < 4320 || (str = c1072a.f4704o) == null || !str.equals("video/hevc")) {
            return false;
        }
        String str2 = Build.MODEL;
        return str2.equals("SM-F711U1") || str2.equals("SM-F926U1");
    }

    /* JADX INFO: renamed from: k */
    public static boolean m94990k(int i10) {
        if (Build.MANUFACTURER.equals("Google") && Build.ID.startsWith("TP1A")) {
            return true;
        }
        if (i10 == 7) {
            String str = Build.MODEL;
            if (str.startsWith("SM-F936") || str.startsWith("SM-F916") || str.startsWith("SM-F721") || str.equals("SM-X900")) {
                return true;
            }
        }
        return Build.VERSION.SDK_INT < 34 && i10 == 6 && Build.MODEL.startsWith("SM-F936");
    }

    /* JADX INFO: renamed from: l */
    public static boolean m94991l() {
        return Build.VERSION.SDK_INT < 30 && Build.DEVICE.equals("joyeuse");
    }

    /* JADX INFO: renamed from: m */
    public static boolean m94992m() {
        if (Build.VERSION.SDK_INT >= 31) {
            return Build.SOC_MODEL.equals("s5e8835") || Build.SOC_MODEL.equals("SA8155P");
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m94993n(C1072a c1072a) {
        if (c1072a.f4711v * c1072a.f4712w < 2073600) {
            return false;
        }
        String str = Build.MODEL;
        return C14880c.m77247a(str, "vivo 1906") || C14880c.m77247a(str, "redmi 7a") || C14880c.m77247a(str, "redmi 8");
    }

    /* JADX INFO: renamed from: d */
    public final C20007p m94994d(MediaFormat mediaFormat, C1072a c1072a, Surface surface, boolean z10, LogSessionId logSessionId) throws C20013q1 {
        AbstractC15407z.m79719C();
        C18598a.m90016e(c1072a.f4704o);
        try {
            List<C12988t> listM70059p = C12980o0.m70059p(C12980o0.m70057n(this.f99323f, c1072a, false, false), c1072a);
            if (listM70059p.isEmpty()) {
                throw m94987f(c1072a, "No decoders for format");
            }
            if (z10) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < listM70059p.size(); i10++) {
                    C12988t c12988t = listM70059p.get(i10);
                    if (!c12988t.f73459h) {
                        arrayList.add(c12988t);
                    }
                }
                if (!arrayList.isEmpty()) {
                    listM70059p = arrayList;
                }
            }
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 31 && listM70059p.get(0).f73454c.equals("video/dolby-vision")) {
                mediaFormat.setInteger("color-transfer-request", 7);
            }
            if (i11 >= 35 && logSessionId != null) {
                C19961e3.a.m94743a(mediaFormat, logSessionId);
            }
            ArrayList arrayList2 = new ArrayList();
            Context context = this.f99318a;
            if (!this.f99319b) {
                listM70059p = listM70059p.subList(0, 1);
            }
            C20007p c20007pM94986e = m94986e(context, listM70059p, c1072a, mediaFormat, surface, arrayList2);
            this.f99320c.mo95007a(c20007pM94986e.getName(), arrayList2);
            return c20007pM94986e;
        } catch (C12980o0.c e10) {
            C18642w.m90340e("DefaultDecoderFactory", "Error querying decoders", e10);
            throw m94987f(c1072a, "Querying codecs failed");
        }
    }

    @Override // p720x4.InterfaceC19977i.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C20007p mo94767a(C1072a c1072a, LogSessionId logSessionId) throws C20013q1 {
        return m94994d(C18647z.m90478b(c1072a), c1072a, null, false, logSessionId);
    }

    @Override // p720x4.InterfaceC19977i.a
    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public C20007p mo94768b(C1072a c1072a, Surface surface, boolean z10, LogSessionId logSessionId) throws C20013q1 {
        if (C17564i.m85714i(c1072a.f4677E)) {
            if (z10 && (Build.VERSION.SDK_INT < 31 || m94990k(((C17564i) C18598a.m90016e(c1072a.f4677E)).f89489c))) {
                throw m94987f(c1072a, "Tone-mapping HDR is not supported on this device.");
            }
            if (Build.VERSION.SDK_INT < 29) {
                throw m94987f(c1072a, "Decoding HDR is not supported on this device.");
            }
        }
        if (m94989j(c1072a)) {
            throw m94987f(c1072a, "Decoding 8k is not supported on this device.");
        }
        if (m94991l()) {
            c1072a = c1072a.m5405b().m5470f0(-1.0f).m5454P();
        }
        C1072a c1072a2 = c1072a;
        MediaFormat mediaFormatM90478b = C18647z.m90478b(c1072a2);
        if (m94988i(this.f99318a)) {
            mediaFormatM90478b.setInteger("allow-frame-drop", 0);
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31 && z10) {
            mediaFormatM90478b.setInteger("color-transfer-request", 3);
        }
        Pair<Integer, Integer> pairM70053j = C12980o0.m70053j(c1072a2);
        if (pairM70053j != null) {
            C18647z.m90492p(mediaFormatM90478b, "profile", ((Integer) pairM70053j.first).intValue());
            C18647z.m90492p(mediaFormatM90478b, MapBundleKey.MapObjKey.OBJ_LEVEL, ((Integer) pairM70053j.second).intValue());
        }
        if (i10 >= 35) {
            mediaFormatM90478b.setInteger("importance", Math.max(0, -this.f99321d));
        }
        if (this.f99322e) {
            m94985c(mediaFormatM90478b);
        }
        return m94994d(mediaFormatM90478b, c1072a2, surface, m94993n(c1072a2), logSessionId);
    }

    /* JADX INFO: renamed from: o */
    public boolean m94997o() {
        return this.f99324g;
    }
}
