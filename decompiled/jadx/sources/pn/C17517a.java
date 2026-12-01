package pn;

import android.content.Context;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.io.File;
import jo.C15110n;
import kotlin.jvm.internal.C15509j;
import p009a8.C0154h;
import p009a8.C0162p;
import p467lq.C15836a;
import p526on.C16998c;
import p611rl.C18166c;
import p611rl.C18170g;
import p611rl.C18172i;
import p611rl.InterfaceC18164a;
import p687vo.C19604b0;
import p736xk.C20204c;
import p736xk.C20205d;
import p765yn.C20796n;
import to.C18912h;

/* JADX INFO: renamed from: pn.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C17517a {

    /* JADX INFO: renamed from: c */
    public static final a f89317c = new a(null);

    /* JADX INFO: renamed from: a */
    public final Context f89318a;

    /* JADX INFO: renamed from: b */
    public C18172i f89319b;

    /* JADX INFO: renamed from: pn.a$b */
    public interface b {
        void onCancel();

        void onError(String str);

        void onProgress(int i10);

        void onSuccess(String str);
    }

    /* JADX INFO: renamed from: pn.a$c */
    public static final class c implements InterfaceC18164a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f89320a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ b f89321b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f89322c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C17517a f89323d;

        public c(String str, b bVar, long j10, C17517a c17517a) {
            this.f89320a = str;
            this.f89321b = bVar;
            this.f89322c = j10;
            this.f89323d = c17517a;
        }

        @Override // p611rl.InterfaceC18164a
        public void onCancel(long j10, int i10, String str) {
            C15836a.f84054a.m80962q("VideoEditProcessor").mo80959n("视频裁剪被取消", new Object[0]);
            this.f89323d.m85526d(this.f89320a);
            this.f89321b.onCancel();
        }

        @Override // p611rl.InterfaceC18164a
        public void onError(long j10, Integer num, String str, Throwable th2) {
            if (str == null) {
                str = th2 != null ? th2.getMessage() : null;
                if (str == null) {
                    str = "未知错误";
                }
            }
            String strConcat = "视频裁剪失败: ".concat(str);
            C15836a.f84054a.m80962q("VideoEditProcessor").mo80954b(strConcat, new Object[0]);
            this.f89323d.m85526d(this.f89320a);
            this.f89321b.onError(strConcat);
        }

        @Override // p611rl.InterfaceC18164a
        public void onFinish(long j10, int i10, String str) {
            C15836a.f84054a.m80962q("VideoEditProcessor").mo80956h("视频裁剪完成: " + this.f89320a, new Object[0]);
            this.f89321b.onProgress(100);
            this.f89321b.onSuccess(this.f89320a);
        }

        @Override // p611rl.InterfaceC18164a
        public void onLog(C0154h c0154h) {
            super.onLog(c0154h);
        }

        @Override // p611rl.InterfaceC18164a
        public void onStatistics(C0162p c0162p) {
            int iM91900l;
            c0162p.getClass();
            long jM785a = (long) c0162p.m785a();
            long j10 = this.f89322c;
            if (j10 <= 0 || jM785a <= 0) {
                iM91900l = 0;
            } else {
                long j11 = 1000;
                iM91900l = C18912h.m91900l((int) ((((jM785a * j11) / j10) * ((long) 100)) / j11), 0, 99);
            }
            C15836a.f84054a.m80962q("VideoEditProcessor").mo80953a("裁剪进度: 时间=" + jM785a + "ms, 计算=" + iM91900l + "%", new Object[0]);
            this.f89321b.onProgress(iM91900l);
        }
    }

    public C17517a(Context context) {
        context.getClass();
        this.f89318a = context;
    }

    /* JADX INFO: renamed from: b */
    public final String[] m85524b(C20205d c20205d, C16998c c16998c, C20204c c20204c, int i10, String str) {
        C18166c c18166c = new C18166c();
        if (c20204c != null) {
            c18166c.m88481b("-ss").m88481b(String.valueOf(c20204c.m95541e() / 1000.0d));
        }
        c18166c.m88481b("-i").m88481b(c20205d.m95545b());
        if (c20204c != null) {
            c18166c.m88481b("-t").m88481b(String.valueOf(c20204c.m95538b() / 1000.0d));
        }
        Rect rectM84464a = c16998c.m84464a();
        int i11 = rectM84464a.left;
        int i12 = rectM84464a.top;
        int iWidth = rectM84464a.width();
        C15836a.f84054a.m80962q("VideoEditProcessor").mo80953a("裁剪区域: x=" + i11 + ", y=" + i12 + ", size=" + iWidth + ", deviceSize=" + i10, new Object[0]);
        c18166c.m88481b("-vf").m88481b("crop=" + iWidth + SystemInfoUtil.COLON + iWidth + SystemInfoUtil.COLON + i11 + SystemInfoUtil.COLON + i12);
        c18166c.m88481b("-c:v").m88481b("mpeg4");
        c18166c.m88481b("-q:v").m88481b("1");
        c18166c.m88481b("-c:a").m88481b("aac");
        c18166c.m88481b("-b:a").m88481b("128k");
        c18166c.m88481b("-map").m88481b("0:v:0");
        c18166c.m88481b("-map").m88481b("0:a?");
        c18166c.m88481b("-y").m88481b(str);
        return c18166c.m88482c();
    }

    /* JADX INFO: renamed from: c */
    public final void m85525c() {
        try {
            C18172i c18172i = this.f89319b;
            if (c18172i != null) {
                c18172i.m88490b();
            }
            C15836a.f84054a.m80962q("VideoEditProcessor").mo80953a("取消视频裁剪任务", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("VideoEditProcessor").mo80955c(e10, "取消任务失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m85526d(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
                C15836a.f84054a.m80962q("VideoEditProcessor").mo80953a("清理输出文件: " + str, new Object[0]);
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("VideoEditProcessor").mo80955c(e10, "清理输出文件失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m85527e(C20205d c20205d, C16998c c16998c, C20204c c20204c, int i10, b bVar) {
        c20205d.getClass();
        c16998c.getClass();
        bVar.getClass();
        if (!c16998c.m84465b()) {
            bVar.onError("裁剪参数不合法，圆形区域超出视频范围");
            return;
        }
        if (c20204c != null && !c20204c.m95543g()) {
            bVar.onError("时间范围参数不合法");
            return;
        }
        String strM85529g = m85529g(c20205d.m95545b());
        String[] strArrM85524b = m85524b(c20205d, c16998c, c20204c, i10, strM85529g);
        C15836a.f84054a.m80962q("VideoEditProcessor").mo80953a("FFmpeg命令: " + C20796n.m97686b0(strArrM85524b, " ", null, null, 0, null, null, 62, null), new Object[0]);
        try {
            this.f89319b = C18170g.f93269a.m88488e(strArrM85524b, new c(strM85529g, bVar, c20204c != null ? c20204c.m95538b() : c20205d.m95544a(), this));
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("VideoEditProcessor").mo80955c(e10, "启动FFmpeg失败", new Object[0]);
            bVar.onError("启动视频处理失败: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: f */
    public final C20205d m85528f(String str) {
        int i10;
        Integer numM93802v;
        Long lM93804x;
        Long lM93804x2;
        Integer numM93802v2;
        Integer numM93802v3;
        str.getClass();
        try {
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q("VideoEditProcessor").mo80953a("开始提取视频信息: " + str, new Object[0]);
            File file = new File(str);
            if (!file.exists()) {
                aVar.m80962q("VideoEditProcessor").mo80954b("视频文件不存在: " + str, new Object[0]);
                return null;
            }
            if (!file.canRead()) {
                aVar.m80962q("VideoEditProcessor").mo80954b("视频文件无读取权限: " + str, new Object[0]);
                return null;
            }
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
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
                    String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(24);
                    int iIntValue3 = (strExtractMetadata5 == null || (numM93802v = C19604b0.m93802v(strExtractMetadata5)) == null) ? 0 : numM93802v.intValue();
                    aVar.m80962q("VideoEditProcessor").mo80953a("原始视频尺寸: " + iIntValue + "x" + iIntValue2 + ", rotation=" + iIntValue3, new Object[0]);
                    if (iIntValue3 == 90 || iIntValue3 == 270) {
                        aVar.m80962q("VideoEditProcessor").mo80953a("根据旋转调整后尺寸: " + iIntValue2 + "x" + iIntValue, new Object[0]);
                        i10 = iIntValue;
                        iIntValue = iIntValue2;
                    } else {
                        i10 = iIntValue2;
                    }
                    mediaMetadataRetriever.release();
                    if (iIntValue != 0 && i10 != 0 && jLongValue != 0) {
                        C20205d c20205d = new C20205d(str, iIntValue, i10, jLongValue, 30, jLongValue2);
                        aVar.m80962q("VideoEditProcessor").mo80956h("视频信息提取成功: " + c20205d, new Object[0]);
                        return c20205d;
                    }
                    long j10 = jLongValue;
                    aVar.m80962q("VideoEditProcessor").mo80954b("视频信息提取失败: width=" + iIntValue + ", height=" + i10 + ", duration=" + j10, new Object[0]);
                    return null;
                } catch (Exception e10) {
                    C15836a.f84054a.m80962q("VideoEditProcessor").mo80955c(e10, "MediaMetadataRetriever.setDataSource失败", new Object[0]);
                    mediaMetadataRetriever.release();
                    return null;
                }
            } catch (Exception e11) {
                e = e11;
                C15836a.f84054a.m80962q("VideoEditProcessor").mo80955c(e, "提取视频信息失败", new Object[0]);
                return null;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m85529g(String str) {
        File file = new File(str);
        File externalFilesDir = this.f89318a.getExternalFilesDir("Videos/Edited");
        if (externalFilesDir == null) {
            File filesDir = this.f89318a.getFilesDir();
            filesDir.getClass();
            externalFilesDir = C15110n.m78129A(filesDir, "Videos/Edited");
        }
        externalFilesDir.mkdirs();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String absolutePath = new File(externalFilesDir, "circle_crop_" + C15110n.m78134y(file) + JNISearchConst.LAYER_ID_DIVIDER + jCurrentTimeMillis + ".mp4").getAbsolutePath();
        absolutePath.getClass();
        return absolutePath;
    }

    /* JADX INFO: renamed from: pn.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
