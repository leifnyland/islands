import java.util.Scanner;

public class Islands
{
	private IslandDFSNode[][] map;
	private int n;
	private Stack stack;

	public Islands(int n, String map)
	{
		stack = new Stack();
		this.n = n;
		this.map = new IslandDFSNode[n+2][n+2];
		for (int i = 0; i < n * n; i++)
		{
			if (map.charAt(i) == '*') this.map[(i / n) + 1][(i % n) + 1] = new IslandDFSNode();
		}
		System.out.printf("The number of islands is: %d\n", countIslands());
	}

	private int countIslands()
	{
		int numIslands = 0;
		for (int i = 0; i < n * n; i++)
		{
			if (map[(i / n) + 1][(i % n) + 1] != null && !map[(i / n) + 1][(i % n) + 1].visited)
			{
				dfs((i/n)+1, (i%n)+1);
				numIslands++;
			}
		}
		return numIslands;
	}

	private void dfs(int x, int y)
	{
		map[x][y].visited = true;
		if (x >= 1 && x <= n && y >= 1 && y <= n && map[x][y] != null)
		{
			pushNeighbors(x, y);
		}
		while (!stack.isEmpty())
		{
			int[] current = stack.pop();
			int xCurr = current[0];
			int yCurr = current[1];
			map[xCurr][yCurr].visited = true;
			pushNeighbors(xCurr, yCurr);
		}
	}

	private void pushNeighbors(int x, int y)
	{
		if (map[x+1][y+1] != null && !map[x+1][y+1].visited) stack.push(x + 1, y + 1);
		if (map[x+1][y] != null   && !map[x+1][y].visited)   stack.push(x + 1, y);
		if (map[x+1][y-1] != null && !map[x+1][y-1].visited) stack.push(x + 1, y - 1);
		if (map[x][y+1] != null   && !map[x][y+1].visited)   stack.push(x, y + 1);
		if (map[x][y-1] != null   && !map[x][y-1].visited)   stack.push(x, y - 1);
		if (map[x-1][y+1] != null && !map[x-1][y+1].visited) stack.push(x - 1, y + 1);
		if (map[x-1][y] != null   && !map[x-1][y].visited)   stack.push(x - 1, y);
		if (map[x-1][y-1] != null && !map[x-1][y-1].visited) stack.push(x - 1, y - 1);
	}

	private class Stack
	{
		private int[][] stack;
		private int size;
		private int top;

		public Stack()
		{
			size = 10000000;
			top = 0;
			stack = new int[size][2];
		}

		public void push(int x, int y)
		{
			//System.out.printf("insert: %d %d\n", x, y);
			stack[top][0] = x;
			stack[top][1] = y;
			top++;
			if (top >= size) throw new StackOverflowError("Custom recursive stack limit reached\n");
		}

		public int[] pop()
		{
			return stack[--top];
		}

		public boolean isEmpty()
		{
			return top <= 0;
		}
	}

	public static void main(String[] args)
	{
		Scanner keyboard = new Scanner(System.in);
		int n = keyboard.nextInt();
		String map = "";
		keyboard.nextLine();
		for (int i = 0; i < n; i++)
		{
			map += keyboard.nextLine().strip();
		}
		new Islands(n, map);
	}
}