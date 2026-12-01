package com.artillery.wechat.exts;

import androidx.annotation.Keep;
import com.artillery.wechat.exts.SerializationExtsKt;
import kotlin.jvm.internal.C15526s;
import kotlin.jvm.internal.C15530w;
import no.InterfaceC16567l;
import np.AbstractC16581b;
import np.C16589f;
import np.C16590f0;
import np.C16613x;
import p399ip.C14693t;
import p563pp.AbstractC17522c;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes.dex */
public final class SerializationExtsKt {

    @Keep
    private static final AbstractC16581b DefaultJson = C16613x.m83265b(null, new InterfaceC16567l() { // from class: h8.a
        @Override // no.InterfaceC16567l
        public final Object invoke(Object obj) {
            return SerializationExtsKt.m11965a((C16589f) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: a */
    public static C20221e0 m11965a(C16589f c16589f) {
        c16589f.getClass();
        c16589f.m83186e(true);
        c16589f.m83185d(true);
        return C20221e0.f100007a;
    }

    @Keep
    public static final /* synthetic */ <T> T fromJson(C16590f0 c16590f0) {
        c16590f0.getClass();
        AbstractC16581b defaultJson = getDefaultJson();
        String string = c16590f0.toString();
        AbstractC17522c abstractC17522cM83166d = defaultJson.m83166d();
        C15526s.m79941e(6, "T");
        C15530w.m79951a("kotlinx.serialization.serializer.withModule");
        return (T) defaultJson.m83163a(C14693t.m76332c(abstractC17522cM83166d, null), string);
    }

    public static final AbstractC16581b getDefaultJson() {
        return DefaultJson;
    }

    @Keep
    public static final /* synthetic */ <T> String toJson(T t10) {
        AbstractC16581b defaultJson = getDefaultJson();
        AbstractC17522c abstractC17522cM83166d = defaultJson.m83166d();
        C15526s.m79941e(6, "T?");
        C15530w.m79951a("kotlinx.serialization.serializer.withModule");
        return defaultJson.m83164b(C14693t.m76332c(abstractC17522cM83166d, null), t10);
    }

    @Keep
    public static final /* synthetic */ <T> T fromJson(String str) {
        str.getClass();
        AbstractC16581b defaultJson = getDefaultJson();
        AbstractC17522c abstractC17522cM83166d = defaultJson.m83166d();
        C15526s.m79941e(6, "T");
        C15530w.m79951a("kotlinx.serialization.serializer.withModule");
        return (T) defaultJson.m83163a(C14693t.m76332c(abstractC17522cM83166d, null), str);
    }
}
