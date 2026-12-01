package com.google.android.gms.internal.ads;

import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class pq5 {

    /* JADX INFO: renamed from: d */
    public static final pq5 f54607d;

    /* JADX INFO: renamed from: a */
    public final int f54608a;

    /* JADX INFO: renamed from: b */
    public final int f54609b;

    /* JADX INFO: renamed from: c */
    public final w94 f54610c;

    static {
        pq5 pq5Var;
        if (Build.VERSION.SDK_INT >= 33) {
            v94 v94Var = new v94();
            for (int i10 = 1; i10 <= 10; i10++) {
                v94Var.m56890g(Integer.valueOf(m93.m52712g(i10)));
            }
            pq5Var = new pq5(2, v94Var.m56892i());
        } else {
            pq5Var = new pq5(2, 10);
        }
        f54607d = pq5Var;
    }

    public pq5(int i10, Set set) {
        this.f54608a = i10;
        w94 w94VarM57307y = w94.m57307y(set);
        this.f54610c = w94VarM57307y;
        cc4 it = w94VarM57307y.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.f54609b = iMax;
    }

    /* JADX INFO: renamed from: a */
    public final int m54365a(int i10, ja1 ja1Var) {
        if (this.f54610c != null) {
            return this.f54609b;
        }
        int i11 = Build.VERSION.SDK_INT;
        int i12 = this.f54608a;
        if (i11 < 29) {
            Integer num = (Integer) qq5.f55111i.getOrDefault(Integer.valueOf(i12), 0);
            num.getClass();
            return num.intValue();
        }
        for (int i13 = 10; i13 > 0; i13--) {
            int iM52712g = m93.m52712g(i13);
            if (iM52712g != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i12).setSampleRate(i10).setChannelMask(iM52712g).build(), ja1Var.m51205a())) {
                return i13;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean m54366b(int i10, lv5 lv5Var) {
        w94 w94Var = this.f54610c;
        if (w94Var == null) {
            return i10 <= this.f54609b;
        }
        int iM52712g = lv5Var.f52257J;
        if (iM52712g == -1 || lv5Var.f52256I != i10) {
            iM52712g = m93.m52712g(i10);
        }
        if (iM52712g != 0) {
            return w94Var.contains(Integer.valueOf(iM52712g));
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pq5)) {
            return false;
        }
        pq5 pq5Var = (pq5) obj;
        return this.f54608a == pq5Var.f54608a && this.f54609b == pq5Var.f54609b && Objects.equals(this.f54610c, pq5Var.f54610c);
    }

    public final int hashCode() {
        w94 w94Var = this.f54610c;
        return (((this.f54608a * 31) + this.f54609b) * 31) + (w94Var == null ? 0 : w94Var.hashCode());
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f54610c);
        int i10 = this.f54608a;
        int length = String.valueOf(i10).length();
        int i11 = this.f54609b;
        StringBuilder sb2 = new StringBuilder(length + 38 + String.valueOf(i11).length() + 15 + strValueOf.length() + 1);
        sb2.append("AudioProfile[format=");
        sb2.append(i10);
        sb2.append(", maxChannelCount=");
        sb2.append(i11);
        sb2.append(", channelMasks=");
        sb2.append(strValueOf);
        sb2.append("]");
        return sb2.toString();
    }

    public pq5(int i10, int i11) {
        this.f54608a = i10;
        this.f54609b = i11;
        this.f54610c = null;
    }
}
