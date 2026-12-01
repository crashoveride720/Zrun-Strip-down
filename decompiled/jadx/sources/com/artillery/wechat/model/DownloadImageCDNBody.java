package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import mp.C16360x2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class DownloadImageCDNBody {
    public static final Companion Companion = new Companion(null);
    public final String FileAesKey;
    public final String FileNo;
    public final String Wxid;

    public /* synthetic */ DownloadImageCDNBody(int i10, String str, String str2, String str3, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.FileNo = null;
        } else {
            this.FileNo = str;
        }
        if ((i10 & 2) == 0) {
            this.FileAesKey = null;
        } else {
            this.FileAesKey = str2;
        }
        if ((i10 & 4) == 0) {
            this.Wxid = null;
        } else {
            this.Wxid = str3;
        }
    }

    public static /* synthetic */ DownloadImageCDNBody copy$default(DownloadImageCDNBody downloadImageCDNBody, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = downloadImageCDNBody.FileNo;
        }
        if ((i10 & 2) != 0) {
            str2 = downloadImageCDNBody.FileAesKey;
        }
        if ((i10 & 4) != 0) {
            str3 = downloadImageCDNBody.Wxid;
        }
        return downloadImageCDNBody.copy(str, str2, str3);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(DownloadImageCDNBody downloadImageCDNBody, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || downloadImageCDNBody.FileNo != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 0, C16360x2.f85588a, downloadImageCDNBody.FileNo);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || downloadImageCDNBody.FileAesKey != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 1, C16360x2.f85588a, downloadImageCDNBody.FileAesKey);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 2) && downloadImageCDNBody.Wxid == null) {
            return;
        }
        interfaceC15833d.mo80914B(interfaceC15559f, 2, C16360x2.f85588a, downloadImageCDNBody.Wxid);
    }

    public final String component1() {
        return this.FileNo;
    }

    public final String component2() {
        return this.FileAesKey;
    }

    public final String component3() {
        return this.Wxid;
    }

    public final DownloadImageCDNBody copy(String str, String str2, String str3) {
        return new DownloadImageCDNBody(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadImageCDNBody)) {
            return false;
        }
        DownloadImageCDNBody downloadImageCDNBody = (DownloadImageCDNBody) obj;
        return C15526s.m79938b(this.FileNo, downloadImageCDNBody.FileNo) && C15526s.m79938b(this.FileAesKey, downloadImageCDNBody.FileAesKey) && C15526s.m79938b(this.Wxid, downloadImageCDNBody.Wxid);
    }

    public int hashCode() {
        String str = this.FileNo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.FileAesKey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.Wxid;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "DownloadImageCDNBody(FileNo=" + this.FileNo + ", FileAesKey=" + this.FileAesKey + ", Wxid=" + this.Wxid + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<DownloadImageCDNBody> serializer() {
            return DownloadImageCDNBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public DownloadImageCDNBody(String str) {
        this(str, (String) null, (String) null, 6, (C15509j) null);
    }

    public DownloadImageCDNBody(String str, String str2) {
        this(str, str2, (String) null, 4, (C15509j) null);
    }

    public DownloadImageCDNBody() {
        this((String) null, (String) null, (String) null, 7, (C15509j) null);
    }

    public DownloadImageCDNBody(String str, String str2, String str3) {
        this.FileNo = str;
        this.FileAesKey = str2;
        this.Wxid = str3;
    }

    public /* synthetic */ DownloadImageCDNBody(String str, String str2, String str3, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
