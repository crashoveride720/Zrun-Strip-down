package com.google.android.gms.internal.ads;

import android.os.Environment;
import android.util.Base64;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.qz */
/* JADX INFO: loaded from: classes4.dex */
public final class C9396qz {

    /* JADX INFO: renamed from: a */
    public final C9582vz f55258a;

    /* JADX INFO: renamed from: b */
    public final y20 f55259b;

    /* JADX INFO: renamed from: c */
    public final boolean f55260c;

    public C9396qz(C9582vz c9582vz) {
        this.f55259b = z20.m58465A0();
        this.f55258a = c9582vz;
        this.f55260c = ((Boolean) C19327a0.m93451c().m58502d(b40.f44104r6)).booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public static C9396qz m54890a() {
        return new C9396qz();
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m54891b(InterfaceC9359pz interfaceC9359pz) {
        if (this.f55260c) {
            try {
                interfaceC9359pz.mo46920a(this.f55259b);
            } catch (NullPointerException e10) {
                C19070s.m92446l().m57511l(e10, "AdMobClearcutLogger.modify");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m54892c(int i10) {
        if (this.f55260c) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44122s6)).booleanValue()) {
                m54894e(i10);
            } else {
                m54893d(i10);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m54893d(int i10) {
        y20 y20Var = this.f55259b;
        y20Var.m58074B();
        y20Var.m58073A(C21148d2.m98809U());
        C9545uz c9545uz = new C9545uz(this.f55258a, y20Var.m48133v().m51687e(), null);
        int i11 = i10 - 1;
        c9545uz.m56804b(i11);
        c9545uz.m56803a();
        C21183m1.m98902k("Logging Event with event code : ".concat(String.valueOf(Integer.toString(i11, 10))));
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m54894e(int i10) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(xl3.m57895a().m58281b(externalStorageDirectory, "clearcut_events.txt")), true);
            try {
                fileOutputStream.write(m54895f(i10).getBytes());
            } catch (IOException unused) {
                C21183m1.m98902k("Could not write Clearcut to file.");
            } finally {
                try {
                    fileOutputStream.close();
                } catch (IOException unused2) {
                    C21183m1.m98902k("Could not close Clearcut output stream.");
                }
            }
        } catch (FileNotFoundException unused3) {
            C21183m1.m98902k("Could not find file for Clearcut");
        }
    }

    /* JADX INFO: renamed from: f */
    public final synchronized String m54895f(int i10) {
        y20 y20Var;
        y20Var = this.f55259b;
        return String.format("id=%s,timestamp=%s,event=%s,data=%s\n", y20Var.m58082J(), Long.valueOf(C19070s.m92449o().mo89627a()), Integer.valueOf(i10 - 1), Base64.encodeToString(y20Var.m48133v().m51687e(), 3));
    }

    public C9396qz() {
        this.f55259b = z20.m58465A0();
        this.f55260c = false;
        this.f55258a = new C9582vz();
    }
}
