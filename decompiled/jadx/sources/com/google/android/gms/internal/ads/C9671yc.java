package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.yc */
/* JADX INFO: loaded from: classes4.dex */
public final class C9671yc {

    /* JADX INFO: renamed from: a */
    public final boolean f60184a;

    /* JADX INFO: renamed from: b */
    public final String f60185b;

    /* JADX INFO: renamed from: c */
    public final C9218m7 f60186c;

    /* JADX INFO: renamed from: d */
    public final int f60187d;

    /* JADX INFO: renamed from: e */
    public final byte[] f60188e;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public C9671yc(boolean z10, String str, int i10, byte[] bArr, int i11, int i12, byte[] bArr2) {
        int i13 = 1;
        g64.m49630a((bArr2 == null) ^ (i10 == 0));
        this.f60184a = z10;
        this.f60185b = str;
        this.f60187d = i10;
        this.f60188e = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    if (!str.equals("cbc1")) {
                        StringBuilder sb2 = new StringBuilder(str.length() + 68);
                        sb2.append("Unsupported protection scheme type '");
                        sb2.append(str);
                        sb2.append("'. Assuming AES-CTR crypto mode.");
                        t82.m56035c("TrackEncryptionBox", sb2.toString());
                    } else {
                        i13 = 2;
                    }
                    break;
                case 3046671:
                    if (!str.equals("cbcs")) {
                        StringBuilder sb3 = new StringBuilder(str.length() + 68);
                        sb3.append("Unsupported protection scheme type '");
                        sb3.append(str);
                        sb3.append("'. Assuming AES-CTR crypto mode.");
                        t82.m56035c("TrackEncryptionBox", sb3.toString());
                    } else {
                        i13 = 2;
                    }
                    break;
                case 3049879:
                    if (!str.equals("cenc")) {
                        StringBuilder sb4 = new StringBuilder(str.length() + 68);
                        sb4.append("Unsupported protection scheme type '");
                        sb4.append(str);
                        sb4.append("'. Assuming AES-CTR crypto mode.");
                        t82.m56035c("TrackEncryptionBox", sb4.toString());
                    }
                    break;
                case 3049895:
                    if (!str.equals("cens")) {
                        StringBuilder sb5 = new StringBuilder(str.length() + 68);
                        sb5.append("Unsupported protection scheme type '");
                        sb5.append(str);
                        sb5.append("'. Assuming AES-CTR crypto mode.");
                        t82.m56035c("TrackEncryptionBox", sb5.toString());
                    }
                    break;
                default:
                    StringBuilder sb6 = new StringBuilder(str.length() + 68);
                    sb6.append("Unsupported protection scheme type '");
                    sb6.append(str);
                    sb6.append("'. Assuming AES-CTR crypto mode.");
                    t82.m56035c("TrackEncryptionBox", sb6.toString());
                    break;
            }
        }
        this.f60186c = new C9218m7(i13, bArr, i11, i12);
    }
}
