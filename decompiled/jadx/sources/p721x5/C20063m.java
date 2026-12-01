package p721x5;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import p667up.C19142a;
import p695w5.AbstractC19664e;
import p695w5.C19663d;

/* JADX INFO: renamed from: x5.m */
/* JADX INFO: loaded from: classes.dex */
public class C20063m implements WebMessageBoundaryInterface {

    /* JADX INFO: renamed from: a */
    public static final String[] f99556a = {"WEB_MESSAGE_ARRAY_BUFFER"};

    /* JADX INFO: renamed from: a */
    public static AbstractC19664e[] m95170a(InvocationHandler[] invocationHandlerArr) {
        AbstractC19664e[] abstractC19664eArr = new AbstractC19664e[invocationHandlerArr.length];
        for (int i10 = 0; i10 < invocationHandlerArr.length; i10++) {
            abstractC19664eArr[i10] = new C20065o(invocationHandlerArr[i10]);
        }
        return abstractC19664eArr;
    }

    /* JADX INFO: renamed from: b */
    public static C19663d m95171b(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        AbstractC19664e[] abstractC19664eArrM95170a = m95170a(webMessageBoundaryInterface.getPorts());
        if (!C20066p.f99561C.mo95162c()) {
            return new C19663d(webMessageBoundaryInterface.getData(), abstractC19664eArrM95170a);
        }
        WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) C19142a.m92620a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
        int type = webMessagePayloadBoundaryInterface.getType();
        if (type == 0) {
            return new C19663d(webMessagePayloadBoundaryInterface.getAsString(), abstractC19664eArrM95170a);
        }
        if (type != 1) {
            return null;
        }
        return new C19663d(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), abstractC19664eArrM95170a);
    }
}
