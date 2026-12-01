package com.baidu.navisdk.skyeye.log;

import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import com.baidu.platform.comapi.map.MapBundleKey;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.skyeye.log.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6443a {

    /* JADX INFO: renamed from: a */
    public int f29736a = -1;

    /* JADX INFO: renamed from: b */
    public boolean f29737b = false;

    /* JADX INFO: renamed from: c */
    public int f29738c = 0;

    /* JADX INFO: renamed from: d */
    public long f29739d = 0;

    /* JADX INFO: renamed from: e */
    public int f29740e = -1;

    /* JADX INFO: renamed from: f */
    public long f29741f = -1;

    /* JADX INFO: renamed from: g */
    public int f29742g = 0;

    /* JADX INFO: renamed from: h */
    public int f29743h = 0;

    /* JADX INFO: renamed from: i */
    public C6444b f29744i;

    /* JADX INFO: renamed from: a */
    public void m31408a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f29736a = jSONObject.optInt("id", 0);
        this.f29737b = jSONObject.optInt(NavigationLuaField.NAVI_LUA_NPC_OPEN, 0) == 1;
        this.f29740e = jSONObject.optInt("dur", -1);
        this.f29738c = jSONObject.optInt(MapBundleKey.MapObjKey.OBJ_LEVEL, 0);
        this.f29739d = jSONObject.optLong(MapItem.KEY_CLICK_TAG, 0L);
        this.f29742g = jSONObject.optInt("rcsize", 200);
        this.f29743h = jSONObject.optInt("rptype", 0);
        this.f29741f = jSONObject.optLong("deadline", -1L);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rpconfig");
        if (jSONObjectOptJSONObject != null) {
            C6444b c6444b = new C6444b();
            this.f29744i = c6444b;
            c6444b.m31410a(jSONObjectOptJSONObject);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("mId");
        sb2.append(this.f29736a);
        sb2.append("isOpen");
        sb2.append(this.f29737b);
        sb2.append("mLevelSwitcher");
        sb2.append(this.f29738c);
        sb2.append("mTagSwitcher");
        sb2.append(this.f29739d);
        sb2.append("mMaxRecordSize");
        sb2.append(this.f29742g);
        sb2.append("mReportType");
        sb2.append(this.f29743h);
        sb2.append("mDeadlineTime");
        sb2.append(this.f29741f);
        sb2.append("mReportConfig");
        C6444b c6444b = this.f29744i;
        sb2.append(c6444b == null ? "null" : c6444b.toString());
        return sb2.toString();
    }
}
