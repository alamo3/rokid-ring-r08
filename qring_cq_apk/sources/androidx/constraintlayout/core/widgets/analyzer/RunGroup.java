package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class RunGroup {
    public static int h;
    public WidgetRun c;
    public WidgetRun d;
    public int f;
    public int g;
    public int a = 0;
    public boolean b = false;
    public ArrayList e = new ArrayList();

    public RunGroup(WidgetRun widgetRun, int i) {
        this.c = null;
        this.d = null;
        int i2 = h;
        this.f = i2;
        h = i2 + 1;
        this.c = widgetRun;
        this.d = widgetRun;
        this.g = i;
    }

    private boolean defineTerminalWidget(WidgetRun widgetRun, int i) {
        DependencyNode dependencyNode;
        WidgetRun widgetRun2;
        DependencyNode dependencyNode2;
        WidgetRun widgetRun3;
        if (!widgetRun.b.g[i]) {
            return false;
        }
        for (Dependency dependency : widgetRun.h.k) {
            if ((dependency instanceof DependencyNode) && (widgetRun3 = (dependencyNode2 = (DependencyNode) dependency).d) != widgetRun && dependencyNode2 == widgetRun3.h) {
                if (widgetRun instanceof ChainRun) {
                    Iterator it = ((ChainRun) widgetRun).k.iterator();
                    while (it.hasNext()) {
                        defineTerminalWidget((WidgetRun) it.next(), i);
                    }
                } else if (!(widgetRun instanceof HelperReferences)) {
                    widgetRun.b.g[i] = false;
                }
                defineTerminalWidget(dependencyNode2.d, i);
            }
        }
        for (Dependency dependency2 : widgetRun.i.k) {
            if ((dependency2 instanceof DependencyNode) && (widgetRun2 = (dependencyNode = (DependencyNode) dependency2).d) != widgetRun && dependencyNode == widgetRun2.h) {
                if (widgetRun instanceof ChainRun) {
                    Iterator it2 = ((ChainRun) widgetRun).k.iterator();
                    while (it2.hasNext()) {
                        defineTerminalWidget((WidgetRun) it2.next(), i);
                    }
                } else if (!(widgetRun instanceof HelperReferences)) {
                    widgetRun.b.g[i] = false;
                }
                defineTerminalWidget(dependencyNode.d, i);
            }
        }
        return false;
    }

    private long traverseEnd(DependencyNode dependencyNode, long j) {
        WidgetRun widgetRun = dependencyNode.d;
        if (widgetRun instanceof HelperReferences) {
            return j;
        }
        int size = dependencyNode.k.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            Dependency dependency = (Dependency) dependencyNode.k.get(i);
            if (dependency instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dependency;
                if (dependencyNode2.d != widgetRun) {
                    jMin = Math.min(jMin, traverseEnd(dependencyNode2, ((long) dependencyNode2.f) + j));
                }
            }
        }
        if (dependencyNode != widgetRun.i) {
            return jMin;
        }
        long wrapDimension = j - widgetRun.getWrapDimension();
        return Math.min(Math.min(jMin, traverseEnd(widgetRun.h, wrapDimension)), wrapDimension - ((long) widgetRun.h.f));
    }

    private long traverseStart(DependencyNode dependencyNode, long j) {
        WidgetRun widgetRun = dependencyNode.d;
        if (widgetRun instanceof HelperReferences) {
            return j;
        }
        int size = dependencyNode.k.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            Dependency dependency = (Dependency) dependencyNode.k.get(i);
            if (dependency instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dependency;
                if (dependencyNode2.d != widgetRun) {
                    jMax = Math.max(jMax, traverseStart(dependencyNode2, ((long) dependencyNode2.f) + j));
                }
            }
        }
        if (dependencyNode != widgetRun.h) {
            return jMax;
        }
        long wrapDimension = j + widgetRun.getWrapDimension();
        return Math.max(Math.max(jMax, traverseStart(widgetRun.i, wrapDimension)), wrapDimension - ((long) widgetRun.i.f));
    }

    public void add(WidgetRun widgetRun) {
        this.e.add(widgetRun);
        this.d = widgetRun;
    }

    public long computeWrapSize(ConstraintWidgetContainer constraintWidgetContainer, int i) {
        long wrapDimension;
        int i2;
        WidgetRun widgetRun = this.c;
        if (widgetRun instanceof ChainRun) {
            if (((ChainRun) widgetRun).f != i) {
                return 0L;
            }
        } else if (i == 0) {
            if (!(widgetRun instanceof HorizontalWidgetRun)) {
                return 0L;
            }
        } else if (!(widgetRun instanceof VerticalWidgetRun)) {
            return 0L;
        }
        DependencyNode dependencyNode = (i == 0 ? constraintWidgetContainer.e : constraintWidgetContainer.f).h;
        DependencyNode dependencyNode2 = (i == 0 ? constraintWidgetContainer.e : constraintWidgetContainer.f).i;
        boolean zContains = widgetRun.h.l.contains(dependencyNode);
        boolean zContains2 = this.c.i.l.contains(dependencyNode2);
        long wrapDimension2 = this.c.getWrapDimension();
        if (zContains && zContains2) {
            long jTraverseStart = traverseStart(this.c.h, 0L);
            long jTraverseEnd = traverseEnd(this.c.i, 0L);
            long j = jTraverseStart - wrapDimension2;
            WidgetRun widgetRun2 = this.c;
            int i3 = widgetRun2.i.f;
            if (j >= (-i3)) {
                j += (long) i3;
            }
            int i4 = widgetRun2.h.f;
            long j2 = ((-jTraverseEnd) - wrapDimension2) - ((long) i4);
            if (j2 >= i4) {
                j2 -= (long) i4;
            }
            float biasPercent = widgetRun2.b.getBiasPercent(i);
            float f = biasPercent > 0.0f ? (long) ((j2 / biasPercent) + (j / (1.0f - biasPercent))) : 0L;
            long j3 = ((long) ((f * biasPercent) + 0.5f)) + wrapDimension2 + ((long) ((f * (1.0f - biasPercent)) + 0.5f));
            WidgetRun widgetRun3 = this.c;
            wrapDimension = ((long) widgetRun3.h.f) + j3;
            i2 = widgetRun3.i.f;
        } else {
            if (zContains) {
                return Math.max(traverseStart(this.c.h, r12.f), ((long) this.c.h.f) + wrapDimension2);
            }
            if (zContains2) {
                return Math.max(-traverseEnd(this.c.i, r12.f), ((long) (-this.c.i.f)) + wrapDimension2);
            }
            WidgetRun widgetRun4 = this.c;
            wrapDimension = ((long) widgetRun4.h.f) + widgetRun4.getWrapDimension();
            i2 = this.c.i.f;
        }
        return wrapDimension - ((long) i2);
    }

    public void defineTerminalWidgets(boolean z, boolean z2) {
        if (z) {
            WidgetRun widgetRun = this.c;
            if (widgetRun instanceof HorizontalWidgetRun) {
                defineTerminalWidget(widgetRun, 0);
            }
        }
        if (z2) {
            WidgetRun widgetRun2 = this.c;
            if (widgetRun2 instanceof VerticalWidgetRun) {
                defineTerminalWidget(widgetRun2, 1);
            }
        }
    }
}
