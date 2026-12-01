package com.artillery.wechat.model;

import androidx.annotation.Keep;
import com.umeng.commonsdk.statistics.UMErrorCode;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class WxLocationInfo {
    public static final Companion Companion = new Companion(null);
    public final String address;
    public final String cityName;
    public final double latitude;
    public final double longitude;
    public final String name;
    public final String poiId;
    public final int scale;

    public /* synthetic */ WxLocationInfo(int i10, double d10, double d11, int i11, String str, String str2, String str3, String str4, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.latitude = 0.0d;
        } else {
            this.latitude = d10;
        }
        if ((i10 & 2) == 0) {
            this.longitude = 0.0d;
        } else {
            this.longitude = d11;
        }
        if ((i10 & 4) == 0) {
            this.scale = 0;
        } else {
            this.scale = i11;
        }
        if ((i10 & 8) == 0) {
            this.name = "";
        } else {
            this.name = str;
        }
        if ((i10 & 16) == 0) {
            this.address = "";
        } else {
            this.address = str2;
        }
        if ((i10 & 32) == 0) {
            this.poiId = "";
        } else {
            this.poiId = str3;
        }
        if ((i10 & 64) == 0) {
            this.cityName = "";
        } else {
            this.cityName = str4;
        }
    }

    public static /* synthetic */ WxLocationInfo copy$default(WxLocationInfo wxLocationInfo, double d10, double d11, int i10, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            d10 = wxLocationInfo.latitude;
        }
        double d12 = d10;
        if ((i11 & 2) != 0) {
            d11 = wxLocationInfo.longitude;
        }
        double d13 = d11;
        if ((i11 & 4) != 0) {
            i10 = wxLocationInfo.scale;
        }
        return wxLocationInfo.copy(d12, d13, i10, (i11 & 8) != 0 ? wxLocationInfo.name : str, (i11 & 16) != 0 ? wxLocationInfo.address : str2, (i11 & 32) != 0 ? wxLocationInfo.poiId : str3, (i11 & 64) != 0 ? wxLocationInfo.cityName : str4);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(WxLocationInfo wxLocationInfo, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || Double.compare(wxLocationInfo.latitude, 0.0d) != 0) {
            interfaceC15833d.mo80925h(interfaceC15559f, 0, wxLocationInfo.latitude);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || Double.compare(wxLocationInfo.longitude, 0.0d) != 0) {
            interfaceC15833d.mo80925h(interfaceC15559f, 1, wxLocationInfo.longitude);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || wxLocationInfo.scale != 0) {
            interfaceC15833d.mo80932o(interfaceC15559f, 2, wxLocationInfo.scale);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || !C15526s.m79938b(wxLocationInfo.name, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 3, wxLocationInfo.name);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 4) || !C15526s.m79938b(wxLocationInfo.address, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 4, wxLocationInfo.address);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 5) || !C15526s.m79938b(wxLocationInfo.poiId, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 5, wxLocationInfo.poiId);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 6) && C15526s.m79938b(wxLocationInfo.cityName, "")) {
            return;
        }
        interfaceC15833d.mo80917F(interfaceC15559f, 6, wxLocationInfo.cityName);
    }

    public final double component1() {
        return this.latitude;
    }

    public final double component2() {
        return this.longitude;
    }

    public final int component3() {
        return this.scale;
    }

    public final String component4() {
        return this.name;
    }

    public final String component5() {
        return this.address;
    }

    public final String component6() {
        return this.poiId;
    }

    public final String component7() {
        return this.cityName;
    }

    public final WxLocationInfo copy(double d10, double d11, int i10, String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new WxLocationInfo(d10, d11, i10, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxLocationInfo)) {
            return false;
        }
        WxLocationInfo wxLocationInfo = (WxLocationInfo) obj;
        return Double.compare(this.latitude, wxLocationInfo.latitude) == 0 && Double.compare(this.longitude, wxLocationInfo.longitude) == 0 && this.scale == wxLocationInfo.scale && C15526s.m79938b(this.name, wxLocationInfo.name) && C15526s.m79938b(this.address, wxLocationInfo.address) && C15526s.m79938b(this.poiId, wxLocationInfo.poiId) && C15526s.m79938b(this.cityName, wxLocationInfo.cityName);
    }

    public int hashCode() {
        return (((((((((((Double.hashCode(this.latitude) * 31) + Double.hashCode(this.longitude)) * 31) + Integer.hashCode(this.scale)) * 31) + this.name.hashCode()) * 31) + this.address.hashCode()) * 31) + this.poiId.hashCode()) * 31) + this.cityName.hashCode();
    }

    public String toString() {
        return "WxLocationInfo(latitude=" + this.latitude + ", longitude=" + this.longitude + ", scale=" + this.scale + ", name=" + this.name + ", address=" + this.address + ", poiId=" + this.poiId + ", cityName=" + this.cityName + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<WxLocationInfo> serializer() {
            return WxLocationInfo$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public WxLocationInfo(double d10) {
        this(d10, 0.0d, 0, (String) null, (String) null, (String) null, (String) null, WebSocketProtocol.PAYLOAD_SHORT, (C15509j) null);
    }

    public WxLocationInfo(double d10, double d11) {
        this(d10, d11, 0, (String) null, (String) null, (String) null, (String) null, 124, (C15509j) null);
    }

    public WxLocationInfo(double d10, double d11, int i10) {
        this(d10, d11, i10, (String) null, (String) null, (String) null, (String) null, UMErrorCode.E_UM_BE_NOT_MAINPROCESS, (C15509j) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxLocationInfo(double d10, double d11, int i10, String str) {
        this(d10, d11, i10, str, (String) null, (String) null, (String) null, 112, (C15509j) null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxLocationInfo(double d10, double d11, int i10, String str, String str2) {
        this(d10, d11, i10, str, str2, (String) null, (String) null, 96, (C15509j) null);
        str.getClass();
        str2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxLocationInfo(double d10, double d11, int i10, String str, String str2, String str3) {
        this(d10, d11, i10, str, str2, str3, (String) null, 64, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    public WxLocationInfo() {
        this(0.0d, 0.0d, 0, (String) null, (String) null, (String) null, (String) null, 127, (C15509j) null);
    }

    public WxLocationInfo(double d10, double d11, int i10, String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.latitude = d10;
        this.longitude = d11;
        this.scale = i10;
        this.name = str;
        this.address = str2;
        this.poiId = str3;
        this.cityName = str4;
    }

    public /* synthetic */ WxLocationInfo(double d10, double d11, int i10, String str, String str2, String str3, String str4, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0.0d : d10, (i11 & 2) != 0 ? 0.0d : d11, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? "" : str, (i11 & 16) != 0 ? "" : str2, (i11 & 32) != 0 ? "" : str3, (i11 & 64) != 0 ? "" : str4);
    }
}
