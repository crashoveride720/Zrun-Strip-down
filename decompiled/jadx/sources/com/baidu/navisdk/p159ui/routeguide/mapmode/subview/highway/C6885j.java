package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway;

import android.text.TextUtils;
import android.widget.ImageView;
import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.j */
/* JADX INFO: loaded from: classes3.dex */
public class C6885j {

    /* JADX INFO: renamed from: a */
    public static final a f32889a = new a();

    /* JADX INFO: renamed from: b */
    public static final b f32890b = new b();

    /* JADX INFO: renamed from: c */
    public static final String[] f32891c = {IBNRouteResultManager.NearbySearchKeyword.Service, "停车区", IBNRouteResultManager.NearbySearchKeyword.Gas_Station, "加气站", "观景台", "加水站", "紧急停车带"};

    /* JADX INFO: renamed from: d */
    public static boolean f32892d = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.j$c */
    public static final class c implements Comparator<Integer> {

        /* JADX INFO: renamed from: a */
        private final ArrayList<Integer> f32893a;

        public c(ArrayList<Integer> arrayList) {
            this.f32893a = arrayList;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Integer num, Integer num2) {
            int iIndexOf = this.f32893a.indexOf(num);
            int iIndexOf2 = this.f32893a.indexOf(num2);
            if (iIndexOf < 0) {
                iIndexOf = Integer.MIN_VALUE;
            }
            if (iIndexOf2 < 0) {
                iIndexOf2 = Integer.MIN_VALUE;
            }
            return iIndexOf - iIndexOf2;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.j$d */
    public static abstract class d {
        /* JADX INFO: renamed from: a */
        public abstract int mo35717a(int i10);

        /* JADX INFO: renamed from: a */
        public abstract ArrayList<Integer> mo35718a();
    }

    /* JADX INFO: renamed from: a */
    public static void m35716a(List<Integer> list, List<ImageView> list2, d dVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38106a("BNServiceAreaUtils", "refreshServiceIcon", "subTypes", list);
        }
        if (dVar == null) {
            dVar = f32889a;
        }
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new c(dVar.mo35718a()));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iMo35717a = dVar.mo35717a(((Integer) it.next()).intValue());
            if (iMo35717a != -1) {
                arrayList2.add(Integer.valueOf(iMo35717a));
            }
        }
        int size = arrayList2.size();
        if (size == 0) {
            for (int i10 = 0; i10 < list2.size(); i10++) {
                ImageView imageView = list2.get(i10);
                if (imageView != null) {
                    if (i10 == 0) {
                        imageView.setImageResource(C4662R.drawable.nsdk_drawable_rg_hw_service_park);
                        imageView.setVisibility(0);
                    } else {
                        imageView.setVisibility(8);
                    }
                }
            }
        }
        for (int i11 = 0; i11 < list2.size(); i11++) {
            ImageView imageView2 = list2.get(i11);
            if (imageView2 != null) {
                if (i11 < size) {
                    int iIntValue = ((Integer) arrayList2.get(i11)).intValue();
                    imageView2.setVisibility(0);
                    imageView2.setImageDrawable(C7080b.m37806f(iIntValue));
                } else {
                    imageView2.setVisibility(8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.j$a */
    public static class a extends d {
        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.C6885j.d
        /* JADX INFO: renamed from: a */
        public ArrayList<Integer> mo35718a() {
            ArrayList<Integer> arrayList = new ArrayList<>();
            arrayList.add(8);
            arrayList.add(1);
            arrayList.add(2);
            arrayList.add(32);
            arrayList.add(64);
            arrayList.add(128);
            arrayList.add(16);
            arrayList.add(256);
            arrayList.add(4);
            return arrayList;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.C6885j.d
        /* JADX INFO: renamed from: a */
        public int mo35717a(int i10) {
            if (i10 == 1) {
                return C4662R.drawable.nsdk_drawable_rg_hw_service_petrol_station;
            }
            if (i10 == 2) {
                return C4662R.drawable.nsdk_drawable_rg_hw_service_charging_station_white;
            }
            if (i10 == 4) {
                return C4662R.drawable.nsdk_drawable_rg_hw_service_gas;
            }
            if (i10 == 8) {
                return C4662R.drawable.nsdk_drawable_rg_hw_service_park;
            }
            if (i10 == 16) {
                return C4662R.drawable.nsdk_drawable_rg_hw_service_garage;
            }
            if (i10 == 32) {
                return C4662R.drawable.nsdk_drawable_rg_hw_service_diningroom;
            }
            if (i10 == 64) {
                return C4662R.drawable.nsdk_drawable_rg_hw_service_toilet;
            }
            if (i10 == 128) {
                return C4662R.drawable.nsdk_drawable_rg_hw_service_shop;
            }
            if (i10 != 256) {
                return -1;
            }
            return C4662R.drawable.nsdk_drawable_rg_hw_service_recreation;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.j$b */
    public static class b extends d {
        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.C6885j.d
        /* JADX INFO: renamed from: a */
        public ArrayList<Integer> mo35718a() {
            ArrayList<Integer> arrayList = new ArrayList<>();
            arrayList.add(2);
            arrayList.add(8);
            arrayList.add(1);
            arrayList.add(32);
            arrayList.add(64);
            arrayList.add(128);
            arrayList.add(16);
            arrayList.add(256);
            arrayList.add(4);
            return arrayList;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.C6885j.d
        /* JADX INFO: renamed from: a */
        public int mo35717a(int i10) {
            if (i10 == 1) {
                return C4662R.drawable.nsdk_drawable_rg_hw_service_petrol_station;
            }
            if (i10 == 2) {
                return C4662R.drawable.nsdk_drawable_rg_hw_service_charging_station_white;
            }
            if (i10 == 4) {
                return C4662R.drawable.nsdk_drawable_rg_hw_service_gas;
            }
            if (i10 == 8) {
                return C4662R.drawable.nsdk_drawable_rg_hw_service_park;
            }
            if (i10 == 16) {
                return C4662R.drawable.nsdk_drawable_rg_hw_service_garage;
            }
            if (i10 == 32) {
                return C4662R.drawable.nsdk_drawable_rg_hw_service_diningroom;
            }
            if (i10 == 64) {
                return C4662R.drawable.nsdk_drawable_rg_hw_service_toilet;
            }
            if (i10 == 128) {
                return C4662R.drawable.nsdk_drawable_rg_hw_service_shop;
            }
            if (i10 != 256) {
                return -1;
            }
            return C4662R.drawable.nsdk_drawable_rg_hw_service_recreation;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m35714a(int i10, d dVar) {
        if (dVar == null) {
            dVar = f32889a;
        }
        return dVar.mo35717a(i10);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048 A[PHI: r3
      0x0048: PHI (r3v4 java.lang.String) = (r3v1 java.lang.String), (r3v5 java.lang.String) binds: [B:33:0x006e, B:21:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    public static String m35715a(C5249e c5249e) {
        String strM24880j;
        int iM24889s = c5249e.m24889s();
        String strSubstring = null;
        if (iM24889s == 1) {
            strM24880j = c5249e.m24880j();
            if (!TextUtils.isEmpty(strM24880j) && strM24880j.endsWith("收费站")) {
                int length = strM24880j.length() - 3;
                strSubstring = length > 0 ? strM24880j.substring(0, length) : strM24880j;
            }
            if (!TextUtils.isEmpty(strSubstring)) {
                strM24880j = strSubstring;
            }
        } else if (iM24889s != 4 && iM24889s != 7) {
            strM24880j = c5249e.m24880j();
        } else {
            strM24880j = c5249e.m24880j();
            if (!TextUtils.isEmpty(strM24880j)) {
                for (String str : f32891c) {
                    if (strM24880j.endsWith(str)) {
                        int length2 = strM24880j.length() - str.length();
                        if (length2 <= 0) {
                            strSubstring = strM24880j;
                            break;
                        }
                        strSubstring = strM24880j.substring(0, length2);
                        break;
                    }
                }
            }
            if (!TextUtils.isEmpty(strSubstring)) {
                strM24880j = strSubstring;
            }
        }
        if (!f32892d) {
            return strM24880j;
        }
        return strM24880j + "测试服务区名称超长情况的UI效果";
    }
}
