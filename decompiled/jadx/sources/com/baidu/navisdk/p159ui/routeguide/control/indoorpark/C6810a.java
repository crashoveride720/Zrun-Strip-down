package com.baidu.navisdk.p159ui.routeguide.control.indoorpark;

import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C6810a extends C5403b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20227i f32278a = C20228j.m95603a(b.f32282a);

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f32279b = C20228j.m95603a(c.f32283a);

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4750d<a>> {

        /* JADX INFO: renamed from: a */
        public static final b f32282a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<a> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.a$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4750d<Integer>> {

        /* JADX INFO: renamed from: a */
        public static final c f32283a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<Integer> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<a> m34526b() {
        return (C4750d) this.f32278a.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final C4750d<Integer> m34527c() {
        return (C4750d) this.f32279b.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.indoorpark.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private int f32280a;

        /* JADX INFO: renamed from: b */
        private boolean f32281b;

        public /* synthetic */ a(int i10, boolean z10, int i11, C15509j c15509j) {
            this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? false : z10);
        }

        /* JADX INFO: renamed from: a */
        public final int m34528a() {
            return this.f32280a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m34531b() {
            return this.f32281b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f32280a == aVar.f32280a && this.f32281b == aVar.f32281b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public int hashCode() {
            int iHashCode = Integer.hashCode(this.f32280a) * 31;
            boolean z10 = this.f32281b;
            ?? r10 = z10;
            if (z10) {
                r10 = 1;
            }
            return iHashCode + r10;
        }

        public String toString() {
            return "BNBluetoothData(bluetoothLocSignal=" + this.f32280a + ", isEnableBluetooth=" + this.f32281b + ')';
        }

        /* JADX INFO: renamed from: a */
        public final void m34529a(int i10) {
            this.f32280a = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m34530a(boolean z10) {
            this.f32281b = z10;
        }

        public a(int i10, boolean z10) {
            this.f32280a = i10;
            this.f32281b = z10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(0, 0 == true ? 1 : 0, 3, null);
        }
    }
}
