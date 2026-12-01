package p721x5;

import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import p667up.C19142a;
import p695w5.AbstractC19660a;

/* JADX INFO: renamed from: x5.h */
/* JADX INFO: loaded from: classes.dex */
public class C20058h extends AbstractC19660a {

    /* JADX INFO: renamed from: a */
    public final JsReplyProxyBoundaryInterface f99548a;

    public C20058h(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
        this.f99548a = jsReplyProxyBoundaryInterface;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m95167a(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
        return new C20058h(jsReplyProxyBoundaryInterface);
    }

    /* JADX INFO: renamed from: b */
    public static C20058h m95168b(InvocationHandler invocationHandler) {
        final JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) C19142a.m92620a(JsReplyProxyBoundaryInterface.class, invocationHandler);
        return (C20058h) jsReplyProxyBoundaryInterface.getOrCreatePeer(new Callable() { // from class: x5.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C20058h.m95167a(jsReplyProxyBoundaryInterface);
            }
        });
    }
}
