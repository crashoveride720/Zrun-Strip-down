package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public final class zt5 {

    /* JADX INFO: renamed from: a */
    public final Context f61292a;

    /* JADX INFO: renamed from: b */
    public Boolean f61293b;

    public zt5(Context context) {
        this.f61292a = context == null ? null : context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public final fr5 m58798a(lv5 lv5Var, ja1 ja1Var) {
        int i10;
        boolean zBooleanValue;
        lv5Var.getClass();
        ja1Var.getClass();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 29 || (i10 = lv5Var.f52258K) == -1) {
            return fr5.f47713d;
        }
        Context context = this.f61292a;
        Boolean bool = this.f61293b;
        boolean z10 = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            if (context != null) {
                String parameters = rs0.m55291a(context).getParameters("offloadVariableRateSupported");
                this.f61293b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            } else {
                this.f61293b = Boolean.FALSE;
            }
            zBooleanValue = this.f61293b.booleanValue();
        }
        String str = lv5Var.f52281p;
        str.getClass();
        int iM58229g = C9676yh.m58229g(str, lv5Var.f52276k);
        if (iM58229g == 0 || i11 < m93.m52713h(iM58229g)) {
            return fr5.f47713d;
        }
        int iM52711f = m93.m52711f(lv5Var);
        if (iM52711f == 0) {
            return fr5.f47713d;
        }
        try {
            AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(i10).setChannelMask(iM52711f).setEncoding(iM58229g).build();
            if (i11 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(audioFormatBuild, ja1Var.m51205a());
                if ((directPlaybackSupport & 1) == 0) {
                    return fr5.f47713d;
                }
                z10 = (directPlaybackSupport & 3) == 3;
                dr5 dr5Var = new dr5();
                dr5Var.m48336a(true);
                dr5Var.m48337b(z10);
                dr5Var.m48338c(zBooleanValue);
                return dr5Var.m48339d();
            }
            if (i11 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(audioFormatBuild, ja1Var.m51205a())) {
                    return fr5.f47713d;
                }
                dr5 dr5Var2 = new dr5();
                dr5Var2.m48336a(true);
                dr5Var2.m48338c(zBooleanValue);
                return dr5Var2.m48339d();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormatBuild, ja1Var.m51205a());
            if (playbackOffloadSupport == 0) {
                return fr5.f47713d;
            }
            dr5 dr5Var3 = new dr5();
            if (i11 > 32 && playbackOffloadSupport == 2) {
                z10 = true;
            }
            dr5Var3.m48336a(true);
            dr5Var3.m48337b(z10);
            dr5Var3.m48338c(zBooleanValue);
            return dr5Var3.m48339d();
        } catch (IllegalArgumentException unused) {
            return fr5.f47713d;
        }
    }
}
