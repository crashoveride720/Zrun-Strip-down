package kn;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.LocaleList;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.util.Locale;
import kotlin.jvm.internal.C15526s;
import p467lq.C15836a;
import p789zl.C21275b0;

/* JADX INFO: renamed from: kn.b1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C15438b1 {

    /* JADX INFO: renamed from: a */
    public static final C15438b1 f83249a = new C15438b1();

    /* JADX INFO: renamed from: b */
    public static Context f83250b;

    /* JADX INFO: renamed from: c */
    public static MediaPlayer f83251c;

    /* JADX INFO: renamed from: d */
    public static AssetFileDescriptor f83252d;

    /* JADX INFO: renamed from: a */
    public static void m79829a(MediaPlayer mediaPlayer) {
        f83249a.m79839k();
    }

    /* JADX INFO: renamed from: b */
    public final void m79830b(Context context) {
        context.getClass();
        if (f83250b == null) {
            f83250b = context.getApplicationContext();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m79831c() {
        return C21275b0.f103086a.m99167a("sport_voice", true);
    }

    /* JADX INFO: renamed from: d */
    public final String m79832d() {
        String language;
        Resources resources;
        Configuration configuration;
        LocaleList locales;
        Locale locale;
        Context context = f83250b;
        if (context == null || (resources = context.getResources()) == null || (configuration = resources.getConfiguration()) == null || (locales = configuration.getLocales()) == null || (locale = locales.get(0)) == null || (language = locale.getLanguage()) == null) {
            language = Locale.getDefault().getLanguage();
        }
        return C15526s.m79938b(language, "zh") ? "ch_female" : "en_female";
    }

    /* JADX INFO: renamed from: e */
    public final void m79833e(String str) {
        Context context;
        if (m79831c() && (context = f83250b) != null) {
            m79839k();
            String str2 = m79832d() + WatchConstant.FAT_FS_ROOT + str;
            try {
                AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd(str2);
                assetFileDescriptorOpenFd.getClass();
                f83252d = assetFileDescriptorOpenFd;
                MediaPlayer mediaPlayer = new MediaPlayer();
                mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(1).build());
                mediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getDeclaredLength());
                mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: kn.a1
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer2) {
                        C15438b1.m79829a(mediaPlayer2);
                    }
                });
                mediaPlayer.prepare();
                mediaPlayer.start();
                f83251c = mediaPlayer;
                C15836a.f84054a.m80962q("SportVoicePlayer").mo80953a("播放语音：".concat(str2), new Object[0]);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("SportVoicePlayer").mo80955c(e10, "播放语音失败：".concat(str2), new Object[0]);
                m79839k();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m79834f(int i10) {
        m79833e(i10 + ".mp3");
    }

    /* JADX INFO: renamed from: g */
    public final void m79835g() {
        m79833e("activity_paused.mp3");
    }

    /* JADX INFO: renamed from: h */
    public final void m79836h() {
        m79833e("activity_resumed.mp3");
    }

    /* JADX INFO: renamed from: i */
    public final void m79837i() {
        m79833e("activity_started.mp3");
    }

    /* JADX INFO: renamed from: j */
    public final void m79838j() {
        m79833e("activity_stop.mp3");
    }

    /* JADX INFO: renamed from: k */
    public final void m79839k() {
        try {
            MediaPlayer mediaPlayer = f83251c;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("SportVoicePlayer").mo80955c(e10, "释放 MediaPlayer 异常", new Object[0]);
        }
        try {
            AssetFileDescriptor assetFileDescriptor = f83252d;
            if (assetFileDescriptor != null) {
                assetFileDescriptor.close();
            }
        } catch (Exception e11) {
            C15836a.f84054a.m80962q("SportVoicePlayer").mo80955c(e11, "关闭音频描述符异常", new Object[0]);
        }
        f83251c = null;
        f83252d = null;
    }
}
