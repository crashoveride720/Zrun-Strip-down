package com.baidu.navisdk.ugc.routereport.models;

import com.baidu.navisdk.util.common.EnumC7268i;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import java.util.Collections;
import org.bouncycastle.i18n.MessageBundle;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.routereport.models.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6606a {

    /* JADX INFO: renamed from: a */
    private ArrayList<C6607b> f31270a;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.routereport.models.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C6606a f31271a = new C6606a();
    }

    private C6606a() {
        this.f31270a = null;
    }

    /* JADX INFO: renamed from: a */
    private C6607b m33210a(boolean z10, JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject == null) {
            return null;
        }
        C6607b c6607b = new C6607b();
        try {
            c6607b.f31272a = z10;
            c6607b.f31273b = jSONObject.getString(MessageBundle.TITLE_ENTRY);
            c6607b.f31274c = jSONObject.getInt("type");
            if (jSONObject.has("icon")) {
                c6607b.f31275d = jSONObject.getString("icon");
            }
            if (!z10) {
                if (!jSONObject.has("subtype") || (jSONArray = jSONObject.getJSONArray("subtype")) == null || jSONArray.length() <= 0) {
                    m33213a(c6607b);
                } else {
                    int length = jSONArray.length();
                    c6607b.f31276e = new ArrayList<>(length);
                    for (int i10 = 0; i10 < length; i10++) {
                        try {
                            C6607b c6607bM33210a = m33210a(true, jSONArray.getJSONObject(i10));
                            EnumC7268i enumC7268i = EnumC7268i.UGC;
                            if (enumC7268i.m38120d()) {
                                enumC7268i.m38122e("UgcModule_RouteReport", "parseSingleItem: subItem --> " + c6607bM33210a.toString());
                            }
                            if (c6607bM33210a != null) {
                                c6607b.f31276e.add(c6607bM33210a);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
            if (!z10) {
                EnumC7268i enumC7268i2 = EnumC7268i.UGC;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("UgcModule_RouteReport", "parseSingleItem: parentItem --> " + c6607b.toString());
                }
            }
            return c6607b;
        } catch (Exception e10) {
            EnumC7268i enumC7268i3 = EnumC7268i.UGC;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("UgcModule_RouteReport", "parseSingleItem: Exception --> " + e10.toString());
            }
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m33211b() {
        int i10 = -1;
        int i11 = -1;
        for (int i12 = 0; i12 < this.f31270a.size() && (i10 == -1 || i11 == -1); i12++) {
            if (this.f31270a.get(i12).f31274c == 11) {
                i10 = i12;
            } else if (this.f31270a.get(i12).f31274c == 16) {
                i11 = i12;
            }
        }
        Collections.swap(this.f31270a, i10, i11);
    }

    /* JADX INFO: renamed from: c */
    private ArrayList<C6607b> m33212c(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length() + 1;
        ArrayList<C6607b> arrayList = new ArrayList<>(length);
        for (int i10 = 0; i10 < length; i10++) {
            try {
                C6607b c6607bM33210a = m33210a(false, jSONArray.getJSONObject(i10));
                if (c6607bM33210a != null) {
                    arrayList.add(c6607bM33210a);
                }
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public void m33216b(JSONArray jSONArray) {
        this.f31270a = m33212c(jSONArray);
    }

    /* JADX INFO: renamed from: a */
    public void m33215a(JSONArray jSONArray, JSONObject jSONObject) {
        C6607b c6607bM33210a;
        m33216b(jSONArray);
        if (jSONObject == null || this.f31270a == null || (c6607bM33210a = m33210a(false, jSONObject)) == null) {
            return;
        }
        this.f31270a.add(c6607bM33210a);
        m33211b();
    }

    /* JADX INFO: renamed from: a */
    public void m33214a(JSONArray jSONArray) {
        m33212c(jSONArray);
    }

    /* JADX INFO: renamed from: a */
    public static C6606a m33209a() {
        return b.f31271a;
    }

    /* JADX INFO: renamed from: a */
    public void m33213a(C6607b c6607b) {
        ArrayList<C6607b> arrayList = new ArrayList<>(4);
        c6607b.f31276e = arrayList;
        int i10 = c6607b.f31274c;
        if (i10 != 2) {
            switch (i10) {
                case 11:
                    arrayList.add(new C6607b(true, "找不到终点", 111));
                    c6607b.f31276e.add(new C6607b(true, "车辆无法通行", 112));
                    break;
                case 12:
                    arrayList.add(new C6607b(true, "播报延迟错过路口", UMErrorCode.E_UM_BE_EMPTY_URL_PATH));
                    c6607b.f31276e.add(new C6607b(true, "播报内容错误", UMErrorCode.E_UM_BE_ERROR_WORK_MODE));
                    break;
                case 13:
                    arrayList.add(new C6607b(true, "封路", 131));
                    c6607b.f31276e.add(new C6607b(true, "单向通行", 132));
                    c6607b.f31276e.add(new C6607b(true, "路不存在", 134));
                    c6607b.f31276e.add(new C6607b(true, "路障", 135));
                    break;
            }
            return;
        }
        arrayList.add(new C6607b(true, "有禁左", 21));
        c6607b.f31276e.add(new C6607b(true, "有禁右", 23));
        c6607b.f31276e.add(new C6607b(true, "有禁掉", 22));
    }
}
