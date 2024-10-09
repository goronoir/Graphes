// ATOF SHAIN E189005Q M1ATAL
// BOCQUENE LUCAS E21A358M M1ATAL

import java.util.ArrayList;
import java.util.List;

public class TP2 {

    private int nb;
    private boolean hasCycle;
    private List<Integer> sommetsCycle;

    // VISITE LE GRAPH DONNE VIA FONCTION VUE EN COURS
    // Complexité:
    public void visitGraph(GraphL4A G) {
        int[] d = new int[G.getN()];
        int[] f = new int[G.getN()];
        for (int i = 0; i < G.getN(); i++) {
            d[i] = 0;
            f[i] = 0;
        }
        sommetsCycle = new ArrayList<>();
        hasCycle = false;
        nb = 0;
        for (int i = 0; i < G.getN(); i++) {
            if (d[i] == 0) {
                ArrayList l = new ArrayList<>();
                DFSNum(i, d, f, G, l);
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
            System.out.println("Les sommets du cycle sont : " );
            for (int i=0; i<sommetsCycle.size(); i++) {
                System.out.print((sommetsCycle.get(i)+1) + " "); 
            }
            System.out.println();
        } else {
            System.out.println("Le graph ne contient PAS de cycle");
        }
    }

    // Complexité: 
    public void DFSNum(int sommet, int[] d, int[] f, GraphL4A G, List<Integer> chemin) {
        nb = nb + 1;
        d[sommet] = nb;
        chemin.add(sommet);
        System.out.println("d[" + (sommet + 1) + "] = " + nb);
        if (G.getWeighted() == 0) {
            Node4A current = G.getAdjlist()[sommet];
            while (current != null) {
                if (d[current.getVal()] == 0) {
                    DFSNum(current.getVal(), d, f, G, chemin);
                } else if (f[current.getVal()] == 0) {
                    hasCycle = true;
                    sommetsCycle.addAll(chemin.subList(chemin.indexOf(current.getVal()), chemin.size()));
                }
                current = current.getNext();
            }
        } else {
            WeightedNode4A current = G.getAdjlistW()[sommet];
            while (current != null) {
                if (d[current.getVal()] == 0) {
                    DFSNum(current.getVal(), d, f, G, chemin);
                } else if (f[current.getVal()] == 0) {
                    hasCycle = true;
                    sommetsCycle.addAll(chemin.subList(chemin.indexOf(current.getVal()), chemin.size()));
                }
                current = current.getNext();
            }
        }
        nb++;
        f[sommet] = nb;
        chemin.remove(chemin.size() - 1);
        System.out.print("f[" + (sommet + 1) + "] = " + nb + " ");
    }

    // Complexité: O(1)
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
