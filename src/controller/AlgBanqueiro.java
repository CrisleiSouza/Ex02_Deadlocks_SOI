package controller;

public class AlgBanqueiro {
	
	private char[] nomeProc;
	private int[] seqProc = {-1, -1, -1, -1, -1};
	
	public AlgBanqueiro(char[] nomeProc) {
		this.nomeProc = nomeProc;
	}
	
	public void processos(int[][] alocados, int[][] necessario, int[] disponivel) {
		
		boolean[] processados = {false, false, false, false, false};
		boolean[] verifPossivel = {false, false, false, false, false};
		boolean verifTodoProc = false;
		int verifSeq = 0;
		int s = 0;
		
		for (int ctg = 0; ctg < 5; ctg++) {
			
			for (int i = 0; i < 5; i++) {
				for (int j = 0; j < 4; j++) {
					
					if (necessario[i][j] <= disponivel[j]) {
						verifPossivel[i] = true;
						
					} else {
						verifPossivel[i] = false;
						break;
					}
				}
				if (verifPossivel[i] == true) {
					for (int j = 0; j < 4; j++) {
						disponivel[j] -= necessario[i][j];
						alocados[i][j] += necessario[i][j];
						
						// Após o processo ser realizado:
						necessario[i][j] = 0;
						disponivel[j] += alocados[i][j];
						alocados[i][j] = 0;
						processados[i] = true;
					}
					for (int a : seqProc) {
						verifSeq = a;
						if (a == i) {
							break;
						}
					}
					if (verifSeq != i) {
						seqProc[s] = i;
						s++;
						i = -1;	
					}
				}
			}
			for (boolean a : processados) {
				if (a == false) {
					verifTodoProc = false;
					break;
				} else {
					verifTodoProc = true;
				}
			}
		}
		
		if (verifTodoProc == true) {
			System.out.println("Estado seguro!");
			mostraSeq(processados);
		} else {
			System.out.println("Estado inseguro!");
			System.out.println("Processos que rodam:");
			
			for (int i = 0; i < processados.length; i++) {
				if (processados[i] == true) {
					System.out.println(nomeProc[i]);
				}
			}
			mostraSeq(processados);
		}
		
	}

	public void mostraSeq(boolean[] processados) {
		
		System.out.println("Ordem dos processos:");
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 5; j++) {
				
				if (seqProc[i] == j && processados[j] == true) {
					System.out.println("Processo " + nomeProc[j]);				
				}
				
			}
		}

	}
}
