import java.util.*;

public class graph {
    private Map<String, List<String>> adjList;

    public graph() {
        adjList = new HashMap<>();
    }

    public void tambahVertex(String v) {
        if (!adjList.containsKey(v)) {
            adjList.put(v, new ArrayList<>());
            System.out.println("Vertex '" + v + "' berhasil ditambahkan.");
        } else {
            System.out.println("Vertex '" + v + "' sudah ada!");
        }
    }

    public void hapusVertex(String v) {
        if (adjList.containsKey(v)) {
            // Hapus edge dari semua tetangga
            for (String tetangga : adjList.get(v)) {
                adjList.get(tetangga).remove(v);
            }
            // Hapus vertex itu sendiri
            adjList.remove(v);
            System.out.println("Vertex '" + v + "' berhasil dihapus.");
        } else {
            System.out.println("Vertex '" + v + "' tidak ditemukan.");
        }
    }

    public void tambahEdge(String u, String v) {
        if (adjList.containsKey(u) && adjList.containsKey(v)) {
            if (!adjList.get(u).contains(v)) {
                adjList.get(u).add(v);
                adjList.get(v).add(u); // Undirected graph
                System.out.println("Edge antara '" + u + "' dan '" + v + "' berhasil ditambahkan.");
            } else {
                System.out.println("Edge antara '" + u + "' dan '" + v + "' sudah ada.");
            }
        } else {
            System.out.println("Salah satu atau kedua vertex tidak ditemukan.");
        }
    }

    public void hapusEdge(String u, String v) {
        if (adjList.containsKey(u) && adjList.containsKey(v)) {
            if (adjList.get(u).contains(v)) {
                adjList.get(u).remove(v);
                adjList.get(v).remove(u);
                System.out.println("Edge antara '" + u + "' dan '" + v + "' berhasil dihapus.");
            } else {
                System.out.println("Tidak ada edge antara '" + u + "' dan '" + v + "'.");
            }
        } else {
            System.out.println("Salah satu atau kedua vertex tidak ditemukan.");
        }
    }

    public void tampilkanMatrix() {
        if (adjList.isEmpty()) {
            System.out.println("Graph kosong.");
            return;
        }

        List<String> vertices = new ArrayList<>(adjList.keySet());
        Collections.sort(vertices);

        System.out.println("\nAdjacency Matrix:");
        System.out.print("  ");
        for (String v : vertices) {
            System.out.print(v + " ");
        }
        System.out.println();

        for (String u : vertices) {
            System.out.print(u + " ");
            for (String v : vertices) {
                System.out.print((adjList.get(u).contains(v) ? "1" : "0") + " ");
            }
            System.out.println();
        }
    }

    public void dfs(String start) {
        if (!adjList.containsKey(start)) {
            System.out.println("Vertex '" + start + "' tidak ditemukan.");
            return;
        }
        Set<String> visited = new HashSet<>();
        System.out.print("\nTraversal DFS: ");
        dfsRecursive(start, visited);
        System.out.println();
    }

    private void dfsRecursive(String v, Set<String> visited) {
        visited.add(v);
        System.out.print(v + " ");
        
        List<String> neighbors = new ArrayList<>(adjList.get(v));
        Collections.sort(neighbors); // Sort to ensure predictable traversal
        
        for (String neighbor : neighbors) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited);
            }
        }
    }

    public void bfs(String start) {
        if (!adjList.containsKey(start)) {
            System.out.println("Vertex '" + start + "' tidak ditemukan.");
            return;
        }

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        System.out.print("\nTraversal BFS: ");
        while (!queue.isEmpty()) {
            String v = queue.poll();
            System.out.print(v + " ");

            List<String> neighbors = new ArrayList<>(adjList.get(v));
            Collections.sort(neighbors); // Sort for predictable traversal

            for (String neighbor : neighbors) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        graph g = new graph();
        Scanner scanner = new Scanner(System.in);
        String pilihan, u, v;

        while (true) {
            System.out.println("\n==============================");
            System.out.println("MENU GRAPH:");
            System.out.println("1. Tambah Vertex");
            System.out.println("2. Hapus Vertex");
            System.out.println("3. Tambah Edge");
            System.out.println("4. Hapus Edge");
            System.out.println("5. Tampilkan graph (Matrix)");
            System.out.println("6. Traversal DFS");
            System.out.println("7. Traversal BFS");
            System.out.println("8. Quit");
            System.out.println("==============================");
            System.out.print("Pilih menu (1-8): ");
            
            pilihan = scanner.nextLine();

            switch (pilihan) {
                case "1":
                    System.out.print("Masukkan nama Vertex: ");
                    v = scanner.nextLine();
                    g.tambahVertex(v);
                    break;
                case "2":
                    System.out.print("Masukkan nama Vertex yang akan dihapus: ");
                    v = scanner.nextLine();
                    g.hapusVertex(v);
                    break;
                case "3":
                    System.out.print("Masukkan Vertex asal: ");
                    u = scanner.nextLine();
                    System.out.print("Masukkan Vertex tujuan: ");
                    v = scanner.nextLine();
                    g.tambahEdge(u, v);
                    break;
                case "4":
                    System.out.print("Masukkan Vertex asal: ");
                    u = scanner.nextLine();
                    System.out.print("Masukkan Vertex tujuan: ");
                    v = scanner.nextLine();
                    g.hapusEdge(u, v);
                    break;
                case "5":
                    g.tampilkanMatrix();
                    break;
                case "6":
                    System.out.print("Masukkan Vertex awal untuk DFS: ");
                    v = scanner.nextLine();
                    g.dfs(v);
                    break;
                case "7":
                    System.out.print("Masukkan Vertex awal untuk BFS: ");
                    v = scanner.nextLine();
                    g.bfs(v);
                    break;
                case "8":
                    System.out.println("Keluar dari program. Terima kasih!");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
    }
}