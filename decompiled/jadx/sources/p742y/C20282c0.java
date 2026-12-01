package p742y;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p022b0.InterfaceC1408q0;
import p022b0.InterfaceC1416s0;
import p490n6.C16412h0;

/* JADX INFO: renamed from: y.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C20282c0 {

    /* JADX INFO: renamed from: y.c0$a */
    public static final class a implements InterfaceC1408q0 {

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC1416s0> f100099a;

        public a(List<InterfaceC1416s0> list) {
            if (list == null || list.isEmpty()) {
                C16412h0.m82600a("Cannot set an empty CaptureStage list.");
                throw null;
            }
            this.f100099a = Collections.unmodifiableList(new ArrayList(list));
        }

        @Override // p022b0.InterfaceC1408q0
        /* JADX INFO: renamed from: a */
        public List<InterfaceC1416s0> mo7511a() {
            return this.f100099a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC1408q0 m95751a(InterfaceC1416s0... interfaceC1416s0Arr) {
        return new a(Arrays.asList(interfaceC1416s0Arr));
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC1408q0 m95752b() {
        return m95751a(new InterfaceC1416s0.a());
    }
}
