package com.therouter.router;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public final class RouteItem implements Parcelable, Serializable {
    public static final C11728a CREATOR = new C11728a(null);
    private String action;
    private String className;
    private String description;
    private Bundle extras;
    private HashMap<String, String> params;
    private String path;

    public RouteItem(Parcel parcel) {
        parcel.getClass();
        this.path = "";
        this.className = "";
        this.action = "";
        this.description = "";
        this.params = new HashMap<>();
        this.extras = new Bundle();
        String string = parcel.readString();
        this.path = string == null ? "" : string;
        String string2 = parcel.readString();
        this.className = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this.action = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        this.description = string4 != null ? string4 : "";
        Serializable serializable = parcel.readSerializable();
        this.params = serializable instanceof HashMap ? (HashMap) serializable : new HashMap<>();
        Bundle bundle = parcel.readBundle(ClassLoader.getSystemClassLoader());
        this.extras = bundle == null ? new Bundle() : bundle;
    }

    public final C20221e0 addAll$router_release(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        this.extras.putAll(bundle);
        return C20221e0.f100007a;
    }

    public final void addParams(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.extras.putString(str, str2);
    }

    public final RouteItem copy() {
        RouteItem routeItem = new RouteItem();
        routeItem.extras.putAll(this.extras);
        routeItem.params.putAll(this.params);
        routeItem.description = this.description;
        routeItem.action = this.action;
        routeItem.className = this.className;
        routeItem.path = this.path;
        return routeItem;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getAction() {
        return this.action;
    }

    public final String getClassName() {
        return this.className;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Bundle getExtras() {
        for (Map.Entry<String, String> entry : this.params.entrySet()) {
            if (!this.extras.keySet().contains(entry.getKey())) {
                this.extras.putString(entry.getKey(), entry.getValue());
            }
        }
        return this.extras;
    }

    public final String getPath() {
        return this.path;
    }

    public final void readFromParcel(Parcel parcel) {
        parcel.getClass();
        String string = parcel.readString();
        string.getClass();
        this.path = string;
        String string2 = parcel.readString();
        string2.getClass();
        this.className = string2;
        String string3 = parcel.readString();
        string3.getClass();
        this.action = string3;
        String string4 = parcel.readString();
        string4.getClass();
        this.description = string4;
        Serializable serializable = parcel.readSerializable();
        this.params = serializable instanceof HashMap ? (HashMap) serializable : new HashMap<>();
        Bundle bundle = parcel.readBundle(RouteItem.class.getClassLoader());
        if (bundle == null) {
            bundle = new Bundle();
        }
        this.extras = bundle;
    }

    public final void setAction(String str) {
        str.getClass();
        this.action = str;
    }

    public final void setClassName(String str) {
        str.getClass();
        this.className = str;
    }

    public final void setDescription(String str) {
        str.getClass();
        this.description = str;
    }

    public final void setPath(String str) {
        str.getClass();
        this.path = str;
    }

    public String toString() {
        return "RouteItem(path='" + this.path + "', className='" + this.className + "', action='" + this.action + "', description='" + this.description + "', extras=" + this.extras + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeString(this.path);
        parcel.writeString(this.className);
        parcel.writeString(this.action);
        parcel.writeString(this.description);
        parcel.writeSerializable(this.params);
        parcel.writeBundle(this.extras);
    }

    /* JADX INFO: renamed from: com.therouter.router.RouteItem$a */
    public static final class C11728a implements Parcelable.Creator<RouteItem> {
        public /* synthetic */ C11728a(C15509j c15509j) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RouteItem createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new RouteItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public RouteItem[] newArray(int i10) {
            return new RouteItem[i10];
        }

        public C11728a() {
        }
    }

    public RouteItem() {
        this.path = "";
        this.className = "";
        this.action = "";
        this.description = "";
        this.params = new HashMap<>();
        this.extras = new Bundle();
    }

    public RouteItem(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.path = "";
        this.className = "";
        this.action = "";
        this.description = "";
        this.params = new HashMap<>();
        this.extras = new Bundle();
        this.path = str;
        this.className = str2;
        this.action = str3;
        this.description = str4;
    }
}
