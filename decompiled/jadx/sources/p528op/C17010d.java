package p528op;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import p687vo.C19604b0;
import p739xn.C20233o;
import p739xn.C20234p;

/* JADX INFO: renamed from: op.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C17010d {

    /* JADX INFO: renamed from: a */
    public static final int f87588a;

    static {
        Object objM95611b;
        try {
            C20233o.a aVar = C20233o.f100018b;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            objM95611b = C20233o.m95611b(property != null ? C19604b0.m93802v(property) : null);
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        Integer num = (Integer) (C20233o.m95616g(objM95611b) ? null : objM95611b);
        f87588a = num != null ? num.intValue() : BmLocated.ALIGN_BOTTOM;
    }
}
