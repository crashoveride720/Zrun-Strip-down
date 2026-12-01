package com.google.android.gms.internal.ads;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* JADX INFO: loaded from: classes4.dex */
public final class ts5 {

    /* JADX INFO: renamed from: a */
    public final AudioTrack f57364a;

    /* JADX INFO: renamed from: b */
    public final AudioTimestamp f57365b = new AudioTimestamp();

    /* JADX INFO: renamed from: c */
    public long f57366c;

    /* JADX INFO: renamed from: d */
    public long f57367d;

    /* JADX INFO: renamed from: e */
    public long f57368e;

    /* JADX INFO: renamed from: f */
    public long f57369f;

    public ts5(AudioTrack audioTrack) {
        this.f57364a = audioTrack;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m56332a() {
        AudioTrack audioTrack = this.f57364a;
        AudioTimestamp audioTimestamp = this.f57365b;
        boolean timestamp = audioTrack.getTimestamp(audioTimestamp);
        if (timestamp) {
            long j10 = audioTimestamp.framePosition;
            if (this.f57367d > j10) {
                this.f57366c++;
            }
            this.f57367d = j10;
            this.f57368e = j10 + this.f57369f + (this.f57366c << 32);
        }
        return timestamp;
    }

    /* JADX INFO: renamed from: b */
    public final long m56333b() {
        return this.f57365b.nanoTime / 1000;
    }

    /* JADX INFO: renamed from: c */
    public final long m56334c() {
        return this.f57368e;
    }
}
