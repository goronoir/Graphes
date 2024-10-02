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
                DFSNum(i, G.getAdjlist(), d, f);
            }
        }
    }

    public void DFSNum(int v, Node4A[] adjlist, int[] d, int[] f) {
        nb++;
        d[v] = nb;
        System.out.println("d[" + v + "] = " + nb);
        Node4A current = adjlist[v];
        while (current != null) {
            if (d[current.getVal()] == 0) {
                System.out.println("Tree arc: (" + (v+1) + ", " + (current.getVal()+1) + ")");
                DFSNum(current.getVal(), adjlist, d, f);
            } else {
                determineArcType(v, current.getVal(), d, f);            
            }
            current = current.getNext();
        }
        nb++;
        f[v] = nb;
        System.out.println("f[" + (v + 1) + "] = " + nb);
    }

    public void determineArcType(int s, int t, int[] d, int[] f) {
        if (d[s] < d[t] && f[t] < f[s] && d[t] < f[t]) {
            System.out.println("Forward arc: (" + (s+1) + ", " + (t+1) + ")");
        } else if (d[t] < d[s] && d[s] < f[s] && f[s] < f[t]) {
            System.out.println("Back arc: (" + (s+1) + ", " + (t+1) + ")");
        } else if (f[t] < d[s]) {
            System.out.println("Cross arc: (" + (s+1) + ", " + (t+1) + ")");
        }
    }
}

/*
 * public void visitGraph(GraphL4A G) {
 * 
 * int[] d = new int[G.getAdjlist().length]; // tableau de taille 5
 * int[] f = new int[G.getAdjlist().length]; // tableau de taille 5
 * 
 * for (Node4A s : G.getAdjlist()) {
 * Node4A actuel = s;
 * if (actuel != null) {
 * while (actuel != null) {
 * d[actuel.getVal()] = 0;
 * f[actuel.getVal()] = 0;
 * actuel = actuel.getNext();
 * }
 * }
 * }
 * 
 * nb = 0;
 * for (Node4A s : G.getAdjlist()) {
 * Node4A actuel = s;
 * if (s != null) {
 * while (actuel != null) {
 * if (d[s.getVal()0] == 0) { // si ce node n'a pas été visité
 * DFSNum(s, d, f);
 * }
 * actuel = actuel.getNext();
 * }
 * }
 * }
 * }
 * 
 * public void DFSNum(Node4A s, int[] d, int[] f) {
 * nb++;
 * Node4A actuel = s;
 * d[s.getVal()0] = nb;
 * System.out.println("d[" + (s.getVal()0) + "] =" + nb);
 * 
 * while (actuel.getNext() != null) {
 * if (d[actuel.getNext().getVal()] == 0) {
 * DFSNum(actuel.getNext(), d, f);
 * }
 * actuel = actuel.getNext();
 * }
 * nb++;
 * f[s.getVal()0] = nb;
 * System.out.println("f[" + (s.getVal()) + "] =" + nb);
 * 
 * }
 */
