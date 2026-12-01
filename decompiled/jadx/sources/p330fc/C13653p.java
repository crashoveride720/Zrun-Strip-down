package p330fc;

import p456ld.C15678a;
import p456ld.C15710s;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: fc.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C13653p {

    /* JADX INFO: renamed from: a */
    public final boolean f76342a;

    /* JADX INFO: renamed from: b */
    public final String f76343b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20606y.a f76344c;

    /* JADX INFO: renamed from: d */
    public final int f76345d;

    /* JADX INFO: renamed from: e */
    public final byte[] f76346e;

    public C13653p(boolean z10, String str, int i10, byte[] bArr, int i11, int i12, byte[] bArr2) {
        C15678a.m80389a((bArr2 == null) ^ (i10 == 0));
        this.f76342a = z10;
        this.f76343b = str;
        this.f76345d = i10;
        this.f76346e = bArr2;
        this.f76344c = new InterfaceC20606y.a(m72865a(str), bArr, i11, i12);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static int m72865a(String str) {
        if (str == null) {
            return 1;
        }
        byte b10 = -1;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    b10 = 0;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    b10 = 1;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    b10 = 2;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    b10 = 3;
                }
                break;
        }
        switch (b10) {
            case 0:
            case 1:
                return 2;
            default:
                StringBuilder sb2 = new StringBuilder(str.length() + 68);
                sb2.append("Unsupported protection scheme type '");
                sb2.append(str);
                sb2.append("'. Assuming AES-CTR crypto mode.");
                C15710s.m80717i("TrackEncryptionBox", sb2.toString());
            case 2:
            case 3:
                return 1;
        }
    }
}
