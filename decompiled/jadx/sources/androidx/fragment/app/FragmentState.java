package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.AbstractC1035j;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new C0957a();

    /* JADX INFO: renamed from: a */
    public final String f4219a;

    /* JADX INFO: renamed from: b */
    public final String f4220b;

    /* JADX INFO: renamed from: c */
    public final boolean f4221c;

    /* JADX INFO: renamed from: d */
    public final boolean f4222d;

    /* JADX INFO: renamed from: e */
    public final int f4223e;

    /* JADX INFO: renamed from: f */
    public final int f4224f;

    /* JADX INFO: renamed from: g */
    public final String f4225g;

    /* JADX INFO: renamed from: h */
    public final boolean f4226h;

    /* JADX INFO: renamed from: i */
    public final boolean f4227i;

    /* JADX INFO: renamed from: j */
    public final boolean f4228j;

    /* JADX INFO: renamed from: k */
    public final boolean f4229k;

    /* JADX INFO: renamed from: l */
    public final int f4230l;

    /* JADX INFO: renamed from: m */
    public final String f4231m;

    /* JADX INFO: renamed from: n */
    public final int f4232n;

    /* JADX INFO: renamed from: o */
    public final boolean f4233o;

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentState$a */
    public class C0957a implements Parcelable.Creator<FragmentState> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentState[] newArray(int i10) {
            return new FragmentState[i10];
        }
    }

    public FragmentState(Parcel parcel) {
        this.f4219a = parcel.readString();
        this.f4220b = parcel.readString();
        this.f4221c = parcel.readInt() != 0;
        this.f4222d = parcel.readInt() != 0;
        this.f4223e = parcel.readInt();
        this.f4224f = parcel.readInt();
        this.f4225g = parcel.readString();
        this.f4226h = parcel.readInt() != 0;
        this.f4227i = parcel.readInt() != 0;
        this.f4228j = parcel.readInt() != 0;
        this.f4229k = parcel.readInt() != 0;
        this.f4230l = parcel.readInt();
        this.f4231m = parcel.readString();
        this.f4232n = parcel.readInt();
        this.f4233o = parcel.readInt() != 0;
    }

    /* JADX INFO: renamed from: a */
    public Fragment m4943a(C1011z c1011z, ClassLoader classLoader) {
        Fragment fragmentMo4914a = c1011z.mo4914a(classLoader, this.f4219a);
        fragmentMo4914a.mWho = this.f4220b;
        fragmentMo4914a.mFromLayout = this.f4221c;
        fragmentMo4914a.mInDynamicContainer = this.f4222d;
        fragmentMo4914a.mRestored = true;
        fragmentMo4914a.mFragmentId = this.f4223e;
        fragmentMo4914a.mContainerId = this.f4224f;
        fragmentMo4914a.mTag = this.f4225g;
        fragmentMo4914a.mRetainInstance = this.f4226h;
        fragmentMo4914a.mRemoving = this.f4227i;
        fragmentMo4914a.mDetached = this.f4228j;
        fragmentMo4914a.mHidden = this.f4229k;
        fragmentMo4914a.mMaxState = AbstractC1035j.b.values()[this.f4230l];
        fragmentMo4914a.mTargetWho = this.f4231m;
        fragmentMo4914a.mTargetRequestCode = this.f4232n;
        fragmentMo4914a.mUserVisibleHint = this.f4233o;
        return fragmentMo4914a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f4219a);
        sb2.append(" (");
        sb2.append(this.f4220b);
        sb2.append(")}:");
        if (this.f4221c) {
            sb2.append(" fromLayout");
        }
        if (this.f4222d) {
            sb2.append(" dynamicContainer");
        }
        if (this.f4224f != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f4224f));
        }
        String str = this.f4225g;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(this.f4225g);
        }
        if (this.f4226h) {
            sb2.append(" retainInstance");
        }
        if (this.f4227i) {
            sb2.append(" removing");
        }
        if (this.f4228j) {
            sb2.append(" detached");
        }
        if (this.f4229k) {
            sb2.append(" hidden");
        }
        if (this.f4231m != null) {
            sb2.append(" targetWho=");
            sb2.append(this.f4231m);
            sb2.append(" targetRequestCode=");
            sb2.append(this.f4232n);
        }
        if (this.f4233o) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f4219a);
        parcel.writeString(this.f4220b);
        parcel.writeInt(this.f4221c ? 1 : 0);
        parcel.writeInt(this.f4222d ? 1 : 0);
        parcel.writeInt(this.f4223e);
        parcel.writeInt(this.f4224f);
        parcel.writeString(this.f4225g);
        parcel.writeInt(this.f4226h ? 1 : 0);
        parcel.writeInt(this.f4227i ? 1 : 0);
        parcel.writeInt(this.f4228j ? 1 : 0);
        parcel.writeInt(this.f4229k ? 1 : 0);
        parcel.writeInt(this.f4230l);
        parcel.writeString(this.f4231m);
        parcel.writeInt(this.f4232n);
        parcel.writeInt(this.f4233o ? 1 : 0);
    }

    public FragmentState(Fragment fragment) {
        this.f4219a = fragment.getClass().getName();
        this.f4220b = fragment.mWho;
        this.f4221c = fragment.mFromLayout;
        this.f4222d = fragment.mInDynamicContainer;
        this.f4223e = fragment.mFragmentId;
        this.f4224f = fragment.mContainerId;
        this.f4225g = fragment.mTag;
        this.f4226h = fragment.mRetainInstance;
        this.f4227i = fragment.mRemoving;
        this.f4228j = fragment.mDetached;
        this.f4229k = fragment.mHidden;
        this.f4230l = fragment.mMaxState.ordinal();
        this.f4231m = fragment.mTargetWho;
        this.f4232n = fragment.mTargetRequestCode;
        this.f4233o = fragment.mUserVisibleHint;
    }
}
