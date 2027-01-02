"""
Số đỉnh: V = 5 (đánh số từ 0 đến 4).

Đồ thị vô hướng, có trọng số gồm 7 cạnh dạng (u, v, w):
(0, 1, 4), (0, 2, 4), (0, 3, 6), (0, 4, 6), (1, 2, 2), (2, 3, 8), (3, 4, 9).

"""
# Phần 1: Adjacency Matrix (Ma trận kề)
matrix = [[0 for i in range(5)] for j in range(5)]

def add_edge_matrix(matrix, u, v, w):
    matrix[u][v] = w
    matrix[v][u] = w
    return matrix
    
def has_edge(matrix, u, v):
    return matrix[u][v] != 0

def get_neighbors_matrix(matrix, u):
    neighbors = matrix[u]
    neighbor_list = []
    for i in range(len(neighbors)):
        if neighbors[i] != 0:
            neighbor_list.append(tuple([i, neighbors[i]]))

    return neighbor_list

print("---Phần 1: Adjacency Matrix (Ma trận kề)---")
add_edge_matrix(matrix, 0, 1, 4)
add_edge_matrix(matrix, 0, 2, 4)
add_edge_matrix(matrix, 0, 3, 6)
add_edge_matrix(matrix, 0, 4, 6)
add_edge_matrix(matrix, 1, 2, 2)
add_edge_matrix(matrix, 2, 3, 8)
add_edge_matrix(matrix, 3, 4, 9)
print(matrix)
print()
print(has_edge(matrix, 1, 4))
print(has_edge(matrix, 2, 3))
print()
print("danh sách hàng xóm của đỉnh 2 là:", get_neighbors_matrix(matrix, 2))
print()

# Phần 2: Adjacency List (Danh sách kề)
def add_adj_list(matrix):
    adj_list = []
    for i in range(5):
        tmp = matrix[i]
        pair_list = []
        for j in range(5):
            if tmp[j] != 0:
                pair_list.append(tuple([j, tmp[j]]))

        adj_list.append(pair_list)

    return adj_list

def get_neighbors_list(adj_list, u):
    return adj_list[u]

def get_degree(adj_list, u):
    degree = 0
    for value in adj_list[u]:
        if value != 0:
            degree += 1
    return degree

print("---Phần 2: Adjacency List (Danh sách kề)---\n")
adj_list = add_adj_list(matrix)
for pair in adj_list:
    print(pair)
print()
print("danh sách kề của đỉnh 2:", get_neighbors_list(adj_list, 2))
print()
print("bậc của đỉnh 0 là:", get_degree(adj_list, 0))
print()

# Phần 3: Edge List (Danh sách cạnh)
edge_list = []
def add_edge_list(matrix):
    for i in range(5):
        for j in range(i+1, 5):
            if matrix[i][j] != 0:
                edge_list.append(tuple([matrix[i][j], i, j]))
    return edge_list


print("Phần 3: Edge List (Danh sách cạnh)")
print(add_edge_list(matrix))
