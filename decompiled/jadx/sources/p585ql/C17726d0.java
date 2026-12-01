package p585ql;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.room.AbstractC1189c0;
import androidx.room.C1226v;
import com.umeng.analytics.pro.C11869f;
import com.zijun.zrun.core.p265db.ZRoomDB;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p462ll.C15753a;
import p462ll.C15756b;
import p462ll.C15759c;
import p462ll.C15762d;
import p462ll.C15765e;
import p462ll.C15768f;
import p467lq.C15836a;
import p474m5.InterfaceC15907c;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: ql.d0 */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"StaticFieldLeak"})
public final class C17726d0 {

    /* JADX INFO: renamed from: c */
    public static Context f90533c;

    /* JADX INFO: renamed from: a */
    public static final C17726d0 f90531a = new C17726d0();

    /* JADX INFO: renamed from: b */
    public static final String f90532b = "zrun_room";

    /* JADX INFO: renamed from: d */
    public static final InterfaceC20227i f90534d = C20228j.m95603a(new InterfaceC16556a() { // from class: ql.c0
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C17726d0.m86441a();
        }
    });

    /* JADX INFO: renamed from: ql.d0$a */
    public static final class a extends AbstractC1189c0.b {

        /* JADX INFO: renamed from: a */
        public static final a f90535a = new a();

        @Override // androidx.room.AbstractC1189c0.b
        /* JADX INFO: renamed from: b */
        public void mo6459b(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.getClass();
            super.mo6459b(interfaceC15907c);
            C15836a.f84054a.mo80953a("第一次创建数据库 db version：" + interfaceC15907c.getVersion(), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static ZRoomDB m86441a() {
        Context context = f90533c;
        if (context == null) {
            C15526s.m79949m(C11869f.f67397X);
            context = null;
        }
        return (ZRoomDB) C1226v.m6615a(context, ZRoomDB.class, f90532b).m6453c().m6451a(a.f90535a).m6452b(new C15756b(), new C15753a(), new C15759c(), new C15762d(), new C15765e(), new C15768f()).m6454d();
    }

    /* JADX INFO: renamed from: b */
    public final ZRoomDB m86442b() {
        return (ZRoomDB) f90534d.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m86443c(Context context) {
        context.getClass();
        f90533c = context;
    }
}
