package view;

import controller.AlgBanqueiro;

public class Main {
	public static void main(String[] args) {
		char[] nomeProc = {'A', 'B', 'C', 'D', 'E'};
		int[][] alocados = {
				{3, 0, 1, 1},
				{0, 1, 0, 0},
				{1, 1, 1, 0},
				{1, 1, 0, 1},
				{0, 0, 0, 0},
		};
		
		int[][] necessario = {
				{1, 1, 0, 0},
				{0, 1, 2, 2},
				{3, 1, 0, 0},
				{0, 0, 1, 0},
				{2, 1, 1, 0},
		};
		
		int[] disponivel = {1, 0, 2, 0};
		 
		AlgBanqueiro alg = new AlgBanqueiro(nomeProc);
		alg.processos(alocados, necessario, disponivel);
		
	}
}
