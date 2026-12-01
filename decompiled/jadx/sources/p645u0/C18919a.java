package p645u0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: u0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C18919a {

    /* JADX INFO: renamed from: k */
    public static final a f96132k = new a(null);

    /* JADX INFO: renamed from: a */
    public final Context f96133a;

    /* JADX INFO: renamed from: b */
    public final int f96134b;

    /* JADX INFO: renamed from: c */
    public final int f96135c;

    /* JADX INFO: renamed from: d */
    public final b f96136d;

    /* JADX INFO: renamed from: e */
    public boolean f96137e;

    /* JADX INFO: renamed from: f */
    public boolean f96138f;

    /* JADX INFO: renamed from: g */
    public float f96139g;

    /* JADX INFO: renamed from: h */
    public float f96140h;

    /* JADX INFO: renamed from: i */
    public int f96141i;

    /* JADX INFO: renamed from: j */
    public GestureDetector f96142j;

    /* JADX INFO: renamed from: u0.a$b */
    public interface b {
    }

    /* JADX INFO: renamed from: u0.a$c */
    public static final class c extends GestureDetector.SimpleOnGestureListener {
        public c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            motionEvent.getClass();
            C18919a.this.f96139g = motionEvent.getX();
            C18919a.this.f96140h = motionEvent.getY();
            C18919a.this.f96141i = 1;
            return true;
        }
    }

    @SuppressLint({"ExecutorRegistration"})
    public C18919a(Context context, int i10, int i11, b bVar) {
        context.getClass();
        bVar.getClass();
        this.f96133a = context;
        this.f96134b = i10;
        this.f96135c = i11;
        this.f96136d = bVar;
        this.f96137e = true;
        this.f96138f = true;
        this.f96142j = new GestureDetector(context, new c());
    }

    /* JADX INFO: renamed from: u0.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"ExecutorRegistration"})
    public C18919a(Context context, b bVar) {
        this(context, 0, 0, bVar, 6, null);
        context.getClass();
        bVar.getClass();
    }

    public /* synthetic */ C18919a(Context context, int i10, int i11, b bVar, int i12, C15509j c15509j) {
        this(context, (i12 & 2) != 0 ? ViewConfiguration.get(context).getScaledTouchSlop() * 2 : i10, (i12 & 4) != 0 ? 0 : i11, bVar);
    }
}
