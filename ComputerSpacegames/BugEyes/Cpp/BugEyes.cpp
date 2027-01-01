#include <iostream>
#include <string>
#include <cstdlib>
#include <ctime>
#include <conio.h>
#include <algorithm>
#include <chrono>
#include <thread>

class Program
{
	// Declared and defined in one place
	inline static int scoreCountOfBugsSquashed = 0;

public:
	static void Position1()
	{
	}

	static void Position2()
	{
		Right();
	}
	static void Position3()
	{
		Down();
		Right();
	}


	static void Position4()
	{
		Down();
	}

	static void Right()
	{
		std::cout << std::string(75, ' ');
	}

	static void Down()
	{
		for (int level = 1; level <= 20; level++)
		{
			std::cout << std::endl;
		}
	}

	static void Position(int computerChoice)
	{
		system("cls");
		switch (computerChoice)
		{
		case 1:
			Position1();
			break;
		case 2:
			Position2();
			break;
		case 3:
			Position3();
			break;
		case 4:
			Position4();
			break;
		}
	}

	static void Blink(int computerChoice, std::string message)
	{
		Position(computerChoice);
		// line 90
		std::cout << message << std::endl;
		// line 50
	}

	static void Main()
	{
		int computerChoice = 0;
		std::string keyPressed = "";
		int userChoice = 0;
		std::cout << "BUG EYES" << std::endl;
		scoreCountOfBugsSquashed = 0;
		for (int gameCount = 1; gameCount <= 10; gameCount++)
		{
			computerChoice = (std::rand() % (4) + 1);
			Blink(computerChoice, "OO");
			std::this_thread::sleep_for(std::chrono::milliseconds(static_cast<long long>(((static_cast<double>(std::rand()) / RAND_MAX) * 30 + 20))));
			// line 100
			int Waits = 1;
			while (Waits <= 100000)
			{
				// line 110
				keyPressed = (_kbhit() ? std::string(1, static_cast<char>(_getch())) : std::string());
				// line 120
				if (keyPressed != "")
				{
					break;
				}
				// line 130
				Waits = Waits + 1;
			}
			// line 140
			userChoice = static_cast<int>(static_cast<unsigned char>((keyPressed)[0])) - 48;
			// line 145
			if (userChoice == computerChoice)
			{
				// line 150
				scoreCountOfBugsSquashed = scoreCountOfBugsSquashed + 1;
				// line 160
				Blink(computerChoice, "*");
				std::this_thread::sleep_for(std::chrono::milliseconds(static_cast<long long>(1000)));
			}
			else 
			{
				Blink(computerChoice, "||");
				std::this_thread::sleep_for(std::chrono::milliseconds(static_cast<long long>(500)));
				std::cout << "YOU MISSED THE BUG" << std::endl;
				std::this_thread::sleep_for(std::chrono::milliseconds(static_cast<long long>(500)));
			}

			// line 210
		}
		std::cout << "YOU BLASTED " << scoreCountOfBugsSquashed << " BUGS" << std::endl;
		exit(0);
	}
};
int main()
{
	std::srand(static_cast<unsigned int>(std::time(nullptr)));
	Program::Main();
	return 0;
}
