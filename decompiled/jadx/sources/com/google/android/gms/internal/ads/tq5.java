package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class tq5 extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public final ContentResolver f57143a;

    /* JADX INFO: renamed from: b */
    public final Uri f57144b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ wq5 f57145c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq5(wq5 wq5Var, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        Objects.requireNonNull(wq5Var);
        this.f57145c = wq5Var;
        this.f57143a = contentResolver;
        this.f57144b = uri;
    }

    /* JADX INFO: renamed from: a */
    public final void m56324a() {
        this.f57143a.registerContentObserver(this.f57144b, false, this);
    }

    /* JADX INFO: renamed from: b */
    public final void m56325b() {
        this.f57143a.unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        this.f57145c.m57543i();
    }
}
