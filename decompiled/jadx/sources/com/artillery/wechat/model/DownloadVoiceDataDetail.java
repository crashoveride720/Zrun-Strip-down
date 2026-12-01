package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16265d2;
import mp.C16284h1;
import mp.C16340s2;
import mp.C16360x2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class DownloadVoiceDataDetail {
    public static final Companion Companion = new Companion(null);
    private final String buffer;
    private final Long iLen;

    public /* synthetic */ DownloadVoiceDataDetail(int i10, Long l10, String str, C16340s2 c16340s2) {
        if (3 != (i10 & 3)) {
            C16265d2.m82246a(i10, 3, DownloadVoiceDataDetail$$serializer.INSTANCE.getDescriptor());
        }
        this.iLen = l10;
        this.buffer = str;
    }

    public static /* synthetic */ DownloadVoiceDataDetail copy$default(DownloadVoiceDataDetail downloadVoiceDataDetail, Long l10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = downloadVoiceDataDetail.iLen;
        }
        if ((i10 & 2) != 0) {
            str = downloadVoiceDataDetail.buffer;
        }
        return downloadVoiceDataDetail.copy(l10, str);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(DownloadVoiceDataDetail downloadVoiceDataDetail, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        interfaceC15833d.mo80914B(interfaceC15559f, 0, C16284h1.f85469a, downloadVoiceDataDetail.iLen);
        interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, downloadVoiceDataDetail.buffer);
    }

    public final Long component1() {
        return this.iLen;
    }

    public final String component2() {
        return this.buffer;
    }

    public final DownloadVoiceDataDetail copy(Long l10, String str) {
        return new DownloadVoiceDataDetail(l10, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadVoiceDataDetail)) {
            return false;
        }
        DownloadVoiceDataDetail downloadVoiceDataDetail = (DownloadVoiceDataDetail) obj;
        return C15526s.m79938b(this.iLen, downloadVoiceDataDetail.iLen) && C15526s.m79938b(this.buffer, downloadVoiceDataDetail.buffer);
    }

    public final String getBuffer() {
        return this.buffer;
    }

    public final Long getILen() {
        return this.iLen;
    }

    public int hashCode() {
        Long l10 = this.iLen;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        String str = this.buffer;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "DownloadVoiceDataDetail(iLen=" + this.iLen + ", buffer=" + this.buffer + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<DownloadVoiceDataDetail> serializer() {
            return DownloadVoiceDataDetail$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public DownloadVoiceDataDetail(Long l10, String str) {
        this.iLen = l10;
        this.buffer = str;
    }
}
