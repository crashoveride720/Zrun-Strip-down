package com.google.android.gms.internal.ads;

import java.util.Objects;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ud */
/* JADX INFO: loaded from: classes4.dex */
public final class C9523ud implements InterfaceC9709zd {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.InterfaceC9709zd
    /* JADX INFO: renamed from: a */
    public final int mo56525a(lv5 lv5Var) {
        String str = lv5Var.f52281p;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        return 2;
                    }
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        return 2;
                    }
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        return 2;
                    }
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        return 1;
                    }
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        return 2;
                    }
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        return 1;
                    }
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        return 2;
                    }
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        return 1;
                    }
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        return 1;
                    }
                    break;
            }
        }
        C16412h0.m82600a("Unsupported MIME type: ".concat(String.valueOf(str)));
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9709zd
    /* JADX INFO: renamed from: b */
    public final boolean mo56526b(lv5 lv5Var) {
        String str = lv5Var.f52281p;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.InterfaceC9709zd
    /* JADX INFO: renamed from: c */
    public final InterfaceC8817be mo56527c(lv5 lv5Var) {
        String str = lv5Var.f52281p;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        return new C9263ne(lv5Var.f52284s);
                    }
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        return new C9338pe();
                    }
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        return new C9189lf();
                    }
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        return new C9562vf();
                    }
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        return new C9041hf(lv5Var.f52284s);
                    }
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        return new C9412re(lv5Var.f52284s);
                    }
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        return new C9151kf(lv5Var.f52284s);
                    }
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        return new C9599we();
                    }
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        return new C8854cf();
                    }
                    break;
            }
        }
        C16412h0.m82600a("Unsupported MIME type: ".concat(String.valueOf(str)));
        return null;
    }
}
