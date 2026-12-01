package com.baidu.mapapi.search.poi;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class PoiFilter implements Parcelable {

    /* JADX INFO: renamed from: b */
    private String f19470b;

    /* JADX INFO: renamed from: c */
    private String f19471c;

    /* JADX INFO: renamed from: d */
    private String f19472d;

    /* JADX INFO: renamed from: e */
    private String f19473e;

    /* JADX INFO: renamed from: f */
    private String f19474f;

    /* JADX INFO: renamed from: a */
    private static Map<SortName, String> f19469a = new HashMap();
    public static final Parcelable.Creator<PoiFilter> CREATOR = new C3877a();

    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private String f19475a;

        /* JADX INFO: renamed from: b */
        private String f19476b;

        /* JADX INFO: renamed from: c */
        private String f19477c;

        /* JADX INFO: renamed from: d */
        private String f19478d;

        /* JADX INFO: renamed from: e */
        private String f19479e;

        public Builder() {
            PoiFilter.f19469a.put(SortName.HotelSortName.DEFAULT, "default");
            PoiFilter.f19469a.put(SortName.HotelSortName.HOTEL_LEVEL, MapBundleKey.MapObjKey.OBJ_LEVEL);
            PoiFilter.f19469a.put(SortName.HotelSortName.HOTEL_PRICE, "price");
            PoiFilter.f19469a.put(SortName.HotelSortName.HOTEL_DISTANCE, "distance");
            PoiFilter.f19469a.put(SortName.HotelSortName.HOTEL_HEALTH_SCORE, "health_score");
            PoiFilter.f19469a.put(SortName.HotelSortName.HOTEL_TOTAL_SCORE, "total_score");
            PoiFilter.f19469a.put(SortName.CaterSortName.DEFAULT, "default");
            PoiFilter.f19469a.put(SortName.CaterSortName.CATER_DISTANCE, "distance");
            PoiFilter.f19469a.put(SortName.CaterSortName.CATER_PRICE, "price");
            PoiFilter.f19469a.put(SortName.CaterSortName.CATER_OVERALL_RATING, "overall_rating");
            PoiFilter.f19469a.put(SortName.CaterSortName.CATER_SERVICE_RATING, "service_rating");
            PoiFilter.f19469a.put(SortName.CaterSortName.CATER_TASTE_RATING, "taste_rating");
            PoiFilter.f19469a.put(SortName.LifeSortName.DEFAULT, "default");
            PoiFilter.f19469a.put(SortName.LifeSortName.PRICE, "price");
            PoiFilter.f19469a.put(SortName.LifeSortName.LIFE_COMMENT_RATING, "comment_num");
            PoiFilter.f19469a.put(SortName.LifeSortName.LIFE_OVERALL_RATING, "overall_rating");
            PoiFilter.f19469a.put(SortName.LifeSortName.DISTANCE, "distance");
        }

        public PoiFilter build() {
            return new PoiFilter(this.f19475a, this.f19476b, this.f19477c, this.f19479e, this.f19478d);
        }

        public Builder industryType(IndustryType industryType) {
            int i10 = C3878b.f19484a[industryType.ordinal()];
            if (i10 == 1) {
                this.f19475a = "hotel";
                return this;
            }
            if (i10 == 2) {
                this.f19475a = "cater";
                return this;
            }
            if (i10 != 3) {
                this.f19475a = "";
                return this;
            }
            this.f19475a = "life";
            return this;
        }

        public Builder isDiscount(boolean z10) {
            if (z10) {
                this.f19479e = "1";
                return this;
            }
            this.f19479e = "0";
            return this;
        }

        public Builder isGroupon(boolean z10) {
            if (z10) {
                this.f19478d = "1";
                return this;
            }
            this.f19478d = "0";
            return this;
        }

        public Builder sortName(SortName sortName) {
            if (sortName != null) {
                this.f19476b = (String) PoiFilter.f19469a.get(sortName);
            }
            return this;
        }

        public Builder sortRule(int i10) {
            this.f19477c = i10 + "";
            return this;
        }
    }

    public enum IndustryType {
        HOTEL,
        CATER,
        LIFE
    }

    public interface SortName {

        public enum CaterSortName implements SortName {
            DEFAULT,
            CATER_PRICE,
            CATER_DISTANCE,
            CATER_TASTE_RATING,
            CATER_OVERALL_RATING,
            CATER_SERVICE_RATING
        }

        public enum HotelSortName implements SortName {
            DEFAULT,
            HOTEL_PRICE,
            HOTEL_DISTANCE,
            HOTEL_TOTAL_SCORE,
            HOTEL_LEVEL,
            HOTEL_HEALTH_SCORE
        }

        public enum LifeSortName implements SortName {
            DEFAULT,
            PRICE,
            DISTANCE,
            LIFE_OVERALL_RATING,
            LIFE_COMMENT_RATING
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.poi.PoiFilter$b */
    public static /* synthetic */ class C3878b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f19484a;

        static {
            int[] iArr = new int[IndustryType.values().length];
            f19484a = iArr;
            try {
                iArr[IndustryType.HOTEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19484a[IndustryType.CATER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19484a[IndustryType.LIFE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public PoiFilter(Parcel parcel) {
        this.f19470b = "";
        this.f19471c = "";
        this.f19472d = "";
        this.f19473e = "";
        this.f19474f = "";
        this.f19470b = parcel.readString();
        this.f19471c = parcel.readString();
        this.f19472d = parcel.readString();
        this.f19474f = parcel.readString();
        this.f19473e = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(this.f19470b)) {
            sb2.append("industry_type:");
            sb2.append(this.f19470b);
            sb2.append("|");
        }
        if (!TextUtils.isEmpty(this.f19471c)) {
            sb2.append("sort_name:");
            sb2.append(this.f19471c);
            sb2.append("|");
        }
        if (!TextUtils.isEmpty(this.f19472d)) {
            sb2.append("sort_rule:");
            sb2.append(this.f19472d);
            sb2.append("|");
        }
        if (!TextUtils.isEmpty(this.f19474f)) {
            sb2.append("discount:");
            sb2.append(this.f19474f);
            sb2.append("|");
        }
        if (!TextUtils.isEmpty(this.f19473e)) {
            sb2.append("groupon:");
            sb2.append(this.f19473e);
            sb2.append("|");
        }
        if (!TextUtils.isEmpty(sb2.toString())) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f19470b);
        parcel.writeString(this.f19471c);
        parcel.writeString(this.f19472d);
        parcel.writeString(this.f19474f);
        parcel.writeString(this.f19473e);
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.search.poi.PoiFilter$a */
    public static class C3877a implements Parcelable.Creator<PoiFilter> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiFilter createFromParcel(Parcel parcel) {
            return new PoiFilter(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiFilter[] newArray(int i10) {
            return new PoiFilter[i10];
        }
    }

    public PoiFilter(String str, String str2, String str3, String str4, String str5) {
        this.f19470b = str;
        this.f19471c = str2;
        this.f19472d = str3;
        this.f19474f = str4;
        this.f19473e = str5;
    }
}
