package com.baidu.navisdk.p159ui.routeguide.model;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.baidu.navisdk.C4823k;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.i */
/* JADX INFO: loaded from: classes3.dex */
public class C6938i {

    /* JADX INFO: renamed from: r */
    private static C6938i f33646r;

    /* JADX INFO: renamed from: c */
    private String f33649c;

    /* JADX INFO: renamed from: d */
    private String f33650d;

    /* JADX INFO: renamed from: f */
    private String f33652f;

    /* JADX INFO: renamed from: n */
    private int f33660n;

    /* JADX INFO: renamed from: o */
    private int f33661o;

    /* JADX INFO: renamed from: q */
    private boolean f33663q;

    /* JADX INFO: renamed from: a */
    private boolean f33647a = false;

    /* JADX INFO: renamed from: b */
    private Bundle f33648b = null;

    /* JADX INFO: renamed from: e */
    private Bitmap f33651e = null;

    /* JADX INFO: renamed from: g */
    private Bitmap f33653g = null;

    /* JADX INFO: renamed from: h */
    private Bitmap f33654h = null;

    /* JADX INFO: renamed from: i */
    private int f33655i = 0;

    /* JADX INFO: renamed from: j */
    private int f33656j = 0;

    /* JADX INFO: renamed from: k */
    private int f33657k = 0;

    /* JADX INFO: renamed from: l */
    private int f33658l = 0;

    /* JADX INFO: renamed from: m */
    private int f33659m = 0;

    /* JADX INFO: renamed from: p */
    private int f33662p = 0;

    /* JADX INFO: renamed from: c */
    private Bundle m36541c(String str, boolean z10, int i10, int i11, Bundle bundle) {
        int i12;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnlargeRoadMapModel", "getData: " + str + ", " + z10 + ", " + bundle);
        }
        if (!RouteGuideParams.RasterType.GRID.equals(str) && !RouteGuideParams.RasterType.DIRECT_BOARD.equals(str)) {
            return null;
        }
        int i13 = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.AddDistance, 0);
        String string = bundle.getString(RouteGuideParams.RGKey.ExpandMap.BgName);
        String string2 = bundle.getString(RouteGuideParams.RGKey.ExpandMap.ArrowName);
        String string3 = bundle.getString("road_name");
        int iM36429e = -1;
        if (bundle.containsKey("icon_name")) {
            String string4 = bundle.getString("icon_name");
            if (!C7283p0.m38228d(string4)) {
                this.f33663q = true;
                iM36429e = C6929b0.m36405D().m36429e(string4);
            }
            i12 = iM36429e;
            LogUtil.m37974e("RGEnlargeRoadMapModel", "RasterRoadMap.getData() iconname=" + string4 + ", resid=" + i12);
        } else {
            i12 = -1;
        }
        if (!z10) {
            this.f33655i = i13;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGEnlargeRoadMapModel", "getData mCurrentAddDistance: " + this.f33655i);
            }
        }
        int i14 = bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.GridmapKind) ? bundle.getInt(RouteGuideParams.RGKey.ExpandMap.GridmapKind) : 0;
        String string5 = bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.TagContent) ? bundle.getString(RouteGuideParams.RGKey.ExpandMap.TagContent) : null;
        int i15 = i12;
        boolean z11 = bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.ForbidAnimation) ? bundle.getBoolean(RouteGuideParams.RGKey.ExpandMap.ForbidAnimation, false) : true;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnlargeRoadMapModel", "BG=" + string + "  AR=" + string2 + "  RN=" + string3 + "  TD=" + i10 + "  RD=" + i10 + ", gridmapKind=" + i14 + ", TagContent=" + string5 + ", forbidAnimation=" + z11);
        }
        Bundle bundle2 = new Bundle();
        this.f33648b = bundle2;
        bundle2.putString(RouteGuideParams.RGKey.ExpandMap.RasterType, str);
        this.f33648b.putBoolean(RouteGuideParams.RGKey.ExpandMap.UpdateProgress, z10);
        this.f33648b.putString(RouteGuideParams.RGKey.ExpandMap.BgName, string);
        this.f33648b.putString(RouteGuideParams.RGKey.ExpandMap.ArrowName, string2);
        this.f33648b.putString("road_name", string3);
        this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.TotalDist, i10);
        this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.RemainDist, i11);
        this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.GridmapKind, i14);
        this.f33648b.putString(RouteGuideParams.RGKey.ExpandMap.TagContent, string5);
        this.f33648b.putInt("resid", i15);
        this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.AddDistance, i13);
        this.f33648b.putBoolean(RouteGuideParams.RGKey.ExpandMap.ForbidAnimation, z11);
        this.f33648b.putBoolean("remain_dist_hide", bundle.getBoolean("remain_dist_hide", false));
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnlargeRoadMapModel", "getData mLastestData : " + this.f33648b);
        }
        return this.f33648b;
    }

    /* JADX INFO: renamed from: u */
    public static C6938i m36542u() {
        if (f33646r == null) {
            f33646r = new C6938i();
        }
        return f33646r;
    }

    /* JADX INFO: renamed from: a */
    public Bundle m36545a(boolean z10, Bundle bundle) {
        int iM36429e;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnlargeRoadMapModel", "getCommonWindowData: " + bundle + SystemInfoUtil.COMMA + z10);
        }
        if (bundle == null) {
            LogUtil.m37974e("RGEnlargeRoadMapModel", "!# getVectorMapData param bundle is null");
            return null;
        }
        if (bundle.containsKey("icon_name")) {
            String string = bundle.getString("icon_name");
            iM36429e = C6929b0.m36405D().m36429e(string);
            LogUtil.m37974e("RGEnlargeRoadMapModel", "RasterRoadMap.getVectorMapData() iconname=" + string + ", resid=" + iM36429e);
        } else {
            iM36429e = -1;
        }
        Bundle bundle2 = new Bundle();
        this.f33648b = bundle2;
        bundle2.putString(RouteGuideParams.RGKey.ExpandMap.RasterType, RouteGuideParams.RasterType.COMMON_WINDOW);
        this.f33648b.putBoolean(RouteGuideParams.RGKey.ExpandMap.UpdateProgress, z10);
        if (bundle.containsKey("road_name")) {
            this.f33648b.putString("road_name", bundle.getString("road_name"));
        }
        if (bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.TotalDist)) {
            this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.TotalDist, bundle.getInt(RouteGuideParams.RGKey.ExpandMap.TotalDist));
        }
        if (bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.RemainDist)) {
            this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.RemainDist, bundle.getInt(RouteGuideParams.RGKey.ExpandMap.RemainDist));
        }
        if (bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.AddDistance) && !z10) {
            this.f33655i = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.AddDistance);
        }
        if (!z10 && LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGEnlargeRoadMapModel", "commonwindow show, getCommonWindowData setCurrentAddDist " + this.f33655i);
        }
        this.f33648b.putInt("resid", iM36429e);
        if (bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.REPLACE_TEXT)) {
            this.f33648b.putString(RouteGuideParams.RGKey.ExpandMap.REPLACE_TEXT, bundle.getString(RouteGuideParams.RGKey.ExpandMap.REPLACE_TEXT));
        }
        this.f33648b.putBoolean("remain_dist_hide", bundle.getBoolean("remain_dist_hide", false));
        if (bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.REPLACE_ARROW_MAP)) {
            String string2 = bundle.getString(RouteGuideParams.RGKey.ExpandMap.REPLACE_ARROW_MAP);
            this.f33648b.putString(RouteGuideParams.RGKey.ExpandMap.REPLACE_ARROW_MAP, string2);
            if (!TextUtils.isEmpty(string2)) {
                int iM36429e2 = C6929b0.m36405D().m36429e(string2);
                LogUtil.m37974e("RGEnlargeRoadMapModel", "arrowMapIconName=" + string2 + ", arrowMapResId=" + iM36429e2);
                this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.REPLACE_ARROW_MAP_RES_ID, iM36429e2);
            }
        }
        return this.f33648b;
    }

    /* JADX INFO: renamed from: b */
    public Bundle m36555b(boolean z10, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnlargeRoadMapModel", "getStreetViewData: " + bundle + SystemInfoUtil.COMMA + z10);
        }
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        this.f33648b = bundle2;
        bundle2.putString(RouteGuideParams.RGKey.ExpandMap.RasterType, RouteGuideParams.RasterType.STREET);
        this.f33648b.putBoolean(RouteGuideParams.RGKey.ExpandMap.UpdateProgress, z10);
        if (bundle.containsKey("road_name")) {
            this.f33648b.putString("road_name", m36540b(bundle.getString("road_name")));
        }
        if (bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.StreetUid)) {
            String string = bundle.getString(RouteGuideParams.RGKey.ExpandMap.StreetUid);
            this.f33648b.putString(RouteGuideParams.RGKey.ExpandMap.StreetUid, string);
            m36548a(string);
        }
        if (bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.TotalDist)) {
            this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.TotalDist, bundle.getInt(RouteGuideParams.RGKey.ExpandMap.TotalDist));
        }
        if (bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.RemainDist)) {
            this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.RemainDist, bundle.getInt(RouteGuideParams.RGKey.ExpandMap.RemainDist));
        }
        if (bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.AddDistance) && !z10) {
            this.f33655i = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.AddDistance);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGEnlargeRoadMapModel", "getStreetViewData mCurrentAddDistance: " + this.f33655i);
            }
        }
        if (bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.StreetImageType)) {
            this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.StreetImageType, bundle.getInt(RouteGuideParams.RGKey.ExpandMap.StreetImageType, -1));
        }
        if (bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.StreetImageSource)) {
            this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.StreetImageSource, bundle.getInt(RouteGuideParams.RGKey.ExpandMap.StreetImageSource, -1));
        }
        this.f33648b.putBoolean("remain_dist_hide", bundle.getBoolean("remain_dist_hide", false));
        if (!z10) {
            byte[] byteArray = bundle.getByteArray(RouteGuideParams.RGKey.ExpandMap.ImageBytes);
            if (byteArray == null || byteArray.length <= 0) {
                LogUtil.m37974e("RGEnlargeRoadMapModel", "getStreetViewData BG Image Buf is Null!");
            } else {
                LogUtil.m37974e("RGEnlargeRoadMapModel", "getStreetViewData BG Image Buf is not Null!");
                try {
                    if (this.f33648b.getInt(RouteGuideParams.RGKey.ExpandMap.StreetImageType) == 3) {
                        this.f33652f = new String(byteArray, StandardCharsets.UTF_8);
                    } else {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inPreferredConfig = Bitmap.Config.RGB_565;
                        this.f33651e = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
                    }
                } catch (OutOfMemoryError unused) {
                    this.f33651e = null;
                    this.f33652f = "";
                }
            }
        }
        return this.f33648b;
    }

    /* JADX INFO: renamed from: d */
    public Bitmap m36560d() {
        return this.f33654h;
    }

    /* JADX INFO: renamed from: e */
    public int m36561e() {
        return this.f33662p;
    }

    /* JADX INFO: renamed from: f */
    public Bundle m36562f() {
        return this.f33648b;
    }

    /* JADX INFO: renamed from: g */
    public String m36563g() {
        return this.f33652f;
    }

    /* JADX INFO: renamed from: h */
    public int m36564h() {
        int iM36565i = m36565i();
        int i10 = this.f33648b.getInt(RouteGuideParams.RGKey.ExpandMap.TotalDist);
        if (iM36565i <= 0 || i10 <= 0) {
            return 100;
        }
        return ((i10 - iM36565i) * 100) / i10;
    }

    /* JADX INFO: renamed from: i */
    public int m36565i() {
        Bundle bundle = this.f33648b;
        if (bundle != null) {
            return bundle.getInt(RouteGuideParams.RGKey.ExpandMap.RemainDist);
        }
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public int m36566j() {
        return this.f33655i;
    }

    /* JADX INFO: renamed from: k */
    public int m36567k() {
        return this.f33656j;
    }

    /* JADX INFO: renamed from: l */
    public boolean m36568l() {
        return this.f33647a;
    }

    /* JADX INFO: renamed from: m */
    public boolean m36569m() {
        return this.f33663q;
    }

    /* JADX INFO: renamed from: n */
    public boolean m36570n() {
        return this.f33651e != null;
    }

    /* JADX INFO: renamed from: o */
    public boolean m36571o() {
        return !TextUtils.isEmpty(this.f33652f);
    }

    /* JADX INFO: renamed from: p */
    public void m36572p() {
        Bitmap bitmap;
        try {
            if (C4823k.f22765a && (bitmap = this.f33653g) != null && !bitmap.isRecycled()) {
                this.f33653g.recycle();
            }
            this.f33653g = null;
        } catch (Exception unused) {
            this.f33653g = null;
        }
    }

    /* JADX INFO: renamed from: q */
    public void m36573q() {
        Bitmap bitmap;
        try {
            if (C4823k.f22765a && (bitmap = this.f33651e) != null && !bitmap.isRecycled()) {
                this.f33651e.recycle();
            }
            this.f33651e = null;
        } catch (Exception unused) {
            this.f33651e = null;
        }
    }

    /* JADX INFO: renamed from: r */
    public void m36574r() {
        Bitmap bitmap;
        try {
            if (C4823k.f22765a && (bitmap = this.f33654h) != null && !bitmap.isRecycled()) {
                this.f33654h.recycle();
            }
            this.f33654h = null;
        } catch (Exception unused) {
            this.f33654h = null;
        }
    }

    /* JADX INFO: renamed from: s */
    public void m36575s() {
        m36572p();
        m36573q();
        m36574r();
        this.f33647a = false;
        Bundle bundle = this.f33648b;
        if (bundle != null) {
            bundle.clear();
            this.f33648b = null;
        }
        this.f33649c = null;
        this.f33650d = null;
        this.f33652f = "";
    }

    /* JADX INFO: renamed from: t */
    public void m36576t() {
        m36549a(false);
        this.f33663q = false;
    }

    /* JADX INFO: renamed from: b */
    public Bundle m36554b(String str, boolean z10, int i10, int i11, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnlargeRoadMapModel", "getGridData: " + str + ", " + z10 + ", " + bundle);
        }
        if (RouteGuideParams.RasterType.GRID.equals(str)) {
            return m36541c(str, z10, i10, i11, bundle);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m36557b(boolean z10) {
    }

    /* JADX INFO: renamed from: b */
    private String m36540b(String str) {
        return ("地图上的点".equals(str) || "我的位置".equals(str) || "未知路".equals(str) || "无名路".equals(str)) ? "目的地" : str;
    }

    /* JADX INFO: renamed from: b */
    public Bitmap m36553b() {
        return this.f33653g;
    }

    /* JADX INFO: renamed from: b */
    public void m36556b(int i10) {
        this.f33662p = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m36548a(String str) {
    }

    /* JADX INFO: renamed from: a */
    public boolean m36550a() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGEnlargeRoadMapModel", "dingbbin canEnlargeViewHide() mLatestAddDistance is " + this.f33656j + " mCurrentAddDistance is " + this.f33655i);
        }
        return this.f33656j == this.f33655i;
    }

    /* JADX INFO: renamed from: a */
    public void m36547a(Bundle bundle) {
        if (bundle == null || !bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.AddDistance)) {
            return;
        }
        this.f33656j = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.AddDistance);
    }

    /* JADX INFO: renamed from: a */
    public Bundle m36544a(String str, boolean z10, int i10, int i11, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnlargeRoadMapModel", "getDirectBoardData: " + str + ", " + z10 + ", " + bundle);
        }
        if (RouteGuideParams.RasterType.DIRECT_BOARD.equals(str)) {
            return m36541c(str, z10, i10, i11, bundle);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public int m36543a(int i10) {
        if (i10 != 1) {
            if (i10 == 2) {
                return 4;
            }
            if (i10 != 4) {
                return i10 != 6 ? 0 : 3;
            }
            return 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: a */
    public void m36549a(boolean z10) {
        this.f33647a = z10;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d6 A[Catch: all -> 0x0027, TryCatch #3 {all -> 0x0027, blocks: (B:4:0x0005, B:6:0x000d, B:9:0x002a, B:11:0x0033, B:13:0x003b, B:15:0x003f, B:17:0x0043, B:19:0x0049, B:20:0x004e, B:22:0x005e, B:24:0x0061, B:31:0x0075, B:32:0x0076, B:34:0x007c, B:36:0x0084, B:38:0x0088, B:40:0x008c, B:42:0x0092, B:43:0x0097, B:45:0x00a8, B:47:0x00ab, B:54:0x00c8, B:55:0x00c9, B:57:0x00cd, B:62:0x00d6, B:64:0x00da, B:65:0x00e0, B:67:0x00e4, B:69:0x00eb, B:71:0x00f7, B:72:0x011e, B:25:0x0068, B:29:0x0072, B:48:0x00b2, B:52:0x00c5), top: B:83:0x0005, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00da A[Catch: all -> 0x0027, TryCatch #3 {all -> 0x0027, blocks: (B:4:0x0005, B:6:0x000d, B:9:0x002a, B:11:0x0033, B:13:0x003b, B:15:0x003f, B:17:0x0043, B:19:0x0049, B:20:0x004e, B:22:0x005e, B:24:0x0061, B:31:0x0075, B:32:0x0076, B:34:0x007c, B:36:0x0084, B:38:0x0088, B:40:0x008c, B:42:0x0092, B:43:0x0097, B:45:0x00a8, B:47:0x00ab, B:54:0x00c8, B:55:0x00c9, B:57:0x00cd, B:62:0x00d6, B:64:0x00da, B:65:0x00e0, B:67:0x00e4, B:69:0x00eb, B:71:0x00f7, B:72:0x011e, B:25:0x0068, B:29:0x0072, B:48:0x00b2, B:52:0x00c5), top: B:83:0x0005, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00e4 A[Catch: all -> 0x0027, TryCatch #3 {all -> 0x0027, blocks: (B:4:0x0005, B:6:0x000d, B:9:0x002a, B:11:0x0033, B:13:0x003b, B:15:0x003f, B:17:0x0043, B:19:0x0049, B:20:0x004e, B:22:0x005e, B:24:0x0061, B:31:0x0075, B:32:0x0076, B:34:0x007c, B:36:0x0084, B:38:0x0088, B:40:0x008c, B:42:0x0092, B:43:0x0097, B:45:0x00a8, B:47:0x00ab, B:54:0x00c8, B:55:0x00c9, B:57:0x00cd, B:62:0x00d6, B:64:0x00da, B:65:0x00e0, B:67:0x00e4, B:69:0x00eb, B:71:0x00f7, B:72:0x011e, B:25:0x0068, B:29:0x0072, B:48:0x00b2, B:52:0x00c5), top: B:83:0x0005, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f7 A[Catch: all -> 0x0027, TryCatch #3 {all -> 0x0027, blocks: (B:4:0x0005, B:6:0x000d, B:9:0x002a, B:11:0x0033, B:13:0x003b, B:15:0x003f, B:17:0x0043, B:19:0x0049, B:20:0x004e, B:22:0x005e, B:24:0x0061, B:31:0x0075, B:32:0x0076, B:34:0x007c, B:36:0x0084, B:38:0x0088, B:40:0x008c, B:42:0x0092, B:43:0x0097, B:45:0x00a8, B:47:0x00ab, B:54:0x00c8, B:55:0x00c9, B:57:0x00cd, B:62:0x00d6, B:64:0x00da, B:65:0x00e0, B:67:0x00e4, B:69:0x00eb, B:71:0x00f7, B:72:0x011e, B:25:0x0068, B:29:0x0072, B:48:0x00b2, B:52:0x00c5), top: B:83:0x0005, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x011e A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #3 {all -> 0x0027, blocks: (B:4:0x0005, B:6:0x000d, B:9:0x002a, B:11:0x0033, B:13:0x003b, B:15:0x003f, B:17:0x0043, B:19:0x0049, B:20:0x004e, B:22:0x005e, B:24:0x0061, B:31:0x0075, B:32:0x0076, B:34:0x007c, B:36:0x0084, B:38:0x0088, B:40:0x008c, B:42:0x0092, B:43:0x0097, B:45:0x00a8, B:47:0x00ab, B:54:0x00c8, B:55:0x00c9, B:57:0x00cd, B:62:0x00d6, B:64:0x00da, B:65:0x00e0, B:67:0x00e4, B:69:0x00eb, B:71:0x00f7, B:72:0x011e, B:25:0x0068, B:29:0x0072, B:48:0x00b2, B:52:0x00c5), top: B:83:0x0005, inners: #0, #2 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x00f7, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public synchronized boolean m36551a(String str, String str2) {
        boolean z10;
        int i10;
        long jElapsedRealtime;
        boolean rasterExpandMapInfoStatus;
        Bitmap bitmap;
        Bitmap bitmap2;
        try {
            if (EnumC7268i.PRO_NAV.m38120d()) {
                LogUtil.m37974e("RGEnlargeRoadMapModel", "isRasterImageValid===>bgName=" + str + ", arrowName=" + str2);
            }
            if (!TextUtils.isEmpty(str) && !str.equals(this.f33649c)) {
                if (C4823k.f22765a && (bitmap2 = this.f33651e) != null && !bitmap2.isRecycled()) {
                    this.f33651e.recycle();
                }
                this.f33651e = null;
                this.f33649c = str;
                byte[] rasterExpandMapImage = BNRouteGuider.getInstance().getRasterExpandMapImage(this.f33649c, 1);
                if (rasterExpandMapImage != null && rasterExpandMapImage.length > 0) {
                    LogUtil.m37974e("RGEnlargeRoadMapModel", "BG Image Buf is not Null!");
                    try {
                        this.f33651e = BitmapFactory.decodeByteArray(rasterExpandMapImage, 0, rasterExpandMapImage.length);
                    } catch (OutOfMemoryError unused) {
                        this.f33651e = null;
                    }
                }
            }
            if (!TextUtils.isEmpty(str2) && !str2.equals(this.f33650d)) {
                if (C4823k.f22765a && (bitmap = this.f33653g) != null && !bitmap.isRecycled()) {
                    this.f33653g.recycle();
                }
                this.f33653g = null;
                this.f33650d = str2;
                byte[] rasterExpandMapImage2 = BNRouteGuider.getInstance().getRasterExpandMapImage(this.f33650d, 2);
                if (rasterExpandMapImage2 != null && rasterExpandMapImage2.length > 0) {
                    LogUtil.m37974e("RGEnlargeRoadMapModel", "Arrow Image Buf is not Null!");
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inPreferredConfig = Bitmap.Config.RGB_565;
                        this.f33653g = BitmapFactory.decodeByteArray(rasterExpandMapImage2, 0, rasterExpandMapImage2.length, options);
                    } catch (OutOfMemoryError unused2) {
                        this.f33653g = null;
                        if (this.f33653g != null) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            Bundle bundle = this.f33648b;
                            i10 = bundle != null ? bundle.getInt(RouteGuideParams.RGKey.ExpandMap.AddDistance, 0) : 0;
                            if (LogUtil.LOGGABLE) {
                                jElapsedRealtime = SystemClock.elapsedRealtime();
                            } else {
                                jElapsedRealtime = 0;
                            }
                            rasterExpandMapInfoStatus = BNRouteGuider.getInstance().setRasterExpandMapInfoStatus(i10, 1);
                            if (LogUtil.LOGGABLE) {
                                LogUtil.m37974e("RGEnlargeRoadMapModel", "SetRasterExpandMapInfoStatus-> addDist=" + i10 + ", setStatusResult=" + rasterExpandMapInfoStatus + ", time=" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                            }
                        } else {
                            C7411b.m39083r().m39087a("3.q.1.1", "1", null, null);
                        }
                        return z10;
                    }
                }
            }
            if (this.f33653g != null || this.f33651e == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                Bundle bundle2 = this.f33648b;
                if (bundle2 != null) {
                }
                if (LogUtil.LOGGABLE) {
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                } else {
                    jElapsedRealtime = 0;
                }
                rasterExpandMapInfoStatus = BNRouteGuider.getInstance().setRasterExpandMapInfoStatus(i10, 1);
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("RGEnlargeRoadMapModel", "SetRasterExpandMapInfoStatus-> addDist=" + i10 + ", setStatusResult=" + rasterExpandMapInfoStatus + ", time=" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                }
            } else {
                C7411b.m39083r().m39087a("3.q.1.1", "1", null, null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m36552a(int[] iArr, int i10, int i11) {
        if (iArr != null) {
            if (iArr.length > 0 && i10 > 0 && i11 > 0) {
                LogUtil.m37974e("RGEnlargeRoadMapModel", "!# setRasterImage: image width=" + i10 + ", height=" + i11);
                m36573q();
                try {
                    this.f33651e = Bitmap.createBitmap(iArr, i10, i11, Bitmap.Config.ARGB_8888);
                } catch (OutOfMemoryError unused) {
                    this.f33651e = null;
                }
                if (this.f33651e == null) {
                    LogUtil.m37974e("RGEnlargeRoadMapModel", "!# setRasterImage: create bitmap failed!!!!");
                }
                m36572p();
                return true;
            }
        }
        LogUtil.m37974e("RGEnlargeRoadMapModel", "!# setRasterImage: null imageBuf!!");
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m36546a(Bitmap bitmap) {
        m36574r();
        this.f33654h = bitmap;
    }

    /* JADX INFO: renamed from: c */
    public Bundle m36559c(boolean z10, Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGEnlargeRoadMapModel", "getVectorMapData: " + bundle);
        }
        if (bundle == null) {
            LogUtil.m37974e("RGEnlargeRoadMapModel", "!# getVectorMapData param bundle is null");
            return null;
        }
        int iM36429e = -1;
        if (bundle.containsKey("icon_name")) {
            String string = bundle.getString("icon_name");
            if (!C7283p0.m38228d(string)) {
                this.f33663q = true;
                iM36429e = C6929b0.m36405D().m36429e(string);
            }
            if (enumC7268i.m38120d()) {
                LogUtil.m37974e("RGEnlargeRoadMapModel", "RasterRoadMap.getVectorMapData() iconname=" + string + ", resid=" + iM36429e);
            }
        }
        Bundle bundle2 = new Bundle();
        this.f33648b = bundle2;
        bundle2.putString(RouteGuideParams.RGKey.ExpandMap.RasterType, RouteGuideParams.RasterType.VECTOR);
        this.f33648b.putBoolean(RouteGuideParams.RGKey.ExpandMap.UpdateProgress, z10);
        if (bundle.containsKey("road_name")) {
            this.f33648b.putString("road_name", bundle.getString("road_name"));
        }
        if (bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.TotalDist)) {
            this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.TotalDist, bundle.getInt(RouteGuideParams.RGKey.ExpandMap.TotalDist));
        }
        if (bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.RemainDist)) {
            this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.RemainDist, bundle.getInt(RouteGuideParams.RGKey.ExpandMap.RemainDist));
        }
        if (bundle.containsKey(RouteGuideParams.RGKey.ExpandMap.AddDistance) && !z10) {
            this.f33655i = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.AddDistance);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGEnlargeRoadMapModel", "getVectorMapData mCurrentAddDistance: " + this.f33655i);
            }
        }
        this.f33648b.putInt("resid", iM36429e);
        this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.LastCarPosX, this.f33657k);
        this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.LastCarPosY, this.f33658l);
        this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.LastCarRotate, this.f33659m);
        this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.CarPosX, bundle.getInt(RouteGuideParams.RGKey.ExpandMap.CarPosX, 0));
        this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.CarPosY, bundle.getInt(RouteGuideParams.RGKey.ExpandMap.CarPosY, 0));
        this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.CarRotate, bundle.getInt(RouteGuideParams.RGKey.ExpandMap.CarRotate, 0));
        this.f33648b.putBoolean("remain_dist_hide", bundle.getBoolean("remain_dist_hide", false));
        if (!z10) {
            this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.LastCarPosX, 0);
            this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.LastCarPosY, 0);
            this.f33648b.putInt(RouteGuideParams.RGKey.ExpandMap.LastCarRotate, 0);
            int[] intArray = bundle.getIntArray(RouteGuideParams.RGKey.ExpandMap.ImageBytes);
            if (intArray != null) {
                this.f33660n = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.ImageWidth, 0);
                this.f33661o = bundle.getInt(RouteGuideParams.RGKey.ExpandMap.ImageHeight, 0);
                if (!m36542u().m36552a(intArray, this.f33660n, this.f33661o)) {
                    LogUtil.m37974e("RGEnlargeRoadMapModel", "!# setRasterImage fail");
                    return null;
                }
            } else {
                LogUtil.m37974e("RGEnlargeRoadMapModel", "!# null vector image buffer!");
                return null;
            }
        }
        return this.f33648b;
    }

    /* JADX INFO: renamed from: c */
    public Bitmap m36558c() {
        return this.f33651e;
    }
}
