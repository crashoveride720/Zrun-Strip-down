package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.util.Log;
import com.google.android.play.core.hsdp.service.C10550d;
import com.google.android.play.core.hsdp.service.C10555i;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;
import p372hg.AbstractBinderC14328g;

/* JADX INFO: renamed from: com.google.android.play.core.hsdp.service.c */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC10549c extends AbstractBinderC14328g {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10550d f63988b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC10549c(C10550d c10550d) {
        super(c10550d, null);
        Objects.requireNonNull(c10550d);
        this.f63988b = c10550d;
    }

    @Override // p372hg.AbstractBinderC14328g
    /* JADX INFO: renamed from: J */
    public final void mo61597J(final String str) {
        Runnable runnable = new Runnable() { // from class: hg.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f78971a.f63988b.f63991c.remove(str);
            }
        };
        C10550d c10550d = this.f63988b;
        c10550d.m61618m().post(new Runnable() { // from class: hg.v0
            @Override // java.lang.Runnable
            public final void run() {
                C10550d.m61607i(this.f79035a, str, i, runnable);
            }
        });
    }

    @Override // p372hg.AbstractBinderC14328g
    /* JADX INFO: renamed from: X */
    public final void mo61598X(final String str) {
        Runnable runnable = new Runnable() { // from class: hg.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f78975a.f63988b.f63991c.remove(str);
            }
        };
        C10550d c10550d = this.f63988b;
        c10550d.m61618m().post(new Runnable() { // from class: hg.v0
            @Override // java.lang.Runnable
            public final void run() {
                C10550d.m61607i(this.f79035a, str, i, runnable);
            }
        });
    }

    @Override // p372hg.AbstractBinderC14328g
    /* JADX INFO: renamed from: n1 */
    public final void mo61599n1(String str) {
        C10550d c10550d = this.f63988b;
        c10550d.m61618m().post(new Runnable() { // from class: hg.v0
            @Override // java.lang.Runnable
            public final void run() {
                C10550d.m61607i(this.f79035a, str, i, runnable);
            }
        });
    }

    @Override // p372hg.AbstractBinderC14328g
    /* JADX INFO: renamed from: s */
    public final void mo61600s(String str) {
        C10550d c10550d = this.f63988b;
        c10550d.m61618m().post(new Runnable() { // from class: hg.v0
            @Override // java.lang.Runnable
            public final void run() {
                C10550d.m61607i(this.f79035a, str, i, runnable);
            }
        });
    }

    @Override // p372hg.AbstractBinderC14328g
    /* JADX INFO: renamed from: z0 */
    public final void mo61601z0(final String str, final int i10, final String str2) {
        Runnable runnable = new Runnable() { // from class: hg.d
            @Override // java.lang.Runnable
            public final void run() {
                ConcurrentMap concurrentMap = this.f78966a.f63988b.f63991c;
                String str3 = str;
                C10555i c10555i = (C10555i) concurrentMap.remove(str3);
                if (c10555i == null) {
                    Log.w("HsdpClientImpl", "No active overlay for target package: " + str3 + ". Cannot report error.");
                    return;
                }
                String str4 = str2;
                int i11 = i10;
                Bundle bundle = new Bundle();
                bundle.putString("targetPackage", str3);
                bundle.putInt("errorCode", i11);
                bundle.putString("errorMessage", str4);
                c10555i.m61625a().mo61587E(bundle);
            }
        };
        C10550d c10550d = this.f63988b;
        c10550d.m61618m().post(new Runnable() { // from class: hg.v0
            @Override // java.lang.Runnable
            public final void run() {
                C10550d.m61607i(this.f79035a, str, i, runnable);
            }
        });
    }
}
