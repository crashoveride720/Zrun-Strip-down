package p406j5;

import p687vo.C19606c0;

/* JADX INFO: renamed from: j5.g */
/* JADX INFO: loaded from: classes.dex */
public final class C14763g {
    /* JADX INFO: renamed from: a */
    public static final <T, C> T m76535a(Class<C> cls, String str) {
        String name;
        String str2;
        cls.getClass();
        str.getClass();
        Package r10 = cls.getPackage();
        if (r10 == null || (name = r10.getName()) == null) {
            name = "";
        }
        String canonicalName = cls.getCanonicalName();
        canonicalName.getClass();
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String str3 = C19606c0.m93823P(canonicalName, '.', '_', false, 4, null) + str;
        try {
            if (name.length() == 0) {
                str2 = str3;
            } else {
                str2 = name + '.' + str3;
            }
            Class<?> cls2 = Class.forName(str2, true, cls.getClassLoader());
            cls2.getClass();
            return (T) cls2.getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + str3 + " does not exist. Is Room annotation processor correctly configured?", e10);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("Cannot access the constructor " + cls.getCanonicalName(), e11);
        } catch (InstantiationException e12) {
            throw new RuntimeException("Failed to create an instance of " + cls.getCanonicalName(), e12);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m76536b(Class cls, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "_Impl";
        }
        return m76535a(cls, str);
    }
}
