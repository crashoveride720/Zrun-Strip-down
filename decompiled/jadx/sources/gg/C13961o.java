package gg;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.play.core.hsdp.protocol.ReportRequest;

/* JADX INFO: renamed from: gg.o */
/* JADX INFO: loaded from: classes4.dex */
public final class C13961o implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        return new ReportRequest(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new ReportRequest[i10];
    }
}
