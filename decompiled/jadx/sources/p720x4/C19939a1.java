package p720x4;

import android.content.Context;
import android.hardware.DataSpace;
import android.media.metrics.EditingEndedEvent;
import android.media.metrics.EditingSession;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaItemInfo;
import android.media.metrics.MediaMetricsManager;
import android.util.Size;
import android.util.SparseIntArray;
import androidx.media3.common.C1072a;
import com.baidu.mapapi.UIMsg;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.jieli.component.utils.SystemUtil;
import com.zijun.voicelib.common.VoiceErrorCode;
import java.util.ArrayList;
import java.util.List;
import kg.AbstractC15407z;
import okhttp3.internal.http2.Http2Connection;
import p272d2.C12946b;
import p567q2.C17549a0;
import p567q2.C17564i;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.InterfaceC18614i;
import p771z2.C21002m3;

/* JADX INFO: renamed from: x4.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class C19939a1 {

    /* JADX INFO: renamed from: e */
    public static final SparseIntArray f98854e;

    /* JADX INFO: renamed from: f */
    public static final SparseIntArray f98855f;

    /* JADX INFO: renamed from: g */
    public static final SparseIntArray f98856g;

    /* JADX INFO: renamed from: h */
    public static final SparseIntArray f98857h;

    /* JADX INFO: renamed from: a */
    public final long f98858a = InterfaceC18614i.f94451a.mo90077a();

    /* JADX INFO: renamed from: b */
    public final String f98859b;

    /* JADX INFO: renamed from: c */
    public final String f98860c;

    /* JADX INFO: renamed from: d */
    public final c f98861d;

    /* JADX INFO: renamed from: x4.a1$b */
    public static final class b implements c {

        /* JADX INFO: renamed from: a */
        public EditingSession f98862a;

        /* JADX INFO: renamed from: b */
        public boolean f98863b;

        /* JADX INFO: renamed from: x4.a1$b$a */
        public static final class a implements c.a {

            /* JADX INFO: renamed from: a */
            public final Context f98864a;

            public a(Context context) {
                this.f98864a = context;
            }

            @Override // p720x4.C19939a1.c.a
            public c create() {
                return new b(this.f98864a);
            }
        }

        public b(Context context) {
            MediaMetricsManager mediaMetricsManagerM98243a = C21002m3.m98243a(context.getSystemService("media_metrics"));
            if (mediaMetricsManagerM98243a != null) {
                this.f98862a = mediaMetricsManagerM98243a.createEditingSession();
            }
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            EditingSession editingSession = this.f98862a;
            if (editingSession != null) {
                editingSession.close();
                this.f98862a = null;
            }
        }

        /* JADX INFO: renamed from: g */
        public LogSessionId m94594g() {
            EditingSession editingSession = this.f98862a;
            if (editingSession != null) {
                return editingSession.getSessionId();
            }
            return null;
        }

        @Override // p720x4.C19939a1.c
        /* JADX INFO: renamed from: n1 */
        public void mo94595n1(EditingEndedEvent editingEndedEvent) {
            EditingSession editingSession;
            if (this.f98863b || (editingSession = this.f98862a) == null) {
                return;
            }
            editingSession.reportEditingEndedEvent(editingEndedEvent);
            this.f98863b = true;
        }
    }

    /* JADX INFO: renamed from: x4.a1$c */
    public interface c extends AutoCloseable {

        /* JADX INFO: renamed from: x4.a1$c$a */
        public interface a {
            c create();
        }

        /* JADX INFO: renamed from: n1 */
        void mo94595n1(EditingEndedEvent editingEndedEvent);
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f98854e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f98855f = sparseIntArray2;
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        f98856g = sparseIntArray3;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        f98857h = sparseIntArray4;
        sparseIntArray.put(1000, 1);
        sparseIntArray.put(1001, 2);
        sparseIntArray.put(2000, 3);
        sparseIntArray.put(2001, 4);
        sparseIntArray.put(2002, 5);
        sparseIntArray.put(VoiceErrorCode.ASR_RECOGNITION_FAILED, 3);
        sparseIntArray.put(2004, 6);
        sparseIntArray.put(2005, 7);
        sparseIntArray.put(UIMsg.m_AppUI.MSG_APP_VERSION_COMMEND, 8);
        sparseIntArray.put(UIMsg.m_AppUI.MSG_APP_VERSION_NAV_MODULE, 9);
        sparseIntArray.put(2008, 10);
        sparseIntArray.put(3001, 11);
        sparseIntArray.put(3002, 12);
        sparseIntArray.put(3003, 13);
        sparseIntArray.put(4001, 14);
        sparseIntArray.put(4002, 15);
        sparseIntArray.put(4003, 16);
        sparseIntArray.put(5001, 17);
        sparseIntArray.put(ARPMessageType.MSG_TYPE_MODEL_LOAD_PROGRESS, 18);
        sparseIntArray.put(ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE, 19);
        sparseIntArray.put(7002, 2);
        sparseIntArray2.put(-1, 0);
        sparseIntArray2.put(2, 131072);
        sparseIntArray2.put(1, 65536);
        sparseIntArray2.put(6, 393216);
        sparseIntArray3.put(-1, 0);
        sparseIntArray3.put(2, 268435456);
        sparseIntArray3.put(1, 134217728);
        sparseIntArray4.put(-1, 0);
        sparseIntArray4.put(1, BmLocated.ALIGN_LEFT);
        sparseIntArray4.put(3, 12582912);
        sparseIntArray4.put(2, BmLocated.ALIGN_RIGHT);
        sparseIntArray4.put(10, Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
        sparseIntArray4.put(6, 29360128);
        sparseIntArray4.put(7, SystemUtil.FLAG_MUTABLE);
    }

    public C19939a1(c cVar, String str, String str2) {
        this.f98861d = cVar;
        this.f98859b = str;
        this.f98860c = str2;
    }

    /* JADX INFO: renamed from: b */
    public static long m94585b(String str) {
        long j10 = C17549a0.m85623l(str) ? 4L : 0L;
        if (C17549a0.m85626o(str)) {
            j10 |= 2;
        }
        return C17549a0.m85624m(str) ? j10 | 1 : j10;
    }

    /* JADX INFO: renamed from: c */
    public static int m94586c(int i10) {
        return f98854e.get(i10, 1);
    }

    /* JADX INFO: renamed from: d */
    public static List<MediaItemInfo> m94587d(AbstractC15407z<C20017r1.c> abstractC15407z) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < abstractC15407z.size(); i10++) {
            C20017r1.c cVar = abstractC15407z.get(i10);
            MediaItemInfo.Builder builderM95037a = C20020s0.m95037a();
            builderM95037a.setClipDurationMillis(C18643w0.m90425h1(cVar.f99378b));
            String str = cVar.f99382f;
            if (str != null) {
                builderM95037a.addCodecName(str);
            }
            String str2 = cVar.f99381e;
            if (str2 != null) {
                builderM95037a.addCodecName(str2);
            }
            C1072a c1072a = cVar.f99380d;
            if (c1072a != null) {
                String str3 = c1072a.f4703n;
                if (str3 != null) {
                    builderM95037a.setContainerMimeType(str3);
                }
                String str4 = c1072a.f4704o;
                if (str4 != null) {
                    builderM95037a.addSampleMimeType(str4);
                    builderM95037a.addDataType(m94585b(c1072a.f4704o));
                }
                float f10 = c1072a.f4715z;
                if (f10 != -1.0f) {
                    builderM95037a.setVideoFrameRate(f10);
                }
                int i11 = c1072a.f4711v;
                if (i11 == -1) {
                    i11 = -1;
                }
                int i12 = c1072a.f4712w;
                if (i12 == -1) {
                    i12 = -1;
                }
                builderM95037a.setVideoSize(new Size(i11, i12));
                C17564i c17564i = c1072a.f4677E;
                if (c17564i != null) {
                    builderM95037a.setVideoDataSpace(m94589f(c17564i));
                }
            }
            C1072a c1072a2 = cVar.f99379c;
            if (c1072a2 != null) {
                String str5 = c1072a2.f4704o;
                if (str5 != null) {
                    builderM95037a.addSampleMimeType(str5);
                    builderM95037a.addDataType(m94585b(c1072a2.f4704o));
                }
                int i13 = c1072a2.f4679G;
                if (i13 != -1) {
                    builderM95037a.setAudioChannelCount(i13);
                }
                int i14 = c1072a2.f4680H;
                if (i14 != -1) {
                    builderM95037a.setAudioSampleRateHz(i14);
                }
            }
            arrayList.add(builderM95037a.build());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static MediaItemInfo m94588e(C20017r1 c20017r1) {
        MediaItemInfo.Builder builderM95037a = C20020s0.m95037a();
        long j10 = c20017r1.f99341a;
        if (j10 != -9223372036854775807L) {
            builderM95037a.setDurationMillis(j10);
        }
        String str = c20017r1.f99347g;
        if (str != null) {
            builderM95037a.addSampleMimeType(str);
            builderM95037a.addDataType(m94585b(c20017r1.f99347g));
        }
        String str2 = c20017r1.f99354n;
        if (str2 != null) {
            builderM95037a.addSampleMimeType(str2);
            builderM95037a.addDataType(m94585b(c20017r1.f99354n));
        }
        int i10 = c20017r1.f99344d;
        if (i10 != -1) {
            builderM95037a.setAudioChannelCount(i10);
        }
        int i11 = c20017r1.f99345e;
        if (i11 != -2147483647) {
            builderM95037a.setAudioSampleRateHz(i11);
        }
        String str3 = c20017r1.f99346f;
        if (str3 != null) {
            builderM95037a.addCodecName(str3);
        }
        String str4 = c20017r1.f99353m;
        if (str4 != null) {
            builderM95037a.addCodecName(str4);
        }
        builderM95037a.setVideoSampleCount(c20017r1.f99352l);
        int i12 = c20017r1.f99351k;
        if (i12 == -1) {
            i12 = -1;
        }
        int i13 = c20017r1.f99350j;
        builderM95037a.setVideoSize(new Size(i12, i13 != -1 ? i13 : -1));
        C17564i c17564i = c20017r1.f99349i;
        if (c17564i != null) {
            builderM95037a.setVideoDataSpace(m94589f(c17564i));
        }
        return builderM95037a.build();
    }

    /* JADX INFO: renamed from: f */
    public static int m94589f(C17564i c17564i) {
        return DataSpace.pack(f98855f.get(c17564i.f89487a, 0), f98857h.get(c17564i.f89489c, 0), f98856g.get(c17564i.f89488b, 0));
    }

    /* JADX INFO: renamed from: a */
    public final EditingEndedEvent.Builder m94590a(int i10) {
        EditingEndedEvent.Builder exporterName = C20024t0.m95038a(i10).setTimeSinceCreatedMillis(InterfaceC18614i.f94451a.mo90077a() - this.f98858a).setExporterName(this.f98859b);
        String str = this.f98860c;
        if (str != null) {
            exporterName.setMuxerName(str);
        }
        return exporterName;
    }

    /* JADX INFO: renamed from: g */
    public void m94591g(int i10) {
        EditingEndedEvent.Builder builderM94590a = m94590a(2);
        if (i10 != -1) {
            builderM94590a.setFinalProgressPercent(i10);
        }
        this.f98861d.mo94595n1(builderM94590a.build());
        try {
            C12946b.m69853a(this.f98861d);
        } catch (Exception e10) {
            C18642w.m90340e("EditingMetricsCollector", "error while closing the metrics reporter", e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m94592h(int i10, C20013q1 c20013q1, C20017r1 c20017r1) {
        EditingEndedEvent.Builder errorCode = m94590a(3).setErrorCode(m94586c(c20013q1.f99333a));
        if (i10 != -1) {
            errorCode.setFinalProgressPercent(i10);
        }
        List<MediaItemInfo> listM94587d = m94587d(c20017r1.f99359s);
        for (int i11 = 0; i11 < listM94587d.size(); i11++) {
            errorCode.addInputMediaItemInfo(C20044y0.m95147a(listM94587d.get(i11)));
        }
        errorCode.setOutputMediaItemInfo(m94588e(c20017r1));
        this.f98861d.mo94595n1(errorCode.build());
        try {
            C12946b.m69853a(this.f98861d);
        } catch (Exception e10) {
            C18642w.m90340e("EditingMetricsCollector", "error while closing the metrics reporter", e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m94593i(C20017r1 c20017r1) {
        EditingEndedEvent.Builder finalProgressPercent = m94590a(1).setFinalProgressPercent(100.0f);
        List<MediaItemInfo> listM94587d = m94587d(c20017r1.f99359s);
        for (int i10 = 0; i10 < listM94587d.size(); i10++) {
            finalProgressPercent.addInputMediaItemInfo(C20044y0.m95147a(listM94587d.get(i10)));
        }
        finalProgressPercent.setOutputMediaItemInfo(m94588e(c20017r1));
        this.f98861d.mo94595n1(finalProgressPercent.build());
        try {
            C12946b.m69853a(this.f98861d);
        } catch (Exception e10) {
            C18642w.m90340e("EditingMetricsCollector", "error while closing the metrics reporter", e10);
        }
    }
}
