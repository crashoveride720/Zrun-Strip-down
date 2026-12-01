package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: renamed from: com.google.android.play.core.hsdp.service.i */
/* JADX INFO: loaded from: classes4.dex */
public final class C10555i {

    /* JADX INFO: renamed from: a */
    public int f64011a = 1;

    /* JADX INFO: renamed from: b */
    public InterfaceC10547a.a f64012b;

    /* JADX INFO: renamed from: c */
    public final String f64013c;

    public C10555i(String str, InterfaceC10547a.a aVar) {
        this.f64013c = str;
        this.f64012b = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC10547a.a m61625a() {
        return this.f64012b;
    }

    /* JADX INFO: renamed from: b */
    public final void m61626b(InterfaceC10547a.a aVar) {
        this.f64012b = aVar;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m61627c() {
        return this.f64011a == 2;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m61628d(int i10) {
        int i11 = this.f64011a;
        if (i11 == i10) {
            Log.w("HsdpOverlay", "targetPackage: " + this.f64013c + " status was already set to " + i10);
            return false;
        }
        if (i11 == 4) {
            Log.w("HsdpOverlay", "targetPackage: " + this.f64013c + " status was destroyed so cannot be updated");
            return false;
        }
        if (Log.isLoggable("HsdpOverlay", 4)) {
            Log.i("HsdpOverlay", "targetPackage: " + this.f64013c + " status: " + this.f64011a + "->" + i10);
        }
        if (i10 == 2) {
            Bundle bundle = new Bundle();
            bundle.putString("targetPackage", this.f64013c);
            this.f64012b.mo61592t0(bundle);
        } else if (i10 == 3) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("targetPackage", this.f64013c);
            this.f64012b.mo61591j0(bundle2);
        } else if (i10 != 4) {
            Bundle bundle3 = new Bundle();
            bundle3.putString("targetPackage", this.f64013c);
            bundle3.putBoolean("dldpRedirect", true);
            this.f64012b.mo61591j0(bundle3);
        } else if (this.f64011a == 2) {
            Bundle bundle4 = new Bundle();
            bundle4.putString("targetPackage", this.f64013c);
            bundle4.putString("errorMessage", "HSDP overlay destroyed");
            this.f64012b.mo61591j0(bundle4);
        }
        this.f64011a = i10;
        return true;
    }

    public final String toString() {
        return "HsdpOverlay{'" + this.f64013c + "': " + this.f64011a + ", " + String.valueOf(this.f64012b) + "}";
    }
}
