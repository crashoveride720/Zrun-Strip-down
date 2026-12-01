package p640tb;

import android.os.Bundle;

/* JADX INFO: renamed from: tb.y2 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC18868y2 implements InterfaceC18790i {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC18790i.a<AbstractC18868y2> f95889a = new InterfaceC18790i.a() { // from class: tb.x2
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return AbstractC18868y2.m91665b(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public static AbstractC18868y2 m91665b(Bundle bundle) {
        int i10 = bundle.getInt(m91666c(0), -1);
        if (i10 == 0) {
            return (AbstractC18868y2) C18842s1.f95760d.mo76066a(bundle);
        }
        if (i10 == 1) {
            return (AbstractC18868y2) C18808l2.f95534c.mo76066a(bundle);
        }
        if (i10 == 2) {
            return (AbstractC18868y2) C18779f3.f95364d.mo76066a(bundle);
        }
        if (i10 == 3) {
            return (AbstractC18868y2) C18799j3.f95419d.mo76066a(bundle);
        }
        C18860w2.m91605a(31, "Unknown RatingType: ", i10);
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static String m91666c(int i10) {
        return Integer.toString(i10, 36);
    }
}
