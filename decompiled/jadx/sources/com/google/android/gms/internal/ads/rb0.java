package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;
import p680vd.InterfaceC19326a;
import p756yd.InterfaceC20623b;

/* JADX INFO: loaded from: classes4.dex */
public final class rb0 implements InterfaceC20623b {

    /* JADX INFO: renamed from: a */
    public boolean f55516a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f55517b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC19326a f55518c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Map f55519d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Map f55520e;

    public rb0(tb0 tb0Var, boolean z10, InterfaceC19326a interfaceC19326a, Map map, Map map2) {
        this.f55517b = z10;
        this.f55518c = interfaceC19326a;
        this.f55519d = map;
        this.f55520e = map2;
        Objects.requireNonNull(tb0Var);
        this.f55516a = false;
    }

    @Override // p756yd.InterfaceC20623b
    /* JADX INFO: renamed from: X */
    public final void mo54205X(boolean z10) {
        if (this.f55516a) {
            return;
        }
        if (z10 && this.f55517b) {
            ((gn1) this.f55518c).mo47612E();
        }
        this.f55516a = true;
        Map map = this.f55519d;
        map.put((String) this.f55520e.get("event_id"), Boolean.valueOf(z10));
        ((sd0) this.f55518c).mo54430i("openIntentAsync", map);
    }

    @Override // p756yd.InterfaceC20623b
    /* JADX INFO: renamed from: b */
    public final void mo54206b(int i10) {
    }
}
