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
int print_column = 0;
int D = 0;
int A = 0;
int S = 0;
int I = 0;
void Sub_240()
{
	D = 5;
	A = 1;
	for (I = 1; I <= D; I++)
	{
		// line 360
		printf("\n");
		print_column = 0;
		// line 370
	}
	if (print_column >= A)
	{
		printf("\n");
		print_column = 0;
	}
	printf("%s", __editor2_tab((int)(A - 1 - print_column)));
	print_column = A - 1;
}
void Sub_270()
{
	D = 1;
	A = 9;
	for (I = 1; I <= D; I++)
	{
		// line 360
		printf("\n");
		print_column = 0;
		// line 370
	}
	if (print_column >= A)
	{
		printf("\n");
		print_column = 0;
	}
	printf("%s", __editor2_tab((int)(A - 1 - print_column)));
	print_column = A - 1;
}
void Sub_300()
{
	D = 5;
	A = 18;
	for (I = 1; I <= D; I++)
	{
		// line 360
		printf("\n");
		print_column = 0;
		// line 370
	}
	if (print_column >= A)
	{
		printf("\n");
		print_column = 0;
	}
	printf("%s", __editor2_tab((int)(A - 1 - print_column)));
	print_column = A - 1;
}
void Sub_330()
{
	D = 10;
	A = 7;
	for (I = 1; I <= D; I++)
	{
		// line 360
		printf("\n");
		print_column = 0;
		// line 370
	}
	if (print_column >= A)
	{
		printf("\n");
		print_column = 0;
	}
	printf("%s", __editor2_tab((int)(A - 1 - print_column)));
	print_column = A - 1;
}
void Sub_350()
{
	for (I = 1; I <= D; I++)
	{
		// line 360
		printf("\n");
		print_column = 0;
		// line 370
	}
	if (print_column >= A)
	{
		printf("\n");
		print_column = 0;
	}
	printf("%s", __editor2_tab((int)(A - 1 - print_column)));
	print_column = A - 1;
}
int main()
{
	srand((unsigned int)time(NULL));
	print_column = 0;
	int R = 0;
	char R_str = 0;
	int RESULT = 0;
	D = 0;
	A = 0;
	printf("BUG EYES\n");
	S = 0;
	for (int T = 1; T <= 10; T++)
	{
		// line 40
		printf("\033[2J\033[H");
		fflush(stdout);
		system("cls");
		print_column = 0;
		// line 50
		Sleep((unsigned long)(((double)rand() / RAND_MAX * 30 + 20)));
		// line 70
		R = (rand() % (4) + 1);
		// line 80
		switch (R)
		{
		case 1:
			Sub_240();
			break;
		case 2:
			Sub_270();
			break;
		case 3:
			Sub_300();
			break;
		case 4:
			Sub_330();
			break;
		}
		// line 90
		printf("OO\n",R);
		print_column = 0;
		// line 100
		for (I = 1; I <= 2000000; I++)
		{
			// line 110
			R_str = (_kbhit() ? (char)_getch() : 0);
			// line 120
			if (R_str != 0)
			{
				break;
			}
			// line 130
		}
		// line 140
		RESULT = (int)(unsigned char)(R_str)-48;
		// line 145
		if (!(RESULT != R))
		{
			// line 150
			S = S + 1;
			// line 160
			printf("\033[2J\033[H");
			fflush(stdout);
			print_column = 0;
			// line 170
			Sub_350();
			// line 180
			printf("*\n");
			print_column = 0;
			// line 190
			Sleep((unsigned long)(500));
		}
		// line 210
	}
	printf("YOU BLASTED %d BUGS\n", S);
	print_column = 0;
	exit(0);
	return 0;
}
