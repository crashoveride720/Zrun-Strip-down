package com.baidu.navisdk.p159ui.destrec;

import android.content.Context;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.destrec.n */
/* JADX INFO: loaded from: classes3.dex */
public final class C6702n {
    /* JADX WARN: Code duplicated, block: B:22:0x0089  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b7  */
    /* JADX INFO: renamed from: a */
    public static final InterfaceC6701m m33729a(Context context, String str, InterfaceC6638b interfaceC6638b, int i10, boolean z10) {
        context.getClass();
        interfaceC6638b.getClass();
        if (i10 != 101) {
            switch (i10) {
                case 1:
                case 2:
                case 3:
                    return new C6690b(str, interfaceC6638b, i10, z10, context, null, 0, 96, null);
                case 4:
                    return new C6691c(str, interfaceC6638b, z10, context, null, 0, 48, null);
                case 5:
                case 6:
                case 7:
                    return new C6695g(str, interfaceC6638b, i10, z10, context, null, 0, 96, null);
                case 8:
                case 9:
                case 10:
                case 13:
                case 14:
                    return new C6694f(str, interfaceC6638b, i10, context, null, 0, 48, null);
                case 11:
                    return new C6696h(str, interfaceC6638b, i10, context, null, 0, 48, null);
                case 12:
                    return new C6700l(str, interfaceC6638b, i10, context, null, 0, 48, null);
                default:
                    switch (i10) {
                        case 16:
                            return new C6690b(str, interfaceC6638b, i10, z10, context, null, 0, 96, null);
                        case 17:
                        case 21:
                        case 27:
                        case 28:
                        case 31:
                            return new C6689a(str, interfaceC6638b, i10, context, null, 0, 48, null);
                        case 18:
                        case 19:
                        case 24:
                            return new C6694f(str, interfaceC6638b, i10, context, null, 0, 48, null);
                        case 20:
                        case 25:
                            return new C6692d(str, interfaceC6638b, i10, context, null, 0, 48, null);
                        case 22:
                            break;
                        case 23:
                            return new C6699k(str, interfaceC6638b, i10, context, null, 0, 48, null);
                        case 26:
                            return new C6693e(str, interfaceC6638b, i10, context, null, 0, 48, null);
                        case 29:
                        case 30:
                            return new C6698j(str, interfaceC6638b, i10, context, null, 0, 48, null);
                        default:
                            return new C6697i(str, interfaceC6638b, i10, z10, context, null, 0, 96, null);
                    }
                    break;
            }
        }
        return new C6703o(str, interfaceC6638b, i10, context, null, 0, 48, null);
    }
}
