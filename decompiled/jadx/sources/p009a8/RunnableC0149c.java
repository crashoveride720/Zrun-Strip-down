package p009a8;

import android.util.Log;
import com.arthenica.ffmpegkit.FFmpegKitConfig;
import p046c8.C2150a;

/* JADX INFO: renamed from: a8.c */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC0149c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C0151e f619a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0152f f620b;

    public RunnableC0149c(C0151e c0151e) {
        this.f619a = c0151e;
        this.f620b = c0151e.m757s();
    }

    @Override // java.lang.Runnable
    public void run() {
        FFmpegKitConfig.m10936f(this.f619a);
        InterfaceC0152f interfaceC0152f = this.f620b;
        if (interfaceC0152f != null) {
            try {
                interfaceC0152f.mo759a(this.f619a);
            } catch (Exception e10) {
                Log.e("ffmpeg-kit", String.format("Exception thrown inside session complete callback.%s", C2150a.m9145a(e10)));
            }
        }
        InterfaceC0152f interfaceC0152fM10938h = FFmpegKitConfig.m10938h();
        if (interfaceC0152fM10938h != null) {
            try {
                interfaceC0152fM10938h.mo759a(this.f619a);
            } catch (Exception e11) {
                Log.e("ffmpeg-kit", String.format("Exception thrown inside global complete callback.%s", C2150a.m9145a(e11)));
            }
        }
    }
}
