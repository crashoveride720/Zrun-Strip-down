package p593r2;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Looper;
import com.jieli.component.audio.AudioConfig;
import p631t2.C18598a;
import p631t2.C18600b;
import p631t2.C18620l;
import p631t2.C18642w;

/* JADX INFO: renamed from: r2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C17976d {

    /* JADX INFO: renamed from: a */
    public static AudioManager f92257a;

    /* JADX INFO: renamed from: b */
    public static Context f92258b;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m87640a(Context context, C18620l c18620l) {
        f92257a = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
        c18620l.m90184f();
    }

    /* JADX INFO: renamed from: b */
    public static int m87641b(AudioManager audioManager, C17973a c17973a) {
        return audioManager.abandonAudioFocusRequest(c17973a.m87630c());
    }

    /* JADX INFO: renamed from: c */
    public static synchronized AudioManager m87642c(Context context) {
        try {
            final Context applicationContext = context.getApplicationContext();
            if (f92258b != applicationContext) {
                f92257a = null;
            }
            AudioManager audioManager = f92257a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                final C18620l c18620l = new C18620l();
                C18600b.m90022a().execute(new Runnable() { // from class: r2.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        C17976d.m87640a(applicationContext, c18620l);
                    }
                });
                c18620l.m90180b();
                return (AudioManager) C18598a.m90016e(f92257a);
            }
            AudioManager audioManager2 = (AudioManager) applicationContext.getSystemService(AudioConfig.DIR_AUDIO);
            f92257a = audioManager2;
            return (AudioManager) C18598a.m90016e(audioManager2);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m87643d(AudioManager audioManager, int i10) {
        return audioManager.getStreamMaxVolume(i10);
    }

    /* JADX INFO: renamed from: e */
    public static int m87644e(AudioManager audioManager, int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            return audioManager.getStreamMinVolume(i10);
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public static int m87645f(AudioManager audioManager, int i10) {
        try {
            return audioManager.getStreamVolume(i10);
        } catch (RuntimeException e10) {
            C18642w.m90345j("AudioManagerCompat", "Could not retrieve stream volume for stream type " + i10, e10);
            return audioManager.getStreamMaxVolume(i10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m87646g(AudioManager audioManager, int i10) {
        return audioManager.isStreamMute(i10);
    }

    /* JADX INFO: renamed from: h */
    public static int m87647h(AudioManager audioManager, C17973a c17973a) {
        return audioManager.requestAudioFocus(c17973a.m87630c());
    }
}
