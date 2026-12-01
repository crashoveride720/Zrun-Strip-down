package p025b3;

import android.os.Looper;
import androidx.media3.common.C1072a;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import p771z2.C20942a4;

/* JADX INFO: renamed from: b3.u */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1508u {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1508u f6982a = new a();

    /* JADX INFO: renamed from: b3.u$a */
    public class a implements InterfaceC1508u {
        @Override // p025b3.InterfaceC1508u
        /* JADX INFO: renamed from: b */
        public void mo7903b(Looper looper, C20942a4 c20942a4) {
        }

        @Override // p025b3.InterfaceC1508u
        /* JADX INFO: renamed from: c */
        public InterfaceC1496m mo7904c(InterfaceC1507t.a aVar, C1072a c1072a) {
            if (c1072a.f4708s == null) {
                return null;
            }
            return new C1513z(new InterfaceC1496m.a(new C1501o0(1), ARPMessageType.MSG_TYPE_MODEL_LOAD_PROGRESS));
        }

        @Override // p025b3.InterfaceC1508u
        /* JADX INFO: renamed from: e */
        public int mo7906e(C1072a c1072a) {
            return c1072a.f4708s != null ? 1 : 0;
        }
    }

    /* JADX INFO: renamed from: b3.u$b */
    public interface b {

        /* JADX INFO: renamed from: a */
        public static final b f6983a = new b() { // from class: b3.v
            @Override // p025b3.InterfaceC1508u.b
            public final void release() {
                InterfaceC1508u.b.m7972a();
            }
        };

        /* JADX INFO: renamed from: a */
        static /* synthetic */ void m7972a() {
        }

        void release();
    }

    /* JADX INFO: renamed from: a */
    default void mo7902a() {
    }

    /* JADX INFO: renamed from: b */
    void mo7903b(Looper looper, C20942a4 c20942a4);

    /* JADX INFO: renamed from: c */
    InterfaceC1496m mo7904c(InterfaceC1507t.a aVar, C1072a c1072a);

    /* JADX INFO: renamed from: d */
    default b mo7905d(InterfaceC1507t.a aVar, C1072a c1072a) {
        return b.f6983a;
    }

    /* JADX INFO: renamed from: e */
    int mo7906e(C1072a c1072a);

    default void release() {
    }
}
