package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class tc2 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f56949a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ uc2 f56950b;

    public tc2(uc2 uc2Var, boolean z10) {
        this.f56949a = z10;
        Objects.requireNonNull(uc2Var);
        this.f56950b = uc2Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        int i10 = C21183m1.f102850b;
        C0195o.m904c("Failed to get signals bundle");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x0087  */
    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        List listUnmodifiableList;
        List listAsList;
        final ArrayList arrayList;
        Iterator it;
        g20 g20Var;
        uc2 uc2Var = this.f56950b;
        Bundle bundle = (Bundle) obj;
        if (uc2Var.m56925a()) {
            return;
        }
        Object obj2 = bundle.get("ad_types");
        if (!(obj2 instanceof List)) {
            if (obj2 instanceof String[]) {
                listAsList = Arrays.asList((String[]) obj2);
            } else {
                listUnmodifiableList = Collections.EMPTY_LIST;
            }
            arrayList = new ArrayList();
            it = listUnmodifiableList.iterator();
            while (it.hasNext()) {
                switch ((String) it.next()) {
                    case "banner":
                        g20Var = g20.BANNER;
                        break;
                    case "native":
                        g20Var = g20.NATIVE_APP_INSTALL;
                        break;
                    case "rewarded":
                        g20Var = g20.REWARD_BASED_VIDEO_AD;
                        break;
                    case "interstitial":
                        g20Var = g20.INTERSTITIAL;
                        break;
                    default:
                        g20Var = g20.AD_FORMAT_TYPE_UNSPECIFIED;
                        break;
                }
                arrayList.add(g20Var);
            }
            final l00 l00VarM56513f = uc2.m56513f(bundle);
            final f00 f00VarM56516c = uc2Var.m56516c(bundle);
            final boolean z10 = this.f56949a;
            uc2Var.f58409b.m50668a(new h93() { // from class: com.google.android.gms.internal.ads.sc2
                @Override // com.google.android.gms.internal.ads.h93
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Object mo48183a(Object obj3) {
                    uc2 uc2Var2 = this.f56371a.f56950b;
                    SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj3;
                    if (uc2Var2.m56925a()) {
                        return null;
                    }
                    l00 l00Var = l00VarM56513f;
                    f00 f00Var = f00VarM56516c;
                    ArrayList arrayList2 = arrayList;
                    boolean z11 = z10;
                    byte[] bArrM56517d = uc2Var2.m56517d(z11, arrayList2, f00Var, l00Var);
                    xc2.m57809f(sQLiteDatabase, z11, true);
                    xc2.m57808e(sQLiteDatabase, uc2Var2.m56518e().m52768b(), bArrM56517d);
                    return null;
                }
            });
        }
        listAsList = (List) obj2;
        ArrayList arrayList2 = new ArrayList(listAsList.size());
        for (Object obj3 : listAsList) {
            if (obj3 instanceof String) {
                arrayList2.add((String) obj3);
            }
        }
        listUnmodifiableList = Collections.unmodifiableList(arrayList2);
        arrayList = new ArrayList();
        it = listUnmodifiableList.iterator();
        while (it.hasNext()) {
            switch ((String) it.next()) {
                case -1396342996:
                    if (!r2.equals("banner")) {
                        g20Var = g20.BANNER;
                    } else {
                        g20Var = g20.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                case -1052618729:
                    if (!r2.equals("native")) {
                        g20Var = g20.NATIVE_APP_INSTALL;
                    } else {
                        g20Var = g20.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                case -239580146:
                    if (!r2.equals("rewarded")) {
                        g20Var = g20.REWARD_BASED_VIDEO_AD;
                    } else {
                        g20Var = g20.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                case 604727084:
                    if (!r2.equals("interstitial")) {
                        g20Var = g20.INTERSTITIAL;
                    } else {
                        g20Var = g20.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                default:
                    g20Var = g20.AD_FORMAT_TYPE_UNSPECIFIED;
                    break;
            }
            arrayList.add(g20Var);
        }
        final l00 l00VarM56513f2 = uc2.m56513f(bundle);
        final f00 f00VarM56516c2 = uc2Var.m56516c(bundle);
        final boolean z11 = this.f56949a;
        uc2Var.f58409b.m50668a(new h93() { // from class: com.google.android.gms.internal.ads.sc2
            @Override // com.google.android.gms.internal.ads.h93
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object mo48183a(Object obj4) {
                uc2 uc2Var2 = this.f56371a.f56950b;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj4;
                if (uc2Var2.m56925a()) {
                    return null;
                }
                l00 l00Var = l00VarM56513f2;
                f00 f00Var = f00VarM56516c2;
                ArrayList arrayList3 = arrayList;
                boolean z12 = z11;
                byte[] bArrM56517d = uc2Var2.m56517d(z12, arrayList3, f00Var, l00Var);
                xc2.m57809f(sQLiteDatabase, z12, true);
                xc2.m57808e(sQLiteDatabase, uc2Var2.m56518e().m52768b(), bArrM56517d);
                return null;
            }
        });
    }
}
