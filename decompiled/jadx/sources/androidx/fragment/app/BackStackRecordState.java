package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.AbstractC1035j;
import java.util.ArrayList;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new C0922a();

    /* JADX INFO: renamed from: a */
    public final int[] f4084a;

    /* JADX INFO: renamed from: b */
    public final ArrayList<String> f4085b;

    /* JADX INFO: renamed from: c */
    public final int[] f4086c;

    /* JADX INFO: renamed from: d */
    public final int[] f4087d;

    /* JADX INFO: renamed from: e */
    public final int f4088e;

    /* JADX INFO: renamed from: f */
    public final String f4089f;

    /* JADX INFO: renamed from: g */
    public final int f4090g;

    /* JADX INFO: renamed from: h */
    public final int f4091h;

    /* JADX INFO: renamed from: i */
    public final CharSequence f4092i;

    /* JADX INFO: renamed from: j */
    public final int f4093j;

    /* JADX INFO: renamed from: k */
    public final CharSequence f4094k;

    /* JADX INFO: renamed from: l */
    public final ArrayList<String> f4095l;

    /* JADX INFO: renamed from: m */
    public final ArrayList<String> f4096m;

    /* JADX INFO: renamed from: n */
    public final boolean f4097n;

    /* JADX INFO: renamed from: androidx.fragment.app.BackStackRecordState$a */
    public class C0922a implements Parcelable.Creator<BackStackRecordState> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState[] newArray(int i10) {
            return new BackStackRecordState[i10];
        }
    }

    public BackStackRecordState(C0962b c0962b) {
        int size = c0962b.f4352c.size();
        this.f4084a = new int[size * 6];
        if (!c0962b.f4358i) {
            C18248r0.m88772a("Not on back stack");
            throw null;
        }
        this.f4085b = new ArrayList<>(size);
        this.f4086c = new int[size];
        this.f4087d = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC0994q0.a aVar = c0962b.f4352c.get(i11);
            int i12 = i10 + 1;
            this.f4084a[i10] = aVar.f4369a;
            ArrayList<String> arrayList = this.f4085b;
            Fragment fragment = aVar.f4370b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f4084a;
            iArr[i12] = aVar.f4371c ? 1 : 0;
            iArr[i10 + 2] = aVar.f4372d;
            iArr[i10 + 3] = aVar.f4373e;
            int i13 = i10 + 5;
            iArr[i10 + 4] = aVar.f4374f;
            i10 += 6;
            iArr[i13] = aVar.f4375g;
            this.f4086c[i11] = aVar.f4376h.ordinal();
            this.f4087d[i11] = aVar.f4377i.ordinal();
        }
        this.f4088e = c0962b.f4357h;
        this.f4089f = c0962b.f4360k;
        this.f4090g = c0962b.f4242v;
        this.f4091h = c0962b.f4361l;
        this.f4092i = c0962b.f4362m;
        this.f4093j = c0962b.f4363n;
        this.f4094k = c0962b.f4364o;
        this.f4095l = c0962b.f4365p;
        this.f4096m = c0962b.f4366q;
        this.f4097n = c0962b.f4367r;
    }

    /* JADX INFO: renamed from: a */
    public final void m4744a(C0962b c0962b) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= this.f4084a.length) {
                c0962b.f4357h = this.f4088e;
                c0962b.f4360k = this.f4089f;
                c0962b.f4358i = true;
                c0962b.f4361l = this.f4091h;
                c0962b.f4362m = this.f4092i;
                c0962b.f4363n = this.f4093j;
                c0962b.f4364o = this.f4094k;
                c0962b.f4365p = this.f4095l;
                c0962b.f4366q = this.f4096m;
                c0962b.f4367r = this.f4097n;
                return;
            }
            AbstractC0994q0.a aVar = new AbstractC0994q0.a();
            int i12 = i10 + 1;
            aVar.f4369a = this.f4084a[i10];
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Instantiate " + c0962b + " op #" + i11 + " base fragment #" + this.f4084a[i12]);
            }
            aVar.f4376h = AbstractC1035j.b.values()[this.f4086c[i11]];
            aVar.f4377i = AbstractC1035j.b.values()[this.f4087d[i11]];
            int[] iArr = this.f4084a;
            int i13 = i10 + 2;
            if (iArr[i12] == 0) {
                z10 = false;
            }
            aVar.f4371c = z10;
            int i14 = iArr[i13];
            aVar.f4372d = i14;
            int i15 = iArr[i10 + 3];
            aVar.f4373e = i15;
            int i16 = i10 + 5;
            int i17 = iArr[i10 + 4];
            aVar.f4374f = i17;
            i10 += 6;
            int i18 = iArr[i16];
            aVar.f4375g = i18;
            c0962b.f4353d = i14;
            c0962b.f4354e = i15;
            c0962b.f4355f = i17;
            c0962b.f4356g = i18;
            c0962b.m5117f(aVar);
            i11++;
        }
    }

    /* JADX INFO: renamed from: b */
    public C0962b m4745b(FragmentManager fragmentManager) {
        C0962b c0962b = new C0962b(fragmentManager);
        m4744a(c0962b);
        c0962b.f4242v = this.f4090g;
        for (int i10 = 0; i10 < this.f4085b.size(); i10++) {
            String str = this.f4085b.get(i10);
            if (str != null) {
                c0962b.f4352c.get(i10).f4370b = fragmentManager.m4853h0(str);
            }
        }
        c0962b.m4973w(1);
        return c0962b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f4084a);
        parcel.writeStringList(this.f4085b);
        parcel.writeIntArray(this.f4086c);
        parcel.writeIntArray(this.f4087d);
        parcel.writeInt(this.f4088e);
        parcel.writeString(this.f4089f);
        parcel.writeInt(this.f4090g);
        parcel.writeInt(this.f4091h);
        TextUtils.writeToParcel(this.f4092i, parcel, 0);
        parcel.writeInt(this.f4093j);
        TextUtils.writeToParcel(this.f4094k, parcel, 0);
        parcel.writeStringList(this.f4095l);
        parcel.writeStringList(this.f4096m);
        parcel.writeInt(this.f4097n ? 1 : 0);
    }

    public BackStackRecordState(Parcel parcel) {
        this.f4084a = parcel.createIntArray();
        this.f4085b = parcel.createStringArrayList();
        this.f4086c = parcel.createIntArray();
        this.f4087d = parcel.createIntArray();
        this.f4088e = parcel.readInt();
        this.f4089f = parcel.readString();
        this.f4090g = parcel.readInt();
        this.f4091h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f4092i = (CharSequence) creator.createFromParcel(parcel);
        this.f4093j = parcel.readInt();
        this.f4094k = (CharSequence) creator.createFromParcel(parcel);
        this.f4095l = parcel.createStringArrayList();
        this.f4096m = parcel.createStringArrayList();
        this.f4097n = parcel.readInt() != 0;
    }
}
