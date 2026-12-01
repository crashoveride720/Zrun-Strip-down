package com.baidu.navisdk.framework;

import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Vector;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4667c {

    /* JADX INFO: renamed from: a */
    private Vector<b> f22295a = new Vector<>();

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.c$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo21101a(e eVar, int i10, Object obj);

        /* JADX INFO: renamed from: b */
        public final boolean m21102b(e eVar, int i10, Object obj) {
            boolean zMo21101a = mo21101a(eVar, i10, obj);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGStateMsgDispatcher", "executeInner,stateType:" + i10 + ",careState:" + obj + ",ret:" + zMo21101a + ",observer:" + eVar);
            }
            return zMo21101a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.c$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public static final C4667c f22305a = new C4667c();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.c$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        c mo21114a();
    }

    /* JADX INFO: renamed from: a */
    public void m21099a(Object obj, int i10) {
        Object[] array;
        a aVarM21107a;
        synchronized (this) {
            array = this.f22295a.toArray();
        }
        for (int length = array.length - 1; length >= 0; length--) {
            b bVar = (b) array[length];
            if (bVar != null && bVar.m21105a() != null) {
                c cVarM21106b = bVar.m21106b();
                if (cVarM21106b == null) {
                    cVarM21106b = bVar.m21105a().mo21114a();
                }
                if (cVarM21106b != null && (aVarM21107a = cVarM21106b.m21107a(i10, obj)) != null) {
                    aVarM21107a.m21102b(cVarM21106b.m21111a(), i10, obj);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m21100b(e eVar) {
        if (eVar != null) {
            Vector<b> vector = this.f22295a;
            if (vector != null && vector.size() > 0) {
                this.f22295a.removeElement(eVar);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.c$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        private e f22298a;

        /* JADX INFO: renamed from: b */
        private HashMap<String, a> f22299b = new HashMap<>();

        /* JADX INFO: renamed from: c */
        private HashMap<Integer, a> f22300c = new HashMap<>();

        /* JADX INFO: renamed from: d */
        private HashMap<Integer, a> f22301d = new HashMap<>();

        /* JADX INFO: renamed from: e */
        private HashMap<Integer, a> f22302e = new HashMap<>();

        /* JADX INFO: renamed from: f */
        private HashMap<Integer, a> f22303f = new HashMap<>();

        /* JADX INFO: renamed from: g */
        private HashMap<Integer, a> f22304g = new HashMap<>();

        public c(e eVar) {
            this.f22298a = eVar;
        }

        /* JADX INFO: renamed from: a */
        public a m21107a(int i10, Object obj) {
            switch (i10) {
                case 11:
                    return this.f22299b.get(obj);
                case 12:
                    return this.f22300c.get(obj);
                case 13:
                    return this.f22301d.get(obj);
                case 14:
                    return this.f22302e.get(obj);
                case 15:
                    return this.f22303f.get(obj);
                case 16:
                    return this.f22304g.get(obj);
                default:
                    return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public c m21112b(int i10, a aVar) {
            this.f22304g.put(Integer.valueOf(i10), aVar);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public c m21113b(Integer num, a aVar) {
            this.f22302e.put(num, aVar);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public e m21111a() {
            return this.f22298a;
        }

        /* JADX INFO: renamed from: a */
        public c m21110a(String str, a aVar) {
            this.f22299b.put(str, aVar);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public c m21109a(Integer num, a aVar) {
            this.f22301d.put(num, aVar);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public c m21108a(int i10, a aVar) {
            this.f22303f.put(Integer.valueOf(i10), aVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private e f22296a;

        /* JADX INFO: renamed from: b */
        private c f22297b;

        public b(e eVar) {
            this.f22296a = eVar;
            this.f22297b = eVar.mo21114a();
        }

        /* JADX INFO: renamed from: a */
        private static boolean m21104a(Object obj, Object obj2) {
            if (obj != obj2) {
                return obj != null && obj.equals(obj2);
            }
            return true;
        }

        /* JADX INFO: renamed from: b */
        public c m21106b() {
            return this.f22297b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            return m21104a(this.f22296a, ((b) obj).f22296a);
        }

        public int hashCode() {
            return m21103a(this.f22296a);
        }

        /* JADX INFO: renamed from: a */
        private static int m21103a(Object... objArr) {
            return Arrays.hashCode(objArr);
        }

        /* JADX INFO: renamed from: a */
        public e m21105a() {
            return this.f22296a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C4667c m21096b() {
        return d.f22305a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m21098a(e eVar) {
        try {
            if (eVar == null) {
                if (EnumC7268i.VDR.m38114b()) {
                    throw new NullPointerException("RGStateMsgDispatcher-addObserver-");
                }
            } else {
                b bVar = new b(eVar);
                if (!this.f22295a.contains(bVar)) {
                    this.f22295a.addElement(bVar);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m21097a() {
        this.f22295a.removeAllElements();
    }
}
