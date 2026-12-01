package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import mp.C16265d2;
import mp.C16340s2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class DownloadVoiceResponse {
    public static final Companion Companion = new Companion(null);
    private final DownloadVoiceData Data;

    public /* synthetic */ DownloadVoiceResponse(int i10, DownloadVoiceData downloadVoiceData, C16340s2 c16340s2) {
        if (1 != (i10 & 1)) {
            C16265d2.m82246a(i10, 1, DownloadVoiceResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.Data = downloadVoiceData;
    }

    public static /* synthetic */ DownloadVoiceResponse copy$default(DownloadVoiceResponse downloadVoiceResponse, DownloadVoiceData downloadVoiceData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            downloadVoiceData = downloadVoiceResponse.Data;
        }
        return downloadVoiceResponse.copy(downloadVoiceData);
    }

    public final DownloadVoiceData component1() {
        return this.Data;
    }

    public final DownloadVoiceResponse copy(DownloadVoiceData downloadVoiceData) {
        return new DownloadVoiceResponse(downloadVoiceData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DownloadVoiceResponse) && C15526s.m79938b(this.Data, ((DownloadVoiceResponse) obj).Data);
    }

    public final DownloadVoiceData getData() {
        return this.Data;
    }

    public int hashCode() {
        DownloadVoiceData downloadVoiceData = this.Data;
        if (downloadVoiceData == null) {
            return 0;
        }
        return downloadVoiceData.hashCode();
    }

    public String toString() {
        return "DownloadVoiceResponse(Data=" + this.Data + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<DownloadVoiceResponse> serializer() {
            return DownloadVoiceResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public DownloadVoiceResponse(DownloadVoiceData downloadVoiceData) {
        this.Data = downloadVoiceData;
    }
}
