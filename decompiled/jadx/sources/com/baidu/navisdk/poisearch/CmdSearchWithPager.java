package com.baidu.navisdk.poisearch;

import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import com.baidu.navisdk.cmdrequest.AbstractC4525a;
import com.baidu.navisdk.cmdrequest.C4535f;
import com.baidu.navisdk.cmdrequest.C4538i;
import com.baidu.navisdk.cmdrequest.C4539j;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.jni.nativeif.JNISearchControl;
import com.baidu.navisdk.model.datastruct.C4904j;
import com.baidu.navisdk.model.datastruct.C4916v;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.datastruct.C4919y;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.C7403p;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class CmdSearchWithPager extends AbstractC4525a implements JNISearchConst {

    /* JADX INFO: renamed from: c */
    C4919y f26396c;

    /* JADX INFO: renamed from: b */
    private Bundle m25996b(C4919y c4919y) {
        Bundle bundle = new Bundle();
        bundle.putString("Name", C5412c.m26026b(c4919y.m22439j().toUpperCase(Locale.getDefault())));
        bundle.putInt("DistrictId", JNISearchControl.sInstance.getCompDistrictId(c4919y.m22431c()));
        int iM22429b = c4919y.m22429b();
        bundle.putInt("PoiCount", c4919y.m22434e() == 1 ? Math.min(iM22429b, 20) : Math.min(iM22429b, 100));
        bundle.putInt(JNISearchConst.JNI_POI_PAGERNUM, c4919y.m22435f());
        return bundle;
    }

    /* JADX INFO: renamed from: c */
    private Bundle m25997c(C4919y c4919y) {
        Bundle bundle = new Bundle();
        bundle.putString("Name", c4919y.m22439j().toUpperCase(Locale.getDefault()));
        if (c4919y.m22446q() != null) {
            bundle.putString(JNISearchConst.JNI_SUBTYPE, c4919y.m22446q().toUpperCase(Locale.getDefault()));
        }
        bundle.putInt(JNISearchConst.JNI_BRAND_ID, C5414e.m26036d(c4919y.m22446q()));
        bundle.putInt(JNISearchConst.JNI_MODE, c4919y.m22440k());
        bundle.putInt(JNISearchConst.JNI_RANGE, c4919y.m22441l());
        int iM22445p = c4919y.m22445p();
        if (iM22445p < 1 || iM22445p > 3) {
            iM22445p = 1;
        }
        bundle.putInt(JNISearchConst.JNI_SORT, iM22445p);
        bundle.putBoolean(JNISearchConst.JNI_IS_USE_NEW_CHARGE_CHANNEL, c4919y.m22447r());
        int iM22429b = c4919y.m22429b();
        if (!c4919y.m22447r()) {
            iM22429b = c4919y.m22434e() == 1 ? Math.min(iM22429b, 30) : Math.min(iM22429b, 100);
        }
        bundle.putInt("PoiCount", iM22429b);
        bundle.putInt(JNISearchConst.JNI_POI_PAGERNUM, c4919y.m22435f());
        LogUtil.m37974e("CmdSearchWithPager", "getNameSearchByKeyWithRouteBundle: --> " + bundle);
        return bundle;
    }

    /* JADX INFO: renamed from: d */
    private Bundle m25998d(C4919y c4919y) {
        C4916v c4916vM22438i = c4919y.m22438i();
        int iM22434e = c4919y.m22434e();
        C4904j districtByPoint = JNISearchControl.sInstance.getDistrictByPoint(c4916vM22438i.f23458a, iM22434e);
        if (districtByPoint == null) {
            return null;
        }
        int i10 = districtByPoint.f23347a;
        if (i10 != 2 && i10 != 3) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("CatalogId", c4919y.m22425a());
        bundle.putInt("DistrictId", JNISearchControl.sInstance.getCompDistrictId(districtByPoint));
        bundle.putInt("HasCircle", 1);
        bundle.putInt("CenterX", c4916vM22438i.f23458a.getLongitudeE6());
        bundle.putInt("CenterY", c4916vM22438i.f23458a.getLatitudeE6());
        bundle.putInt("Radius", c4916vM22438i.f23459b);
        int iM22429b = c4919y.m22429b();
        bundle.putInt("PoiCount", iM22434e == 1 ? Math.min(iM22429b, 20) : Math.min(iM22429b, 100));
        bundle.putInt(JNISearchConst.JNI_POI_PAGERNUM, c4919y.m22435f());
        return bundle;
    }

    /* JADX INFO: renamed from: e */
    private Bundle m25999e(C4919y c4919y) {
        Bundle bundle = new Bundle();
        bundle.putInt("CatalogId", c4919y.m22425a());
        bundle.putInt("DistrictId", JNISearchControl.sInstance.getCompDistrictId(c4919y.m22431c()));
        bundle.putInt("HasCircle", 1);
        C4916v c4916vM22438i = c4919y.m22438i();
        bundle.putInt("CenterX", c4916vM22438i.f23458a.getLongitudeE6());
        bundle.putInt("CenterY", c4916vM22438i.f23458a.getLatitudeE6());
        bundle.putInt("Radius", c4916vM22438i.f23459b);
        int iM22429b = c4919y.m22429b();
        bundle.putInt("PoiCount", c4919y.m22434e() == 1 ? Math.min(iM22429b, 20) : Math.min(iM22429b, 100));
        bundle.putInt(JNISearchConst.JNI_POI_PAGERNUM, c4919y.m22435f());
        return bundle;
    }

    /* JADX INFO: renamed from: f */
    private Bundle m26000f(C4919y c4919y) {
        Bundle bundle = new Bundle();
        C4916v c4916vM22438i = c4919y.m22438i();
        int iM22434e = c4919y.m22434e();
        C4904j districtByPoint = JNISearchControl.sInstance.getDistrictByPoint(c4916vM22438i.f23458a, iM22434e);
        if (districtByPoint == null) {
            return null;
        }
        int i10 = districtByPoint.f23347a;
        if (i10 != 2 && i10 != 3) {
            return null;
        }
        bundle.putString("Name", C5412c.m26026b(c4919y.m22439j().toUpperCase(Locale.getDefault())));
        bundle.putInt("DistrictId", JNISearchControl.sInstance.getCompDistrictId(districtByPoint));
        bundle.putInt("HasCircle", 1);
        bundle.putInt("CenterX", c4916vM22438i.f23458a.getLongitudeE6());
        bundle.putInt("CenterY", c4916vM22438i.f23458a.getLatitudeE6());
        bundle.putInt("Radius", c4916vM22438i.f23459b);
        int iM22429b = c4919y.m22429b();
        bundle.putInt("PoiCount", iM22434e == 1 ? Math.min(iM22429b, 20) : Math.min(iM22429b, 100));
        bundle.putInt(JNISearchConst.JNI_POI_PAGERNUM, c4919y.m22435f());
        return bundle;
    }

    /* JADX INFO: renamed from: g */
    private Bundle m26001g(C4919y c4919y) {
        Bundle bundle = new Bundle();
        bundle.putString("Name", C5412c.m26026b(c4919y.m22439j().toUpperCase(Locale.getDefault())));
        bundle.putInt("DistrictId", JNISearchControl.sInstance.getCompDistrictId(c4919y.m22431c()));
        bundle.putInt("HasCircle", 1);
        C4916v c4916vM22438i = c4919y.m22438i();
        bundle.putInt("CenterX", c4916vM22438i.f23458a.getLongitudeE6());
        bundle.putInt("CenterY", c4916vM22438i.f23458a.getLatitudeE6());
        bundle.putInt("Radius", c4916vM22438i.f23459b);
        int iM22429b = c4919y.m22429b();
        bundle.putInt("PoiCount", c4919y.m22434e() == 1 ? Math.min(iM22429b, 20) : Math.min(iM22429b, 100));
        bundle.putInt(JNISearchConst.JNI_POI_PAGERNUM, c4919y.m22435f());
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public int m26002a(C4919y c4919y) {
        Bundle bundleM25996b;
        int iSearchByNameWithPager;
        if (c4919y == null || !c4919y.m22448s()) {
            return -1;
        }
        Bundle bundle = null;
        switch (c4919y.m22444o()) {
            case 1:
                bundleM25996b = m25996b(c4919y);
                break;
            case 2:
                bundleM25996b = m26000f(c4919y);
                break;
            case 3:
                bundleM25996b = m26001g(c4919y);
                break;
            case 4:
                bundleM25996b = m25998d(c4919y);
                break;
            case 5:
                bundleM25996b = m25999e(c4919y);
                break;
            case 6:
                bundleM25996b = m25997c(c4919y);
                break;
            default:
                bundleM25996b = null;
                break;
        }
        if (bundleM25996b == null) {
            return -3;
        }
        ArrayList<Bundle> arrayList = new ArrayList<>();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z10 = false;
        switch (c4919y.m22444o()) {
            case 1:
                iSearchByNameWithPager = JNISearchControl.sInstance.searchByNameWithPager(bundleM25996b, arrayList);
                break;
            case 2:
                iSearchByNameWithPager = JNISearchControl.sInstance.searchByNameWithPager(bundleM25996b, arrayList);
                break;
            case 3:
                iSearchByNameWithPager = JNISearchControl.sInstance.searchByNameWithPager(bundleM25996b, arrayList);
                break;
            case 4:
                iSearchByNameWithPager = JNISearchControl.sInstance.searchByCircleWithPager(bundleM25996b, arrayList);
                break;
            case 5:
                iSearchByNameWithPager = JNISearchControl.sInstance.searchByCircleWithPager(bundleM25996b, arrayList);
                break;
            case 6:
                bundle = new Bundle();
                iSearchByNameWithPager = JNISearchControl.sInstance.searchByKeyInRouteWithPager(bundleM25996b, bundle, arrayList);
                break;
            default:
                iSearchByNameWithPager = 0;
                break;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CmdSearchWithPager", "nearby search engine cost " + jElapsedRealtime2 + " ms!");
        }
        LogUtil.m37974e("", "searchByName() ret: " + iSearchByNameWithPager);
        LogUtil.m37974e("", "outputList count: " + arrayList.size());
        if (iSearchByNameWithPager < 0) {
            if (!LogUtil.LOGGABLE) {
                return -4;
            }
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "检索: ret = " + iSearchByNameWithPager);
            return -4;
        }
        int size = arrayList.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            C4918x poiBundle = JNISearchControl.sInstance.parsePoiBundle(arrayList.get(i11));
            if (poiBundle != null) {
                poiBundle.f23480C = i10;
                c4919y.m22427a(poiBundle);
                i10++;
            }
        }
        if (size > 0 && arrayList.get(0).getInt(JNISearchConst.JNI_POI_IS_LAST_PAGER, 0) > 0) {
            z10 = true;
        }
        c4919y.m22428a(z10);
        if (bundle != null) {
            if (LogUtil.LOGGABLE) {
                TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "检索: enResult = " + bundle.getInt("enResult") + ", nStatus: " + bundle.getInt("nStatus"));
            }
            c4919y.m22430b(bundle.getInt("enResult"));
            c4919y.m22432c(bundle.getInt("nStatus"));
            c4919y.m22426a(bundle.getInt("enType"));
        }
        return size;
    }

    @Override // com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: b */
    public void mo20055b(C4538i c4538i) {
        this.f26396c = (C4919y) c4538i.f21747d.get("param.search.pager");
    }

    @Override // com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: c */
    public void mo20041c() {
        C4926e c4926e = (C4926e) C4924c.m22463a().m22466a("PoiSearchModel");
        ArrayList<C4918x> arrayListM22436g = this.f26396c.m22436g();
        if (c4926e != null && arrayListM22436g != null && arrayListM22436g.size() > 0) {
            c4926e.m22470a(this.f26396c);
        }
        C4538i c4538i = this.f21706b;
        if (c4538i.f21749f) {
            return;
        }
        Message messageObtainMessage = c4538i.f21748e.obtainMessage(c4538i.f21750g);
        messageObtainMessage.arg1 = 0;
        messageObtainMessage.obj = new C4539j(this.f21706b, this.f26396c);
        messageObtainMessage.sendToTarget();
        this.f21706b.f21749f = true;
    }

    @Override // com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: a */
    public C4535f mo20040a() {
        C7403p c7403pM39021n = C7403p.m39021n();
        c7403pM39021n.mo20615l();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int iM26002a = m26002a(this.f26396c);
        C4535f c4535f = this.f21705a;
        if (iM26002a >= 0) {
            c4535f.m20096c();
        } else {
            c4535f.m20090a(iM26002a);
        }
        ArrayList<C4918x> arrayListM22436g = this.f26396c.m22436g();
        if (arrayListM22436g != null && arrayListM22436g.size() > 0) {
            c7403pM39021n.m39026d(iM26002a >= 0);
        } else {
            c7403pM39021n.m39026d(false);
        }
        int iM26029c = C5412c.m26029c(this.f26396c.m22434e());
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        c7403pM39021n.m39025d(iM26029c);
        c7403pM39021n.m39022a(jElapsedRealtime2);
        c7403pM39021n.m20614k();
        C5412c.m26018a(iM26029c, iM26002a >= 0);
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("CmdSearchWithPager", "nearby search cost " + jElapsedRealtime2 + " ms!");
        }
        return this.f21705a;
    }

    /* JADX INFO: renamed from: a */
    public static void m25995a(C4538i c4538i, C4919y c4919y) {
        c4538i.f21747d.put("param.search.pager", c4919y);
    }
}
