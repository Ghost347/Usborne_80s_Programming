#include <iostream>
#include <string>
#include <cstdlib>
#include <ctime>
#include <conio.h>
#include <algorithm>
#include <chrono>
#include <thread>
int I = 0;
int R = 0;
std::string R_str = "";
int RESULT = 0;
int S = 0;
class Program
{
public:
	static void Main()
	{
		I = 0;
		int J = 0;
		R = 0;
		R_str = "";
		RESULT = 0;
		std::cout << "BUG EYES" << std::endl;
		S = 0;
		for (int T = 1; T <= 10; T++)
		{
			// line 40
			MainGame();
			// line 160
		}
		std::cout << "YOU BLASTED " << S << " BUGS" << std::endl;
		exit(0);
	}

	// MAIN GAME
	static void MainGame()
	{
		GameStart();
		GameTest();
	}

	// GAME START
	static void GameStart()
	{
		R = (std::rand() % (4) + 1);
		std::cout << "\033[2J\033[H";
		std::this_thread::sleep_for(std::chrono::milliseconds(static_cast<long long>(((static_cast<double>(std::rand()) / RAND_MAX) * 30 + 20))));
		Position();
		std::cout << "OO" << std::endl;
	}

	// POSITION
	static void Position()
	{
		switch (R)
		{
		case 1:
			LeftTop();
			break;
		case 2:
			LeftRight();
			break;
		case 3:
			BottomRight();
			break;
		case 4:
			BottomLeft();
			break;
		}
	}

	// LEFT TOP
	static void LeftTop()
	{
		std::cout << "\033[2J\033[H";
	}


	// LEFT RIGHT
	static void LeftRight()
	{
		std::cout << "\033[2J\033[H";
		Left();
	}

	// BOTTOM LEFT
	static void BottomLeft()
	{
		std::cout << "\033[2J\033[H";
		Down();
	}

	// BOTTOM RIGHT
	static void BottomRight()
	{
		std::cout << "\033[2J\033[H";
		Down();
		Left();
	}

	// LEFT
	static void Left()
	{
		{
			std::cout << std::endl;
		}
		std::cout << std::string(69, ' ');
	}

	// DOWN
	static void Down()
	{
		I = 1;
		while (I <= 20)
		{
			// line 830
			std::cout << std::endl;
			// line 840
			I = I + 1;
		}
	}

	// GAME TEST
	static void GameTest()
	{
		GetKey();
		if (RESULT == R)
		{
			Hit();
		}
		else
		{
			Missed();
		}
	}

	// GET KEY
	static void GetKey()
	{
		I = 1;
		while (I <= 100000)
		{
			// line 10420
			R_str = (_kbhit() ? std::string(1, static_cast<char>(_getch())) : std::string());
			// line 10430
			if (R_str != "")
			{
				break;
			}
			// line 10440
			std::this_thread::sleep_for(std::chrono::milliseconds(static_cast<long long>(10)));
			// line 10460
			I = I + 1;
		}
		RESULT = static_cast<int>(static_cast<unsigned char>((R_str)[0])) - 48;
	}

	// HIT
	static void Hit()
	{
		Position();
		std::cout << "*" << std::endl;
		S = S + 1;
		Wait();
	}

	// MISSED
	static void Missed()
	{
		Position();
		std::cout << "||" << std::endl;
		Wait();
		Position();
		std::cout << "MISSED" << std::endl;
	}

	// WAIT
	static void Wait()
	{
		std::this_thread::sleep_for(std::chrono::milliseconds(static_cast<long long>(500)));
	}

};

int main()
{
	std::srand(static_cast<unsigned int>(std::time(nullptr)));
	Program::Main();
	return 0;
}
