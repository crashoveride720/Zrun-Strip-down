package com.zijun.zrun.p266ui.device.music;

import ao.C1301a;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import nl.C16520s;
import p765yn.C20771a0;

/* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C12589b {

    /* JADX INFO: renamed from: g */
    public static final a f71089g = new a(null);

    /* JADX INFO: renamed from: a */
    public final String f71090a;

    /* JADX INFO: renamed from: b */
    public final boolean f71091b;

    /* JADX INFO: renamed from: c */
    public final boolean f71092c;

    /* JADX INFO: renamed from: d */
    public final C16520s f71093d;

    /* JADX INFO: renamed from: e */
    public final C16520s f71094e;

    /* JADX INFO: renamed from: f */
    public final boolean f71095f;

    public C12589b(String str, boolean z10, boolean z11, C16520s c16520s, C16520s c16520s2, boolean z12) {
        str.getClass();
        this.f71090a = str;
        this.f71091b = z10;
        this.f71092c = z11;
        this.f71093d = c16520s;
        this.f71094e = c16520s2;
        this.f71095f = z12;
    }

    /* JADX INFO: renamed from: a */
    public final C16520s m68208a() {
        return this.f71094e;
    }

    /* JADX INFO: renamed from: b */
    public final String m68209b() {
        boolean z10 = this.f71091b;
        if (z10 && this.f71092c) {
            return "删除";
        }
        if (!z10 || this.f71092c) {
            return (z10 || !this.f71092c) ? "" : "删除";
        }
        return "上传";
    }

    /* JADX INFO: renamed from: c */
    public final boolean m68210c() {
        return this.f71092c;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m68211d() {
        return this.f71091b;
    }

    /* JADX INFO: renamed from: e */
    public final C16520s m68212e() {
        return this.f71093d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12589b)) {
            return false;
        }
        C12589b c12589b = (C12589b) obj;
        return C15526s.m79938b(this.f71090a, c12589b.f71090a) && this.f71091b == c12589b.f71091b && this.f71092c == c12589b.f71092c && C15526s.m79938b(this.f71093d, c12589b.f71093d) && C15526s.m79938b(this.f71094e, c12589b.f71094e) && this.f71095f == c12589b.f71095f;
    }

    /* JADX INFO: renamed from: f */
    public final String m68213f() {
        return this.f71090a;
    }

    /* JADX INFO: renamed from: g */
    public final String m68214g() {
        boolean z10 = this.f71091b;
        if (z10 && this.f71092c) {
            return "📱📁";
        }
        if (z10) {
            return "📱";
        }
        return this.f71092c ? "📁" : "";
    }

    public int hashCode() {
        int iHashCode = ((((this.f71090a.hashCode() * 31) + Boolean.hashCode(this.f71091b)) * 31) + Boolean.hashCode(this.f71092c)) * 31;
        C16520s c16520s = this.f71093d;
        int iHashCode2 = (iHashCode + (c16520s == null ? 0 : c16520s.hashCode())) * 31;
        C16520s c16520s2 = this.f71094e;
        return ((iHashCode2 + (c16520s2 != null ? c16520s2.hashCode() : 0)) * 31) + Boolean.hashCode(this.f71095f);
    }

    public String toString() {
        return "MusicDisplayItem(songTitle=" + this.f71090a + ", hasLocal=" + this.f71091b + ", hasDevice=" + this.f71092c + ", localEntity=" + this.f71093d + ", deviceEntity=" + this.f71094e + ", isUploaded=" + this.f71095f + ")";
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.b$a */
    public static final class a {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.b$a$a, reason: collision with other inner class name */
        public static final class C21636a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                long jM83063e;
                C12589b c12589b = (C12589b) t11;
                C16520s c16520sM68212e = c12589b.m68212e();
                long jM83063e2 = 0;
                if (c16520sM68212e != null) {
                    jM83063e = c16520sM68212e.m83063e();
                } else {
                    C16520s c16520sM68208a = c12589b.m68208a();
                    jM83063e = c16520sM68208a != null ? c16520sM68208a.m83063e() : 0L;
                }
                Long lValueOf = Long.valueOf(jM83063e);
                C12589b c12589b2 = (C12589b) t10;
                C16520s c16520sM68212e2 = c12589b2.m68212e();
                if (c16520sM68212e2 != null) {
                    jM83063e2 = c16520sM68212e2.m83063e();
                } else {
                    C16520s c16520sM68208a2 = c12589b2.m68208a();
                    if (c16520sM68208a2 != null) {
                        jM83063e2 = c16520sM68208a2.m83063e();
                    }
                }
                return C1301a.m6936a(lValueOf, Long.valueOf(jM83063e2));
            }
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<C12589b> m68215a(List<C16520s> list) {
            Object obj;
            Object next;
            list.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : list) {
                String strM83061c = ((C16520s) obj2).m83061c();
                Object arrayList = linkedHashMap.get(strM83061c);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(strM83061c, arrayList);
                }
                ((List) arrayList).add(obj2);
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                List list2 = (List) entry.getValue();
                Iterator it = list2.iterator();
                do {
                    obj = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((C16520s) next).m83062d() != 0);
                C16520s c16520s = (C16520s) next;
                for (Object obj3 : list2) {
                    if (((C16520s) obj3).m83062d() == 1) {
                        obj = obj3;
                        break;
                    }
                }
                C16520s c16520s2 = (C16520s) obj;
                boolean zM83064f = false;
                boolean z10 = c16520s != null;
                boolean z11 = c16520s2 != null;
                if (c16520s != null) {
                    zM83064f = c16520s.m83064f();
                }
                arrayList2.add(new C12589b(str, z10, z11, c16520s, c16520s2, zM83064f));
            }
            return C20771a0.m97555u0(arrayList2, new C21636a());
        }

        public a() {
        }
    }
}
