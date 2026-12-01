package p336fl;

import bo.InterfaceC2014e;
import cm.C2263i;
import cm.C2266j;
import com.artillery.ctc.CtHelper;
import com.artillery.ctc.base.Audio2TextBodyRaw;
import com.artillery.ctc.interfaces.ISimpleCallback;
import java.io.File;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import np.AbstractC16581b;
import np.C16589f;
import np.C16613x;
import p311el.InterfaceC13407l;
import p314eo.C13431b;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20771a0;

/* JADX INFO: renamed from: fl.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13738d implements InterfaceC13407l {

    /* JADX INFO: renamed from: a */
    public final String f76592a = "CtHelperAsrService";

    /* JADX INFO: renamed from: b */
    public final AbstractC16581b f76593b = C16613x.m83265b(null, new InterfaceC16567l() { // from class: fl.c
        @Override // no.InterfaceC16567l
        public final Object invoke(Object obj) {
            return C13738d.m73144b((C16589f) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: fl.d$a */
    public static final class a implements ISimpleCallback {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16567l<C20233o<String>, C20221e0> f76595b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC16567l<? super C20233o<String>, C20221e0> interfaceC16567l) {
            this.f76595b = interfaceC16567l;
        }

        @Override // com.artillery.ctc.interfaces.ISimpleCallback
        public void onSuccess(String str) {
            str.getClass();
            try {
                AbstractC16581b abstractC16581b = C13738d.this.f76593b;
                abstractC16581b.m83166d();
                C2263i c2263i = (C2263i) abstractC16581b.m83163a(C2263i.Companion.serializer(), str);
                boolean zIsEmpty = c2263i.m9450d().isEmpty();
                InterfaceC16567l<C20233o<String>, C20221e0> interfaceC16567l = this.f76595b;
                if (zIsEmpty) {
                    C20233o.a aVar = C20233o.f100018b;
                    interfaceC16567l.invoke(C20233o.m95610a(C20233o.m95611b(C20234p.m95620a(new Exception("Empty result")))));
                } else {
                    C20233o.a aVar2 = C20233o.f100018b;
                    interfaceC16567l.invoke(C20233o.m95610a(C20233o.m95611b(C20771a0.m97532X(c2263i.m9450d()))));
                }
            } catch (Exception e10) {
                InterfaceC16567l<C20233o<String>, C20221e0> interfaceC16567l2 = this.f76595b;
                C20233o.a aVar3 = C20233o.f100018b;
                interfaceC16567l2.invoke(C20233o.m95610a(C20233o.m95611b(C20234p.m95620a(e10))));
            }
        }
    }

    /* JADX INFO: renamed from: fl.d$b */
    public static final class b implements ISimpleCallback {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16567l<C20233o<String>, C20221e0> f76597b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC16567l<? super C20233o<String>, C20221e0> interfaceC16567l) {
            this.f76597b = interfaceC16567l;
        }

        @Override // com.artillery.ctc.interfaces.ISimpleCallback
        public void onSuccess(String str) {
            str.getClass();
            try {
                AbstractC16581b abstractC16581b = C13738d.this.f76593b;
                abstractC16581b.m83166d();
                C2266j c2266j = (C2266j) abstractC16581b.m83163a(C2266j.Companion.serializer(), str);
                boolean zM93923o0 = C19614g0.m93923o0(c2266j.m9457a().m9464d());
                InterfaceC16567l<C20233o<String>, C20221e0> interfaceC16567l = this.f76597b;
                if (zM93923o0) {
                    C20233o.a aVar = C20233o.f100018b;
                    interfaceC16567l.invoke(C20233o.m95610a(C20233o.m95611b(C20234p.m95620a(new Exception("Empty result")))));
                } else {
                    C20233o.a aVar2 = C20233o.f100018b;
                    interfaceC16567l.invoke(C20233o.m95610a(C20233o.m95611b(c2266j.m9457a().m9464d())));
                }
            } catch (Exception e10) {
                InterfaceC16567l<C20233o<String>, C20221e0> interfaceC16567l2 = this.f76597b;
                C20233o.a aVar3 = C20233o.f100018b;
                interfaceC16567l2.invoke(C20233o.m95610a(C20233o.m95611b(C20234p.m95620a(e10))));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static C20221e0 m73144b(C16589f c16589f) {
        c16589f.getClass();
        c16589f.m83186e(true);
        return C20221e0.f100007a;
    }

    @Override // p311el.InterfaceC13407l
    /* JADX INFO: renamed from: a */
    public Object mo71945a(String str, String str2, InterfaceC16567l<? super C20233o<String>, C20221e0> interfaceC16567l, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        File file = new File(str);
        if (!file.exists()) {
            C20233o.a aVar = C20233o.f100018b;
            interfaceC16567l.invoke(C20233o.m95610a(C20233o.m95611b(C20234p.m95620a(new Exception("Audio file not exists")))));
            return C20221e0.f100007a;
        }
        Audio2TextBodyRaw audio2TextBodyRaw = new Audio2TextBodyRaw(file, null, null, null, null, null, 62, null);
        audio2TextBodyRaw.language = str2;
        if (C15526s.m79938b(str2, "zh-CN")) {
            audio2TextBodyRaw.dev_pid = C13431b.m71958e(1537);
            CtHelper.Companion.get().audio2TextByRaw(audio2TextBodyRaw, new a(interfaceC16567l));
        } else {
            CtHelper.Companion.get().audio2TextRawOverseas(audio2TextBodyRaw, new b(interfaceC16567l));
        }
        return C20221e0.f100007a;
    }
}
