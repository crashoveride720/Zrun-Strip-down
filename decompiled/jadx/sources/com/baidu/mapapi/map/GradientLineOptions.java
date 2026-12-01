package com.baidu.mapapi.map;

import com.baidu.mapapi.model.LatLng;
import java.util.Iterator;
import java.util.List;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class GradientLineOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a */
    private List<LatLng> f18399a;

    /* JADX INFO: renamed from: b */
    private List<Integer> f18400b;

    /* JADX INFO: renamed from: c */
    private List<Integer> f18401c;

    /* JADX INFO: renamed from: d */
    private int f18402d = 5;

    /* JADX INFO: renamed from: e */
    private boolean f18403e = true;

    /* JADX INFO: renamed from: f */
    private LineDirectionCross180 f18404f = LineDirectionCross180.NONE;

    public enum LineDirectionCross180 {
        NONE,
        FROM_EAST_TO_WEST,
        FROM_WEST_TO_EAST
    }

    public List<Integer> getColors() {
        return this.f18401c;
    }

    public List<Integer> getIndexs() {
        return this.f18400b;
    }

    public LineDirectionCross180 getLineDirectionCross180() {
        return this.f18404f;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        GradientLine gradientLine = new GradientLine();
        gradientLine.f18397j = this.f18402d;
        gradientLine.f18758d = this.f18403e;
        gradientLine.f18398k = this.f18404f;
        List<LatLng> list = this.f18399a;
        if (list == null || list.size() < 2) {
            C18248r0.m88772a("BDMapSDKException: when you add GradientLine, you must at least supply 2 points");
            return null;
        }
        gradientLine.f18394g = this.f18399a;
        List<Integer> list2 = this.f18401c;
        if (list2 == null) {
            C18248r0.m88772a("BDMapSDKException: colors list can not be null");
            return null;
        }
        if (list2.size() == 0) {
            C18248r0.m88772a("BDMapSDKException: colors list size can not be Equal to zero");
            return null;
        }
        int[] iArr = new int[this.f18401c.size()];
        Iterator<Integer> it = this.f18401c.iterator();
        int i10 = 0;
        int i11 = 0;
        while (it.hasNext()) {
            iArr[i11] = it.next().intValue();
            i11++;
        }
        gradientLine.f18396i = iArr;
        List<Integer> list3 = this.f18400b;
        if (list3 == null) {
            C18248r0.m88772a("BDMapSDKException: Indexs list can not be null");
            return null;
        }
        if (list3.size() == 0) {
            C18248r0.m88772a("BDMapSDKException: Indexs list size can not be Equal to zero");
            return null;
        }
        int[] iArr2 = new int[this.f18400b.size()];
        Iterator<Integer> it2 = this.f18400b.iterator();
        while (it2.hasNext()) {
            iArr2[i10] = it2.next().intValue();
            i10++;
        }
        gradientLine.f18395h = iArr2;
        return gradientLine;
    }

    public List<LatLng> getPoints() {
        return this.f18399a;
    }

    public int getWidth() {
        return this.f18402d;
    }

    public boolean isVisible() {
        return this.f18403e;
    }

    public GradientLineOptions setColorIndex(List<Integer> list) {
        if (list == null) {
            C16412h0.m82600a("BDMapSDKException: indexs list can not be null");
            return null;
        }
        if (list.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: indexs list can not contains null");
            return null;
        }
        if (list.size() != 0) {
            this.f18400b = list;
            return this;
        }
        C18248r0.m88772a("BDMapSDKException: indexs list size can not be Equal to zero");
        return null;
    }

    public GradientLineOptions setColorsValues(List<Integer> list) {
        if (list == null) {
            C16412h0.m82600a("BDMapSDKException: colors list can not be null");
            return null;
        }
        if (list.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: colors list can not contains null");
            return null;
        }
        if (list.size() != 0) {
            this.f18401c = list;
            return this;
        }
        C18248r0.m88772a("BDMapSDKException: colors list list size can not be Equal to zero");
        return null;
    }

    public GradientLineOptions setLineDirectionCross180(LineDirectionCross180 lineDirectionCross180) {
        this.f18404f = lineDirectionCross180;
        return this;
    }

    public GradientLineOptions setPoints(List<LatLng> list) {
        if (list == null) {
            C16412h0.m82600a("BDMapSDKException: points list can not be null");
            return null;
        }
        if (list.size() < 2) {
            C16412h0.m82600a("BDMapSDKException: points count can not less than 2");
            return null;
        }
        if (list.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: points list can not contains null");
            return null;
        }
        this.f18399a = list;
        return this;
    }

    public GradientLineOptions setWidth(int i10) {
        if (i10 > 0) {
            this.f18402d = i10;
        }
        return this;
    }

    public GradientLineOptions visible(boolean z10) {
        this.f18403e = z10;
        return this;
    }
}
