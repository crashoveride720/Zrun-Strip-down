package com.baidu.platform.comapi.wnplatform.p214h;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.ItemizedOverlay;
import com.baidu.mapapi.map.MarkerOptions;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.walknavi.model.RouteGuideKind;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p199k.p201e.C7764c;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.h.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7809a extends ItemizedOverlay {

    /* JADX INFO: renamed from: a */
    private View f38077a;

    /* JADX INFO: renamed from: b */
    private ImageView f38078b;

    /* JADX INFO: renamed from: c */
    private ImageView f38079c;

    /* JADX INFO: renamed from: d */
    private Context f38080d;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.h.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        static final C7809a f38081a = new C7809a();
    }

    private C7809a() {
        super(null, C7699b.m41013m().m41117s().m42441e());
    }

    /* JADX INFO: renamed from: a */
    private BitmapDescriptor m42054a(Context context, int i10, int i11) {
        try {
            View viewInflate = ((Activity) context).getLayoutInflater().inflate(C3594R.layout.wsdk_walk_type_overlay, (ViewGroup) null);
            this.f38077a = viewInflate;
            ImageView imageView = (ImageView) viewInflate.findViewById(C3594R.id.node_index_iv_up);
            this.f38078b = imageView;
            imageView.setImageResource(i10);
            ImageView imageView2 = (ImageView) this.f38077a.findViewById(C3594R.id.node_index_iv_down);
            this.f38079c = imageView2;
            imageView2.setImageResource(i11);
            this.f38077a.setDrawingCacheEnabled(true);
            this.f38077a.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            View view = this.f38077a;
            view.layout(0, 0, view.getMeasuredWidth(), this.f38077a.getMeasuredHeight());
            this.f38077a.buildDrawingCache();
            return BitmapDescriptorFactory.fromBitmap(this.f38077a.getDrawingCache());
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42057a(Context context, int[] iArr, int[] iArr2, int[] iArr3) {
        this.f38080d = context;
        Bundle bundle = new Bundle();
        removeAll();
        for (int i10 = 0; i10 < iArr.length; i10++) {
            bundle.putDouble("x", iArr[i10]);
            bundle.putDouble("y", iArr2[i10]);
            if (iArr3[i10] < RouteGuideKind.values().length) {
                int[] iArrM41670a = C7764c.m41670a(RouteGuideKind.values()[iArr3[i10]]);
                bundle.putInt("upResId", iArrM41670a[0]);
                bundle.putInt("downResId", iArrM41670a[1]);
                m42056a(context, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42056a(Context context, Bundle bundle) {
        double d10 = bundle.getDouble("x");
        double d11 = bundle.getDouble("y");
        int i10 = bundle.getInt("upResId");
        int i11 = bundle.getInt("downResId");
        new GeoPoint(d11, d10);
        LatLng latLng = new LatLng(d11, d10);
        MarkerOptions markerOptions = new MarkerOptions();
        BitmapDescriptor bitmapDescriptorM42054a = m42054a(context, i10, i11);
        if (bitmapDescriptorM42054a != null) {
            markerOptions.icon(bitmapDescriptorM42054a);
            markerOptions.position(latLng);
            addItem(markerOptions);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C7809a m42055a() {
        return b.f38081a;
    }
}
