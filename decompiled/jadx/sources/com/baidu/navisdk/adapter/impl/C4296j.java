package com.baidu.navisdk.adapter.impl;

import android.content.Context;
import android.os.Bundle;
import com.baidu.navcore.C4235a;
import com.baidu.navcore.http.C4238b;
import com.baidu.navcore.http.C4244e;
import com.baidu.navcore.http.C4245f;
import com.baidu.navcore.p121ui.FragmentC4258a;
import com.baidu.navcore.p121ui.FragmentC4259b;
import com.baidu.navcore.p121ui.FragmentC4260c;
import com.baidu.navisdk.C4363b;
import com.baidu.navisdk.C4661e;
import com.baidu.navisdk.C4664f;
import com.baidu.navisdk.adapter.impl.base.mapsensor.C4287b;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4676b;
import com.baidu.navisdk.framework.interfaces.InterfaceC4738t;
import com.baidu.navisdk.framework.interfaces.opendatasturct.C4710a;
import com.baidu.navisdk.framework.interfaces.opendatasturct.C4711b;
import com.baidu.navisdk.module.init.C5099b;
import com.baidu.navisdk.module.init.C5100c;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.hjq.permissions.Permission;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.j */
/* JADX INFO: loaded from: classes2.dex */
public class C4296j {

    /* JADX INFO: renamed from: a */
    private static C4296j f21171a;

    /* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.j$a */
    public class a implements C4666b.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f21172a;

        public a(C4296j c4296j, Context context) {
            this.f21172a = context;
        }

        @Override // com.baidu.navisdk.framework.C4666b.a
        /* JADX INFO: renamed from: a */
        public Bundle mo19037a(int i10, int i11, Object obj, Object... objArr) {
            if (67 == i10 && 14 == i11) {
                C6851a.m35113X1().m35229a(new FragmentC4260c());
                return null;
            }
            if (19 == i10) {
                C4664f.m20956a().onFloatViewClicked();
                return null;
            }
            if (92 == i10) {
                float fM18880a = C4287b.m18873c().m18880a();
                Bundle bundle = new Bundle();
                bundle.putFloat("map_sensor_angle", fM18880a);
                return bundle;
            }
            if (124 == i10) {
                FragmentC4259b fragmentC4259b = new FragmentC4259b();
                fragmentC4259b.setArguments((Bundle) obj);
                C6851a.m35113X1().m35229a(fragmentC4259b);
                return null;
            }
            if (125 != i10) {
                if (113 == i10) {
                    return new Bundle();
                }
                return null;
            }
            FragmentC4258a fragmentC4258a = new FragmentC4258a();
            fragmentC4258a.setArguments((Bundle) obj);
            C6851a.m35113X1().m35229a(fragmentC4258a);
            return null;
        }

        @Override // com.baidu.navisdk.framework.C4666b.a
        /* JADX INFO: renamed from: b */
        public Object mo19038b(int i10, int i11, Object obj, Object... objArr) {
            if (i10 == 142) {
                return new C4661e(C4363b.m19402i().m19414d());
            }
            return null;
        }

        @Override // com.baidu.navisdk.framework.C4666b.a
        /* JADX INFO: renamed from: c */
        public boolean mo19039c(int i10, int i11, Object obj, Object... objArr) {
            InterfaceC4738t interfaceC4738tM21162l;
            if (i10 == 68) {
                return BaiduNaviManager.m18841d().m18845a((String) obj);
            }
            if (i10 != 93) {
                if (i10 == 98) {
                    if (!(obj instanceof JSONObject)) {
                        return false;
                    }
                    C4293g.m19013a().m19018a((JSONObject) obj);
                    return true;
                }
                if (i10 == 2021) {
                    try {
                        return this.f21172a.checkSelfPermission(Permission.ACCESS_FINE_LOCATION) == 0;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        return true;
                    }
                }
                if (i10 == 73) {
                    InterfaceC4738t interfaceC4738tM21162l2 = C4678c.m21147p().m21162l();
                    if (interfaceC4738tM21162l2 != null && interfaceC4738tM21162l2.mo18826f0()) {
                        return interfaceC4738tM21162l2.mo18825d((ArrayList) obj);
                    }
                } else if (i10 == 74 && (interfaceC4738tM21162l = C4678c.m21147p().m21162l()) != null && interfaceC4738tM21162l.mo18826f0()) {
                    return interfaceC4738tM21162l.mo18828o();
                }
            } else if (obj instanceof C4711b) {
                C4293g.m19013a().m19017a((C4711b) obj);
            } else if (obj instanceof C4710a) {
                C4293g.m19013a().m19016a((C4710a) obj);
            }
            return false;
        }
    }

    private C4296j() {
    }

    /* JADX INFO: renamed from: a */
    public void m19036a(Context context, String str, String str2, String str3, InterfaceC4676b interfaceC4676b) {
        C5099b.m23434g().m23439a(context, new C5100c.a().m23455a(str).m23457b(str2).m23458c(str3).m23459d(C4235a.m18680d().m18683c()).m23454a(new C4244e()).m23453a(new C4245f()).m23452a(new C4238b()).m23451a(interfaceC4676b).m23450a(new a(this, context)).m23456a());
    }

    /* JADX INFO: renamed from: a */
    public static C4296j m19035a() {
        if (f21171a == null) {
            f21171a = new C4296j();
        }
        return f21171a;
    }
}
