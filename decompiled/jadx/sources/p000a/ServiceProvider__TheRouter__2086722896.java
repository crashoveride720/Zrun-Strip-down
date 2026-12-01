package p000a;

import android.content.Context;
import androidx.annotation.Keep;
import com.zijun.baidu.location.BaiduLocationProvider;
import kotlin.jvm.internal.C15509j;
import p610rk.InterfaceC18153b;
import p662uj.InterfaceC19089c;
import sj.C18498b;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class ServiceProvider__TheRouter__2086722896 implements InterfaceC19089c {
    public static final C0003a Companion = new C0003a(null);
    public static final String FLOW_TASK_JSON = "{}";
    public static final String TAG = "Created by kymjs, and KSP Version is 1.3.1.";
    public static final String THEROUTER_APT_VERSION = "1.3.1";

    public static final void addFlowTask(Context context, C18498b c18498b) {
        Companion.m3a(context, c18498b);
    }

    @Override // p662uj.InterfaceC19089c
    public void initFlowTask(Context context, C18498b c18498b) {
        context.getClass();
        c18498b.getClass();
        Companion.m3a(context, c18498b);
    }

    @Override // p662uj.InterfaceC19089c
    public <T> T interception(Class<T> cls, Object... objArr) {
        objArr.getClass();
        if (InterfaceC18153b.class.equals(cls) && objArr.length == 0) {
            return (T) new BaiduLocationProvider();
        }
        return null;
    }

    /* JADX INFO: renamed from: a.ServiceProvider__TheRouter__2086722896$a */
    public static final class C0003a {
        public /* synthetic */ C0003a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m3a(Context context, C18498b c18498b) {
            context.getClass();
            c18498b.getClass();
        }

        public C0003a() {
        }
    }
}
