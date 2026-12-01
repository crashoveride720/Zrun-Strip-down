package com.baidu.platform.comapi.wnplatform.p214h;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.ItemizedOverlay;
import com.baidu.mapapi.map.MarkerOptions;
import com.baidu.mapapi.model.LatLng;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.h.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7810b extends ItemizedOverlay {

    /* JADX INFO: renamed from: a */
    private View f38082a;

    /* JADX INFO: renamed from: b */
    private TextView f38083b;

    /* JADX INFO: renamed from: c */
    private ImageView f38084c;

    /* JADX INFO: renamed from: d */
    private Context f38085d;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.h.b$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        static final C7810b f38086a = new C7810b();
    }

    private C7810b() {
        super(null, C7699b.m41013m().m41117s().m42441e());
    }

    /* JADX INFO: renamed from: a */
    private BitmapDescriptor m42058a(Context context, int i10) {
        try {
            View viewInflate = ((Activity) context).getLayoutInflater().inflate(C3594R.layout.wsdk_node_overlay, (ViewGroup) null);
            this.f38082a = viewInflate;
            this.f38083b = (TextView) viewInflate.findViewById(C3594R.id.node_index_tv);
            this.f38084c = (ImageView) this.f38082a.findViewById(C3594R.id.node_index_iv);
            int iM41898c = WorkModeConfig.m41893b().m41898c();
            TextView textView = this.f38083b;
            if (iM41898c == 2) {
                textView.setText(i10 + "");
            } else {
                textView.setText("途");
            }
            this.f38082a.setDrawingCacheEnabled(true);
            this.f38082a.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            View view = this.f38082a;
            view.layout(0, 0, view.getMeasuredWidth(), this.f38082a.getMeasuredHeight());
            this.f38082a.buildDrawingCache();
            return BitmapDescriptorFactory.fromBitmap(this.f38082a.getDrawingCache());
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42061a(Context context, int[] iArr, int[] iArr2, int[] iArr3) {
        this.f38085d = context;
        Bundle bundle = new Bundle();
        removeAll();
        for (int i10 = 0; i10 < iArr.length; i10++) {
            bundle.putDouble("x", iArr[i10]);
            bundle.putDouble("y", iArr2[i10]);
            bundle.putInt("index", iArr3[i10]);
            m42060a(context, bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m42060a(Context context, Bundle bundle) {
        double d10 = bundle.getDouble("x");
        double d11 = bundle.getDouble("y");
        int i10 = bundle.getInt("index");
        C7799a.m42019c(MapItem.KEY_CLICK_TAG, "addItem:lng:" + d10 + "lat:" + d11 + "index:" + i10);
        new GeoPoint(d11, d10);
        LatLng latLng = new LatLng(d11, d10);
        MarkerOptions markerOptions = new MarkerOptions();
        BitmapDescriptor bitmapDescriptorM42058a = m42058a(context, i10);
        if (bitmapDescriptorM42058a != null) {
            markerOptions.icon(bitmapDescriptorM42058a);
            markerOptions.position(latLng);
            addItem(markerOptions);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C7810b m42059a() {
        return b.f38086a;
    }
}
