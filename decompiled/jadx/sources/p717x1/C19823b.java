package p717x1;

import android.database.Cursor;
import android.widget.Filter;

/* JADX INFO: renamed from: x1.b */
/* JADX INFO: loaded from: classes.dex */
public class C19823b extends Filter {

    /* JADX INFO: renamed from: a */
    public a f98636a;

    /* JADX INFO: renamed from: x1.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo2729a(Cursor cursor);

        /* JADX INFO: renamed from: b */
        Cursor mo2730b(CharSequence charSequence);

        /* JADX INFO: renamed from: c */
        Cursor mo94490c();

        CharSequence convertToString(Cursor cursor);
    }

    public C19823b(a aVar) {
        this.f98636a = aVar;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f98636a.convertToString((Cursor) obj);
    }

    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorMo2730b = this.f98636a.mo2730b(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorMo2730b != null) {
            filterResults.count = cursorMo2730b.getCount();
            filterResults.values = cursorMo2730b;
            return filterResults;
        }
        filterResults.count = 0;
        filterResults.values = null;
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor cursorMo94490c = this.f98636a.mo94490c();
        Object obj = filterResults.values;
        if (obj == null || obj == cursorMo94490c) {
            return;
        }
        this.f98636a.mo2729a((Cursor) obj);
    }
}
