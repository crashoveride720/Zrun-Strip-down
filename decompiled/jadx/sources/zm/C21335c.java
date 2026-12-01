package zm;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.zijun.zrun.R;
import java.util.List;
import p402j1.C14715a;

/* JADX INFO: renamed from: zm.c */
/* JADX INFO: loaded from: classes5.dex */
public class C21335c extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    public Context f103284a;

    /* JADX INFO: renamed from: b */
    public List<C21337d> f103285b;

    /* JADX INFO: renamed from: c */
    public int f103286c = -1;

    /* JADX INFO: renamed from: d */
    public int f103287d = -1;

    /* JADX INFO: renamed from: e */
    public int f103288e = -1;

    /* JADX INFO: renamed from: f */
    public InterfaceC21331a f103289f;

    /* JADX INFO: renamed from: zm.c$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f103290a;

        static {
            int[] iArr = new int[C21337d.a.values().length];
            f103290a = iArr;
            try {
                iArr[C21337d.a.SAFE_PERIOD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f103290a[C21337d.a.MENSTRUAL_PERIOD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f103290a[C21337d.a.OVULATION_PERIOD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f103290a[C21337d.a.OVULATION_DATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: zm.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public TextView f103291a;
    }

    public C21335c(Context context, List<C21337d> list, InterfaceC21331a interfaceC21331a) {
        this.f103284a = context;
        this.f103285b = list;
        this.f103289f = interfaceC21331a;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m99426b(C21337d c21337d, View view) {
        this.f103286c = c21337d.m99429a();
        this.f103287d = c21337d.m99431c();
        this.f103288e = c21337d.m99433e();
        notifyDataSetChanged();
        InterfaceC21331a interfaceC21331a = this.f103289f;
        if (interfaceC21331a != null) {
            interfaceC21331a.mo99424a(this.f103286c, c21337d);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m99427c(TextView textView, C21337d.a aVar, boolean z10, boolean z11) {
        int iM76421b;
        int iM76421b2;
        int iM76421b3 = C14715a.m76421b(this.f103284a, R.color.transparent);
        int i10 = a.f103290a[aVar.ordinal()];
        if (i10 == 1) {
            iM76421b = C14715a.m76421b(this.f103284a, android.R.color.transparent);
            iM76421b2 = C14715a.m76421b(this.f103284a, R.color.black);
        } else if (i10 == 2) {
            iM76421b = C14715a.m76421b(this.f103284a, R.color.menstrual_period);
            iM76421b2 = C14715a.m76421b(this.f103284a, R.color.black);
        } else if (i10 == 3 || i10 == 4) {
            iM76421b = C14715a.m76421b(this.f103284a, R.color.ovulation_period);
            iM76421b2 = C14715a.m76421b(this.f103284a, R.color.black);
        } else {
            iM76421b = C14715a.m76421b(this.f103284a, android.R.color.transparent);
            iM76421b2 = C14715a.m76421b(this.f103284a, R.color.black);
        }
        if (z10) {
            iM76421b3 = C14715a.m76421b(this.f103284a, R.color.border_selected);
            iM76421b2 = C14715a.m76421b(this.f103284a, R.color.border_selected);
        }
        if (z11) {
            iM76421b2 = C14715a.m76421b(this.f103284a, R.color.border_today);
        }
        GradientDrawable gradientDrawable = (GradientDrawable) C14715a.m76423d(this.f103284a, R.drawable.uf_mensa0_circle_background);
        gradientDrawable.setColor(iM76421b);
        gradientDrawable.setStroke(3, iM76421b3);
        textView.setTextColor(iM76421b2);
        textView.setBackground(gradientDrawable);
    }

    /* JADX INFO: renamed from: d */
    public void m99428d(List<C21337d> list) {
        this.f103285b = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f103285b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        return this.f103285b.get(i10);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        b bVar;
        boolean z10 = false;
        if (view == null) {
            view = LayoutInflater.from(this.f103284a).inflate(R.layout.uf_mensa0_item_calendar_day, viewGroup, false);
            bVar = new b();
            bVar.f103291a = (TextView) view.findViewById(R.id.day_text);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        final C21337d c21337d = this.f103285b.get(i10);
        if (c21337d.m99432d() == C21337d.a.HEADER) {
            bVar.f103291a.setText(c21337d.m99430b());
            bVar.f103291a.setBackground(null);
            bVar.f103291a.setTextSize(12.0f);
            bVar.f103291a.setTextColor(C14715a.m76421b(this.f103284a, R.color.black));
            return view;
        }
        bVar.f103291a.setText(String.valueOf(c21337d.m99429a()));
        TextView textView = bVar.f103291a;
        C21337d.a aVarM99432d = c21337d.m99432d();
        if (c21337d.m99429a() == this.f103286c && c21337d.m99431c() == this.f103287d && c21337d.m99433e() == this.f103288e) {
            z10 = true;
        }
        m99427c(textView, aVarM99432d, z10, c21337d.m99435g());
        if (!c21337d.m99434f()) {
            bVar.f103291a.setTextColor(C14715a.m76421b(this.f103284a, R.color.text_grey_02));
        }
        bVar.f103291a.setOnClickListener(new View.OnClickListener() { // from class: zm.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f103281a.m99426b(c21337d, view2);
            }
        });
        return view;
    }
}
