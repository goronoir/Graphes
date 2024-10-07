// ATOF SHAIN E189005Q M1ATAL
// BOCQUENE LUCAS E21A358M M1ATAL

public class TP1 {

    // AFFICHAGE MATRICE D'ADJACENCE
    // Complexité: O(n^2) avec n = #sommet

    public void printAdjMatrix(float[][] adjmat) {
        System.out.println("Matrice d'adjacence transposee :");
        for (int i = 0; i < adjmat.length; i++) {
            for (int j = 0; j < adjmat[i].length; j++) {
                System.out.print(adjmat[i][j] + " ");
            }
            System.out.println();
        }
    }

    // AFFICHAGE LISTE D'ADJACENCE
    // Complexité: O(n + e) n = #sommet, e = #aretes
    public void printAdjList(Node4A[] adjlist) {
        System.out.println("Liste d'adjacence transposee :");
        for (int i = 0; i < adjlist.length; i++) {
            System.out.print(i + 1 + ": "); // ajout de 1 pour que ça commence à 1 et non 0
            Node4A node = adjlist[i];
            while (node != null) {
                System.out.print(node.getVal() + 1 + " ");
                node = node.getNext();
            }
            System.out.println();
        }
    }

           

    // AFFICHAGE LISTE D'ADJACENCE PONDÉRÉE
     // Complexité: O(n + e) n = #sommet, e = #aretes
    public void printAdjListWeighted(WeightedNode4A[] adjlist) {
        System.out.println("Liste d'adjacence transposee :");
        for (int i = 0; i < adjlist.length; i++) {
            System.out.print(i + 1 + ": "); // ajout de 1 pour que ça commence à 1 et non 0
            WeightedNode4A node = adjlist[i];
            while (node != null) {
                System.out.print("(" + (node.getVal() + 1) + ", " + node.getWeight() + ") ");
                node = node.getNext();
            }
            System.out.println();
        }
    }

    // EXO 1 MATRIX TO MATRIX TRANSPOSEE
    // Complexité: O(n^2) avec n = #sommet
    public GraphM4A transposeMatToMat(GraphM4A G) {
        float[][] adjmatT = new float[G.getN()][G.getN()];
        for (int i = 0; i < G.getN(); i++) {
            for (int j = 0; j < G.getN(); j++) {
                adjmatT[i][j] = G.getAdjmat()[j][i];
            }
        }
        printAdjMatrix(adjmatT);
        return new GraphM4A(G.getN(), G.getType(), G.getWeighted(), adjmatT);
    }

    // EXO 1 : MATRIX TO LIST TRANSPOSEE
    // Complexité:
    public GraphL4A transposeMatToList(GraphM4A G) {
        if (G.getWeighted() == 0) {
            Node4A[] adjlistT = new Node4A[G.getN()];

            for (int i = 0; i < G.getN(); i++) {
                adjlistT[i] = null;
            }

            for (int i = 0; i < G.getN(); i++) {
                for (int j = 0; j < G.getN(); j++) {
                    if (G.getAdjmat()[i][j] != 0) {
                        Node4A newNode = new Node4A(i, adjlistT[j]);
                        adjlistT[j] = newNode;
                    }
                }
            }
            printAdjList(adjlistT);
            return new GraphL4A(G.getN(), G.getType(), G.getWeighted(), null, adjlistT);
        } else {
            WeightedNode4A[] adjlistT = new WeightedNode4A[G.getN()];

            for (int i = 0; i < G.getN(); i++) {
                adjlistT[i] = null;
            }

            for (int i = 0; i < G.getN(); i++) {
                for (int j = 0; j < G.getN(); j++) {
                    if (G.getAdjmat()[i][j] != 0) {
                        WeightedNode4A newNode = new WeightedNode4A(i, adjlistT[j], G.getAdjmat()[i][j]);
                        adjlistT[j] = newNode;
                    }
                }
            }
            printAdjListWeighted(adjlistT);
            return new GraphL4A(G.getN(), G.getType(), G.getWeighted(), adjlistT, null);
        }
    }

    // EX1 : LIST VERS LIST TRANSPOSEE
    // Complexité:
    public GraphL4A transposeListToList(GraphL4A G) {
        if (G.getWeighted() == 0) {
            Node4A[] adjlistT = new Node4A[G.getN()];

            // le tableau de noeud est un tableau de pleins de null
            for (int i = 0; i < G.getN(); i++) {
                adjlistT[i] = null;
            }

            for (int i = 0; i < G.getN(); i++) {
                if (G.getAdjlist() != null) {
                    Node4A node = G.getAdjlist()[i]; // premier element de la liste de la case i du tablo
                    while (node != null) { // tant que la liste continue
                        Node4A newNode = new Node4A(i, adjlistT[node.getVal()]); // je mets dans l'autre case du tableau
                        adjlistT[node.getVal()] = newNode;
                        node = node.getNext();
                    }
                }

            }
            printAdjList(adjlistT);
            return new GraphL4A(G.getN(), G.getType(), G.getWeighted(), null, adjlistT);
        } else {
            WeightedNode4A[] adjlistT = new WeightedNode4A[G.getN()];

            for (int i = 0; i < G.getN(); i++) {
                adjlistT[i] = null;
            }

            for (int i = 0; i < G.getN(); i++) {
                WeightedNode4A node = G.getAdjlistW()[i];
                while (node != null) {
                    WeightedNode4A newNode = new WeightedNode4A(i, adjlistT[node.getVal()], node.getWeight());
                    adjlistT[node.getVal()] = newNode;
                    node = node.getNext();
                }
            }
            printAdjListWeighted(adjlistT);
            return new GraphL4A(G.getN(), G.getType(), G.getWeighted(), adjlistT, null);
        }
    }

    // EX1 : LIST VERS MATRIX TRANSPOSEE
    // Complexité:
    public GraphM4A transposeListToMat(GraphL4A G) {
        float[][] adjmatT = new float[G.getN()][G.getN()];

        // au debut on fait une matrice full 0 pcq sinon ça bug
        for (int i = 0; i < G.getN(); i++) {
            for (int j = 0; j < G.getN(); j++) {
                adjmatT[i][j] = 0;
            }
        }

        // on met les valeurs de la liste chainee en i (colonne) pour transposer puis on
        // chope le prochain noeud
        if (G.getWeighted() == 0) {
            for (int i = 0; i < G.getN(); i++) {
                Node4A node = G.getAdjlist()[i];
                while (node != null) {
                    adjmatT[node.getVal()][i] = 1;
                    node = node.getNext();
                }
            }
        } else {
            for (int i = 0; i < G.getN(); i++) {
                WeightedNode4A node = G.getAdjlistW()[i];
                while (node != null) {
                    adjmatT[node.getVal()][i] = node.getWeight();
                    node = node.getNext();
                }
            }
        }
        printAdjMatrix(adjmatT);
        return new GraphM4A(G.getN(), G.getType(), G.getWeighted(), adjmatT);
    }

    // ************ TP1 EXERCICE 2 : ************
    // DETERMINE S'IL EXISTE UN CHEMIN ENTRE LES SOMMETS DANS UNE MATRICE
    // D'ADJACENCE
    // Complexité:
    public boolean hasPathMatrix(GraphM4A G, int[] listeSommets) {
        for (int i = 0; i < listeSommets.length - 1; i++) {
            int u = listeSommets[i] - 1; // pour que l'on déclare à 1 dans le main au lieu de 0
            int v = listeSommets[i + 1] - 1; // pour que l'on déclare à 1 dans le main au lieu de 0
            if (G.getAdjmat()[u][v] == 0) {
                System.out.print("Il n'existe pas de chemin suivant ");
                for (int x = 0; x < listeSommets.length; x++) {
                    System.out.print(listeSommets[x] + " ");
                }
                System.out.println();
                return false;
            }
        }
        System.out.println("Le chemin déclaré existe");
        for (int x = 0; x < listeSommets.length; x++) {
            System.out.print(listeSommets[x] + " ");
        }
        System.out.println();
        return true;
    }

    // DETERMINE S'IL EXISTE UN CHEMIN ENTRE LES SOMMETS DANS UNE LISTE D'ADJACENCE
    // Complexité:
    public boolean hasPathList(GraphL4A G, int[] listeSommets) {
        for (int i = 0; i < listeSommets.length - 1; i++) {
            int u = listeSommets[i] - 1; // pour que l'on déclare à 1 dans le main au lieu de 0
            int v = listeSommets[i + 1] - 1; // pour que l'on déclare à 1 dans le main au lieu de 0
            if (G.getWeighted() == 0) {
                Node4A node = G.getAdjlist()[u];

                boolean found = false;
                while (node != null) {
                    if (node.getVal() == v) {
                        found = true;
                        break;
                    }
                    node = node.getNext();
                }
                if (!found) {
                    System.out.print("Il n'existe pas de chemin suivant ");
                    for (int x = 0; x < listeSommets.length; x++) {
                        System.out.print(listeSommets[x] + " ");
                    }
                    System.out.println();
                    return false;
                }
            } else {
                WeightedNode4A node = G.getAdjlistW()[u];
                boolean found = false;
                while (node != null) {
                    if (node.getVal() == v) {
                        found = true;
                        break;
                    }
                    node = node.getNext();
                }
                if (!found) {
                    System.out.print("Il n'existe pas de chemin suivant ");
                    for (int x = 0; x < listeSommets.length; x++) {
                        System.out.print(listeSommets[x] + " ");
                    }
                    System.out.println();
                    return false;
                }
            }
            System.out.println("Le chemin déclaré existe");
            for (int x = 0; x < listeSommets.length; x++) {
                System.out.print(listeSommets[x] + " ");
            }
            System.out.println();
            return true;
        }
        return false;
    }

    public boolean hasPath(Object G, int[] listeSommets) {
        if (G instanceof GraphM4A) {
            return hasPathMatrix((GraphM4A) G, listeSommets);
        } else if (G instanceof GraphL4A) {
            return hasPathList((GraphL4A) G, listeSommets);
        }
        return false;
    }

}
