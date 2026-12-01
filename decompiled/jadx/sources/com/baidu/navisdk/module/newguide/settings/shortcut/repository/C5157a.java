package com.baidu.navisdk.module.newguide.settings.shortcut.repository;

import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.newguide.settings.shortcut.C5153a;
import com.baidu.navisdk.module.newguide.settings.shortcut.beans.C5155a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.repository.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5157a {
    /* JADX INFO: renamed from: d */
    private String m24062d() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(EnumC4802b.FUNC_SETTING_ROUTE_SEARCH.m21675b() ? "1&" : "");
        sb2.append(EnumC4802b.FUNC_TEAM_TRIP.m21675b() ? "2&" : "");
        sb2.append(EnumC4802b.FUNC_TRAVEL_SHARE.m21675b() ? "3&" : "");
        sb2.append(BNSettingManager.isUgcButtonEnable() ? "4&" : "");
        sb2.append("5&");
        sb2.append(EnumC4802b.FUNC_CAR_LOGO_SELECT.m21675b() ? "7&" : "");
        sb2.append("8&9&");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m24064a(ArrayList<C5155a> arrayList) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGShortcutRepository", "saveCustomFun:" + Arrays.toString(arrayList.toArray()));
        }
        String str = "";
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            String str2 = "";
            for (int i10 = 0; i10 < size; i10++) {
                C5155a c5155a = arrayList.get(i10);
                if (c5155a != null) {
                    str2 = TextUtils.isEmpty(str2) ? c5155a.f24889a + "" : str2 + "&" + c5155a.f24889a;
                }
            }
            str = str2;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGShortcutRepository", "saveCustomFun:" + str);
        }
        BNCommSettingManager.getInstance().saveProCustomShortcutFun(str);
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<C5155a> m24065b() {
        String strM24062d = m24062d();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGShortcutRepository", "getCustomFunList default = :" + strM24062d);
        }
        return m24061a(strM24062d);
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<C5155a> m24066c() {
        String strM24062d = m24062d();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGShortcutRepository", "getDefaultFunList:" + strM24062d);
        }
        return m24061a(strM24062d);
    }

    /* JADX INFO: renamed from: a */
    private ArrayList<C5155a> m24061a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGShortcutRepository", "getShortcutFunList:" + str);
        }
        if (TextUtils.isEmpty(str)) {
            return new ArrayList<>();
        }
        String[] strArrSplit = str.split("&");
        if (strArrSplit.length == 0) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGShortcutRepository", "getShortcutFunList customIds.length == 0");
            }
            return new ArrayList<>();
        }
        ArrayList<C5155a> arrayList = new ArrayList<>(strArrSplit.length);
        for (String str2 : strArrSplit) {
            try {
                int i10 = Integer.parseInt(str2);
                C5155a c5155aM24023a = C5153a.m24023a(i10);
                if (c5155aM24023a != null) {
                    c5155aM24023a.f24891c = C5153a.m24026c(i10);
                    c5155aM24023a.f24896h = C5153a.m24027d(i10);
                    c5155aM24023a.f24897i = C5153a.m24028e(i10);
                    arrayList.add(c5155aM24023a);
                }
            } catch (Exception e10) {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38114b()) {
                    enumC7268i2.m38125f(e10.getMessage());
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public SparseArray<C5155a> m24063a() {
        int[] iArr = {1, 2, 3, 4, 5, 7, 8, 9};
        SparseArray<C5155a> sparseArray = new SparseArray<>(8);
        for (int i10 = 0; i10 < 8; i10++) {
            int i11 = iArr[i10];
            C5155a c5155aM24023a = C5153a.m24023a(i11);
            if (c5155aM24023a != null) {
                c5155aM24023a.f24891c = C5153a.m24025b(i11);
                sparseArray.put(i11, c5155aM24023a);
            }
        }
        return sparseArray;
    }
}
