package p762yk;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import java.io.File;
import jo.C15110n;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p009a8.C0154h;
import p009a8.C0162p;
import p467lq.C15836a;
import p687vo.C19604b0;
import p709wk.C19722b;
import p709wk.C19728h;
import p709wk.C19729i;
import p709wk.InterfaceC19721a;
import p709wk.InterfaceC19723c;
import p736xk.C20202a;
import p736xk.C20204c;
import p736xk.C20205d;
import p765yn.C20796n;
import to.C18912h;

/* JADX INFO: renamed from: yk.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C20694b {

    /* JADX INFO: renamed from: d */
    public static final a f101597d = new a(null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC19723c f101598a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16556a<File> f101599b;

    /* JADX INFO: renamed from: c */
    public C19729i f101600c;

    /* JADX INFO: renamed from: yk.b$b */
    public interface b {
        void onCancel();

        void onError(String str);

        void onProgress(int i10);

        void onSuccess(String str);
    }

    /* JADX INFO: renamed from: yk.b$c */
    public static final class c implements InterfaceC19721a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f101601a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ b f101602b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C20204c f101603c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C20205d f101604d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C20694b f101605e;

        public c(String str, b bVar, C20204c c20204c, C20205d c20205d, C20694b c20694b) {
            this.f101601a = str;
            this.f101602b = bVar;
            this.f101603c = c20204c;
            this.f101604d = c20205d;
            this.f101605e = c20694b;
        }

        @Override // p709wk.InterfaceC19721a
        public void onCancel(long j10, int i10, String str) {
            C15836a.f84054a.m80962q("VideoProcessor").mo80959n("视频裁剪被取消", new Object[0]);
            this.f101605e.m97296e(this.f101601a);
            this.f101602b.onCancel();
        }

        @Override // p709wk.InterfaceC19721a
        public void onError(long j10, Integer num, String str, Throwable th2) {
            if (str == null) {
                str = th2 != null ? th2.getMessage() : null;
                if (str == null) {
                    str = "未知错误";
                }
            }
            String strConcat = "视频裁剪失败: ".concat(str);
            C15836a.f84054a.m80962q("VideoProcessor").mo80954b(strConcat, new Object[0]);
            this.f101605e.m97296e(this.f101601a);
            this.f101602b.onError(strConcat);
        }

        @Override // p709wk.InterfaceC19721a
        public void onFinish(long j10, int i10, String str) {
            C15836a.f84054a.m80962q("VideoProcessor").mo80956h("视频裁剪完成: " + this.f101601a, new Object[0]);
            this.f101602b.onSuccess(this.f101601a);
        }

        @Override // p709wk.InterfaceC19721a
        public void onLog(C0154h c0154h) {
            super.onLog(c0154h);
        }

        @Override // p709wk.InterfaceC19721a
        public void onStatistics(C0162p c0162p) {
            c0162p.getClass();
            C20204c c20204c = this.f101603c;
            long jM95538b = c20204c != null ? c20204c.m95538b() : this.f101604d.m95544a();
            if (jM95538b <= 0) {
                return;
            }
            int iM91900l = C18912h.m91900l((int) ((c0162p.m785a() / jM95538b) * 100.0d), 0, 100);
            C15836a.f84054a.m80962q("VideoProcessor").mo80953a("裁剪进度: " + iM91900l + "%, 时间: " + c0162p.m785a() + "ms", new Object[0]);
            this.f101602b.onProgress(iM91900l);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C20694b(final Context context, InterfaceC19723c interfaceC19723c) {
        this(interfaceC19723c, (InterfaceC16556a<? extends File>) new InterfaceC16556a() { // from class: yk.a
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C20694b.m97292a(context);
            }
        });
        context.getClass();
        interfaceC19723c.getClass();
    }

    /* JADX INFO: renamed from: a */
    public static File m97292a(Context context) {
        File externalFilesDir = context.getExternalFilesDir("Videos/Cropped");
        if (externalFilesDir != null) {
            return externalFilesDir;
        }
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        return C15110n.m78129A(filesDir, "Videos/Cropped");
    }

    /* JADX INFO: renamed from: c */
    public final String[] m97294c(C20205d c20205d, C20202a c20202a, C20204c c20204c, String str) {
        C19722b c19722b = new C19722b();
        if (c20204c != null) {
            c19722b.m94232a("-ss").m94232a(c20204c.m95540d());
        }
        c19722b.m94232a("-i").m94232a(c20205d.m95545b());
        if (c20204c != null) {
            c19722b.m94232a("-t").m94232a(String.valueOf(c20204c.m95538b() / 1000.0d));
        }
        if (c20202a == null || c20202a.m95534h().equals(c20202a)) {
            c19722b.m94232a("-c:v").m94232a("copy");
        } else {
            c19722b.m94232a("-vf").m94232a("crop=" + c20202a.m95530d() + SystemInfoUtil.COLON + c20202a.m95529c() + SystemInfoUtil.COLON + c20202a.m95531e() + SystemInfoUtil.COLON + c20202a.m95532f());
            c19722b.m94232a("-c:v").m94232a("mpeg4");
            c19722b.m94232a("-q:v").m94232a(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        }
        c19722b.m94232a("-c:a").m94232a("aac");
        c19722b.m94232a("-b:a").m94232a("128k");
        c19722b.m94232a("-y").m94232a(str);
        return c19722b.m94233b();
    }

    /* JADX INFO: renamed from: d */
    public final void m97295d() {
        try {
            C19729i c19729i = this.f101600c;
            if (c19729i != null) {
                c19729i.m94239a();
            }
            C15836a.f84054a.m80962q("VideoProcessor").mo80953a("取消视频裁剪任务", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("VideoProcessor").mo80955c(e10, "取消任务失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m97296e(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
                C15836a.f84054a.m80962q("VideoProcessor").mo80953a("清理输出文件: " + str, new Object[0]);
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("VideoProcessor").mo80955c(e10, "清理输出文件失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m97297f(C20205d c20205d, C20202a c20202a, C20204c c20204c, b bVar) {
        c20205d.getClass();
        bVar.getClass();
        if (c20202a != null && !c20202a.m95533g()) {
            bVar.onError("裁剪参数不合法");
            return;
        }
        if (c20204c != null && !c20204c.m95543g()) {
            bVar.onError("时间范围参数不合法");
            return;
        }
        String strM97299h = m97299h(c20205d.m95545b());
        String[] strArrM97294c = m97294c(c20205d, c20202a, c20204c, strM97299h);
        C15836a.f84054a.m80962q("VideoProcessor").mo80953a("FFmpeg命令: " + C20796n.m97686b0(strArrM97294c, " ", null, null, 0, null, null, 62, null), new Object[0]);
        try {
            this.f101600c = this.f101598a.mo94234a(strArrM97294c, new c(strM97299h, bVar, c20204c, c20205d, this));
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("VideoProcessor").mo80955c(e10, "启动FFmpeg失败", new Object[0]);
            bVar.onError("启动视频处理失败: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: g */
    public final C20205d m97298g(String str) {
        C20205d c20205d;
        Integer numM93802v;
        Long lM93804x;
        Long lM93804x2;
        Integer numM93802v2;
        Integer numM93802v3;
        str.getClass();
        try {
            C15836a.a aVar = C15836a.f84054a;
            c20205d = null;
            try {
                aVar.m80962q("VideoProcessor").mo80953a("开始提取视频信息: " + str, new Object[0]);
                File file = new File(str);
                if (!file.exists()) {
                    aVar.m80962q("VideoProcessor").mo80954b("视频文件不存在: " + str, new Object[0]);
                    return null;
                }
                if (!file.canRead()) {
                    aVar.m80962q("VideoProcessor").mo80954b("视频文件无读取权限: " + str, new Object[0]);
                    return null;
                }
                aVar.m80962q("VideoProcessor").mo80953a("视频文件大小: " + file.length() + " bytes", new Object[0]);
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str);
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    int iIntValue = (strExtractMetadata == null || (numM93802v3 = C19604b0.m93802v(strExtractMetadata)) == null) ? 0 : numM93802v3.intValue();
                    String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    int iIntValue2 = (strExtractMetadata2 == null || (numM93802v2 = C19604b0.m93802v(strExtractMetadata2)) == null) ? 0 : numM93802v2.intValue();
                    String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
                    long jLongValue = (strExtractMetadata3 == null || (lM93804x2 = C19604b0.m93804x(strExtractMetadata3)) == null) ? 0L : lM93804x2.longValue();
                    String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(20);
                    long jLongValue2 = (strExtractMetadata4 == null || (lM93804x = C19604b0.m93804x(strExtractMetadata4)) == null) ? 0L : lM93804x.longValue();
                    C15836a.b bVarM80962q = aVar.m80962q("VideoProcessor");
                    StringBuilder sb2 = new StringBuilder("提取到的视频信息: width=");
                    sb2.append(iIntValue);
                    sb2.append(", height=");
                    sb2.append(iIntValue2);
                    sb2.append(", duration=");
                    sb2.append(jLongValue);
                    sb2.append(", bitrate=");
                    int i10 = iIntValue;
                    int i11 = iIntValue2;
                    long j10 = jLongValue2;
                    sb2.append(j10);
                    bVarM80962q.mo80953a(sb2.toString(), new Object[0]);
                    try {
                        String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(24);
                        int iIntValue3 = (strExtractMetadata5 == null || (numM93802v = C19604b0.m93802v(strExtractMetadata5)) == null) ? 0 : numM93802v.intValue();
                        aVar.m80962q("VideoProcessor").mo80953a("视频旋转角度: " + iIntValue3, new Object[0]);
                    } catch (Exception e10) {
                        C15836a.f84054a.m80962q("VideoProcessor").mo80960o(e10, "无法获取视频旋转信息", new Object[0]);
                    }
                    mediaMetadataRetriever.release();
                    if (i10 != 0 && i11 != 0 && jLongValue != 0) {
                        C20205d c20205d2 = new C20205d(str, i10, i11, jLongValue, 30, j10);
                        C15836a.f84054a.m80962q("VideoProcessor").mo80956h("视频信息提取成功: " + c20205d2, new Object[0]);
                        return c20205d2;
                    }
                    C15836a.f84054a.m80962q("VideoProcessor").mo80954b("视频信息提取失败: width=" + i10 + ", height=" + i11 + ", duration=" + jLongValue, new Object[0]);
                    return null;
                } catch (Exception e11) {
                    C15836a.f84054a.m80962q("VideoProcessor").mo80955c(e11, "MediaMetadataRetriever.setDataSource失败", new Object[0]);
                    mediaMetadataRetriever.release();
                    return null;
                }
            } catch (Exception e12) {
                e = e12;
                C15836a.f84054a.m80962q("VideoProcessor").mo80955c(e, "提取视频信息失败", new Object[0]);
                return c20205d;
            }
        } catch (Exception e13) {
            e = e13;
            c20205d = null;
        }
    }

    /* JADX INFO: renamed from: h */
    public final String m97299h(String str) {
        File file = new File(str);
        File fileInvoke = this.f101599b.invoke();
        fileInvoke.mkdirs();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String absolutePath = new File(fileInvoke, "cropped_" + C15110n.m78134y(file) + JNISearchConst.LAYER_ID_DIVIDER + jCurrentTimeMillis + ".mp4").getAbsolutePath();
        absolutePath.getClass();
        return absolutePath;
    }

    /* JADX INFO: renamed from: yk.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ C20694b(Context context, InterfaceC19723c interfaceC19723c, int i10, C15509j c15509j) {
        this(context, (i10 & 2) != 0 ? C19728h.f98430a : interfaceC19723c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20694b(InterfaceC19723c interfaceC19723c, InterfaceC16556a<? extends File> interfaceC16556a) {
        interfaceC19723c.getClass();
        interfaceC16556a.getClass();
        this.f101598a = interfaceC19723c;
        this.f101599b = interfaceC16556a;
    }
}
