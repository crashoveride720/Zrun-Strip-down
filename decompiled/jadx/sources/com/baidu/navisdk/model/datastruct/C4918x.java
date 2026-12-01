package com.baidu.navisdk.model.datastruct;

import com.baidu.nplatform.comapi.basestruct.GeoPoint;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.x */
/* JADX INFO: loaded from: classes2.dex */
public class C4918x {

    /* JADX INFO: renamed from: A */
    public String f23478A;

    /* JADX INFO: renamed from: B */
    public int f23479B;

    /* JADX INFO: renamed from: C */
    public int f23480C;

    /* JADX INFO: renamed from: a */
    public int f23481a;

    /* JADX INFO: renamed from: b */
    public int f23482b;

    /* JADX INFO: renamed from: c */
    public int f23483c;

    /* JADX INFO: renamed from: d */
    public int f23484d;

    /* JADX INFO: renamed from: e */
    public String f23485e;

    /* JADX INFO: renamed from: f */
    public String f23486f;

    /* JADX INFO: renamed from: g */
    public String f23487g;

    /* JADX INFO: renamed from: h */
    public int f23488h;

    /* JADX INFO: renamed from: i */
    public String f23489i;

    /* JADX INFO: renamed from: j */
    public GeoPoint f23490j;

    /* JADX INFO: renamed from: k */
    public GeoPoint f23491k;

    /* JADX INFO: renamed from: l */
    public int f23492l;

    /* JADX INFO: renamed from: m */
    public int f23493m;

    /* JADX INFO: renamed from: n */
    public String f23494n;

    /* JADX INFO: renamed from: o */
    public int f23495o;

    /* JADX INFO: renamed from: q */
    public int f23497q;

    /* JADX INFO: renamed from: r */
    public int f23498r;

    /* JADX INFO: renamed from: s */
    public int f23499s;

    /* JADX INFO: renamed from: x */
    public int f23504x;

    /* JADX INFO: renamed from: y */
    public String f23505y;

    /* JADX INFO: renamed from: p */
    public String f23496p = null;

    /* JADX INFO: renamed from: t */
    public String f23500t = null;

    /* JADX INFO: renamed from: u */
    public String f23501u = null;

    /* JADX INFO: renamed from: v */
    public int f23502v = 0;

    /* JADX INFO: renamed from: w */
    public boolean f23503w = false;

    /* JADX INFO: renamed from: z */
    public int f23506z = 0;

    /* JADX INFO: renamed from: a */
    public void m22422a(C4918x c4918x) {
        if (c4918x == null) {
            return;
        }
        String str = c4918x.f23485e;
        if (str != null) {
            this.f23485e = str;
        } else {
            this.f23485e = "";
        }
        String str2 = c4918x.f23487g;
        if (str2 != null) {
            this.f23487g = str2;
        } else {
            this.f23487g = "";
        }
        int i10 = c4918x.f23488h;
        if (i10 > 0) {
            this.f23488h = i10;
        } else {
            this.f23488h = 0;
        }
        String str3 = c4918x.f23489i;
        if (str3 != null) {
            this.f23489i = str3;
        } else {
            this.f23489i = "";
        }
        if (c4918x.f23490j != null) {
            this.f23490j = new GeoPoint(c4918x.f23490j.getLongitudeE6(), c4918x.f23490j.getLatitudeE6());
        } else {
            this.f23490j = new GeoPoint();
        }
        if (c4918x.f23491k != null) {
            this.f23491k = new GeoPoint(c4918x.f23491k.getLongitudeE6(), c4918x.f23491k.getLatitudeE6());
        } else {
            this.f23491k = new GeoPoint();
        }
        this.f23492l = c4918x.f23492l;
        this.f23493m = c4918x.f23493m;
        String str4 = c4918x.f23494n;
        if (str4 != null) {
            this.f23494n = str4;
        } else {
            this.f23494n = null;
        }
        String str5 = c4918x.f23496p;
        if (str5 != null) {
            this.f23496p = str5;
        } else {
            this.f23496p = null;
        }
        this.f23495o = c4918x.f23495o;
        this.f23499s = c4918x.f23499s;
        this.f23500t = c4918x.f23500t;
        this.f23501u = c4918x.f23501u;
        this.f23504x = c4918x.f23504x;
        this.f23505y = c4918x.f23505y;
        this.f23506z = c4918x.f23506z;
        this.f23478A = c4918x.f23478A;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("SearchPoi{mChildCnt=");
        stringBuffer.append(this.f23481a);
        stringBuffer.append(", mFCType=");
        stringBuffer.append(this.f23482b);
        stringBuffer.append(", mShowCatalog=");
        stringBuffer.append(this.f23483c);
        stringBuffer.append(", mPoiCount=");
        stringBuffer.append(this.f23484d);
        stringBuffer.append(", mName='");
        stringBuffer.append(this.f23485e);
        stringBuffer.append("', mAliasName='");
        stringBuffer.append(this.f23486f);
        stringBuffer.append("', mAddress='");
        stringBuffer.append(this.f23487g);
        stringBuffer.append("', unCurPosDistance=");
        stringBuffer.append(this.f23488h);
        stringBuffer.append(", mPhone='");
        stringBuffer.append(this.f23489i);
        stringBuffer.append("', mGuidePoint=");
        stringBuffer.append(this.f23490j);
        stringBuffer.append(", mViewPoint=");
        stringBuffer.append(this.f23491k);
        stringBuffer.append(", mDistrictId=");
        stringBuffer.append(this.f23492l);
        stringBuffer.append(", mType=");
        stringBuffer.append(this.f23493m);
        stringBuffer.append(", mStreetId='");
        stringBuffer.append(this.f23494n);
        stringBuffer.append("', mId=");
        stringBuffer.append(this.f23495o);
        stringBuffer.append(", mUid='");
        stringBuffer.append(this.f23496p);
        stringBuffer.append("', mWeight=");
        stringBuffer.append(this.f23497q);
        stringBuffer.append(", mWanda=");
        stringBuffer.append(this.f23498r);
        stringBuffer.append(", mPoiBrandIdType=");
        stringBuffer.append(this.f23499s);
        stringBuffer.append(", mPoiTag='");
        stringBuffer.append(this.f23500t);
        stringBuffer.append("', mRouteCost='");
        stringBuffer.append(this.f23501u);
        stringBuffer.append("', mBkgShowType=");
        stringBuffer.append(this.f23502v);
        stringBuffer.append(", isBkgViaFastLabel=");
        stringBuffer.append(this.f23503w);
        stringBuffer.append(", mShopOpenTimeColor=");
        stringBuffer.append(this.f23504x);
        stringBuffer.append(", mShopOpenTime='");
        stringBuffer.append(this.f23505y);
        stringBuffer.append("', mIconType=");
        stringBuffer.append(this.f23506z);
        stringBuffer.append(", mStdTagInfo=");
        stringBuffer.append(this.f23478A);
        stringBuffer.append('}');
        return stringBuffer.toString();
    }
}
