package p717x1;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import com.google.gson.C10590a;
import com.umeng.analytics.pro.C11811bx;
import p614rp.C18248r0;

/* JADX INFO: renamed from: x1.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19822a extends BaseAdapter implements Filterable, C19823b.a {

    /* JADX INFO: renamed from: a */
    public boolean f98626a;

    /* JADX INFO: renamed from: b */
    public boolean f98627b;

    /* JADX INFO: renamed from: c */
    public Cursor f98628c;

    /* JADX INFO: renamed from: d */
    public Context f98629d;

    /* JADX INFO: renamed from: e */
    public int f98630e;

    /* JADX INFO: renamed from: f */
    public a f98631f;

    /* JADX INFO: renamed from: g */
    public DataSetObserver f98632g;

    /* JADX INFO: renamed from: h */
    public C19823b f98633h;

    /* JADX INFO: renamed from: x1.a$a */
    public class a extends ContentObserver {
        public a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            AbstractC19822a.this.m94493h();
        }
    }

    /* JADX INFO: renamed from: x1.a$b */
    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            AbstractC19822a abstractC19822a = AbstractC19822a.this;
            abstractC19822a.f98626a = true;
            abstractC19822a.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            AbstractC19822a abstractC19822a = AbstractC19822a.this;
            abstractC19822a.f98626a = false;
            abstractC19822a.notifyDataSetInvalidated();
        }
    }

    public AbstractC19822a(Context context, Cursor cursor, boolean z10) {
        m94491e(context, cursor, z10 ? 1 : 2);
    }

    /* JADX INFO: renamed from: a */
    public void mo2729a(Cursor cursor) {
        Cursor cursorM94494i = m94494i(cursor);
        if (cursorM94494i != null) {
            cursorM94494i.close();
        }
    }

    @Override // p717x1.C19823b.a
    /* JADX INFO: renamed from: c */
    public Cursor mo94490c() {
        return this.f98628c;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo2731d(View view, Context context, Cursor cursor);

    /* JADX INFO: renamed from: e */
    public void m94491e(Context context, Cursor cursor, int i10) {
        if ((i10 & 1) == 1) {
            i10 |= 2;
            this.f98627b = true;
        } else {
            this.f98627b = false;
        }
        boolean z10 = cursor != null;
        this.f98628c = cursor;
        this.f98626a = z10;
        this.f98629d = context;
        this.f98630e = z10 ? cursor.getColumnIndexOrThrow(C11811bx.f67178d) : -1;
        if ((i10 & 2) == 2) {
            this.f98631f = new a();
            this.f98632g = new b();
        } else {
            this.f98631f = null;
            this.f98632g = null;
        }
        if (z10) {
            a aVar = this.f98631f;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f98632g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract View mo94492f(Context context, Cursor cursor, ViewGroup viewGroup);

    /* JADX INFO: renamed from: g */
    public abstract View mo2732g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f98626a || (cursor = this.f98628c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f98626a) {
            return null;
        }
        this.f98628c.moveToPosition(i10);
        if (view == null) {
            view = mo94492f(this.f98629d, this.f98628c, viewGroup);
        }
        mo2731d(view, this.f98629d, this.f98628c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f98633h == null) {
            this.f98633h = new C19823b(this);
        }
        return this.f98633h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        Cursor cursor;
        if (!this.f98626a || (cursor = this.f98628c) == null) {
            return null;
        }
        cursor.moveToPosition(i10);
        return this.f98628c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        Cursor cursor;
        if (this.f98626a && (cursor = this.f98628c) != null && cursor.moveToPosition(i10)) {
            return this.f98628c.getLong(this.f98630e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f98626a) {
            C18248r0.m88772a("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.f98628c.moveToPosition(i10)) {
            C10590a.m61652a("couldn't move cursor to position ", i10);
            return null;
        }
        if (view == null) {
            view = mo2732g(this.f98629d, this.f98628c, viewGroup);
        }
        mo2731d(view, this.f98629d, this.f98628c);
        return view;
    }

    /* JADX INFO: renamed from: h */
    public void m94493h() {
        Cursor cursor;
        if (!this.f98627b || (cursor = this.f98628c) == null || cursor.isClosed()) {
            return;
        }
        this.f98626a = this.f98628c.requery();
    }

    /* JADX INFO: renamed from: i */
    public Cursor m94494i(Cursor cursor) {
        Cursor cursor2 = this.f98628c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            a aVar = this.f98631f;
            if (aVar != null) {
                cursor2.unregisterContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f98632g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f98628c = cursor;
        if (cursor == null) {
            this.f98630e = -1;
            this.f98626a = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        a aVar2 = this.f98631f;
        if (aVar2 != null) {
            cursor.registerContentObserver(aVar2);
        }
        DataSetObserver dataSetObserver2 = this.f98632g;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.f98630e = cursor.getColumnIndexOrThrow(C11811bx.f67178d);
        this.f98626a = true;
        notifyDataSetChanged();
        return cursor2;
    }
}
