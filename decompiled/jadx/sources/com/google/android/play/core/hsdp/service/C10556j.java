package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.util.Log;
import java.util.Map;
import java.util.Objects;
import p372hg.C14351r0;

/* JADX INFO: renamed from: com.google.android.play.core.hsdp.service.j */
/* JADX INFO: loaded from: classes4.dex */
public final class C10556j implements InterfaceC10547a.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f64014a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f64015b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map f64016c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ HsdpShimActivity f64017d;

    public C10556j(HsdpShimActivity hsdpShimActivity, String str, String str2, Map map) {
        this.f64014a = str;
        this.f64015b = str2;
        this.f64016c = map;
        Objects.requireNonNull(hsdpShimActivity);
        this.f64017d = hsdpShimActivity;
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: E */
    public final void mo61587E(Bundle bundle) {
        Log.e("HsdpShimActivity", "HSDP service based UI error: " + String.valueOf(bundle) + ". Finish the shim activity.");
        String str = this.f64014a;
        String str2 = this.f64015b;
        Map map = this.f64016c;
        HsdpShimActivity hsdpShimActivity = this.f64017d;
        hsdpShimActivity.startActivityForResult(C14351r0.m75116a(str, str2, map), 0);
        hsdpShimActivity.f63985a = null;
        hsdpShimActivity.f63986b = false;
        hsdpShimActivity.finish();
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: a */
    public final void mo61588a() {
        throw new UnsupportedOperationException("not supported when to call HSDP service from shim activity");
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: b */
    public final void mo61589b() {
        throw new UnsupportedOperationException("not supported when to call HSDP service from shim activity");
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: c */
    public final void mo61590c() {
        throw new UnsupportedOperationException("not supported when to call HSDP service from shim activity");
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: j0 */
    public final void mo61591j0(Bundle bundle) {
        if (Log.isLoggable("HsdpShimActivity", 4)) {
            Log.i("HsdpShimActivity", "HSDP service based UI dismissed. hasBeenShown=" + this.f64017d.f63986b);
        }
        boolean z10 = bundle.getBoolean("dldpRedirect", false);
        HsdpShimActivity hsdpShimActivity = this.f64017d;
        if (!hsdpShimActivity.f63986b && !z10) {
            Log.i("HsdpShimActivity", "Ignore dismiss before shown (likely temporary reuse cleanup)");
            return;
        }
        Log.i("HsdpShimActivity", "Finish the shim activity.");
        hsdpShimActivity.f63985a = null;
        hsdpShimActivity.finish();
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: t0 */
    public final void mo61592t0(Bundle bundle) {
        Log.i("HsdpShimActivity", "HSDP service based UI shown");
        this.f64017d.f63986b = true;
    }
}
