package com.baidu.navisdk.pronavi.logic.roadname;

import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.C5452h;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.Comparator;
import java.util.Iterator;
import java.util.PriorityQueue;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.roadname.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5791a {

    /* JADX INFO: renamed from: a */
    private Comparator<b> f27785a = new Comparator() { // from class: com.baidu.navisdk.pronavi.logic.roadname.b
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C5791a.m28266a((C5791a.b) obj, (C5791a.b) obj2);
        }
    };

    /* JADX INFO: renamed from: b */
    private final PriorityQueue<b> f27786b = new PriorityQueue<>(8, this.f27785a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f27787c = C20228j.m95603a(c.f27794a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.roadname.a$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4749c<b>> {

        /* JADX INFO: renamed from: a */
        public static final c f27794a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<b> invoke() {
            return new C4749c<>();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: b */
    private final int m28268b(int i10) {
        if (i10 == 2) {
            return 4;
        }
        if (i10 == 3) {
            return 5;
        }
        if (i10 != 4) {
            return i10 != 5 ? 1 : 2;
        }
        return 3;
    }

    /* JADX INFO: renamed from: d */
    private final C4749c<b> m28270d() {
        return (C4749c) this.f27787c.getValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m28274a(String str) {
        Object next;
        str.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurRoadName", "updateRoadName: " + str);
        }
        Iterator<T> it = this.f27786b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((b) next).m28285e() != 1);
        b bVar = (b) next;
        if (bVar == null) {
            bVar = new b(1, 1);
            this.f27786b.add(bVar);
        }
        bVar.m28281a(true);
        bVar.m28280a(str);
        if (this.f27786b.size() > 1) {
            Iterator<b> it2 = this.f27786b.iterator();
            it2.getClass();
            while (it2.hasNext()) {
                b next2 = it2.next();
                if (next2.m28286f() && next2.m28285e() != 5) {
                    next2.m28280a(str);
                }
            }
        }
        m28270d().setValue(this.f27786b.peek());
    }

    /* JADX INFO: renamed from: c */
    public final void m28276c() {
        m28270d().setValue(this.f27786b.peek());
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.roadname.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final int f27788a;

        /* JADX INFO: renamed from: b */
        private final int f27789b;

        /* JADX INFO: renamed from: c */
        private String f27790c;

        /* JADX INFO: renamed from: d */
        private C5452h f27791d;

        /* JADX INFO: renamed from: e */
        private boolean f27792e;

        /* JADX INFO: renamed from: f */
        private Object f27793f;

        public b(int i10, int i11) {
            this.f27788a = i10;
            this.f27789b = i11;
        }

        /* JADX INFO: renamed from: a */
        public final void m28280a(String str) {
            this.f27790c = str;
        }

        /* JADX INFO: renamed from: b */
        public final int m28282b() {
            return this.f27788a;
        }

        /* JADX INFO: renamed from: c */
        public final String m28283c() {
            return this.f27790c;
        }

        /* JADX INFO: renamed from: d */
        public final C5452h m28284d() {
            return this.f27791d;
        }

        /* JADX INFO: renamed from: e */
        public final int m28285e() {
            return this.f27789b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f27788a == bVar.f27788a && this.f27789b == bVar.f27789b;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m28286f() {
            return this.f27792e;
        }

        public int hashCode() {
            return (Integer.hashCode(this.f27788a) * 31) + Integer.hashCode(this.f27789b);
        }

        public String toString() {
            return "RGCurRoadNameShowData(priority=" + this.f27788a + ", type=" + this.f27789b + ')';
        }

        /* JADX INFO: renamed from: a */
        public final void m28278a(C5452h c5452h) {
            this.f27791d = c5452h;
        }

        /* JADX INFO: renamed from: a */
        public final void m28281a(boolean z10) {
            this.f27792e = z10;
        }

        /* JADX INFO: renamed from: a */
        public final Object m28277a() {
            return this.f27793f;
        }

        /* JADX INFO: renamed from: a */
        public final void m28279a(Object obj) {
            this.f27793f = obj;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.roadname.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final C4749c<b> m28275b() {
        return m28270d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final int m28266a(b bVar, b bVar2) {
        return (bVar2 != null ? bVar2.m28282b() : Integer.MIN_VALUE) - (bVar != null ? bVar.m28282b() : Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m28267a(C5791a c5791a, int i10, String str, C5452h c5452h, boolean z10, Object obj, int i11, Object obj2) {
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i11 & 16) != 0) {
            obj = null;
        }
        c5791a.m28273a(i10, str, c5452h, z11, obj);
    }

    /* JADX INFO: renamed from: a */
    public final void m28273a(int i10, String str, C5452h c5452h, boolean z10, Object obj) {
        b bVar;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurRoadName", "onShow: " + i10 + ", " + str + ", " + c5452h);
        }
        Iterator<b> it = this.f27786b.iterator();
        it.getClass();
        do {
            if (!it.hasNext()) {
                bVar = null;
                break;
            }
            bVar = it.next();
        } while (bVar.m28285e() != i10);
        if (bVar == null) {
            bVar = new b(m28268b(i10), i10);
            this.f27786b.add(bVar);
        }
        bVar.m28281a(z10);
        bVar.m28280a(str);
        bVar.m28278a(c5452h != null ? C5452h.m26344a(c5452h, null, 0L, 0, 7, null) : null);
        bVar.m28279a(obj);
        m28270d().setValue(this.f27786b.peek());
    }

    /* JADX INFO: renamed from: a */
    public final void m28272a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGCurRoadName", "onHide: " + i10);
        }
        Iterator<b> it = this.f27786b.iterator();
        it.getClass();
        int i11 = -1;
        while (it.hasNext()) {
            i11++;
            b next = it.next();
            if (next.m28285e() == i10) {
                this.f27786b.remove(next);
                break;
            }
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGCurRoadName", "onHide remove index: " + i11);
        }
        if (i11 == 0) {
            m28270d().setValue(this.f27786b.peek());
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m28271a() {
        Object next;
        String strM28283c;
        Iterator<T> it = this.f27786b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((b) next).m28285e() != 1);
        b bVar = (b) next;
        if (bVar != null && (strM28283c = bVar.m28283c()) != null) {
            return strM28283c;
        }
        String strM37807g = C7080b.m37807g(C4662R.string.nsdk_string_rg_sg_cur_road_word);
        strM37807g.getClass();
        return strM37807g;
    }
}
