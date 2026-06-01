package cascade;

//Dijkstra's Methods
public class ShortestPath {

	public int minDistance(int dist[], Boolean b[]) {
		int min = Integer.MAX_VALUE;
		int index = -1;
		for (int x = 0; x < 5; x++) {
			if (b[x] == false && dist[x] <= min) {
				min = dist[x];
			}

		}
		return index;
	}

	public void dijkstra(int graph[][], int src) {
		// this makes an array of all the distances between vertices
		int dist[] = new int[5];
		/* Checks if the node has been visited or not */
		Boolean b[] = new Boolean[5];
		for (int i = 0; i < 5; i++) {
			// define every node as
			dist[i] = Integer.MAX_VALUE;
			// set other nodes visited as false
			b[i] = false;
		}

		dist[0] = 0;
		for (int count = 0; count < 5; count++) {
			int u = minDistance(dist, b);
			b[u] = true;
			for (int x = 0; x < 5; x++) {
				if (!b[x] && graph[x][x] != 0 && dist[u] != Integer.MAX_VALUE && dist[u] + graph[u][x] < dist[x]) {
					dist[x] = dist[u] + graph[u][x];

				}
				printGraph(dist, x);

			}

		}
	}

	public void printGraph(int dist[], int x) {
		System.out.println("Distance from source to Desitination is ");
		for (int i = 0; i < 5; i++) {
			System.out.println(i + "-----" + dist[i]);
		}
	}

	public static void main(String args[]) {
		int graph[][] = new int[][] { { 0, 4, 0, 0, 7 }, { 4, 0, 1, 2, 0 }, { 0, 1, 0, 6, 0 }, { 0, 2, 6, 0, 0 },
				{ 7, 0, 0, 0, 0 } };

		ShortestPath p = new ShortestPath();
		// this calls our Dijkstra method on our new shortestPath object
		p.dijkstra(graph, 0);
	}

}
