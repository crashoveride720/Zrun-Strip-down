package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.os.Bundle;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.play.core.hsdp.service.f */
/* JADX INFO: loaded from: classes4.dex */
public final class C10552f extends C10553g {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Activity f63997b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f63998c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f63999d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Map f64000e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C10554h f64001f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10552f(C10554h c10554h, InterfaceC10547a.a aVar, Activity activity, String str, String str2, Map map) {
        super(aVar);
        this.f63997b = activity;
        this.f63998c = str;
        this.f63999d = str2;
        this.f64000e = map;
        Objects.requireNonNull(c10554h);
        this.f64001f = c10554h;
    }

    @Override // com.google.android.play.core.hsdp.service.C10553g, com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: E */
    public final void mo61587E(Bundle bundle) {
        final Activity activity = this.f63997b;
        final String str = this.f63998c;
        final String str2 = this.f63999d;
        final Map map = this.f64000e;
        activity.runOnUiThread(new Runnable() { // from class: hg.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f79008a.f64001f.m61623d();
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

    @Override // com.google.android.play.core.hsdp.service.C10553g, com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: j0 */
    public final void mo61591j0(Bundle bundle) {
        this.f63997b.runOnUiThread(new Runnable() { // from class: hg.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f79018a.f64001f.m61623d();
            }
        });
        super.mo61591j0(bundle);
    }

    @Override // com.google.android.play.core.hsdp.service.C10553g, com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: t0 */
    public final void mo61592t0(Bundle bundle) {
        this.f63997b.runOnUiThread(new Runnable() { // from class: hg.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f79015a.f64001f.m61623d();
            }
        });
        super.mo61592t0(bundle);
    }
}
