package com.baidu.navisdk.ugc.report.data.datarepository;

import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.i */
/* JADX INFO: loaded from: classes2.dex */
public class C6567i {

    /* JADX INFO: renamed from: a */
    private boolean f30901a;

    /* JADX INFO: renamed from: b */
    private ArrayList<c> f30902b;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.i$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final C6567i f30903a = new C6567i();
    }

    private C6567i() {
        this.f30901a = false;
    }

    /* JADX INFO: renamed from: c */
    public static C6567i m32802c() {
        return b.f30903a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m32804a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            this.f30901a = jSONObject.optInt("is_open", 0) == 1;
            JSONArray jSONArray = jSONObject.getJSONArray("sugs");
            if (jSONArray != null) {
                int length = jSONArray.length();
                if (this.f30902b == null) {
                    this.f30902b = new ArrayList<>(length);
                }
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                    if (jSONObject2 != null) {
                        c cVar = new c();
                        cVar.f30904a = jSONObject2.optInt("type", -1);
                        JSONArray jSONArray2 = jSONObject2.getJSONArray("tags");
                        int length2 = jSONArray2.length();
                        cVar.f30905b = new String[length2];
                        for (int i11 = 0; i11 < length2; i11++) {
                            cVar.f30905b[i11] = jSONArray2.getString(i11);
                        }
                        this.f30902b.add(cVar);
                    }
                }
                EnumC7268i enumC7268i = EnumC7268i.UGC;
                if (enumC7268i.m38120d() && this.f30902b != null) {
                    enumC7268i.m38122e("UgcModule_SugUgcSugDefaultPromptRepo", toString());
                }
            }
            return true;
        } catch (Exception e10) {
            if (EnumC7268i.UGC.m38120d()) {
                e10.printStackTrace();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m32806b() {
        return this.f30901a;
    }

    public String toString() {
        return "UgcSugDefaultPromptRepository{isOpenDefaultPrompt=" + this.f30901a + ", mDefaultPromptDataList=" + this.f30902b + '}';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.i$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        private int f30904a;

        /* JADX INFO: renamed from: b */
        private String[] f30905b;

        /* JADX INFO: renamed from: b */
        public boolean m32813b() {
            String[] strArr = this.f30905b;
            return strArr == null || strArr.length <= 0;
        }

        public String toString() {
            return "UgcSugDefaultPromptData{type=" + this.f30904a + ", tags=" + Arrays.toString(this.f30905b) + '}';
        }

        /* JADX INFO: renamed from: a */
        public String[] m32812a() {
            return this.f30905b;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m32803a() {
        ArrayList<c> arrayList = this.f30902b;
        return arrayList == null || arrayList.isEmpty();
    }

    /* JADX INFO: renamed from: a */
    public String[] m32805a(int i10) {
        ArrayList<c> arrayList = this.f30902b;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (c cVar : this.f30902b) {
                if (cVar != null && !cVar.m32813b() && i10 == cVar.f30904a) {
                    return cVar.m32812a();
                }
            }
        }
        return null;
    }
}
