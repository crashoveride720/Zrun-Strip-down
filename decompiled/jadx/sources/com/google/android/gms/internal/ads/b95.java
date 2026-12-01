package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3007c0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b95 {
    /* JADX INFO: renamed from: b */
    public static t85 m46888b(Class cls) {
        ClassLoader classLoader = b95.class.getClassLoader();
        if (cls.equals(t85.class)) {
            try {
                try {
                    return (t85) cls.cast(((b95) Class.forName("com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader", true, classLoader).getConstructor(null).newInstance(null)).m46889a());
                } catch (ReflectiveOperationException e10) {
                    throw new IllegalStateException(e10);
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        Iterator it = ServiceLoader.load(b95.class, classLoader).iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            try {
                arrayList.add((t85) cls.cast(((b95) it.next()).m46889a()));
            } catch (ServiceConfigurationError e11) {
                Logger.getLogger(o85.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(cls.getSimpleName()), (Throwable) e11);
            }
        }
        if (arrayList.size() == 1) {
            return (t85) arrayList.get(0);
        }
        if (arrayList.size() == 0) {
            return null;
        }
        try {
            return (t85) cls.getMethod("combine", Collection.class).invoke(null, arrayList);
        } catch (ReflectiveOperationException e12) {
            C3007c0.m13286a(e12);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract t85 m46889a();
}
