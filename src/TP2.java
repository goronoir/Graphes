public class TP2 {

    private int nb;
    private boolean hasCycle;
    private int[] pileCycle;

    public void visitGraph(GraphL4A G) {
        int[] d = new int[G.getN()];
        int[] f = new int[G.getN()];
        for (int i = 0; i < G.getN(); i++) {
            d[i] = 0;
            f[i] = 0;
        }
        int[] pileCycle = new int[G.getN()];
        hasCycle = false;
        nb = 0;
        for (int i = 0; i < G.getN(); i++) {
            if (d[i] == 0) {
                DFSNum(i, d, f, G);
            }
        }

        for (int i = 0; i < G.getN(); i++) {
            if (G.getWeighted() == 0) {
                Node4A current = G.getAdjlist()[i];
                while (current != null) {
                    int v = current.getVal();
                    determineArcType(i, v, d, f);
                    current = current.getNext();
                }
            } else {
                WeightedNode4A current = G.getAdjlistW()[i];
                while (current != null) {
                    int v = current.getVal();
                    determineArcType(i, v, d, f);
                    current = current.getNext();
                }
            }
        }
        if (hasCycle) {
            System.out.println("Le graph contient un cycle");
        } else {
            System.out.println("Le graph ne contient PAS de cycle");
        }
    }

    public void DFSNum(int vertex, int[] d, int[] f, GraphL4A G) {
        nb = nb + 1;
        d[vertex] = nb;
        System.out.println("d[" + (vertex + 1) + "] = " + nb);
        if (G.getWeighted() == 0) {
            Node4A current = G.getAdjlist()[vertex];
            while (current != null) {
                if (d[current.getVal()] == 0) {
                    DFSNum(current.getVal(), d, f, G);
                }
                current = current.getNext();
            }
        } else {
            WeightedNode4A current = G.getAdjlistW()[vertex];
            while (current != null) {
                if (d[current.getVal()] == 0) {
                    DFSNum(current.getVal(), d, f, G);
                }
                current = current.getNext();
            }
        }
        nb++;
        f[vertex] = nb;
        System.out.print("f[" + (vertex + 1) + "] = " + nb + " ");
    }

    public void determineArcType(int s, int t, int[] d, int[] f) {
        if (d[s] < d[t] && f[t] < f[s] && d[t] < f[t]) {
            System.out.println("Forward or tree arc: (" + (s + 1) + ", " + (t + 1) + ")");
        } else if (d[t] < d[s] && d[s] < f[s] && f[s] < f[t]) {
            System.out.println("Back arc: (" + (s + 1) + ", " + (t + 1) + ")");
            hasCycle = true;
        } else if (f[t] < d[s]) {
            System.out.println("Cross arc: (" + (s + 1) + ", " + (t + 1) + ")");
        }
    }
}
