package com.baidu.navisdk.model.datastruct;

import android.os.Bundle;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4873b {

    /* JADX INFO: renamed from: a */
    public int f23040a;

    /* JADX INFO: renamed from: b */
    public String f23041b;

    /* JADX INFO: renamed from: c */
    private int f23042c;

    /* JADX INFO: renamed from: e */
    private String[] f23044e;

    /* JADX INFO: renamed from: f */
    private int f23045f;

    /* JADX INFO: renamed from: h */
    private Map<Integer, a> f23047h;

    /* JADX INFO: renamed from: d */
    private final ArrayList<C7505c> f23043d = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    private final List<String> f23046g = new ArrayList();

    public C4873b() {
        int iAbs = Math.abs(new Random().nextInt());
        this.f23040a = iAbs;
        this.f23041b = String.valueOf(iAbs);
    }

    /* JADX INFO: renamed from: a */
    public C4873b m22037a(C7505c c7505c) {
        this.f23043d.add(c7505c);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public Bundle m22041b() {
        Bundle bundle = new Bundle();
        bundle.putLong("id", this.f23040a);
        bundle.putString(MapItem.KEY_ITEM_SID, this.f23041b);
        bundle.putInt("priority", this.f23042c);
        bundle.putInt("patternId", this.f23045f);
        Bundle[] bundleArr = new Bundle[this.f23043d.size()];
        int i10 = 0;
        for (int i11 = 0; i11 < this.f23043d.size(); i11++) {
            Bundle bundle2 = new Bundle();
            bundle2.putDouble("latitude", this.f23043d.get(i11).m39798b());
            bundle2.putDouble("longitude", this.f23043d.get(i11).m39793a());
            bundleArr[i11] = bundle2;
        }
        bundle.putParcelableArray("pointsArray", bundleArr);
        String[] strArr = this.f23044e;
        if (strArr != null) {
            bundle.putStringArray("contents", strArr);
        }
        Map<Integer, a> map = this.f23047h;
        if (map != null && !map.isEmpty()) {
            Bundle[] bundleArr2 = new Bundle[this.f23047h.size()];
            for (Map.Entry<Integer, a> entry : this.f23047h.entrySet()) {
                Bundle bundle3 = new Bundle();
                bundleArr2[i10] = bundle3;
                bundle3.putInt("key", entry.getKey().intValue());
                bundleArr2[i10].putBundle("value", entry.getValue().m22046a());
                i10++;
            }
            bundle.putParcelableArray("clickArray", bundleArr2);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: c */
    public void m22044c(String[] strArr) {
    }

    public String toString() {
        return "BNMapGData{id=" + this.f23040a + ", sid=" + this.f23041b + ", priority=" + this.f23042c + ", points=" + this.f23043d + ", contents=" + Arrays.toString(this.f23044e) + ", patternId=" + this.f23045f + '}';
    }

    /* JADX INFO: renamed from: a */
    public C4873b m22038a(String str) {
        this.f23041b = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public int m22035a() {
        return this.f23045f;
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public C4873b m22036a(int i10) {
        this.f23040a = i10;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C4873b m22040a(String... strArr) {
        this.f23044e = strArr;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C4873b m22039a(List<String> list) {
        this.f23046g.addAll(list);
        return this;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f23048a;

        /* JADX INFO: renamed from: b */
        public String f23049b;

        /* JADX INFO: renamed from: c */
        public String f23050c;

        /* JADX INFO: renamed from: d */
        public Map<Integer, Integer> f23051d;

        /* JADX INFO: renamed from: e */
        public int f23052e;

        /* JADX INFO: renamed from: f */
        public double f23053f = 3.0d;

        /* JADX INFO: renamed from: g */
        public double f23054g = 21.0d;

        /* JADX INFO: renamed from: a */
        public Bundle m22046a() {
            Bundle bundle = new Bundle();
            bundle.putInt("type", this.f23048a);
            bundle.putString("content", this.f23049b);
            bundle.putString("extra", this.f23050c);
            Map<Integer, Integer> map = this.f23051d;
            if (map != null && !map.isEmpty()) {
                Bundle[] bundleArr = new Bundle[this.f23051d.size()];
                int i10 = 0;
                for (Map.Entry<Integer, Integer> entry : this.f23051d.entrySet()) {
                    Bundle bundle2 = new Bundle();
                    bundleArr[i10] = bundle2;
                    bundle2.putInt("key", entry.getKey().intValue());
                    bundleArr[i10].putInt("value", entry.getValue().intValue());
                    i10++;
                }
                bundle.putParcelableArray("zoomArray", bundleArr);
            }
            bundle.putDouble("minLevel", this.f23053f);
            bundle.putDouble("maxLevel", this.f23054g);
            return bundle;
        }

        public String toString() {
            return "ClickAction{type=" + this.f23048a + ", content='" + this.f23049b + "', extra='" + this.f23050c + "', zoomMethods=" + this.f23051d + ", zoomMethod=" + this.f23052e + ", minLevel=" + this.f23053f + ", maxLevel=" + this.f23054g + '}';
        }

        /* JADX INFO: renamed from: a */
        public static a m22045a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            a aVar = new a();
            aVar.f23048a = jSONObject.optInt("key");
            aVar.f23049b = jSONObject.optString("value");
            aVar.f23050c = jSONObject.optString("extData");
            aVar.f23052e = jSONObject.optInt("zoomMethod");
            aVar.f23053f = jSONObject.optDouble("minLevel");
            aVar.f23054g = jSONObject.optDouble("minLevel");
            return aVar;
        }
    }

    /* JADX INFO: renamed from: b */
    public C4873b m22042b(int i10) {
        this.f23045f = i10;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public void m22043b(String[] strArr) {
    }
}
