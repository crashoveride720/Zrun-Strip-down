package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PoiDetailInfo implements Parcelable {
    public static final Parcelable.Creator<PoiDetailInfo> CREATOR = new C3855a();

    /* JADX INFO: renamed from: a */
    private String f19355a;

    /* JADX INFO: renamed from: b */
    private LatLng f19356b;
    public String brand;

    /* JADX INFO: renamed from: c */
    private String f19357c;
    public int checkinNum;
    public int commentNum;

    /* JADX INFO: renamed from: d */
    private String f19358d;
    public String detailUrl;
    public int discountNum;
    public int distance;

    /* JADX INFO: renamed from: e */
    private String f19359e;
    public double environmentRating;

    /* JADX INFO: renamed from: f */
    private String f19360f;
    public double facilityRating;
    public int favoriteNum;

    /* JADX INFO: renamed from: g */
    private int f19361g;
    public int grouponNum;

    /* JADX INFO: renamed from: h */
    private String f19362h;
    public double hygieneRating;

    /* JADX INFO: renamed from: i */
    private String f19363i;
    public String image;
    public int imageNum;

    /* JADX INFO: renamed from: j */
    private String f19364j;

    /* JADX INFO: renamed from: k */
    private int f19365k;

    /* JADX INFO: renamed from: l */
    private List<PoiChildrenInfo> f19366l;

    /* JADX INFO: renamed from: m */
    private List<String> f19367m;

    /* JADX INFO: renamed from: n */
    private String f19368n;
    public LatLng naviLocation;
    public double overallRating;
    public double price;
    public double serviceRating;
    public String shopHours;
    public String tag;
    public double tasteRating;
    public double technologyRating;
    public String type;

    public PoiDetailInfo(Parcel parcel) {
        this.f19355a = parcel.readString();
        this.f19356b = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.f19357c = parcel.readString();
        this.f19358d = parcel.readString();
        this.f19359e = parcel.readString();
        this.f19360f = parcel.readString();
        this.f19362h = parcel.readString();
        this.f19363i = parcel.readString();
        this.f19364j = parcel.readString();
        this.f19365k = parcel.readInt();
        this.distance = parcel.readInt();
        this.type = parcel.readString();
        this.tag = parcel.readString();
        this.naviLocation = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.detailUrl = parcel.readString();
        this.price = parcel.readDouble();
        this.shopHours = parcel.readString();
        this.overallRating = parcel.readDouble();
        this.tasteRating = parcel.readDouble();
        this.serviceRating = parcel.readDouble();
        this.environmentRating = parcel.readDouble();
        this.facilityRating = parcel.readDouble();
        this.hygieneRating = parcel.readDouble();
        this.technologyRating = parcel.readDouble();
        this.imageNum = parcel.readInt();
        this.image = parcel.readString();
        this.grouponNum = parcel.readInt();
        this.discountNum = parcel.readInt();
        this.commentNum = parcel.readInt();
        this.favoriteNum = parcel.readInt();
        this.checkinNum = parcel.readInt();
        this.f19368n = parcel.readString();
        this.f19366l = parcel.createTypedArrayList(PoiChildrenInfo.CREATOR);
        ArrayList arrayList = new ArrayList();
        this.f19367m = arrayList;
        parcel.readStringList(arrayList);
        this.brand = parcel.readString();
        this.f19368n = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAdCode() {
        return this.f19361g;
    }

    public String getAddress() {
        return this.f19357c;
    }

    public String getArea() {
        return this.f19360f;
    }

    public String getBrand() {
        return this.brand;
    }

    public int getCheckinNum() {
        return this.checkinNum;
    }

    public String getCity() {
        return this.f19359e;
    }

    public int getCommentNum() {
        return this.commentNum;
    }

    public int getDetail() {
        return this.f19365k;
    }

    public String getDetailUrl() {
        return this.detailUrl;
    }

    public int getDiscountNum() {
        return this.discountNum;
    }

    public int getDistance() {
        return this.distance;
    }

    public double getEnvironmentRating() {
        return this.environmentRating;
    }

    public double getFacilityRating() {
        return this.facilityRating;
    }

    public int getFavoriteNum() {
        return this.favoriteNum;
    }

    public int getGrouponNum() {
        return this.grouponNum;
    }

    public double getHygieneRating() {
        return this.hygieneRating;
    }

    public String getImage() {
        return this.image;
    }

    public int getImageNum() {
        return this.imageNum;
    }

    public String getLabel() {
        return this.f19368n;
    }

    public LatLng getLocation() {
        return this.f19356b;
    }

    public String getName() {
        return this.f19355a;
    }

    public LatLng getNaviLocation() {
        return this.naviLocation;
    }

    public double getOverallRating() {
        return this.overallRating;
    }

    public List<String> getPhotos() {
        return this.f19367m;
    }

    public List<PoiChildrenInfo> getPoiChildrenInfoList() {
        return this.f19366l;
    }

    public double getPrice() {
        return this.price;
    }

    public String getProvince() {
        return this.f19358d;
    }

    public double getServiceRating() {
        return this.serviceRating;
    }

    public String getShopHours() {
        return this.shopHours;
    }

    public String getStreetId() {
        return this.f19364j;
    }

    public String getTag() {
        return this.tag;
    }

    public double getTasteRating() {
        return this.tasteRating;
    }

    public double getTechnologyRating() {
        return this.technologyRating;
    }

    public String getTelephone() {
        return this.f19362h;
    }

    public String getType() {
        return this.type;
    }

    public String getUid() {
        return this.f19363i;
    }

    public void setAdCode(int i10) {
        this.f19361g = i10;
    }

    public void setAddress(String str) {
        this.f19357c = str;
    }

    public void setArea(String str) {
        this.f19360f = str;
    }

    public void setBrand(String str) {
        this.brand = str;
    }

    public void setCheckinNum(int i10) {
        this.checkinNum = i10;
    }

    public void setCity(String str) {
        this.f19359e = str;
    }

    public void setCommentNum(int i10) {
        this.commentNum = i10;
    }

    public void setDetail(String str) {
        try {
            this.f19365k = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            this.f19365k = 0;
        }
    }

    public void setDetailUrl(String str) {
        this.detailUrl = str;
    }

    public void setDiscountNum(int i10) {
        this.discountNum = i10;
    }

    public void setDistance(int i10) {
        this.distance = i10;
    }

    public void setEnvironmentRating(double d10) {
        this.environmentRating = d10;
    }

    public void setFacilityRating(double d10) {
        this.facilityRating = d10;
    }

    public void setFavoriteNum(int i10) {
        this.favoriteNum = i10;
    }

    public void setGrouponNum(int i10) {
        this.grouponNum = i10;
    }

    public void setHygieneRating(double d10) {
        this.hygieneRating = d10;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public void setImageNum(int i10) {
        this.imageNum = i10;
    }

    public void setLabel(String str) {
        this.f19368n = str;
    }

    public void setLocation(LatLng latLng) {
        this.f19356b = latLng;
    }

    public void setName(String str) {
        this.f19355a = str;
    }

    public void setNaviLocation(LatLng latLng) {
        this.naviLocation = latLng;
    }

    public void setOverallRating(double d10) {
        this.overallRating = d10;
    }

    public void setPhotos(List<String> list) {
        this.f19367m = list;
    }

    public void setPoiChildrenInfoList(List<PoiChildrenInfo> list) {
        this.f19366l = list;
    }

    public void setPrice(double d10) {
        this.price = d10;
    }

    public void setProvince(String str) {
        this.f19358d = str;
    }

    public void setServiceRating(double d10) {
        this.serviceRating = d10;
    }

    public void setShopHours(String str) {
        this.shopHours = str;
    }

    public void setStreetId(String str) {
        this.f19364j = str;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public void setTasteRating(double d10) {
        this.tasteRating = d10;
    }

    public void setTechnologyRating(double d10) {
        this.technologyRating = d10;
    }

    public void setTelephone(String str) {
        this.f19362h = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUid(String str) {
        this.f19363i = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("PoiDetailInfo: name = ");
        stringBuffer.append(this.f19355a);
        stringBuffer.append("; location = ");
        LatLng latLng = this.f19356b;
        if (latLng != null) {
            stringBuffer.append(latLng.toString());
        } else {
            stringBuffer.append("null");
        }
        stringBuffer.append("; address = ");
        stringBuffer.append(this.f19357c);
        stringBuffer.append("; province = ");
        stringBuffer.append(this.f19358d);
        stringBuffer.append("; city = ");
        stringBuffer.append(this.f19359e);
        stringBuffer.append("; area = ");
        stringBuffer.append(this.f19360f);
        stringBuffer.append("; telephone = ");
        stringBuffer.append(this.f19362h);
        stringBuffer.append("; uid = ");
        stringBuffer.append(this.f19363i);
        stringBuffer.append("; detail = ");
        stringBuffer.append(this.f19365k);
        stringBuffer.append("; distance = ");
        stringBuffer.append(this.distance);
        stringBuffer.append("; type = ");
        stringBuffer.append(this.type);
        stringBuffer.append("; tag = ");
        stringBuffer.append(this.tag);
        stringBuffer.append("; naviLocation = ");
        LatLng latLng2 = this.naviLocation;
        if (latLng2 != null) {
            stringBuffer.append(latLng2.toString());
        } else {
            stringBuffer.append("null");
        }
        stringBuffer.append("; detailUrl = ");
        stringBuffer.append(this.detailUrl);
        stringBuffer.append("; price = ");
        stringBuffer.append(this.price);
        stringBuffer.append("; shopHours = ");
        stringBuffer.append(this.shopHours);
        stringBuffer.append("; overallRating = ");
        stringBuffer.append(this.overallRating);
        stringBuffer.append("; tasteRating = ");
        stringBuffer.append(this.tasteRating);
        stringBuffer.append("; serviceRating = ");
        stringBuffer.append(this.serviceRating);
        stringBuffer.append("; environmentRating = ");
        stringBuffer.append(this.environmentRating);
        stringBuffer.append("; facilityRating = ");
        stringBuffer.append(this.facilityRating);
        stringBuffer.append("; hygieneRating = ");
        stringBuffer.append(this.hygieneRating);
        stringBuffer.append("; technologyRating = ");
        stringBuffer.append(this.technologyRating);
        stringBuffer.append("; imageNum = ");
        stringBuffer.append(this.imageNum);
        stringBuffer.append("; grouponNum = ");
        stringBuffer.append(this.grouponNum);
        stringBuffer.append("; discountNum = ");
        stringBuffer.append(this.discountNum);
        stringBuffer.append("; commentNum = ");
        stringBuffer.append(this.commentNum);
        stringBuffer.append("; favoriteNum = ");
        stringBuffer.append(this.favoriteNum);
        stringBuffer.append("; checkinNum = ");
        stringBuffer.append(this.checkinNum);
        stringBuffer.append("; label = ");
        stringBuffer.append(this.f19368n);
        List<PoiChildrenInfo> list = this.f19366l;
        if (list != null && !list.isEmpty()) {
            for (int i10 = 0; i10 < this.f19366l.size(); i10++) {
                stringBuffer.append("; The ");
                stringBuffer.append(i10);
                stringBuffer.append(" poiChildrenInfo is: ");
                PoiChildrenInfo poiChildrenInfo = this.f19366l.get(i10);
                if (poiChildrenInfo != null) {
                    stringBuffer.append(poiChildrenInfo.toString());
                } else {
                    stringBuffer.append("null");
                }
            }
        }
        return stringBuffer.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f19355a);
        parcel.writeParcelable(this.f19356b, i10);
        parcel.writeString(this.f19357c);
        parcel.writeString(this.f19358d);
        parcel.writeString(this.f19359e);
        parcel.writeString(this.f19360f);
        parcel.writeString(this.f19362h);
        parcel.writeString(this.f19363i);
        parcel.writeString(this.f19364j);
        parcel.writeInt(this.f19365k);
        parcel.writeInt(this.distance);
        parcel.writeString(this.type);
        parcel.writeString(this.tag);
        parcel.writeParcelable(this.naviLocation, i10);
        parcel.writeString(this.detailUrl);
        parcel.writeDouble(this.price);
        parcel.writeString(this.shopHours);
        parcel.writeDouble(this.overallRating);
        parcel.writeDouble(this.tasteRating);
        parcel.writeDouble(this.serviceRating);
        parcel.writeDouble(this.environmentRating);
        parcel.writeDouble(this.facilityRating);
        parcel.writeDouble(this.hygieneRating);
        parcel.writeDouble(this.technologyRating);
        parcel.writeInt(this.imageNum);
        parcel.writeString(this.image);
        parcel.writeInt(this.grouponNum);
        parcel.writeInt(this.discountNum);
        parcel.writeInt(this.commentNum);
        parcel.writeInt(this.favoriteNum);
        parcel.writeInt(this.checkinNum);
        parcel.writeString(this.f19368n);
        parcel.writeTypedList(this.f19366l);
        parcel.writeStringList(this.f19367m);
        parcel.writeString(this.brand);
        parcel.writeString(this.f19368n);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.core.PoiDetailInfo$a */
    public static class C3855a implements Parcelable.Creator<PoiDetailInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiDetailInfo createFromParcel(Parcel parcel) {
            return new PoiDetailInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiDetailInfo[] newArray(int i10) {
            return new PoiDetailInfo[i10];
        }
    }

    public PoiDetailInfo() {
    }
}
