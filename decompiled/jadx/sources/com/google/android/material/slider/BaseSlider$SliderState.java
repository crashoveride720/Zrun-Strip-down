package com.google.android.material.slider;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
class BaseSlider$SliderState extends View.BaseSavedState {
    public static final Parcelable.Creator<BaseSlider$SliderState> CREATOR = new C10451a();

    /* JADX INFO: renamed from: a */
    public float f63441a;

    /* JADX INFO: renamed from: b */
    public float f63442b;

    /* JADX INFO: renamed from: c */
    public ArrayList<Float> f63443c;

    /* JADX INFO: renamed from: d */
    public float f63444d;

    /* JADX INFO: renamed from: e */
    public boolean f63445e;

    /* JADX INFO: renamed from: com.google.android.material.slider.BaseSlider$SliderState$a */
    public class C10451a implements Parcelable.Creator<BaseSlider$SliderState> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BaseSlider$SliderState createFromParcel(Parcel parcel) {
            return new BaseSlider$SliderState(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BaseSlider$SliderState[] newArray(int i10) {
            return new BaseSlider$SliderState[i10];
        }
    }

    public BaseSlider$SliderState(Parcel parcel) {
        super(parcel);
        this.f63441a = parcel.readFloat();
        this.f63442b = parcel.readFloat();
        ArrayList<Float> arrayList = new ArrayList<>();
        this.f63443c = arrayList;
        parcel.readList(arrayList, Float.class.getClassLoader());
        this.f63444d = parcel.readFloat();
        this.f63445e = parcel.createBooleanArray()[0];
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeFloat(this.f63441a);
        parcel.writeFloat(this.f63442b);
        parcel.writeList(this.f63443c);
        parcel.writeFloat(this.f63444d);
        parcel.writeBooleanArray(new boolean[]{this.f63445e});
    }

    public /* synthetic */ BaseSlider$SliderState(Parcel parcel, C10453a c10453a) {
        this(parcel);
    }
}
