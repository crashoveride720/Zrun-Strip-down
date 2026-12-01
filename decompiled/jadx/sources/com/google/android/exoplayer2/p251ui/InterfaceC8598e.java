package com.google.android.exoplayer2.p251ui;

/* JADX INFO: renamed from: com.google.android.exoplayer2.ui.e */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8598e {

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.e$a */
    public interface a {
        /* JADX INFO: renamed from: p */
        void mo45507p(InterfaceC8598e interfaceC8598e, long j10);

        /* JADX INFO: renamed from: q */
        void mo45508q(InterfaceC8598e interfaceC8598e, long j10, boolean z10);

        /* JADX INFO: renamed from: r */
        void mo45509r(InterfaceC8598e interfaceC8598e, long j10);
    }

    /* JADX INFO: renamed from: a */
    void mo45385a(a aVar);

    /* JADX INFO: renamed from: b */
    void mo45386b(long[] jArr, boolean[] zArr, int i10);

    long getPreferredUpdateDelay();

    void setBufferedPosition(long j10);

    void setDuration(long j10);

    void setEnabled(boolean z10);

    void setPosition(long j10);
}
