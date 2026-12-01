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
public final class Delta implements Parcelable {
    public static final Parcelable.Creator<Delta> CREATOR = new C2620a();
    private final List<Content> content;

    /* JADX INFO: renamed from: com.artillery.ctc.base.Delta$a */
    public static final class C2620a implements Parcelable.Creator<Delta> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Delta createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i10 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 != i10; i11++) {
                arrayList.add(Content.CREATOR.createFromParcel(parcel));
            }
            return new Delta(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Delta[] newArray(int i10) {
            return new Delta[i10];
        }
    }

    public Delta(List<Content> list) {
        list.getClass();
        this.content = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Delta copy$default(Delta delta, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = delta.content;
        }
        return delta.copy(list);
    }

    public final List<Content> component1() {
        return this.content;
    }

    public final Delta copy(List<Content> list) {
        list.getClass();
        return new Delta(list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Delta) && C15526s.m79938b(this.content, ((Delta) obj).content);
    }

    public final List<Content> getContent() {
        return this.content;
    }

    public int hashCode() {
        return this.content.hashCode();
    }

    public String toString() {
        return "Delta(content=" + this.content + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.getClass();
        List<Content> list = this.content;
        parcel.writeInt(list.size());
        Iterator<Content> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(parcel, i10);
        }
    }
}
