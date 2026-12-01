package com.google.android.gms.ads.internal.client;

import ae.C0186f;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.p055ar.constants.HttpConstants;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p515od.C16756i;
import p515od.C16772y;
import p680vd.C19466x;
import p680vd.C19471x4;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new C19471x4();
    public final String zza;
    public final int zzb;
    public final int zzc;
    public final boolean zzd;
    public final int zze;
    public final int zzf;
    public final zzr[] zzg;
    public final boolean zzh;
    public final boolean zzi;
    public boolean zzj;
    public boolean zzk;
    public boolean zzl;
    public boolean zzm;
    public boolean zzn;
    public boolean zzo;
    public boolean zzp;

    /* JADX WARN: Code duplicated, block: B:37:0x00f0  */
    public zzr(Context context, C16756i[] c16756iArr) {
        int iM83888a;
        int i10;
        String string;
        int dimensionPixelSize;
        C16756i c16756i = c16756iArr[0];
        this.zzd = false;
        boolean zM83892e = c16756i.m83892e();
        this.zzi = zM83892e;
        this.zzm = C16772y.m83956f(c16756i);
        this.zzn = C16772y.m83957g(c16756i);
        this.zzo = C16772y.m83954d(c16756i);
        this.zzp = C16772y.m83959i(c16756i);
        if (zM83892e) {
            C16756i c16756i2 = C16756i.f87008j;
            this.zze = c16756i2.m83890c();
            iM83888a = c16756i2.m83888a();
            this.zzb = iM83888a;
        } else if (this.zzn) {
            this.zze = c16756i.m83890c();
            iM83888a = C16772y.m83958h(c16756i);
            this.zzb = iM83888a;
        } else if (this.zzo) {
            this.zze = c16756i.m83890c();
            iM83888a = C16772y.m83955e(c16756i);
            this.zzb = iM83888a;
        } else {
            this.zze = c16756i.m83890c();
            iM83888a = c16756i.m83888a();
            this.zzb = iM83888a;
        }
        boolean z10 = this.zze == -1;
        boolean z11 = iM83888a == -2;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (z10) {
            C19466x.m93622a();
            if (context.getResources().getConfiguration().orientation != 2) {
                dimensionPixelSize = displayMetrics.widthPixels;
                this.zzf = dimensionPixelSize;
            } else {
                DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                if (((int) (displayMetrics2.heightPixels / displayMetrics2.density)) < 600) {
                    C19466x.m93622a();
                    DisplayMetrics displayMetrics3 = context.getResources().getDisplayMetrics();
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    if (windowManager != null) {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        defaultDisplay.getRealMetrics(displayMetrics3);
                        int i11 = displayMetrics3.heightPixels;
                        int i12 = displayMetrics3.widthPixels;
                        defaultDisplay.getMetrics(displayMetrics3);
                        int i13 = displayMetrics3.heightPixels;
                        int i14 = displayMetrics3.widthPixels;
                        if (i13 == i11 && i14 == i12) {
                            int i15 = displayMetrics.widthPixels;
                            C19466x.m93622a();
                            int identifier = context.getResources().getIdentifier("navigation_bar_width", "dimen", HttpConstants.OS_TYPE_VALUE);
                            dimensionPixelSize = i15 - (identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
                            this.zzf = dimensionPixelSize;
                        } else {
                            dimensionPixelSize = displayMetrics.widthPixels;
                            this.zzf = dimensionPixelSize;
                        }
                    } else {
                        dimensionPixelSize = displayMetrics.widthPixels;
                        this.zzf = dimensionPixelSize;
                    }
                } else {
                    dimensionPixelSize = displayMetrics.widthPixels;
                    this.zzf = dimensionPixelSize;
                }
            }
            double d10 = dimensionPixelSize / displayMetrics.density;
            i10 = (int) d10;
            if (d10 - ((double) i10) >= 0.01d) {
                i10++;
            }
        } else {
            i10 = this.zze;
            C19466x.m93622a();
            this.zzf = C0186f.m846A(displayMetrics, this.zze);
        }
        int iZze = z11 ? zze(displayMetrics) : this.zzb;
        C19466x.m93622a();
        this.zzc = C0186f.m846A(displayMetrics, iZze);
        if (z10 || z11) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 1 + String.valueOf(iZze).length() + 3);
            sb2.append(i10);
            sb2.append("x");
            sb2.append(iZze);
            sb2.append("_as");
            this.zza = sb2.toString();
        } else {
            if (this.zzn || this.zzo) {
                int i16 = this.zze;
                int i17 = this.zzb;
                StringBuilder sb3 = new StringBuilder(String.valueOf(i16).length() + 1 + String.valueOf(i17).length() + 3);
                sb3.append(i16);
                sb3.append("x");
                sb3.append(i17);
                sb3.append("_as");
                string = sb3.toString();
            } else if (zM83892e) {
                string = "320x50_mb";
            } else {
                this.zza = c16756i.toString();
            }
            this.zza = string;
        }
        int length = c16756iArr.length;
        if (length > 1) {
            this.zzg = new zzr[length];
            for (int i18 = 0; i18 < c16756iArr.length; i18++) {
                this.zzg[i18] = new zzr(context, c16756iArr[i18]);
            }
        } else {
            this.zzg = null;
        }
        this.zzh = false;
        this.zzj = false;
    }

    public static int zza(DisplayMetrics displayMetrics) {
        return (int) (zze(displayMetrics) * displayMetrics.density);
    }

    public static zzr zzb() {
        return new zzr("320x50_mb", 0, 0, false, 0, 0, null, true, false, false, false, false, false, false, false, false);
    }

    public static zzr zzc() {
        return new zzr("reward_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false, false);
    }

    public static zzr zzd() {
        return new zzr("interstitial_mb", 0, 0, false, 0, 0, null, false, false, false, false, true, false, false, false, false);
    }

    private static int zze(DisplayMetrics displayMetrics) {
        int i10 = (int) (displayMetrics.heightPixels / displayMetrics.density);
        if (i10 <= 400) {
            return 32;
        }
        return i10 <= 720 ? 50 : 90;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85402y(parcel, 2, str, false);
        C17456b.m85393p(parcel, 3, this.zzb);
        C17456b.m85393p(parcel, 4, this.zzc);
        C17456b.m85384g(parcel, 5, this.zzd);
        C17456b.m85393p(parcel, 6, this.zze);
        C17456b.m85393p(parcel, 7, this.zzf);
        C17456b.m85372B(parcel, 8, this.zzg, i10, false);
        C17456b.m85384g(parcel, 9, this.zzh);
        C17456b.m85384g(parcel, 10, this.zzi);
        C17456b.m85384g(parcel, 11, this.zzj);
        C17456b.m85384g(parcel, 12, this.zzk);
        C17456b.m85384g(parcel, 13, this.zzl);
        C17456b.m85384g(parcel, 14, this.zzm);
        C17456b.m85384g(parcel, 15, this.zzn);
        C17456b.m85384g(parcel, 16, this.zzo);
        C17456b.m85384g(parcel, 17, this.zzp);
        C17456b.m85379b(parcel, iM85378a);
    }

    public zzr(Context context, C16756i c16756i) {
        this(context, new C16756i[]{c16756i});
    }

    public zzr() {
        this("interstitial_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false, false);
    }

    public zzr(String str, int i10, int i11, boolean z10, int i12, int i13, zzr[] zzrVarArr, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19) {
        this.zza = str;
        this.zzb = i10;
        this.zzc = i11;
        this.zzd = z10;
        this.zze = i12;
        this.zzf = i13;
        this.zzg = zzrVarArr;
        this.zzh = z11;
        this.zzi = z12;
        this.zzj = z13;
        this.zzk = z14;
        this.zzl = z15;
        this.zzm = z16;
        this.zzn = z17;
        this.zzo = z18;
        this.zzp = z19;
    }
}
