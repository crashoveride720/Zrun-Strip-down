package p719x3;

import androidx.media3.common.C1072a;
import java.util.Arrays;
import java.util.Objects;
import p567q2.C17593z;

/* JADX INFO: renamed from: x3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C19934a implements C17593z.a {

    /* JADX INFO: renamed from: g */
    public static final C1072a f98834g = new C1072a.b().m5489y0("application/id3").m5454P();

    /* JADX INFO: renamed from: h */
    public static final C1072a f98835h = new C1072a.b().m5489y0("application/x-scte35").m5454P();

    /* JADX INFO: renamed from: a */
    public final String f98836a;

    /* JADX INFO: renamed from: b */
    public final String f98837b;

    /* JADX INFO: renamed from: c */
    public final long f98838c;

    /* JADX INFO: renamed from: d */
    public final long f98839d;

    /* JADX INFO: renamed from: e */
    public final byte[] f98840e;

    /* JADX INFO: renamed from: f */
    public int f98841f;

    public C19934a(String str, String str2, long j10, long j11, byte[] bArr) {
        this.f98836a = str;
        this.f98837b = str2;
        this.f98838c = j10;
        this.f98839d = j11;
        this.f98840e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C19934a.class == obj.getClass()) {
            C19934a c19934a = (C19934a) obj;
            if (this.f98838c == c19934a.f98838c && this.f98839d == c19934a.f98839d && Objects.equals(this.f98836a, c19934a.f98836a) && Objects.equals(this.f98837b, c19934a.f98837b) && Arrays.equals(this.f98840e, c19934a.f98840e)) {
                return true;
            }
        }
        return false;
    }

    @Override // p567q2.C17593z.a
    public byte[] getWrappedMetadataBytes() {
        if (getWrappedMetadataFormat() != null) {
            return this.f98840e;
        }
        return null;
    }

    @Override // p567q2.C17593z.a
    public C1072a getWrappedMetadataFormat() {
        String str = this.f98836a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f98835h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f98834g;
            default:
                return null;
        }
    }

    public int hashCode() {
        if (this.f98841f == 0) {
            String str = this.f98836a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f98837b;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j10 = this.f98838c;
            int i10 = (((iHashCode + iHashCode2) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f98839d;
            this.f98841f = ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + Arrays.hashCode(this.f98840e);
        }
        return this.f98841f;
    }

    public String toString() {
        return "EMSG: scheme=" + this.f98836a + ", id=" + this.f98839d + ", durationMs=" + this.f98838c + ", value=" + this.f98837b;
    }
}
