package p717x1;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: x1.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19824c extends AbstractC19822a {

    /* JADX INFO: renamed from: i */
    public int f98637i;

    /* JADX INFO: renamed from: j */
    public int f98638j;

    /* JADX INFO: renamed from: k */
    public LayoutInflater f98639k;

    @Deprecated
    public AbstractC19824c(Context context, int i10, Cursor cursor, boolean z10) {
        super(context, cursor, z10);
        this.f98638j = i10;
        this.f98637i = i10;
        this.f98639k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // p717x1.AbstractC19822a
    /* JADX INFO: renamed from: f */
    public View mo94492f(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f98639k.inflate(this.f98638j, viewGroup, false);
    }

    @Override // p717x1.AbstractC19822a
    /* JADX INFO: renamed from: g */
    public View mo2732g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f98639k.inflate(this.f98637i, viewGroup, false);
    }
}
