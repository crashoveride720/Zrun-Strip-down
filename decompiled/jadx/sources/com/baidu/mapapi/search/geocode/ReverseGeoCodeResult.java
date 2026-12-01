package com.baidu.mapapi.search.geocode;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.PoiInfo;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ReverseGeoCodeResult extends SearchResult {
    public static final Parcelable.Creator<ReverseGeoCodeResult> CREATOR = new C3874a();

    /* JADX INFO: renamed from: a */
    private String f19442a;

    /* JADX INFO: renamed from: b */
    private String f19443b;

    /* JADX INFO: renamed from: c */
    private AddressComponent f19444c;

    /* JADX INFO: renamed from: d */
    private LatLng f19445d;

    /* JADX INFO: renamed from: e */
    private int f19446e;

    /* JADX INFO: renamed from: f */
    private List<PoiInfo> f19447f;

    /* JADX INFO: renamed from: g */
    private String f19448g;

    /* JADX INFO: renamed from: h */
    private String f19449h;

    /* JADX INFO: renamed from: i */
    private List<PoiRegionsInfo> f19450i;

    /* JADX INFO: renamed from: j */
    private List<RoadInfo> f19451j;

    /* JADX INFO: renamed from: k */
    private int f19452k;

    public ReverseGeoCodeResult(Parcel parcel) {
        super(parcel);
        this.f19442a = parcel.readString();
        this.f19443b = parcel.readString();
        this.f19444c = (AddressComponent) parcel.readParcelable(AddressComponent.class.getClassLoader());
        this.f19445d = (LatLng) parcel.readValue(LatLng.class.getClassLoader());
        this.f19447f = parcel.createTypedArrayList(PoiInfo.CREATOR);
        this.f19448g = parcel.readString();
        this.f19449h = parcel.readString();
        this.f19450i = parcel.createTypedArrayList(PoiRegionsInfo.CREATOR);
        this.f19451j = parcel.createTypedArrayList(RoadInfo.CREATOR);
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAdcode() {
        return this.f19452k;
    }

    public String getAddress() {
        return this.f19443b;
    }

    public AddressComponent getAddressDetail() {
        return this.f19444c;
    }

    public String getBusinessCircle() {
        return this.f19442a;
    }

    public int getCityCode() {
        return this.f19446e;
    }

    public String getFormattedPoiAddress() {
        return this.f19449h;
    }

    public LatLng getLocation() {
        return this.f19445d;
    }

    public List<PoiInfo> getPoiList() {
        return this.f19447f;
    }

    public List<PoiRegionsInfo> getPoiRegionsInfoList() {
        return this.f19450i;
    }

    public List<RoadInfo> getRoadInfoList() {
        return this.f19451j;
    }

    public String getSematicDescription() {
        return this.f19448g;
    }

    public void setAdcode(int i10) {
        this.f19452k = i10;
    }

    public void setAddress(String str) {
        this.f19443b = str;
    }

    public void setAddressDetail(AddressComponent addressComponent) {
        this.f19444c = addressComponent;
    }

    public void setBusinessCircle(String str) {
        this.f19442a = str;
    }

    public void setCityCode(int i10) {
        this.f19446e = i10;
    }

    public void setFormattedPoiAddress(String str) {
        this.f19449h = str;
    }

    public void setLocation(LatLng latLng) {
        this.f19445d = latLng;
    }

    public void setPoiList(List<PoiInfo> list) {
        this.f19447f = list;
    }

    public void setPoiRegionsInfoList(List<PoiRegionsInfo> list) {
        this.f19450i = list;
    }

    public void setRoadInfoList(List<RoadInfo> list) {
        this.f19451j = list;
    }

    public void setSematicDescription(String str) {
        this.f19448g = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("ReverseGeoCodeResult: \nbusinessCircle = ");
        stringBuffer.append(this.f19442a);
        stringBuffer.append("; address = ");
        stringBuffer.append(this.f19443b);
        stringBuffer.append("; location = ");
        stringBuffer.append(this.f19445d);
        stringBuffer.append("; sematicDescription = ");
        stringBuffer.append(this.f19448g);
        stringBuffer.append("; formattedPoiAddress = ");
        stringBuffer.append(this.f19449h);
        if (this.f19444c != null) {
            stringBuffer.append("\n#AddressComponent Info BEGIN# \nstreetNumber = ");
            stringBuffer.append(this.f19444c.streetNumber);
            stringBuffer.append("; street = ");
            stringBuffer.append(this.f19444c.street);
            stringBuffer.append("; town = ");
            stringBuffer.append(this.f19444c.town);
            stringBuffer.append("; district = ");
            stringBuffer.append(this.f19444c.district);
            stringBuffer.append("; city = ");
            stringBuffer.append(this.f19444c.city);
            stringBuffer.append("; province = ");
            stringBuffer.append(this.f19444c.province);
            stringBuffer.append("; countryName = ");
            stringBuffer.append(this.f19444c.countryName);
            stringBuffer.append("; countryCode = ");
            stringBuffer.append(this.f19444c.countryCode);
            stringBuffer.append("; adcode = ");
            stringBuffer.append(this.f19444c.adcode);
            stringBuffer.append("; direction = ");
            stringBuffer.append(this.f19444c.direction);
            stringBuffer.append("; distance = ");
            stringBuffer.append(this.f19444c.distance);
            stringBuffer.append("; countryCodeIso = ");
            stringBuffer.append(this.f19444c.countryCodeIso);
            stringBuffer.append("; countryCodeIso2 = ");
            stringBuffer.append(this.f19444c.countryCodeIso2);
            stringBuffer.append("; townCode = ");
            stringBuffer.append(this.f19444c.townCode);
            stringBuffer.append("; cityLevel = ");
            stringBuffer.append(this.f19444c.cityLevel);
            stringBuffer.append("\n#AddressComponent Info END# \n");
        }
        List<PoiRegionsInfo> list = this.f19450i;
        if (list != null && !list.isEmpty()) {
            stringBuffer.append("\n#PoiRegions Info  BEGIN#");
            for (int i10 = 0; i10 < this.f19450i.size(); i10++) {
                PoiRegionsInfo poiRegionsInfo = this.f19450i.get(i10);
                if (poiRegionsInfo != null) {
                    stringBuffer.append("\ndirectionDesc = ");
                    stringBuffer.append(poiRegionsInfo.getDirectionDesc());
                    stringBuffer.append("; regionName = ");
                    stringBuffer.append(poiRegionsInfo.getRegionName());
                    stringBuffer.append("; regionTag = ");
                    stringBuffer.append(poiRegionsInfo.getRegionTag());
                }
            }
            stringBuffer.append("\n#PoiRegions Info  END# \n");
        }
        List<PoiInfo> list2 = this.f19447f;
        if (list2 != null && !list2.isEmpty()) {
            stringBuffer.append("\n #PoiList Info  BEGIN#");
            for (int i11 = 0; i11 < this.f19447f.size(); i11++) {
                PoiInfo poiInfo = this.f19447f.get(i11);
                if (poiInfo != null) {
                    stringBuffer.append("\n address = ");
                    stringBuffer.append(poiInfo.getAddress());
                    stringBuffer.append("; phoneNumber = ");
                    stringBuffer.append(poiInfo.getPhoneNum());
                    stringBuffer.append("; uid = ");
                    stringBuffer.append(poiInfo.getUid());
                    stringBuffer.append("; postCode = ");
                    stringBuffer.append(poiInfo.getPostCode());
                    stringBuffer.append("; name = ");
                    stringBuffer.append(poiInfo.getName());
                    stringBuffer.append("; location = ");
                    stringBuffer.append(poiInfo.getLocation());
                    stringBuffer.append("; city = ");
                    stringBuffer.append(poiInfo.getCity());
                    stringBuffer.append("; direction = ");
                    stringBuffer.append(poiInfo.getDirection());
                    stringBuffer.append("; distance = ");
                    stringBuffer.append(poiInfo.getDistance());
                    if (poiInfo.getParentPoi() != null) {
                        stringBuffer.append("\n parentPoiAddress = ");
                        stringBuffer.append(poiInfo.getParentPoi().getParentPoiAddress());
                        stringBuffer.append("; parentPoiDirection = ");
                        stringBuffer.append(poiInfo.getParentPoi().getParentPoiDirection());
                        stringBuffer.append("; parentPoiDistance = ");
                        stringBuffer.append(poiInfo.getParentPoi().getParentPoiDistance());
                        stringBuffer.append("; parentPoiName = ");
                        stringBuffer.append(poiInfo.getParentPoi().getParentPoiName());
                        stringBuffer.append("; parentPoiTag = ");
                        stringBuffer.append(poiInfo.getParentPoi().getParentPoiTag());
                        stringBuffer.append("; parentPoiUid = ");
                        stringBuffer.append(poiInfo.getParentPoi().getParentPoiUid());
                        stringBuffer.append("; parentPoiLocation = ");
                        stringBuffer.append(poiInfo.getParentPoi().getParentPoiLocation());
                    }
                }
            }
            stringBuffer.append("\n #PoiList Info  END# \n");
        }
        List<RoadInfo> list3 = this.f19451j;
        if (list3 != null && !list3.isEmpty()) {
            stringBuffer.append("\n #RoadInfoList Info  BEGIN#");
            for (int i12 = 0; i12 < this.f19451j.size(); i12++) {
                RoadInfo roadInfo = this.f19451j.get(i12);
                if (roadInfo != null) {
                    stringBuffer.append("; name = ");
                    stringBuffer.append(roadInfo.name);
                    stringBuffer.append("; distance = ");
                    stringBuffer.append(roadInfo.distance);
                }
            }
            stringBuffer.append("\n #RoadInfoList Info  END# \n");
        }
        return stringBuffer.toString();
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeString(this.f19442a);
        parcel.writeString(this.f19443b);
        parcel.writeParcelable(this.f19444c, 0);
        parcel.writeValue(this.f19445d);
        parcel.writeTypedList(this.f19447f);
        parcel.writeString(this.f19448g);
        parcel.writeString(this.f19449h);
        parcel.writeTypedList(this.f19450i);
        parcel.writeTypedList(this.f19451j);
    }

    public static class AddressComponent implements Parcelable {
        public static final Parcelable.Creator<AddressComponent> CREATOR = new C3871a();
        public int adcode;
        public String city;
        public int cityLevel;
        public int countryCode;
        public String countryCodeIso;
        public String countryCodeIso2;
        public String countryName;
        public String direction;
        public String distance;
        public String district;
        public String province;
        public String street;
        public String streetNumber;
        public String town;
        public String townCode;

        public AddressComponent(Parcel parcel) {
            this.streetNumber = parcel.readString();
            this.street = parcel.readString();
            this.town = parcel.readString();
            this.district = parcel.readString();
            this.city = parcel.readString();
            this.province = parcel.readString();
            this.countryName = parcel.readString();
            this.countryCode = parcel.readInt();
            this.adcode = parcel.readInt();
            this.direction = parcel.readString();
            this.distance = parcel.readString();
            this.countryCodeIso = parcel.readString();
            this.countryCodeIso2 = parcel.readString();
            this.townCode = parcel.readString();
            this.cityLevel = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getDirection() {
            return this.direction;
        }

        public String getDistance() {
            return this.distance;
        }

        public String getTown() {
            return this.town;
        }

        public void setDirection(String str) {
            this.direction = str;
        }

        public void setDistance(String str) {
            this.distance = str;
        }

        public void setTown(String str) {
            this.town = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.streetNumber);
            parcel.writeString(this.street);
            parcel.writeString(this.town);
            parcel.writeString(this.district);
            parcel.writeString(this.city);
            parcel.writeString(this.province);
            parcel.writeString(this.countryName);
            parcel.writeInt(this.countryCode);
            parcel.writeInt(this.adcode);
            parcel.writeString(this.direction);
            parcel.writeString(this.distance);
            parcel.writeString(this.countryCodeIso);
            parcel.writeString(this.countryCodeIso2);
            parcel.writeString(this.townCode);
            parcel.writeInt(this.cityLevel);
        }

        /* JADX INFO: renamed from: com.baidu.mapapi.search.geocode.ReverseGeoCodeResult$AddressComponent$a */
        public static class C3871a implements Parcelable.Creator<AddressComponent> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public AddressComponent createFromParcel(Parcel parcel) {
                return new AddressComponent(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public AddressComponent[] newArray(int i10) {
                return new AddressComponent[i10];
            }
        }

        public AddressComponent() {
        }
    }

    public static class PoiRegionsInfo implements Parcelable {
        public static final Parcelable.Creator<PoiRegionsInfo> CREATOR = new C3872a();
        public String directionDesc;
        public String regionName;
        public String regionTag;

        public PoiRegionsInfo(Parcel parcel) {
            this.directionDesc = parcel.readString();
            this.regionName = parcel.readString();
            this.regionTag = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getDirectionDesc() {
            return this.directionDesc;
        }

        public String getRegionName() {
            return this.regionName;
        }

        public String getRegionTag() {
            return this.regionTag;
        }

        public void setDirectionDesc(String str) {
            this.directionDesc = str;
        }

        public void setRegionName(String str) {
            this.regionName = str;
        }

        public void setRegionTag(String str) {
            this.regionTag = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.directionDesc);
            parcel.writeString(this.regionName);
            parcel.writeString(this.regionTag);
        }

        /* JADX INFO: renamed from: com.baidu.mapapi.search.geocode.ReverseGeoCodeResult$PoiRegionsInfo$a */
        public static class C3872a implements Parcelable.Creator<PoiRegionsInfo> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public PoiRegionsInfo createFromParcel(Parcel parcel) {
                return new PoiRegionsInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public PoiRegionsInfo[] newArray(int i10) {
                return new PoiRegionsInfo[i10];
            }
        }

        public PoiRegionsInfo() {
        }
    }

    public static class RoadInfo implements Parcelable {
        public static final Parcelable.Creator<RoadInfo> CREATOR = new C3873a();
        public String distance;
        public String name;

        public RoadInfo(Parcel parcel) {
            this.name = parcel.readString();
            this.distance = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.name);
            parcel.writeString(this.distance);
        }

        /* JADX INFO: renamed from: com.baidu.mapapi.search.geocode.ReverseGeoCodeResult$RoadInfo$a */
        public static class C3873a implements Parcelable.Creator<RoadInfo> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public RoadInfo createFromParcel(Parcel parcel) {
                return new RoadInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public RoadInfo[] newArray(int i10) {
                return new RoadInfo[i10];
            }
        }

        public RoadInfo() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.geocode.ReverseGeoCodeResult$a */
    public static class C3874a implements Parcelable.Creator<ReverseGeoCodeResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReverseGeoCodeResult createFromParcel(Parcel parcel) {
            return new ReverseGeoCodeResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReverseGeoCodeResult[] newArray(int i10) {
            return new ReverseGeoCodeResult[i10];
        }
    }

    public ReverseGeoCodeResult() {
    }
}
