package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class SliderChallenge {
    public static final Companion Companion = new Companion(null);
    private final String callbackUrl;
    private final String ccd;
    private final String createdAt;
    private final String sourceUrl;

    /* JADX INFO: renamed from: ua */
    private final String f13548ua;
    private final String url;
    private final String uuid;
    private final int version;

    public /* synthetic */ SliderChallenge(int i10, String str, String str2, String str3, String str4, String str5, String str6, int i11, String str7, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.createdAt = "";
        } else {
            this.createdAt = str;
        }
        if ((i10 & 2) == 0) {
            this.callbackUrl = "";
        } else {
            this.callbackUrl = str2;
        }
        if ((i10 & 4) == 0) {
            this.ccd = "";
        } else {
            this.ccd = str3;
        }
        if ((i10 & 8) == 0) {
            this.f13548ua = "";
        } else {
            this.f13548ua = str4;
        }
        if ((i10 & 16) == 0) {
            this.url = "";
        } else {
            this.url = str5;
        }
        if ((i10 & 32) == 0) {
            this.uuid = "";
        } else {
            this.uuid = str6;
        }
        if ((i10 & 64) == 0) {
            this.version = 1;
        } else {
            this.version = i11;
        }
        if ((i10 & 128) == 0) {
            this.sourceUrl = "";
        } else {
            this.sourceUrl = str7;
        }
    }

    public static /* synthetic */ SliderChallenge copy$default(SliderChallenge sliderChallenge, String str, String str2, String str3, String str4, String str5, String str6, int i10, String str7, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = sliderChallenge.createdAt;
        }
        if ((i11 & 2) != 0) {
            str2 = sliderChallenge.callbackUrl;
        }
        if ((i11 & 4) != 0) {
            str3 = sliderChallenge.ccd;
        }
        if ((i11 & 8) != 0) {
            str4 = sliderChallenge.f13548ua;
        }
        if ((i11 & 16) != 0) {
            str5 = sliderChallenge.url;
        }
        if ((i11 & 32) != 0) {
            str6 = sliderChallenge.uuid;
        }
        if ((i11 & 64) != 0) {
            i10 = sliderChallenge.version;
        }
        if ((i11 & 128) != 0) {
            str7 = sliderChallenge.sourceUrl;
        }
        int i12 = i10;
        String str8 = str7;
        String str9 = str5;
        String str10 = str6;
        return sliderChallenge.copy(str, str2, str3, str4, str9, str10, i12, str8);
    }

    public static /* synthetic */ void getCallbackUrl$annotations() {
    }

    public static /* synthetic */ void getCreatedAt$annotations() {
    }

    public static final /* synthetic */ void write$Self$WeChat_release(SliderChallenge sliderChallenge, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(sliderChallenge.createdAt, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 0, sliderChallenge.createdAt);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || !C15526s.m79938b(sliderChallenge.callbackUrl, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 1, sliderChallenge.callbackUrl);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || !C15526s.m79938b(sliderChallenge.ccd, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 2, sliderChallenge.ccd);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || !C15526s.m79938b(sliderChallenge.f13548ua, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 3, sliderChallenge.f13548ua);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 4) || !C15526s.m79938b(sliderChallenge.url, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 4, sliderChallenge.url);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 5) || !C15526s.m79938b(sliderChallenge.uuid, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 5, sliderChallenge.uuid);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 6) || sliderChallenge.version != 1) {
            interfaceC15833d.mo80932o(interfaceC15559f, 6, sliderChallenge.version);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 7) && C15526s.m79938b(sliderChallenge.sourceUrl, "")) {
            return;
        }
        interfaceC15833d.mo80917F(interfaceC15559f, 7, sliderChallenge.sourceUrl);
    }

    public final String component1() {
        return this.createdAt;
    }

    public final String component2() {
        return this.callbackUrl;
    }

    public final String component3() {
        return this.ccd;
    }

    public final String component4() {
        return this.f13548ua;
    }

    public final String component5() {
        return this.url;
    }

    public final String component6() {
        return this.uuid;
    }

    public final int component7() {
        return this.version;
    }

    public final String component8() {
        return this.sourceUrl;
    }

    public final SliderChallenge copy(String str, String str2, String str3, String str4, String str5, String str6, int i10, String str7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        return new SliderChallenge(str, str2, str3, str4, str5, str6, i10, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SliderChallenge)) {
            return false;
        }
        SliderChallenge sliderChallenge = (SliderChallenge) obj;
        return C15526s.m79938b(this.createdAt, sliderChallenge.createdAt) && C15526s.m79938b(this.callbackUrl, sliderChallenge.callbackUrl) && C15526s.m79938b(this.ccd, sliderChallenge.ccd) && C15526s.m79938b(this.f13548ua, sliderChallenge.f13548ua) && C15526s.m79938b(this.url, sliderChallenge.url) && C15526s.m79938b(this.uuid, sliderChallenge.uuid) && this.version == sliderChallenge.version && C15526s.m79938b(this.sourceUrl, sliderChallenge.sourceUrl);
    }

    public final String getCallbackUrl() {
        return this.callbackUrl;
    }

    public final String getCcd() {
        return this.ccd;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getSourceUrl() {
        return this.sourceUrl;
    }

    public final String getUa() {
        return this.f13548ua;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((((((((((((this.createdAt.hashCode() * 31) + this.callbackUrl.hashCode()) * 31) + this.ccd.hashCode()) * 31) + this.f13548ua.hashCode()) * 31) + this.url.hashCode()) * 31) + this.uuid.hashCode()) * 31) + Integer.hashCode(this.version)) * 31) + this.sourceUrl.hashCode();
    }

    public String toString() {
        return "SliderChallenge(createdAt=" + this.createdAt + ", callbackUrl=" + this.callbackUrl + ", ccd=" + this.ccd + ", ua=" + this.f13548ua + ", url=" + this.url + ", uuid=" + this.uuid + ", version=" + this.version + ", sourceUrl=" + this.sourceUrl + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<SliderChallenge> serializer() {
            return SliderChallenge$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public SliderChallenge() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, (String) null, 255, (C15509j) null);
    }

    public SliderChallenge(String str, String str2, String str3, String str4, String str5, String str6, int i10, String str7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        this.createdAt = str;
        this.callbackUrl = str2;
        this.ccd = str3;
        this.f13548ua = str4;
        this.url = str5;
        this.uuid = str6;
        this.version = i10;
        this.sourceUrl = str7;
    }

    public /* synthetic */ SliderChallenge(String str, String str2, String str3, String str4, String str5, String str6, int i10, String str7, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? "" : str3, (i11 & 8) != 0 ? "" : str4, (i11 & 16) != 0 ? "" : str5, (i11 & 32) != 0 ? "" : str6, (i11 & 64) != 0 ? 1 : i10, (i11 & 128) != 0 ? "" : str7);
    }
}
