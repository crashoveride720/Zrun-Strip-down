package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.bumptech.glide.e */
/* JADX INFO: loaded from: classes3.dex */
public class C8203e {

    /* JADX INFO: renamed from: a */
    public final Map<Class<?>, Object> f39780a;

    /* JADX INFO: renamed from: com.bumptech.glide.e$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Map<Class<?>, Object> f39781a = new HashMap();

        /* JADX INFO: renamed from: b */
        public C8203e m43577b() {
            return new C8203e(this);
        }
    }

    public C8203e(a aVar) {
        this.f39780a = Collections.unmodifiableMap(new HashMap(aVar.f39781a));
    }

    /* JADX INFO: renamed from: a */
    public boolean m43575a(Class<Object> cls) {
        return this.f39780a.containsKey(cls);
    }
}
