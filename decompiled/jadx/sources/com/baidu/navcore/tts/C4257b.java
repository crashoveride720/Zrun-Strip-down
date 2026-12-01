package com.baidu.navcore.tts;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.SoundPool;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.tts.BNTTSUtils;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.jieli.component.audio.AudioConfig;

/* JADX INFO: renamed from: com.baidu.navcore.tts.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4257b {

    /* JADX INFO: renamed from: f */
    private static final String f20998f = "b";

    /* JADX INFO: renamed from: a */
    private Context f20999a;

    /* JADX INFO: renamed from: b */
    private SoundPool f21000b = null;

    /* JADX INFO: renamed from: c */
    private int f21001c = -1;

    /* JADX INFO: renamed from: e */
    private AssetFileDescriptor f21003e = null;

    /* JADX INFO: renamed from: d */
    private boolean f21002d = false;

    public C4257b(Context context, int i10) {
        this.f20999a = context;
        m18775a(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m18776a() {
        if (this.f20999a == null) {
            return;
        }
        if (BNSettingManager.getVoiceMode() == 2) {
            EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(f20998f, "voice mode is Quite, return");
                return;
            }
            return;
        }
        if (BNTTSUtils.isCalling(this.f20999a)) {
            return;
        }
        AudioManager audioManager = (AudioManager) this.f20999a.getApplicationContext().getSystemService(AudioConfig.DIR_AUDIO);
        if (!this.f21002d || this.f21000b == null || audioManager == null) {
            return;
        }
        float streamVolume = audioManager.getStreamVolume(3) / audioManager.getStreamMaxVolume(3);
        try {
            this.f21000b.play(this.f21001c, streamVolume, streamVolume, 1, 0, 1.0f);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18777b() {
        SoundPool soundPool = this.f21000b;
        if (soundPool != null) {
            soundPool.stop(3);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m18775a(int i10) {
        Context context = this.f20999a;
        if (context != null && i10 > 0) {
            try {
                this.f21003e = context.getResources().openRawResourceFd(i10);
            } catch (Exception unused) {
                this.f21003e = null;
            }
            if (this.f21003e == null) {
                this.f21002d = false;
                return;
            }
            try {
                SoundPool soundPool = new SoundPool(3, 3, 0);
                this.f21000b = soundPool;
                this.f21001c = soundPool.load(this.f21003e, 1);
                this.f21002d = true;
                AssetFileDescriptor assetFileDescriptor = this.f21003e;
                if (assetFileDescriptor != null) {
                    try {
                        assetFileDescriptor.close();
                        return;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        return;
                    }
                }
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                this.f21002d = false;
                return;
            }
        }
        this.f21002d = false;
    }
}
