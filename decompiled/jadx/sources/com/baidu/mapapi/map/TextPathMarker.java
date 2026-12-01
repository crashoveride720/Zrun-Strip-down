package com.baidu.mapapi.map;

import android.graphics.Typeface;
import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.BmTextPathMarker;
import com.baidu.platform.comapi.bmsdk.C7591b;
import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TextPathMarker extends Overlay {

    /* JADX INFO: renamed from: g */
    String f18991g;

    /* JADX INFO: renamed from: h */
    private BmTextStyle f18992h;

    /* JADX INFO: renamed from: i */
    private BmGeoElement f18993i;

    /* JADX INFO: renamed from: j */
    private BmTextPathMarker f18994j;

    /* JADX INFO: renamed from: k */
    int f18995k;

    /* JADX INFO: renamed from: l */
    int f18996l;

    /* JADX INFO: renamed from: m */
    int f18997m;

    /* JADX INFO: renamed from: n */
    int f18998n;

    /* JADX INFO: renamed from: o */
    Typeface f18999o;

    /* JADX INFO: renamed from: p */
    List<LatLng> f19000p;

    public TextPathMarker() {
        this.type = EnumC4085d.textPath;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* JADX INFO: renamed from: a */
    public Bundle mo16601a(Bundle bundle) {
        bundle.putString("id", this.f18755a);
        bundle.putInt("type", this.type.ordinal());
        bundle.putInt("visibility", this.f18758d ? 1 : 0);
        bundle.putInt("z_index", this.f18757c);
        return null;
    }

    public List<LatLng> getPoints() {
        return this.f19000p;
    }

    public String getText() {
        return this.f18991g;
    }

    public int getTextBorderColor() {
        return this.f18997m;
    }

    public int getTextBorderWidth() {
        return this.f18998n;
    }

    public int getTextColor() {
        return this.f18995k;
    }

    public Typeface getTextFontOption() {
        return this.f18999o;
    }

    public int getTextSize() {
        return this.f18996l;
    }

    @Override // com.baidu.mapapi.map.Overlay
    public int getZIndex() {
        return this.f18757c;
    }

    public void setPoints(List<LatLng> list) {
        if (!OverlayUtil.isOverlayUpgrade() || list == null || list.size() < 2) {
            return;
        }
        this.f19000p = list;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 1; i10 < list.size(); i10++) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(list.get(i10 - 1));
            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(list.get(i10));
            C7591b c7591b = new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6());
            C7591b c7591b2 = new C7591b(geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6());
            arrayList.add(c7591b);
            arrayList.add(c7591b2);
        }
        this.f18993i.m40460a(arrayList);
        this.f18760f.m40484b();
    }

    public void setText(String str) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18991g = str;
            this.f18994j.m40537a(str);
            this.f18760f.m40484b();
        }
    }

    public void setTextBorderColor(int i10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18997m = i10;
            this.f18992h.m40559a(i10);
            this.f18760f.m40484b();
        }
    }

    public void setTextBorderWidth(int i10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18998n = i10;
            this.f18992h.m40560b(i10);
            this.f18760f.m40484b();
        }
    }

    public void setTextColor(int i10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18995k = i10;
            this.f18992h.m40562d(i10);
            this.f18760f.m40484b();
        }
    }

    public void setTextFontOption(Typeface typeface) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18999o = typeface;
            this.f18992h.m40561c(typeface.getStyle());
            this.f18760f.m40484b();
        }
    }

    public void setTextSize(int i10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18996l = i10;
            this.f18992h.m40563e(i10);
            this.f18760f.m40484b();
        }
    }

    public void setZIndex(short s10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18757c = s10;
            this.f18994j.m40452d(s10);
            this.f18760f.m40484b();
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        List<LatLng> list = this.f19000p;
        if (list == null || list.size() < 2) {
            return null;
        }
        if (this.f18994j == null) {
            this.f18994j = new BmTextPathMarker();
        }
        if (this.f18992h == null) {
            this.f18992h = new BmTextStyle();
        }
        if (this.f18993i == null) {
            this.f18993i = new BmGeoElement(0);
        }
        super.toDrawItem();
        setDrawItem(this.f18994j);
        this.f18994j.m40537a(this.f18991g);
        this.f18994j.m40452d(this.f18757c);
        this.f18992h.m40562d(this.f18995k);
        this.f18992h.m40559a(this.f18997m);
        this.f18992h.m40560b(this.f18998n);
        Typeface typeface = this.f18999o;
        BmTextStyle bmTextStyle = this.f18992h;
        if (typeface != null) {
            bmTextStyle.m40561c(typeface.getStyle());
        } else {
            bmTextStyle.m40561c(Typeface.DEFAULT.getStyle());
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 1; i10 < this.f19000p.size(); i10++) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f19000p.get(i10 - 1));
            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f19000p.get(i10));
            C7591b c7591b = new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6());
            C7591b c7591b2 = new C7591b(geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6());
            arrayList.add(c7591b);
            arrayList.add(c7591b2);
        }
        this.f18994j.m40536a(this.f18992h);
        this.f18993i.m40460a(arrayList);
        this.f18994j.m40535a(this.f18993i);
        this.f18760f.m40484b();
        return this.f18994j;
    }
}
