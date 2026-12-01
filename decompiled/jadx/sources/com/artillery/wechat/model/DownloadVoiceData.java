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
public final class DownloadVoiceData {
    public static final Companion Companion = new Companion(null);
    private final DownloadVoiceDataDetail data;

    public /* synthetic */ DownloadVoiceData(int i10, DownloadVoiceDataDetail downloadVoiceDataDetail, C16340s2 c16340s2) {
        if (1 != (i10 & 1)) {
            C16265d2.m82246a(i10, 1, DownloadVoiceData$$serializer.INSTANCE.getDescriptor());
        }
        this.data = downloadVoiceDataDetail;
    }

    public static /* synthetic */ DownloadVoiceData copy$default(DownloadVoiceData downloadVoiceData, DownloadVoiceDataDetail downloadVoiceDataDetail, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            downloadVoiceDataDetail = downloadVoiceData.data;
        }
        return downloadVoiceData.copy(downloadVoiceDataDetail);
    }

    public final DownloadVoiceDataDetail component1() {
        return this.data;
    }

    public final DownloadVoiceData copy(DownloadVoiceDataDetail downloadVoiceDataDetail) {
        return new DownloadVoiceData(downloadVoiceDataDetail);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DownloadVoiceData) && C15526s.m79938b(this.data, ((DownloadVoiceData) obj).data);
    }

    public final DownloadVoiceDataDetail getData() {
        return this.data;
    }

    public int hashCode() {
        DownloadVoiceDataDetail downloadVoiceDataDetail = this.data;
        if (downloadVoiceDataDetail == null) {
            return 0;
        }
        return downloadVoiceDataDetail.hashCode();
    }

    public String toString() {
        return "DownloadVoiceData(data=" + this.data + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<DownloadVoiceData> serializer() {
            return DownloadVoiceData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public DownloadVoiceData(DownloadVoiceDataDetail downloadVoiceDataDetail) {
        this.data = downloadVoiceDataDetail;
    }
}
