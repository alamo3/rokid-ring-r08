package com.nineoldandroids.animation;

import android.view.animation.Interpolator;
import com.nineoldandroids.animation.Animator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class AnimatorSet extends Animator {
    public ArrayList b = new ArrayList();
    public HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public boolean f = true;
    public AnimatorSetListener g = null;
    public boolean h = false;
    public boolean i = false;
    public long j = 0;
    public ValueAnimator k = null;
    public long l = -1;

    public class AnimatorSetListener implements Animator.AnimatorListener {
        public AnimatorSet a;

        public AnimatorSetListener(AnimatorSet animatorSet) {
            this.a = animatorSet;
        }

        @Override // com.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ArrayList arrayList;
            AnimatorSet animatorSet = AnimatorSet.this;
            if (animatorSet.h || animatorSet.b.size() != 0 || (arrayList = AnimatorSet.this.a) == null) {
                return;
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((Animator.AnimatorListener) AnimatorSet.this.a.get(i)).onAnimationCancel(this.a);
            }
        }

        @Override // com.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            animator.removeListener(this);
            AnimatorSet.this.b.remove(animator);
            ((Node) this.a.c.get(animator)).f = true;
            if (AnimatorSet.this.h) {
                return;
            }
            ArrayList arrayList = this.a.e;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (!((Node) arrayList.get(i)).f) {
                    return;
                }
            }
            ArrayList arrayList2 = AnimatorSet.this.a;
            if (arrayList2 != null) {
                ArrayList arrayList3 = (ArrayList) arrayList2.clone();
                int size2 = arrayList3.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((Animator.AnimatorListener) arrayList3.get(i2)).onAnimationEnd(this.a);
                }
            }
            this.a.i = false;
        }

        @Override // com.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // com.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public static class Dependency {
        public Node a;
        public int b;

        public Dependency(Node node, int i) {
            this.a = node;
            this.b = i;
        }
    }

    public static class DependencyListener implements Animator.AnimatorListener {
        public AnimatorSet a;
        public Node b;
        public int c;

        public DependencyListener(AnimatorSet animatorSet, Node node, int i) {
            this.a = animatorSet;
            this.b = node;
            this.c = i;
        }

        private void startIfReady(Animator animator) {
            Dependency dependency;
            if (this.a.h) {
                return;
            }
            int size = this.b.c.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    dependency = null;
                    break;
                }
                dependency = (Dependency) this.b.c.get(i);
                if (dependency.b == this.c && dependency.a.a == animator) {
                    animator.removeListener(this);
                    break;
                }
                i++;
            }
            this.b.c.remove(dependency);
            if (this.b.c.size() == 0) {
                this.b.a.start();
                this.a.b.add(this.b.a);
            }
        }

        @Override // com.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // com.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.c == 1) {
                startIfReady(animator);
            }
        }

        @Override // com.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // com.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.c == 0) {
                startIfReady(animator);
            }
        }
    }

    public static class Node implements Cloneable {
        public Animator a;
        public ArrayList b = null;
        public ArrayList c = null;
        public ArrayList d = null;
        public ArrayList e = null;
        public boolean f = false;

        public Node(Animator animator) {
            this.a = animator;
        }

        public void addDependency(Dependency dependency) {
            if (this.b == null) {
                this.b = new ArrayList();
                this.d = new ArrayList();
            }
            this.b.add(dependency);
            if (!this.d.contains(dependency.a)) {
                this.d.add(dependency.a);
            }
            Node node = dependency.a;
            if (node.e == null) {
                node.e = new ArrayList();
            }
            node.e.add(this);
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public Node m59clone() {
            try {
                Node node = (Node) super.clone();
                node.a = this.a.mo58clone();
                return node;
            } catch (CloneNotSupportedException unused) {
                throw new AssertionError();
            }
        }
    }

    private void sortNodes() {
        if (!this.f) {
            int size = this.d.size();
            for (int i = 0; i < size; i++) {
                Node node = (Node) this.d.get(i);
                ArrayList arrayList = node.b;
                if (arrayList != null && arrayList.size() > 0) {
                    int size2 = node.b.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        Dependency dependency = (Dependency) node.b.get(i2);
                        if (node.d == null) {
                            node.d = new ArrayList();
                        }
                        if (!node.d.contains(dependency.a)) {
                            node.d.add(dependency.a);
                        }
                    }
                }
                node.f = false;
            }
            return;
        }
        this.e.clear();
        ArrayList arrayList2 = new ArrayList();
        int size3 = this.d.size();
        for (int i3 = 0; i3 < size3; i3++) {
            Node node2 = (Node) this.d.get(i3);
            ArrayList arrayList3 = node2.b;
            if (arrayList3 == null || arrayList3.size() == 0) {
                arrayList2.add(node2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        while (arrayList2.size() > 0) {
            int size4 = arrayList2.size();
            for (int i4 = 0; i4 < size4; i4++) {
                Node node3 = (Node) arrayList2.get(i4);
                this.e.add(node3);
                ArrayList arrayList5 = node3.e;
                if (arrayList5 != null) {
                    int size5 = arrayList5.size();
                    for (int i5 = 0; i5 < size5; i5++) {
                        Node node4 = (Node) node3.e.get(i5);
                        node4.d.remove(node3);
                        if (node4.d.size() == 0) {
                            arrayList4.add(node4);
                        }
                    }
                }
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList4);
            arrayList4.clear();
        }
        this.f = false;
        if (this.e.size() != this.d.size()) {
            throw new IllegalStateException("Circular dependencies cannot exist in AnimatorSet");
        }
    }

    @Override // com.nineoldandroids.animation.Animator
    public void cancel() {
        ArrayList arrayList;
        this.h = true;
        if (isStarted()) {
            ArrayList arrayList2 = this.a;
            if (arrayList2 != null) {
                arrayList = (ArrayList) arrayList2.clone();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
                }
            } else {
                arrayList = null;
            }
            ValueAnimator valueAnimator = this.k;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.k.cancel();
            } else if (this.e.size() > 0) {
                Iterator it2 = this.e.iterator();
                while (it2.hasNext()) {
                    ((Node) it2.next()).a.cancel();
                }
            }
            if (arrayList != null) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    ((Animator.AnimatorListener) it3.next()).onAnimationEnd(this);
                }
            }
            this.i = false;
        }
    }

    @Override // com.nineoldandroids.animation.Animator
    public void end() {
        this.h = true;
        if (isStarted()) {
            if (this.e.size() != this.d.size()) {
                sortNodes();
                for (Node node : this.e) {
                    if (this.g == null) {
                        this.g = new AnimatorSetListener(this);
                    }
                    node.a.addListener(this.g);
                }
            }
            ValueAnimator valueAnimator = this.k;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.e.size() > 0) {
                Iterator it = this.e.iterator();
                while (it.hasNext()) {
                    ((Node) it.next()).a.end();
                }
            }
            ArrayList arrayList = this.a;
            if (arrayList != null) {
                Iterator it2 = ((ArrayList) arrayList.clone()).iterator();
                while (it2.hasNext()) {
                    ((Animator.AnimatorListener) it2.next()).onAnimationEnd(this);
                }
            }
            this.i = false;
        }
    }

    public ArrayList<Animator> getChildAnimations() {
        ArrayList<Animator> arrayList = new ArrayList<>();
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            arrayList.add(((Node) it.next()).a);
        }
        return arrayList;
    }

    @Override // com.nineoldandroids.animation.Animator
    public long getDuration() {
        return this.l;
    }

    @Override // com.nineoldandroids.animation.Animator
    public long getStartDelay() {
        return this.j;
    }

    @Override // com.nineoldandroids.animation.Animator
    public boolean isRunning() {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            if (((Node) it.next()).a.isRunning()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.nineoldandroids.animation.Animator
    public boolean isStarted() {
        return this.i;
    }

    public Builder play(Animator animator) {
        if (animator == null) {
            return null;
        }
        this.f = true;
        return new Builder(animator);
    }

    public void playSequentially(Animator... animatorArr) {
        if (animatorArr != null) {
            this.f = true;
            int i = 0;
            if (animatorArr.length == 1) {
                play(animatorArr[0]);
                return;
            }
            while (i < animatorArr.length - 1) {
                Builder builderPlay = play(animatorArr[i]);
                i++;
                builderPlay.before(animatorArr[i]);
            }
        }
    }

    public void playTogether(Animator... animatorArr) {
        if (animatorArr != null) {
            this.f = true;
            Builder builderPlay = play(animatorArr[0]);
            for (int i = 1; i < animatorArr.length; i++) {
                builderPlay.with(animatorArr[i]);
            }
        }
    }

    @Override // com.nineoldandroids.animation.Animator
    public void setInterpolator(Interpolator interpolator) {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((Node) it.next()).a.setInterpolator(interpolator);
        }
    }

    @Override // com.nineoldandroids.animation.Animator
    public void setStartDelay(long j) {
        this.j = j;
    }

    @Override // com.nineoldandroids.animation.Animator
    public void setTarget(Object obj) {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            Animator animator = ((Node) it.next()).a;
            if (animator instanceof AnimatorSet) {
                ((AnimatorSet) animator).setTarget(obj);
            } else if (animator instanceof ObjectAnimator) {
                ((ObjectAnimator) animator).setTarget(obj);
            }
        }
    }

    @Override // com.nineoldandroids.animation.Animator
    public void setupEndValues() {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((Node) it.next()).a.setupEndValues();
        }
    }

    @Override // com.nineoldandroids.animation.Animator
    public void setupStartValues() {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((Node) it.next()).a.setupStartValues();
        }
    }

    @Override // com.nineoldandroids.animation.Animator
    public void start() {
        this.h = false;
        this.i = true;
        sortNodes();
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            Node node = (Node) this.e.get(i);
            ArrayList<Animator.AnimatorListener> listeners = node.a.getListeners();
            if (listeners != null && listeners.size() > 0) {
                for (Animator.AnimatorListener animatorListener : new ArrayList(listeners)) {
                    if ((animatorListener instanceof DependencyListener) || (animatorListener instanceof AnimatorSetListener)) {
                        node.a.removeListener(animatorListener);
                    }
                }
            }
        }
        final ArrayList<Node> arrayList = new ArrayList();
        for (int i2 = 0; i2 < size; i2++) {
            Node node2 = (Node) this.e.get(i2);
            if (this.g == null) {
                this.g = new AnimatorSetListener(this);
            }
            ArrayList arrayList2 = node2.b;
            if (arrayList2 == null || arrayList2.size() == 0) {
                arrayList.add(node2);
            } else {
                int size2 = node2.b.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    Dependency dependency = (Dependency) node2.b.get(i3);
                    dependency.a.a.addListener(new DependencyListener(this, node2, dependency.b));
                }
                node2.c = (ArrayList) node2.b.clone();
            }
            node2.a.addListener(this.g);
        }
        if (this.j <= 0) {
            for (Node node3 : arrayList) {
                node3.a.start();
                this.b.add(node3.a);
            }
        } else {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.k = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(this.j);
            this.k.addListener(new AnimatorListenerAdapter() { // from class: com.nineoldandroids.animation.AnimatorSet.1
                public boolean a = false;

                @Override // com.nineoldandroids.animation.AnimatorListenerAdapter, com.nineoldandroids.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    this.a = true;
                }

                @Override // com.nineoldandroids.animation.AnimatorListenerAdapter, com.nineoldandroids.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (this.a) {
                        return;
                    }
                    int size3 = arrayList.size();
                    for (int i4 = 0; i4 < size3; i4++) {
                        Node node4 = (Node) arrayList.get(i4);
                        node4.a.start();
                        AnimatorSet.this.b.add(node4.a);
                    }
                }
            });
            this.k.start();
        }
        ArrayList arrayList3 = this.a;
        if (arrayList3 != null) {
            ArrayList arrayList4 = (ArrayList) arrayList3.clone();
            int size3 = arrayList4.size();
            for (int i4 = 0; i4 < size3; i4++) {
                ((Animator.AnimatorListener) arrayList4.get(i4)).onAnimationStart(this);
            }
        }
        if (this.d.size() == 0 && this.j == 0) {
            this.i = false;
            ArrayList arrayList5 = this.a;
            if (arrayList5 != null) {
                ArrayList arrayList6 = (ArrayList) arrayList5.clone();
                int size4 = arrayList6.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    ((Animator.AnimatorListener) arrayList6.get(i5)).onAnimationEnd(this);
                }
            }
        }
    }

    @Override // com.nineoldandroids.animation.Animator
    public AnimatorSet setDuration(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("duration must be a value of zero or greater");
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((Node) it.next()).a.setDuration(j);
        }
        this.l = j;
        return this;
    }

    @Override // com.nineoldandroids.animation.Animator
    /* JADX INFO: renamed from: clone */
    public AnimatorSet mo58clone() {
        AnimatorSet animatorSet = (AnimatorSet) super.mo58clone();
        animatorSet.f = true;
        animatorSet.h = false;
        animatorSet.i = false;
        animatorSet.b = new ArrayList();
        animatorSet.c = new HashMap();
        animatorSet.d = new ArrayList();
        animatorSet.e = new ArrayList();
        HashMap map = new HashMap();
        for (Node node : this.d) {
            Node nodeM59clone = node.m59clone();
            map.put(node, nodeM59clone);
            animatorSet.d.add(nodeM59clone);
            animatorSet.c.put(nodeM59clone.a, nodeM59clone);
            ArrayList arrayList = null;
            nodeM59clone.b = null;
            nodeM59clone.c = null;
            nodeM59clone.e = null;
            nodeM59clone.d = null;
            ArrayList<Animator.AnimatorListener> listeners = nodeM59clone.a.getListeners();
            if (listeners != null) {
                for (Animator.AnimatorListener animatorListener : listeners) {
                    if (animatorListener instanceof AnimatorSetListener) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(animatorListener);
                    }
                }
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        listeners.remove((Animator.AnimatorListener) it.next());
                    }
                }
            }
        }
        for (Node node2 : this.d) {
            Node node3 = (Node) map.get(node2);
            ArrayList<Dependency> arrayList2 = node2.b;
            if (arrayList2 != null) {
                for (Dependency dependency : arrayList2) {
                    node3.addDependency(new Dependency((Node) map.get(dependency.a), dependency.b));
                }
            }
        }
        return animatorSet;
    }

    public void playTogether(Collection<Animator> collection) {
        if (collection == null || collection.size() <= 0) {
            return;
        }
        this.f = true;
        Builder builderPlay = null;
        for (Animator animator : collection) {
            if (builderPlay == null) {
                builderPlay = play(animator);
            } else {
                builderPlay.with(animator);
            }
        }
    }

    public class Builder {
        public Node a;

        public Builder(Animator animator) {
            Node node = (Node) AnimatorSet.this.c.get(animator);
            this.a = node;
            if (node == null) {
                this.a = new Node(animator);
                AnimatorSet.this.c.put(animator, this.a);
                AnimatorSet.this.d.add(this.a);
            }
        }

        public Builder after(Animator animator) {
            Node node = (Node) AnimatorSet.this.c.get(animator);
            if (node == null) {
                node = new Node(animator);
                AnimatorSet.this.c.put(animator, node);
                AnimatorSet.this.d.add(node);
            }
            this.a.addDependency(new Dependency(node, 1));
            return this;
        }

        public Builder before(Animator animator) {
            Node node = (Node) AnimatorSet.this.c.get(animator);
            if (node == null) {
                node = new Node(animator);
                AnimatorSet.this.c.put(animator, node);
                AnimatorSet.this.d.add(node);
            }
            node.addDependency(new Dependency(this.a, 1));
            return this;
        }

        public Builder with(Animator animator) {
            Node node = (Node) AnimatorSet.this.c.get(animator);
            if (node == null) {
                node = new Node(animator);
                AnimatorSet.this.c.put(animator, node);
                AnimatorSet.this.d.add(node);
            }
            node.addDependency(new Dependency(this.a, 0));
            return this;
        }

        public Builder after(long j) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(j);
            after(valueAnimatorOfFloat);
            return this;
        }
    }

    public void playSequentially(List<Animator> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f = true;
        int i = 0;
        if (list.size() == 1) {
            play(list.get(0));
            return;
        }
        while (i < list.size() - 1) {
            Builder builderPlay = play(list.get(i));
            i++;
            builderPlay.before(list.get(i));
        }
    }
}
