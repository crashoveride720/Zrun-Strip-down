package com.baidu.navisdk.module.plate.base;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.module.plate.base.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5210a implements Parcelable {
    public static final Parcelable.Creator<C5210a> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public String f25413a;

    /* JADX INFO: renamed from: b */
    public String f25414b;

    /* JADX INFO: renamed from: c */
    public int f25415c;

    /* JADX INFO: renamed from: d */
    public String f25416d;

    /* JADX INFO: renamed from: e */
    public String f25417e;

    /* JADX INFO: renamed from: f */
    public String f25418f;

    /* JADX INFO: renamed from: g */
    public int f25419g;

    /* JADX INFO: renamed from: h */
    public int f25420h;

    /* JADX INFO: renamed from: i */
    public int f25421i;

    /* JADX INFO: renamed from: j */
    public int f25422j;

    /* JADX INFO: renamed from: k */
    public int f25423k;

    /* JADX INFO: renamed from: l */
    public int f25424l;

    /* JADX INFO: renamed from: m */
    public int f25425m;

    /* JADX INFO: renamed from: n */
    public int f25426n;

    /* JADX INFO: renamed from: o */
    public int f25427o;

    /* JADX INFO: renamed from: p */
    public String f25428p;

    /* JADX INFO: renamed from: q */
    public b f25429q;

    /* JADX INFO: renamed from: r */
    private List<C5210a> f25430r;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.base.a$b */
    public static class b {
    }

    public C5210a(Parcel parcel) {
        this.f25417e = "";
        this.f25418f = "";
        this.f25430r = new ArrayList();
        this.f25413a = parcel.readString();
        this.f25414b = parcel.readString();
        this.f25415c = parcel.readInt();
        this.f25416d = parcel.readString();
        this.f25417e = parcel.readString();
        this.f25418f = parcel.readString();
        this.f25419g = parcel.readInt();
        this.f25420h = parcel.readInt();
        this.f25421i = parcel.readInt();
        this.f25426n = parcel.readInt();
        this.f25427o = parcel.readInt();
        this.f25422j = parcel.readInt();
        this.f25423k = parcel.readInt();
        this.f25424l = parcel.readInt();
        this.f25428p = parcel.readString();
        this.f25430r = parcel.createTypedArrayList(CREATOR);
    }

    /* JADX INFO: renamed from: a */
    public String m24697a() {
        return this.f25416d;
    }

    /* JADX INFO: renamed from: b */
    public String m24698b() {
        return this.f25413a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "BasePlateBean{plate='" + this.f25413a + "', brandName='" + this.f25414b + "', brandId='" + this.f25415c + "', icon='" + this.f25416d + "', brand='" + this.f25417e + "', brandModel='" + this.f25418f + "', carDefault=" + this.f25419g + ", isLimit=" + this.f25420h + ", tag=" + this.f25421i + ", vehicle=" + this.f25422j + ", extTag=" + this.f25423k + ", newEnergyTag=" + this.f25424l + ", newEnergyExt=" + this.f25429q + ", carData=" + this.f25430r + ", multiFlag=" + this.f25428p + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f25419g);
        parcel.writeInt(this.f25420h);
        parcel.writeInt(this.f25421i);
        parcel.writeInt(this.f25422j);
        parcel.writeInt(this.f25423k);
        parcel.writeInt(this.f25424l);
        parcel.writeInt(this.f25426n);
        parcel.writeInt(this.f25427o);
        parcel.writeString(this.f25413a);
        parcel.writeString(this.f25414b);
        parcel.writeInt(this.f25415c);
        parcel.writeString(this.f25416d);
        parcel.writeString(this.f25417e);
        parcel.writeString(this.f25418f);
        parcel.writeString(this.f25428p);
        parcel.writeValue(this.f25429q);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.base.a$a */
    public class a implements Parcelable.Creator<C5210a> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public C5210a createFromParcel(Parcel parcel) {
            return new C5210a(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public C5210a[] newArray(int i10) {
            return new C5210a[i10];
        }
    }

    public C5210a() {
        this.f25417e = "";
        this.f25418f = "";
        this.f25430r = new ArrayList();
    }
}
