package com.baidu.navisdk.adapter;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class BNRoutePlanNode implements Parcelable, Cloneable {
    public static final Parcelable.Creator<BNRoutePlanNode> CREATOR = new Parcelable.Creator<BNRoutePlanNode>() { // from class: com.baidu.navisdk.adapter.BNRoutePlanNode.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BNRoutePlanNode createFromParcel(Parcel parcel) {
            return new BNRoutePlanNode(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BNRoutePlanNode[] newArray(int i10) {
            return new BNRoutePlanNode[i10];
        }
    };
    private float mAltitude;
    private String mBuildingId;
    private String mDescription;
    private int mDistrictID;
    private String mFloorId;
    private int mFrom;
    private float mGPSAccuracy;
    private float mGPSAngle;
    private float mGPSSpeed;
    private String mId;
    private double mLatitude;
    private double mLongitude;
    private String mName;
    private int mNodePrefer;

    public static class Builder {
        private String mBuildingId;
        private String mDescription;
        private String mFloorId;
        private double mLatitude;
        private double mLongitude;
        private String mName;
        private int mFrom = 1;
        private int mDistrictID = 0;
        private String mId = "";
        private float mGPSAngle = -2.0f;
        private float mGPSAccuracy = -2.0f;
        private float mGPSSpeed = -2.0f;
        private float mAltitude = -1.0f;
        private int mNodePrefer = 1;

        public Builder altitude(float f10) {
            this.mAltitude = f10;
            return this;
        }

        public BNRoutePlanNode build() {
            return new BNRoutePlanNode(this.mFrom, this.mId, this.mLongitude, this.mLatitude, this.mName, this.mDescription, this.mDistrictID, this.mGPSAngle, this.mGPSAccuracy, this.mGPSSpeed, this.mAltitude, this.mBuildingId, this.mFloorId, this.mNodePrefer);
        }

        public Builder buildingID(String str) {
            this.mBuildingId = str;
            return this;
        }

        public Builder description(String str) {
            this.mDescription = str;
            return this;
        }

        public Builder districtID(int i10) {
            this.mDistrictID = i10;
            return this;
        }

        public Builder floorId(String str) {
            this.mFloorId = str;
            return this;
        }

        public Builder gpsAccuracy(float f10) {
            this.mGPSAccuracy = f10;
            return this;
        }

        public Builder gpsAngle(float f10) {
            this.mGPSAngle = f10;
            return this;
        }

        public Builder gpsSpeed(float f10) {
            this.mGPSSpeed = f10;
            return this;
        }

        /* JADX INFO: renamed from: id */
        public Builder m18780id(String str) {
            this.mId = str;
            return this;
        }

        public Builder isMyLocation(boolean z10) {
            if (!z10) {
                this.mFrom = 1;
                return this;
            }
            this.mFrom = 3;
            this.mName = "我的位置";
            return this;
        }

        public Builder latitude(double d10) {
            this.mLatitude = d10;
            return this;
        }

        public Builder longitude(double d10) {
            this.mLongitude = d10;
            return this;
        }

        public Builder name(String str) {
            this.mName = str;
            return this;
        }

        public Builder nodePrefer(int i10) {
            this.mNodePrefer = i10;
            return this;
        }
    }

    public BNRoutePlanNode(Parcel parcel) {
        this.mFrom = 1;
        this.mGPSAngle = -1.0f;
        this.mGPSAccuracy = -1.0f;
        this.mGPSSpeed = -1.0f;
        this.mAltitude = -1.0f;
        this.mNodePrefer = 1;
        this.mFrom = parcel.readInt();
        this.mDistrictID = parcel.readInt();
        this.mId = parcel.readString();
        this.mName = parcel.readString();
        this.mDescription = parcel.readString();
        this.mLatitude = parcel.readDouble();
        this.mLongitude = parcel.readDouble();
        this.mGPSAngle = parcel.readFloat();
        this.mGPSAccuracy = parcel.readFloat();
        this.mGPSSpeed = parcel.readFloat();
        this.mAltitude = parcel.readFloat();
        this.mNodePrefer = parcel.readInt();
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public BNRoutePlanNode m99639clone() throws CloneNotSupportedException {
        BNRoutePlanNode bNRoutePlanNode = (BNRoutePlanNode) super.clone();
        String str = this.mId;
        if (str != null) {
            bNRoutePlanNode.mId = str;
        }
        String str2 = this.mDescription;
        if (str2 != null) {
            bNRoutePlanNode.mDescription = str2;
        }
        String str3 = this.mName;
        if (str3 != null) {
            bNRoutePlanNode.mName = str3;
        }
        int i10 = this.mNodePrefer;
        if (i10 != 1) {
            bNRoutePlanNode.mNodePrefer = i10;
        }
        return bNRoutePlanNode;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || BNRoutePlanNode.class != obj.getClass()) {
            return false;
        }
        BNRoutePlanNode bNRoutePlanNode = (BNRoutePlanNode) obj;
        if (this.mFrom == bNRoutePlanNode.mFrom && this.mDistrictID == bNRoutePlanNode.mDistrictID && Double.compare(bNRoutePlanNode.mLatitude, this.mLatitude) == 0 && Double.compare(bNRoutePlanNode.mLongitude, this.mLongitude) == 0 && Float.compare(bNRoutePlanNode.mGPSAngle, this.mGPSAngle) == 0 && Float.compare(bNRoutePlanNode.mGPSAccuracy, this.mGPSAccuracy) == 0 && Float.compare(bNRoutePlanNode.mGPSSpeed, this.mGPSSpeed) == 0 && Float.compare(bNRoutePlanNode.mAltitude, this.mAltitude) == 0 && this.mNodePrefer == bNRoutePlanNode.mNodePrefer && Objects.equals(this.mId, bNRoutePlanNode.mId) && Objects.equals(this.mName, bNRoutePlanNode.mName)) {
            return Objects.equals(this.mDescription, bNRoutePlanNode.mDescription);
        }
        return false;
    }

    public float getAltitude() {
        return this.mAltitude;
    }

    public String getBuildingId() {
        return this.mBuildingId;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public int getDistrictID() {
        return this.mDistrictID;
    }

    public String getFloorId() {
        return this.mFloorId;
    }

    public int getFrom() {
        return this.mFrom;
    }

    public float getGPSAccuracy() {
        return this.mGPSAccuracy;
    }

    public float getGPSAngle() {
        return this.mGPSAngle;
    }

    public float getGPSSpeed() {
        return this.mGPSSpeed;
    }

    public String getId() {
        return this.mId;
    }

    public double getLatitude() {
        return this.mLatitude;
    }

    public double getLongitude() {
        return this.mLongitude;
    }

    public String getName() {
        return this.mName;
    }

    public int getNodePrefer() {
        return this.mNodePrefer;
    }

    public void setNodePrefer(int i10) {
        this.mNodePrefer = i10;
    }

    public String toString() {
        return "BNRoutePlanNode{mFrom=" + this.mFrom + ", mDistrictID=" + this.mDistrictID + ", mId='" + this.mId + "', mName='" + this.mName + "', mDescription='" + this.mDescription + "', mLatitude=" + this.mLatitude + ", mLongitude=" + this.mLongitude + ", mGPSAngle=" + this.mGPSAngle + ", mGPSAccuracy=" + this.mGPSAccuracy + ", mGPSSpeed=" + this.mGPSSpeed + ", mAltitude=" + this.mAltitude + ", mBuildingID=" + this.mBuildingId + ", mFloorId=" + this.mFloorId + ", mNodePrefer=" + this.mNodePrefer + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.mFrom);
        parcel.writeInt(this.mDistrictID);
        parcel.writeString(this.mId);
        parcel.writeString(this.mName);
        parcel.writeString(this.mDescription);
        parcel.writeDouble(this.mLatitude);
        parcel.writeDouble(this.mLongitude);
        parcel.writeFloat(this.mGPSAngle);
        parcel.writeFloat(this.mGPSAccuracy);
        parcel.writeFloat(this.mGPSSpeed);
        parcel.writeFloat(this.mAltitude);
        parcel.writeInt(this.mNodePrefer);
    }

    private BNRoutePlanNode(int i10, String str, double d10, double d11, String str2, String str3, int i11, float f10, float f11, float f12, float f13, String str4, String str5, int i12) {
        this.mFrom = i10;
        this.mId = str;
        this.mLongitude = d10;
        this.mLatitude = d11;
        this.mDistrictID = i11;
        this.mGPSAngle = f10;
        this.mGPSAccuracy = f11;
        this.mGPSSpeed = f12;
        this.mAltitude = f13;
        this.mBuildingId = str4;
        this.mFloorId = str5;
        this.mNodePrefer = i12;
        if (str2 == null) {
            this.mName = "";
        } else {
            this.mName = str2;
        }
        if (str3 == null) {
            this.mDescription = "";
        } else {
            this.mDescription = str3;
        }
    }
}
