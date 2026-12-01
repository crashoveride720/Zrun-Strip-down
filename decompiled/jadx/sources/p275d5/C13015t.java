package p275d5;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.annotation.SuppressLint;
import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import java.util.ArrayList;
import java.util.Iterator;
import p043c5.ExecutorC2126m;
import p314eo.AbstractC13433d;
import p314eo.C13437h;
import p314eo.InterfaceC13435f;
import p566q1.C17546p;
import p614rp.C18248r0;
import p739xn.C20234p;
import p766yo.C20876n;

/* JADX INFO: renamed from: d5.t */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class C13015t extends AbstractC12999d {

    /* JADX INFO: renamed from: b */
    public final TopicsManager f73477b;

    /* JADX INFO: renamed from: d5.t$a */
    @InterfaceC13435f(m71960c = "androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon", m71961f = "TopicsManagerImplCommon.kt", m71962l = {22}, m71963m = "getTopics$suspendImpl")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f73478h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f73479i;

        /* JADX INFO: renamed from: k */
        public int f73481k;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f73479i = obj;
            this.f73481k |= Integer.MIN_VALUE;
            return C13015t.m70152e(C13015t.this, null, this);
        }
    }

    public C13015t(TopicsManager topicsManager) {
        topicsManager.getClass();
        this.f73477b = topicsManager;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m70152e(C13015t c13015t, C12996a c12996a, InterfaceC2014e<? super C12997b> interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f73481k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f73481k = i10 - Integer.MIN_VALUE;
            } else {
                aVar = c13015t.new a(interfaceC2014e);
            }
        } else {
            aVar = c13015t.new a(interfaceC2014e);
        }
        Object objM70154f = aVar.f73479i;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f73481k;
        if (i11 == 0) {
            C20234p.m95621b(objM70154f);
            GetTopicsRequest getTopicsRequestMo70143c = c13015t.mo70143c(c12996a);
            aVar.f73478h = c13015t;
            aVar.f73481k = 1;
            objM70154f = c13015t.m70154f(getTopicsRequestMo70143c, aVar);
            if (objM70154f == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c13015t = (C13015t) aVar.f73478h;
            C20234p.m95621b(objM70154f);
        }
        return c13015t.m70153d(C13008m.m70144a(objM70154f));
    }

    @Override // p275d5.AbstractC12999d
    /* JADX INFO: renamed from: a */
    public Object mo70135a(C12996a c12996a, InterfaceC2014e<? super C12997b> interfaceC2014e) {
        return m70152e(this, c12996a, interfaceC2014e);
    }

    /* JADX INFO: renamed from: c */
    public GetTopicsRequest mo70143c(C12996a c12996a) {
        c12996a.getClass();
        GetTopicsRequest getTopicsRequestBuild = C13003h.m70139a().setAdsSdkName(c12996a.m70126a()).build();
        getTopicsRequestBuild.getClass();
        return getTopicsRequestBuild;
    }

    /* JADX INFO: renamed from: d */
    public final C12997b m70153d(GetTopicsResponse getTopicsResponse) {
        getTopicsResponse.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = getTopicsResponse.getTopics().iterator();
        while (it.hasNext()) {
            Topic topicM70146a = C13010o.m70146a(it.next());
            arrayList.add(new C12998c(topicM70146a.getTaxonomyVersion(), topicM70146a.getModelVersion(), topicM70146a.getTopicId()));
        }
        return new C12997b(arrayList);
    }

    /* JADX INFO: renamed from: f */
    public final Object m70154f(GetTopicsRequest getTopicsRequest, InterfaceC2014e<? super GetTopicsResponse> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        this.f73477b.getTopics(getTopicsRequest, new ExecutorC2126m(), C17546p.m85596a(c20876n));
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }
}
