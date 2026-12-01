package com.google.android.exoplayer2.drm;

import java.util.Map;
import java.util.UUID;
import p456ld.C15678a;
import p640tb.C18795j;
import p701wb.InterfaceC19687b;

/* JADX INFO: renamed from: com.google.android.exoplayer2.drm.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C8543i implements InterfaceC8538d {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8538d.a f41851a;

    public C8543i(InterfaceC8538d.a aVar) {
        this.f41851a = (InterfaceC8538d.a) C15678a.m80393e(aVar);
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    /* JADX INFO: renamed from: a */
    public final UUID mo45083a() {
        return C18795j.f95409a;
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    /* JADX INFO: renamed from: b */
    public boolean mo45084b() {
        return false;
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    /* JADX INFO: renamed from: c */
    public InterfaceC19687b mo45085c() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    /* JADX INFO: renamed from: d */
    public Map<String, String> mo45086d() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    /* JADX INFO: renamed from: e */
    public boolean mo45087e(String str) {
        return false;
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    /* JADX INFO: renamed from: f */
    public void mo45088f(InterfaceC8539e.a aVar) {
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    /* JADX INFO: renamed from: g */
    public void mo45089g(InterfaceC8539e.a aVar) {
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    public InterfaceC8538d.a getError() {
        return this.f41851a;
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8538d
    public int getState() {
        return 1;
    }
}
