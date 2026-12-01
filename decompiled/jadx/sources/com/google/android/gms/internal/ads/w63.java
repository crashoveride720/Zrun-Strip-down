package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;
import p680vd.C19327a0;
import p781zd.C21134a0;

/* JADX INFO: loaded from: classes4.dex */
public final class w63 {
    /* JADX INFO: renamed from: a */
    public static zze m57258a(Throwable th2) {
        if (th2 instanceof if2) {
            if2 if2Var = (if2) th2;
            return m57260c(if2Var.m49651a(), if2Var.m50707b());
        }
        if (th2 instanceof g72) {
            return th2.getMessage() == null ? m57261d(((g72) th2).m49651a(), null, null) : m57261d(((g72) th2).m49651a(), th2.getMessage(), null);
        }
        if (!(th2 instanceof C21134a0)) {
            return m57261d(1, null, null);
        }
        C21134a0 c21134a0 = (C21134a0) th2;
        return new zze(c21134a0.m98775a(), y64.m58145a(c21134a0.getMessage()), "com.google.android.gms.ads", null, null);
    }

    /* JADX INFO: renamed from: b */
    public static zze m57259b(Throwable th2, jf2 jf2Var) {
        zze zzeVar;
        zze zzeVarM57258a = m57258a(th2);
        int i10 = zzeVarM57258a.zza;
        if ((i10 == 3 || i10 == 0) && (zzeVar = zzeVarM57258a.zzd) != null && !zzeVar.zzc.equals("com.google.android.gms.ads")) {
            zzeVarM57258a.zzd = null;
        }
        if (jf2Var != null) {
            zzeVarM57258a.zze = jf2Var.m51312f();
        }
        return zzeVarM57258a;
    }

    /* JADX INFO: renamed from: c */
    public static zze m57260c(int i10, zze zzeVar) {
        if (i10 == 0) {
            throw null;
        }
        if (i10 == 8) {
            if (((Integer) C19327a0.m93451c().m58502d(b40.f43598O9)).intValue() > 0) {
                return zzeVar;
            }
            i10 = 8;
        }
        return m57261d(i10, null, zzeVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:55:0x00a5  */
    /* JADX INFO: renamed from: d */
    public static zze m57261d(int i10, String str, zze zzeVar) {
        String str2;
        int i11 = i10 - 1;
        if (str == null) {
            if (i10 == 0) {
                throw null;
            }
            str = "No fill.";
            switch (i11) {
                case 1:
                    str = "Invalid request.";
                    break;
                case 2:
                    break;
                case 3:
                    str = "App ID missing.";
                    break;
                case 4:
                    str = "Network error.";
                    break;
                case 5:
                    str = "Invalid request: Invalid ad unit ID.";
                    break;
                case 6:
                    str = "Invalid request: Invalid ad size.";
                    break;
                case 7:
                    str = "A mediation adapter failed to show the ad.";
                    break;
                case 8:
                    str = "The ad is not ready.";
                    break;
                case 9:
                    str = "The ad has already been shown.";
                    break;
                case 10:
                    str = "The ad can not be shown when app is not in foreground.";
                    break;
                case 11:
                default:
                    str = "Internal error.";
                    break;
                case 12:
                    if (((Integer) C19327a0.m93451c().m58502d(b40.f43649R9)).intValue() <= 0) {
                        str = "The mediation adapter did not return an ad.";
                    }
                    break;
                case 13:
                    str = "Mismatch request IDs.";
                    break;
                case 14:
                    str = "Invalid ad string.";
                    break;
                case 15:
                    str = "Ad inspector had an internal error.";
                    break;
                case 16:
                    str = "Ad inspector failed to load.";
                    break;
                case 17:
                    str = "Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.";
                    break;
                case 18:
                    str = "Ad inspector cannot be opened because it is already open.";
                    break;
            }
        }
        String str3 = str;
        if (i10 == 0) {
            throw null;
        }
        int i12 = 0;
        int i13 = 2;
        switch (i11) {
            case 0:
            case 11:
            case 15:
                i13 = i12;
                return new zze(i13, str3, "com.google.android.gms.ads", zzeVar, null);
            case 1:
            case 5:
            case 6:
            case 9:
            case 16:
                i13 = 1;
                return new zze(i13, str3, "com.google.android.gms.ads", zzeVar, null);
            case 2:
            case 10:
            case 18:
                i13 = 3;
                return new zze(i13, str3, "com.google.android.gms.ads", zzeVar, null);
            case 3:
                i12 = 8;
                i13 = i12;
                return new zze(i13, str3, "com.google.android.gms.ads", zzeVar, null);
            case 4:
            case 8:
            case 17:
                return new zze(i13, str3, "com.google.android.gms.ads", zzeVar, null);
            case 7:
                i12 = 4;
                i13 = i12;
                return new zze(i13, str3, "com.google.android.gms.ads", zzeVar, null);
            case 12:
                if (((Integer) C19327a0.m93451c().m58502d(b40.f43649R9)).intValue() <= 0) {
                    i12 = 9;
                    i13 = i12;
                } else {
                    i13 = 3;
                }
                return new zze(i13, str3, "com.google.android.gms.ads", zzeVar, null);
            case 13:
                i12 = 10;
                i13 = i12;
                return new zze(i13, str3, "com.google.android.gms.ads", zzeVar, null);
            case 14:
                i12 = 11;
                i13 = i12;
                return new zze(i13, str3, "com.google.android.gms.ads", zzeVar, null);
            default:
                switch (i10) {
                    case 1:
                        str2 = "INTERNAL_ERROR";
                        break;
                    case 2:
                        str2 = "INVALID_REQUEST";
                        break;
                    case 3:
                        str2 = "NO_FILL";
                        break;
                    case 4:
                        str2 = "APP_ID_MISSING";
                        break;
                    case 5:
                        str2 = "NETWORK_ERROR";
                        break;
                    case 6:
                        str2 = "INVALID_AD_UNIT_ID";
                        break;
                    case 7:
                        str2 = "INVALID_AD_SIZE";
                        break;
                    case 8:
                        str2 = "MEDIATION_SHOW_ERROR";
                        break;
                    case 9:
                        str2 = "NOT_READY";
                        break;
                    case 10:
                        str2 = "AD_REUSED";
                        break;
                    case 11:
                        str2 = "APP_NOT_FOREGROUND";
                        break;
                    case 12:
                        str2 = "INTERNAL_SHOW_ERROR";
                        break;
                    case 13:
                        str2 = "MEDIATION_NO_FILL";
                        break;
                    case 14:
                        str2 = "REQUEST_ID_MISMATCH";
                        break;
                    case 15:
                        str2 = "INVALID_AD_STRING";
                        break;
                    case 16:
                        str2 = "AD_INSPECTOR_INTERNAL_ERROR";
                        break;
                    case 17:
                        str2 = "AD_INSPECTOR_FAILED_TO_LOAD";
                        break;
                    case 18:
                        str2 = "AD_INSPECTOR_NOT_IN_TEST_MODE";
                        break;
                    default:
                        str2 = "AD_INSPECTOR_ALREADY_OPEN";
                        break;
                }
                throw new AssertionError("Unknown SdkError: ".concat(str2));
        }
    }
}
