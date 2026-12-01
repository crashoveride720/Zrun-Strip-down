package p781zd;

import android.content.Context;
import android.media.AudioManager;
import com.google.android.gms.internal.ads.b40;
import com.jieli.component.audio.AudioConfig;
import com.zijun.voicelib.llm.LlmConfig;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: renamed from: zd.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C21137b {

    /* JADX INFO: renamed from: c */
    public static volatile float f102767c = -1.0f;

    /* JADX INFO: renamed from: d */
    public static volatile long f102768d;

    /* JADX INFO: renamed from: e */
    public static final Object f102769e = new Object();

    /* JADX INFO: renamed from: a */
    public boolean f102770a = false;

    /* JADX INFO: renamed from: b */
    public float f102771b = 1.0f;

    /* JADX INFO: renamed from: e */
    public static float m98781e(Context context) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43970jg)).booleanValue()) {
            AudioManager audioManager = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
            return audioManager == null ? LlmConfig.TEMPERATURE_MIN : m98782g(audioManager);
        }
        long jMo89628b = C19070s.m92449o().mo89628b();
        long jIntValue = ((Integer) C19327a0.m93451c().m58502d(b40.f43988kg)).intValue();
        if (f102767c != -1.0f && jMo89628b - f102768d < jIntValue) {
            return f102767c;
        }
        synchronized (f102769e) {
            try {
                long jMo89628b2 = C19070s.m92449o().mo89628b();
                if (f102767c != -1.0f && jMo89628b2 - f102768d < jIntValue) {
                    return f102767c;
                }
                AudioManager audioManager2 = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
                if (audioManager2 == null) {
                    f102767c = LlmConfig.TEMPERATURE_MIN;
                    f102768d = jMo89628b2;
                    return LlmConfig.TEMPERATURE_MIN;
                }
                f102767c = m98782g(audioManager2);
                f102768d = jMo89628b2;
                return f102767c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static float m98782g(AudioManager audioManager) {
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        return streamMaxVolume == 0 ? LlmConfig.TEMPERATURE_MIN : audioManager.getStreamVolume(3) / streamMaxVolume;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m98783a(float f10) {
        this.f102771b = f10;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized float m98784b() {
        if (!m98787f()) {
            return 1.0f;
        }
        return this.f102771b;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m98785c(boolean z10) {
        this.f102770a = z10;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m98786d() {
        return this.f102770a;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized boolean m98787f() {
        return this.f102771b >= LlmConfig.TEMPERATURE_MIN;
    }
}
