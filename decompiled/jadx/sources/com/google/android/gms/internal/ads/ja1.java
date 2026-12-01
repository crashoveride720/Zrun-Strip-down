package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public final class ja1 {

    /* JADX INFO: renamed from: b */
    public static final ja1 f50690b = new ja1(0, 0, 1, 1, 0, false, true, null);

    /* JADX INFO: renamed from: a */
    public AudioAttributes f50691a;

    static {
        String str = m93.f52494a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
    }

    public /* synthetic */ ja1(int i10, int i11, int i12, int i13, int i14, boolean z10, boolean z11, byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final AudioAttributes m51205a() {
        if (this.f50691a == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(0).setFlags(0).setUsage(1);
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 29) {
                usage.setAllowedCapturePolicy(1);
                usage.setHapticChannelsMuted(true);
            }
            if (i10 >= 32) {
                usage.setSpatializationBehavior(0);
                usage.setIsContentSpatialized(false);
            }
            this.f50691a = usage.build();
        }
        return this.f50691a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ja1.class != obj.getClass()) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return -436042064;
    }
}
