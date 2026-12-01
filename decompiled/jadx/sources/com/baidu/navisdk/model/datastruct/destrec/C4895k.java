package com.baidu.navisdk.model.datastruct.destrec;

import com.baidu.entity.pb.IdssPoint;
import com.baidu.entity.pb.TranshipInfo;
import com.baidu.navisdk.model.datastruct.C4873b;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.google.protobuf.micro.ByteStringMicro;
import java.util.Arrays;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C4895k {

    /* JADX INFO: renamed from: c */
    public static final a f23317c = new a(null);

    /* JADX INFO: renamed from: a */
    private C4873b f23318a;

    /* JADX INFO: renamed from: b */
    private C4873b f23319b;

    public /* synthetic */ C4895k(C15509j c15509j) {
        this();
    }

    public String toString() {
        return "DestRecTranShipData(tranShipLineMapGData=" + this.f23318a + ", tranShipBubbleMapGData=" + this.f23319b + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.k$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final C4895k m22339a(TranshipInfo transhipInfo) {
            Object[] objArr = 0;
            if (transhipInfo == null) {
                return null;
            }
            C4895k c4895k = new C4895k(objArr == true ? 1 : 0);
            ByteStringMicro destRouteMd5 = transhipInfo.getDestRouteMd5();
            c4895k.m22337a(destRouteMd5 != null ? destRouteMd5.toStringUtf8() : null);
            IdssPoint oriPt = transhipInfo.getOriPt();
            C7505c c7505c = oriPt != null ? new C7505c(oriPt.getX(), oriPt.getY()) : new C7505c();
            IdssPoint endPt = transhipInfo.getEndPt();
            C7505c c7505c2 = endPt != null ? new C7505c(endPt.getX(), endPt.getY()) : new C7505c();
            double d10 = 2;
            C7505c c7505c3 = new C7505c((c7505c.m39793a() + c7505c2.m39793a()) / d10, (c7505c.m39798b() + c7505c2.m39798b()) / d10);
            if (!c7505c.m39803e() && !c7505c2.m39803e()) {
                C4873b c4873b = new C4873b();
                c4873b.m22042b(transhipInfo.getLinePatternid());
                c4873b.m22037a(c7505c);
                c4873b.m22037a(c7505c2);
                c4895k.f23318a = c4873b;
                C4873b c4873b2 = new C4873b();
                c4873b2.m22042b(transhipInfo.getBiblePatternid());
                int bibleTextCount = transhipInfo.getBibleTextCount();
                if (bibleTextCount > 0) {
                    String[] strArr = new String[bibleTextCount];
                    for (int i10 = 0; i10 < bibleTextCount; i10++) {
                        ByteStringMicro bibleText = transhipInfo.getBibleText(i10);
                        if (bibleText == null) {
                            strArr[i10] = "";
                        } else {
                            strArr[i10] = bibleText.toStringUtf8();
                        }
                    }
                    c4873b2.m22040a((String[]) Arrays.copyOf(strArr, bibleTextCount));
                    c4873b2.m22037a(c7505c3);
                }
                c4895k.f23319b = c4873b2;
            }
            return c4895k;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m22337a(String str) {
    }

    /* JADX INFO: renamed from: b */
    public final C4873b m22338b() {
        return this.f23318a;
    }

    private C4895k() {
    }

    /* JADX INFO: renamed from: a */
    public final C4873b m22336a() {
        return this.f23319b;
    }
}
