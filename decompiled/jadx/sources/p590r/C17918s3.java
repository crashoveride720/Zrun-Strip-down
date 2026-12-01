package p590r;

import java.util.ArrayList;
import java.util.List;
import p022b0.AbstractC1426u2;
import p022b0.C1422t2;

/* JADX INFO: renamed from: r.s3 */
/* JADX INFO: loaded from: classes.dex */
public final class C17918s3 {
    /* JADX INFO: renamed from: a */
    public static List<C1422t2> m87455a(int i10, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(m87460f());
        if (i10 == 0 || i10 == 1 || i10 == 3) {
            arrayList.addAll(m87462h());
        }
        if (i10 == 1 || i10 == 3) {
            arrayList.addAll(m87459e());
        }
        if (z10) {
            arrayList.addAll(m87464j());
        }
        if (z11 && i10 == 0) {
            arrayList.addAll(m87457c());
        }
        if (i10 == 3) {
            arrayList.addAll(m87461g());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static List<C1422t2> m87456b() {
        ArrayList arrayList = new ArrayList();
        C1422t2 c1422t2 = new C1422t2();
        AbstractC1426u2.b bVar = AbstractC1426u2.b.PRIV;
        AbstractC1426u2.a aVar = AbstractC1426u2.a.MAXIMUM;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t2);
        C1422t2 c1422t3 = new C1422t2();
        AbstractC1426u2.b bVar2 = AbstractC1426u2.b.YUV;
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        arrayList.add(c1422t3);
        C1422t2 c1422t4 = new C1422t2();
        AbstractC1426u2.a aVar2 = AbstractC1426u2.a.PREVIEW;
        c1422t4.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        AbstractC1426u2.b bVar3 = AbstractC1426u2.b.JPEG;
        c1422t4.m7588a(AbstractC1426u2.m7596a(bVar3, aVar));
        arrayList.add(c1422t4);
        C1422t2 c1422t5 = new C1422t2();
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        arrayList.add(c1422t5);
        C1422t2 c1422t6 = new C1422t2();
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        arrayList.add(c1422t6);
        C1422t2 c1422t7 = new C1422t2();
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        AbstractC1426u2.a aVar3 = AbstractC1426u2.a.RECORD;
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar, aVar3));
        arrayList.add(c1422t7);
        C1422t2 c1422t8 = new C1422t2();
        c1422t8.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        c1422t8.m7588a(AbstractC1426u2.m7596a(bVar, aVar3));
        c1422t8.m7588a(AbstractC1426u2.m7596a(bVar2, aVar3));
        arrayList.add(c1422t8);
        C1422t2 c1422t9 = new C1422t2();
        c1422t9.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        c1422t9.m7588a(AbstractC1426u2.m7596a(bVar, aVar3));
        c1422t9.m7588a(AbstractC1426u2.m7596a(bVar3, aVar3));
        arrayList.add(c1422t9);
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static List<C1422t2> m87457c() {
        ArrayList arrayList = new ArrayList();
        C1422t2 c1422t2 = new C1422t2();
        AbstractC1426u2.b bVar = AbstractC1426u2.b.PRIV;
        AbstractC1426u2.a aVar = AbstractC1426u2.a.PREVIEW;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        AbstractC1426u2.a aVar2 = AbstractC1426u2.a.MAXIMUM;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        arrayList.add(c1422t2);
        C1422t2 c1422t3 = new C1422t2();
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        AbstractC1426u2.b bVar2 = AbstractC1426u2.b.YUV;
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        arrayList.add(c1422t3);
        C1422t2 c1422t4 = new C1422t2();
        c1422t4.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        c1422t4.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        arrayList.add(c1422t4);
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static List<C1422t2> m87458d() {
        ArrayList arrayList = new ArrayList();
        C1422t2 c1422t2 = new C1422t2();
        AbstractC1426u2.b bVar = AbstractC1426u2.b.YUV;
        AbstractC1426u2.a aVar = AbstractC1426u2.a.s1440p;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t2);
        C1422t2 c1422t3 = new C1422t2();
        AbstractC1426u2.b bVar2 = AbstractC1426u2.b.PRIV;
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        arrayList.add(c1422t3);
        C1422t2 c1422t4 = new C1422t2();
        AbstractC1426u2.b bVar3 = AbstractC1426u2.b.JPEG;
        c1422t4.m7588a(AbstractC1426u2.m7596a(bVar3, aVar));
        arrayList.add(c1422t4);
        C1422t2 c1422t5 = new C1422t2();
        AbstractC1426u2.a aVar2 = AbstractC1426u2.a.s720p;
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar3, aVar));
        arrayList.add(c1422t5);
        C1422t2 c1422t6 = new C1422t2();
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar3, aVar));
        arrayList.add(c1422t6);
        C1422t2 c1422t7 = new C1422t2();
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t7);
        C1422t2 c1422t8 = new C1422t2();
        c1422t8.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        c1422t8.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        arrayList.add(c1422t8);
        C1422t2 c1422t9 = new C1422t2();
        c1422t9.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t9.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t9);
        C1422t2 c1422t10 = new C1422t2();
        c1422t10.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t10.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        arrayList.add(c1422t10);
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static List<C1422t2> m87459e() {
        ArrayList arrayList = new ArrayList();
        C1422t2 c1422t2 = new C1422t2();
        AbstractC1426u2.b bVar = AbstractC1426u2.b.PRIV;
        AbstractC1426u2.a aVar = AbstractC1426u2.a.PREVIEW;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        AbstractC1426u2.a aVar2 = AbstractC1426u2.a.MAXIMUM;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        arrayList.add(c1422t2);
        C1422t2 c1422t3 = new C1422t2();
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        AbstractC1426u2.b bVar2 = AbstractC1426u2.b.YUV;
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        arrayList.add(c1422t3);
        C1422t2 c1422t4 = new C1422t2();
        c1422t4.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        c1422t4.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        arrayList.add(c1422t4);
        C1422t2 c1422t5 = new C1422t2();
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        c1422t5.m7588a(AbstractC1426u2.m7596a(AbstractC1426u2.b.JPEG, aVar2));
        arrayList.add(c1422t5);
        C1422t2 c1422t6 = new C1422t2();
        AbstractC1426u2.a aVar3 = AbstractC1426u2.a.VGA;
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar2, aVar3));
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        arrayList.add(c1422t6);
        C1422t2 c1422t7 = new C1422t2();
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar2, aVar3));
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        arrayList.add(c1422t7);
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static List<C1422t2> m87460f() {
        ArrayList arrayList = new ArrayList();
        C1422t2 c1422t2 = new C1422t2();
        AbstractC1426u2.b bVar = AbstractC1426u2.b.PRIV;
        AbstractC1426u2.a aVar = AbstractC1426u2.a.MAXIMUM;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t2);
        C1422t2 c1422t3 = new C1422t2();
        AbstractC1426u2.b bVar2 = AbstractC1426u2.b.JPEG;
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        arrayList.add(c1422t3);
        C1422t2 c1422t4 = new C1422t2();
        AbstractC1426u2.b bVar3 = AbstractC1426u2.b.YUV;
        c1422t4.m7588a(AbstractC1426u2.m7596a(bVar3, aVar));
        arrayList.add(c1422t4);
        C1422t2 c1422t5 = new C1422t2();
        AbstractC1426u2.a aVar2 = AbstractC1426u2.a.PREVIEW;
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        arrayList.add(c1422t5);
        C1422t2 c1422t6 = new C1422t2();
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar3, aVar2));
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        arrayList.add(c1422t6);
        C1422t2 c1422t7 = new C1422t2();
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        arrayList.add(c1422t7);
        C1422t2 c1422t8 = new C1422t2();
        c1422t8.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        c1422t8.m7588a(AbstractC1426u2.m7596a(bVar3, aVar2));
        arrayList.add(c1422t8);
        C1422t2 c1422t9 = new C1422t2();
        c1422t9.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        c1422t9.m7588a(AbstractC1426u2.m7596a(bVar3, aVar2));
        c1422t9.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        arrayList.add(c1422t9);
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static List<C1422t2> m87461g() {
        ArrayList arrayList = new ArrayList();
        C1422t2 c1422t2 = new C1422t2();
        AbstractC1426u2.b bVar = AbstractC1426u2.b.PRIV;
        AbstractC1426u2.a aVar = AbstractC1426u2.a.PREVIEW;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        AbstractC1426u2.a aVar2 = AbstractC1426u2.a.VGA;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        AbstractC1426u2.b bVar2 = AbstractC1426u2.b.YUV;
        AbstractC1426u2.a aVar3 = AbstractC1426u2.a.MAXIMUM;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar2, aVar3));
        AbstractC1426u2.b bVar3 = AbstractC1426u2.b.RAW;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar3, aVar3));
        arrayList.add(c1422t2);
        C1422t2 c1422t3 = new C1422t2();
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        c1422t3.m7588a(AbstractC1426u2.m7596a(AbstractC1426u2.b.JPEG, aVar3));
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar3, aVar3));
        arrayList.add(c1422t3);
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static List<C1422t2> m87462h() {
        ArrayList arrayList = new ArrayList();
        C1422t2 c1422t2 = new C1422t2();
        AbstractC1426u2.b bVar = AbstractC1426u2.b.PRIV;
        AbstractC1426u2.a aVar = AbstractC1426u2.a.PREVIEW;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        AbstractC1426u2.a aVar2 = AbstractC1426u2.a.RECORD;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        arrayList.add(c1422t2);
        C1422t2 c1422t3 = new C1422t2();
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        AbstractC1426u2.b bVar2 = AbstractC1426u2.b.YUV;
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        arrayList.add(c1422t3);
        C1422t2 c1422t4 = new C1422t2();
        c1422t4.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        c1422t4.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        arrayList.add(c1422t4);
        C1422t2 c1422t5 = new C1422t2();
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar, aVar2));
        AbstractC1426u2.b bVar3 = AbstractC1426u2.b.JPEG;
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar3, aVar2));
        arrayList.add(c1422t5);
        C1422t2 c1422t6 = new C1422t2();
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar3, aVar2));
        arrayList.add(c1422t6);
        C1422t2 c1422t7 = new C1422t2();
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar3, AbstractC1426u2.a.MAXIMUM));
        arrayList.add(c1422t7);
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static List<C1422t2> m87463i() {
        ArrayList arrayList = new ArrayList();
        C1422t2 c1422t2 = new C1422t2();
        AbstractC1426u2.b bVar = AbstractC1426u2.b.PRIV;
        AbstractC1426u2.a aVar = AbstractC1426u2.a.s1440p;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t2);
        C1422t2 c1422t3 = new C1422t2();
        AbstractC1426u2.b bVar2 = AbstractC1426u2.b.YUV;
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        arrayList.add(c1422t3);
        C1422t2 c1422t4 = new C1422t2();
        c1422t4.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        AbstractC1426u2.b bVar3 = AbstractC1426u2.b.JPEG;
        AbstractC1426u2.a aVar2 = AbstractC1426u2.a.MAXIMUM;
        c1422t4.m7588a(AbstractC1426u2.m7596a(bVar3, aVar2));
        arrayList.add(c1422t4);
        C1422t2 c1422t5 = new C1422t2();
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar3, aVar2));
        arrayList.add(c1422t5);
        C1422t2 c1422t6 = new C1422t2();
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        arrayList.add(c1422t6);
        C1422t2 c1422t7 = new C1422t2();
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        arrayList.add(c1422t7);
        C1422t2 c1422t8 = new C1422t2();
        AbstractC1426u2.a aVar3 = AbstractC1426u2.a.PREVIEW;
        c1422t8.m7588a(AbstractC1426u2.m7596a(bVar, aVar3));
        c1422t8.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t8);
        C1422t2 c1422t9 = new C1422t2();
        c1422t9.m7588a(AbstractC1426u2.m7596a(bVar2, aVar3));
        c1422t9.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t9);
        C1422t2 c1422t10 = new C1422t2();
        c1422t10.m7588a(AbstractC1426u2.m7596a(bVar, aVar3));
        c1422t10.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        arrayList.add(c1422t10);
        C1422t2 c1422t11 = new C1422t2();
        c1422t11.m7588a(AbstractC1426u2.m7596a(bVar2, aVar3));
        c1422t11.m7588a(AbstractC1426u2.m7596a(bVar2, aVar));
        arrayList.add(c1422t11);
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static List<C1422t2> m87464j() {
        ArrayList arrayList = new ArrayList();
        C1422t2 c1422t2 = new C1422t2();
        AbstractC1426u2.b bVar = AbstractC1426u2.b.RAW;
        AbstractC1426u2.a aVar = AbstractC1426u2.a.MAXIMUM;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t2);
        C1422t2 c1422t3 = new C1422t2();
        AbstractC1426u2.b bVar2 = AbstractC1426u2.b.PRIV;
        AbstractC1426u2.a aVar2 = AbstractC1426u2.a.PREVIEW;
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t3);
        C1422t2 c1422t4 = new C1422t2();
        AbstractC1426u2.b bVar3 = AbstractC1426u2.b.YUV;
        c1422t4.m7588a(AbstractC1426u2.m7596a(bVar3, aVar2));
        c1422t4.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t4);
        C1422t2 c1422t5 = new C1422t2();
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t5);
        C1422t2 c1422t6 = new C1422t2();
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar3, aVar2));
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t6);
        C1422t2 c1422t7 = new C1422t2();
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar3, aVar2));
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar3, aVar2));
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t7);
        C1422t2 c1422t8 = new C1422t2();
        c1422t8.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        AbstractC1426u2.b bVar4 = AbstractC1426u2.b.JPEG;
        c1422t8.m7588a(AbstractC1426u2.m7596a(bVar4, aVar));
        c1422t8.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t8);
        C1422t2 c1422t9 = new C1422t2();
        c1422t9.m7588a(AbstractC1426u2.m7596a(bVar3, aVar2));
        c1422t9.m7588a(AbstractC1426u2.m7596a(bVar4, aVar));
        c1422t9.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t9);
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public static List<C1422t2> m87465k() {
        ArrayList arrayList = new ArrayList();
        C1422t2 c1422t2 = new C1422t2();
        AbstractC1426u2.b bVar = AbstractC1426u2.b.PRIV;
        AbstractC1426u2.a aVar = AbstractC1426u2.a.s1440p;
        c1422t2.m7588a(AbstractC1426u2.m7597b(bVar, aVar, 4L));
        arrayList.add(c1422t2);
        C1422t2 c1422t3 = new C1422t2();
        AbstractC1426u2.b bVar2 = AbstractC1426u2.b.YUV;
        c1422t3.m7588a(AbstractC1426u2.m7597b(bVar2, aVar, 4L));
        arrayList.add(c1422t3);
        C1422t2 c1422t4 = new C1422t2();
        AbstractC1426u2.a aVar2 = AbstractC1426u2.a.RECORD;
        c1422t4.m7588a(AbstractC1426u2.m7597b(bVar, aVar2, 3L));
        arrayList.add(c1422t4);
        C1422t2 c1422t5 = new C1422t2();
        c1422t5.m7588a(AbstractC1426u2.m7597b(bVar2, aVar2, 3L));
        arrayList.add(c1422t5);
        C1422t2 c1422t6 = new C1422t2();
        AbstractC1426u2.b bVar3 = AbstractC1426u2.b.JPEG;
        AbstractC1426u2.a aVar3 = AbstractC1426u2.a.MAXIMUM;
        c1422t6.m7588a(AbstractC1426u2.m7597b(bVar3, aVar3, 2L));
        arrayList.add(c1422t6);
        C1422t2 c1422t7 = new C1422t2();
        c1422t7.m7588a(AbstractC1426u2.m7597b(bVar2, aVar3, 2L));
        arrayList.add(c1422t7);
        C1422t2 c1422t8 = new C1422t2();
        AbstractC1426u2.a aVar4 = AbstractC1426u2.a.PREVIEW;
        c1422t8.m7588a(AbstractC1426u2.m7597b(bVar, aVar4, 1L));
        c1422t8.m7588a(AbstractC1426u2.m7597b(bVar3, aVar3, 2L));
        arrayList.add(c1422t8);
        C1422t2 c1422t9 = new C1422t2();
        c1422t9.m7588a(AbstractC1426u2.m7597b(bVar, aVar4, 1L));
        c1422t9.m7588a(AbstractC1426u2.m7597b(bVar2, aVar3, 2L));
        arrayList.add(c1422t9);
        C1422t2 c1422t10 = new C1422t2();
        c1422t10.m7588a(AbstractC1426u2.m7597b(bVar, aVar4, 1L));
        c1422t10.m7588a(AbstractC1426u2.m7597b(bVar, aVar2, 3L));
        arrayList.add(c1422t10);
        C1422t2 c1422t11 = new C1422t2();
        c1422t11.m7588a(AbstractC1426u2.m7597b(bVar, aVar4, 1L));
        c1422t11.m7588a(AbstractC1426u2.m7597b(bVar2, aVar2, 3L));
        arrayList.add(c1422t11);
        C1422t2 c1422t12 = new C1422t2();
        c1422t12.m7588a(AbstractC1426u2.m7597b(bVar, aVar4, 1L));
        c1422t12.m7588a(AbstractC1426u2.m7597b(bVar2, aVar4, 1L));
        arrayList.add(c1422t12);
        C1422t2 c1422t13 = new C1422t2();
        c1422t13.m7588a(AbstractC1426u2.m7597b(bVar, aVar4, 1L));
        c1422t13.m7588a(AbstractC1426u2.m7597b(bVar, aVar2, 3L));
        c1422t13.m7588a(AbstractC1426u2.m7597b(bVar3, aVar2, 2L));
        arrayList.add(c1422t13);
        C1422t2 c1422t14 = new C1422t2();
        c1422t14.m7588a(AbstractC1426u2.m7597b(bVar, aVar4, 1L));
        c1422t14.m7588a(AbstractC1426u2.m7597b(bVar2, aVar2, 3L));
        c1422t14.m7588a(AbstractC1426u2.m7597b(bVar3, aVar2, 2L));
        arrayList.add(c1422t14);
        C1422t2 c1422t15 = new C1422t2();
        c1422t15.m7588a(AbstractC1426u2.m7597b(bVar, aVar4, 1L));
        c1422t15.m7588a(AbstractC1426u2.m7597b(bVar2, aVar4, 1L));
        c1422t15.m7588a(AbstractC1426u2.m7597b(bVar3, aVar3, 2L));
        arrayList.add(c1422t15);
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public static List<C1422t2> m87466l() {
        ArrayList arrayList = new ArrayList();
        C1422t2 c1422t2 = new C1422t2();
        AbstractC1426u2.b bVar = AbstractC1426u2.b.JPEG_R;
        AbstractC1426u2.a aVar = AbstractC1426u2.a.MAXIMUM;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t2);
        C1422t2 c1422t3 = new C1422t2();
        c1422t3.m7588a(AbstractC1426u2.m7596a(AbstractC1426u2.b.PRIV, AbstractC1426u2.a.PREVIEW));
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        arrayList.add(c1422t3);
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public static List<C1422t2> m87467m() {
        ArrayList arrayList = new ArrayList();
        C1422t2 c1422t2 = new C1422t2();
        AbstractC1426u2.b bVar = AbstractC1426u2.b.YUV;
        AbstractC1426u2.a aVar = AbstractC1426u2.a.ULTRA_MAXIMUM;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        AbstractC1426u2.b bVar2 = AbstractC1426u2.b.PRIV;
        AbstractC1426u2.a aVar2 = AbstractC1426u2.a.PREVIEW;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        AbstractC1426u2.a aVar3 = AbstractC1426u2.a.RECORD;
        c1422t2.m7588a(AbstractC1426u2.m7596a(bVar2, aVar3));
        arrayList.add(c1422t2);
        C1422t2 c1422t3 = new C1422t2();
        AbstractC1426u2.b bVar3 = AbstractC1426u2.b.JPEG;
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar3, aVar));
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t3.m7588a(AbstractC1426u2.m7596a(bVar2, aVar3));
        arrayList.add(c1422t3);
        C1422t2 c1422t4 = new C1422t2();
        AbstractC1426u2.b bVar4 = AbstractC1426u2.b.RAW;
        c1422t4.m7588a(AbstractC1426u2.m7596a(bVar4, aVar));
        c1422t4.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t4.m7588a(AbstractC1426u2.m7596a(bVar2, aVar3));
        arrayList.add(c1422t4);
        C1422t2 c1422t5 = new C1422t2();
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        AbstractC1426u2.a aVar4 = AbstractC1426u2.a.MAXIMUM;
        c1422t5.m7588a(AbstractC1426u2.m7596a(bVar3, aVar4));
        arrayList.add(c1422t5);
        C1422t2 c1422t6 = new C1422t2();
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar3, aVar));
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t6.m7588a(AbstractC1426u2.m7596a(bVar3, aVar4));
        arrayList.add(c1422t6);
        C1422t2 c1422t7 = new C1422t2();
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar4, aVar));
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t7.m7588a(AbstractC1426u2.m7596a(bVar3, aVar4));
        arrayList.add(c1422t7);
        C1422t2 c1422t8 = new C1422t2();
        c1422t8.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        c1422t8.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t8.m7588a(AbstractC1426u2.m7596a(bVar, aVar4));
        arrayList.add(c1422t8);
        C1422t2 c1422t9 = new C1422t2();
        c1422t9.m7588a(AbstractC1426u2.m7596a(bVar3, aVar));
        c1422t9.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t9.m7588a(AbstractC1426u2.m7596a(bVar, aVar4));
        arrayList.add(c1422t9);
        C1422t2 c1422t10 = new C1422t2();
        c1422t10.m7588a(AbstractC1426u2.m7596a(bVar4, aVar));
        c1422t10.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t10.m7588a(AbstractC1426u2.m7596a(bVar, aVar4));
        arrayList.add(c1422t10);
        C1422t2 c1422t11 = new C1422t2();
        c1422t11.m7588a(AbstractC1426u2.m7596a(bVar, aVar));
        c1422t11.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t11.m7588a(AbstractC1426u2.m7596a(bVar4, aVar4));
        arrayList.add(c1422t11);
        C1422t2 c1422t12 = new C1422t2();
        c1422t12.m7588a(AbstractC1426u2.m7596a(bVar3, aVar));
        c1422t12.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t12.m7588a(AbstractC1426u2.m7596a(bVar4, aVar4));
        arrayList.add(c1422t12);
        C1422t2 c1422t13 = new C1422t2();
        c1422t13.m7588a(AbstractC1426u2.m7596a(bVar4, aVar));
        c1422t13.m7588a(AbstractC1426u2.m7596a(bVar2, aVar2));
        c1422t13.m7588a(AbstractC1426u2.m7596a(bVar4, aVar4));
        arrayList.add(c1422t13);
        return arrayList;
    }
}
