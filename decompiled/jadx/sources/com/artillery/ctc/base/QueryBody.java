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
public final class QueryBody<T extends Parcelable> implements Parcelable {
    public static final Parcelable.Creator<QueryBody<?>> CREATOR = new C2685a();
    public List<? extends T> query;

    /* JADX INFO: renamed from: sn */
    public String f12183sn;

    /* JADX INFO: renamed from: com.artillery.ctc.base.QueryBody$a */
    public static final class C2685a implements Parcelable.Creator<QueryBody<?>> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final QueryBody<?> createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i10 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 != i10; i11++) {
                arrayList.add(parcel.readParcelable(QueryBody.class.getClassLoader()));
            }
            return new QueryBody<>(arrayList, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final QueryBody<?>[] newArray(int i10) {
            return new QueryBody[i10];
        }
    }

    public QueryBody(List<? extends T> list, String str) {
        list.getClass();
        str.getClass();
        this.query = list;
        this.f12183sn = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QueryBody copy$default(QueryBody queryBody, List list, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = queryBody.query;
        }
        if ((i10 & 2) != 0) {
            str = queryBody.f12183sn;
        }
        return queryBody.copy(list, str);
    }

    public final List<T> component1() {
        return this.query;
    }

    public final String component2() {
        return this.f12183sn;
    }

    public final QueryBody<T> copy(List<? extends T> list, String str) {
        list.getClass();
        str.getClass();
        return new QueryBody<>(list, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryBody)) {
            return false;
        }
        QueryBody queryBody = (QueryBody) obj;
        return C15526s.m79938b(this.query, queryBody.query) && C15526s.m79938b(this.f12183sn, queryBody.f12183sn);
    }

    public int hashCode() {
        return (this.query.hashCode() * 31) + this.f12183sn.hashCode();
    }

    public String toString() {
        return "QueryBody(query=" + this.query + ", sn=" + this.f12183sn + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        List<? extends T> list = this.query;
        parcel.writeInt(list.size());
        Iterator<? extends T> it = list.iterator();
        while (it.hasNext()) {
            parcel.writeParcelable(it.next(), i10);
        }
        parcel.writeString(this.f12183sn);
    }
}
