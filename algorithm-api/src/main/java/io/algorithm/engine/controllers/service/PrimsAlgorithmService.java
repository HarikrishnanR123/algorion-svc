package io.algorithm.engine.controllers.service;


import jakarta.inject.Singleton;
/*
Minimum Spanning Tree (MST)

MST stands for Minimum Spanning Tree. It is a concept from graph theory used to
connect all vertices (nodes) in a graph with the minimum total edge weight
without creating any cycles.

Breakdown of the term:

1. Tree
A tree is a structure that connects all vertices in a graph without forming any loops.
Example:
0 — 1
|
3   2
All nodes are connected and no cycle exists.

2. Spanning
Spanning means the structure includes all vertices in the graph.
If a graph has 5 vertices, the spanning tree must include all 5 vertices.

3. Minimum
Among all possible spanning trees, we choose the one whose total edge cost is
the smallest.

Example Graph:
0 —1 (2)
0 —3 (6)
1 —2 (3)
1 —4 (5)
2 —4 (7)
3 —4 (9)

Possible MST:
0 —1 (2)
1 —2 (3)
0 —3 (6)
1 —4 (5)

Total cost = 2 + 3 + 6 + 5 = 16

Important Rule:
For a graph with V vertices, the MST will always contain V - 1 edges.

Example:
Vertices = 5
Edges in MST = 4

Algorithms used to find MST:
1. Prim’s Algorithm
2. Kruskal’s Algorithm

Real-world applications:
- Network cable design
- Electric power distribution
- Road construction planning
- Telecommunication networks
- Minimum cost infrastructure

Definition:
Minimum Spanning Tree (MST) is a tree that connects all vertices in a graph
with the minimum possible total edge weight and without forming any cycles.
*/

@Singleton
public class PrimsAlgorithmService {

    PrimsAlgorithmService() {

    }

    // Main function that implements Prim's Algorithm
    public int[][] primMST(int[][] graph) {

        int V = graph.length;  // number of vertices in the graph (size of matrix)

        int parent[] = new int[V];   // stores the parent node of each vertex in MST
        int key[] = new int[V];      // stores the minimum edge weight to connect each vertex
        boolean mstSet[] = new boolean[V]; // tracks whether a vertex is already included in MST

        // initialize all keys as infinite
        for (int i = 0; i < V; i++) {

            key[i] = Integer.MAX_VALUE;  // initially assume connection cost is very large
            mstSet[i] = false;           // no vertex is included in MST yet
        }

        key[0] = 0;      // start MST from vertex 0 by giving it the smallest key value
        parent[0] = -1;  // first vertex has no parent since it is the root of MST

        // MST will contain V-1 edges, so we run the loop V-1 times
        for (int count = 0; count < V - 1; count++) {

            // pick the vertex with minimum key value that is not yet in MST
            int u = findMinKey(key, mstSet);

            mstSet[u] = true; // mark this vertex as included in MST

            // update key values of adjacent vertices
            for (int v = 0; v < V; v++) {

                // check three conditions:
                // 1) there is an edge between u and v
                // 2) vertex v is not already in MST
                // 3) weight of edge (u,v) is smaller than current key[v]
                if (graph[u][v] != 0 && !mstSet[v] && graph[u][v] < key[v]) {

                    parent[v] = u;         // set u as parent of v in MST
                    key[v] = graph[u][v];  // update key with smaller edge weight
                }
            }
        }

        // create result array to store MST edges
        int[][] result = new int[V - 1][2];

        // store MST edges from parent array
        for (int i = 1; i < V; i++) {

            result[i - 1][0] = parent[i];  // parent vertex
            result[i - 1][1] = i;          // current vertex
        }

        return result;  // return the list of edges forming the MST
    }


    // This method finds the vertex with the smallest key value
    // that is not yet included in the MST
    private int findMinKey(int key[], boolean mstSet[]) {

        int min = Integer.MAX_VALUE;   // start with the largest possible number
        int minIndex = -1;             // store the index of the smallest key found

        // loop through all vertices
        for (int i = 0; i < key.length; i++) {

            // check two conditions:
            // 1) vertex is not yet included in MST
            // 2) key value is smaller than current minimum
            if (!mstSet[i] && key[i] < min) {

                min = key[i];          // update the minimum value
                minIndex = i;          // store the index of this vertex
            }
        }

        return minIndex;               // return the vertex with smallest key value
    }
}