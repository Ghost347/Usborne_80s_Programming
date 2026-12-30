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
public:
	static void Main()
	{
		std::cout << "ASTEROID BELT" << std::endl;
		int S = 0;
		int Q = 0;
		for (int G = 1; G <= 10; G++)
		{
			// line 40
			std::cout << "\033[2J\033[H";
			// line 50
			int A = (std::rand() % (18) + 1);
			// line 60
			int D = (std::rand() % (12) + 1);
			// line 70
			int N = (std::rand() % (9) + 1);
			// line 80
			for (int I = 1; I <= D; I++)
			{
				// line 90
				std::cout << std::endl;
				// line 100
			}
			// line 110
			for (int I = 1; I <= N; I++)
			{
				// line 120
				if (!(I != 1 && I != 4 && I != 7))
				{
					// line 130
					std::cout << std::endl;
					// line 140
					std::cout << std::string(std::max(0, static_cast<int>(A - 1)), ' ');
				}
				// line 150
				std::cout << "*";
				// line 160
			}
			// line 170
			std::cout << std::endl;
			// line 180
			bool exit_to_240 = false;
			while (true)
			{
				bool exit_to_180 = false;
				exit_to_240 = false;
				for (int I = 1; I <= 10; I++)
				{
					// line 185
					char I_str = (_kbhit() ? static_cast<char>(_getch()) : 0);
					// line 186
					if (I_str == 0)
					{
						exit_to_180 = true;
						break;
					}
					// line 190
					Q = static_cast<int>(static_cast<unsigned char>(I_str)) - 48;
					// line 200
					if (Q != 0)
					{
						exit_to_240 = true;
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
				std::cout << "CRASHED INTO AN ASTEROID" << std::endl;
				// line 230
			}
			else
			{
				if (!(Q != N))
				{
					// line 250
					std::cout << "YOU DESTROYED IT" << std::endl;
					// line 260
					S = S + 1;
				}
				// line 270
				if (Q < N)
				{
					std::cout << "NOT STRONG ENOUGH" << std::endl;
				}
				// line 280
				if (Q > N)
				{
					std::cout << "TOO STRONG" << std::endl;
				}
			}
			// line 290
			std::this_thread::sleep_for(std::chrono::milliseconds(1000));
			// line 310
		}
		std::cout << "YOU HIT " << S << " OUT OF 10" << std::endl;
		exit(0);
	}
};
int main()
{
	std::srand(static_cast<unsigned int>(std::time(nullptr)));
	Program::Main();
	return 0;
}
