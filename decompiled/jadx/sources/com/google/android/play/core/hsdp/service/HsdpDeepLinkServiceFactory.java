package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.Keep;
import bf.C1598j;
import bf.InterfaceC1595g;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkServiceFactory;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public final class HsdpDeepLinkServiceFactory {
    private static final String HPOA_SERVICE_CLASS_NAME = "com.google.android.finsky.inlinedetails.hpoa.service.HpoaService";
    private static final String HPOA_SERVICE_CLASS_NAME_FOR_TESTING = "com.google.android.play.core.hsdp.testapp.FakeHpoaService";
    private static final String HSDP_SERVICE_CLASS_NAME = "com.google.android.finsky.inlinedetails.hsdp.service.HsdpService";

    private HsdpDeepLinkServiceFactory() {
    }

    @Keep
    public static InterfaceC10547a create(Context context) {
        return createInternal(context, false, true);
    }

    private static Intent createHpoaServiceIntent(Context context, boolean z10) {
        return z10 ? new Intent().setClassName(context.getPackageName(), HPOA_SERVICE_CLASS_NAME_FOR_TESTING) : new Intent().setClassName("com.android.vending", HPOA_SERVICE_CLASS_NAME);
    }

    public static Intent createHsdpServiceIntent() {
        return new Intent().setClassName("com.android.vending", HSDP_SERVICE_CLASS_NAME);
    }

    private static InterfaceC10547a createInternal(final Context context, boolean z10, boolean z11) {
        if (!z11 && !(context instanceof Activity)) {
            C16412h0.m82600a("Context must be an Activity when using activity-based HSDP.");
            return null;
        }
        if (!z10 || (context instanceof Activity)) {
            final boolean z12 = ActivityManager.isRunningInTestHarness() || (Build.VERSION.SDK_INT >= 29 && ActivityManager.isRunningInUserTestHarness());
            return new C10554h(context, C1598j.m8289a(new InterfaceC1595g() { // from class: hg.j
                @Override // bf.InterfaceC1595g
                /* JADX INFO: renamed from: k */
                public final Object mo8288k() {
                    return HsdpDeepLinkServiceFactory.lambda$createInternal$0(context, z12);
                }
            }), C1598j.m8289a(new InterfaceC1595g() { // from class: hg.k
                @Override // bf.InterfaceC1595g
                /* JADX INFO: renamed from: k */
                public final Object mo8288k() {
                    return C14353s0.m75119a(HsdpDeepLinkServiceFactory.createHsdpServiceIntent(), context);
                }
            }), z12, z11, z10);
        }
        C16412h0.m82600a("Context must be an Activity when enabling loading panel.");
        return null;
    }

    public static /* synthetic */ InterfaceC10557k lambda$createInternal$0(Context context, boolean z10) {
        return new C10559m(createHpoaServiceIntent(context, z10), (Activity) context);
    }

    @Keep
    public static InterfaceC10547a create(Activity activity, boolean z10) {
        return create(activity, z10, false);
    }

    @Keep
    public static InterfaceC10547a create(Activity activity, boolean z10, boolean z11) {
        return createInternal(activity, z10, z11);
    }

    @Keep
    public static InterfaceC10547a create(Activity activity) {
        return create(activity, false);
    }
}
