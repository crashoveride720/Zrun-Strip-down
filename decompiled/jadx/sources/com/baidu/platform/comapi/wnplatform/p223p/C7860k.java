package com.baidu.platform.comapi.wnplatform.p223p;

import android.content.Context;
import android.media.AudioManager;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.jieli.component.audio.AudioConfig;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.k */
/* JADX INFO: loaded from: classes3.dex */
public class C7860k {
    /* JADX INFO: renamed from: a */
    public static void m42350a(Context context, int i10) {
        if (m42349a(context) == null) {
            return;
        }
        m42349a(context).setStreamVolume(3, i10, 0);
        if (m42349a(context).isBluetoothScoOn()) {
            C7799a.m42019c("VolumeUtil", "phone state isBluetoothScoOn volume=" + i10);
            m42349a(context).setStreamVolume(6, i10, 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m42351b(Context context) {
        if (m42349a(context) == null) {
            return 0;
        }
        return m42349a(context).getStreamVolume(3);
    }

    /* JADX INFO: renamed from: a */
    private static AudioManager m42349a(Context context) {
        if (context != null) {
            return (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
        }
        return null;
    }
}
