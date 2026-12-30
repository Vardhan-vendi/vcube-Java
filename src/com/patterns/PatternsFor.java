package com.patterns;

public class PatternsFor {

	static void sqaurePattern(int n) {
		System.out.println("1. ========================");
		for (int row = 1; row <= n; row++) {
			for (int col = 1; col <= n; col++) {
				System.out.print("* ");
			}
			System.out.println();
		}

		System.out.println("2. ========================");

		for (int row = 1; row <= n; row++) {
			for (int col = 1; col <= n; col++) {
				if (row == 1 || row == n || col == 1 || col == n) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}

			}

			System.out.println();

		}

		System.out.println("3. ========================");
		for (int row = 1; row <= n; row++) {
			for (int col = 1; col <= n; col++) {
				if (row == 1 || row == n || col == 1 || col == n || col == row || col + row == n + 1) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}

		System.out.println("4. ========================");
		for (int row = 1; row <= n; row++) {
			for (int col = 1; col <= n; col++) {
				if (row == col || row + col == n + 1) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("5. ========================");
		for (int row = 1; row <= n; row++) {
			for (int col = 1; col <= n; col++) {
				if (row == n / 2 + 1 || col == n / 2 + 1) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		System.out.println("6. ========================");
		for (int row = 1; row <= n; row++) {
			for (int col = 1; col <= n; col++) {
				if (row % 2 == 1 || col % 2 == 1) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}

		System.out.println("7. ========================");
		for (int row = 1; row <= n; row++) {
			for (int col = 1; col <= n; col++) {
				
				/// can be replaced as even+even == even || odd+od==even
				/// (row+col)%2 == 0
				if ((row % 2 == 1 && col % 2 == 1) || (row % 2 == 0 && col % 2 == 0)) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}

			}
			System.out.println();
		}

		System.out.println("8. ========================");

		for (int row = 1; row <= n; row++) {
			for (int col = 1; col <= n; col++) {
				if (row % 2 == 1) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}

	
	static void numberPatterns(int n) {
		System.out.println("1. ======================================");
		for(int row = 1;row<=n;row++) {
			for(int col =1;col<=n;col++) {
				System.out.print(row + " ");
			}
			System.out.println();
		}
		System.out.println("2. ======================================");
		for(int row =1 ;row<=n;row++) {
			for(int col=1;col<=n;col++) {
				System.out.print(col+ " ");
			}
			System.out.println();
		}
		System.out.println("3. ======================================");
		for(int row = 1;row<=n;row++) {
			for(int col =1;col<=n;col++) {
				System.out.print((n-row+1)+ " " );
			}
			System.out.println();
		}
		System.out.println("4. ======================================");
		for(int row = 1;row<=n;row++) {
			for(int col =1;col<=n;col++) {
				System.out.print((n-col+1)+ " " );
			}
			System.out.println();
		}
		
		System.out.println("5. ======================================");
		for(int row = 0;row<n;row++) {
			for(int col =1;col<=n;col++) {
				int val = (row * n) + col;
				if(val<=9) {
					System.out.print("0"+val +" " );
				}else {
					System.out.print(val+ " " );
				}
			}
			System.out.println();
		}
		System.out.println("6. ======================================");
		for(int row = 1;row<=n;row++) {
			for(int col =0;col<n;col++) {
				int val = (n * (n-row+1) -col);
				if(val<=9) {
					System.out.print("0"+val +" " );
				}else {
					System.out.print(val+ " " );
				}
			}
			System.out.println();
		}
	}
	
	
	
	public static void main(String[] args) {
//		sqaurePattern(5);
		numberPatterns(5);
	}

}
