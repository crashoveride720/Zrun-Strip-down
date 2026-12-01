package com.baidu.navcore.http;

import com.baidu.navisdk.util.http.center.C7334h;
import com.baidu.navisdk.util.http.center.C7336j;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.baidu.navcore.http.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4243d implements Serializable {

    /* JADX INFO: renamed from: a */
    protected final ConcurrentHashMap<String, String> f20958a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    protected final ConcurrentHashMap<String, a> f20959b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c */
    protected final ConcurrentHashMap<String, List<a>> f20960c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d */
    protected final ConcurrentHashMap<String, Object> f20961d = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: e */
    private final boolean f20962e;

    /* JADX INFO: renamed from: com.baidu.navcore.http.d$a */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: a */
        public final File f20963a;

        public a(File file, String str, String str2) {
            this.f20963a = file;
        }
    }

    public C4243d(Map<String, String> map, boolean z10) {
        this.f20962e = z10;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                m18722a(entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private List<C7336j> m18718a(String str, Object obj) {
        Object obj2;
        LinkedList linkedList = new LinkedList();
        int i10 = 0;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            ArrayList arrayList = new ArrayList(map.keySet());
            if (arrayList.size() > 0 && (arrayList.get(0) instanceof Comparable)) {
                Collections.sort(arrayList);
            }
            for (Object obj3 : arrayList) {
                if ((obj3 instanceof String) && (obj2 = map.get(obj3)) != null) {
                    linkedList.addAll(m18718a(str == null ? (String) obj3 : String.format(Locale.US, "%s[%s]", str, obj3), obj2));
                }
            }
        } else if (obj instanceof List) {
            List list = (List) obj;
            int size = list.size();
            while (i10 < size) {
                linkedList.addAll(m18718a(String.format(Locale.US, "%s[%d]", str, Integer.valueOf(i10)), list.get(i10)));
                i10++;
            }
        } else if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            while (i10 < length) {
                linkedList.addAll(m18718a(String.format(Locale.US, "%s[%d]", str, Integer.valueOf(i10)), objArr[i10]));
                i10++;
            }
        } else {
            if (!(obj instanceof Set)) {
                linkedList.add(new C7336j(str, obj.toString()));
                return linkedList;
            }
            Iterator it = ((Set) obj).iterator();
            while (it.hasNext()) {
                linkedList.addAll(m18718a(str, it.next()));
            }
        }
        return linkedList;
    }

    /* JADX INFO: renamed from: b */
    public String m18723b() {
        return C7334h.m38577a(m18724c(), this.f20962e);
    }

    /* JADX INFO: renamed from: c */
    public List<C7336j> m18724c() {
        LinkedList linkedList = new LinkedList();
        for (Map.Entry<String, String> entry : this.f20958a.entrySet()) {
            linkedList.add(new C7336j(entry.getKey(), entry.getValue()));
        }
        linkedList.addAll(m18718a((String) null, this.f20961d));
        return linkedList;
    }

    /* JADX INFO: renamed from: d */
    public ConcurrentHashMap<String, String> m18725d() {
        return this.f20958a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : this.f20958a.entrySet()) {
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append(entry.getKey());
            sb2.append("=");
            sb2.append(entry.getValue());
        }
        for (Map.Entry<String, a> entry2 : this.f20959b.entrySet()) {
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append(entry2.getKey());
            sb2.append("=");
            sb2.append("FILE");
        }
        for (Map.Entry<String, List<a>> entry3 : this.f20960c.entrySet()) {
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append(entry3.getKey());
            sb2.append("=");
            sb2.append("FILES(SIZE=");
            sb2.append(entry3.getValue().size());
            sb2.append(")");
        }
        for (C7336j c7336j : m18718a((String) null, this.f20961d)) {
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append(c7336j.mo38582a());
            sb2.append("=");
            sb2.append(c7336j.mo38583b());
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m18720a(String str, File file) throws FileNotFoundException {
        m18721a(str, file, null, null);
    }

    /* JADX INFO: renamed from: a */
    public void m18721a(String str, File file, String str2, String str3) throws FileNotFoundException {
        if (file == null || !file.exists()) {
            throw new FileNotFoundException();
        }
        if (str != null) {
            this.f20959b.put(str, new a(file, str2, str3));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18722a(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        this.f20958a.put(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public ConcurrentHashMap<String, a> m18719a() {
        return this.f20959b;
    }
}
