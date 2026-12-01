package cn;

import androidx.fragment.app.Fragment;
import com.baidu.p055ar.C3091e0;
import kotlin.jvm.internal.C15509j;
import p674v5.AbstractC19207a;

/* JADX INFO: renamed from: cn.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C2442q extends AbstractC19207a {

    /* JADX INFO: renamed from: y */
    public static final a f11485y = new a(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2442q(Fragment fragment) {
        super(fragment);
        fragment.getClass();
    }

    @Override // p674v5.AbstractC19207a
    /* JADX INFO: renamed from: f */
    public Fragment mo10457f(int i10) {
        if (i10 == 0) {
            return C2315a7.f10392p.m9744a();
        }
        if (i10 == 1) {
            return C2428o1.f11352p.m10381a();
        }
        if (i10 == 2) {
            return C2329c3.f10642m.m9905a();
        }
        if (i10 == 3) {
            return C2472t5.f11523o.m10544a();
        }
        if (i10 == 4) {
            return C2423n4.f11102m.m10197a();
        }
        C3091e0.m13616a("Invalid position: ", i10);
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return 5;
    }

    /* JADX INFO: renamed from: cn.q$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
