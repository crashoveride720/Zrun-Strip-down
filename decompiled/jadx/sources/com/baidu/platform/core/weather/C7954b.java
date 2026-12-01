package com.baidu.platform.core.weather;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.weather.WeatherDataType;
import com.baidu.mapapi.search.weather.WeatherSearchOption;
import com.baidu.mapapi.search.weather.WeatherServerType;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.domain.InterfaceC7957b;
import com.umeng.analytics.pro.C11807bt;

/* JADX INFO: renamed from: com.baidu.platform.core.weather.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7954b extends AbstractC7566c {

    /* JADX INFO: renamed from: e */
    WeatherSearchOption f38426e;

    /* JADX INFO: renamed from: com.baidu.platform.core.weather.b$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f38427a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f38428b;

        /* JADX INFO: renamed from: c */
        static final /* synthetic */ int[] f38429c;

        static {
            int[] iArr = new int[LanguageType.values().length];
            f38429c = iArr;
            try {
                iArr[LanguageType.LanguageTypeEnglish.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38429c[LanguageType.LanguageTypeChinese.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[CoordType.values().length];
            f38428b = iArr2;
            try {
                iArr2[CoordType.BD09LL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f38428b[CoordType.GCJ02.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr3 = new int[WeatherDataType.values().length];
            f38427a = iArr3;
            try {
                iArr3[WeatherDataType.WEATHER_DATA_TYPE_REAL_TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f38427a[WeatherDataType.WEATHER_DATA_TYPE_FORECASTS_FOR_DAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f38427a[WeatherDataType.WEATHER_DATA_TYPE_FORECASTS_FOR_HOUR.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f38427a[WeatherDataType.WEATHER_DATA_TYPE_LIFE_INDEX.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f38427a[WeatherDataType.WEATHER_DATA_TYPE_ALERT.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f38427a[WeatherDataType.WEATHER_DATA_TYPE_ALL.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public C7954b(WeatherSearchOption weatherSearchOption) {
        this.f38426e = weatherSearchOption;
        m42650a(weatherSearchOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42650a(WeatherSearchOption weatherSearchOption) {
        if (!TextUtils.isEmpty(weatherSearchOption.getDistrictID())) {
            this.f36397d.m42675a("district_id", weatherSearchOption.getDistrictID());
        }
        if (weatherSearchOption.getLocation() != null) {
            LatLng latLng = new LatLng(weatherSearchOption.getLocation().latitude, weatherSearchOption.getLocation().longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng = CoordTrans.gcjToBaidu(latLng);
            }
            this.f36397d.m42675a("location", latLng.longitude + SystemInfoUtil.COMMA + latLng.latitude);
            this.f36397d.m42675a("coordtype", m42647a(CoordType.BD09LL));
        }
        if (weatherSearchOption.getDataType() != null) {
            this.f36397d.m42675a("data_type", m42649a(weatherSearchOption.getDataType()));
        }
        if (weatherSearchOption.getLanguageType() != null) {
            this.f36397d.m42675a(C11807bt.f67003N, m42648a(weatherSearchOption.getLanguageType()));
        }
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        WeatherSearchOption weatherSearchOption = this.f38426e;
        if (weatherSearchOption == null) {
            return "";
        }
        if (weatherSearchOption.getServerType() == WeatherServerType.LANGUAGE_SERVER_TYPE_ABROAD) {
            return interfaceC7957b.mo42657g();
        }
        return interfaceC7957b.mo42661k();
    }

    /* JADX INFO: renamed from: a */
    private String m42649a(WeatherDataType weatherDataType) {
        switch (a.f38427a[weatherDataType.ordinal()]) {
            case 1:
                return "now";
            case 2:
                return "fc";
            case 3:
                return "fc_hour";
            case 4:
                return "index";
            case 5:
                return "alert";
            case 6:
                return "all";
            default:
                return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private String m42647a(CoordType coordType) {
        int i10 = a.f38428b[coordType.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? "" : "gcj02";
        }
        return "bd09ll";
    }

    /* JADX INFO: renamed from: a */
    private String m42648a(LanguageType languageType) {
        int i10 = a.f38429c[languageType.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? "" : "cn";
        }
        return "en";
    }
}
