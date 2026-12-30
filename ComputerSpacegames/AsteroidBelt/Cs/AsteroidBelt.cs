using System;

class Program
{
    static void Main()
    {
        Console.WriteLine("ASTEROID BELT");
        int S = 0;
        int Q = 0;
        for (int G = 1; G <= 10; G++)
        {
            // line 40
            Console.Clear();
            // line 50
            int A = Random.Shared.Next(1, 19);
            // line 60
            int D = Random.Shared.Next(1, 13);
            // line 70
            int N = Random.Shared.Next(1, 10);
            // line 80
            for (int I = 1; I <= D; I++)
            {
                // line 90
                Console.WriteLine();
                // line 100
            }
            // line 110
            for (int I = 1; I <= N; I++)
            {
                // line 120
                if (!(I != (1) && I != (4) && I != (7)))
                {
                    // line 130
                    Console.WriteLine();
                    // line 140
                    Console.Write(new string(' ', Math.Max(0, (int)(A - 1))));
                }
                // line 150
                Console.Write("*");
                // line 160
            }
            // line 170
            Console.WriteLine();
            // line 180
            bool exit_to_240 = false;
            while (true)
            {
                bool exit_to_180 = false;
                exit_to_240 = false;
                for (int I = 1; I <= 10; I++)
                {
                    // line 185
                    char I_str = '\0';
                    if (Console.KeyAvailable)
                    {
                        I_str = Console.ReadKey(true).KeyChar;
                    }
                    // line 186
                    if (I_str == ('\0'))
                    {
                        exit_to_180 = true;
                        break;
                    }
                    // line 190
                    Q = (int)(I_str) - 48;
                    // line 200
                    if (Q != (0))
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
                Console.WriteLine("CRASHED INTO AN ASTEROID");
                // line 230
            }
            else
            {
                if (!(Q != (N)))
                {
                    // line 250
                    Console.WriteLine("YOU DESTROYED IT");
                    // line 260
                    S = S + 1;
                }
                // line 270
                if (Q < N)
                {
                    Console.WriteLine("NOT STRONG ENOUGH");
                }
                // line 280
                if (Q > N)
                {
                    Console.WriteLine("TOO STRONG");
                }
            }
            // line 290
            System.Threading.Thread.Sleep((int)(1000));
            // line 310
        }
        Console.WriteLine(string.Concat("YOU HIT ", S, " OUT OF 10"));
        Environment.Exit(0);
    }
}
