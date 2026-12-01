package com.baidu.platform.comapi.bikenavi.p172ui;

import android.content.Context;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.map.MapLanguage;
import com.baidu.platform.comapi.wnplatform.p222o.AbstractC7846a;

/* JADX INFO: loaded from: classes3.dex */
public class BikeUiRes extends AbstractC7846a {
    public BikeUiRes(Context context, MapLanguage mapLanguage) {
        super(context, mapLanguage);
    }

    /* JADX INFO: renamed from: b0 */
    public int m40289b0() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_bike_already_riding_en : C3594R.string.sdk_bike_already_riding;
    }

    /* JADX INFO: renamed from: c0 */
    public int m40290c0() {
        return this.f38239b == MapLanguage.ENGLISH ? C3594R.string.sdk_bike_cycling_to_open_areas_en : C3594R.string.sdk_bike_cycling_to_open_areas;
    }
}
