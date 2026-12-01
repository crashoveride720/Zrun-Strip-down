package com.baidu.navisdk.util.common;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.SoundPool;
import com.jieli.component.audio.AudioConfig;
import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.n0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7279n0 {

    /* JADX INFO: renamed from: e */
    private final Context f34801e;

    /* JADX INFO: renamed from: a */
    private SoundPool f34797a = null;

    /* JADX INFO: renamed from: b */
    private int f34798b = -1;

    /* JADX INFO: renamed from: d */
    private AssetFileDescriptor f34800d = null;

    /* JADX INFO: renamed from: c */
    private boolean f34799c = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.n0$a */
    public class a implements SoundPool.OnLoadCompleteListener {
        public a() {
        }

        @Override // android.media.SoundPool.OnLoadCompleteListener
        public void onLoadComplete(SoundPool soundPool, int i10, int i11) {
            C7279n0 c7279n0 = C7279n0.this;
            if (i11 != 0) {
                c7279n0.f34799c = false;
                return;
            }
            c7279n0.f34799c = true;
            try {
                if (C7279n0.this.f34800d != null) {
                    C7279n0.this.f34800d.close();
                }
            } catch (IOException e10) {
                LogUtil.m37974e("initSoundPool", "close afd failed, " + e10);
            }
        }
    }

    public C7279n0(Context context, int i10) {
        this.f34801e = context;
        m38185a(context, i10);
    }

    /* JADX INFO: renamed from: a */
    private void m38185a(Context context, int i10) {
        if (i10 <= 0) {
            this.f34799c = false;
            return;
        }
        try {
            this.f34800d = context.getResources().openRawResourceFd(i10);
        } catch (Exception unused) {
            this.f34800d = null;
        }
        if (this.f34800d == null) {
            this.f34799c = false;
            return;
        }
        try {
            SoundPool soundPool = new SoundPool(3, 3, 0);
            this.f34797a = soundPool;
            soundPool.setOnLoadCompleteListener(new a());
            this.f34798b = this.f34797a.load(this.f34800d, 1);
        } catch (Exception e10) {
            LogUtil.m37974e("initSoundPool", "new SoundPool err, " + e10);
            this.f34799c = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m38189b() {
        SoundPool soundPool = this.f34797a;
        if (soundPool != null) {
            if (this.f34799c) {
                soundPool.unload(this.f34798b);
            }
            this.f34797a.release();
            this.f34797a = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m38190c() {
        SoundPool soundPool = this.f34797a;
        if (soundPool != null) {
            soundPool.stop(3);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m38188a() {
        Context context;
        if (m38186a(this.f34801e) || (context = this.f34801e) == null || !this.f34799c || this.f34797a == null) {
            return false;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
        float streamVolume = audioManager.getStreamVolume(3) / audioManager.getStreamMaxVolume(3);
        this.f34797a.play(this.f34798b, streamVolume, streamVolume, 1, 0, 1.0f);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m38186a(Context context) {
        return C7261e0.m38057f(context);
    }
}
