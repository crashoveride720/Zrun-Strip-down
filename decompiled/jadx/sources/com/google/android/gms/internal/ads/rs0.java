package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import android.os.Looper;
import com.jieli.component.audio.AudioConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class rs0 {

    /* JADX INFO: renamed from: a */
    public static AudioManager f55779a;

    /* JADX INFO: renamed from: a */
    public static synchronized AudioManager m55291a(Context context) {
        try {
            final Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                f55779a = null;
            }
            AudioManager audioManager = f55779a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                final du1 du1Var = new du1(zp1.f61197a);
                si1.m55700a().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.qr0
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        rs0.m55292b(applicationContext, du1Var);
                    }
                });
                du1Var.m48366d();
                AudioManager audioManager2 = f55779a;
                if (audioManager2 != null) {
                    return audioManager2;
                }
                throw null;
            }
            AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService(AudioConfig.DIR_AUDIO);
            f55779a = audioManager3;
            if (audioManager3 != null) {
                return audioManager3;
            }
            throw null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m55292b(Context context, du1 du1Var) {
        f55779a = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
        du1Var.m48363a();
    }
}
