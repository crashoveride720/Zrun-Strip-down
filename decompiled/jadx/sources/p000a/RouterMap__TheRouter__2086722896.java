package p000a;

import androidx.annotation.Keep;
import com.therouter.router.RouteItem;
import kotlin.jvm.internal.C15509j;
import p683vj.C19538l;
import p683vj.InterfaceC19530d;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class RouterMap__TheRouter__2086722896 implements InterfaceC19530d {
    public static final int COUNT = 1;
    public static final C0001a Companion = new C0001a(null);
    public static final String ROUTERMAP0 = "[{\"path\":\"/baidu/NavigationActivity\",\"className\":\"com.zijun.baidu.ui.navigation.NavigationActivity\",\"action\":\"\",\"description\":\"\",\"params\":{}}]";
    public static final String TAG = "Created by kymjs, and KSP Version is 1.3.1.";
    public static final String THEROUTER_APT_VERSION = "1.3.1";

    public static final void addRoute() {
        Companion.m1a();
    }

    @Override // p683vj.InterfaceC19530d
    public void init() {
        Companion.m1a();
    }

    /* JADX INFO: renamed from: a.RouterMap__TheRouter__2086722896$a */
    public static final class C0001a {
        public /* synthetic */ C0001a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m1a() {
            C19538l.m93766c(new RouteItem("/baidu/NavigationActivity", "com.zijun.baidu.ui.navigation.NavigationActivity", "", ""));
        }

        public C0001a() {
        }
    }
}
