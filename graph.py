from collections import deque

class Graph:
    def __init__(self):
        self.graph = {}

    def tambah_vertex(self, v):
        if v not in self.graph:
            self.graph[v] = []
            print(f"Vertex '{v}' berhasil ditambahkan.")
        else:
            print(f"Vertex '{v}' sudah ada!")

    def hapus_vertex(self, v):
        if v in self.graph:
            # Hapus semua edge yang terhubung ke vertex ini
            for tetangga in self.graph[v]:
                self.graph[tetangga].remove(v)
            del self.graph[v]
            print(f"Vertex '{v}' berhasil dihapus.")
        else:
            print(f"Vertex '{v}' tidak ditemukan.")

    def tambah_edge(self, u, v):
        if u in self.graph and v in self.graph:
            if v not in self.graph[u]:
                self.graph[u].append(v)
                self.graph[v].append(u) # Undirected graph
                print(f"Edge antara '{u}' dan '{v}' berhasil ditambahkan.")
            else:
                print(f"Edge antara '{u}' dan '{v}' sudah ada.")
        else:
            print("Salah satu atau kedua vertex tidak ditemukan. Tambahkan vertex terlebih dahulu.")

    def hapus_edge(self, u, v):
        if u in self.graph and v in self.graph:
            if v in self.graph[u]:
                self.graph[u].remove(v)
                self.graph[v].remove(u)
                print(f"Edge antara '{u}' dan '{v}' berhasil dihapus.")
            else:
                print(f"Tidak ada edge antara '{u}' dan '{v}'.")
        else:
            print("Salah satu atau kedua vertex tidak ditemukan.")

    def tampilkan_matrix(self):
        if not self.graph:
            print("Graph kosong.")
            return
        
        vertices = sorted(list(self.graph.keys()))
        print("\nAdjacency Matrix:")
        print("  " + " ".join(vertices))
        for u in vertices:
            row = [u]
            for v in vertices:
                row.append("1" if v in self.graph[u] else "0")
            print(" ".join(row))

    def dfs(self, start, visited=None):
        if visited is None:
            visited = set()
            print("\nTraversal DFS:", end=" ")
            
        if start not in self.graph:
            print(f"\nVertex '{start}' tidak ditemukan.")
            return

        visited.add(start)
        print(start, end=" ")

        for neighbor in sorted(self.graph[start]):
            if neighbor not in visited:
                self.dfs(neighbor, visited)
                
    def bfs(self, start):
        if start not in self.graph:
            print(f"Vertex '{start}' tidak ditemukan.")
            return
            
        visited = set([start])
        queue = deque([start])
        
        print("\nTraversal BFS:", end=" ")
        while queue:
            vertex = queue.popleft()
            print(vertex, end=" ")
            
            for neighbor in sorted(self.graph[vertex]):
                if neighbor not in visited:
                    visited.add(neighbor)
                    queue.append(neighbor)
        print()

def main():
    g = Graph()
    while True:
        print("\n" + "="*30)
        print("MENU GRAPH:")
        print("1. Tambah Vertex")
        print("2. Hapus Vertex")
        print("3. Tambah Edge")
        print("4. Hapus Edge")
        print("5. Tampilkan graph (Matrix)")
        print("6. Traversal DFS")
        print("7. Traversal BFS")
        print("8. Quit")
        print("="*30)
        
        pilihan = input("Pilih menu (1-8): ")
        
        if pilihan == '1':
            v = input("Masukkan nama Vertex: ")
            g.tambah_vertex(v)
        elif pilihan == '2':
            v = input("Masukkan nama Vertex yang akan dihapus: ")
            g.hapus_vertex(v)
        elif pilihan == '3':
            u = input("Masukkan Vertex asal: ")
            v = input("Masukkan Vertex tujuan: ")
            g.tambah_edge(u, v)
        elif pilihan == '4':
            u = input("Masukkan Vertex asal: ")
            v = input("Masukkan Vertex tujuan: ")
            g.hapus_edge(u, v)
        elif pilihan == '5':
            g.tampilkan_matrix()
        elif pilihan == '6':
            start = input("Masukkan Vertex awal untuk DFS: ")
            g.dfs(start)
            print() # New line
        elif pilihan == '7':
            start = input("Masukkan Vertex awal untuk BFS: ")
            g.bfs(start)
        elif pilihan == '8':
            print("Keluar dari program. Terima kasih!")
            break
        else:
            print("Pilihan tidak valid. Silakan coba lagi.")

if __name__ == "__main__":
    main()