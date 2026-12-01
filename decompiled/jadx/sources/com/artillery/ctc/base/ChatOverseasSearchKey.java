package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class ChatOverseasSearchKey implements Parcelable {
    public static final Parcelable.Creator<ChatOverseasSearchKey> CREATOR = new C2608a();
    private final String agentId;
    private final String apiVersion;
    private final String appId;
    private final String password;
    private final String resourceName;
    private final String subscriptionId;
    private final String tenantId;

    /* JADX INFO: renamed from: com.artillery.ctc.base.ChatOverseasSearchKey$a */
    public static final class C2608a implements Parcelable.Creator<ChatOverseasSearchKey> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ChatOverseasSearchKey createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ChatOverseasSearchKey(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChatOverseasSearchKey[] newArray(int i10) {
            return new ChatOverseasSearchKey[i10];
        }
    }

    public ChatOverseasSearchKey(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        this.agentId = str;
        this.apiVersion = str2;
        this.appId = str3;
        this.password = str4;
        this.resourceName = str5;
        this.subscriptionId = str6;
        this.tenantId = str7;
    }

    public static /* synthetic */ ChatOverseasSearchKey copy$default(ChatOverseasSearchKey chatOverseasSearchKey, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = chatOverseasSearchKey.agentId;
        }
        if ((i10 & 2) != 0) {
            str2 = chatOverseasSearchKey.apiVersion;
        }
        if ((i10 & 4) != 0) {
            str3 = chatOverseasSearchKey.appId;
        }
        if ((i10 & 8) != 0) {
            str4 = chatOverseasSearchKey.password;
        }
        if ((i10 & 16) != 0) {
            str5 = chatOverseasSearchKey.resourceName;
        }
        if ((i10 & 32) != 0) {
            str6 = chatOverseasSearchKey.subscriptionId;
        }
        if ((i10 & 64) != 0) {
            str7 = chatOverseasSearchKey.tenantId;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return chatOverseasSearchKey.copy(str, str2, str11, str4, str10, str8, str9);
    }

    public final String component1() {
        return this.agentId;
    }

    public final String component2() {
        return this.apiVersion;
    }

    public final String component3() {
        return this.appId;
    }

    public final String component4() {
        return this.password;
    }

    public final String component5() {
        return this.resourceName;
    }

    public final String component6() {
        return this.subscriptionId;
    }

    public final String component7() {
        return this.tenantId;
    }

    public final ChatOverseasSearchKey copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        return new ChatOverseasSearchKey(str, str2, str3, str4, str5, str6, str7);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatOverseasSearchKey)) {
            return false;
        }
        ChatOverseasSearchKey chatOverseasSearchKey = (ChatOverseasSearchKey) obj;
        return C15526s.m79938b(this.agentId, chatOverseasSearchKey.agentId) && C15526s.m79938b(this.apiVersion, chatOverseasSearchKey.apiVersion) && C15526s.m79938b(this.appId, chatOverseasSearchKey.appId) && C15526s.m79938b(this.password, chatOverseasSearchKey.password) && C15526s.m79938b(this.resourceName, chatOverseasSearchKey.resourceName) && C15526s.m79938b(this.subscriptionId, chatOverseasSearchKey.subscriptionId) && C15526s.m79938b(this.tenantId, chatOverseasSearchKey.tenantId);
    }

    public final String getAgentId() {
        return this.agentId;
    }

    public final String getApiVersion() {
        return this.apiVersion;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getResourceName() {
        return this.resourceName;
    }

    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    public final String getTenantId() {
        return this.tenantId;
    }

    public int hashCode() {
        return (((((((((((this.agentId.hashCode() * 31) + this.apiVersion.hashCode()) * 31) + this.appId.hashCode()) * 31) + this.password.hashCode()) * 31) + this.resourceName.hashCode()) * 31) + this.subscriptionId.hashCode()) * 31) + this.tenantId.hashCode();
    }

    public String toString() {
        return "ChatOverseasSearchKey(agentId=" + this.agentId + ", apiVersion=" + this.apiVersion + ", appId=" + this.appId + ", password=" + this.password + ", resourceName=" + this.resourceName + ", subscriptionId=" + this.subscriptionId + ", tenantId=" + this.tenantId + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.agentId);
        parcel.writeString(this.apiVersion);
        parcel.writeString(this.appId);
        parcel.writeString(this.password);
        parcel.writeString(this.resourceName);
        parcel.writeString(this.subscriptionId);
        parcel.writeString(this.tenantId);
    }
}
