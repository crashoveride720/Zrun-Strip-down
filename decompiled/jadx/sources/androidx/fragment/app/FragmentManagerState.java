package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new C0956a();

    /* JADX INFO: renamed from: a */
    public ArrayList<String> f4211a;

    /* JADX INFO: renamed from: b */
    public ArrayList<String> f4212b;

    /* JADX INFO: renamed from: c */
    public BackStackRecordState[] f4213c;

    /* JADX INFO: renamed from: d */
    public int f4214d;

    /* JADX INFO: renamed from: e */
    public String f4215e;

    /* JADX INFO: renamed from: f */
    public ArrayList<String> f4216f;

    /* JADX INFO: renamed from: g */
    public ArrayList<BackStackState> f4217g;

    /* JADX INFO: renamed from: h */
    public ArrayList<FragmentManager.LaunchedFragmentInfo> f4218h;

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManagerState$a */
    public class C0956a implements Parcelable.Creator<FragmentManagerState> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState[] newArray(int i10) {
            return new FragmentManagerState[i10];
        }
    }

    public FragmentManagerState(Parcel parcel) {
        this.f4215e = null;
        this.f4216f = new ArrayList<>();
        this.f4217g = new ArrayList<>();
        this.f4211a = parcel.createStringArrayList();
        this.f4212b = parcel.createStringArrayList();
        this.f4213c = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
        this.f4214d = parcel.readInt();
        this.f4215e = parcel.readString();
        this.f4216f = parcel.createStringArrayList();
        this.f4217g = parcel.createTypedArrayList(BackStackState.CREATOR);
        this.f4218h = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f4211a);
        parcel.writeStringList(this.f4212b);
        parcel.writeTypedArray(this.f4213c, i10);
        parcel.writeInt(this.f4214d);
        parcel.writeString(this.f4215e);
        parcel.writeStringList(this.f4216f);
        parcel.writeTypedList(this.f4217g);
        parcel.writeTypedList(this.f4218h);
    }

    public FragmentManagerState() {
        this.f4215e = null;
        this.f4216f = new ArrayList<>();
        this.f4217g = new ArrayList<>();
    }
}
