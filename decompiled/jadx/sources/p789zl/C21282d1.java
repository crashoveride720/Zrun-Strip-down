package p789zl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import com.jieli.component.audio.AudioConfig;
import java.io.File;
import kotlin.jvm.internal.C15526s;
import p467lq.C15836a;

/* JADX INFO: renamed from: zl.d1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21282d1 {

    /* JADX INFO: renamed from: b */
    public static MediaPlayer f103097b;

    /* JADX INFO: renamed from: c */
    public static AudioManager f103098c;

    /* JADX INFO: renamed from: d */
    public static String f103099d;

    /* JADX INFO: renamed from: e */
    public static AudioFocusRequest f103100e;

    /* JADX INFO: renamed from: f */
    public static boolean f103101f;

    /* JADX INFO: renamed from: a */
    public static final C21282d1 f103096a = new C21282d1();

    /* JADX INFO: renamed from: g */
    public static final AudioManager.OnAudioFocusChangeListener f103102g = new AudioManager.OnAudioFocusChangeListener() { // from class: zl.z0
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(int i10) {
            C21282d1.m99187c(i10);
        }
    };

    /* JADX INFO: renamed from: a */
    public static void m99185a(MediaPlayer mediaPlayer) {
        C15836a.f84054a.m80962q("VoicePlayerManager").mo80953a("语音播放完成", new Object[0]);
        f103096a.m99195k();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m99186b(MediaPlayer mediaPlayer, int i10, int i11) {
        C15836a.f84054a.m80962q("VoicePlayerManager").mo80954b("语音播放失败: what=" + i10 + ", extra=" + i11, new Object[0]);
        f103096a.m99195k();
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static void m99187c(int i10) {
        if (i10 == -3 || i10 == -2) {
            C15836a.f84054a.m80962q("VoicePlayerManager").mo80953a("临时失去AudioFocus，暂停播放", new Object[0]);
            f103096a.m99191g();
            f103101f = true;
        } else if (i10 == -1) {
            C15836a.f84054a.m80962q("VoicePlayerManager").mo80953a("永久失去AudioFocus，停止播放", new Object[0]);
            f103096a.m99195k();
        } else {
            if (i10 != 1) {
                return;
            }
            C15836a.f84054a.m80962q("VoicePlayerManager").mo80953a("重新获得AudioFocus", new Object[0]);
            if (f103101f) {
                f103096a.m99194j();
                f103101f = false;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m99188d(MediaPlayer mediaPlayer, String str, MediaPlayer mediaPlayer2) {
        C21282d1 c21282d1 = f103096a;
        if (!c21282d1.m99193i()) {
            C15836a.f84054a.m80962q("VoicePlayerManager").mo80959n("获取AudioFocus失败，取消播放", new Object[0]);
            c21282d1.m99195k();
            return;
        }
        mediaPlayer.start();
        f103099d = str;
        f103101f = false;
        C15836a.f84054a.m80962q("VoicePlayerManager").mo80953a("开始播放语音: " + str, new Object[0]);
        c21282d1.m99190f("after-start-player");
    }

    /* JADX INFO: renamed from: e */
    public final void m99189e() {
        AudioManager audioManager = f103098c;
        if (audioManager == null) {
            return;
        }
        try {
            AudioFocusRequest audioFocusRequest = f103100e;
            if (audioFocusRequest != null) {
                audioManager.abandonAudioFocusRequest(audioFocusRequest);
            }
        } catch (Exception unused) {
        }
        f103100e = null;
    }

    /* JADX INFO: renamed from: f */
    public final void m99190f(String str) {
        Runtime runtime = Runtime.getRuntime();
        long jFreeMemory = runtime.totalMemory() - runtime.freeMemory();
        C15836a.f84054a.m80962q("VoicePlayerManager").mo80953a("内存监控[" + str + "]: used=" + jFreeMemory + " bytes, total=" + runtime.totalMemory() + " bytes", new Object[0]);
    }

    /* JADX INFO: renamed from: g */
    public final void m99191g() {
        try {
            MediaPlayer mediaPlayer = f103097b;
            if (mediaPlayer != null) {
                if (!mediaPlayer.isPlaying()) {
                    mediaPlayer = null;
                }
                if (mediaPlayer != null) {
                    mediaPlayer.pause();
                }
            }
        } catch (Exception unused) {
        }
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: h */
    public final void m99192h(Context context, final String str) {
        MediaPlayer mediaPlayer;
        context.getClass();
        str.getClass();
        try {
            if (!new File(str).exists()) {
                C15836a.f84054a.m80962q("VoicePlayerManager").mo80954b("语音文件不存在: " + str, new Object[0]);
                return;
            }
            if (C15526s.m79938b(f103099d, str) && (mediaPlayer = f103097b) != null && mediaPlayer.isPlaying()) {
                C15836a.f84054a.m80962q("VoicePlayerManager").mo80953a("语音正在播放中，忽略重复播放请求", new Object[0]);
                return;
            }
            m99195k();
            if (f103098c == null) {
                Object systemService = context.getApplicationContext().getSystemService(AudioConfig.DIR_AUDIO);
                f103098c = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            }
            if (!new File(str).exists()) {
                C15836a.f84054a.m80962q("VoicePlayerManager").mo80959n("语音文件不存在: " + str, new Object[0]);
                return;
            }
            m99190f("before-create-player");
            final MediaPlayer mediaPlayer2 = new MediaPlayer();
            mediaPlayer2.setAudioAttributes(new AudioAttributes.Builder().setContentType(1).setUsage(1).build());
            mediaPlayer2.setDataSource(str);
            mediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: zl.a1
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer3) {
                    C21282d1.m99185a(mediaPlayer3);
                }
            });
            mediaPlayer2.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: zl.b1
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer3, int i10, int i11) {
                    return C21282d1.m99186b(mediaPlayer3, i10, i11);
                }
            });
            mediaPlayer2.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: zl.c1
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer3) {
                    C21282d1.m99188d(mediaPlayer2, str, mediaPlayer3);
                }
            });
            mediaPlayer2.prepareAsync();
            f103097b = mediaPlayer2;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("VoicePlayerManager").mo80955c(e10, "播放语音异常", new Object[0]);
            m99195k();
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m99193i() {
        AudioManager audioManager = f103098c;
        if (audioManager == null) {
            return false;
        }
        try {
            AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(2).setAudioAttributes(new AudioAttributes.Builder().setContentType(1).setUsage(1).build()).setOnAudioFocusChangeListener(f103102g).build();
            f103100e = audioFocusRequestBuild;
            audioFocusRequestBuild.getClass();
            return audioManager.requestAudioFocus(audioFocusRequestBuild) == 1;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("VoicePlayerManager").mo80955c(e10, "请求AudioFocus异常", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m99194j() {
        try {
            MediaPlayer mediaPlayer = f103097b;
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer = null;
                }
                if (mediaPlayer != null) {
                    mediaPlayer.start();
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m99195k() {
        try {
            MediaPlayer mediaPlayer = f103097b;
            if (mediaPlayer != null) {
                try {
                    if (mediaPlayer.isPlaying()) {
                        mediaPlayer.stop();
                    }
                } catch (IllegalStateException unused) {
                }
                try {
                    mediaPlayer.setOnCompletionListener(null);
                } catch (Exception unused2) {
                }
                try {
                    mediaPlayer.setOnErrorListener(null);
                } catch (Exception unused3) {
                }
                try {
                    mediaPlayer.setOnPreparedListener(null);
                } catch (Exception unused4) {
                }
                try {
                    mediaPlayer.reset();
                } catch (Exception unused5) {
                }
                mediaPlayer.release();
            }
            f103097b = null;
            m99189e();
            f103099d = null;
            C15836a.f84054a.m80962q("VoicePlayerManager").mo80953a("停止播放语音", new Object[0]);
            m99190f("after-release-player");
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("VoicePlayerManager").mo80955c(e10, "停止语音播放异常", new Object[0]);
        }
    }
}
