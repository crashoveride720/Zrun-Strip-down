package com.baidu.navisdk.module.dynamicui;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.imageloader.config.ImageDiskCacheStrategy;
import com.baidu.navisdk.imageloader.interfaces.ImageLoaderRequestListener;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5068f {

    /* JADX INFO: renamed from: c */
    private static C5068f f24497c;

    /* JADX INFO: renamed from: a */
    private Map<String, List<d>> f24498a = new HashMap();

    /* JADX INFO: renamed from: b */
    private Set<String> f24499b = new HashSet();

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.f$a */
    public class a extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Map f24500a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f24501b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Map map, Map map2) {
            super(str);
            this.f24500a = map;
            this.f24501b = map2;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C5068f.this.m23343b((Map<String, String>) this.f24500a, (Map<String, String>) this.f24501b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.f$b */
    public class b extends AbstractRunnableC7425b {
        public b(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            for (Map.Entry entry : C5068f.this.f24498a.entrySet()) {
                List list = (List) entry.getValue();
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C5068f.this.m23336a((d) it.next());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.f$c */
    public class c implements ImageLoaderRequestListener<Drawable> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ d f24504a;

        public c(C5068f c5068f, d dVar) {
            this.f24504a = dVar;
        }

        @Override // com.baidu.navisdk.imageloader.interfaces.ImageLoaderRequestListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, Object obj) {
            this.f24504a.f24506b = true;
            EnumC7268i enumC7268i = EnumC7268i.DYNA_DATA;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("DynamicUIDataPreload", "onResourceReady(), " + this.f24504a);
            }
        }

        @Override // com.baidu.navisdk.imageloader.interfaces.ImageLoaderRequestListener
        public void onFail(Throwable th2, Object obj) {
            this.f24504a.f24506b = false;
            EnumC7268i enumC7268i = EnumC7268i.DYNA_DATA;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("DynamicUIDataPreload", "onException(), " + this.f24504a);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.f$d */
    public class d {

        /* JADX INFO: renamed from: a */
        String f24505a;

        /* JADX INFO: renamed from: b */
        boolean f24506b = false;

        public d(C5068f c5068f, String str) {
            this.f24505a = str;
        }

        public String toString() {
            return "UrlModel{url='" + this.f24505a + "', isDownloaded=" + this.f24506b + '}';
        }
    }

    private C5068f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m23343b(Map<String, String> map, Map<String, String> map2) {
        if (C4665a.m20958c().m20961b() == null) {
            EnumC7268i.DYNA_DATA.m38119d("DynamicUIDataPreload", "DynamicUIDataPreload e activity is null");
            return;
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                m23346c(entry.getValue(), entry.getKey());
                this.f24499b.add(entry.getKey());
            }
        }
        if (map2 != null) {
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                m23342b(entry2.getValue(), entry2.getKey());
                this.f24499b.add(entry2.getKey());
            }
        }
        C7424a.m39137c(new b("DynamicUIDataPreload"));
    }

    /* JADX INFO: renamed from: c */
    private void m23346c(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("templates");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                m23344b(jSONArray.getJSONObject(i10), str2);
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m23349a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("DynamicUIDataPreload", "isPreLoaded(), name = " + str + " urlMap = " + this.f24498a + " parsedSet = " + this.f24499b);
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (!this.f24499b.contains(str)) {
            return false;
        }
        List<d> list = this.f24498a.get(str);
        if (list == null) {
            return true;
        }
        Iterator<d> it = list.iterator();
        while (it.hasNext()) {
            if (!it.next().f24506b) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private boolean m23347c(String str) {
        try {
            new JSONObject(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C5068f m23334a() {
        if (f24497c == null) {
            f24497c = new C5068f();
        }
        return f24497c;
    }

    /* JADX INFO: renamed from: a */
    public void m23348a(Map<String, String> map, Map<String, String> map2) {
        if (BNSettingManager.getDynaPreload()) {
            C7424a.m39131a((AbstractRunnableC7425b) new a("DynamicUIDataPreload", map, map2), 10001);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23336a(d dVar) {
        if (dVar == null) {
            return;
        }
        ImageLoader.with(C4665a.m20958c().m20959a()).load(dVar.f24505a).diskCacheStrategy(ImageDiskCacheStrategy.SOURCE).setImageLoaderRequestListener(new c(this, dVar)).preload();
    }

    /* JADX INFO: renamed from: a */
    private void m23340a(JSONArray jSONArray, String str) throws JSONException {
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            m23341a(jSONArray.getJSONObject(i10), str);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m23341a(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String string = jSONObject.getString(itKeys.next());
                if (!TextUtils.isEmpty(string)) {
                    if (Pattern.matches("https?://.+\\.(jpg|gif|png|webp)", string)) {
                        m23339a(str, string);
                    } else if (m23347c(string)) {
                        m23341a(new JSONObject(string), str);
                    } else if (m23345b(string)) {
                        m23340a(new JSONArray(string), str);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m23344b(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(StyleAttr.NAME_STYLE);
        if (jSONObjectOptJSONObject != null) {
            String strOptString = jSONObjectOptJSONObject.optString("src");
            if (!TextUtils.isEmpty(strOptString) && Pattern.matches("https?://.+\\.(jpg|gif|png|webp)", strOptString)) {
                m23339a(str, strOptString);
            }
            String strOptString2 = jSONObjectOptJSONObject.optString("bgImg");
            if (!TextUtils.isEmpty(strOptString2) && Pattern.matches("https?://.+\\.(jpg|gif|png|webp)", strOptString2)) {
                m23339a(str, strOptString2);
            }
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                m23344b(jSONArrayOptJSONArray.optJSONObject(i10), str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m23339a(String str, String str2) {
        List<d> list = this.f24498a.get(str);
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new d(this, str2));
            this.f24498a.put(str, arrayList);
            return;
        }
        list.add(new d(this, str2));
    }

    /* JADX INFO: renamed from: b */
    private void m23342b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            m23340a(new JSONObject(str).getJSONArray("cards"), str2);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m23345b(String str) {
        try {
            new JSONArray(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
