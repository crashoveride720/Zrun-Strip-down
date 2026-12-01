package ml;

import androidx.room.AbstractC1189c0;
import androidx.room.AbstractC1192e;
import androidx.room.AbstractC1196g;
import bo.InterfaceC2014e;
import co.C2524c;
import com.p259uc.crashsdk.export.ExitType;
import com.umeng.analytics.AnalyticsConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import nl.C16524w;
import no.InterfaceC16567l;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p346g5.C13861k;
import p406j5.C14758b;
import p406j5.C14767k;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20803r;

/* JADX INFO: renamed from: ml.h5 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16084h5 implements InterfaceC16021a5 {

    /* JADX INFO: renamed from: d */
    public static final c f84947d = new c(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f84948a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1196g<C16524w> f84949b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1192e<C16524w> f84950c;

    /* JADX INFO: renamed from: ml.h5$a */
    public static final class a extends AbstractC1196g<C16524w> {
        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: b */
        public String mo6497b() {
            return "INSERT OR ABORT INTO `SportEntity` (`id`,`isWatch`,`startTime`,`endTime`,`mac`,`mode`,`duration`,`step`,`distance`,`calories`,`sportTime`,`avgSpeed`,`avgPace`,`avgCadence`,`avgStride`,`maxHeartRate`,`avgHeartRate`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC1196g
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo6496a(InterfaceC15635d interfaceC15635d, C16524w c16524w) {
            interfaceC15635d.getClass();
            c16524w.getClass();
            interfaceC15635d.mo73567i(1, c16524w.m83092j());
            interfaceC15635d.mo73567i(2, c16524w.m83099q() ? 1L : 0L);
            interfaceC15635d.mo73567i(3, c16524w.m83097o());
            interfaceC15635d.mo73567i(4, c16524w.m83091i());
            interfaceC15635d.mo73563G(5, c16524w.m83093k());
            interfaceC15635d.mo73567i(6, c16524w.m83095m());
            interfaceC15635d.mo73567i(7, c16524w.m83090h());
            interfaceC15635d.mo73567i(8, c16524w.m83098p());
            interfaceC15635d.mo73567i(9, c16524w.m83089g());
            interfaceC15635d.mo73567i(10, c16524w.m83088f());
            interfaceC15635d.mo73567i(11, c16524w.m83096n());
            interfaceC15635d.mo73567i(12, c16524w.m83086d());
            interfaceC15635d.mo73567i(13, c16524w.m83085c());
            interfaceC15635d.mo73567i(14, c16524w.m83083a());
            interfaceC15635d.mo73567i(15, c16524w.m83087e());
            interfaceC15635d.mo73567i(16, c16524w.m83094l());
            interfaceC15635d.mo73567i(17, c16524w.m83084b());
        }
    }

    /* JADX INFO: renamed from: ml.h5$b */
    public static final class b extends AbstractC1192e<C16524w> {
        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: b */
        public String mo6485b() {
            return "UPDATE OR ABORT `SportEntity` SET `id` = ?,`isWatch` = ?,`startTime` = ?,`endTime` = ?,`mac` = ?,`mode` = ?,`duration` = ?,`step` = ?,`distance` = ?,`calories` = ?,`sportTime` = ?,`avgSpeed` = ?,`avgPace` = ?,`avgCadence` = ?,`avgStride` = ?,`maxHeartRate` = ?,`avgHeartRate` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC1192e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo6484a(InterfaceC15635d interfaceC15635d, C16524w c16524w) {
            interfaceC15635d.getClass();
            c16524w.getClass();
            interfaceC15635d.mo73567i(1, c16524w.m83092j());
            interfaceC15635d.mo73567i(2, c16524w.m83099q() ? 1L : 0L);
            interfaceC15635d.mo73567i(3, c16524w.m83097o());
            interfaceC15635d.mo73567i(4, c16524w.m83091i());
            interfaceC15635d.mo73563G(5, c16524w.m83093k());
            interfaceC15635d.mo73567i(6, c16524w.m83095m());
            interfaceC15635d.mo73567i(7, c16524w.m83090h());
            interfaceC15635d.mo73567i(8, c16524w.m83098p());
            interfaceC15635d.mo73567i(9, c16524w.m83089g());
            interfaceC15635d.mo73567i(10, c16524w.m83088f());
            interfaceC15635d.mo73567i(11, c16524w.m83096n());
            interfaceC15635d.mo73567i(12, c16524w.m83086d());
            interfaceC15635d.mo73567i(13, c16524w.m83085c());
            interfaceC15635d.mo73567i(14, c16524w.m83083a());
            interfaceC15635d.mo73567i(15, c16524w.m83087e());
            interfaceC15635d.mo73567i(16, c16524w.m83094l());
            interfaceC15635d.mo73567i(17, c16524w.m83084b());
            interfaceC15635d.mo73567i(18, c16524w.m83092j());
        }
    }

    /* JADX INFO: renamed from: ml.h5$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.db.dao.SportDao_Impl$smartInsertSport$2", m71961f = "SportDao_Impl.kt", m71962l = {ExitType.UNEXP_FOREGROUND_CRASH}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f84951h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C16524w f84953j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C16524w c16524w, InterfaceC2014e<? super d> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f84953j = c16524w;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C16084h5.this.new d(this.f84953j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f84951h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C16084h5 c16084h5 = C16084h5.this;
                C16524w c16524w = this.f84953j;
                this.f84951h = 1;
                if (C16084h5.super.mo81715c(c16524w, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C16084h5(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.f84948a = abstractC1189c0;
        this.f84949b = new a();
        this.f84950c = new b();
    }

    /* JADX INFO: renamed from: i */
    public static C16524w m81865i(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        C16524w c16524w;
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "isWatch");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, AnalyticsConfig.RTD_START_TIME);
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "endTime");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "mac");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "mode");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "duration");
            int iM76545c8 = C14767k.m76545c(interfaceC15635dMo73562t1, "step");
            int iM76545c9 = C14767k.m76545c(interfaceC15635dMo73562t1, "distance");
            int iM76545c10 = C14767k.m76545c(interfaceC15635dMo73562t1, "calories");
            int iM76545c11 = C14767k.m76545c(interfaceC15635dMo73562t1, "sportTime");
            int iM76545c12 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgSpeed");
            int iM76545c13 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgPace");
            int iM76545c14 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgCadence");
            int iM76545c15 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgStride");
            int iM76545c16 = C14767k.m76545c(interfaceC15635dMo73562t1, "maxHeartRate");
            int iM76545c17 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgHeartRate");
            if (interfaceC15635dMo73562t1.mo73568r1()) {
                c16524w = new C16524w((int) interfaceC15635dMo73562t1.getLong(iM76545c), ((int) interfaceC15635dMo73562t1.getLong(iM76545c2)) != 0, interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.getLong(iM76545c4), interfaceC15635dMo73562t1.mo73565a1(iM76545c5), (int) interfaceC15635dMo73562t1.getLong(iM76545c6), (int) interfaceC15635dMo73562t1.getLong(iM76545c7), (int) interfaceC15635dMo73562t1.getLong(iM76545c8), (int) interfaceC15635dMo73562t1.getLong(iM76545c9), (int) interfaceC15635dMo73562t1.getLong(iM76545c10), (int) interfaceC15635dMo73562t1.getLong(iM76545c11), (int) interfaceC15635dMo73562t1.getLong(iM76545c12), (int) interfaceC15635dMo73562t1.getLong(iM76545c13), (int) interfaceC15635dMo73562t1.getLong(iM76545c14), (int) interfaceC15635dMo73562t1.getLong(iM76545c15), (int) interfaceC15635dMo73562t1.getLong(iM76545c16), (int) interfaceC15635dMo73562t1.getLong(iM76545c17));
            } else {
                c16524w = null;
            }
            return c16524w;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: j */
    public static C16524w m81866j(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        C16524w c16524w;
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "isWatch");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, AnalyticsConfig.RTD_START_TIME);
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "endTime");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "mac");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "mode");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "duration");
            int iM76545c8 = C14767k.m76545c(interfaceC15635dMo73562t1, "step");
            int iM76545c9 = C14767k.m76545c(interfaceC15635dMo73562t1, "distance");
            int iM76545c10 = C14767k.m76545c(interfaceC15635dMo73562t1, "calories");
            int iM76545c11 = C14767k.m76545c(interfaceC15635dMo73562t1, "sportTime");
            int iM76545c12 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgSpeed");
            int iM76545c13 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgPace");
            int iM76545c14 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgCadence");
            int iM76545c15 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgStride");
            int iM76545c16 = C14767k.m76545c(interfaceC15635dMo73562t1, "maxHeartRate");
            int iM76545c17 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgHeartRate");
            if (interfaceC15635dMo73562t1.mo73568r1()) {
                c16524w = new C16524w((int) interfaceC15635dMo73562t1.getLong(iM76545c), ((int) interfaceC15635dMo73562t1.getLong(iM76545c2)) != 0, interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.getLong(iM76545c4), interfaceC15635dMo73562t1.mo73565a1(iM76545c5), (int) interfaceC15635dMo73562t1.getLong(iM76545c6), (int) interfaceC15635dMo73562t1.getLong(iM76545c7), (int) interfaceC15635dMo73562t1.getLong(iM76545c8), (int) interfaceC15635dMo73562t1.getLong(iM76545c9), (int) interfaceC15635dMo73562t1.getLong(iM76545c10), (int) interfaceC15635dMo73562t1.getLong(iM76545c11), (int) interfaceC15635dMo73562t1.getLong(iM76545c12), (int) interfaceC15635dMo73562t1.getLong(iM76545c13), (int) interfaceC15635dMo73562t1.getLong(iM76545c14), (int) interfaceC15635dMo73562t1.getLong(iM76545c15), (int) interfaceC15635dMo73562t1.getLong(iM76545c16), (int) interfaceC15635dMo73562t1.getLong(iM76545c17));
            } else {
                c16524w = null;
            }
            return c16524w;
        } finally {
            interfaceC15635dMo73562t1.close();
        }
    }

    /* JADX INFO: renamed from: k */
    public static List m81867k(String str, String str2, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, j10);
            interfaceC15635dMo73562t1.mo73567i(3, j11);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "isWatch");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, AnalyticsConfig.RTD_START_TIME);
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "endTime");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "mac");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "mode");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "duration");
            int iM76545c8 = C14767k.m76545c(interfaceC15635dMo73562t1, "step");
            int iM76545c9 = C14767k.m76545c(interfaceC15635dMo73562t1, "distance");
            int iM76545c10 = C14767k.m76545c(interfaceC15635dMo73562t1, "calories");
            int iM76545c11 = C14767k.m76545c(interfaceC15635dMo73562t1, "sportTime");
            int iM76545c12 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgSpeed");
            int iM76545c13 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgPace");
            int iM76545c14 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgCadence");
            int iM76545c15 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgStride");
            int iM76545c16 = C14767k.m76545c(interfaceC15635dMo73562t1, "maxHeartRate");
            int iM76545c17 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgHeartRate");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                int i10 = iM76545c13;
                int i11 = iM76545c14;
                int i12 = (int) interfaceC15635dMo73562t1.getLong(iM76545c);
                boolean z10 = ((int) interfaceC15635dMo73562t1.getLong(iM76545c2)) != 0;
                int i13 = iM76545c;
                int i14 = iM76545c2;
                int i15 = iM76545c3;
                int i16 = iM76545c4;
                int i17 = iM76545c15;
                int i18 = iM76545c16;
                int i19 = iM76545c17;
                arrayList.add(new C16524w(i12, z10, interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.getLong(iM76545c4), interfaceC15635dMo73562t1.mo73565a1(iM76545c5), (int) interfaceC15635dMo73562t1.getLong(iM76545c6), (int) interfaceC15635dMo73562t1.getLong(iM76545c7), (int) interfaceC15635dMo73562t1.getLong(iM76545c8), (int) interfaceC15635dMo73562t1.getLong(iM76545c9), (int) interfaceC15635dMo73562t1.getLong(iM76545c10), (int) interfaceC15635dMo73562t1.getLong(iM76545c11), (int) interfaceC15635dMo73562t1.getLong(iM76545c12), (int) interfaceC15635dMo73562t1.getLong(i10), (int) interfaceC15635dMo73562t1.getLong(i11), (int) interfaceC15635dMo73562t1.getLong(i17), (int) interfaceC15635dMo73562t1.getLong(i18), (int) interfaceC15635dMo73562t1.getLong(i19)));
                iM76545c14 = i11;
                iM76545c15 = i17;
                iM76545c16 = i18;
                iM76545c17 = i19;
                iM76545c2 = i14;
                iM76545c3 = i15;
                iM76545c13 = i10;
                iM76545c = i13;
                iM76545c4 = i16;
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: l */
    public static C20221e0 m81868l(C16084h5 c16084h5, C16524w c16524w, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16084h5.f84949b.m6499d(interfaceC15633b, c16524w);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: m */
    public static C20221e0 m81869m(C16084h5 c16084h5, C16524w c16524w, InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        c16084h5.f84950c.m6486c(interfaceC15633b, c16524w);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: n */
    public static List m81870n(String str, String str2, int i10, long j10, long j11, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1(str);
        try {
            interfaceC15635dMo73562t1.mo73563G(1, str2);
            interfaceC15635dMo73562t1.mo73567i(2, i10);
            interfaceC15635dMo73562t1.mo73567i(3, j10);
            interfaceC15635dMo73562t1.mo73567i(4, j11);
            int iM76545c = C14767k.m76545c(interfaceC15635dMo73562t1, "id");
            int iM76545c2 = C14767k.m76545c(interfaceC15635dMo73562t1, "isWatch");
            int iM76545c3 = C14767k.m76545c(interfaceC15635dMo73562t1, AnalyticsConfig.RTD_START_TIME);
            int iM76545c4 = C14767k.m76545c(interfaceC15635dMo73562t1, "endTime");
            int iM76545c5 = C14767k.m76545c(interfaceC15635dMo73562t1, "mac");
            int iM76545c6 = C14767k.m76545c(interfaceC15635dMo73562t1, "mode");
            int iM76545c7 = C14767k.m76545c(interfaceC15635dMo73562t1, "duration");
            int iM76545c8 = C14767k.m76545c(interfaceC15635dMo73562t1, "step");
            int iM76545c9 = C14767k.m76545c(interfaceC15635dMo73562t1, "distance");
            int iM76545c10 = C14767k.m76545c(interfaceC15635dMo73562t1, "calories");
            int iM76545c11 = C14767k.m76545c(interfaceC15635dMo73562t1, "sportTime");
            int iM76545c12 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgSpeed");
            int iM76545c13 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgPace");
            int iM76545c14 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgCadence");
            int iM76545c15 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgStride");
            int iM76545c16 = C14767k.m76545c(interfaceC15635dMo73562t1, "maxHeartRate");
            int iM76545c17 = C14767k.m76545c(interfaceC15635dMo73562t1, "avgHeartRate");
            ArrayList arrayList = new ArrayList();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                int i11 = iM76545c13;
                int i12 = iM76545c14;
                int i13 = (int) interfaceC15635dMo73562t1.getLong(iM76545c);
                boolean z10 = ((int) interfaceC15635dMo73562t1.getLong(iM76545c2)) != 0;
                int i14 = iM76545c;
                int i15 = iM76545c2;
                int i16 = iM76545c3;
                int i17 = iM76545c4;
                int i18 = iM76545c15;
                int i19 = iM76545c16;
                int i20 = iM76545c17;
                arrayList.add(new C16524w(i13, z10, interfaceC15635dMo73562t1.getLong(iM76545c3), interfaceC15635dMo73562t1.getLong(iM76545c4), interfaceC15635dMo73562t1.mo73565a1(iM76545c5), (int) interfaceC15635dMo73562t1.getLong(iM76545c6), (int) interfaceC15635dMo73562t1.getLong(iM76545c7), (int) interfaceC15635dMo73562t1.getLong(iM76545c8), (int) interfaceC15635dMo73562t1.getLong(iM76545c9), (int) interfaceC15635dMo73562t1.getLong(iM76545c10), (int) interfaceC15635dMo73562t1.getLong(iM76545c11), (int) interfaceC15635dMo73562t1.getLong(iM76545c12), (int) interfaceC15635dMo73562t1.getLong(i11), (int) interfaceC15635dMo73562t1.getLong(i12), (int) interfaceC15635dMo73562t1.getLong(i18), (int) interfaceC15635dMo73562t1.getLong(i19), (int) interfaceC15635dMo73562t1.getLong(i20)));
                iM76545c3 = i16;
                iM76545c13 = i11;
                iM76545c = i14;
                iM76545c4 = i17;
                iM76545c14 = i12;
                iM76545c15 = i18;
                iM76545c16 = i19;
                iM76545c17 = i20;
                iM76545c2 = i15;
            }
            interfaceC15635dMo73562t1.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC15635dMo73562t1.close();
            throw th2;
        }
    }

    @Override // ml.InterfaceC16021a5
    /* JADX INFO: renamed from: a */
    public Object mo81713a(final C16524w c16524w, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f84948a, false, true, new InterfaceC16567l() { // from class: ml.f5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16084h5.m81869m(this.f84885a, c16524w, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16021a5
    /* JADX INFO: renamed from: b */
    public InterfaceC2026d<C16524w> mo81714b(final String str, final long j10, final long j11) {
        str.getClass();
        final String str2 = "SELECT * FROM SportEntity WHERE mac = ? AND endTime BETWEEN ? AND ? ORDER BY endTime DESC LIMIT 1";
        return C13861k.m73575a(this.f84948a, false, new String[]{"SportEntity"}, new InterfaceC16567l() { // from class: ml.c5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16084h5.m81866j(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        });
    }

    @Override // ml.InterfaceC16021a5
    /* JADX INFO: renamed from: c */
    public Object mo81715c(C16524w c16524w, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76509e = C14758b.m76509e(this.f84948a, new d(c16524w, null), interfaceC2014e);
        return objM76509e == C2524c.m10689f() ? objM76509e : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16021a5
    /* JADX INFO: renamed from: d */
    public Object mo81716d(final String str, final long j10, final long j11, InterfaceC2014e<? super List<C16524w>> interfaceC2014e) {
        final String str2 = "SELECT * FROM SportEntity WHERE mac = ? AND endTime BETWEEN ? AND ? ORDER BY endTime DESC";
        return C14758b.m76510f(this.f84948a, true, false, new InterfaceC16567l() { // from class: ml.b5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16084h5.m81867k(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16021a5
    /* JADX INFO: renamed from: f */
    public Object mo81717f(final C16524w c16524w, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM76510f = C14758b.m76510f(this.f84948a, false, true, new InterfaceC16567l() { // from class: ml.e5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16084h5.m81868l(this.f84867a, c16524w, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
        return objM76510f == C2524c.m10689f() ? objM76510f : C20221e0.f100007a;
    }

    @Override // ml.InterfaceC16021a5
    /* JADX INFO: renamed from: g */
    public Object mo81718g(final String str, final long j10, final long j11, InterfaceC2014e<? super C16524w> interfaceC2014e) {
        final String str2 = "SELECT * FROM SportEntity WHERE mac = ? AND startTime = ? AND endTime = ?";
        return C14758b.m76510f(this.f84948a, true, false, new InterfaceC16567l() { // from class: ml.d5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16084h5.m81865i(str2, str, j10, j11, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    @Override // ml.InterfaceC16021a5
    /* JADX INFO: renamed from: h */
    public Object mo81719h(final String str, final int i10, final long j10, final long j11, InterfaceC2014e<? super List<C16524w>> interfaceC2014e) {
        final String str2 = "SELECT * FROM SportEntity WHERE mac = ? AND mode = ? AND endTime BETWEEN ? AND ? ORDER BY endTime DESC";
        return C14758b.m76510f(this.f84948a, true, false, new InterfaceC16567l() { // from class: ml.g5
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16084h5.m81870n(str2, str, i10, j10, j11, (InterfaceC15633b) obj);
            }
        }, interfaceC2014e);
    }

    /* JADX INFO: renamed from: ml.h5$c */
    public static final class c {
        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15538d<?>> m81874a() {
            return C20803r.m97725l();
        }

        public c() {
        }
    }
}
