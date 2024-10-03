public class TP2 {

    private int nb;

    public void visitGraph(GraphL4A G) {
        int[] d = new int[G.getN()];
        int[] f = new int[G.getN()];
        for (int i = 0; i < G.getN(); i++) {
            d[i] = 0;
            f[i] = 0;
        }
        nb = 0;
        for (int i = 0; i < G.getN(); i++) {
            if (d[i] == 0) {
                DFSNum(i, d, f, G);
            }
        }
        for (int u = 0; u < G.getN(); u++) {
            Node4A current = G.getAdjlist()[u];
            while (current != null) {
                int v = current.getVal();
                determineArcType(u, v, d, f);
                current = current.getNext();
            }
        }
    }

    public void DFSNum(int vertex, int[] d, int[] f, GraphL4A G) {
        nb = nb+1;
        d[vertex] = nb;
        System.out.println("d[" + (vertex+1) + "] = " + nb);
        Node4A current = G.getAdjlist()[vertex];
        while (current != null) {
            if (d[current.getVal()] == 0) {
                DFSNum(current.getVal(), d, f, G);
            }
            current = current.getNext();
        }
        nb++;
        f[vertex] = nb;
        System.out.print("f[" + (vertex+1) + "] = " + nb + " ");

    }
    

    public void determineArcType(int s, int t, int[] d, int[] f) {
        if (d[s] < d[t] && f[t] < f[s] && d[t] < f[t]) {
            System.out.println("Forward or tree arc: (" + (s + 1) + ", " + (t + 1) + ")");
        } else if (d[t] < d[s] && d[s] < f[s] && f[s] < f[t]) {
            System.out.println("Back arc: (" + (s + 1) + ", " + (t + 1) + ")");
        } else if (f[t] < d[s]) {
            System.out.println("Cross arc: (" + (s + 1) + ", " + (t + 1) + ")");
        }
    }
}



