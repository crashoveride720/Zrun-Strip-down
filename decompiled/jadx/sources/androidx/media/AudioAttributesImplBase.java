package androidx.media;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a */
    public int f4631a = 0;

    /* JADX INFO: renamed from: b */
    public int f4632b = 0;

    /* JADX INFO: renamed from: c */
    public int f4633c = 0;

    /* JADX INFO: renamed from: d */
    public int f4634d = -1;

    /* JADX INFO: renamed from: a */
    public int m5391a() {
        return this.f4632b;
    }

    /* JADX INFO: renamed from: b */
    public int m5392b() {
        int i10 = this.f4633c;
        int iM5393c = m5393c();
        if (iM5393c == 6) {
            i10 |= 4;
        } else if (iM5393c == 7) {
            i10 |= 1;
        }
        return i10 & 273;
    }

    /* JADX INFO: renamed from: c */
    public int m5393c() {
        int i10 = this.f4634d;
        return i10 != -1 ? i10 : AudioAttributesCompat.m5388a(false, this.f4633c, this.f4631a);
    }

    /* JADX INFO: renamed from: d */
    public int m5394d() {
        return this.f4631a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f4632b == audioAttributesImplBase.m5391a() && this.f4633c == audioAttributesImplBase.m5392b() && this.f4631a == audioAttributesImplBase.m5394d() && this.f4634d == audioAttributesImplBase.f4634d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4632b), Integer.valueOf(this.f4633c), Integer.valueOf(this.f4631a), Integer.valueOf(this.f4634d)});
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f4634d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f4634d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        sb2.append(AudioAttributesCompat.m5389b(this.f4631a));
        sb2.append(" content=");
        sb2.append(this.f4632b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f4633c).toUpperCase());
        return sb2.toString();
    }
}
