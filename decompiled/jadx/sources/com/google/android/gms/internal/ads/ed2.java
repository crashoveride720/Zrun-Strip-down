package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import p657ud.C19070s;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class ed2 {

    /* JADX INFO: renamed from: a */
    public final C9396qz f46894a;

    /* JADX INFO: renamed from: b */
    public final Context f46895b;

    /* JADX INFO: renamed from: c */
    public final ic2 f46896c;

    /* JADX INFO: renamed from: d */
    public final VersionInfoParcel f46897d;

    public ed2(Context context, VersionInfoParcel versionInfoParcel, C9396qz c9396qz, ic2 ic2Var) {
        this.f46895b = context;
        this.f46897d = versionInfoParcel;
        this.f46894a = c9396qz;
        this.f46896c = ic2Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m48670a(final boolean z10) {
        try {
            this.f46896c.m50668a(new h93() { // from class: com.google.android.gms.internal.ads.dd2
                @Override // com.google.android.gms.internal.ads.h93
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Object mo48183a(Object obj) {
                    this.f45897a.m48671b(z10, (SQLiteDatabase) obj);
                    return null;
                }
            });
        } catch (Exception e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            int i10 = C21183m1.f102850b;
            C0195o.m904c("Error in offline signals database startup: ".concat(strValueOf));
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Void m48671b(boolean z10, SQLiteDatabase sQLiteDatabase) {
        if (z10) {
            this.f46895b.deleteDatabase("OfflineUpload.db");
        } else {
            ArrayList arrayList = new ArrayList();
            Cursor cursorQuery = sQLiteDatabase.query("offline_signal_contents", new String[]{"serialized_proto_data"}, null, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(i00.m50512J0(cursorQuery.getBlob(cursorQuery.getColumnIndexOrThrow("serialized_proto_data"))));
                } catch (ca5 e10) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m904c("Unable to deserialize proto from offline signals database:");
                    C0195o.m904c(e10.getMessage());
                }
            }
            cursorQuery.close();
            Context context = this.f46895b;
            k00 k00VarM53205f0 = n00.m53205f0();
            k00VarM53205f0.m51565A(context.getPackageName());
            k00VarM53205f0.m51566B(Build.MODEL);
            k00VarM53205f0.m51570F(xc2.m57806c(sQLiteDatabase, 0));
            k00VarM53205f0.m51569E(arrayList);
            k00VarM53205f0.m51571G(xc2.m57806c(sQLiteDatabase, 1));
            k00VarM53205f0.m51568D(xc2.m57806c(sQLiteDatabase, 3));
            k00VarM53205f0.m51572H(C19070s.m92449o().mo89628b());
            k00VarM53205f0.m51567C(xc2.m57807d(sQLiteDatabase, 2));
            final n00 n00VarM48133v = k00VarM53205f0.m48133v();
            int size = arrayList.size();
            long jM50517B0 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                i00 i00Var = (i00) arrayList.get(i11);
                if (i00Var.m50524I0() == w20.ENUM_TRUE && i00Var.m50517B0() > jM50517B0) {
                    jM50517B0 = i00Var.m50517B0();
                }
            }
            if (jM50517B0 != 0) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("value", Long.valueOf(jM50517B0));
                sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = 'last_successful_request_time'", null);
            }
            C9396qz c9396qz = this.f46894a;
            c9396qz.m54891b(new InterfaceC9359pz() { // from class: com.google.android.gms.internal.ads.bd2
                @Override // com.google.android.gms.internal.ads.InterfaceC9359pz
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46920a(y20 y20Var) {
                    y20Var.m58079G(n00VarM48133v);
                }
            });
            VersionInfoParcel versionInfoParcel = this.f46897d;
            y00 y00VarM58448k0 = z00.m58448k0();
            y00VarM58448k0.m58049A(versionInfoParcel.buddyApkVersion);
            y00VarM58448k0.m58050B(versionInfoParcel.clientJarVersion);
            y00VarM58448k0.m58051C(true == versionInfoParcel.isClientJar ? 0 : 2);
            final z00 z00VarM48133v = y00VarM58448k0.m48133v();
            c9396qz.m54891b(new InterfaceC9359pz() { // from class: com.google.android.gms.internal.ads.cd2
                @Override // com.google.android.gms.internal.ads.InterfaceC9359pz
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ void mo46920a(y20 y20Var) {
                    q20 q20VarM52203Q = y20Var.m58075C().m52203Q();
                    q20VarM52203Q.m54532B(z00VarM48133v);
                    y20Var.m58076D(q20VarM52203Q);
                }
            });
            c9396qz.m54892c(10004);
            xc2.m57805b(sQLiteDatabase);
        }
        return null;
    }
}
