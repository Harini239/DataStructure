package Non_Linear_ds;


		import java.util.Arrays;

		public class graph {
		    static int[][] adjacencyMatrix;
		    static int numVertices;

		    public graph(int numVertices) {
		        graph.numVertices = numVertices;
		        adjacencyMatrix = new int[numVertices][numVertices];
		    }

		    public static void addEdge(int src, int dest, int weight) {
		        adjacencyMatrix[src][dest] = weight;
		        adjacencyMatrix[dest][src] = weight; 
		    }

		    public static void dijkstra() {
		        int[] dis = new int[numVertices];
		        boolean[] vist = new boolean[numVertices];
		        Arrays.fill(dis, Integer.MAX_VALUE);

		        int start = 0; 
		        dis[start] = 0;

		        for (int count = 0; count < numVertices - 1; count++) {
		            int u = mindistance(dis, vist);
		            vist[u] = true;

		            for (int v = 0; v < numVertices; v++) {
		                if (!vist[v] && adjacencyMatrix[u][v] != 0 &&
		                    dis[u] != Integer.MAX_VALUE &&
		                    dis[u] + adjacencyMatrix[u][v] < dis[v]) {
		                    dis[v] = dis[u] + adjacencyMatrix[u][v];
		                }
		            }
		        }
		        for (int i = 0; i < numVertices; i++) {
		            System.out.println(i + "\t" + dis[i]);
		        }
		    }

		    public static int mindistance(int[] dis, boolean[] vist) {
		        int min = Integer.MAX_VALUE, minIndex = -1;

		        for (int v = 0; v < numVertices; v++) {
		            if (!vist[v] && dis[v] <= min) {
		                min = dis[v];
		                minIndex = v;
		            }
		        }
		        return minIndex;
		    }

		    public static void main(String[] args) {
		        graph ds = new graph(6);
		        addEdge(0, 1, 4);
		        addEdge(0, 2, 2);
		        addEdge(1, 2, 5);
		        addEdge(1, 3, 10);
		        addEdge(2, 4, 3);
		        addEdge(4, 3, 4);
		        addEdge(3, 5, 11);

		        dijkstra();
		    }
		}