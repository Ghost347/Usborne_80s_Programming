#ifndef _CRT_SECURE_NO_WARNINGS
#define _CRT_SECURE_NO_WARNINGS
#endif
#include <stdlib.h>
#include <time.h>
#include <conio.h>
#include <windows.h>
#include <stdio.h>
static const char* __editor2_tab(int count)
{
	static char buf[256];
	int n = count;
	if (n < 0)
	{
		n = 0;
	}
	if (n > 255)
	{
		n = 255;
	}
	int i = 0;
	while (i < n)
	{
		buf[i] = ' ';
		i++;
	}
	buf[n] = '\0';
	return buf;
}
int main()
{
	srand((unsigned int)time(NULL));
	printf("ASTEROID BELT\n");
	int S = 0;
	int Q = 0;
	for (int G = 1; G <= 10; G++)
	{
		// line 40
		printf("\033[2J\033[H");
		fflush(stdout);
		// line 50
		int A = (rand() % (18) + 1);
		// line 60
		int D = (rand() % (12) + 1);
		// line 70
		int N = (rand() % (9) + 1);
		// line 80
		for (int I = 1; I <= D; I++)
		{
			// line 90
			printf("\n");
			// line 100
		}
		// line 110
		for (int I = 1; I <= N; I++)
		{
			// line 120
			if (!(I != 1 && I != 4 && I != 7))
			{
				// line 130
				printf("\n");
				// line 140
				printf("%s", __editor2_tab((int)(A - 1)));
			}
			// line 150
			printf("*");
			// line 160
		}
		// line 170
		printf("\n");
		// line 180
		int exit_to_240 = 0;
		while (1)
		{
			int exit_to_180 = 0;
			exit_to_240 = 0;
			for (int I = 1; I <= 10; I++)
			{
				// line 185
				char I_str = (_kbhit() ? (char)_getch() : 0);
				// line 186
				if (I_str == 0)
				{
					exit_to_180 = 1;
					break;
				}
				// line 190
				Q = (int)(unsigned char)(I_str)-48;
				// line 200
				if (Q != 0)
				{
					exit_to_240 = 1;
					break;
				}
				// line 210
			}
			if (!exit_to_180)
			{
				break;
			}
		}
		if (!exit_to_240)
		{
			// line 220
			printf("CRASHED INTO AN ASTEROID\n");
			// line 230
		}
		else
		{
			if (!(Q != N))
			{
				// line 250
				printf("YOU DESTROYED IT\n");
				// line 260
				S = S + 1;
			}
			// line 270
			if (Q < N)
			{
				printf("NOT STRONG ENOUGH\n");
			}
			// line 280
			if (Q > N)
			{
				printf("TOO STRONG\n");
			}
		}
		// line 290
		Sleep(1000);
		// line 310
	}
	printf("YOU HIT %d OUT OF 10\n", S);
	exit(0);
	return 0;
}
