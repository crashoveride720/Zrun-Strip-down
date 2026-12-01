package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.os.Bundle;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.play.core.hsdp.service.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C10551e extends C10553g {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Activity f63993b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f63994c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f63995d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Map f63996e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10551e(C10554h c10554h, InterfaceC10547a.a aVar, Activity activity, String str, String str2, Map map) {
        super(aVar);
        this.f63993b = activity;
        this.f63994c = str;
        this.f63995d = str2;
        this.f63996e = map;
        Objects.requireNonNull(c10554h);
    }

    @Override // com.google.android.play.core.hsdp.service.C10553g, com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: E */
    public final void mo61587E(Bundle bundle) {
        final Activity activity = this.f63993b;
        final String str = this.f63994c;
        final String str2 = this.f63995d;
        final Map map = this.f63996e;
        activity.runOnUiThread(new Runnable() { // from class: hg.m
            @Override // java.lang.Runnable
            public final void run() {
                activity.startActivityForResult(C14351r0.m75116a(str, str2, map), 0);
            }
        });
        super.mo61587E(bundle);
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: a */
    public final void mo61588a() {
        throw new UnsupportedOperationException("HSDP Activity should not be started in service based HSDP.");
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: b */
    public final void mo61589b() {
        throw new UnsupportedOperationException("HPOA service should not be called in service based HSDP.");
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: c */
    public final void mo61590c() {
        throw new UnsupportedOperationException("HPOA service should not be called in service based HSDP.");
    }
}
