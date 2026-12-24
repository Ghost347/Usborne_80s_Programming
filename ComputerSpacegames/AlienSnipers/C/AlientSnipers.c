#ifndef _CRT_SECURE_NO_WARNINGS
#define _CRT_SECURE_NO_WARNINGS
#endif
#include <stdlib.h>
#include <conio.h>
#include <stdio.h>
int main()
{
	printf("\033[2J\033[H");
	fflush(stdout);
	printf("ALIEN SNIPERS\n");
	printf("\n");
	printf("DIFFICULTY (1-10)\n");
	int D;
	while (1)
	{
		scanf("%d", &D);
		// line 60
		if (!(D < 1 || D > 10))
		{
			break;
		}
	}
	int S = 0;
	char I_str =0;
	char L_str = 0;
	for (int G = 1; G <= 10; G++)
	{
		// line 81
		int RANGES = 26 - D;
		// line 90
		int letter = rand() % RANGES;
		L_str = (char)(letter +64);
		// line 100
		int N = (rand() % (D)+1);
		// line 110
		printf("\033[2J\033[H");
		fflush(stdout);
		// line 120
		printf("\n");
		// line 130
		printf("%c  %d\n", L_str, N);
		// line 140
		int exit_to_190 = 0;
		I_str = 0;
		for (int I = 1; I <= 20000000 + D * 5; I++)
		{
			// line 150
			if (_kbhit())
			{
				I_str = _getch();
			}
			// line 160
			if (I_str != 0)
			{
				exit_to_190 = 1;
				break;
			}
			// line 170
		}
		// line 180
		if (exit_to_190)
		{
			if (I_str == (char)(L_str + N))
			{
				S = S + 1;
			}
			exit_to_190 = 0;
		}
		// line 200
	}
	printf("YOU HIT %d/10\n", S);
	exit(0);
	return 0;
}
