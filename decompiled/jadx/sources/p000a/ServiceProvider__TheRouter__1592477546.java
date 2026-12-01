package p000a;

import android.content.Context;
import androidx.annotation.Keep;
import dm.C13168b;
import dm.C13171e;
import kotlin.jvm.internal.C15509j;
import p610rk.InterfaceC18152a;
import p610rk.InterfaceC18153b;
import p610rk.InterfaceC18156e;
import p662uj.InterfaceC19089c;
import pl.C17473b;
import sj.C18498b;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class ServiceProvider__TheRouter__1592477546 implements InterfaceC19089c {
    public static final C0002a Companion = new C0002a(null);
    public static final String FLOW_TASK_JSON = "{}";
    public static final String TAG = "Created by kymjs, and KSP Version is 1.3.1.";
    public static final String THEROUTER_APT_VERSION = "1.3.1";

    public static final void addFlowTask(Context context, C18498b c18498b) {
        Companion.m2a(context, c18498b);
    }

    @Override // p662uj.InterfaceC19089c
    public void initFlowTask(Context context, C18498b c18498b) {
        context.getClass();
        c18498b.getClass();
        Companion.m2a(context, c18498b);
    }

    @Override // p662uj.InterfaceC19089c
    public <T> T interception(Class<T> cls, Object... objArr) {
        objArr.getClass();
        if (InterfaceC18153b.class.equals(cls) && objArr.length == 0) {
            return (T) new C17473b();
        }
        if (InterfaceC18152a.class.equals(cls) && objArr.length == 0) {
            return (T) new C13168b();
        }
        if (InterfaceC18156e.class.equals(cls) && objArr.length == 0) {
            return (T) new C13171e();
        }
        return null;
    }

    /* JADX INFO: renamed from: a.ServiceProvider__TheRouter__1592477546$a */
    public static final class C0002a {
        public /* synthetic */ C0002a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m2a(Context context, C18498b c18498b) {
            context.getClass();
            c18498b.getClass();
        }

        public C0002a() {
        }
    }
}
