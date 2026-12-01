package com.artillery.ctc;

import android.media.AudioAttributes;
import android.media.MediaPlayer;
import java.io.IOException;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.artillery.ctc.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2709j {

    /* JADX INFO: renamed from: c */
    public static final a f12392c = new a(null);

    /* JADX INFO: renamed from: a */
    public MediaPlayer f12393a;

    /* JADX INFO: renamed from: b */
    public String f12394b;

    /* JADX INFO: renamed from: com.artillery.ctc.j$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f12395a = new b();

        /* JADX INFO: renamed from: b */
        public static final C2709j f12396b = new C2709j(null);

        /* JADX INFO: renamed from: a */
        public final C2709j m11285a() {
            return f12396b;
        }
    }

    public C2709j() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.f12393a = mediaPlayer;
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build());
        this.f12394b = String.valueOf(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: a */
    public final void m11283a(String str) throws IOException {
        str.getClass();
        MediaPlayer mediaPlayer = this.f12393a;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            mediaPlayer.setDataSource(str);
            mediaPlayer.prepare();
            mediaPlayer.start();
            this.f12394b = str;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.j$a */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final C2709j m11284a() {
            return b.f12395a.m11285a();
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }
    }

    public /* synthetic */ C2709j(C15509j c15509j) {
        this();
    }
}
