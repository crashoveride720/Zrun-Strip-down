package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ez2 {

    /* JADX INFO: renamed from: a */
    public final zzcch f47243a;

    /* JADX INFO: renamed from: b */
    public final int f47244b;

    public ez2(zzcch zzcchVar, int i10) {
        this.f47243a = zzcchVar;
        this.f47244b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final String m48990a() {
        return this.f47243a.zzd;
    }

    /* JADX INFO: renamed from: b */
    public final String m48991b() {
        return y64.m58145a(this.f47243a.zza.getString("ms"));
    }

    /* JADX INFO: renamed from: c */
    public final PackageInfo m48992c() {
        return this.f47243a.zzf;
    }

    /* JADX INFO: renamed from: d */
    public final List m48993d() {
        return this.f47243a.zze;
    }

    /* JADX INFO: renamed from: e */
    public final String m48994e() {
        return this.f47243a.zzh;
    }

    /* JADX INFO: renamed from: f */
    public final int m48995f() {
        return this.f47244b;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m48996g() {
        return this.f47243a.zzk;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m48997h() {
        return this.f47243a.zzl;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: i */
    public final int m48998i() {
        Bundle bundle = this.f47243a.zza.getBundle("extras");
        if (bundle != null && !bundle.isEmpty()) {
            String string = bundle.getString("query_info_type", "");
            switch (string.hashCode()) {
                case 1743582862:
                    if (string.equals("requester_type_0")) {
                        return 0;
                    }
                    break;
                case 1743582863:
                    if (string.equals("requester_type_1")) {
                        return 1;
                    }
                    break;
                case 1743582864:
                    if (string.equals("requester_type_2")) {
                        return 2;
                    }
                    break;
                case 1743582865:
                    if (string.equals("requester_type_3")) {
                        return 3;
                    }
                    break;
                case 1743582866:
                    if (string.equals("requester_type_4")) {
                        return 4;
                    }
                    break;
                case 1743582867:
                    if (string.equals("requester_type_5")) {
                        return 5;
                    }
                    break;
                case 1743582868:
                    if (string.equals("requester_type_6")) {
                        return 6;
                    }
                    break;
                case 1743582869:
                    if (string.equals("requester_type_7")) {
                        return 7;
                    }
                    break;
                case 1743582870:
                    if (string.equals("requester_type_8")) {
                        return 8;
                    }
                    break;
            }
        }
        return -1;
    }
}
