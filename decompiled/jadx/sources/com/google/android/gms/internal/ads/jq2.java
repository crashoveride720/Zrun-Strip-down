package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import com.jieli.component.audio.AudioConfig;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class jq2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f50938a;

    /* JADX INFO: renamed from: b */
    public final Context f50939b;

    public jq2(tf4 tf4Var, Context context) {
        this.f50938a = tf4Var;
        this.f50939b = context;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ kq2 m51454a() {
        int i10;
        int streamMaxVolume;
        AudioManager audioManager = (AudioManager) this.f50939b.getSystemService(AudioConfig.DIR_AUDIO);
        float fM98784b = C19070s.m92447m().m98784b();
        boolean zM98786d = C19070s.m92447m().m98786d();
        if (audioManager == null) {
            return new kq2(-1, false, false, -1, -1, -1, -1, -1, fM98784b, zM98786d, true);
        }
        int mode = audioManager.getMode();
        boolean zIsMusicActive = audioManager.isMusicActive();
        boolean zIsSpeakerphoneOn = audioManager.isSpeakerphoneOn();
        int streamVolume = audioManager.getStreamVolume(3);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43601Oc)).booleanValue()) {
            int iMo98897i = C19070s.m92444j().mo98897i(audioManager);
            streamMaxVolume = audioManager.getStreamMaxVolume(3);
            i10 = iMo98897i;
        } else {
            i10 = -1;
            streamMaxVolume = -1;
        }
        return new kq2(mode, zIsMusicActive, zIsSpeakerphoneOn, streamVolume, i10, streamMaxVolume, audioManager.getRingerMode(), audioManager.getStreamVolume(2), fM98784b, zM98786d, false);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f50938a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.iq2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f50033a.m51454a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 13;
    }
}
