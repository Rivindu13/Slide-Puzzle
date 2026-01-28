/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SlidePuzzel;

/**
 *
 * @author User
 */
import java.util.*;

public class SlidePuzzleSolver {
    // Define puzzle representation
    static final int N = 4; // Puzzle dimension
    static final int[][] GOAL_STATE = {{1, 2, 3, 4}, {8,7,6,5}, {9, 10, 11, 12}, {0,15,14,13}};
    
    static class State {
        int[][] board;
        int cost;
        int x;
        int y;
        
        public State(int[][] board, int cost, int x, int y) {
            this.board = new int[N][N];
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    this.board[i][j] = board[i][j];
                }
            }
            this.cost = cost;
            this.x = x;
            this.y = y;
        }
        
        @Override
        public boolean equals(Object obj) {
            if (obj == this) return true;
            if (!(obj instanceof State)) return false;
            State other = (State) obj;
            return Arrays.deepEquals(this.board, other.board);
        }
        
        @Override
        public int hashCode() {
            return Arrays.deepHashCode(board);
        }
    }
    
    static class Move {
        int x;
        int y;
        
        public Move(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
    
    // Implement A* algorithm
    public static List<Move> solvePuzzle(int[][] initialBoard) {
        PriorityQueue<State> pq = new PriorityQueue<>(Comparator.comparingInt(a -> (a.cost)));
        Map<State, Integer> map = new HashMap<>();
        pq.add(new State(initialBoard, 0, 0, 0));
        map.put(new State(initialBoard, 0, 0, 0), 0);
        
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        while (!pq.isEmpty()) {
            State currState = pq.poll();
            if (Arrays.deepEquals(currState.board, GOAL_STATE)) {
                // Reconstruct path
                List<Move> path = new ArrayList<>();
                while (currState.x != 0 || currState.y != 0) {
                    path.add(new Move(currState.x, currState.y));
                    for (int[] dir : directions) {
                        int newX = currState.x + dir[0];
                        int newY = currState.y + dir[1];
                        if (isValid(newX, newY)) {
                            int newCost = map.getOrDefault(new State(currState.board, 0, newX, newY), Integer.MAX_VALUE);
                            if (newCost + 1 == currState.cost) {
                                currState = new State(currState.board, newCost, newX, newY);
                                break;
                            }
                        }
                    }
                }
                Collections.reverse(path);
                return path;
            }
            
            for (int[] dir : directions) {
                int newX = currState.x + dir[0];
                int newY = currState.y + dir[1];
                if (isValid(newX, newY)) {
                    int[][] newBoard = new int[N][N];
                    for (int i = 0; i < N; i++) {
                        for (int j = 0; j < N; j++) {
                            newBoard[i][j] = currState.board[i][j];
                        }
                    }
                    int temp = newBoard[newX][newY];
                    newBoard[newX][newY] = newBoard[currState.x][currState.y];
                    newBoard[currState.x][currState.y] = temp;
                    State newState = new State(newBoard, currState.cost + 1, newX, newY);
                    if (!map.containsKey(newState) || map.get(newState) > newState.cost) {
                        map.put(newState, newState.cost);
                        pq.add(newState);
                    }
                }
            }
        }
        return null;
    }
    
    static boolean isValid(int x, int y) {
        return x >= 0 && x < N && y >= 0 && y < N;
    }
    
    public static void main(String[] args) {
        int[][] initialBoard = {
            {1, 2, 3, 4},
            {8, 7, 6, 5},
            {9, 10, 11, 12},
            {0, 15, 14, 13}
        };
        List<Move> solution = solvePuzzle(initialBoard);
        if (solution != null) {
            System.out.println("Solution:");
            for (Move move : solution) {
                System.out.println("Move: (" + move.x + ", " + move.y + ")");
            }
        } else {
            System.out.println("No solution found.");
        }
    }
}

