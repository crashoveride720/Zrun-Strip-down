package com.efs.sdk.memleaksdk.monitor.internal;

import com.google.gson.C10591b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p666uo.C19138v;
import p666uo.InterfaceC19125i;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p687vo.C19633v;
import p765yn.C20771a0;
import p765yn.C20802q;
import p765yn.C20803r;
import p765yn.C20804s;
import p765yn.C20810y;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bg */
/* JADX INFO: loaded from: classes3.dex */
public final class C8382bg implements Serializable {

    /* JADX INFO: renamed from: d */
    public static final a f40766d = new a(0);
    private static final long serialVersionUID = -6315725584154386429L;

    /* JADX INFO: renamed from: a */
    public final b f40767a;

    /* JADX INFO: renamed from: b */
    public final List<C8386bk> f40768b;

    /* JADX INFO: renamed from: c */
    public final C8384bi f40769c;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bg$c */
    public static final class c extends AbstractC15528u implements InterfaceC16567l<C8386bk, CharSequence> {

        /* JADX INFO: renamed from: a */
        public static final c f40782a = new c();

        public c() {
            super(1);
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(C8386bk c8386bk) {
            c8386bk.getClass();
            return c8386bk.f40804a.f40787b + c8386bk.m44417c();
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bg$d */
    public static final class d extends AbstractC15528u implements InterfaceC16571p<Integer, C8386bk, Boolean> {
        public d() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m44408a(int i10, C8386bk c8386bk) {
            c8386bk.getClass();
            return C8382bg.this.m44401a(i10);
        }

        @Override // no.InterfaceC16571p
        public /* synthetic */ Boolean invoke(Integer num, C8386bk c8386bk) {
            return Boolean.valueOf(m44408a(num.intValue(), c8386bk));
        }
    }

    public C8382bg(b bVar, List<C8386bk> list, C8384bi c8384bi) {
        bVar.getClass();
        list.getClass();
        c8384bi.getClass();
        this.f40767a = bVar;
        this.f40768b = list;
        this.f40769c = c8384bi;
    }

    /* JADX INFO: renamed from: a */
    private final String m44399a(boolean z10) {
        String strM94005n = C19633v.m94005n("\n        ┬───\n        │ GC Root: " + this.f40767a.f40781j + "\n        │\n      ");
        int i10 = 0;
        for (Object obj : this.f40768b) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            C8386bk c8386bk = (C8386bk) obj;
            C8384bi c8384bi = c8386bk.f40804a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strM94005n + "\n");
            sb2.append(c8384bi.m44411a("├─ ", "│    ", z10, (i10 == 0 && this.f40767a == b.JAVA_FRAME) ? "thread" : c8384bi.m44413b()));
            strM94005n = sb2.toString() + f40766d.m44405a(this, c8386bk, i10, z10);
            i10 = i11;
        }
        return (strM94005n + "\n") + C8384bi.m44409a(this.f40769c, "╰→ ", "\u200b     ", z10, null, 8);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC19125i<C8386bk> m44402b() {
        return C19138v.m92608y(C20771a0.m97524P(this.f40768b), new d());
    }

    /* JADX INFO: renamed from: c */
    public final String m44403c() {
        return C8422ct.m44533a(C19138v.m92597E(m44402b(), "", null, null, 0, null, c.f40782a, 30, null));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8382bg)) {
            return false;
        }
        C8382bg c8382bg = (C8382bg) obj;
        return C15526s.m79938b(this.f40767a, c8382bg.f40767a) && C15526s.m79938b(this.f40768b, c8382bg.f40768b) && C15526s.m79938b(this.f40769c, c8382bg.f40769c);
    }

    public int hashCode() {
        b bVar = this.f40767a;
        int iHashCode = (bVar != null ? bVar.hashCode() : 0) * 31;
        List<C8386bk> list = this.f40768b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        C8384bi c8384bi = this.f40769c;
        return iHashCode2 + (c8384bi != null ? c8384bi.hashCode() : 0);
    }

    public String toString() {
        return m44399a(true);
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bg$b */
    public enum b {
        JNI_GLOBAL("Global variable in native code"),
        JNI_LOCAL("Local variable in native code"),
        JAVA_FRAME("Java local variable"),
        NATIVE_STACK("Input or output parameters in native code"),
        STICKY_CLASS("System class"),
        THREAD_BLOCK("Thread block"),
        MONITOR_USED("Monitor (anything that called the wait() or notify() methods, or that is synchronized.)"),
        THREAD_OBJECT("Thread object"),
        JNI_MONITOR("Root JNI monitor");


        /* JADX INFO: renamed from: k */
        public static final a f40779k = new a(0);

        /* JADX INFO: renamed from: j */
        public final String f40781j;

        b(String str) {
            this.f40781j = str;
        }

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bg$b$a */
        public static final class a {
            private a() {
            }

            /* JADX INFO: renamed from: a */
            public final b m44406a(AbstractC8363ap abstractC8363ap) {
                abstractC8363ap.getClass();
                if (abstractC8363ap instanceof AbstractC8363ap.e) {
                    return b.JNI_GLOBAL;
                }
                if (abstractC8363ap instanceof AbstractC8363ap.f) {
                    return b.JNI_LOCAL;
                }
                if (abstractC8363ap instanceof AbstractC8363ap.d) {
                    return b.JAVA_FRAME;
                }
                if (abstractC8363ap instanceof AbstractC8363ap.i) {
                    return b.NATIVE_STACK;
                }
                if (abstractC8363ap instanceof AbstractC8363ap.k) {
                    return b.STICKY_CLASS;
                }
                if (abstractC8363ap instanceof AbstractC8363ap.l) {
                    return b.THREAD_BLOCK;
                }
                if (abstractC8363ap instanceof AbstractC8363ap.h) {
                    return b.MONITOR_USED;
                }
                if (abstractC8363ap instanceof AbstractC8363ap.m) {
                    return b.THREAD_OBJECT;
                }
                if (abstractC8363ap instanceof AbstractC8363ap.g) {
                    return b.JNI_MONITOR;
                }
                C10591b.m61653a("Unexpected gc root ", abstractC8363ap);
                return null;
            }

            public /* synthetic */ a(byte b10) {
                this();
            }
        }
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bg$a */
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public final String m44405a(C8382bg c8382bg, C8386bk c8386bk, int i10, boolean z10) {
            String str = "    ↓" + (c8386bk.f40805b == C8386bk.b.STATIC_FIELD ? " static" : "") + ' ' + c8386bk.m44415a() + '.' + c8386bk.m44416b();
            if (!z10 || !c8382bg.m44401a(i10)) {
                return "\n│".concat(str);
            }
            int iM93927r0 = C19614g0.m93927r0(str, '.', 0, false, 6, null) + 1;
            int length = str.length() - iM93927r0;
            return "\n│" + str + "\n│" + C19606c0.m93820M(" ", iM93927r0) + C19606c0.m93820M("~", length);
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m44401a(int i10) {
        int i11 = C8383bh.f40784a[this.f40768b.get(i10).f40804a.f40789d.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                return false;
            }
            if (i10 != C20803r.m97727n(this.f40768b) && this.f40768b.get(i10 + 1).f40804a.f40789d == C8384bi.b.NOT_LEAKING) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final Integer m44400a() {
        List listM97718e = C20802q.m97718e(this.f40769c);
        List<C8386bk> list = this.f40768b;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C8386bk) it.next()).f40804a);
        }
        List listM97548n0 = C20771a0.m97548n0(listM97718e, arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listM97548n0) {
            if (((C8384bi) obj).f40789d == C8384bi.b.LEAKING) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Integer num = ((C8384bi) it2.next()).f40791f;
            if (num != null) {
                arrayList3.add(num);
            }
        }
        return (Integer) C20810y.m97752M(arrayList3);
    }
}
