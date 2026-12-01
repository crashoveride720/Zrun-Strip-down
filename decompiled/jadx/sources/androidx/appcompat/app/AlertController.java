package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.C0762c1;
import androidx.core.widget.NestedScrollView;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes.dex */
public class AlertController {

    /* JADX INFO: renamed from: A */
    public NestedScrollView f1687A;

    /* JADX INFO: renamed from: C */
    public Drawable f1689C;

    /* JADX INFO: renamed from: D */
    public ImageView f1690D;

    /* JADX INFO: renamed from: E */
    public TextView f1691E;

    /* JADX INFO: renamed from: F */
    public TextView f1692F;

    /* JADX INFO: renamed from: G */
    public View f1693G;

    /* JADX INFO: renamed from: H */
    public ListAdapter f1694H;

    /* JADX INFO: renamed from: J */
    public int f1696J;

    /* JADX INFO: renamed from: K */
    public int f1697K;

    /* JADX INFO: renamed from: L */
    public int f1698L;

    /* JADX INFO: renamed from: M */
    public int f1699M;

    /* JADX INFO: renamed from: N */
    public int f1700N;

    /* JADX INFO: renamed from: O */
    public int f1701O;

    /* JADX INFO: renamed from: P */
    public boolean f1702P;

    /* JADX INFO: renamed from: R */
    public Handler f1704R;

    /* JADX INFO: renamed from: a */
    public final Context f1706a;

    /* JADX INFO: renamed from: b */
    public final DialogC0521p f1707b;

    /* JADX INFO: renamed from: c */
    public final Window f1708c;

    /* JADX INFO: renamed from: d */
    public final int f1709d;

    /* JADX INFO: renamed from: e */
    public CharSequence f1710e;

    /* JADX INFO: renamed from: f */
    public CharSequence f1711f;

    /* JADX INFO: renamed from: g */
    public ListView f1712g;

    /* JADX INFO: renamed from: h */
    public View f1713h;

    /* JADX INFO: renamed from: i */
    public int f1714i;

    /* JADX INFO: renamed from: j */
    public int f1715j;

    /* JADX INFO: renamed from: k */
    public int f1716k;

    /* JADX INFO: renamed from: l */
    public int f1717l;

    /* JADX INFO: renamed from: m */
    public int f1718m;

    /* JADX INFO: renamed from: o */
    public Button f1720o;

    /* JADX INFO: renamed from: p */
    public CharSequence f1721p;

    /* JADX INFO: renamed from: q */
    public Message f1722q;

    /* JADX INFO: renamed from: r */
    public Drawable f1723r;

    /* JADX INFO: renamed from: s */
    public Button f1724s;

    /* JADX INFO: renamed from: t */
    public CharSequence f1725t;

    /* JADX INFO: renamed from: u */
    public Message f1726u;

    /* JADX INFO: renamed from: v */
    public Drawable f1727v;

    /* JADX INFO: renamed from: w */
    public Button f1728w;

    /* JADX INFO: renamed from: x */
    public CharSequence f1729x;

    /* JADX INFO: renamed from: y */
    public Message f1730y;

    /* JADX INFO: renamed from: z */
    public Drawable f1731z;

    /* JADX INFO: renamed from: n */
    public boolean f1719n = false;

    /* JADX INFO: renamed from: B */
    public int f1688B = 0;

    /* JADX INFO: renamed from: I */
    public int f1695I = -1;

    /* JADX INFO: renamed from: Q */
    public int f1703Q = 0;

    /* JADX INFO: renamed from: S */
    public final View.OnClickListener f1705S = new ViewOnClickListenerC0482a();

    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: a */
        public final int f1732a;

        /* JADX INFO: renamed from: b */
        public final int f1733b;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RecycleListView);
            this.f1733b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.RecycleListView_paddingBottomNoButtons, -1);
            this.f1732a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.RecycleListView_paddingTopNoTitle, -1);
        }

        /* JADX INFO: renamed from: a */
        public void m1785a(boolean z10, boolean z11) {
            if (z11 && z10) {
                return;
            }
            setPadding(getPaddingLeft(), z10 ? getPaddingTop() : this.f1732a, getPaddingRight(), z11 ? getPaddingBottom() : this.f1733b);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$a */
    public class ViewOnClickListenerC0482a implements View.OnClickListener {
        public ViewOnClickListenerC0482a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            if (view == alertController.f1720o && (message3 = alertController.f1722q) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view != alertController.f1724s || (message2 = alertController.f1726u) == null) {
                messageObtain = (view != alertController.f1728w || (message = alertController.f1730y) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f1704R.obtainMessage(1, alertController2.f1707b).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b */
    public static class C0483b {

        /* JADX INFO: renamed from: A */
        public int f1735A;

        /* JADX INFO: renamed from: B */
        public int f1736B;

        /* JADX INFO: renamed from: C */
        public int f1737C;

        /* JADX INFO: renamed from: D */
        public int f1738D;

        /* JADX INFO: renamed from: F */
        public boolean[] f1740F;

        /* JADX INFO: renamed from: G */
        public boolean f1741G;

        /* JADX INFO: renamed from: H */
        public boolean f1742H;

        /* JADX INFO: renamed from: J */
        public DialogInterface.OnMultiChoiceClickListener f1744J;

        /* JADX INFO: renamed from: K */
        public Cursor f1745K;

        /* JADX INFO: renamed from: L */
        public String f1746L;

        /* JADX INFO: renamed from: M */
        public String f1747M;

        /* JADX INFO: renamed from: N */
        public AdapterView.OnItemSelectedListener f1748N;

        /* JADX INFO: renamed from: a */
        public final Context f1750a;

        /* JADX INFO: renamed from: b */
        public final LayoutInflater f1751b;

        /* JADX INFO: renamed from: d */
        public Drawable f1753d;

        /* JADX INFO: renamed from: f */
        public CharSequence f1755f;

        /* JADX INFO: renamed from: g */
        public View f1756g;

        /* JADX INFO: renamed from: h */
        public CharSequence f1757h;

        /* JADX INFO: renamed from: i */
        public CharSequence f1758i;

        /* JADX INFO: renamed from: j */
        public Drawable f1759j;

        /* JADX INFO: renamed from: k */
        public DialogInterface.OnClickListener f1760k;

        /* JADX INFO: renamed from: l */
        public CharSequence f1761l;

        /* JADX INFO: renamed from: m */
        public Drawable f1762m;

        /* JADX INFO: renamed from: n */
        public DialogInterface.OnClickListener f1763n;

        /* JADX INFO: renamed from: o */
        public CharSequence f1764o;

        /* JADX INFO: renamed from: p */
        public Drawable f1765p;

        /* JADX INFO: renamed from: q */
        public DialogInterface.OnClickListener f1766q;

        /* JADX INFO: renamed from: s */
        public DialogInterface.OnCancelListener f1768s;

        /* JADX INFO: renamed from: t */
        public DialogInterface.OnDismissListener f1769t;

        /* JADX INFO: renamed from: u */
        public DialogInterface.OnKeyListener f1770u;

        /* JADX INFO: renamed from: v */
        public CharSequence[] f1771v;

        /* JADX INFO: renamed from: w */
        public ListAdapter f1772w;

        /* JADX INFO: renamed from: x */
        public DialogInterface.OnClickListener f1773x;

        /* JADX INFO: renamed from: y */
        public int f1774y;

        /* JADX INFO: renamed from: z */
        public View f1775z;

        /* JADX INFO: renamed from: c */
        public int f1752c = 0;

        /* JADX INFO: renamed from: e */
        public int f1754e = 0;

        /* JADX INFO: renamed from: E */
        public boolean f1739E = false;

        /* JADX INFO: renamed from: I */
        public int f1743I = -1;

        /* JADX INFO: renamed from: O */
        public boolean f1749O = true;

        /* JADX INFO: renamed from: r */
        public boolean f1767r = true;

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$a */
        public class a extends ArrayAdapter<CharSequence> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecycleListView f1776a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, int i10, int i11, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i10, i11, charSequenceArr);
                this.f1776a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i10, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i10, view, viewGroup);
                boolean[] zArr = C0483b.this.f1740F;
                if (zArr != null && zArr[i10]) {
                    this.f1776a.setItemChecked(i10, true);
                }
                return view2;
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$b */
        public class b extends CursorAdapter {

            /* JADX INFO: renamed from: a */
            public final int f1778a;

            /* JADX INFO: renamed from: b */
            public final int f1779b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ RecycleListView f1780c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ AlertController f1781d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Context context, Cursor cursor, boolean z10, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z10);
                this.f1780c = recycleListView;
                this.f1781d = alertController;
                Cursor cursor2 = getCursor();
                this.f1778a = cursor2.getColumnIndexOrThrow(C0483b.this.f1746L);
                this.f1779b = cursor2.getColumnIndexOrThrow(C0483b.this.f1747M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f1778a));
                this.f1780c.setItemChecked(cursor.getPosition(), cursor.getInt(this.f1779b) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return C0483b.this.f1751b.inflate(this.f1781d.f1699M, viewGroup, false);
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$c */
        public class c implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AlertController f1783a;

            public c(AlertController alertController) {
                this.f1783a = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                C0483b.this.f1773x.onClick(this.f1783a.f1707b, i10);
                if (C0483b.this.f1742H) {
                    return;
                }
                this.f1783a.f1707b.dismiss();
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$b$d */
        public class d implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecycleListView f1785a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AlertController f1786b;

            public d(RecycleListView recycleListView, AlertController alertController) {
                this.f1785a = recycleListView;
                this.f1786b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                boolean[] zArr = C0483b.this.f1740F;
                if (zArr != null) {
                    zArr[i10] = this.f1785a.isItemChecked(i10);
                }
                C0483b.this.f1744J.onClick(this.f1786b.f1707b, i10, this.f1785a.isItemChecked(i10));
            }
        }

        public C0483b(Context context) {
            this.f1750a = context;
            this.f1751b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* JADX INFO: renamed from: a */
        public void m1786a(AlertController alertController) {
            AlertController alertController2;
            View view = this.f1756g;
            if (view != null) {
                alertController.m1771k(view);
            } else {
                CharSequence charSequence = this.f1755f;
                if (charSequence != null) {
                    alertController.m1776p(charSequence);
                }
                Drawable drawable = this.f1753d;
                if (drawable != null) {
                    alertController.m1773m(drawable);
                }
                int i10 = this.f1752c;
                if (i10 != 0) {
                    alertController.m1772l(i10);
                }
                int i11 = this.f1754e;
                if (i11 != 0) {
                    alertController.m1772l(alertController.m1763c(i11));
                }
            }
            CharSequence charSequence2 = this.f1757h;
            if (charSequence2 != null) {
                alertController.m1774n(charSequence2);
            }
            CharSequence charSequence3 = this.f1758i;
            if (charSequence3 == null && this.f1759j == null) {
                alertController2 = alertController;
            } else {
                alertController.m1770j(-1, charSequence3, this.f1760k, null, this.f1759j);
                alertController2 = alertController;
            }
            CharSequence charSequence4 = this.f1761l;
            if (charSequence4 != null || this.f1762m != null) {
                alertController2.m1770j(-2, charSequence4, this.f1763n, null, this.f1762m);
            }
            CharSequence charSequence5 = this.f1764o;
            if (charSequence5 != null || this.f1765p != null) {
                alertController2.m1770j(-3, charSequence5, this.f1766q, null, this.f1765p);
            }
            if (this.f1771v != null || this.f1745K != null || this.f1772w != null) {
                m1787b(alertController2);
            }
            View view2 = this.f1775z;
            if (view2 != null) {
                if (this.f1739E) {
                    alertController2.m1779s(view2, this.f1735A, this.f1736B, this.f1737C, this.f1738D);
                    return;
                } else {
                    alertController2.m1778r(view2);
                    return;
                }
            }
            int i12 = this.f1774y;
            if (i12 != 0) {
                alertController2.m1777q(i12);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m1787b(AlertController alertController) {
            C0483b c0483b;
            AlertController alertController2;
            ListAdapter c0485d;
            RecycleListView recycleListView = (RecycleListView) this.f1751b.inflate(alertController.f1698L, (ViewGroup) null);
            if (!this.f1741G) {
                c0483b = this;
                alertController2 = alertController;
                int i10 = c0483b.f1742H ? alertController2.f1700N : alertController2.f1701O;
                if (c0483b.f1745K != null) {
                    c0485d = new SimpleCursorAdapter(c0483b.f1750a, i10, c0483b.f1745K, new String[]{c0483b.f1746L}, new int[]{R.id.text1});
                } else {
                    c0485d = c0483b.f1772w;
                    if (c0485d == null) {
                        c0485d = new C0485d(c0483b.f1750a, i10, R.id.text1, c0483b.f1771v);
                    }
                }
            } else if (this.f1745K == null) {
                c0483b = this;
                c0485d = c0483b.new a(this.f1750a, alertController.f1699M, R.id.text1, this.f1771v, recycleListView);
                recycleListView = recycleListView;
                alertController2 = alertController;
            } else {
                c0483b = this;
                alertController2 = alertController;
                c0485d = c0483b.new b(c0483b.f1750a, c0483b.f1745K, false, recycleListView, alertController2);
            }
            alertController2.f1694H = c0485d;
            alertController2.f1695I = c0483b.f1743I;
            if (c0483b.f1773x != null) {
                recycleListView.setOnItemClickListener(new c(alertController2));
            } else if (c0483b.f1744J != null) {
                recycleListView.setOnItemClickListener(new d(recycleListView, alertController2));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = c0483b.f1748N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (c0483b.f1742H) {
                recycleListView.setChoiceMode(1);
            } else if (c0483b.f1741G) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.f1712g = recycleListView;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$c */
    public static final class HandlerC0484c extends Handler {

        /* JADX INFO: renamed from: a */
        public WeakReference<DialogInterface> f1788a;

        public HandlerC0484c(DialogInterface dialogInterface) {
            this.f1788a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f1788a.get(), message.what);
            } else {
                if (i10 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AlertController$d */
    public static class C0485d extends ArrayAdapter<CharSequence> {
        public C0485d(Context context, int i10, int i11, CharSequence[] charSequenceArr) {
            super(context, i10, i11, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, DialogC0521p dialogC0521p, Window window) {
        this.f1706a = context;
        this.f1707b = dialogC0521p;
        this.f1708c = window;
        this.f1704R = new HandlerC0484c(dialogC0521p);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R$styleable.AlertDialog, R$attr.alertDialogStyle, 0);
        this.f1696J = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_android_layout, 0);
        this.f1697K = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_buttonPanelSideLayout, 0);
        this.f1698L = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_listLayout, 0);
        this.f1699M = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_multiChoiceItemLayout, 0);
        this.f1700N = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_singleChoiceItemLayout, 0);
        this.f1701O = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AlertDialog_listItemLayout, 0);
        this.f1702P = typedArrayObtainStyledAttributes.getBoolean(R$styleable.AlertDialog_showTitle, true);
        this.f1709d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.AlertDialog_buttonIconDimen, 0);
        typedArrayObtainStyledAttributes.recycle();
        dialogC0521p.m1991h(1);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1760a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (m1760a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m1761y(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.alertDialogCenterButtons, typedValue, true);
        return typedValue.data != 0;
    }

    /* JADX INFO: renamed from: b */
    public final void m1762b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: c */
    public int m1763c(int i10) {
        TypedValue typedValue = new TypedValue();
        this.f1706a.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX INFO: renamed from: d */
    public ListView m1764d() {
        return this.f1712g;
    }

    /* JADX INFO: renamed from: e */
    public void m1765e() {
        this.f1707b.setContentView(m1769i());
        m1784x();
    }

    /* JADX INFO: renamed from: f */
    public boolean m1766f(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f1687A;
        return nestedScrollView != null && nestedScrollView.executeKeyEvent(keyEvent);
    }

    /* JADX INFO: renamed from: g */
    public boolean m1767g(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f1687A;
        return nestedScrollView != null && nestedScrollView.executeKeyEvent(keyEvent);
    }

    /* JADX INFO: renamed from: h */
    public final ViewGroup m1768h(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* JADX INFO: renamed from: i */
    public final int m1769i() {
        int i10 = this.f1697K;
        return (i10 != 0 && this.f1703Q == 1) ? i10 : this.f1696J;
    }

    /* JADX INFO: renamed from: j */
    public void m1770j(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f1704R.obtainMessage(i10, onClickListener);
        }
        if (i10 == -3) {
            this.f1729x = charSequence;
            this.f1730y = message;
            this.f1731z = drawable;
        } else if (i10 == -2) {
            this.f1725t = charSequence;
            this.f1726u = message;
            this.f1727v = drawable;
        } else {
            if (i10 != -1) {
                C16412h0.m82600a("Button does not exist");
                return;
            }
            this.f1721p = charSequence;
            this.f1722q = message;
            this.f1723r = drawable;
        }
    }

    /* JADX INFO: renamed from: k */
    public void m1771k(View view) {
        this.f1693G = view;
    }

    /* JADX INFO: renamed from: l */
    public void m1772l(int i10) {
        this.f1689C = null;
        this.f1688B = i10;
        ImageView imageView = this.f1690D;
        if (imageView != null) {
            if (i10 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f1690D.setImageResource(this.f1688B);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void m1773m(Drawable drawable) {
        this.f1689C = drawable;
        this.f1688B = 0;
        ImageView imageView = this.f1690D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f1690D.setImageDrawable(drawable);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m1774n(CharSequence charSequence) {
        this.f1711f = charSequence;
        TextView textView = this.f1692F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m1775o(ViewGroup viewGroup, View view, int i10, int i11) {
        View viewFindViewById = this.f1708c.findViewById(R$id.scrollIndicatorUp);
        View viewFindViewById2 = this.f1708c.findViewById(R$id.scrollIndicatorDown);
        C0762c1.m3963F0(view, i10, i11);
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m1776p(CharSequence charSequence) {
        this.f1710e = charSequence;
        TextView textView = this.f1691E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m1777q(int i10) {
        this.f1713h = null;
        this.f1714i = i10;
        this.f1719n = false;
    }

    /* JADX INFO: renamed from: r */
    public void m1778r(View view) {
        this.f1713h = view;
        this.f1714i = 0;
        this.f1719n = false;
    }

    /* JADX INFO: renamed from: s */
    public void m1779s(View view, int i10, int i11, int i12, int i13) {
        this.f1713h = view;
        this.f1714i = 0;
        this.f1719n = true;
        this.f1715j = i10;
        this.f1716k = i11;
        this.f1717l = i12;
        this.f1718m = i13;
    }

    /* JADX INFO: renamed from: t */
    public final void m1780t(ViewGroup viewGroup) {
        int i10;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f1720o = button;
        button.setOnClickListener(this.f1705S);
        if (TextUtils.isEmpty(this.f1721p) && this.f1723r == null) {
            this.f1720o.setVisibility(8);
            i10 = 0;
        } else {
            this.f1720o.setText(this.f1721p);
            Drawable drawable = this.f1723r;
            if (drawable != null) {
                int i11 = this.f1709d;
                drawable.setBounds(0, 0, i11, i11);
                this.f1720o.setCompoundDrawables(this.f1723r, null, null, null);
            }
            this.f1720o.setVisibility(0);
            i10 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f1724s = button2;
        button2.setOnClickListener(this.f1705S);
        if (TextUtils.isEmpty(this.f1725t) && this.f1727v == null) {
            this.f1724s.setVisibility(8);
        } else {
            this.f1724s.setText(this.f1725t);
            Drawable drawable2 = this.f1727v;
            if (drawable2 != null) {
                int i12 = this.f1709d;
                drawable2.setBounds(0, 0, i12, i12);
                this.f1724s.setCompoundDrawables(this.f1727v, null, null, null);
            }
            this.f1724s.setVisibility(0);
            i10 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f1728w = button3;
        button3.setOnClickListener(this.f1705S);
        if (TextUtils.isEmpty(this.f1729x) && this.f1731z == null) {
            this.f1728w.setVisibility(8);
        } else {
            this.f1728w.setText(this.f1729x);
            Drawable drawable3 = this.f1731z;
            if (drawable3 != null) {
                int i13 = this.f1709d;
                drawable3.setBounds(0, 0, i13, i13);
                this.f1728w.setCompoundDrawables(this.f1731z, null, null, null);
            }
            this.f1728w.setVisibility(0);
            i10 |= 4;
        }
        if (m1761y(this.f1706a)) {
            if (i10 == 1) {
                m1762b(this.f1720o);
            } else if (i10 == 2) {
                m1762b(this.f1724s);
            } else if (i10 == 4) {
                m1762b(this.f1728w);
            }
        }
        if (i10 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    /* JADX INFO: renamed from: u */
    public final void m1781u(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f1708c.findViewById(R$id.scrollView);
        this.f1687A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f1687A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.f1692F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f1711f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f1687A.removeView(this.f1692F);
        if (this.f1712g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f1687A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.f1687A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f1712g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    /* JADX INFO: renamed from: v */
    public final void m1782v(ViewGroup viewGroup) {
        View viewInflate = this.f1713h;
        if (viewInflate == null) {
            viewInflate = this.f1714i != 0 ? LayoutInflater.from(this.f1706a).inflate(this.f1714i, viewGroup, false) : null;
        }
        boolean z10 = viewInflate != null;
        if (!z10 || !m1760a(viewInflate)) {
            this.f1708c.setFlags(131072, 131072);
        }
        if (!z10) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f1708c.findViewById(R$id.custom);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f1719n) {
            frameLayout.setPadding(this.f1715j, this.f1716k, this.f1717l, this.f1718m);
        }
        if (this.f1712g != null) {
            ((LinearLayout.LayoutParams) ((LinearLayoutCompat.C0577a) viewGroup.getLayoutParams())).weight = LlmConfig.TEMPERATURE_MIN;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m1783w(ViewGroup viewGroup) {
        if (this.f1693G != null) {
            viewGroup.addView(this.f1693G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f1708c.findViewById(R$id.title_template).setVisibility(8);
            return;
        }
        this.f1690D = (ImageView) this.f1708c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f1710e) || !this.f1702P) {
            this.f1708c.findViewById(R$id.title_template).setVisibility(8);
            this.f1690D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f1708c.findViewById(R$id.alertTitle);
        this.f1691E = textView;
        textView.setText(this.f1710e);
        int i10 = this.f1688B;
        if (i10 != 0) {
            this.f1690D.setImageResource(i10);
            return;
        }
        Drawable drawable = this.f1689C;
        if (drawable != null) {
            this.f1690D.setImageDrawable(drawable);
        } else {
            this.f1691E.setPadding(this.f1690D.getPaddingLeft(), this.f1690D.getPaddingTop(), this.f1690D.getPaddingRight(), this.f1690D.getPaddingBottom());
            this.f1690D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x */
    public final void m1784x() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f1708c.findViewById(R$id.parentPanel);
        View viewFindViewById4 = viewFindViewById3.findViewById(R$id.topPanel);
        View viewFindViewById5 = viewFindViewById3.findViewById(R$id.contentPanel);
        View viewFindViewById6 = viewFindViewById3.findViewById(R$id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(R$id.customPanel);
        m1782v(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(R$id.topPanel);
        View viewFindViewById8 = viewGroup.findViewById(R$id.contentPanel);
        View viewFindViewById9 = viewGroup.findViewById(R$id.buttonPanel);
        ViewGroup viewGroupM1768h = m1768h(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupM1768h2 = m1768h(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupM1768h3 = m1768h(viewFindViewById9, viewFindViewById6);
        m1781u(viewGroupM1768h2);
        m1780t(viewGroupM1768h3);
        m1783w(viewGroupM1768h);
        boolean z10 = viewGroup.getVisibility() != 8;
        boolean z11 = (viewGroupM1768h == null || viewGroupM1768h.getVisibility() == 8) ? 0 : 1;
        boolean z12 = (viewGroupM1768h3 == null || viewGroupM1768h3.getVisibility() == 8) ? false : true;
        if (!z12 && viewGroupM1768h2 != null && (viewFindViewById2 = viewGroupM1768h2.findViewById(R$id.textSpacerNoButtons)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z11 != 0) {
            NestedScrollView nestedScrollView = this.f1687A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f1711f == null && this.f1712g == null) ? null : viewGroupM1768h.findViewById(R$id.titleDividerNoCustom);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupM1768h2 != null && (viewFindViewById = viewGroupM1768h2.findViewById(R$id.textSpacerNoTitle)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f1712g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).m1785a(z11, z12);
        }
        if (!z10) {
            View view = this.f1712g;
            if (view == null) {
                view = this.f1687A;
            }
            if (view != null) {
                m1775o(viewGroupM1768h2, view, z11 | (z12 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f1712g;
        if (listView2 == null || (listAdapter = this.f1694H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i10 = this.f1695I;
        if (i10 > -1) {
            listView2.setItemChecked(i10, true);
            listView2.setSelection(i10);
        }
    }
}
