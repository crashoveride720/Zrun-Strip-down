package com.google.android.exoplayer2.drm;

import android.media.MediaDrmException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p701wb.InterfaceC19687b;

/* JADX INFO: renamed from: com.google.android.exoplayer2.drm.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C8542h implements InterfaceC8544j {
    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: a */
    public Map<String, String> mo45187a(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: b */
    public InterfaceC8544j.d mo45188b() {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: c */
    public byte[] mo45189c() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: d */
    public void mo45190d(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: e */
    public void mo45191e(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: f */
    public int mo45192f() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: g */
    public InterfaceC19687b mo45193g(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: h */
    public boolean mo45194h(byte[] bArr, String str) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: i */
    public void mo45195i(byte[] bArr) {
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: j */
    public byte[] mo45196j(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: k */
    public InterfaceC8544j.a mo45197k(byte[] bArr, List<DrmInitData.SchemeData> list, int i10, HashMap<String, String> map) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    /* JADX INFO: renamed from: l */
    public void mo45198l(InterfaceC8544j.b bVar) {
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8544j
    public void release() {
    }
}
