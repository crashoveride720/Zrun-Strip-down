package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway;

import android.widget.ImageView;
import com.baidu.navisdk.embed.C4662R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C6882g {

    /* JADX INFO: renamed from: a */
    public static final a f32871a = new a(null);

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.g$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        List<d> mo35702a();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.g$c */
    public static final class c implements b {

        /* JADX INFO: renamed from: a */
        private final List<d> f32872a;

        public c() {
            ArrayList arrayList = new ArrayList();
            this.f32872a = arrayList;
            d.a aVar = d.f32873d;
            arrayList.add(aVar.m35706a(8));
            arrayList.add(aVar.m35706a(1));
            arrayList.add(aVar.m35706a(2));
            arrayList.add(aVar.m35706a(64));
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.C6882g.b
        /* JADX INFO: renamed from: a */
        public List<d> mo35702a() {
            return this.f32872a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.g$e */
    public static final class e implements b {

        /* JADX INFO: renamed from: a */
        private final List<d> f32877a;

        public e() {
            ArrayList arrayList = new ArrayList();
            this.f32877a = arrayList;
            d.a aVar = d.f32873d;
            arrayList.add(aVar.m35706a(2));
            arrayList.add(aVar.m35706a(8));
            arrayList.add(aVar.m35706a(1));
            arrayList.add(aVar.m35706a(64));
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.C6882g.b
        /* JADX INFO: renamed from: a */
        public List<d> mo35702a() {
            return this.f32877a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.g$d */
    public static final class d {

        /* JADX INFO: renamed from: d */
        public static final a f32873d = new a(null);

        /* JADX INFO: renamed from: a */
        private final int f32874a;

        /* JADX INFO: renamed from: b */
        private final int f32875b;

        /* JADX INFO: renamed from: c */
        private final int f32876c;

        public d(int i10, int i11, int i12) {
            this.f32874a = i10;
            this.f32875b = i11;
            this.f32876c = i12;
        }

        /* JADX INFO: renamed from: a */
        public final int m35703a() {
            return this.f32875b;
        }

        /* JADX INFO: renamed from: b */
        public final int m35704b() {
            return this.f32876c;
        }

        /* JADX INFO: renamed from: c */
        public final int m35705c() {
            return this.f32874a;
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.g$d$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final d m35706a(int i10) {
                if (i10 == 1) {
                    return new d(i10, C4662R.drawable.bnav_service_icon_gas_station, C4662R.drawable.bnav_service_icon_gas_station_no);
                }
                if (i10 == 2) {
                    return new d(i10, C4662R.drawable.bnav_service_icon_charge, C4662R.drawable.bnav_service_icon_charge_no);
                }
                if (i10 == 8) {
                    return new d(i10, C4662R.drawable.bnav_service_icon_park, C4662R.drawable.bnav_service_icon_park_no);
                }
                if (i10 != 64) {
                    return null;
                }
                return new d(i10, C4662R.drawable.bnav_service_icon_wc, C4662R.drawable.bnav_service_icon_wc_no);
            }

            private a() {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.g$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m35701a(List<Integer> list, List<? extends ImageView> list2, b bVar) {
            list.getClass();
            list2.getClass();
            bVar.getClass();
            int size = list2.size();
            for (int i10 = 0; i10 < size; i10++) {
                ImageView imageView = list2.get(i10);
                d dVar = bVar.mo35702a().get(i10);
                if (dVar != null) {
                    imageView.setImageResource(list.contains(Integer.valueOf(dVar.m35705c())) ? dVar.m35703a() : dVar.m35704b());
                }
            }
        }

        private a() {
        }
    }
}
