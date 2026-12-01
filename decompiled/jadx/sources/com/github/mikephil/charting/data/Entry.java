package com.github.mikephil.charting.data;

import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.ParcelFormatException;
import android.os.Parcelable;
import com.zijun.voicelib.llm.LlmConfig;
import p436kb.AbstractC15277e;
import sb.AbstractC18453i;

/* JADX INFO: loaded from: classes3.dex */
public class Entry extends AbstractC15277e implements Parcelable {
    public static final Parcelable.Creator<Entry> CREATOR = new C8527a();

    /* JADX INFO: renamed from: x */
    private float f41755x;

    /* JADX INFO: renamed from: com.github.mikephil.charting.data.Entry$a */
    public static class C8527a implements Parcelable.Creator<Entry> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Entry createFromParcel(Parcel parcel) {
            return new Entry(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Entry[] newArray(int i10) {
            return new Entry[i10];
        }
    }

    public Entry(Parcel parcel) {
        this.f41755x = LlmConfig.TEMPERATURE_MIN;
        this.f41755x = parcel.readFloat();
        setY(parcel.readFloat());
        if (parcel.readInt() == 1) {
            setData(parcel.readParcelable(Object.class.getClassLoader()));
        }
    }

    public Entry copy() {
        return new Entry(this.f41755x, getY(), getData());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equalTo(Entry entry) {
        if (entry == null || entry.getData() != getData()) {
            return false;
        }
        float fAbs = Math.abs(entry.f41755x - this.f41755x);
        float f10 = AbstractC18453i.f94104e;
        return fAbs <= f10 && Math.abs(entry.getY() - getY()) <= f10;
    }

    public float getX() {
        return this.f41755x;
    }

    public void setX(float f10) {
        this.f41755x = f10;
    }

    public String toString() {
        return "Entry, x: " + this.f41755x + " y: " + getY();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.f41755x);
        parcel.writeFloat(getY());
        if (getData() == null) {
            parcel.writeInt(0);
        } else {
            if (!(getData() instanceof Parcelable)) {
                throw new ParcelFormatException("Cannot parcel an Entry with non-parcelable data");
            }
            parcel.writeInt(1);
            parcel.writeParcelable((Parcelable) getData(), i10);
        }
    }

    public Entry(float f10, float f11) {
        super(f11);
        this.f41755x = f10;
    }

    public Entry(float f10, float f11, Object obj) {
        super(f11, obj);
        this.f41755x = f10;
    }

    public Entry(float f10, float f11, Drawable drawable) {
        super(f11, drawable);
        this.f41755x = f10;
    }

    public Entry(float f10, float f11, Drawable drawable, Object obj) {
        super(f11, drawable, obj);
        this.f41755x = f10;
    }

    public Entry() {
        this.f41755x = LlmConfig.TEMPERATURE_MIN;
    }
}
