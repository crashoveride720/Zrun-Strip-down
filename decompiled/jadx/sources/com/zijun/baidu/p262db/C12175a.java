package com.zijun.baidu.p262db;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1192e;
import androidx.room.AbstractC1196g;
import androidx.room.C1200i;
import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.baidu.p262db.C12175a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import mk.C16013g;
import mk.InterfaceC16008b;
import no.InterfaceC16567l;
import p406j5.C14758b;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.zijun.baidu.db.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12175a implements InterfaceC16008b {

    /* JADX INFO: renamed from: c */
    public static final c f69399c = new c(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f69400a;

    /* JADX INFO: renamed from: b */
    public final C1200i<C16013g> f69401b;

    /* JADX INFO: renamed from: com.zijun.baidu.db.a$a */
    public static final class a extends AbstractC1196g<C16013g> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT INTO `navigation_history` (`id`,`name`,`address`,`latitude`,`longitude`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16013g c16013g) {
            interfaceC15635d.getClass();
            c16013g.getClass();
            interfaceC15635d.mo73567i(1, c16013g.m81678d());
            interfaceC15635d.mo73563G(2, c16013g.m81681g());
            interfaceC15635d.mo73563G(3, c16013g.m81677c());
            interfaceC15635d.mo73566b(4, c16013g.m81679e());
            interfaceC15635d.mo73566b(5, c16013g.m81680f());
            interfaceC15635d.mo73567i(6, c16013g.m81682h());
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.db.a$b */
    public static final class b extends AbstractC1192e<C16013g> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "UPDATE `navigation_history` SET `id` = ?,`name` = ?,`address` = ?,`latitude` = ?,`longitude` = ?,`timestamp` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16013g c16013g) {
            interfaceC15635d.getClass();
            c16013g.getClass();
            interfaceC15635d.mo73567i(1, c16013g.m81678d());
            interfaceC15635d.mo73563G(2, c16013g.m81681g());
            interfaceC15635d.mo73563G(3, c16013g.m81677c());
            interfaceC15635d.mo73566b(4, c16013g.m81679e());
            interfaceC15635d.mo73566b(5, c16013g.m81680f());
            interfaceC15635d.mo73567i(6, c16013g.m81682h());
            interfaceC15635d.mo73567i(7, c16013g.m81678d());
        }
    }

    public C12175a(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f69400a = abstractC1189c0;
        this.f69401b = new C1200i<>(new a(), new b());
    }

    /* JADX INFO: renamed from: e */
    public static C16013g m66764e(String str, String str2, double d10, double d11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73566b(2, d10);
            interfaceC15635dMo73562t1.mo73566b(3, d11);
            return interfaceC15635dMo73562t1.mo73568r1() ? new C16013g(interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "id")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "name")), interfaceC15635dMo73562t1.mo73565a1(C14767k.m76545c(interfaceC15635dMo73562t1, "address")), interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "latitude")), interfaceC15635dMo73562t1.getDouble(C14767k.m76545c(interfaceC15635dMo73562t1, "longitude")), interfaceC15635dMo73562t1.getLong(C14767k.m76545c(interfaceC15635dMo73562t1, "timestamp"))) : null;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: f */
    public static C20221e0 m66765f(C12175a c12175a, C16013g c16013g, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c12175a.f69401b.m6507b(interfaceC15633b, c16013g);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: g */
    public static C20221e0 m66766g(String str, int i10, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73567i(1, i10);
            interfaceC15635dMo73562t1.mo73568r1();
            return C20221e0.f100007a;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: h */
    public static List m66767h(String str, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "name");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, "address");
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "latitude");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "longitude");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "timestamp");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                arrayList.add(new C16013g(interfaceC15635dMo73562t1.getLong(iM76545c), interfaceC15635dMo73562t1.mo73565a1(iM76545c2), interfaceC15635dMo73562t1.mo73565a1(iM76545c3), interfaceC15635dMo73562t1.getDouble(iM76545c4), interfaceC15635dMo73562t1.getDouble(iM76545c5), interfaceC15635dMo73562t1.getLong(iM76545c6)));
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    @Override // mk.InterfaceC16008b
    /* JADX INFO: renamed from: a */
    public Object mo66768a(final int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        final String str = "\n        DELETE FROM navigation_history\n        WHERE id NOT IN (\n            SELECT id FROM navigation_history ORDER BY timestamp DESC LIMIT ?\n        )\n        ";
        Object objM76510f = C14758b.m76510f(this.f69400a, false, true, new InterfaceC16567l() { // from class: mk.d
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C12175a.m66766g(str, i10, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // mk.InterfaceC16008b
    /* JADX INFO: renamed from: b */
    public Object mo66769b(InterfaceC2014e<? super List<C16013g>> interfaceC2014e) {
        final String str = "SELECT * FROM navigation_history ORDER BY timestamp DESC LIMIT 5";
        return C14758b.m76510f(this.f69400a, true, false, new InterfaceC16567l() { // from class: mk.c
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C12175a.m66767h(str, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // mk.InterfaceC16008b
    /* JADX INFO: renamed from: c */
    public Object mo66770c(final String str, final double d10, final double d11, InterfaceC2014e<? super C16013g> interfaceC2014e) {
        final String str2 = "\n        SELECT * FROM navigation_history\n        WHERE name = ?\n        AND ABS(latitude - ?) < 0.0001\n        AND ABS(longitude - ?) < 0.0001\n        LIMIT 1\n        ";
        return C14758b.m76510f(this.f69400a, true, false, new InterfaceC16567l() { // from class: mk.f
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C12175a.m66764e(str2, str, d10, d11, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // mk.InterfaceC16008b
    /* JADX INFO: renamed from: d */
    public Object mo66771d(final C16013g c16013g, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f69400a, false, true, new InterfaceC16567l() { // from class: mk.e
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C12175a.m66765f(this.f84746a, c16013g, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: com.zijun.baidu.db.a$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m66774a() {
            return C20803r.m97725l();
        }

        public c() {
        }
    }
}
