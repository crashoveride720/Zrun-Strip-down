package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import java.util.Objects;
import p006a5.AbstractC0139a;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class ze2 {

    /* JADX INFO: renamed from: a */
    public AbstractC0139a f61039a;

    /* JADX INFO: renamed from: b */
    public final Context f61040b;

    public ze2(Context context) {
        this.f61040b = context;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m58678a() {
        try {
            AbstractC0139a abstractC0139aM694a = AbstractC0139a.m694a(this.f61040b);
            this.f61039a = abstractC0139aM694a;
            return abstractC0139aM694a == null ? jf4.m51320c(new IllegalStateException("MeasurementManagerFutures is null")) : abstractC0139aM694a.mo695b();
        } catch (Exception e10) {
            return jf4.m51320c(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n m58679b(Uri uri, InputEvent inputEvent) {
        try {
            AbstractC0139a abstractC0139a = this.f61039a;
            Objects.requireNonNull(abstractC0139a);
            return abstractC0139a.mo696c(uri, inputEvent);
        } catch (Exception e10) {
            return jf4.m51320c(e10);
        }
    }
}
