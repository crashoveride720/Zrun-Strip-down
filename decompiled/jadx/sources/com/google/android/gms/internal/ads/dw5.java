package com.google.android.gms.internal.ads;

import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class dw5 {

    /* JADX INFO: renamed from: a */
    public final HashSet f46248a = new HashSet();

    /* JADX INFO: renamed from: b */
    public LoudnessCodecController f46249b;

    public dw5(cw5 cw5Var) {
    }

    /* JADX INFO: renamed from: a */
    public final void m48414a(int i10) {
        LoudnessCodecController loudnessCodecController = this.f46249b;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.f46249b = null;
        }
        LoudnessCodecController loudnessCodecControllerCreate = LoudnessCodecController.create(i10, ag4.m46226a(), new aw5(this));
        this.f46249b = loudnessCodecControllerCreate;
        Iterator it = this.f46248a.iterator();
        while (it.hasNext()) {
            if (!loudnessCodecControllerCreate.addMediaCodec((MediaCodec) it.next())) {
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m48415b(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController = this.f46249b;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            g64.m49637h(this.f46248a.add(mediaCodec));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m48416c(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!this.f46248a.remove(mediaCodec) || (loudnessCodecController = this.f46249b) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    /* JADX INFO: renamed from: d */
    public final void m48417d() {
        this.f46248a.clear();
        LoudnessCodecController loudnessCodecController = this.f46249b;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }
}
