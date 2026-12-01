package com.zijun.voicelib.iflytek.summarization;

import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16272f;
import mp.C16340s2;
import mp.C16360x2;
import no.InterfaceC16556a;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
final class LlmResponse {
    private static final InterfaceC20227i<InterfaceC14675b<Object>>[] $childSerializers;
    public static final Companion Companion = new Companion(null);
    private final List<String> keyPoints;
    private final String summary;
    private final List<String> topics;

    static {
        EnumC20229k enumC20229k = EnumC20229k.PUBLICATION;
        $childSerializers = new InterfaceC20227i[]{null, C20228j.m95604b(enumC20229k, new InterfaceC16556a() { // from class: com.zijun.voicelib.iflytek.summarization.a
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return LlmResponse._childSerializers$_anonymous_();
            }
        }), C20228j.m95604b(enumC20229k, new InterfaceC16556a() { // from class: com.zijun.voicelib.iflytek.summarization.b
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return LlmResponse._childSerializers$_anonymous_$0();
            }
        })};
    }

    public /* synthetic */ LlmResponse(int i10, String str, List list, List list2, C16340s2 c16340s2) {
        this.summary = (i10 & 1) == 0 ? "" : str;
        if ((i10 & 2) == 0) {
            this.keyPoints = C20803r.m97725l();
        } else {
            this.keyPoints = list;
        }
        if ((i10 & 4) == 0) {
            this.topics = C20803r.m97725l();
        } else {
            this.topics = list2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC14675b _childSerializers$_anonymous_() {
        return new C16272f(C16360x2.f85588a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC14675b _childSerializers$_anonymous_$0() {
        return new C16272f(C16360x2.f85588a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LlmResponse copy$default(LlmResponse llmResponse, String str, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = llmResponse.summary;
        }
        if ((i10 & 2) != 0) {
            list = llmResponse.keyPoints;
        }
        if ((i10 & 4) != 0) {
            list2 = llmResponse.topics;
        }
        return llmResponse.copy(str, list, list2);
    }

    public static final /* synthetic */ void write$Self$voicelib_iflytek_release(LlmResponse llmResponse, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        InterfaceC20227i<InterfaceC14675b<Object>>[] interfaceC20227iArr = $childSerializers;
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(llmResponse.summary, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 0, llmResponse.summary);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || !C15526s.m79938b(llmResponse.keyPoints, C20803r.m97725l())) {
            interfaceC15833d.mo80928k(interfaceC15559f, 1, interfaceC20227iArr[1].getValue(), llmResponse.keyPoints);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 2) && C15526s.m79938b(llmResponse.topics, C20803r.m97725l())) {
            return;
        }
        interfaceC15833d.mo80928k(interfaceC15559f, 2, interfaceC20227iArr[2].getValue(), llmResponse.topics);
    }

    public final String component1() {
        return this.summary;
    }

    public final List<String> component2() {
        return this.keyPoints;
    }

    public final List<String> component3() {
        return this.topics;
    }

    public final LlmResponse copy(String str, List<String> list, List<String> list2) {
        str.getClass();
        list.getClass();
        list2.getClass();
        return new LlmResponse(str, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LlmResponse)) {
            return false;
        }
        LlmResponse llmResponse = (LlmResponse) obj;
        return C15526s.m79938b(this.summary, llmResponse.summary) && C15526s.m79938b(this.keyPoints, llmResponse.keyPoints) && C15526s.m79938b(this.topics, llmResponse.topics);
    }

    public final List<String> getKeyPoints() {
        return this.keyPoints;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final List<String> getTopics() {
        return this.topics;
    }

    public int hashCode() {
        return (((this.summary.hashCode() * 31) + this.keyPoints.hashCode()) * 31) + this.topics.hashCode();
    }

    public String toString() {
        return "LlmResponse(summary=" + this.summary + ", keyPoints=" + this.keyPoints + ", topics=" + this.topics + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<LlmResponse> serializer() {
            return LlmResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    public LlmResponse() {
        this((String) null, (List) null, (List) null, 7, (C15509j) null);
    }

    public LlmResponse(String str, List<String> list, List<String> list2) {
        str.getClass();
        list.getClass();
        list2.getClass();
        this.summary = str;
        this.keyPoints = list;
        this.topics = list2;
    }

    public /* synthetic */ LlmResponse(String str, List list, List list2, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? C20803r.m97725l() : list, (i10 & 4) != 0 ? C20803r.m97725l() : list2);
    }
}
