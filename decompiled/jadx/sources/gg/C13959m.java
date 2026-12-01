package gg;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.play.core.hsdp.protocol.PrewarmRequest;

/* JADX INFO: renamed from: gg.m */
/* JADX INFO: loaded from: classes4.dex */
public final class C13959m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        return new PrewarmRequest(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new PrewarmRequest[i10];
    }
}
