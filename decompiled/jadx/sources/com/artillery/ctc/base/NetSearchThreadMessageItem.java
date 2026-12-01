package com.artillery.ctc.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class NetSearchThreadMessageItem implements Parcelable {
    public static final Parcelable.Creator<NetSearchThreadMessageItem> CREATOR = new C2682a();
    private final List<Content> choice;
    private final int created_at;

    /* JADX INFO: renamed from: id */
    private final String f12179id;
    private final String object;
    private final String status;

    /* JADX INFO: renamed from: com.artillery.ctc.base.NetSearchThreadMessageItem$a */
    public static final class C2682a implements Parcelable.Creator<NetSearchThreadMessageItem> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NetSearchThreadMessageItem createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            parcel.getClass();
            int i10 = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(Content.CREATOR.createFromParcel(parcel));
                }
            }
            return new NetSearchThreadMessageItem(i10, string, string2, string3, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final NetSearchThreadMessageItem[] newArray(int i10) {
            return new NetSearchThreadMessageItem[i10];
        }
    }

    public NetSearchThreadMessageItem(int i10, String str, String str2, String str3, List<Content> list) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.created_at = i10;
        this.f12179id = str;
        this.object = str2;
        this.status = str3;
        this.choice = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NetSearchThreadMessageItem copy$default(NetSearchThreadMessageItem netSearchThreadMessageItem, int i10, String str, String str2, String str3, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = netSearchThreadMessageItem.created_at;
        }
        if ((i11 & 2) != 0) {
            str = netSearchThreadMessageItem.f12179id;
        }
        if ((i11 & 4) != 0) {
            str2 = netSearchThreadMessageItem.object;
        }
        if ((i11 & 8) != 0) {
            str3 = netSearchThreadMessageItem.status;
        }
        if ((i11 & 16) != 0) {
            list = netSearchThreadMessageItem.choice;
        }
        List list2 = list;
        String str4 = str2;
        return netSearchThreadMessageItem.copy(i10, str, str4, str3, list2);
    }

    public final int component1() {
        return this.created_at;
    }

    public final String component2() {
        return this.f12179id;
    }

    public final String component3() {
        return this.object;
    }

    public final String component4() {
        return this.status;
    }

    public final List<Content> component5() {
        return this.choice;
    }

    public final NetSearchThreadMessageItem copy(int i10, String str, String str2, String str3, List<Content> list) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new NetSearchThreadMessageItem(i10, str, str2, str3, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetSearchThreadMessageItem)) {
            return false;
        }
        NetSearchThreadMessageItem netSearchThreadMessageItem = (NetSearchThreadMessageItem) obj;
        return this.created_at == netSearchThreadMessageItem.created_at && C15526s.m79938b(this.f12179id, netSearchThreadMessageItem.f12179id) && C15526s.m79938b(this.object, netSearchThreadMessageItem.object) && C15526s.m79938b(this.status, netSearchThreadMessageItem.status) && C15526s.m79938b(this.choice, netSearchThreadMessageItem.choice);
    }

    public final List<Content> getChoice() {
        return this.choice;
    }

    public final int getCreated_at() {
        return this.created_at;
    }

    public final String getId() {
        return this.f12179id;
    }

    public final String getObject() {
        return this.object;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.created_at) * 31) + this.f12179id.hashCode()) * 31) + this.object.hashCode()) * 31) + this.status.hashCode()) * 31;
        List<Content> list = this.choice;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "NetSearchThreadMessageItem(created_at=" + this.created_at + ", id=" + this.f12179id + ", object=" + this.object + ", status=" + this.status + ", choice=" + this.choice + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        parcel.writeInt(this.created_at);
        parcel.writeString(this.f12179id);
        parcel.writeString(this.object);
        parcel.writeString(this.status);
        List<Content> list = this.choice;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        Iterator<Content> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(parcel, i10);
        }
    }
}
